package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.Channel;
import com.oplus.aiunit.vision.kbe;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
final /* synthetic */ class zzbp implements kbe.a {
    static final /* synthetic */ zzbp zza = new zzbp();

    private /* synthetic */ zzbp() {
    }

    @Override // com.oplus.aiunit.vision.kbe.a
    public final /* synthetic */ Object convert(p2h p2hVar) {
        return ((Channel.GetInputStreamResult) p2hVar).getInputStream();
    }
}
