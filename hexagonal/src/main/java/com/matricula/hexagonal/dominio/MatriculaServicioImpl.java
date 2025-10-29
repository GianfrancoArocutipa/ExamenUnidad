/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author PC
 */

package com.matricula.hexagonal.dominio;
import com.matricula.hexagonal.puertos.entrada.MatriculaServicio;
import com.matricula.hexagonal.puertos.salida.MatriculaRepositorio;


public class MatriculaServicioImpl implements MatriculaServicio { 
    
    
    private final MatriculaRepositorio repositorio;

    public MatriculaServicioImpl(MatriculaRepositorio repositorio) {
        this.repositorio = repositorio; // 
    }

    @Override
    public void registrarMatricula(Matricula m) { 
        System.out.println("DOMINIO/SERVICIO: Validando y procesando matricula...");
        
        
        if (m.getCodigoEstudiante().isEmpty() || m.getCodigoCurso().isEmpty()) {
            System.err.println("Error: Datos de matricula incompletos.");
            return;
        }
        
        repositorio.guardar(m);
        System.out.println("DOMINIO/SERVICIO: Matricula registrada con exito.");
    }
}