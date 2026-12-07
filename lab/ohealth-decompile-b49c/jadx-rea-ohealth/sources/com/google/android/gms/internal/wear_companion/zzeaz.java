package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.Node;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
final /* synthetic */ class zzeaz implements Function1 {
    static final /* synthetic */ zzeaz zza = new zzeaz();

    private /* synthetic */ zzeaz() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        Node node = (Node) obj;
        String id = node.getId();
        boolean zIsNearby = node.isNearby();
        StringBuilder sb = new StringBuilder(String.valueOf(id).length() + 14 + String.valueOf(zIsNearby).length());
        sb.append("node ");
        sb.append(id);
        sb.append(": nearby=");
        sb.append(zIsNearby);
        return sb.toString();
    }
}
