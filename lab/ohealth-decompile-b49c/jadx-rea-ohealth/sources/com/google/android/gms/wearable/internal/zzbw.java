package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.ChannelApi;
import com.oplus.aiunit.vision.kbe;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
final /* synthetic */ class zzbw implements kbe.a {
    static final /* synthetic */ zzbw zza = new zzbw();

    private /* synthetic */ zzbw() {
    }

    @Override // com.oplus.aiunit.vision.kbe.a
    public final /* synthetic */ Object convert(p2h p2hVar) {
        return zzbx.zzd(((ChannelApi.OpenChannelResult) p2hVar).getChannel());
    }
}
