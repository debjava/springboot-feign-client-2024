package com.ddlab.rnd.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import com.ddlab.rnd.vo.Employee;

@FeignClient(name = "empInfo", url = "http://localhost:8081/sample")
public interface EmpFeignClient {

	@GetMapping(path = "/api/id/{id}")
	String getEmpByIdAsString(@PathVariable int id);

	@GetMapping(path = "/api/id/{id}")
	Employee getEmpByIdAsObject(@PathVariable int id);

	@PostMapping(path = "api/emp")
	String createEmpInfo(@RequestBody Employee emp);

	@PutMapping(path = "api/sal")
	String updateEmpSal(@RequestBody Employee emp, 
			@RequestHeader(value = "key", required = false) String key,
			@RequestHeader(value = "org", required = false) String org);

	@DeleteMapping(path = "api/empinfo")
	String deleteEmpInfo(@RequestBody Employee emp, 
			@RequestHeader(value = "key", required = false) String key,
			@RequestHeader(value = "org", required = false) String org);

}
