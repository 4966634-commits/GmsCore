package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.MessageApi;
import com.oplus.aiunit.vision.kbe;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
final /* synthetic */ class zzlb implements kbe.a {
    static final /* synthetic */ zzlb zza = new zzlb();

    private /* synthetic */ zzlb() {
    }

    @Override // com.oplus.aiunit.vision.kbe.a
    public final /* synthetic */ Object convert(p2h p2hVar) {
        return new Integer(((MessageApi.SendMessageResult) p2hVar).getRequestId());
    }
}
