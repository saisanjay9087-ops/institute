package com.institute.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.institute.model.Institute;
import com.institute.repository.InstituteRepository;

@Service
public class InstituteService {
	
	@Autowired
	InstituteRepository instituteRepository;
	
	public Institute post(Institute institute) {
		return instituteRepository.save(institute);
		
	}
	public Institute get(int id) {
		Institute institute = instituteRepository.findById(id).orElse(null);
		return institute;
	}
	public Institute put(int id,Institute institute) {
		Institute updated=get(id);
		updated.setColor(institute.getColor());
		updated.setName(institute.getName());
	return	instituteRepository.save(updated);
		
		
	}
	public void delete(int id) {
		instituteRepository.deleteById(id);
		
	}
	
	

}
