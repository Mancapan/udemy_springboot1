package com.maab.curso.springboot.di.factura.springboot_difactura.models;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;


/**
 * 1. @Component: Le indica a Spring que administre esta clase como un Bean,
 *    permitiendo inyectarla en otras clases (ej. con @Autowired) sin usar 'new Invoice()'.
 * 
 * 2. @RequestScope: Define que el ciclo de vida de este objeto dura solo una petición HTTP.
 *    Spring crea una factura nueva y limpia por cada consulta web y la destruye al responder,
 *    evitando que los datos de distintos usuarios se mezclen.
 * 
 * 3. @JsonIgnoreProperties: Al usar @RequestScope, Spring envuelve esta clase en un Proxy
 *    que agrega atributos técnicos ocultos ("targetSource", "advisors"). Esta anotación
 *    le dice a Jackson que ignore esos campos internos para evitar errores al convertir
 *    el objeto a JSON en el controlador.
 */

@Component
@RequestScope
@JsonIgnoreProperties({"targetSource","advisors"})
public class Invoice {

@Autowired   
private Client client;

@Value("${invoice.description.office}")
private String description;

@Autowired
private List<Item>items;


//ciclos de vida componente 
@PostConstruct
public void init(){
System.out.println("Creando el componente de la Factura");
client.setName(client.getName().concat(" choritzha"));
description = description.concat(" del Cliente");

}

@PreDestroy
public void destroy(){
System.out.println("Destruyendo el compomente o Bean invoice!");
    
}



public Client getClient() {
    return client;
}
public void setClient(Client client) {
    this.client = client;
}
public String getDescription() {
    return description;
}
public void setDescription(String description) {
    this.description = description;
}
public List<Item> getItems() {
    return items;
}
public void setItems(List<Item> items) {
    this.items = items;
} 

public int getTotal(){
return items.stream()
        .mapToInt(i -> i.getImporte())
        .sum();
}


}
