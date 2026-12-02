package com.maab.curso.springboot.webapp.springboot_web;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

/**
 * Clase de configuración encargada de registrar archivos de propiedades personalizados.
 * 
 * Función principal:
 * Por defecto, Spring Boot solo lee 'application.properties'. Esta clase le indica al
 * contenedor de Spring que también debe cargar variables desde archivos adicionales
 * para poder inyectarlas en cualquier componente usando @Value o Environment.
 * 
 * Ventajas:
 * 1. Mantiene ordenado el proyecto separando configuraciones por tema.
 * 2. Permite aislar archivos con datos sensibles (claves, tokens) para ignorarlos en Git.
 */
//@Configuration // Indica a Spring que esta clase contiene configuraciones y debe cargarse al iniciar la app.
//@PropertySources({ // Contenedor que permite registrar uno o varios archivos de propiedades externos.
    
    // Busca 'values.properties' en src/main/resources (classpath) y carga sus variables en memoria.
    // Nota: Se agrega encoding = "UTF-8" para soportar correctamente tildes y caracteres como la 'ñ'.


@Configuration 
@PropertySources ({
    @PropertySource (value = "classpath:values.properties", encoding= "UTF-8")

})

public class ValuesConfig {




}
