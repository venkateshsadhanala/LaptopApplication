package com.example.LaptopApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.LaptopApplication.dao.LaptopEntity;
import com.example.LaptopApplication.service.LaptopServiceImpl;

@RestController
@RequestMapping("/laptop")
public class LaptopController {

	@Autowired
	private LaptopServiceImpl impl;

	@PostMapping("/posting")
	public ResponseEntity<LaptopEntity> createData(@RequestBody LaptopEntity entity) {
		LaptopEntity data = impl.createData(entity);
		return new ResponseEntity<LaptopEntity>(data, HttpStatus.OK);
	}

	@GetMapping("/getall")
	public List<LaptopEntity> getAllData() {
		List<LaptopEntity> allData = impl.getAllData();
		return allData;
	}

	@GetMapping("/getting/{id}")
	public ResponseEntity<LaptopEntity> getData(@PathVariable Integer id) {
		LaptopEntity data = impl.getData(id);
		return new ResponseEntity<LaptopEntity>(data, HttpStatus.OK);
	}

	@PutMapping("/putting/{id}")
	public ResponseEntity<LaptopEntity> updateData(@RequestBody LaptopEntity entity, @PathVariable Integer id) {
		LaptopEntity updateData = impl.updateData(entity, id);
		return new ResponseEntity<LaptopEntity>(updateData, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public void DeleteData(@PathVariable Integer id) {
		impl.DeleteData(id);
	}
}
