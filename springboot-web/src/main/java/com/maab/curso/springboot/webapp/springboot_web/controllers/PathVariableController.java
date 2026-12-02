package com.maab.curso.springboot.webapp.springboot_web.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maab.curso.springboot.webapp.springboot_web.models.User;
import com.maab.curso.springboot.webapp.springboot_web.models.dto.ParamDto;


@RestController 
@RequestMapping("/api/var") 
public class PathVariableController {


//inyeccion de valores desde application properties.
@Value("${config.username}")
private String username;

@Value("${config.message}")
private String message;

@Value("${config.listOfValues}")
private String[] listOfValues;

@Value("${config.code}")
private Integer code;

/*
El símbolo # activa SpEL (Spring Expression Language), 
el lenguaje de expresiones de Spring, y es obligatorio para que Spring 
interprete el texto como un Map real y no como un simple String.

*/
@Value ("#{${config.valuesMap}}")
private Map<String,Object> valuesMap;

// 1. ${config.valuesMap}: Resuelve la propiedad desde el archivo .properties (trae todo el mapa).
// 2. #{ ... .product}: Activa SpEL (Spring Expression Language) para navegar dentro del mapa 
//    y extraer únicamente el valor asociado a la clave 'product' como un String.

@Value ("#{${config.valuesMap}.product}")
private String product;

// Hace lo mismo que arriba, pero extrae la clave 'price' y SpEL la convierte 
// automáticamente al tipo de dato numérico Long (sin necesidad de hacer parseo manual).
@Value ("#{${config.valuesMap}.price}")
private Long price;



@Autowired 
private  Environment environment;




@GetMapping("/baz/{message}")
public ParamDto baz(@PathVariable String message){

        ParamDto param = new ParamDto();
        param.setMessage(message);
        return param;
}

//ejemplo con Map
@GetMapping("/mix/{product}/{id}")
public Map<String,Object> mixPathVar(@PathVariable String product,@PathVariable Long id ){

Map<String, Object> json = new HashMap<>();
json.put("product", product);
json.put("id", id);

return json;
}

@PostMapping("/create")
public User create(@RequestBody User user) {
return user;
 
}

@GetMapping ("/values")
public Map<String, Object> values(){
 Map <String,Object> json = new HashMap<>();
        json.put("username",username);
        json.put("code",code);
         json.put("code2-enviroment",Integer.valueOf(environment.getProperty("config.code")));//covertir string en entero
         json.put("message",message);
        json.put("message2-enviroment",environment.getProperty("config.message"));
         json.put("listOfValues",listOfValues);
         json.put("valuesMap",valuesMap);
         json.put("product",product);
        json.put("price",price);
        return  json;
}


}
