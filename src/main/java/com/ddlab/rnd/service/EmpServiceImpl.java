package com.ddlab.rnd.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ddlab.rnd.client.EmpFeignClient;
import com.ddlab.rnd.vo.Employee;

@Service
public class EmpServiceImpl {
	
	@Autowired
	private EmpFeignClient empClient;
	
	public void showEmpById(int id) {
		String response = empClient.getEmpByIdAsString(id);
		System.out.println("Emp By Id Response: "+response);
		
		Employee emp = empClient.getEmpByIdAsObject(id);
		System.out.println("Emp Resonse as Object: "+emp);
	}
	
	public void createEmpInfo(Employee emp) {
		String response = empClient.createEmpInfo(emp);
		System.out.println("Response : "+response);
	}
	
	public void updateEmpSalary(Employee emp) {
		String orgHeader = "org";
		String keyHeader = "someKey";
		String response = empClient.updateEmpSal(emp,keyHeader, orgHeader);
		System.out.println("Response : "+response);
	}
	
	public void deleteEmpInfo(Employee emp) {
		String orgHeader = "org";
		String keyHeader = "someKey";
		String response = empClient.deleteEmpInfo(emp,keyHeader, orgHeader);
		System.out.println("Response : "+response);
	}

}
