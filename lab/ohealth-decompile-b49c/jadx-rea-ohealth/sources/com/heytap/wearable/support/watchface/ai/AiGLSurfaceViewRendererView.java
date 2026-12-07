package com.heytap.wearable.support.watchface.ai;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Canvas;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.Surface;
import com.heytap.wearable.support.watchface.ai.AiGLSurfaceViewRendererView;
import com.heytap.wearable.support.watchface.common.log.SdkDebugLog;
import com.heytap.wearable.support.watchface.common.utils.AppExecutors;
import com.heytap.wearable.support.watchface.engine.gl.CustomGLSurfaceView;
import com.oplus.aiunit.vision.fjo;
import com.oplus.aiunit.vision.gz;
import com.oplus.aiunit.vision.n75;
import java.io.IOException;

/* loaded from: classes7.dex */
public class AiGLSurfaceViewRendererView extends CustomGLSurfaceView {
    public gz i;
    public MediaPlayer j;
    public Uri k;
    public AssetFileDescriptor l;
    public boolean m;
    public Context n;
    public boolean o;
    public fjo.a p;
    public String q;
    public String r;
    public boolean s;

    public class a implements fjo.a {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.fjo.a
        public void a() {
            AiGLSurfaceViewRendererView.this.requestRender();
        }

        @Override // com.oplus.aiunit.vision.fjo.a
        public void b() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            AiGLSurfaceViewRendererView.this.setRenderMode(0);
            AiGLSurfaceViewRendererView aiGLSurfaceViewRendererView = AiGLSurfaceViewRendererView.this;
            aiGLSurfaceViewRendererView.k = aiGLSurfaceViewRendererView.getVideoUri();
            AiGLSurfaceViewRendererView.this.i();
            AiGLSurfaceViewRendererView.this.s = true;
            n75.b("AiGLSurfaceViewRendererView", "onResourceInited");
        }

