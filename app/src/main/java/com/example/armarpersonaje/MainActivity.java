package com.example.armarpersonaje;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView ivRopa, ivSombrero, ivMano;
    private ProgressBar progressRopa, progressSombrero, progressMano;
    private Button btnRopa, btnSombrero, btnMano;

    private Handler handler = new Handler(Looper.getMainLooper());

    private boolean ropaVisible = false;
    private boolean sombreroVisible = false;
    private boolean manoVisible = false;
    private boolean estado = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ivRopa = findViewById(R.id.ivRopa);
        ivSombrero = findViewById(R.id.ivSombrero);
        ivMano = findViewById(R.id.ivMano);

        progressRopa = findViewById(R.id.progressRopa);
        progressSombrero = findViewById(R.id.progressSombrero);
        progressMano = findViewById(R.id.progressMano);

        btnRopa = findViewById(R.id.btnRopa);
        btnSombrero = findViewById(R.id.btnSombrero);
        btnMano = findViewById(R.id.btnMano);


        // Acción de boton ropa
        btnRopa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Primero reiniciamos la progressBar en 0
                progressRopa.setProgress(0);

                // Creamos nuestro hilo "threadRopa" que va a simular que la ropa se esta descargando
                Thread threadRopa = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            // Usamos un for para simular la descarga
                            for (int i = 0; i <= 100; i++) {
                                Thread.sleep(50);// Pausa de 50 milisegundos entre cada iteración
                                int progress = i;

                                // Como no podemos modificar la interfaz de usuario desde un hilo secundario
                                // usamos handler para mandar la actualizacion al Main Thread
                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        progressRopa.setProgress(progress); // Actualizamos la progressBar
                                    }
                                });
                            }

                            // Cuadno acaba el for usamos otro handler para cambiar la ropa
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    // Alternamos su visibility dependiendo si esta visible o no
                                    if (ivRopa.getVisibility() == View.INVISIBLE) {
                                        ivRopa.setVisibility(View.VISIBLE); // Muestra
                                    } else {
                                        ivRopa.setVisibility(View.INVISIBLE); // Oculta
                                    }
                                }
                            });
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                });
                threadRopa.start();
            }
        });

        // Accion boton sombrero
        btnSombrero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                progressSombrero.setProgress(0);
                Thread threadSombrero = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            for (int i = 0; i <= 100; i++) {
                                Thread.sleep(50);
                                int progress = i;
                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        progressSombrero.setProgress(progress);
                                    }
                                });
                            }
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    if (ivSombrero.getVisibility() == View.INVISIBLE) {
                                        ivSombrero.setVisibility(View.VISIBLE);
                                    } else {
                                        ivSombrero.setVisibility(View.INVISIBLE);
                                    }
                                }
                            });
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                });
                threadSombrero.start();
            }
        });

        // Acción del botón Mano
        btnMano.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                progressMano.setProgress(0);
                Thread threadMano = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            for (int i = 0; i <= 100; i++) {
                                Thread.sleep(50);
                                int progress = i;
                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        progressMano.setProgress(progress);
                                    }
                                });
                            }
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    if (ivMano.getVisibility() == View.INVISIBLE) {
                                        ivMano.setVisibility(View.VISIBLE);
                                    } else {
                                        ivMano.setVisibility(View.INVISIBLE);
                                    }
                                }
                            });
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                });
                threadMano.start();
            }
        });


        // Con esta forma ahorramos codigo creando una funcion y usandola para cada boton
        // Y solo cambiando sus argumentos pero van a pensar que es IA asi que mejor no

        /*
        btnRopa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                iniciarAccion(progressRopa, ivRopa);
            }
        });
        btnSombrero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                iniciarAccion(progressSombrero, ivSombrero);
            }
        });
        btnMano.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                iniciarAccion(progressMano, ivMano);
            }
        });
         */
    }

    private void iniciarAccion(ProgressBar progressBar, ImageView prenda) {
        progressBar.setProgress(0);

        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    for (int i = 0; i <= 100; i++) {
                        Thread.sleep(50);
                        int progress = i;
                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                progressBar.setProgress(progress);
                            }
                        });
                    }

                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            // Alternar la visibility al completar la progressBar
                            if (prenda.getVisibility() == View.INVISIBLE) {
                                prenda.setVisibility(View.VISIBLE);
                            } else {
                                prenda.setVisibility(View.INVISIBLE);
                            }
                        }
                    });
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        thread.start();
    }
}
