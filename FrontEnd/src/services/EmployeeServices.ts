import type { Employee } from "../model/Employee";
import axios from "../api/axios";

class EmployeeServices {
  getAll() {
    return axios.get<Employee[]>("/");
  }

  getById(id: number) {
    return axios.get<Employee>(`/${id}`);
  }

  create(data: Employee) {
    return axios.post<Employee>("/", data);
  }

  update(id: number, data: Employee) {
    return axios.put<Employee>(`/${id}`, data);
  }

  delete(id: number) {
    return axios.delete<string>(`/${id}`);
  }
}

export default new EmployeeServices();
