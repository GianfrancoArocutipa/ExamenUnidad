/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.matricula.hexagonal.dominio;

/**
 *
 * @author PC
 */
public class Matricula {
    private String codigoEstudiante;
    private String codigoCurso;
    private String periodo;

    public Matricula(String codigoEstudiante, String codigoCurso, String periodo) {
        this.codigoEstudiante = codigoEstudiante;
        this.codigoCurso = codigoCurso;
        this.periodo = periodo;
    }

    // Getters y Setters
    public String getCodigoEstudiante() {
        return codigoEstudiante;
    }

    public String getCodigoCurso() {
        return codigoCurso;
    }

    public String getPeriodo() {
        return periodo;
    }

    @Override
    public String toString() {
        return "Matricula{" +
                "estudiante='" + codigoEstudiante + '\'' +
                ", curso='" + codigoCurso + '\'' +
                ", periodo='" + periodo + '\'' +
                '}';
    }
}
