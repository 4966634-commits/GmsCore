package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.text.TextUtils;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class jqo implements SoundPool.OnLoadCompleteListener {
    public Context a;
    public SoundPool b;
    public HashMap<String, Integer> c = new HashMap<>();

    public jqo(Context context) throws IllegalArgumentException {
        this.a = context;
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        builder.setLegacyStreamType(3);
        builder.setContentType(2);
        SoundPool.Builder builder2 = new SoundPool.Builder();
        builder2.setMaxStreams(10);
        builder2.setAudioAttributes(builder.build());
        this.b = builder2.build();
        a();
    }

    public final void a() {
        f2b.o("VoicePlayer", "loadRes:");
    }

    public void b(int i) {
        if (this.c.get(Integer.valueOf(i)) != null) {
            d(this.c.get(Integer.valueOf(i)).intValue());
            return;
        }
        f2b.o("VoicePlayer", "get(rawId) == null");
        int iLoad = this.b.load(this.a, i, 0);
        this.b.setOnLoadCompleteListener(this);
        this.c.put(String.valueOf(i), Integer.valueOf(iLoad));
    }

    public void c(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            if (this.c.get(str2) != null) {
                Integer num = this.c.get(str2);
                if (num != null) {
                    d(num.intValue());
                    return;
                }
                return;
            }
            f2b.o("VoicePlayer", "get(name) == null");
            Integer numValueOf = Integer.valueOf(this.b.load(str + str2, 0));
            this.b.setOnLoadCompleteListener(this);
            this.c.put(str2, numValueOf);
        } catch (Resources.NotFoundException unused) {
            f2b.g("VoicePlayer", "Resources not found : name = " + str2);
        }
    }

    public final synchronized void d(int i) {
        f2b.o("VoicePlayer", "playInternal:" + i);
        this.b.autoPause();
        this.b.play(i, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    public void e(Context context, int i, int i2) {
        int iLoad = this.b.load(context, i, 1);
        this.b.autoPause();
        this.b.play(iLoad, 1.0f, 1.0f, 0, i2, 1.0f);
    }

    public void f() {
        SoundPool soundPool = this.b;
        if (soundPool != null) {
            soundPool.autoPause();
            this.b.release();
        }
    }

    @Override // android.media.SoundPool.OnLoadCompleteListener
    public void onLoadComplete(SoundPool soundPool, int i, int i2) {
        f2b.o("VoicePlayer", "onLoadComplete:" + i2);
        d(i);
    }
}
