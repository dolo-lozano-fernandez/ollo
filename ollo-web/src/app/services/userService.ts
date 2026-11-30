import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { CreateUserRequest } from '../models/create-user-request.model';
import { CreateUserResponse } from '../models/create-user-response.model';
import { UserDeactivate } from '../models/user-deactivate.model';

@Injectable({providedIn: 'root'})
export class UserService {

  http = inject(HttpClient)

  createUser(request: CreateUserRequest):Observable<CreateUserResponse>{
   return this.http.post<CreateUserResponse>('/api/users',request);
  }

  deactivateUser(userName :string):Observable<UserDeactivate>{
    return this.http.patch<UserDeactivate>(`/api/users/${encodeURIComponent(userName)}/deactivate`,{})
  }
}
