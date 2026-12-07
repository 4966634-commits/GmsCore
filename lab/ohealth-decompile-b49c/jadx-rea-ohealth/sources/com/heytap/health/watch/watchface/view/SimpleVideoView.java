package com.heytap.health.watch.watchface.view;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.RelativeLayout;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.view.SimpleVideoView;
import com.oplus.aiunit.vision.hnp;
import java.io.IOException;

/* loaded from: classes2.dex */
public class SimpleVideoView extends RelativeLayout {
    public TextureView i;
    public MediaPlayer j;
    public String k;
    public int l;
    public c m;
    public boolean n;
    public Context o;
    public MediaPlayer.OnPreparedListener p;
    public MediaPlayer.OnBufferingUpdateListener q;

    public class a implements TextureView.SurfaceTextureListener {
        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            hnp.d("SimpleVideoView", "onSurfaceTextureAvailable");
            SimpleVideoView.this.l(new Surface(surfaceTexture));
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            hnp.d("SimpleVideoView", "onSurfaceTextureDestroyed");
            SimpleVideoView.this.h();
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    public class b implements MediaPlayer.OnPreparedListener {
        public b() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
            if (SimpleVideoView.this.m != null) {
                SimpleVideoView.this.m.b();
            }
            if (SimpleVideoView.this.l > 0) {
                mediaPlayer.seekTo(SimpleVideoView.this.l * 1000);
                SimpleVideoView.this.l = 0;
            } else if (SimpleVideoView.this.n) {
                SimpleVideoView.this.m();
            }
        }
    }

    public static abstract class c {
        public abstract void a();

        public void b() {
        }

        public void c() {
        }
    }

    public SimpleVideoView(Context context) {
        this(context, null, 0);
    }

    public static /* synthetic */ void c(MediaPlayer mediaPlayer, int i) {
        if (mediaPlayer.isPlaying() || i == 100) {
            return;
        }
        hnp.a("SimpleVideoView", "onBufferingUpdate loading:" + i);
    }

    public int getCurrentPosition() {
        MediaPlayer mediaPlayer = this.j;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getCurrentPosition() / 1000;
    }

    public void h() {
        MediaPlayer mediaPlayer = this.j;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.j = null;
        }
    }

    public final void i() {
        TextureView textureView = (TextureView) findViewById(R$id.tv_video_surface);
        this.i = textureView;
        textureView.setSurfaceTextureListener(new a());
    }

    public final /* synthetic */ void j(MediaPlayer mediaPlayer) {
        setKeepScreenOn(false);
        c cVar = this.m;
        if (cVar != null) {
            cVar.a();
        }
    }

    public final /* synthetic */ void k(MediaPlayer mediaPlayer) throws IllegalStateException {
        m();
    }

    public void l(Surface surface) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.j = mediaPlayer;
        mediaPlayer.setSurface(surface);
        if (this.n) {
            n();
        }
    }

    public void m() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.j;
        if (mediaPlayer == null) {
            hnp.g("SimpleVideoView", "play mMediaPlayer == null return ");
            return;
        }
        mediaPlayer.setOnBufferingUpdateListener(this.q);
        this.j.start();
        setKeepScreenOn(true);
        c cVar = this.m;
        if (cVar != null) {
            cVar.c();
        }
    }

    public void n() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        hnp.a("SimpleVideoView", "startVideo ");
        if (this.j == null) {
            hnp.g("SimpleVideoView", "startVideo mMediaPlayer == null return ");
            return;
        }
        if (TextUtils.isEmpty(this.k)) {
            hnp.g("SimpleVideoView", "mVideoUrl == null return ");
            return;
        }
        this.j.reset();
        try {
            this.j.setDataSource(this.k);
            this.j.setOnPreparedListener(this.p);
            this.j.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.oplus.aiunit.vision.xji
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    this.i.j(mediaPlayer);
                }
            });
            this.j.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener() { // from class: com.oplus.aiunit.vision.yji
                @Override // android.media.MediaPlayer.OnSeekCompleteListener
                public final void onSeekComplete(MediaPlayer mediaPlayer) throws IllegalStateException {
                    this.i.k(mediaPlayer);
                }
            });
            this.j.prepareAsync();
        } catch (IOException e) {
            hnp.b("SimpleVideoView", "Failed to open video" + e);
        }
    }

    public void setAutoPlay(boolean z) {
        this.n = z;
    }

    public void setOnVideoListener(c cVar) {
        this.m = cVar;
    }

    public void setVideoUrl(String str) {
        hnp.a("SimpleVideoView", "setVideoUrl " + str);
        this.k = str;
    }

    public SimpleVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SimpleVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = true;
        this.p = new b();
        this.q = new MediaPlayer.OnBufferingUpdateListener() { // from class: com.oplus.aiunit.vision.wji
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i2) {
                SimpleVideoView.c(mediaPlayer, i2);
            }
        };
        this.o = context;
        View.inflate(context, R$layout.watch_face_simple_video_view, this);
        i();
    }
}
