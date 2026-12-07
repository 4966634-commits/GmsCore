package com.google.android.gms.internal.fitness;

import com.oplus.aiunit.vision.ctr;
import com.oplus.aiunit.vision.htr;
import com.oplus.aiunit.vision.jbs;
import com.oplus.aiunit.vision.rsr;
import kotlin.text.Typography;

/* loaded from: classes3.dex */
public enum zzkq$zzd$zza implements rsr {
    INTEGER(1),
    FLOAT_POINT(2),
    STRING(3),
    MAP(4),
    INTEGER_LIST(5),
    FLOAT_LIST(6),
    BLOB(7);

    private static final htr<zzkq$zzd$zza> zzjx = new htr<zzkq$zzd$zza>() { // from class: com.oplus.aiunit.vision.nbs
    };
    private final int value;

    zzkq$zzd$zza(int i) {
        this.value = i;
    }

    public static ctr zzec() {
        return jbs.a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zzkq$zzd$zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.value + " name=" + name() + Typography.greater;
    }

    public final int zzc() {
        return this.value;
    }
}