        @Override // com.oplus.aiunit.vision.fjo.a
        public void c(Canvas canvas) {
            AiGLSurfaceViewRendererView.this.l(canvas);
        }
    }

    public AiGLSurfaceViewRendererView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = true;
        a aVar = new a();
        this.p = aVar;
        this.q = "shader/videoDisplay.vert";
        this.r = "shader/ai/videoDisplay0.frag";
        this.s = false;
        this.n = context;
        this.i = new gz(context, null, aVar, "shader/videoDisplay.vert", "shader/ai/videoDisplay0.frag");
        t();
        setEGLContextClientVersion(3);
        setRenderer(this.i);
    }

    public static /* synthetic */ void b(AiGLSurfaceViewRendererView aiGLSurfaceViewRendererView) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        aiGLSurfaceViewRendererView.setVideoURI(aiGLSurfaceViewRendererView.getVideoUri());
        aiGLSurfaceViewRendererView.q();
    }

    public static /* synthetic */ boolean c(AiGLSurfaceViewRendererView aiGLSurfaceViewRendererView, MediaPlayer mediaPlayer, int i, int i2) {
        if (i == 3) {
            aiGLSurfaceViewRendererView.o();
            return false;
        }
        aiGLSurfaceViewRendererView.getClass();
        return false;
    }

    public static /* synthetic */ boolean d(MediaPlayer mediaPlayer, int i, int i2) {
        SdkDebugLog.e("AiGLSurfaceViewRendererView", "[onError] what=" + i + " extra=" + i2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Uri getVideoUri() {
        return this.k;
    }

    @Deprecated
    public int getPixelFormat() {
        return -3;
    }

    public gz getRenderer() {
        return this.i;
    }

    public boolean h(String str) {
        gz gzVar = this.i;
        if (gzVar != null) {
            return gzVar.s(str);
        }
        return false;
    }

    public final void i() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.j = mediaPlayer;
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.oplus.aiunit.vision.vy
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                return AiGLSurfaceViewRendererView.d(mediaPlayer2, i, i2);
            }
        });
        this.j.setSurface(new Surface(this.i.q()));
        this.j.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.oplus.aiunit.vision.wy
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer2) throws IllegalStateException {
                this.i.n(mediaPlayer2);
            }
        });
        this.j.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.oplus.aiunit.vision.xy
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                this.i.m(mediaPlayer2);
            }
        });
        this.j.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.oplus.aiunit.vision.yy
            @Override // android.media.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer2, int i, int i2) {
                return AiGLSurfaceViewRendererView.c(this.i, mediaPlayer2, i, i2);
            }
        });
        if (this.o) {
            try {
                if (this.m) {
                    SdkDebugLog.d("AiGLSurfaceViewRendererView", "[initVideoView] uri:" + this.k);
                    this.j.setDataSource(this.n, this.k);
                } else {
                    SdkDebugLog.d("AiGLSurfaceViewRendererView", "[initVideoView] videoAssetFileDescriptor:" + this.l);
                    this.j.setDataSource(this.l.getFileDescriptor(), this.l.getStartOffset(), this.l.getLength());
                }
                this.j.prepareAsync();
            } catch (Exception e) {
                SdkDebugLog.e("AiGLSurfaceViewRendererView", "[initVideoView] occurred exception:" + e.getMessage());
            }
        }
    }

    public boolean j() {
        MediaPlayer mediaPlayer = this.j;
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }

    public boolean k() {
        return true;
    }

    public void l(Canvas canvas) {
    }

    public void m(MediaPlayer mediaPlayer) {
    }

    public void n(MediaPlayer mediaPlayer) throws IllegalStateException {
        try {
            SdkDebugLog.d("AiGLSurfaceViewRendererView", "[onPrepared] start play");
            mediaPlayer.setScreenOnWhilePlaying(false);
            mediaPlayer.setLooping(k());
            mediaPlayer.start();
        } catch (Exception e) {
            SdkDebugLog.e("AiGLSurfaceViewRendererView", "[onPrepared] occurred exception:" + e.getMessage());
        }
    }

    public void o() {
    }

    public void p() throws IllegalStateException {
        SdkDebugLog.d("AiGLSurfaceViewRendererView", "pauseVideo");
        try {
            if (this.j != null && j()) {
                this.j.pause();
            }
        } catch (Exception e) {
            SdkDebugLog.e("AiGLSurfaceViewRendererView", "[pauseVideo] occurred exception:" + e.getMessage());
        }
    }

    public void q() throws IllegalStateException {
        SdkDebugLog.d("AiGLSurfaceViewRendererView", "playVideo");
        try {
            if (this.j == null || j()) {
                return;
            }
            this.j.start();
        } catch (Exception e) {
            SdkDebugLog.e("AiGLSurfaceViewRendererView", "[playVideo] occurred exception:" + e.getMessage());
        }
    }

    public void r(boolean z) throws IllegalStateException {
        if (!this.o) {
            AppExecutors.getInstance().mainThread().execute(new Runnable() { // from class: com.oplus.aiunit.vision.zy
                @Override // java.lang.Runnable
                public final void run() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                    AiGLSurfaceViewRendererView.b(this.i);
                }
            });
            return;
        }
        if (z) {
            s(0);
        }
        q();
    }

    public void s(int i) throws IllegalStateException {
        try {
            MediaPlayer mediaPlayer = this.j;
            if (mediaPlayer == null) {
                return;
            }
            mediaPlayer.seekTo(i);
        } catch (Exception e) {
            SdkDebugLog.e("AiGLSurfaceViewRendererView", "[seekTo] occurred exception:" + e.getMessage());
        }
    }

    public void setVideoAssetFileDescriptor(AssetFileDescriptor assetFileDescriptor) throws IllegalStateException, IOException, IllegalArgumentException {
        if (assetFileDescriptor == null) {
            SdkDebugLog.d("AiGLSurfaceViewRendererView", "[setVideoAssetFileDescriptor] assetFileDescriptor is null");
            return;
        }
        this.m = false;
        AssetFileDescriptor assetFileDescriptor2 = this.l;
        if (assetFileDescriptor2 == null || !assetFileDescriptor2.equals(assetFileDescriptor)) {
            this.l = assetFileDescriptor;
            if (this.s) {
                try {
                    SdkDebugLog.d("AiGLSurfaceViewRendererView", "[setVideoAssetFileDescriptor] videoAssetFileDescriptor:" + this.l);
                    this.j.reset();
                    this.j.setDataSource(this.l.getFileDescriptor(), this.l.getStartOffset(), this.l.getLength());
                    this.j.prepareAsync();
                } catch (Exception e) {
                    SdkDebugLog.e("AiGLSurfaceViewRendererView", "[setVideoPath] occurred exception:" + e.getMessage());
                }
            }
            this.o = true;
        }
    }

    public void setVideoURI(Uri uri) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.m = true;
        Uri uri2 = this.k;
        if (uri2 == null || !uri2.equals(uri)) {
            this.k = uri;
            if (this.s) {
                try {
                    SdkDebugLog.d("AiGLSurfaceViewRendererView", "[setVideoURI] uri:" + this.k);
                    this.j.reset();
                    this.j.setDataSource(this.n, this.k);
                    this.j.prepareAsync();
                } catch (Exception e) {
                    SdkDebugLog.e("AiGLSurfaceViewRendererView", "[setVideoURI] occurred exception:" + e.getMessage());
                }
            }
            this.o = true;
        }
    }

    public void t() {
        setEGLConfigChooser(8, 8, 8, 8, 16, 0);
        getHolder().setFormat(-3);
        setZOrderOnTop(true);
    }

    public void u() throws IllegalStateException {
        MediaPlayer mediaPlayer;
        SdkDebugLog.d("AiGLSurfaceViewRendererView", "stopVideo");
        try {
            if (this.k == null || (mediaPlayer = this.j) == null) {
                return;
            }
            this.k = null;
            mediaPlayer.stop();
            this.j.release();
        } catch (Exception e) {
            SdkDebugLog.e("AiGLSurfaceViewRendererView", "[stopVideo] occurred exception:" + e.getMessage());
        }
    }
}
