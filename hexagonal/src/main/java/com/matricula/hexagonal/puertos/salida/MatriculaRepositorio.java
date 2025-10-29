/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */


/**
 *
 * @author PC
 */
package com.matricula.hexagonal.puertos.salida;
import com.matricula.hexagonal.dominio.Matricula;

public interface MatriculaRepositorio {
    
    void guardar(Matricula m);
}