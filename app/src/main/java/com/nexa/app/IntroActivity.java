package com.nexa.app;

import android.app.Activity;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.graphics.Matrix;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.IOException;

public class IntroActivity extends Activity implements TextureView.SurfaceTextureListener {

    private TextureView pantalla;
    private MediaPlayer reproductor;
    private boolean finalizado = false;
    private int videoAncho, videoAlto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().getDecorView().setSystemUiVisibility(
            android.view.View.SYSTEM_UI_FLAG_FULLSCREEN
            | android.view.View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
            | android.view.View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
            | android.view.View.SYSTEM_UI_FLAG_LAYOUT_STABLE
            | android.view.View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            | android.view.View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
        );

        pantalla = new TextureView(this);
        pantalla.setSurfaceTextureListener(this);

        FrameLayout marco = new FrameLayout(this);
        marco.setBackgroundColor(0xFF040C19);
        marco.addView(pantalla, new FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        ));

        setContentView(marco);
    }

    @Override
    public void onSurfaceTextureAvailable(SurfaceTexture textura, int ancho, int alto) {
        try {
            reproductor = new MediaPlayer();

            android.content.res.AssetFileDescriptor archivo =
                getAssets().openFd("video/nexa_intro.mp4");

            reproductor.setDataSource(
                archivo.getFileDescriptor(),
                archivo.getStartOffset(),
                archivo.getLength()
            );
            archivo.close();

            reproductor.setSurface(new Surface(textura));
            reproductor.setOnVideoSizeChangedListener((mp, anchoVideo, altoVideo) -> {
                  videoAncho = anchoVideo;
                  videoAlto = altoVideo;
                  ajustarVideo();
              });
              reproductor.setOnPreparedListener(mp -> {
                mp.setLooping(false);
                mp.start();
            });
            reproductor.setOnCompletionListener(mp -> abrirApp());
            reproductor.setOnErrorListener((mp, what, extra) -> {
                abrirApp();
                return true;
            });

            reproductor.prepareAsync();

        } catch (IOException | RuntimeException e) {
            abrirApp();
        }
    }

    private void ajustarVideo() {
        if (videoAncho <= 0 || videoAlto <= 0) return;

        int anchoPantalla = pantalla.getWidth();
        int altoPantalla = pantalla.getHeight();

        if (anchoPantalla <= 0 || altoPantalla <= 0) return;

        float proporcionVideo = (float) videoAncho / videoAlto;
        float proporcionPantalla = (float) anchoPantalla / altoPantalla;

        float escalaX = 1f;
        float escalaY = 1f;

        if (proporcionPantalla < proporcionVideo) {
            escalaX = proporcionVideo / proporcionPantalla;
        } else {
            escalaY = proporcionPantalla / proporcionVideo;
        }

        Matrix matriz = new Matrix();
        matriz.setScale(
            escalaX,
            escalaY,
            anchoPantalla / 2f,
            altoPantalla / 2f
        );

        pantalla.setTransform(matriz);
    }

    private void abrirApp() {
        if (finalizado || isFinishing()) return;
        finalizado = true;
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }

    @Override
    public void onSurfaceTextureSizeChanged(SurfaceTexture t, int w, int h) { ajustarVideo(); }

    @Override
    public boolean onSurfaceTextureDestroyed(SurfaceTexture t) {
        liberar();
        return true;
    }

    @Override
    public void onSurfaceTextureUpdated(SurfaceTexture t) {}

    private void liberar() {
        if (reproductor != null) {
            if (reproductor.isPlaying()) reproductor.stop();
            reproductor.release();
            reproductor = null;
        }
    }

    @Override
    protected void onDestroy() {
        liberar();
        super.onDestroy();
    }
}
