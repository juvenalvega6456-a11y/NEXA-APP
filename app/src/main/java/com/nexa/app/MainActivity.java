package com.nexa.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.io.File;
import java.util.concurrent.Future;
import dev.ffmpegkit_maintained.ytdlp.YtDlp;
import dev.ffmpegkit_maintained.ytdlp.YtDlpRequest;
import dev.ffmpegkit_maintained.ytdlp.YtDlpResponse;

public class MainActivity extends Activity {

    private final int FONDO = Color.rgb(8, 17, 34);
    private final int TARJETA = Color.rgb(24, 39, 64);
    private final int CAMPO = Color.rgb(10, 23, 43);
    private final int AZUL = Color.rgb(53, 111, 255);
    private final int BLANCO = Color.rgb(245, 248, 255);
    private final int GRIS = Color.rgb(155, 174, 204);

    private Typeface fuente;
    private LinearLayout contenido;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        fuente = Typeface.createFromAsset(getAssets(), "fonts/Roboto.ttf");

        getWindow().setStatusBarColor(FONDO);
        getWindow().setNavigationBarColor(FONDO);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(FONDO);

        contenido = new LinearLayout(this);
        contenido.setOrientation(LinearLayout.VERTICAL);
        contenido.setPadding(dp(20), dp(18), dp(20), dp(24));
        scroll.addView(contenido);

        LinearLayout encabezado = new LinearLayout(this);
        encabezado.setGravity(Gravity.CENTER_VERTICAL);
        encabezado.setOrientation(LinearLayout.HORIZONTAL);

        TextView logo = texto("NEXA", 30, BLANCO, true);
        encabezado.addView(logo);

        Space separador = new Space(this);
        encabezado.addView(separador, new LinearLayout.LayoutParams(0, 1, 1));

        TextView marca = texto("VIDEO HUB", 12, GRIS, true);
        marca.setPadding(dp(13), dp(8), dp(13), dp(8));
        marca.setBackground(fondo(Color.rgb(18, 34, 58), 30));
        encabezado.addView(marca);
        contenido.addView(encabezado);

        espacio(18);

        LinearLayout portada = new LinearLayout(this);
        portada.setOrientation(LinearLayout.VERTICAL);
        portada.setPadding(dp(22), dp(25), dp(22), dp(27));
        portada.setBackground(degradado());
        contenido.addView(portada, parametros(-1, -2));

        TextView etiqueta = texto("TU ESPACIO MULTIMEDIA", 14, GRIS, false);
        portada.addView(etiqueta);

        TextView titulo = texto("Descarga tus videos", 27, BLANCO, true);
        titulo.setPadding(0, dp(22), 0, dp(13));
        portada.addView(titulo);

        TextView descripcion = texto(
            "Tus plataformas favoritas en un solo lugar.",
            15, GRIS, false
        );
        portada.addView(descripcion);

        espacio(28);

        TextView seleccion = texto("Selecciona una plataforma", 21, BLANCO, true);
        contenido.addView(seleccion);

        espacio(18);

        plataforma("TikTok", "Pega aquí tu enlace de TikTok");
        plataforma("Instagram", "Pega aquí tu enlace de Instagram");
        plataforma("Facebook", "Pega aquí tu enlace de Facebook");

        espacio(27);

        TextView mis = texto("Mis descargas", 22, BLANCO, true);
        contenido.addView(mis);

        espacio(15);

        LinearLayout vacio = new LinearLayout(this);
        vacio.setPadding(dp(20), dp(23), dp(20), dp(23));
        vacio.setBackground(fondo(TARJETA, 22));
        TextView mensaje = texto(
            "Todavía no hay videos descargados.",
            16, BLANCO, false
        );
        vacio.addView(mensaje);
        contenido.addView(vacio, parametros(-1, -2));

        espacio(35);

        TextView pie = texto("NEXA · VIDEO DOWNLOADER", 12, GRIS, false);
        pie.setGravity(Gravity.CENTER);
        contenido.addView(pie);

