package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.NodeApi;
import com.oplus.aiunit.vision.hbe;

/* loaded from: classes3.dex */
public final class zzlr implements NodeApi {
    @Override // com.google.android.gms.wearable.NodeApi
    public final hbe<NodeApi.GetConnectedNodesResult> getConnectedNodes(c cVar) {
        return cVar.a(new zzlo(this, cVar));
    }

    @Override // com.google.android.gms.wearable.NodeApi
    public final hbe<NodeApi.GetLocalNodeResult> getLocalNode(c cVar) {
        return cVar.a(new zzln(this, cVar));
    }
}
