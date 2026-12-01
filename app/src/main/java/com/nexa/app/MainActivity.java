package com.nexa.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    int morado = Color.rgb(170, 70, 255);
    int blanco = Color.WHITE;

    LinearLayout layout;

    TextView texto(String contenido, int tamano, int color) {
        TextView t = new TextView(this);
        t.setText(contenido);
        t.setTextSize(tamano);
        t.setTextColor(color);
        return t;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Color.rgb(10, 10, 14));

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 35, 24, 25);

        scroll.addView(layout);

        TextView titulo = texto("NEXA", 34, morado);
        titulo.setTypeface(null, Typeface.BOLD);
        titulo.setGravity(Gravity.CENTER);
        layout.addView(titulo);

        TextView subtitulo = texto("DESCARGA LO QUE TE GUSTA", 13, blanco);
        subtitulo.setGravity(Gravity.CENTER);
        layout.addView(subtitulo);

        espacio(35);

        TextView encabezado = texto("¿Qué quieres descargar?", 21, blanco);
        encabezado.setTypeface(null, Typeface.BOLD);
        layout.addView(encabezado);

        espacio(15);

        plataforma("♪   TikTok");
        plataforma("◎   Instagram");
        plataforma("f   Facebook");

        espacio(25);

        TextView url = texto("Enlace del video", 17, blanco);
        layout.addView(url);

        EditText enlace = new EditText(this);
        enlace.setHint("Pega aquí el enlace...");
        enlace.setHintTextColor(Color.GRAY);
        enlace.setTextColor(blanco);
        enlace.setSingleLine(true);
        enlace.setPadding(15, 12, 15, 12);
        enlace.setBackgroundColor(Color.rgb(35, 30, 43));
        layout.addView(enlace);

        espacio(15);

        Button descargar = new Button(this);
        descargar.setText("DESCARGAR");
        descargar.setTextColor(blanco);
        descargar.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(morado)
        );
        layout.addView(descargar);

        espacio(35);

        TextView mis = texto("Mis descargas", 23, blanco);
        mis.setTypeface(null, Typeface.BOLD);
        layout.addView(mis);

        TextView vacio = texto(
            "Tus videos descargados aparecerán aquí.",
            14, Color.LTGRAY
        );
        vacio.setPadding(0, 15, 0, 15);
        layout.addView(vacio);

        descargar.setOnClickListener(v ->
            Toast.makeText(this,
                "El sistema de descarga lo construiremos después.",
                Toast.LENGTH_SHORT).show()
        );

        setContentView(scroll);
    }

    void espacio(int alto) {
        Space s = new Space(this);
        layout.addView(s, new LinearLayout.LayoutParams(1, alto));
    }

    void plataforma(String nombre) {
        TextView t = texto(nombre, 19, blanco);
        t.setPadding(20, 18, 20, 18);
        t.setBackgroundColor(Color.rgb(35, 30, 43));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(
                -1, -2
            );
        p.bottomMargin = 12;
        layout.addView(t, p);
    }
}
