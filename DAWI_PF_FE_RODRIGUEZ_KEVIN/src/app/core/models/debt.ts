export type DebtStatus = 'PENDING' | 'PAID';

export type BulkTarget = 'ALL_MEMBERS' | 'ALL_MEMBER_STALLS' | 'SELECTED_STALLS';

export interface Debt {
  id: number;
  conceptId: number;
  conceptName: string;
  memberId: number;
  memberName: string;
  stallId: number | null;
  stallCode: string | null;
  period: string;
  amount: number;
  status: DebtStatus;
  createdAt: string;
}

export interface DebtFilter {
  memberId: number | null;
  status: DebtStatus | null;
}

export interface DebtRequest {
  conceptId: number;
  memberId: number | null;
  stallId: number | null;
  period: string;
  amount: number;
}

export interface BulkDebtRequest {
  conceptId: number;
  period: string;
  amount: number;
  target: BulkTarget;
  stallIds: number[];
}

export interface BulkDebtResult {
  created: number;
  skipped: number;
}
