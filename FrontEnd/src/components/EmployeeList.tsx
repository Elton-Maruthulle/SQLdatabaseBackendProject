import { useEffect, useState } from "react";
import type { Employee } from "../model/Employee";
import EmployeeServices from "../services/EmployeeServices";

const EmployeeList = () => {
  const [employees, setEmployees] = useState<Employee[]>([]);

  useEffect(() => {
    EmployeeServices.getAll()
      .then((res) => {
        setEmployees(res.data);
      })
      .catch((e) => {
        console.error("Error fetching employees", e);
      });
  }, []);

  return (
    <>
      <h1>Employee List</h1>
      {employees.map((emp) => (
        <div key={emp.id}>
          {emp.firstName} {emp.lastName} - {emp.email}
        </div>
      ))}
    </>
  );
};

export default EmployeeList;
