package com.hasitha.employeemanagement.repository;

import com.hasitha.employeemanagement.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository layer: talks to the database.
 * JpaRepository already gives save, findAll, findById, delete, etc.
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
