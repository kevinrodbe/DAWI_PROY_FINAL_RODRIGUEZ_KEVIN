export interface ChargeConceptRequest {
  name: string;
  description: string | null;
}

export interface ChargeConcept extends ChargeConceptRequest {
  id: number;
}
