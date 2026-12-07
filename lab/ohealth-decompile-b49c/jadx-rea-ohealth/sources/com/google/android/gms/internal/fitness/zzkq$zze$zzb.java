package com.google.android.gms.internal.fitness;

import com.oplus.aiunit.vision.ctr;
import com.oplus.aiunit.vision.htr;
import com.oplus.aiunit.vision.rsr;
import com.oplus.aiunit.vision.xbs;
import kotlin.text.Typography;

/* loaded from: classes3.dex */
public enum zzkq$zze$zzb implements rsr {
    PLATFORM_TYPE_UNKNOWN(0),
    PLATFORM_TYPE_BLE(1),
    PLATFORM_TYPE_ANDROID(2);

    private static final htr<zzkq$zze$zzb> zzjx = new htr<zzkq$zze$zzb>() { // from class: com.oplus.aiunit.vision.sbs
    };
    private final int value;

    zzkq$zze$zzb(int i) {
        this.value = i;
    }

    public static ctr zzec() {
        return xbs.a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zzkq$zze$zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.value + " name=" + name() + Typography.greater;
    }

    public final int zzc() {
        return this.value;
    }
}
