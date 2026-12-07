package com.google.android.gms.internal.fitness;

import com.oplus.aiunit.vision.ctr;
import com.oplus.aiunit.vision.fbs;
import com.oplus.aiunit.vision.htr;
import com.oplus.aiunit.vision.rsr;
import kotlin.text.Typography;

/* loaded from: classes3.dex */
public enum zzkq$zzb$zzc implements rsr {
    RAW(0),
    DERIVED(1),
    CLEANED(2),
    CONVERTED(3);

    private static final htr<zzkq$zzb$zzc> zzjx = new htr<zzkq$zzb$zzc>() { // from class: com.oplus.aiunit.vision.bbs
    };
    private final int value;

    zzkq$zzb$zzc(int i) {
        this.value = i;
    }

    public static ctr zzec() {
        return fbs.a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zzkq$zzb$zzc.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.value + " name=" + name() + Typography.greater;
    }

    public final int zzc() {
        return this.value;
    }
}
