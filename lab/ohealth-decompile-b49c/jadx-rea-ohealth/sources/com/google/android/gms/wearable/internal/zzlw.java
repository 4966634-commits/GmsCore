package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.NodeApi;
import com.oplus.aiunit.vision.kbe;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
final /* synthetic */ class zzlw implements kbe.a {
    static final /* synthetic */ zzlw zza = new zzlw();

    private /* synthetic */ zzlw() {
    }

    @Override // com.oplus.aiunit.vision.kbe.a
    public final /* synthetic */ Object convert(p2h p2hVar) {
        return ((NodeApi.GetConnectedNodesResult) p2hVar).getNodes();
    }
}
