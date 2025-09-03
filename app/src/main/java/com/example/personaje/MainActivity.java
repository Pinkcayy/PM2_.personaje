package com.example.personaje;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ImageView imgPersonaje;
    private ProgressBar progGlobal;
    private Button btnAbrigo, btnPantalon, btnZapato, btnAudifono, btnReinicio;

    private Handler handler = new Handler(Looper.getMainLooper());

    private boolean abrigoOK = false, pantalonOK = false, zapatoOK = false, audifonoOK = false;

    private boolean isDownloading = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imgPersonaje = findViewById(R.id.imgPersonaje);
        progGlobal   = findViewById(R.id.progGlobal);
        btnAbrigo    = findViewById(R.id.btnAbrigo);
        btnPantalon  = findViewById(R.id.btnPantalon);
        btnZapato    = findViewById(R.id.btnZapato);
        btnAudifono  = findViewById(R.id.btnAudifono);
        btnReinicio     = findViewById(R.id.btnReinicio);

        updateCharacterImage();
        setBotonesHabilitados(true);

        btnAbrigo.setOnClickListener(v -> iniciarDescargaAbrigo());
        btnPantalon.setOnClickListener(v -> iniciarDescargaPantalon());
        btnZapato.setOnClickListener(v -> iniciarDescargaZapato());
        btnAudifono.setOnClickListener(v -> iniciarDescargaAudifono());
        btnReinicio.setOnClickListener(v -> resetAll());
    }


    private void iniciarDescargaAbrigo() {
        if (abrigoOK || isDownloading) return;
        isDownloading = true;
        progGlobal.setProgress(0);
        setBotonesHabilitados(false);

        Thread t = new Thread(new Runnable() {
            @Override public void run() {
                try {
                    for (int i = 1; i <= 100; i++) {
                        Thread.sleep(30);
                        final int p = i;
                        handler.post(() -> progGlobal.setProgress(p));
                    }
                    handler.post(() -> {
                        abrigoOK = true;
                        terminarDescarga();
                    });
                } catch (InterruptedException ignored) {
                    handler.post(() -> terminarDescarga());
                }
            }
        });
        t.start();
    }

    private void iniciarDescargaPantalon() {
        if (pantalonOK || isDownloading) return;
        isDownloading = true;
        progGlobal.setProgress(0);
        setBotonesHabilitados(false);

        Thread t = new Thread(new Runnable() {
            @Override public void run() {
                try {
                    for (int i = 1; i <= 100; i++) {
                        Thread.sleep(30);
                        final int p = i;
                        handler.post(() -> progGlobal.setProgress(p));
                    }
                    handler.post(() -> {
                        pantalonOK = true;
                        terminarDescarga();
                    });
                } catch (InterruptedException ignored) {
                    handler.post(() -> terminarDescarga());
                }
            }
        });
        t.start();
    }

    private void iniciarDescargaZapato() {
        if (zapatoOK || isDownloading) return;
        isDownloading = true;
        progGlobal.setProgress(0);
        setBotonesHabilitados(false);

        Thread t = new Thread(new Runnable() {
            @Override public void run() {
                try {
                    for (int i = 1; i <= 100; i++) {
                        Thread.sleep(30);
                        final int p = i;
                        handler.post(() -> progGlobal.setProgress(p));
                    }
                    handler.post(() -> {
                        zapatoOK = true;
                        terminarDescarga();
                    });
                } catch (InterruptedException ignored) {
                    handler.post(() -> terminarDescarga());
                }
            }
        });
        t.start();
    }

    private void iniciarDescargaAudifono() {
        if (audifonoOK || isDownloading) return;
        isDownloading = true;
        progGlobal.setProgress(0);
        setBotonesHabilitados(false);

        Thread t = new Thread(new Runnable() {
            @Override public void run() {
                try {
                    for (int i = 1; i <= 100; i++) {
                        Thread.sleep(30);
                        final int p = i;
                        handler.post(() -> progGlobal.setProgress(p));
                    }
                    handler.post(() -> {
                        audifonoOK = true;
                        terminarDescarga();
                    });
                } catch (InterruptedException ignored) {
                    handler.post(() -> terminarDescarga());
                }
            }
        });
        t.start();
    }

    private void terminarDescarga() {

        updateCharacterImage();
        progGlobal.setProgress(0);
        isDownloading = false;
        setBotonesHabilitados(true);
    }

    private void resetAll() {
        if (isDownloading) return;
        abrigoOK = pantalonOK = zapatoOK = audifonoOK = false;
        progGlobal.setProgress(0);
        updateCharacterImage();
        setBotonesHabilitados(true);
    }

    private void updateCharacterImage() {
        List<Drawable> capas = new ArrayList<>();
        capas.add(ContextCompat.getDrawable(this, R.drawable.cuerpo));

        if (pantalonOK) capas.add(ContextCompat.getDrawable(this, R.drawable.pantalon));
        if (zapatoOK)   capas.add(ContextCompat.getDrawable(this, R.drawable.zapato));
        if (abrigoOK)   capas.add(ContextCompat.getDrawable(this, R.drawable.abrigo));
        if (audifonoOK) capas.add(ContextCompat.getDrawable(this, R.drawable.audifono));

        LayerDrawable layer = new LayerDrawable(capas.toArray(new Drawable[0]));
        imgPersonaje.setImageDrawable(layer);
    }

    private void setBotonesHabilitados(boolean enabled) {
        btnAbrigo.setEnabled(enabled && !abrigoOK);
        btnPantalon.setEnabled(enabled && !pantalonOK);
        btnZapato.setEnabled(enabled && !zapatoOK);
        btnAudifono.setEnabled(enabled && !audifonoOK);
        btnReinicio.setEnabled(enabled);
    }
}
