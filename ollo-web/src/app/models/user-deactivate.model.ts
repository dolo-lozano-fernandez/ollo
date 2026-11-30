import { Role } from "./create-user-request.model";

export interface UserDeactivate {
  username: string;
  fullName: string;
  role: Role;
}
