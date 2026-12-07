package com.maab.springboot.di.app.springboot_di.services;
import java.util.List;

import com.maab.springboot.di.app.springboot_di.models.Product;

public interface IProductService {

public  List<Product>findAll();
public Product findById(Long id);


}
