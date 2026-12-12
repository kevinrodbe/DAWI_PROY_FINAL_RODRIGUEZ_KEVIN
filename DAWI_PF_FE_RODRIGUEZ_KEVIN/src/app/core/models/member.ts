export interface MemberRequest {
  documentNumber: string;
  firstName: string;
  lastName: string;
  phone: string | null;
  email: string | null;
}

export interface Member extends MemberRequest {
  id: number;
}
