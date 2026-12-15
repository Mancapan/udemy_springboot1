package com.maab.springboot.di.app.springboot_di.services;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maab.springboot.di.app.springboot_di.models.Product;
import com.maab.springboot.di.app.springboot_di.repositories.IProductRepository;

@Service 
public class ProductServiceImpl implements IProductService{

        
@Autowired //inyeccion automatica de dependencia
private IProductRepository repository;

/*
Tambien se puede efectuar inyeccción de dependencias con un constructor sin @Autowired
public ProductServiceImpl(ProductRepositoryImpl repository){
this.repository = repository;
}
*/



   /**
     * Devuelve todos los productos aplicando un 25% de aumento al precio,
     * respetando el principio de inmutabilidad.
     * ¿Qué es la inmutabilidad aquí?
     * Significa que NO modificamos los objetos originales que vienen del repositorio.
     * En su lugar, creamos objetos nuevos con los cambios aplicados.
     */

@Override    
public  List<Product>findAll(){
return repository.findAll().stream().map(p ->{
        Double priceTax = p.getPrice()*1.25d;
        Product newProd = (Product)p.clone();// clone retorna un Object, se debe castear para retornar un objeto producto
        newProd.setPrice(priceTax.longValue());
        return newProd;
}).collect(Collectors.toList());

}

@Override 
public Product findById(Long id){
return repository.findById(id);
}



}
