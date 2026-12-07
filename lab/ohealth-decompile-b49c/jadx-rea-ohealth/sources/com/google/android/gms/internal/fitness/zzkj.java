package com.google.android.gms.internal.fitness;

import androidx.camera.video.AudioStats;

/* loaded from: classes3.dex */
public enum zzkj {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(zzfx.zzub),
    ENUM(null),
    MESSAGE(null);

    private final Object zzzb;

    zzkj(Object obj) {
        this.zzzb = obj;
    }
}
