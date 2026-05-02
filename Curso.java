    import java.io.*;
import java.util.*;

public class Curso {
    ArrayList<Alumno> alumnos;
    String materia;
    Docente docente;
    Fecha inicio;
    Fecha fin;
    ArrayList<Contenido> contenidos;

    Curso(){
        docente = new Docente();
        inicio = new Fecha();
        fin = new Fecha();
        alumnos = new ArrayList<Alumno>();
        contenidos = new ArrayList<Contenido>();
    }
    Curso(Docente docente, Fecha inicio, Fecha fin){
        this.docente = docente;
        this.inicio = inicio;
        this.fin = fin;
        alumnos = new ArrayList<Alumno>();
        contenidos = new ArrayList<Contenido>();    
    }

    void setDocente(Docente docente){
        this.docente = docente;
    }

    void setMateria(String materia){
        if(materia == null) throw new NullPointerException("Error: nombre de la materia no puede estar vacio");
        this.materia = materia;
    }

    void setInicio(Fecha inicio){
        this.inicio = inicio;
    }

    void setFinal(Fecha fin){
        this.fin = fin;
    }
    
    void añadirAlumno(Alumno alumno){
        alumnos.add(alumno);
    }

    void setContenidos(Contenido contenido){
        contenidos.add(contenido);
    }
    
    ArrayList<Alumno> getAlumnos(){
        return alumnos;
    }

    Docente getDocente(){
        return docente;
    }

    Fecha getFin(){
        return fin;
    }

    Fecha getInicio(){
        return inicio;
    }
}   