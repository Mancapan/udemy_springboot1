package com.maab.springboot.di.app.springboot_di.repositories;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Repository;

import com.maab.springboot.di.app.springboot_di.models.Product;

import tools.jackson.databind.ObjectMapper;

// @Repository indica a Spring que esta clase maneja el acceso a datos (opcional si la registras con @Bean)
@Primary
@Repository("productRepositoryJson")
public class ProductRepositoryJson implements IProductRepository {

    private List<Product> list;

    /**
     * Constructor: Se ejecuta una sola vez al crear el objeto.
     * Lee el archivo JSON y transforma su contenido en una lista de objetos Product.
     */
    public ProductRepositoryJson() {
        // 1. Apunta al archivo ubicado en src/main/resources/json/product.json
        Resource resource = new ClassPathResource("json/product.json");
        
        // 2. ObjectMapper (de la librería Jackson) convierte texto JSON a objetos Java
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            // 3. Lee el archivo, lo mapea a un arreglo (Product[]) y lo convierte a List<Product>
            // Nota: Se usa getInputStream() en lugar de getFile() para evitar fallos al empaquetar en .jar
            list = Arrays.asList(objectMapper.readValue(resource.getInputStream(), Product[].class));
        } catch (IOException e) {
            // Captura errores si el archivo no existe o el JSON tiene mal formato
            e.printStackTrace();
        }
    }

    // Devuelve todos los productos cargados desde el JSON
    @Override
    public List<Product> findAll() {
        return list;
    }

    // Busca un producto por ID filtrando la lista en memoria
    @Override
    public Product findById(Long id) {
        return list.stream()
                .filter(p -> p.getId().equals(id)) // Filtra el que coincida con el ID
                .findFirst()                       // Toma el primero que encuentre
                .orElse(null);                     // Si no existe, devuelve null (o puedes lanzar excepción)
    }
}
