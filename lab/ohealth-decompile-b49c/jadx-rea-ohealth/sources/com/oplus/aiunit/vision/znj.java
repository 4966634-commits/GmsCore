package com.oplus.aiunit.vision;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Handler;
import android.text.TextUtils;
import androidx.media3.common.MimeTypes;
import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class znj {
    public MediaPlayer b;
    public ScheduledExecutorService c;
    public Runnable d;
    public bpe e;
    public ir0 g;
    public int h;
    public AudioManager i;
    public AudioFocusRequest j;
    public final String a = "MediaPlayerUtil";
    public boolean f = false;
    public final Object k = new Object();
    public final Handler l = new Handler();
    public AudioManager.OnAudioFocusChangeListener m = new AudioManager.OnAudioFocusChangeListener() { // from class: com.oplus.aiunit.vision.unj
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(int i) throws IllegalStateException {
            this.i.j(i);
        }
    };

    public znj() {
        f();
    }

    public final void f() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.b = mediaPlayer;
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.oplus.aiunit.vision.vnj
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                this.i.g(mediaPlayer2);
            }
        });
        this.b.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.oplus.aiunit.vision.wnj
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer2) {
                this.i.h(mediaPlayer2);
            }
        });
        this.b.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.oplus.aiunit.vision.xnj
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                return this.i.i(mediaPlayer2, i, i2);
            }
        });
        this.i = (AudioManager) jf8.a().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.j = new AudioFocusRequest.Builder(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(2).build()).setAcceptsDelayedFocusGain(true).setOnAudioFocusChangeListener(this.m, this.l).build();
    }

    public final /* synthetic */ void g(MediaPlayer mediaPlayer) {
        ir0 ir0Var;
        f2b.c("MediaPlayerUtil", "listener onCompletion");
        t();
        this.h = 0;
        bpe bpeVar = this.e;
        if (bpeVar != null && (ir0Var = this.g) != null) {
            bpeVar.c(ir0Var, 0);
            this.e.b(this.g);
        }
        this.i.abandonAudioFocusRequest(this.j);
    }

    public final /* synthetic */ void h(MediaPlayer mediaPlayer) {
        f2b.c("MediaPlayerUtil", "listener onPrepared");
    }

    public final /* synthetic */ boolean i(MediaPlayer mediaPlayer, int i, int i2) throws IllegalStateException {
        ir0 ir0Var;
        f2b.o("MediaPlayerUtil", "listener player error:" + i + "/" + i2);
        bpe bpeVar = this.e;
        if (bpeVar != null && (ir0Var = this.g) != null) {
            bpeVar.a(ir0Var);
        }
        m();
        return false;
    }

    public final /* synthetic */ void j(int i) throws IllegalStateException {
        f2b.o("MediaPlayerUtil", "focusChangeListener:" + i + "/thread:" + Thread.currentThread().getId());
        if (i == -1) {
            l();
        } else if (i == -2) {
            l();
        } else if (i == -3) {
            l();
        }
    }

    public final /* synthetic */ void k() {
        f2b.c("MediaPlayerUtil", "runnable:" + this.f);
        if (this.f) {
            return;
        }
        u();
    }

    public final void l() throws IllegalStateException {
        ir0 ir0Var;
        m();
        bpe bpeVar = this.e;
        if (bpeVar == null || (ir0Var = this.g) == null) {
            return;
        }
        bpeVar.a(ir0Var);
    }

    public void m() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
            this.f = true;
            t();
        }
    }

    public final boolean n() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        try {
            this.b.reset();
            this.b.setDataSource(this.g.j());
            this.b.prepare();
            if (this.h > 0) {
                f2b.c("MediaPlayerUtil", "seekTo:" + this.h);
                this.b.seekTo(this.h);
            }
            return q();
        } catch (IOException e) {
            this.g = null;
            f2b.o("MediaPlayerUtil", "startPlay error:" + e.getMessage());
            return false;
        }
    }

    public void o() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.b.release();
            this.b = null;
        }
        this.i.abandonAudioFocusRequest(this.j);
        t();
    }

    public void p(bpe bpeVar) {
        this.e = bpeVar;
    }

    public final boolean q() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer == null || mediaPlayer.isPlaying()) {
            f2b.o("MediaPlayerUtil", "startPlay mMediaPlayer state error");
            return false;
        }
        this.b.start();
        this.f = false;
        s();
        return true;
    }

    public boolean r(ir0 ir0Var) {
        boolean zN = false;
        if (ir0Var.j() == null || ir0Var.j().isEmpty()) {
            f2b.o("MediaPlayerUtil", "path is empty");
            return false;
        }
        ir0 ir0Var2 = this.g;
        if (ir0Var2 == null || !TextUtils.equals(ir0Var2.j(), ir0Var.j())) {
            this.h = 0;
        }
        this.g = ir0Var;
        int iRequestAudioFocus = this.i.requestAudioFocus(this.j);
        f2b.o("MediaPlayerUtil", "requestAudioFocus res:" + iRequestAudioFocus);
        synchronized (this.k) {
            try {
                if (iRequestAudioFocus != 0) {
                    if (iRequestAudioFocus == 1) {
                        zN = n();
                    } else if (iRequestAudioFocus == 2) {
                        this.i.abandonAudioFocusRequest(this.j);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zN;
    }

    public final void s() {
        this.c = iw8.f();
        Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.ynj
            @Override // java.lang.Runnable
            public final void run() {
                this.i.k();
            }
        };
        this.d = runnable;
        this.c.scheduleAtFixedRate(runnable, 0L, 1L, TimeUnit.SECONDS);
    }

    public final void t() {
        ScheduledExecutorService scheduledExecutorService = this.c;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.c = null;
            this.d = null;
        }
    }

    public final void u() {
        ir0 ir0Var;
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return;
        }
        int currentPosition = this.b.getCurrentPosition();
        int duration = this.b.getDuration();
        this.h = currentPosition;
        int i = (int) (((currentPosition * 1.0f) / duration) * 100.0f);
        f2b.c("MediaPlayerUtil", "playing duration:" + duration + "/current:" + currentPosition + "/progress:" + i);
        bpe bpeVar = this.e;
        if (bpeVar == null || (ir0Var = this.g) == null) {
            return;
        }
        bpeVar.c(ir0Var, i);
    }
}
