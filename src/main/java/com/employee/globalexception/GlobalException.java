package com.employee.globalexception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {
	@ExceptionHandler(Idnotfound.class)
	public ResponseEntity<Object> getall(Idnotfound e) {
		return new ResponseEntity<Object>(e.getMessage(), HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(Namenotfound.class)
	public ResponseEntity<Object> getall(Namenotfound e) {
		return new ResponseEntity<Object>(e.getMessage(), HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(Agenotfound.class)
	public ResponseEntity<Object> getall(Agenotfound e) {
		return new ResponseEntity<Object>(e.getMessage(), HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(Salarynotfound.class)
	public ResponseEntity<Object> getall(Salarynotfound e) {
		return new ResponseEntity<Object>(e.getMessage(), HttpStatus.NOT_FOUND);
	}
}