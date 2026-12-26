package com.example.LaptopApplication.service;

import java.util.List;

import com.example.LaptopApplication.dao.LaptopEntity;

public interface LaptopService {

	public LaptopEntity createData (LaptopEntity entity);
	
	public List<LaptopEntity> getAllData();
	
	public LaptopEntity getData(Integer id);
	
	public LaptopEntity updateData (LaptopEntity entity, Integer id);
	
	public void DeleteData(Integer id);
}
