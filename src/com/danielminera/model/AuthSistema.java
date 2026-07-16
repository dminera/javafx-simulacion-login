/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.danielminera.model;
import java.util.ArrayList;


public class AuthSistema {
  


    private ArrayList<Usuario> usuarios;

    public AuthSistema() {
        usuarios = new ArrayList<>();

        usuarios.add(new Usuario("admin", "1234", "Administrador", Rol.ADMIN));
        usuarios.add(new Usuario("daniel", "2026", "Daniel Minera", Rol.USER));
        usuarios.add(new Usuario("usuario", "kinal", "Usuario Prueba", Rol.USER));
    }

    public Usuario login(String user, String pass) {

        for (Usuario u : usuarios) {

            if (u.getNombreUsuario().equals(user)
                    && u.getPassword().equals(pass)) {

                return u;
            }

        }

        return null;
    }

}
    

