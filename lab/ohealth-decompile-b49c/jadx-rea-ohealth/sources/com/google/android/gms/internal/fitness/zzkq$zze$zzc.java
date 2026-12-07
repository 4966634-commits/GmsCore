package com.google.android.gms.internal.fitness;

import com.oplus.aiunit.vision.ctr;
import com.oplus.aiunit.vision.htr;
import com.oplus.aiunit.vision.rsr;
import com.oplus.aiunit.vision.tcs;
import kotlin.text.Typography;

/* loaded from: classes3.dex */
public enum zzkq$zze$zzc implements rsr {
    UNKNOWN(0),
    PHONE(1),
    TABLET(2),
    WATCH(3),
    CHEST_STRAP(4),
    SCALE(5),
    HEAD_MOUNTED(6),
    SMART_DISPLAY(7);

    private static final htr<zzkq$zze$zzc> zzjx = new htr<zzkq$zze$zzc>() { // from class: com.oplus.aiunit.vision.ycs
    };
    private final int value;

    zzkq$zze$zzc(int i) {
        this.value = i;
    }

    public static ctr zzec() {
        return tcs.a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zzkq$zze$zzc.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.value + " name=" + name() + Typography.greater;
    }

    public final int zzc() {
        return this.value;
    }
}
