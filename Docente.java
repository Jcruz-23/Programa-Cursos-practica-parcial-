import java.io.*;
import java.util.*;

public class Docente extends Persona {
    private
    ArrayList<Curso> cursos;
    Boolean admin;
    Scanner terminal = new Scanner(System.in);

    public
    Docente(){
        super();
        cursos = new ArrayList<Curso>();
        admin = false;
    }
    Docente(int dni, int edad, String nombre){
        super(dni, edad, nombre);
        cursos = new ArrayList<Curso>();
        admin = false;
    }

    void setAdmin(){
        if(admin == false) this.admin = true;
        if(admin == true) this.admin = false;            
    }

    void setCurso(Curso curso){
        cursos.add(curso);
    }   
}