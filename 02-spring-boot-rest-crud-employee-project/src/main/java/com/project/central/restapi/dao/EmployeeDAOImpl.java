package com.project.central.restapi.dao;

import com.project.central.restapi.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public class EmployeeDAOImpl implements EmployeeDAO{

    private EntityManager entityManager;


    @Autowired
    public EmployeeDAOImpl(EntityManager theEntityManager) {
        entityManager = theEntityManager;
    }


// Methods----------------------------------------------------------------
    @Override
    public List<Employee> findAll() {
        // create a query
        TypedQuery<Employee> theQuery = entityManager.createQuery("FROM Employee", Employee.class);

        // execute query and get result list
        List<Employee> employees = theQuery.getResultList();

        // return the results
        return  employees;
    }

    @Override
    public Employee findById(int theId) {
        // get employee
        Employee employee = entityManager.find(Employee.class, theId);

        //return employee.
        return employee;
    }

    @Override
    // works as both save and update
    public Employee save(Employee theEmployee) {
        // save employee
        Employee employee = entityManager.merge(theEmployee);  // if id==0 then insert or save else update

        // return employee
        return employee;
    }

    @Override
    public void deleteById(int theId) {

        // find by id
        Employee theEmployee = entityManager.find(Employee.class ,theId);

        // now remove
        entityManager.remove(theEmployee);

    }
}
