package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import androidx.media3.common.MimeTypes;
import com.heytap.health.watch.commonsync.R$raw;
import java.io.IOException;

/* loaded from: classes2.dex */
public class kq7 {
    public Context a;
    public int b;
    public int c;
    public MediaPlayer d;
    public AudioManager e;
    public AudioAttributes f;
    public boolean g;

    public static class a {
        public static final kq7 a = new kq7();
    }

    public static kq7 d() {
        return a.a;
    }

    public boolean e() {
        return this.d.isPlaying();
    }

    public final /* synthetic */ void f(MediaPlayer mediaPlayer) throws IllegalStateException {
        p75.a("FindPhoneUtil", "onPrepared");
        this.b = this.e.getStreamVolume(4);
        p75.a("FindPhoneUtil", "playRing curVolume = " + this.b);
        this.c = this.e.getStreamMaxVolume(4);
        p75.a("FindPhoneUtil", "playRing maxVolume = " + this.c);
        this.e.setStreamVolume(4, this.c, 0);
        this.d.start();
    }

    public final /* synthetic */ void g(MediaPlayer mediaPlayer) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        p75.a("FindPhoneUtil", "onCompletion");
        this.e.setStreamVolume(4, this.b, 0);
        if (!this.g) {
            k();
        } else {
            this.g = false;
            i();
        }
    }

    public final /* synthetic */ boolean h(MediaPlayer mediaPlayer, int i, int i2) throws IllegalStateException {
        p75.a("FindPhoneUtil", "onError");
        this.e.setStreamVolume(4, this.b, 0);
        k();
        return false;
    }

    public void i() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        try {
            p75.a("FindPhoneUtil", "call playRing");
            String str = "android.resource://" + this.a.getPackageName() + "/" + R$raw.find_phone_audio;
            this.d.reset();
            this.d.setDataSource(this.a, Uri.parse(str));
            this.d.setAudioAttributes(this.f);
            this.d.setVolume(1.0f, 1.0f);
            this.d.prepareAsync();
        } catch (IOException | IllegalStateException e) {
            p75.b("FindPhoneUtil", "playRing exception: " + e.getMessage());
        }
        this.d.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.oplus.aiunit.vision.hq7
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
                this.i.f(mediaPlayer);
            }
        });
        this.d.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.oplus.aiunit.vision.iq7
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                this.i.g(mediaPlayer);
            }
        });
        this.d.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.oplus.aiunit.vision.jq7
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                return this.i.h(mediaPlayer, i, i2);
            }
        });
    }

    public void j(boolean z) {
        this.g = z;
    }

    public void k() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.d;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return;
        }
        try {
            this.d.stop();
        } catch (IllegalStateException e) {
            p75.a("FindPhoneUtil", "play media state exception: " + e.getMessage());
        }
    }

    public kq7() {
        this.a = jf8.a();
        this.d = new MediaPlayer();
        this.e = (AudioManager) this.a.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.f = new AudioAttributes.Builder().setLegacyStreamType(4).build();
    }
}
