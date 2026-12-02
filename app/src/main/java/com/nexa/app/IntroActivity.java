package com.nexa.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.VideoView;
import android.widget.FrameLayout;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public class IntroActivity extends Activity {
    private VideoView video;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(0xFF040C19);
        getWindow().setNavigationBarColor(0xFF040C19);

        video = new VideoView(this);
        video.setBackgroundColor(0xFF040C19);

        FrameLayout pantalla = new FrameLayout(this);
        pantalla.addView(video, new FrameLayout.LayoutParams(-1, -1));
        setContentView(pantalla);

        video.setOnPreparedListener(mp -> {
            mp.setLooping(false);
            video.start();
        });

        video.setOnCompletionListener(mp -> abrirApp());
        video.setOnErrorListener((mp, what, extra) -> {
            abrirApp();
            return true;
        });

        try {
            File archivo = new File(getCacheDir(), "nexa_intro.mp4");
            try (InputStream entrada = getAssets().open("video/nexa_intro.mp4");
                 FileOutputStream salida = new FileOutputStream(archivo)) {
                byte[] buffer = new byte[8192];
                int n;
                while ((n = entrada.read(buffer)) != -1) {
                    salida.write(buffer, 0, n);
                }
            }
            video.setVideoURI(Uri.fromFile(archivo));
        } catch (Exception e) {
            abrirApp();
        }
    }

    private void abrirApp() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }

    @Override
    protected void onDestroy() {
        if (video != null) video.stopPlayback();
        super.onDestroy();
    }
}
