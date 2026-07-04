export type LoanStatus =
  | 'PENDING'
  | 'APPROVED'
  | 'REJECTED'
  | 'ONGOING'
  | 'COMPLETED'
  | 'CANCELLED';

export interface Loan {
  loanId: number;
  requestDate: string;       // ISO
  approvalDate?: string;
  plannedStart: string;      // ISO
  loanDate?: string;
  dueDate?: string;
  returnDate?: string;
  reason?: string;
  returnCondition?: string;
  status: LoanStatus;
  equipment: Equipment;
  manager?: User;
  borrower: User;
}
