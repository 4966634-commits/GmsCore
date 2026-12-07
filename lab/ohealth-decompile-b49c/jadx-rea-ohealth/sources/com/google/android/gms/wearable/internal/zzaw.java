package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.CapabilityApi;
import com.oplus.aiunit.vision.kbe;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
final /* synthetic */ class zzaw implements kbe.a {
    static final /* synthetic */ zzaw zza = new zzaw();

    private /* synthetic */ zzaw() {
    }

    @Override // com.oplus.aiunit.vision.kbe.a
    public final /* synthetic */ Object convert(p2h p2hVar) {
        return ((CapabilityApi.GetAllCapabilitiesResult) p2hVar).getAllCapabilities();
    }
}
