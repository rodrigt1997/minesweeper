package edu.pmdm.buscaminasrodrigo;

import static android.content.ContentValues.TAG;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.gridlayout.widget.GridLayout;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity implements DialogoFin.onRespuestaI,DialogoDificultad.cambiarDificultadI {
    //Lo primero que hago es la declaración de variables, empiezo por el constraintLayout
    ConstraintLayout constraintLayout;
    //Declaro una matriz de la clase Casilla en la que se guardarán las casillas
    private Casilla[][] matriz;
    //Declaro un GridLayout
    private GridLayout gridLayout;
    //Declaro esta variable para los parametros del layout
    LinearLayout.LayoutParams layoutParams;
    //Esto será la lista de casillas con minas
    ArrayList<Casilla> minas;
    //Este será el listener para las casillas con minas
    View.OnClickListener listenerMinas;
    //Declaro la variable size para el tamaño del grid y el numero de minas ambos por defecto al principio
    private int size = 8, numMinas = 10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        constraintLayout = findViewById(R.id.constraint);
        //Inicializamos la variable GridLayout con nuestro gridLayout creado en el documento xml
        gridLayout = findViewById(R.id.gridTablero);

        // Esperamos a que el layout se cargue y luego inicia el juego
        constraintLayout.post(new Runnable() {
            @Override
            public void run() {
                empezarJuego();
            }
        });


    }
    //En este metodo inicializo el juego
    private void empezarJuego() {
        //Inicializo la matriz que representara el tablero
        matriz = new Casilla[size][size];
        //Inicializo el ArrayList de las minas
        minas = new ArrayList<>();

        //Configuro los márgenes del GridLayout
        GridLayout.LayoutParams params = new GridLayout.LayoutParams();
        params.setMargins(0,0,0,0);
        gridLayout.setLayoutParams(params);

        //Lo siguiente será configurar el tamaño del tablero
        gridLayout.setColumnCount(size);
        gridLayout.setRowCount(size);

        //Para ajustar el tamaño de las casillas debemos hacerlo respecto al constraintLayout
        int alto = constraintLayout.getHeight();
        int ancho = constraintLayout.getWidth();
        layoutParams = new LinearLayout.LayoutParams(ancho/ size,alto/ size);

        //Hago un listener para las casillas que contienen minas
        listenerMinas = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ImageButton boton = (ImageButton)v;
                boton.setImageResource(R.drawable.bomba);
                boton.setScaleType(ImageView.ScaleType.FIT_CENTER);
                //aquí entraría en el metodo game over con el valor de false al pulsar en una mina
                gameOver(false);
            }
        };
        // Crea la matriz de casillas y distribuye minas
        crearMatriz();
        }

    private void crearMatriz() {
        //Inicializamos la matriz de las casillas
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                matriz[i][j] = new Casilla();
            }
        }
        //Ponemos minas de forma aleatoria
        Random random = new Random();
        for (int i = 0; i < numMinas; i++) {
            int fila, columna;
            //Busco casillas vacias para poner la mina
            do {
                fila = random.nextInt(matriz.length);
                columna = random.nextInt(matriz.length);
                //el bucle se repite mientras el valor de la casilla sea distinto de 0 y pasa a la proxima
            } while (matriz[fila][columna].getValor() != 0);

            //cuando salga del bucle ponemos el valor -1 en ese hueco, asignando una mina de esta forma
            matriz[fila][columna].setValor(-1);
            //añado esa poscicion al arrayList de minas que declare
            minas.add(matriz[fila][columna]);

        }
        // Rellena la matriz con los números que indican la cantidad de minas cercanas
        rellenarMatriz();
    }

    //Aquí es donde se rellena la matriz con numeros segun las minas cercanas que haya
    private void rellenarMatriz() {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                //Si el valor es -1 quiere decir que es una mina
                if (matriz[i][j].getValor() == -1) {
                    //Crea un botón para la casilla con mina
                    ImageButton b = new ImageButton(getApplicationContext());
                    b.setLayoutParams(layoutParams);
                    //Hace los listener
                    //Primero el de mantener pulsado, lo hace mediante la clase ClickListenerMantener,
                    //la cual he hecho abajo
                    b.setOnLongClickListener(new ClickListenerMantener(i, j));
                    //aqui le ponemos al botón el listener que declaré arriba para el click rapido
                    b.setOnClickListener(listenerMinas);
                    //Aqui en la posicion de la matriz indicada por i y j seteamos la vista del boton
                    matriz[i][j].setView(b);
                    //Aqui añada el botón a la vista en el gridLayout
                    gridLayout.addView(b);
                } else {
                    // Calcula el número de minas cercanas mediante el metodo cercanas y crea un botón normal con el valor
                    matriz[i][j].setValor(cercanas(i, j));
                    Button b = new Button(getApplicationContext());
                    //esto no lo explico aqui porque es practicamente igual que en el if
                    b.setOnLongClickListener(new ClickListenerMantener(i, j));
                    b.setOnClickListener(new ClickListener(i, j));
                    b.setLayoutParams(layoutParams);
                    matriz[i][j].setView(b);
                    gridLayout.addView(b);
                }
            }
        }
    }

    //Aqui vamos hacer el metodo que nos servirá para cambiar la dificultad
    public void cambiarDificultad(int dificultad) {
        //Si la dificultad seleccionada coincide con la del boton principiante se dará el siguiente valor las variables y se limpiara la vista
        // y despues se empezará el juego, hace lo mismo pero con distintos valores dependiendo de la dificultad
        if(dificultad==DialogoDificultad.PRINCIPIANTE){
            size=8;
            numMinas=10;
        } else if(dificultad==DialogoDificultad.AMATEUR){
            size=12;
            numMinas=30;
        } else if(dificultad==DialogoDificultad.AVANZADO){
            size=16;
            numMinas=60;
        }
        gridLayout.removeAllViews();
        empezarJuego();
    }
    // aqui está el listener del clic corto
    private class ClickListener implements View.OnClickListener {
        private int row;
        private int col;
        //este es el constructor
        public ClickListener(int row, int col) {
            this.row = row;
            this.col = col;
        }

        @Override
        public void onClick(View view) {
            //muestra el contenido de la casilla
            mostrarCasilla(row,col);
        }
    }
    //este metodo es para mostrar el contenido de una casilla al hacer clic
    private void mostrarCasilla(int i, int j) {
        View vista = matriz[i][j].getView();

        if (matriz[i][j].isMarca()) return;

        matriz[i][j].setMarca(true);

        if (matriz[i][j].getValor() == 0) {
            Button b = (Button) vista;
            b.setText("");
            b.setBackgroundColor(Color.RED);
            b.setEnabled(false);

            for (int k = -1; k <= 1; k++) {
                for (int l = -1; l <= 1; l++) {
                    int nuevaFila = i + k;
                    int nuevaColumna = j + l;

                    if (esPosicionValida(nuevaFila, nuevaColumna)) {
                        mostrarCasilla(nuevaFila, nuevaColumna);
                    }
                }
            }
        } else {
            Button boton = (Button) vista;

            Button texto = new Button(this);
            texto.setLayoutParams(boton.getLayoutParams());
            texto.setText(String.valueOf(matriz[i][j].getValor()));
            texto.setEnabled(false);
            texto.setBackgroundColor(Color.LTGRAY);
            texto.setTextColor(Color.BLACK);

            int index = gridLayout.indexOfChild(boton);
            gridLayout.removeView(boton);
            gridLayout.addView(texto, index);

            matriz[i][j].setView(texto);
        }
    }
    //este metodo es el llamado cuando el juego acaba
    private void gameOver(boolean victoria) {
        //instancio la clase DialogoFin
        DialogoFin dialogoFin=new DialogoFin(victoria);
        dialogoFin.show(getSupportFragmentManager(),"Dialogo derrota");
    }
    // este metodo es el encargado de calcular las minas cercanas a una casilla
    private int cercanas(int i, int j) {
        int cont=0;
        for (int k = -1; k <= 1; k++) {
            for (int l = -1; l <= 1; l++) {
                int nuevaFila = i + k;
                int nuevaColumna = l + j;

                if (esPosicionValida(nuevaFila, nuevaColumna)) {
                    if(matriz[nuevaFila][nuevaColumna].getValor()==-1)
                        cont ++;
                }
            }
        }
        return cont;
    }
    //este metodo verfica su la posicion de una casilla es valida
    private boolean esPosicionValida(int fila, int columna) {
        return fila >= 0 && fila < matriz.length && columna >= 0 && columna < matriz.length;
    }
    // este metodo responde a la acción del diálogo de fin de juego
    @Override
    public void onRespuesta(boolean respuesta) {
        if(respuesta) {
            gridLayout.removeAllViews();
            empezarJuego();
        }
    }
    //esta clase es para manejar el evento del clic largo
    private class ClickListenerMantener implements View.OnLongClickListener {
        private int row;
        private int col;
        //este es el constructor
        public ClickListenerMantener(int i, int j) {
            this.row = i;
            this.col = j;
        }
    //evento para una casilla
        @Override
        public boolean onLongClick(View v) {
            if(matriz[row][col].getValor()==-1){
                ImageButton b = (ImageButton) matriz[row][col].getView();
                b.setBackgroundResource(R.drawable.bandera);
                b.setEnabled(false);
                matriz[row][col].setMarca(true);
                if(comprobarVictoria())
                    gameOver(true);
            } else {
                gameOver(false);
            }
            return true;
        }
    }
    //este metodo comprueba si el jugador ha ganado
    private boolean comprobarVictoria() {
        for (Casilla m: minas) {
            if(!m.isMarca())
                return false;
        }
        return true;
    }

    //este metodo crea el menú en la parte superior de la pantalla
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu,menu);
        return true;
    }
    //este metodo maneja las elecciones del menu desplegable
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId()==R.id.instrucciones) {
            DialogoInstrucciones instrucciones = new DialogoInstrucciones();
            instrucciones.show(getSupportFragmentManager(), "dialogo instrucciones");
            return true;
        }else if(item.getItemId() == R.id.reiniciar) {
            gridLayout.removeAllViews();
            empezarJuego();
            return true;
        }else if(item.getItemId() == R.id.dificultad){
            DialogoDificultad dialogoDificultad = new DialogoDificultad();
            dialogoDificultad.show(getSupportFragmentManager(), "dialogo dificultad");
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
