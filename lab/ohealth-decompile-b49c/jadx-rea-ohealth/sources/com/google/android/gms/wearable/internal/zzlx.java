package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.NodeApi;
import com.oplus.aiunit.vision.kbe;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
final /* synthetic */ class zzlx implements kbe.a {
    static final /* synthetic */ zzlx zza = new zzlx();

    private /* synthetic */ zzlx() {
    }

    @Override // com.oplus.aiunit.vision.kbe.a
    public final /* synthetic */ Object convert(p2h p2hVar) {
        return ((NodeApi.GetLocalNodeResult) p2hVar).getNode();
    }
}
