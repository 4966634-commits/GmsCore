package com.oplus.aiunit.vision;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Handler;
import androidx.media3.common.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class hqo {
    public MediaPlayer b;
    public ScheduledExecutorService c;
    public Runnable d;
    public int f;
    public AudioManager g;
    public AudioFocusRequest h;
    public String k;
    public final String a = "VoiceMediaPlayer";
    public boolean e = false;
    public final Object i = new Object();
    public final Handler j = new Handler();
    public final ArrayList<MediaPlayer.OnCompletionListener> l = new ArrayList<>();
    public final AudioManager.OnAudioFocusChangeListener m = new AudioManager.OnAudioFocusChangeListener() { // from class: com.oplus.aiunit.vision.cqo
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(int i) throws IllegalStateException {
            this.i.j(i);
        }
    };

    public hqo() throws IllegalArgumentException {
        f();
    }

    public void addOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        if (this.l.contains(onCompletionListener)) {
            return;
        }
        this.l.add(onCompletionListener);
    }

    public final void f() throws IllegalArgumentException {
        this.b = new MediaPlayer();
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        if (Build.VERSION.SDK_INT >= 32) {
            builder.setIsContentSpatialized(true);
        }
        this.b.setAudioAttributes(builder.build());
        this.b.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.oplus.aiunit.vision.dqo
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                this.i.g(mediaPlayer);
            }
        });
        this.b.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.oplus.aiunit.vision.eqo
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                this.i.h(mediaPlayer);
            }
        });
        this.b.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.oplus.aiunit.vision.fqo
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                return this.i.i(mediaPlayer, i, i2);
            }
        });
        this.g = (AudioManager) jf8.a().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.h = new AudioFocusRequest.Builder(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(2).build()).setAcceptsDelayedFocusGain(true).setOnAudioFocusChangeListener(this.m, this.j).build();
    }

    public final /* synthetic */ void g(MediaPlayer mediaPlayer) {
        f2b.c("VoiceMediaPlayer", "listener onCompletion");
        s();
        this.f = 0;
        this.g.abandonAudioFocusRequest(this.h);
        Iterator<MediaPlayer.OnCompletionListener> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().onCompletion(mediaPlayer);
        }
    }

    public final /* synthetic */ void h(MediaPlayer mediaPlayer) {
        f2b.c("VoiceMediaPlayer", "listener onPrepared");
    }

    public final /* synthetic */ boolean i(MediaPlayer mediaPlayer, int i, int i2) throws IllegalStateException {
        f2b.o("VoiceMediaPlayer", "listener player error:" + i + "/" + i2);
        m();
        return false;
    }

    public final /* synthetic */ void j(int i) throws IllegalStateException {
        f2b.o("VoiceMediaPlayer", "focusChangeListener:" + i + "/thread:" + Thread.currentThread().getId());
        if (i == -1) {
            l();
        } else if (i == -2) {
            l();
        } else if (i == -3) {
            l();
        }
    }

    public final /* synthetic */ void k() {
        f2b.c("VoiceMediaPlayer", "runnable:" + this.e);
        if (this.e) {
            return;
        }
        t();
    }

    public final void l() throws IllegalStateException {
        m();
    }

    public void m() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
            this.e = true;
            s();
        }
    }

    public boolean n(String str, String str2) {
        this.k = str + str2;
        return o(false);
    }

    public final boolean o(boolean z) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        try {
            this.b.reset();
            this.b.setDataSource(this.k);
            this.b.prepare();
            if (z && this.f > 0) {
                f2b.c("VoiceMediaPlayer", "seekTo:" + this.f);
                this.b.seekTo(this.f);
            }
            return q();
        } catch (IOException e) {
            f2b.o("VoiceMediaPlayer", "startPlay error:" + e.getMessage());
            return false;
        }
    }

    public void p() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.b.release();
            this.b = null;
        }
        this.l.clear();
        this.g.abandonAudioFocusRequest(this.h);
        s();
    }

    public final boolean q() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer == null || mediaPlayer.isPlaying()) {
            f2b.o("VoiceMediaPlayer", "startPlay mMediaPlayer state error");
            return false;
        }
        this.b.start();
        this.e = false;
        r();
        return true;
    }

    public final void r() {
        this.c = Executors.newSingleThreadScheduledExecutor();
        Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.gqo
            @Override // java.lang.Runnable
            public final void run() {
                this.i.k();
            }
        };
        this.d = runnable;
        this.c.scheduleAtFixedRate(runnable, 0L, 1L, TimeUnit.SECONDS);
    }

    public final void s() {
        ScheduledExecutorService scheduledExecutorService = this.c;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.c = null;
            this.d = null;
        }
    }

    public final void t() {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return;
        }
        int currentPosition = this.b.getCurrentPosition();
        int duration = this.b.getDuration();
        this.f = currentPosition;
        f2b.c("VoiceMediaPlayer", "playing duration:" + duration + "/current:" + currentPosition + "/progress:" + ((int) (((currentPosition * 1.0f) / duration) * 100.0f)));
    }
}
