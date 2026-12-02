package com.maab.curso.springboot.webapp.springboot_web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// Indica a Spring que esta clase es un controlador web que maneja vistas y redirecciones
@Controller 
public class HomeController {

 /**
     * Método que intercepta las peticiones GET de las rutas principales ("", "/" y "/home")
     * y redirige o reenvía al usuario hacia la ruta "/details".
     *
     * return Instrucción de redirección (redirect) o reenvío interno (forward) hacia "/details"
     */


    
@GetMapping({"","/","/home"}) 
public String home(){


 /*
         * OPCIÓN 1: REDIRECT (Redirección externa - Código HTTP 302)
         * - Navegador: La URL en la barra de direcciones CAMBIA a "/details".
         * - Peticiones: Genera 2 peticiones HTTP (el cliente vuelve a pedir "/details").
         * - Datos: Se PIERDEN los atributos guardados en el objeto Model/Request anterior.
         * - Uso ideal: Después de enviar formularios (patrón Post/Redirect/Get para evitar 
         *   reenvíos al refrescar) o para enviar al usuario a rutas externas/públicas distintas.
  */

return "redirect:/details";


 /*
         * OPCIÓN 2: FORWARD (Reenvío interno del servidor)
         * - Navegador: La URL en la barra de direcciones SE MANTIENE (ej. sigue diciendo "/home").
         * - Peticiones: Ocurre en 1 sola petición HTTP dentro del mismo servidor.
         * - Datos: SE CONSERVAN todos los atributos del Model/Request original.
         * - Uso ideal: Cuando quieres ocultar la ruta real al usuario, mantener la URL limpia 
         *   o delegar el procesamiento a otro controlador manteniendo los datos en memoria.
         */

//return "forward:/details";

}

}
