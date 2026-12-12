export interface StallRequest {
  code: string;
  description: string | null;
  memberId: number | null;
}

export interface Stall extends StallRequest {
  id: number;
  ownerType: 'MEMBER' | 'ASSOCIATION';
  ownerName: string;
}