        setContentView(scroll);
    }

    private void plataforma(String nombre, String pista) {
        LinearLayout tarjeta = new LinearLayout(this);
        tarjeta.setOrientation(LinearLayout.VERTICAL);
        tarjeta.setPadding(dp(22), dp(22), dp(22), dp(25));
        tarjeta.setBackground(fondo(TARJETA, 23));
        contenido.addView(tarjeta, parametros(-1, -2));

        TextView titulo = texto(nombre, 19, BLANCO, true);
        tarjeta.addView(titulo);

        EditText enlace = new EditText(this);
        enlace.setSingleLine(true);
        enlace.setTextSize(15);
        enlace.setTypeface(fuente);
        enlace.setTextColor(BLANCO);
        enlace.setHint(pista);
        enlace.setHintTextColor(Color.rgb(112, 128, 153));
        enlace.setPadding(dp(15), 0, dp(15), 0);
        enlace.setBackground(fondo(CAMPO, 14));

        LinearLayout.LayoutParams ep = parametros(-1, dp(55));
        ep.topMargin = dp(23);
        tarjeta.addView(enlace, ep);

        Button boton = new Button(this);
        boton.setText("DESCARGAR");
        boton.setTextColor(BLANCO);
        boton.setTextSize(15);
        boton.setTypeface(fuente, Typeface.BOLD);
        boton.setAllCaps(false);
        boton.setBackground(fondo(AZUL, 14));
        boton.setElevation(dp(2));

        LinearLayout.LayoutParams bp = parametros(-1, dp(57));
        bp.topMargin = dp(15);
        tarjeta.addView(boton, bp);

        TextView estado = texto("", 13, GRIS, false);
        estado.setPadding(0, dp(12), 0, dp(8));
        estado.setVisibility(View.GONE);
        tarjeta.addView(estado);

        ProgressBar progreso = new ProgressBar(
            this, null, android.R.attr.progressBarStyleHorizontal
        );
        progreso.setMax(100);
        progreso.setProgress(0);
        progreso.setProgressTintList(
            android.content.res.ColorStateList.valueOf(Color.rgb(65, 132, 255))
        );
        progreso.setProgressBackgroundTintList(
            android.content.res.ColorStateList.valueOf(Color.rgb(44, 67, 94))
        );
        progreso.setVisibility(View.GONE);
        tarjeta.addView(progreso, parametros(-1, dp(8)));

        boton.setOnClickListener(v -> {
            String url = enlace.getText().toString().trim();

            if (url.isEmpty()) {
                enlace.setError("Pega aquí el enlace");
                return;
            }

            if (!url.startsWith("https://") && !url.startsWith("http://")) {
                enlace.setError("Enlace no válido");
                return;
            }

            boton.setEnabled(false);
            estado.setVisibility(View.VISIBLE);
            progreso.setVisibility(View.VISIBLE);
            progreso.setProgress(0);
            estado.setText("Preparando descarga...");

            new Thread(() -> {
                try {
                    YtDlp.init(getApplicationContext());

                    File carpeta = getExternalFilesDir(
                        android.os.Environment.DIRECTORY_DOWNLOADS
                    );

                    if (carpeta == null) {
                        throw new Exception("No se pudo acceder al almacenamiento");
                    }

                    carpeta.mkdirs();

                    String salida = new File(
                        carpeta,
                        "NEXA_%(title).80s.%(ext)s"
                    ).getAbsolutePath();

                    YtDlpRequest solicitud = new YtDlpRequest(url)
                        .setOutputTemplate(salida)
                        .addOption("-f", "best[height<=1080]/best")
                        .addOption("--no-playlist");

                    Future<YtDlpResponse> tarea = YtDlp.executeAsync(
                        solicitud,
                        (porcentaje, eta, linea) -> runOnUiThread(() -> {
                            progreso.setProgress(Math.max(
                                0, Math.min(100, (int) porcentaje)
                            ));
                            estado.setText("Descargando: " +
                                (int) porcentaje + "%");
                        })
                    );

                    YtDlpResponse resultado = tarea.get();

                    runOnUiThread(() -> {
                        if (resultado.isSuccess()) {
                            progreso.setProgress(100);
                            estado.setText("¡Descarga completada!");
                            Toast.makeText(this,
                                "Video guardado en Descargas de NEXA",
                                Toast.LENGTH_LONG).show();
                        } else {
                            estado.setText("No se pudo descargar este video.");
                        }
                        boton.setEnabled(true);
                    });

                } catch (Exception e) {
                    runOnUiThread(() -> {
                        estado.setText("Error: " + e.getMessage());
                        boton.setEnabled(true);
                    });
                }
            }).start();
        });

        espacio(24);
    }

    private TextView texto(String valor, int tamano, int color, boolean negrita) {
        TextView t = new TextView(this);
        t.setText(valor);
        t.setTextSize(tamano);
        t.setTextColor(color);
        t.setTypeface(fuente, negrita ? Typeface.BOLD : Typeface.NORMAL);
        return t;
    }

    private GradientDrawable fondo(int color, int radio) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radio));
        d.setStroke(dp(1), Color.rgb(39, 57, 83));
        return d;
    }

    private GradientDrawable degradado() {
        GradientDrawable d = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[] {
                Color.rgb(24, 48, 82),
                Color.rgb(27, 51, 86)
            }
        );
        d.setCornerRadius(dp(24));
        d.setStroke(dp(1), Color.rgb(39, 62, 94));
        return d;
    }

    private LinearLayout.LayoutParams parametros(int ancho, int alto) {
        return new LinearLayout.LayoutParams(ancho, alto);
    }

    private void espacio(int alto) {
        contenido.addView(
            new Space(this),
            new LinearLayout.LayoutParams(1, dp(alto))
        );
    }

    private int dp(int valor) {
        return (int) (valor * getResources().getDisplayMetrics().density + 0.5f);
    }
}
