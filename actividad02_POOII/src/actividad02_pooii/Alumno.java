/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad02_pooii;
import java.util.List;

public class Alumno extends Persona {
    private String codigoAlumno;
    private List<Curso> listaCursos;

    public Alumno(String codigoAlumno, String nombre, List<Curso> listaCursos){
        super("00000000", nombre, "");  // puse DNI fijo solo por rellenar
        this.codigoAlumno = codigoAlumno;
        this.listaCursos = listaCursos;
    }

    public String getCodigoAlumno(){
        return codigoAlumno;
    }

    public List<Curso> getListaCursos(){
        return listaCursos;
    }
}
