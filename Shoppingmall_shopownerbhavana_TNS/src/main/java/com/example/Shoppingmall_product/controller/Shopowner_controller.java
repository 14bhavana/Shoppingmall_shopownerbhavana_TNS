package com.example.Shoppingmall_product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Shoppingmall_product.entity.Shopowner_entity;
import com.example.Shoppingmall_product.service.Shopowner_service;

@RestController
public class Shopowner_controller {
	@Autowired
private Shopowner_service ss;
@PostMapping("/add")
public Shopowner_entity registershopowner(@RequestBody Shopowner_entity s) {
	return ss.registershopowner(s);
}
@GetMapping("/getshopowner")
public List<Shopowner_entity> getshopowner() {
	return ss.getshopowner();
}
@DeleteMapping("/deleteshopowner/{id}")
public void deleteshopowner(@PathVariable("id") Long id) { 
 ss.deleteshopowner(id);
}
}
