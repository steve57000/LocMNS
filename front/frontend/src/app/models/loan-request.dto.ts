export interface LoanRequestDto {
  equipmentId: number;
  plannedStart: string;  // ISO
  dueDate: string;       // ISO
  reason?: string;
}
