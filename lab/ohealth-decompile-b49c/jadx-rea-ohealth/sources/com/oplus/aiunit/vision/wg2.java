package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.provider.Settings;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class wg2 {
    public static wg2 c;
    public HashMap<Integer, Integer> a = new HashMap<>();
    public SoundPool b;

    public wg2() throws IllegalArgumentException {
        b();
    }

    public static synchronized wg2 a() {
        try {
            if (c == null) {
                c = new wg2();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public final void b() throws IllegalArgumentException {
        SoundPool.Builder builder = new SoundPool.Builder();
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setFlags(128).setLegacyStreamType(1).build();
        builder.setMaxStreams(10);
        builder.setAudioAttributes(audioAttributesBuild);
        this.b = builder.build();
    }

    public int c(Context context, int i) {
        if (this.a.containsKey(Integer.valueOf(i))) {
            return this.a.get(Integer.valueOf(i)).intValue();
        }
        int iLoad = this.b.load(context, i, 0);
        this.a.put(Integer.valueOf(i), Integer.valueOf(iLoad));
        return iLoad;
    }

    public void d(Context context, int i, float f, float f2, int i2, int i3, float f3) {
        if (e(context)) {
            this.b.play(i, f, f2, i2, i3, f3);
        }
    }

    public final boolean e(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "sound_effects_enabled", 0) != 0;
    }

    public void setCompleteListener(SoundPool.OnLoadCompleteListener onLoadCompleteListener) {
        this.b.setOnLoadCompleteListener(onLoadCompleteListener);
    }
}
