package edu.pmdm.buscaminasrodrigo;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class DialogoFin extends DialogFragment {
//esta clase es la que nos muestra si el jugador ha ganado o perdido
    onRespuestaI respuesta;
    boolean victoria;
//este es el constructor que recibe un boolean para determinar el resultado
    public DialogoFin(boolean victoria) {
        this.victoria = victoria;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        //creo el constructor del AlertDialog, que es el cuadro de dialogo que aparecera en pantalla.
        AlertDialog.Builder constructor = new AlertDialog.Builder(getActivity());
        //con el siguiente if y else determinamos si es Derrota o Victoria y lo ponemos de titulo del Alert
        if(!victoria){
            constructor.setTitle("Derrota :(");
        } else {
            constructor.setTitle("Victoria! :)");
        }
        //establecemos como mensaje "¿Quieres seguir jugando?"
        constructor.setMessage("¿Quieres seguir jugando?");
        // configura el botón "VOLVER A JUGAR"
        constructor.setPositiveButton("VOLVER A JUGAR", new DialogInterface.OnClickListener() {
            //si la respuesta es positiva llama al metodo onRespuesta con valor true
            @Override
            public void onClick(DialogInterface dialog, int which) {
                respuesta.onRespuesta(true);
            }
        });

        //Creo el diálogo
        AlertDialog dialogo = constructor.create();

        //Con esto evito que se cierre al tocar fuera
        dialogo.setCanceledOnTouchOutside(false);

        //Y con esto evito que se cierre si pulsamos el botón de atrás
        dialogo.setCancelable(false);

        //En algunas versiones de android tengo entendido que lo anterior no funciona por lo que he
        //optado a capturar la acción del botón de atrás con un evennto, en caso de que la tecla de atrás
        //sea pulsada devuelve true por lo tanto podemos decir que ignora la acción

        dialogo.setOnKeyListener(new DialogInterface.OnKeyListener() {
            @Override
            public boolean onKey(DialogInterface dialogInterface, int keyCode, KeyEvent event) {
                if (keyCode == KeyEvent.KEYCODE_BACK) {
                    // Ignorar la tecla atrás
                    return true;
                }
                return false;
            }
        });

        //Por último, devuelvo el diálogo
        return dialogo;
    }
    // esta interfaz define el metodo onRespuesta
    public interface onRespuestaI{
        public void onRespuesta(boolean respuesta);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        respuesta = (onRespuestaI) getActivity();
    }
}
