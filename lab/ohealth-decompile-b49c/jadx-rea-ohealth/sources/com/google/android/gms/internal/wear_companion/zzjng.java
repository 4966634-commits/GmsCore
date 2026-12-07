package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;

/* loaded from: classes3.dex */
public enum zzjng {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(zzjhx.zzb),
    ENUM(null),
    MESSAGE(null);

    private final Object zzj;

    zzjng(Object obj) {
        this.zzj = obj;
    }
}
