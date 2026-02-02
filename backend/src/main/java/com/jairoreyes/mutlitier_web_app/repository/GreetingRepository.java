package com.jairoreyes.mutlitier_web_app.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.jairoreyes.mutlitier_web_app.entity.Greeting;

@Repository
public interface GreetingRepository extends CrudRepository<Greeting, Integer> {
}