package com.demo.spring.services;

import com.demo.spring.entity.Emp;
import com.demo.spring.exceptions.EmpFoundException;
import com.demo.spring.exceptions.EmpNotFoundException;
import com.demo.spring.repositories.EmpRepository;
import org.springframework.stereotype.Service;

import java.lang.annotation.Target;
import java.util.List;
import java.util.Optional;

@Service
public class EmpService {
    //inject the rep into the service and service into controller
    private EmpRepository empRepository;

    public EmpService(EmpRepository empRepository) {
        this.empRepository = empRepository;
    }

    public List<Emp> getAllEmps() {
        return this.empRepository.findAll();
    }

    public Emp getOneEmp(Integer id) {
        Optional<Emp> empOp = empRepository.findById(id);
        if (empOp.isPresent()) {
            return empOp.get();
        } else {
//            throw new RuntimeException("""
//                    {"status": "Emp Not Found"}
//                    """);
            throw new EmpNotFoundException("Emp with the Id " + id + " Not Found");
        }
    }

    public Emp save(Emp e) {
        if (empRepository.existsById(e.getEmpid())) {
            throw new EmpFoundException("Emp exists in database");
        } else {
            return empRepository.save(e);
        }
    }

    public Emp empUpdate(Integer id, Emp e) {
        Optional<Emp> empOp = empRepository.findById(id);
        if (empOp.isEmpty()) {
            throw new EmpFoundException("Emp does not exists in database");
        } else {
            e.setEmpid(id);
            return empRepository.save(e);
        }
    }

    public void empDelete(Integer id) {
        if (empRepository.existsById(id)) {
            empRepository.deleteById(id);
        } else {
            throw new EmpFoundException("Emp does not exists in database");
        }
    }
    public Emp partialUpdate(Integer id, Emp partialEmp) {
        Emp targetEmp = empRepository.findById(id).orElseThrow(() -> new EmpNotFoundException("Emp not found"));
        if (partialEmp.getName() != null) {
            targetEmp.setName(partialEmp.getName());
        }
        if (partialEmp.getSalary() != 0.0) {
            targetEmp.setSalary(partialEmp.getSalary());
        }
        if (partialEmp.getCity() != null) {
            targetEmp.setCity(partialEmp.getCity());
        }

        return empRepository.save(targetEmp);
    }
}
