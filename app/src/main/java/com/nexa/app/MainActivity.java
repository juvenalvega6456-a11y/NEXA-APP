package com.nexa.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    private final int FONDO = Color.rgb(8, 11, 18);
    private final int AZUL = Color.rgb(0, 145, 255);
    private final int BLANCO = Color.WHITE;
    private final int GRIS = Color.rgb(155, 166, 180);
    private LinearLayout contenido;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(FONDO);
        getWindow().setNavigationBarColor(FONDO);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(FONDO);

        contenido = new LinearLayout(this);
        contenido.setOrientation(LinearLayout.VERTICAL);
        contenido.setPadding(22, 30, 22, 28);
        scroll.addView(contenido);

        TextView titulo = texto("NEXA", 34, AZUL);
        titulo.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        titulo.setGravity(Gravity.CENTER);
        contenido.addView(titulo);

        TextView subtitulo = texto("DESCARGA TUS VIDEOS", 13, GRIS);
        subtitulo.setGravity(Gravity.CENTER);
        contenido.addView(subtitulo);

        espacio(32);

        TextView encabezado = texto("Descargar video", 23, BLANCO);
        encabezado.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        contenido.addView(encabezado);

        TextView indicacion = texto(
            "Selecciona la plataforma y pega el enlace",
            14, GRIS
        );
        indicacion.setPadding(0, 7, 0, 22);
        contenido.addView(indicacion);

        plataforma("TikTok", "Pega aquí el enlace de TikTok");
        plataforma("Instagram", "Pega aquí el enlace de Instagram");
        plataforma("Facebook", "Pega aquí el enlace de Facebook");

        espacio(25);

        TextView progreso = texto("Progreso de descarga", 17, BLANCO);
        progreso.setTypeface(null, Typeface.BOLD);
        contenido.addView(progreso);

        ProgressBar barra = new ProgressBar(
            this, null, android.R.attr.progressBarStyleHorizontal
        );
        barra.setMax(100);
        barra.setProgress(0);
        barra.setProgressTintList(
            android.content.res.ColorStateList.valueOf(AZUL)
        );
        barra.setProgressBackgroundTintList(
            android.content.res.ColorStateList.valueOf(
                Color.rgb(35, 43, 55)
            )
        );

        LinearLayout.LayoutParams bp =
            new LinearLayout.LayoutParams(-1, 12);
        bp.topMargin = 13;
        contenido.addView(barra, bp);

        TextView porcentaje = texto("0%", 13, GRIS);
        porcentaje.setGravity(Gravity.END);
        porcentaje.setPadding(0, 7, 0, 0);
        contenido.addView(porcentaje);

        espacio(35);

        TextView mis = texto("Mis descargas", 23, BLANCO);
        mis.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        contenido.addView(mis);

        TextView vacio = texto(
            "Tus videos descargados aparecerán aquí.",
            14, GRIS
        );
        vacio.setPadding(0, 13, 0, 15);
        contenido.addView(vacio);

        setContentView(scroll);
    }

    private TextView texto(String valor, int tamano, int color) {
        TextView t = new TextView(this);
        t.setText(valor);
        t.setTextSize(tamano);
        t.setTextColor(color);
        t.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
        return t;
    }

    private void espacio(int alto) {
        Space s = new Space(this);
        contenido.addView(s, new LinearLayout.LayoutParams(1, alto));
    }

    private GradientDrawable fondo(int color, int radio) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radio);
        d.setStroke(1, Color.rgb(42, 58, 78));
        return d;
    }

    private void plataforma(String nombre, String pista) {
        LinearLayout tarjeta = new LinearLayout(this);
        tarjeta.setOrientation(LinearLayout.VERTICAL);
        tarjeta.setPadding(16, 15, 16, 16);
        tarjeta.setBackground(fondo(Color.rgb(17, 24, 35), 18));

        LinearLayout.LayoutParams tp =
            new LinearLayout.LayoutParams(-1, -2);
        tp.bottomMargin = 15;
        contenido.addView(tarjeta, tp);

        TextView etiqueta = texto(nombre, 18, AZUL);
        etiqueta.setTypeface(
            Typeface.create("sans-serif", Typeface.BOLD)
        );
        tarjeta.addView(etiqueta);

        EditText enlace = new EditText(this);
        enlace.setSingleLine(true);
        enlace.setTextSize(14);
        enlace.setTextColor(BLANCO);
        enlace.setHint(pista);
        enlace.setHintTextColor(GRIS);
        enlace.setPadding(12, 10, 12, 10);
        enlace.setBackground(fondo(Color.rgb(9, 14, 22), 10));

        LinearLayout.LayoutParams ep =
            new LinearLayout.LayoutParams(-1, -2);
        ep.topMargin = 12;
        tarjeta.addView(enlace, ep);

        Button boton = new Button(this);
        boton.setText("DESCARGAR");
        boton.setTextColor(BLANCO);
        boton.setAllCaps(false);
        boton.setTextSize(15);
        boton.setTypeface(
            Typeface.create("sans-serif", Typeface.BOLD)
        );
        boton.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(AZUL)
        );

        LinearLayout.LayoutParams bp =
            new LinearLayout.LayoutParams(-1, -2);
        bp.topMargin = 10;
        tarjeta.addView(boton, bp);

        boton.setOnClickListener(v -> {
            if (enlace.getText().toString().trim().isEmpty()) {
                enlace.setError("Pega primero el enlace del video");
            } else {
                Toast.makeText(this,
                    "El sistema de descarga aún está en construcción.",
                    Toast.LENGTH_SHORT).show();
            }
        });
    }
}
