package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.provider.Settings;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.annotation.WorkerThread;

/* loaded from: classes9.dex */
public class s92 {
    public static final boolean d;
    public static s92 e;
    public final Context b;
    public volatile SoundPool c = null;
    public final SparseIntArray a = new SparseIntArray();

    static {
        d = sd2.b || sd2.e("COUIAsyncSoundUtil", 3);
    }

    public s92(Context context) {
        this.b = context.getApplicationContext();
    }

    public static /* synthetic */ void a(int[] iArr) throws IllegalArgumentException {
        b();
        if (d) {
            Log.d("COUIAsyncSoundUtil", "sound pool initialized, load sound file");
        }
        for (int i : iArr) {
            s92 s92Var = e;
            s92Var.d(s92Var.b, i);
        }
    }

    public static void b() throws IllegalArgumentException {
        if (e.c == null) {
            if (d) {
                Log.d("COUIAsyncSoundUtil", "init sound pool");
            }
            e.c();
        }
    }

    public static void e(Context context, int i, float f, float f2, int i2, int i3, float f3) {
        if (e.c == null || !g(context)) {
            return;
        }
        e.f(i, f, f2, i2, i3, f3);
    }

    public static boolean g(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "sound_effects_enabled", 0) != 0;
    }

    public static void h(Context context, final int... iArr) {
        boolean z = d;
        if (z) {
            Log.d("COUIAsyncSoundUtil", "register, sound file num: " + iArr.length);
        }
        if (e == null) {
            if (z) {
                Log.d("COUIAsyncSoundUtil", "init util");
            }
            e = new s92(context);
        }
        ai2.f(1).i(new Runnable() { // from class: com.oplus.aiunit.vision.r92
            @Override // java.lang.Runnable
            public final void run() throws IllegalArgumentException {
                s92.a(iArr);
            }
        });
    }

    @WorkerThread
    public final void c() throws IllegalArgumentException {
        boolean z = d;
        if (z) {
            Log.d("COUIAsyncSoundUtil", "init sound pool begin");
        }
        SoundPool.Builder builder = new SoundPool.Builder();
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setFlags(128).setLegacyStreamType(1).build();
        builder.setMaxStreams(10);
        builder.setAudioAttributes(audioAttributesBuild);
        this.c = builder.build();
        if (z) {
            Log.d("COUIAsyncSoundUtil", "init sound pool end");
        }
    }

    @WorkerThread
    public final void d(Context context, int i) {
        boolean z = d;
        if (z) {
            Log.d("COUIAsyncSoundUtil", "load sound file id = " + i);
        }
        if (this.a.indexOfKey(i) < 0 || this.a.get(i) == 0) {
            this.a.put(i, this.c.load(context, i, 0));
        } else if (z) {
            Log.d("COUIAsyncSoundUtil", i + " already loaded");
        }
    }

    public final void f(int i, float f, float f2, int i2, int i3, float f3) {
        int i4 = this.a.get(i);
        if (d) {
            Log.d("COUIAsyncSoundUtil", "soundId = " + i4);
        }
        if (i4 != 0) {
            this.c.play(i4, f, f2, i2, i3, f3);
        }
    }
}
