package com.maab.springboot.di.app.springboot_di.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import com.maab.springboot.di.app.springboot_di.models.Product;
import com.maab.springboot.di.app.springboot_di.repositories.IProductRepository;

// @Service registra esta clase como un componente de lógica de negocio en el contenedor de Spring
@Service
public class ProductServiceImpl implements IProductService {

    // Inyecta automáticamente una instancia del repositorio sin usar 'new'
    @Autowired
    // Especifica exactamente qué implementación de IProductRepository usar (en caso de haber varias)
   // @Qualifier("productRepositoryFoo")
    private IProductRepository repository;

    @Autowired
    private Environment environment;

    /*
     * Alternativa recomendada: Inyección de dependencias por constructor (no requiere @Autowired).
     *
     * public ProductServiceImpl(@Qualifier("productRepositoryFoo") IProductRepository repository) {
     *     this.repository = repository;
     * }
     */

    /**
     * Devuelve todos los productos aplicando un 25% de aumento al precio,
     * respetando el principio de inmutabilidad (sin alterar los objetos originales).
     */
    @Override
    public List<Product> findAll() {
        return repository.findAll().stream() // Convierte la lista en un flujo (Stream) para procesarla
                .map(p -> {
                    // Calcula el nuevo precio sumando un 25%
                    Double priceTax = p.getPrice() * environment.getProperty("config.price.tax", Double.class);
                    
                    // Clona el producto original para mantener la inmutabilidad.
                    // Se hace cast a (Product) porque clone() devuelve un Object genérico.
                    Product newProd = (Product) p.clone();
                    
                    // Asigna el precio con impuesto (convertido a Long) solo a la copia
                    newProd.setPrice(priceTax.longValue());
                    
                    return newProd;
                })
                // Recopila los productos clonados y modificados en una nueva lista
                .collect(Collectors.toList());
    }

    /**
     * Busca un producto por su ID delegando la consulta directamente al repositorio
     * sin aplicar modificaciones de precio.
     */
    @Override
    public Product findById(Long id) {
        return repository.findById(id);
    }
}
