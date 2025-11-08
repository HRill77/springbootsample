package com.example.creditrack.repository;

import org.springframework.stereotype.Repository;

import com.example.creditrack.model.Employee;

import org.springframework.data.jpa.repository.JpaRepository;

//interface extends JpaRepository to provide CRUD operations for Employee entity
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
