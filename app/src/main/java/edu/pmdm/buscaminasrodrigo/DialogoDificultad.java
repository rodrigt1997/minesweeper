package edu.pmdm.buscaminasrodrigo;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class DialogoDificultad extends DialogFragment {
    //Declaramos unas variables para los niveles de dificultad
    public static final int PRINCIPIANTE=1;
    public static final int AMATEUR=2;
    public static final int AVANZADO=3;
    //aqui hacemos referencia a la interfaz cambiarDificultadI y la instanciamos
    cambiarDificultadI cambiarDificultad;
    @NonNull
    @Override
    //este metodo crea un cuadro de dialogo
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        //aqui creo el constructor para construir el cuadro de dialogo
        AlertDialog.Builder constructor = new AlertDialog.Builder(getActivity());
        //aqui le asigno el titulo
        constructor.setTitle("Dificultad");
        //creo un radioGroup para las distintas opciones
        RadioGroup radio = new RadioGroup(getActivity());
        //creo un radioButton con la opcion "Principiante"
        RadioButton botonPrincipiante = new RadioButton(getActivity());
        //pongo el texto al boton
        botonPrincipiante.setText("Principiante");
        // genero un id a ese radioButton
        int idPrincipiante =View.generateViewId();
        //establezco el id al RadioButton
        botonPrincipiante.setId(idPrincipiante);
        //añado el radioButton al radioGroup
        radio.addView(botonPrincipiante);
        //hago de la misma manera los dos siguientes radioButton
        RadioButton botonAmateur = new RadioButton(getActivity());
        botonAmateur.setText("Amateur");
        int idAmateur =View.generateViewId();
        botonAmateur.setId(idAmateur);
        radio.addView(botonAmateur);

        RadioButton botonAvanzado = new RadioButton(getActivity());
        botonAvanzado.setText("Avanzado");
        int idAvanzado =View.generateViewId();
        botonAvanzado.setId(idAvanzado);
        radio.addView(botonAvanzado);
        //creo un listener para detectar cambios en la seleccion de los botones
        radio.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                //dependiendo del boton seleccionado se llama al metodo cambiarDificultad de la interfaz con una dificultad distinta
                if(checkedId== idPrincipiante){
                    cambiarDificultad.cambiarDificultad(PRINCIPIANTE);
                    //cierro el cuadro de dialogo
                    dismiss();
                } else if (checkedId== idAmateur) {
                    cambiarDificultad.cambiarDificultad(AMATEUR);
                    dismiss();
                } else if (checkedId== idAvanzado) {
                    cambiarDificultad.cambiarDificultad(AVANZADO);
                    dismiss();
                }
            }
        });
        //establezco el radioGroup como vista principal del dialog
        constructor.setView(radio);
        //devuelvo el dialog configurado
        return constructor.create();
    }
    // este metodo se llama cuando el fragmento se adjunta a una actividad
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        cambiarDificultad = (DialogoDificultad.cambiarDificultadI) getActivity();
    }
    // esta interfaz define el metodo cambiarDificultad
    public interface cambiarDificultadI{
        public void cambiarDificultad(int dificultad);
    }
}
