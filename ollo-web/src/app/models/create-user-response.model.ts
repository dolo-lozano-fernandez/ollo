export type Role = 'OPERATOR' | 'SUPERVISOR' | 'ADMIN' ;

export interface CreateUserResponse {
  userName: string;
  fullName: string;
  role: Role;
}
