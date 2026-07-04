import { Role } from './role';

export interface User {
  id: number;
  firstName: string;
  lastName: string;
  fullName: string;
  email: string;
  roleLabel: Role.roleLabel;
  roleLevel: Role.level;
}
