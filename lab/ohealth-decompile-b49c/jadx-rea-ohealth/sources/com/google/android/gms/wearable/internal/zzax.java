package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.CapabilityApi;
import com.oplus.aiunit.vision.kbe;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
final /* synthetic */ class zzax implements kbe.a {
    static final /* synthetic */ zzax zza = new zzax();

    private /* synthetic */ zzax() {
    }

    @Override // com.oplus.aiunit.vision.kbe.a
    public final /* synthetic */ Object convert(p2h p2hVar) {
        return ((CapabilityApi.GetCapabilityResult) p2hVar).getCapability();
    }
}
