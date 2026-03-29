package com.demo.spring.controllers;


import com.demo.spring.entity.Emp;
import com.demo.spring.services.EmpService;
import com.demo.spring.util.ResponseMessage;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emp")
public class EmpRestController {
    private EmpService empService;

    public EmpRestController(EmpService empService) {
        this.empService = empService;
    }

//    return http response from the controller
    @GetMapping(path = "/",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Emp>> findAllEmps(){
        return ResponseEntity.ok(empService.getAllEmps());
    }

//    url in the frontend linked with the backend
    @GetMapping(path = "/{id}",produces=MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Emp> getOneEmp(@PathVariable Integer id){
        return ResponseEntity.ok(empService.getOneEmp(id));
    }

    @PostMapping(path = "/",produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Emp> storeEmp(@RequestBody Emp e){
//        jackson will convert that json into employee object
//        going as a text and submitted to the spring framework
//        spring request the method bdy and gave it to the jackson
//        receives json and consumes
//        then accept it
        return ResponseEntity.ok(empService.save(e));
    }

    @PutMapping(path = "/update/{id}",produces = MediaType.APPLICATION_JSON_VALUE,consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Emp> updateEmp(@PathVariable Integer id,
                                         @RequestBody Emp e){
        Emp updatedEmp = empService.empUpdate(id, e);
        return ResponseEntity.ok(updatedEmp);
    }

    @DeleteMapping(path = "/delete/{id}",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseMessage> deleteEmp(@PathVariable Integer id){
        empService.empDelete(id);
        return ResponseEntity.ok(new ResponseMessage("emp deleted"));
    }
    @PatchMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Emp> updateEmpPartially(@PathVariable Integer id, @RequestBody Emp emp){
        return ResponseEntity.ok(empService.partialUpdate(id,emp));
    }
}
