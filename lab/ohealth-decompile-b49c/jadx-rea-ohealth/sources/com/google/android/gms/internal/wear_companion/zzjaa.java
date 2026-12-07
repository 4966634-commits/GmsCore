package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.Field;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class zzjaa {
    private final Field zza;

    public zzjaa(Field field) {
        Objects.requireNonNull(field);
        this.zza = field;
    }

    public final String toString() {
        return this.zza.toString();
    }
}
