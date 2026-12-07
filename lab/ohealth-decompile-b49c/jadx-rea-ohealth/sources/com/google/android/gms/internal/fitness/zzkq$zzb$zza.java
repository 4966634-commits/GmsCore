package com.google.android.gms.internal.fitness;

import com.oplus.aiunit.vision.ctr;
import com.oplus.aiunit.vision.htr;
import com.oplus.aiunit.vision.rsr;
import com.oplus.aiunit.vision.sas;
import kotlin.text.Typography;

/* loaded from: classes3.dex */
public enum zzkq$zzb$zza implements rsr {
    DATA_QUALITY_UNKNOWN(0),
    DATA_QUALITY_BLOOD_PRESSURE_ESH2002(1),
    DATA_QUALITY_BLOOD_PRESSURE_ESH2010(2),
    DATA_QUALITY_BLOOD_PRESSURE_AAMI(3),
    DATA_QUALITY_BLOOD_PRESSURE_BHS_A_A(4),
    DATA_QUALITY_BLOOD_PRESSURE_BHS_A_B(5),
    DATA_QUALITY_BLOOD_PRESSURE_BHS_B_A(6),
    DATA_QUALITY_BLOOD_PRESSURE_BHS_B_B(7),
    DATA_QUALITY_BLOOD_GLUCOSE_ISO151972003(8),
    DATA_QUALITY_BLOOD_GLUCOSE_ISO151972013(9);

    private static final htr<zzkq$zzb$zza> zzjx = new htr<zzkq$zzb$zza>() { // from class: com.oplus.aiunit.vision.xas
    };
    private final int value;

    zzkq$zzb$zza(int i) {
        this.value = i;
    }

    public static ctr zzec() {
        return sas.a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zzkq$zzb$zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.value + " name=" + name() + Typography.greater;
    }

    public final int zzc() {
        return this.value;
    }
}
