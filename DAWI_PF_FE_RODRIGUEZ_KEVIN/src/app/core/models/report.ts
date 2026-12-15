import { Debt } from './debt';
import { Payment } from './payment';

export interface ConceptTotal {
  conceptName: string;
  total: number;
}

export interface DailyCashReport {
  date: string;
  total: number;
  totalsByConcept: ConceptTotal[];
  payments: Payment[];
}

export interface MemberDebt {
  memberId: number;
  memberName: string;
  total: number;
  items: Debt[];
}

export interface DebtReport {
  total: number;
  members: MemberDebt[];
}
