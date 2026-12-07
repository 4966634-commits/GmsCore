package com.google.android.gms.internal.wear_companion;

import android.content.ContentProviderOperation;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzbgb implements zzbff {
    final /* synthetic */ ContentProviderOperation.Builder zza;
    final /* synthetic */ ArrayList zzb;
    final /* synthetic */ Map zzc;
    final /* synthetic */ zzbgd zzd;

    public zzbgb(zzbgd zzbgdVar, ContentProviderOperation.Builder builder, ArrayList arrayList, Map map, int i) {
        this.zza = builder;
        this.zzb = arrayList;
        this.zzc = map;
        Objects.requireNonNull(zzbgdVar);
        this.zzd = zzbgdVar;
    }
}
