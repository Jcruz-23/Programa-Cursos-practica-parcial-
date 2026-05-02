import java.io.*;
import java.util.*;

public class Contenido {
    private
    Fecha entrega;
    String tituloContenido;

    public
    Contenido(){
        entrega = new Fecha();
        tituloContenido = "";
    }
    Contenido(int dia, int mes, String tituloContenido){
        this.entrega = new Fecha(dia, mes);
        this.tituloContenido = tituloContenido;
    }

    void setEntrega(int dia, int mes){
        entrega.setDia(dia);
        entrega.setMes(mes);
    }

    void setTituloContenido(String tituloContenido){
        if(tituloContenido == null) throw new NullPointerException("Error: El titulo no puede ser null");
        this.tituloContenido = tituloContenido;
    }

    public Fecha getEntrega() {
        return entrega;
    }

    public String getTituloContenido() {
        return tituloContenido;
    }
    
}