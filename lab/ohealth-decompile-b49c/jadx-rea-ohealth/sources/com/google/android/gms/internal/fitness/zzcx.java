package com.google.android.gms.internal.fitness;

import com.google.android.gms.fitness.result.BleDevicesResult;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.j2r;

/* loaded from: classes3.dex */
final class zzcx extends zzep {
    private final ea1<BleDevicesResult> zzpa;

    private zzcx(ea1<BleDevicesResult> ea1Var) {
        this.zzpa = ea1Var;
    }

    @Override // com.google.android.gms.internal.fitness.zzem
    public final void zza(BleDevicesResult bleDevicesResult) {
        this.zzpa.setResult(bleDevicesResult);
    }

    public /* synthetic */ zzcx(ea1 ea1Var, j2r j2rVar) {
        this(ea1Var);
    }
}
