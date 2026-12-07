package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.DataApi;
import com.oplus.aiunit.vision.kbe;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
final /* synthetic */ class zzgv implements kbe.a {
    static final /* synthetic */ zzgv zza = new zzgv();

    private /* synthetic */ zzgv() {
    }

    @Override // com.oplus.aiunit.vision.kbe.a
    public final /* synthetic */ Object convert(p2h p2hVar) {
        return new Integer(((DataApi.DeleteDataItemsResult) p2hVar).getNumDeleted());
    }
}
