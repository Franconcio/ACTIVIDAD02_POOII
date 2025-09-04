/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad02_pooii;

import java.util.Random;

public class Docente extends Persona {
    private String codigoDocente;
    private String facultadDocente;

    public Docente(String dni, String nombre, String apellido, String codigoDocente, String facultadDocente){
        super(dni, nombre, apellido);
        this.codigoDocente = codigoDocente;
        this.facultadDocente = facultadDocente;
    }

    public void calificarCurso(Curso curso){
        Random r = new Random();
        int nota = r.nextInt(20) + 1;  
        System.out.println("Nota para " + curso.getNombreCurso() + ": " + nota);
    }
}
