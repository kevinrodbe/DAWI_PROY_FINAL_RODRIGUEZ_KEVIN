package com.cibertec.dawi_pf_rodriguez_kevin;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@Transactional
class BillingFlowTest {

    private MockMvc mockMvc;
    private long memberId;
    private long stallId;
    private long associationStallId;
    private long conceptId;

    @BeforeEach
    void setUp(WebApplicationContext context) throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
        memberId = createdId("/members", """
                {"documentNumber":"12345678","firstName":"Ana","lastName":"Lopez"}
                """);
        stallId = createdId("/stalls", """
                {"code":"A-01","memberId":%d}
                """.formatted(memberId));
        associationStallId = createdId("/stalls", """
                {"code":"C-01"}
                """);
        conceptId = createdId("/charge-concepts", """
                {"name":"Limpieza"}
                """);
    }

    @Test
    void chargesAStallToItsOwnerOnlyOnce() throws Exception {
        String body = """
                {"conceptId":%d,"stallId":%d,"period":"2026-12","amount":25.5}
                """.formatted(conceptId, stallId);

        send("/debts", body)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.memberName").value("Ana Lopez"))
                .andExpect(jsonPath("$.status").value("PENDING"));
        send("/debts", body).andExpect(status().isConflict());
        mockMvc.perform(get("/api/v1/debts").param("memberId", String.valueOf(memberId)).param("status", "PENDING"))
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void rejectsInvalidTargets() throws Exception {
        String template = """
                {"conceptId":%d,%s"period":"2026-12","amount":10}
                """;

        send("/debts", template.formatted(conceptId, "")).andExpect(status().isBadRequest());
        send("/debts", template.formatted(conceptId, "\"stallId\":%d,".formatted(associationStallId)))
                .andExpect(status().isBadRequest());
        send("/debts", template.formatted(conceptId, "\"stallId\":%d,\"memberId\":999,".formatted(stallId)))
                .andExpect(status().isBadRequest());
        send("/debts", template.formatted(conceptId, "\"memberId\":999,")).andExpect(status().isNotFound());
        send("/debts", template.formatted(999, "\"memberId\":%d,".formatted(memberId)))
                .andExpect(status().isNotFound());
    }

    @Test
    void generatesDebtsInBulkSkippingTheExistingOnes() throws Exception {
        String template = """
                {"conceptId":%d,"period":"2026-12","amount":10,"target":"%s","stallIds":[%s]}
                """;

        send("/debts/bulk", template.formatted(conceptId, "ALL_MEMBER_STALLS", ""))
                .andExpect(jsonPath("$.created").value(1))
                .andExpect(jsonPath("$.skipped").value(0));
        send("/debts/bulk", template.formatted(conceptId, "SELECTED_STALLS", stallId + "," + associationStallId))
                .andExpect(jsonPath("$.created").value(0))
                .andExpect(jsonPath("$.skipped").value(2));
        send("/debts/bulk", template.formatted(conceptId, "ALL_MEMBERS", ""))
                .andExpect(jsonPath("$.created").value(1));
        send("/debts/bulk", template.formatted(conceptId, "SELECTED_STALLS", ""))
                .andExpect(status().isBadRequest());
        send("/debts/bulk", template.formatted(conceptId, "SELECTED_STALLS", "999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void paysWholeItemsOnlyOnce() throws Exception {
        long first = createdId("/debts", """
                {"conceptId":%d,"stallId":%d,"period":"2026-11","amount":25.5}
                """.formatted(conceptId, stallId));
        long second = createdId("/debts", """
                {"conceptId":%d,"memberId":%d,"period":"2026-12","amount":10}
                """.formatted(conceptId, memberId));
        String template = """
                {"memberId":%d,"debtIds":[%s]}
                """;

        send("/payments", template.formatted(memberId, "")).andExpect(status().isBadRequest());
        send("/payments", template.formatted(memberId, "999")).andExpect(status().isNotFound());
        send("/payments", template.formatted(999, String.valueOf(first))).andExpect(status().isBadRequest());

        long paymentId = createdId("/payments", template.formatted(memberId, first + "," + second));

        mockMvc.perform(get("/api/v1/payments/" + paymentId))
                .andExpect(jsonPath("$.total").value(35.5))
                .andExpect(jsonPath("$.items.length()").value(2))
                .andExpect(jsonPath("$.items[0].status").value("PAID"));
        send("/payments", template.formatted(memberId, String.valueOf(first))).andExpect(status().isConflict());
        mockMvc.perform(get("/api/v1/payments/999")).andExpect(status().isNotFound());
    }

    @Test
    void reportsPendingDebtsAndDailyCash() throws Exception {
        long paid = createdId("/debts", """
                {"conceptId":%d,"stallId":%d,"period":"2026-11","amount":25.5}
                """.formatted(conceptId, stallId));
        createdId("/debts", """
                {"conceptId":%d,"memberId":%d,"period":"2026-12","amount":10}
                """.formatted(conceptId, memberId));
        createdId("/payments", """
                {"memberId":%d,"debtIds":[%d]}
                """.formatted(memberId, paid));

        mockMvc.perform(get("/api/v1/reports/daily-cash"))
                .andExpect(jsonPath("$.total").value(25.5))
                .andExpect(jsonPath("$.totalsByConcept[0].conceptName").value("Limpieza"))
                .andExpect(jsonPath("$.payments[0].items.length()").value(1));
        mockMvc.perform(get("/api/v1/reports/daily-cash").param("date", "2000-01-01"))
                .andExpect(jsonPath("$.total").value(0))
                .andExpect(jsonPath("$.payments.length()").value(0));
        mockMvc.perform(get("/api/v1/reports/debts-by-member"))
                .andExpect(jsonPath("$.total").value(10.0))
                .andExpect(jsonPath("$.members[0].memberName").value("Ana Lopez"));
        mockMvc.perform(get("/api/v1/reports/debts-by-member").param("memberId", "999"))
                .andExpect(status().isNotFound());
        mockMvc.perform(get("/api/v1/reports/daily-cash").param("date", "bad"))
                .andExpect(status().isBadRequest());
    }

    private ResultActions send(String path, String body) throws Exception {
        return mockMvc.perform(post("/api/v1" + path).contentType(MediaType.APPLICATION_JSON).content(body));
    }

    private long createdId(String path, String body) throws Exception {
        String response = send(path, body)
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();
        Number id = JsonPath.read(response, "$.id");
        return id.longValue();
    }
}
