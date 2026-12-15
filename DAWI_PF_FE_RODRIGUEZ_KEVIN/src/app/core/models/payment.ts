import { Debt } from './debt';

export interface PaymentRequest {
  memberId: number;
  debtIds: number[];
}

export interface Payment {
  id: number;
  receiptNumber: string;
  memberId: number;
  memberName: string;
  total: number;
  paidAt: string;
  items: Debt[];
}
