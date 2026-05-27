// Q9 - JPQL query to find second highest salary
// Note: JPQL uses the @Entity name, not the class name

package com.test.sectionB.q9;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("SELECT MAX(e.salary) FROM EmployeeB9 e WHERE e.salary < (SELECT MAX(e2.salary) FROM EmployeeB9 e2)")
    Double findSecondHighestSalary();
}
