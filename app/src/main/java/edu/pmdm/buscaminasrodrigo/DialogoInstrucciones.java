package edu.pmdm.buscaminasrodrigo;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class DialogoInstrucciones extends DialogFragment {
    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        //creo el constructor del alertDialog
        AlertDialog.Builder constructor = new AlertDialog.Builder(getActivity());
        //establezco el titulo del dialog
        constructor.setTitle("Instrucciones");
        //establezco el mensaje
        constructor.setMessage("Cuando pulsas en una casilla sale un numero que identifica cuantas minas hay alrededor. " +
                "Si pulsas una casilla que tenga una mina escondida perderas. Si crees o tienes la certeza de que hay " +
                "una mina, haz una pulsacion larga para marcarla. No hagas una pulsacion larga donde no hay una mina " +
                "porque perderas. Ganas cuando hayas encontrado todas las minas");
        //establezco un botón para volver
        constructor.setNeutralButton("Volver", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                //aqui no hacemos nada ya que el boton solo cierra
            }
        });
        //crea y devuelve el dialogo
        return constructor.create();
    }
    // metodo que se llama cuando el fragmento se adjunta a una actividad.
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
    }
}
