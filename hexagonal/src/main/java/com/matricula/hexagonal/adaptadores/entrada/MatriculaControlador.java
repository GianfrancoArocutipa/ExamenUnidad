/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.matricula.hexagonal.adaptadores.entrada;
import com.matricula.hexagonal.dominio.Matricula;
import com.matricula.hexagonal.puertos.entrada.MatriculaServicio;

public class MatriculaControlador { // 
    
    private final MatriculaServicio servicio;

    public MatriculaControlador(MatriculaServicio servicio) {
        this.servicio = servicio;
    }

    public void registrarMatricula(String estudiante, String curso, String periodo) {
        System.out.println("\nADAPTADOR DE ENTRADA: Solicitud de registro de matricula recibida.");
        
        Matricula nuevaMatricula = new Matricula(estudiante, curso, periodo);

        servicio.registrarMatricula(nuevaMatricula); 
    }
}