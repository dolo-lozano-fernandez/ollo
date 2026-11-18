
export type Role = 'OPERATOR' | 'SUPERVISOR' | 'ADMIN' ;

export interface CreateUserRequest {
  userName: string;
  password: string;
  fullName: string;
  role: Role;
}
