package com.example.LaptopApplication.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.LaptopApplication.dao.LaptopEntity;

@Repository
public interface LaptopRepo extends JpaRepository<LaptopEntity, Integer> {

}
