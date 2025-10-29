/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.matricula.hexagonal.adaptadores.salida;

import com.matricula.hexagonal.dominio.Matricula;
import com.matricula.hexagonal.puertos.salida.MatriculaRepositorio;
import java.util.ArrayList;
import java.util.List;
public class MatriculaRepositorioEnMemoria implements MatriculaRepositorio {

    private final List<Matricula> dbMatriculas = new ArrayList<>();

    @Override
    public void guardar(Matricula m) {
        dbMatriculas.add(m);
        System.out.println("ADAPTADOR DE SALIDA: Matricula guardada en memoria: " 
                + m.toString()); 
    }
    
    
    public List<Matricula> obtenerTodas() {
        return dbMatriculas;
    } 
}
