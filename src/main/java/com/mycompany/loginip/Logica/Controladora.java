/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.loginip.Logica;

import com.mycompany.loginip.Persistencia.ControladoraPersistencia;
import java.util.List;

/**
 *
 * @author massi
 */
public class Controladora {
    ControladoraPersistencia controlPersis = new ControladoraPersistencia();
    
    

    public boolean validarUsuario(String usuario, String password) {
        boolean result = false;
        List<User> listaUsuario = controlPersis.traerUsuarios();
        for(User u : listaUsuario){
            if(u.getNameUser().equals(usuario) && u.getPassUser().equals(password)){
               return result = true;
            }
        }
        
        return result;
    }

    
}
