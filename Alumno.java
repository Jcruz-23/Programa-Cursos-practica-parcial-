import java.io.*;
import java.util.*;

public class Alumno extends Persona {
    private
    HashMap<Curso, Integer> notas;
    ArrayList<Actividad> historial;
    ArrayList<Curso> cursos; 
    
    public
    Alumno(){
        super();
        notas = new HashMap<Curso, Integer>();
        historial = new ArrayList<Actividad>();
        cursos = new ArrayList<Curso>();
    }
    Alumno(int dni, int edad, String nombre){
        super(dni, edad, nombre);
        notas = new HashMap<Curso, Integer>();
        historial = new ArrayList<Actividad>();
        cursos = new ArrayList<Curso>();
    }

    void setCurso(Curso curso){
        cursos.add(curso);
    }

    void setHistorial(Actividad actividad){
        historial.add(actividad);
    }

    void setNota(Curso curso, int nota){
        notas.put(curso, nota);
    }
    
    HashMap<Curso, Integer> getNotas(){
        return notas;
    }

    ArrayList<Actividad> getHistorial(){
        return historial;
    }
}