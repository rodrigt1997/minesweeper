package edu.pmdm.buscaminasrodrigo;

import android.view.View;

public class Casilla {
    //En el valor en el que pondremos -1 si hay una mina, 0 si está vacía o el número de minas adyacentes
    private int valor;
    //Declaramos la vista
    private View view;
    //Declaramos un boolean para saber si la casilla está señalada
    private boolean marca;


    public Casilla(){
        this.valor = 0;
        this.view = null;
        this.marca = false;
    }

    public int getValor(){
        return valor;
    }

    public void setValor(int valor){
        this.valor = valor;
    }

    public View getView(){
        return view;
    }
    public void setView(View view){
        this.view = view;
    }

    public boolean isMarca(){
        return marca;
    }
    public void setMarca(boolean marca){
        this.marca = marca;
    }
}
