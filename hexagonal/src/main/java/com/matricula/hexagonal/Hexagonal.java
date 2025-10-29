/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.matricula.hexagonal;

/**
 *
 * @author PC
 */
import com.matricula.hexagonal.adaptadores.entrada.MatriculaControlador;
import com.matricula.hexagonal.adaptadores.salida.MatriculaRepositorioEnMemoria;
import com.matricula.hexagonal.dominio.MatriculaServicioImpl;
public class Hexagonal {

    public static void main(String[] args) {
        System.out.println("--- Inicio de Aplicacion con Arquitectura Hexagonal ---");
        
        // 1. Inicializar Adaptador de Salida (Infraestructura)
        MatriculaRepositorioEnMemoria repositorio = new MatriculaRepositorioEnMemoria();
        
        // 2. Inicializar Dominio/Servicio (Núcleo)
        // Se inyecta el Adaptador de Salida en el Puerto de Salida del Dominio
        MatriculaServicioImpl servicioDominio = new MatriculaServicioImpl(repositorio);
        
        // 3. Inicializar Adaptador de Entrada (Interfaz)
        // Se inyecta el Dominio/Servicio en el Puerto de Entrada del Adaptador
        MatriculaControlador controlador = new MatriculaControlador(servicioDominio);
        
        // --- Ejecución y Prueba --- [cite: 63]
        
        // Prueba 1: Registro de matrícula 
        controlador.registrarMatricula("E001", "CSI301", "2025-II"); // [cite: 63]
        
        // Prueba 2: Otro registro de matrícula
        controlador.registrarMatricula("E002", "CSI302", "2025-II"); // [cite: 63]
        
        System.out.println("\n--- Resumen de Matriculas (Simulacion de la DB) ---");
        repositorio.obtenerTodas().forEach(System.out::println);
        System.out.println("-----------------------------------------------------");
    }
}
