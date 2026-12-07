package com.maab.springboot.di.app.springboot_di.repositories;
import java.util.List;

import com.maab.springboot.di.app.springboot_di.models.Product;

public interface IProductRepository {

List <Product> findAll();
Product findById(Long id);




}
