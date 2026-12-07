package com.oplus.aiunit.vision;

import android.media.MediaPlayer;
import com.oplus.aiunit.vision.rlc;
import java.io.IOException;

/* loaded from: classes9.dex */
public class dc0 implements rlc, MediaPlayer.OnCompletionListener {
    public final ma0 i;
    public MediaPlayer j;
    public boolean k = true;
    public boolean l = false;
    public float m = 1.0f;

    public dc0(ma0 ma0Var, MediaPlayer mediaPlayer) {
        this.i = ma0Var;
        this.j = mediaPlayer;
        mediaPlayer.setOnCompletionListener(this);
    }

    public boolean b() {
        MediaPlayer mediaPlayer = this.j;
        if (mediaPlayer == null) {
            return false;
        }
        try {
            return mediaPlayer.isPlaying();
        } catch (IllegalStateException e) {
            ec8.a.error("AndroidMusic", "Error while checking isPlaying", e);
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        MediaPlayer mediaPlayer = this.j;
        if (mediaPlayer == null) {
            return;
        }
        try {
            try {
                mediaPlayer.release();
            } catch (Throwable unused) {
                ec8.a.c("AndroidMusic", "Error while disposing AndroidMusic instance, non-fatal");
            }
        } finally {
            this.j = null;
            this.i.g(this);
        }
    }

    public void h() throws IllegalStateException, IOException {
        MediaPlayer mediaPlayer = this.j;
        if (mediaPlayer == null) {
            return;
        }
        try {
            if (!this.k) {
                mediaPlayer.prepare();
                this.k = true;
            }
            this.j.start();
        } catch (IOException | IllegalStateException e) {
            ec8.a.error("AndroidMusic", "Error trying to play music", e);
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
    }

    public void pause() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.j;
        if (mediaPlayer == null) {
            return;
        }
        try {
            if (mediaPlayer.isPlaying()) {
                this.j.pause();
            }
        } catch (IllegalStateException e) {
            ec8.a.error("AndroidMusic", "Error trying to pause music", e);
        }
        this.l = false;
    }

    @Override // com.oplus.aiunit.vision.rlc
    public void setOnCompletionListener(rlc.a aVar) {
    }
}
