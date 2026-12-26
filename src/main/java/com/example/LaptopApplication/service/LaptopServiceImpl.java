package com.example.LaptopApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.LaptopApplication.dao.LaptopEntity;
import com.example.LaptopApplication.repo.LaptopRepo;

@Service
public class LaptopServiceImpl implements LaptopService {

	@Autowired
	private LaptopRepo repo;

	@Override
	public LaptopEntity createData(LaptopEntity entity) {
		LaptopEntity save = repo.save(entity);
		return save;
	}

	@Override
	public List<LaptopEntity> getAllData() {
		List<LaptopEntity> all = repo.findAll();
		return all;
	}

	@Override
	public LaptopEntity getData(Integer id) {
		Optional<LaptopEntity> byId = repo.findById(id);
		if (byId.isEmpty()) {
			throw new RuntimeException("Data not found");
		}
		LaptopEntity laptopEntity = byId.get();
		return laptopEntity;
	}

	@Override
	public LaptopEntity updateData(LaptopEntity entity, Integer id) {
		Optional<LaptopEntity> byId = repo.findById(id);
		if (byId.isPresent()) {
			LaptopEntity laptopEntity = byId.get();

			if (entity.getName() != null && !(entity.getName().isEmpty())) {
				laptopEntity.setName(entity.getName());
			}
			if (entity.getAddress() != null && !(entity.getAddress().isEmpty())) {
				laptopEntity.setAddress(entity.getAddress());
			}
			if (entity.getEmail() != null && !(entity.getEmail().isEmpty())) {
				laptopEntity.setEmail(entity.getEmail());
			}
			if (entity.getStreet() != null && entity.getStreet().isEmpty()) {
				laptopEntity.setStreet(entity.getStreet());
			}
			if (entity.getVillage() != null && !(entity.getVillage().isEmpty())) {
				laptopEntity.setVillage(entity.getVillage());
			}
			if (entity.getPhno() != null && !(entity.getPhno().isEmpty())) {
				laptopEntity.setPhno(entity.getPhno());
			}
			return repo.save(laptopEntity);
		}
		throw new RuntimeException("Data not found");
	}

	@Override
	public void DeleteData(Integer id) {
		repo.deleteById(id);
	}

}
