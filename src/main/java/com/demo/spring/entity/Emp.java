package com.demo.spring.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="EMPLOYEE")
public class Emp {

    @Id
    @Column(name = "EMPNO")
    private Integer empid;
    private String name;

    @Column(name = "ADDRESS")
    private String city;
    private Double salary;

    @Column(name = "DNO")
    private Integer deptNo;

    public Emp() {
    }

    public Emp(Integer empid, String name, String city, Double salary, Integer deptNo) {
        this.empid = empid;
        this.name = name;
        this.city = city;
        this.salary = salary;
        this.deptNo = deptNo;
    }

    public Integer getEmpid() {
        return empid;
    }

    public void setEmpid(Integer empid) {
        this.empid = empid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Integer getDeptNo() {
        return deptNo;
    }

    public void setDeptNo(Integer deptNo) {
        this.deptNo = deptNo;
    }
}
