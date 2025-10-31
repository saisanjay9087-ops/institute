package com.institute.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.institute.model.Institute;
import com.institute.service.InstituteService;

@RestController
public class InstituteController {
	@Autowired
	private InstituteService instituteService;

	@GetMapping("/{id}")
	public Institute getin(@PathVariable int id) {
	return	instituteService.get(id);

	}

	@PutMapping("/{id}")
	public Institute putin(@PathVariable int id,@RequestBody Institute institute) {
		return instituteService.put(id,institute);

	}

	@PostMapping("/")
	public Institute postin(@RequestBody Institute institute) {
		return instituteService.post(institute);

	}

	@DeleteMapping("/{id}")
	public String deletein(@PathVariable int id) {
		instituteService.delete(id);
		return "Delete sucess";
		

	}
	@GetMapping("/sanjay")
	public String getName() {
		return "sucesss";
	}
}
