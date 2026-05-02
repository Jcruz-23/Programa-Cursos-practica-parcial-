import java.io.*;
import java.util.*;

public class Fecha {
    private
    int dia;
    int mes;
    int año;
    
    public
    Fecha(){
        dia = 0;
        mes = 0;
        año = 2026;
    }
    Fecha(int dia, int mes){
        this.dia = dia;
        this.mes = mes; 
    }

    void setDia(int dia){
        if(dia > 31 || dia < 1) throw new IllegalArgumentException("Error: Dia invalido. Rango (1 - 31)");
        this.dia = dia;
    }
    void setMes(int mes){
        if(mes> 12 || mes < 1) throw new IllegalArgumentException("Error: Mes invalido. Rango (1 - 12)");
        this.mes = mes;
    }
}