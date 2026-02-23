package com.ddlab.rnd;

import java.net.URI;
import java.net.URISyntaxException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.ddlab.rnd.client.AnotherEmpFeignClient;
import com.ddlab.rnd.service.EmpServiceImpl;
import com.ddlab.rnd.vo.Employee;

@Component
public class AutoRun {
	
	@Autowired
	private EmpServiceImpl empService;
	
	@Autowired
	private AnotherEmpFeignClient feignClient;
	
	public void showEmp() {
		empService.showEmpById(123);
	}
	
	public void createEmp() {
		Employee emp = new Employee(12345, "Vidya", "Permanent", new String[] {"Admin"});
		empService.createEmpInfo(emp);
	}
	
	public void updateEmpSal() {
		Employee emp = new Employee(12345, "Vidya", "Permanent", new String[] {"Admin"});
		empService.updateEmpSalary(emp);
	}
	
	public void deteEmpInfo() {
		Employee emp = new Employee(12345, "Vidya", "Permanent", new String[] {"Admin"});
		empService.deleteEmpInfo(emp);
	}
	
	private void showEmpObject() {
		URI baseURI = URI.create("http://localhost:8081/sample");
		Employee emp = feignClient.getEmpByIdAsObject(baseURI, 123);
		System.out.println("Emp Resonse as Object: " + emp);
	}
	
	public void createEmpInfo() {
		Employee emp = new Employee(12345, "Vidya", "Permanent", new String[] {"Admin"});
		URI baseURI = URI.create("http://localhost:8081/sample");
		String response = feignClient.createEmpInfo(baseURI, emp);
		System.out.println("Response : "+response);
	}
	
	@EventListener(ApplicationReadyEvent.class)
	public void run() {
		System.out.println("Application started running ...");
//		showEmp();
//		createEmp();
//		updateEmpSal();
//		deteEmpInfo();
		
//		showEmpObject();
		createEmpInfo();
	}

}
