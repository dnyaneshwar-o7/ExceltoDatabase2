package com.example.demo.service;

import com.example.demo.Model.Employee;
import com.example.demo.Repository.EmployeeRespositery;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeServicelmpl {
    @Autowired
    private EmployeeRespositery employeeRespositery;
    public void savefileDatabase(InputStream file) throws IOException {
        List<Employee> employeeList =new ArrayList<>();
        Workbook workbook= WorkbookFactory.create(file);
        Sheet sheet=workbook.getSheetAt(0);

        sheet.forEach(row->{
           Employee employee =new Employee();

           if(row.getRowNum()!=0){
               employee.setEmpname(row.getCell(0).getStringCellValue());
               employee.setEmpsalary(row.getCell(1).getNumericCellValue());
               employeeList.add(employee);
           }


        });
        employeeRespositery.saveAll(employeeList);

    }
    public List<Employee> findAll(){
        return employeeRespositery.findAll();
    }
}
