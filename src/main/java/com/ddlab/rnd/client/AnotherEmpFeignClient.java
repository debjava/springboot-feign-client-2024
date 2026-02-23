package com.ddlab.rnd.client;

import java.net.URI;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.ddlab.rnd.vo.Employee;

@FeignClient(name = "anotherEmpClient", url = "https://this-is-a-dummy-url-or-placeholder.com")
public interface AnotherEmpFeignClient {
	
	@GetMapping(path = "/api/id/{id}")
	Employee getEmpByIdAsObject(URI baseUri, @PathVariable int id);

	@PostMapping(path = "api/emp")
	String createEmpInfo(URI baseUri, @RequestBody Employee emp);

}
