package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzhze extends zzbir {
    final /* synthetic */ zzhzg zza;
    final /* synthetic */ ProducerScope zzb;

    public zzhze(zzhzg zzhzgVar, ProducerScope producerScope) {
        this.zza = zzhzgVar;
        this.zzb = producerScope;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        int type = dataEvent.getType();
        if (type == 1) {
            zzhzg zzhzgVar = this.zza;
            zzbjd zzbjdVar = zzhzgVar.zzb;
            DataItem dataItem = dataEvent.getDataItem();
            Intrinsics.checkNotNullExpressionValue(dataItem, "getDataItem(...)");
            BuildersKt__Builders_commonKt.launch$default(zzhzgVar.zzi, null, null, new zzhzd(zzhzgVar, zzbjdVar.zza(dataItem), this.zzb, null), 3, null);
            return;
        }
        if (type != 2) {
            return;
        }
        zzhzg zzhzgVar2 = this.zza;
        Uri uri = dataEvent.getDataItem().getUri();
        Intrinsics.checkNotNullExpressionValue(uri, "getUri(...)");
        zzhzgVar2.zzn(uri);
        BuildersKt__Builders_commonKt.launch$default(zzhzgVar2.zzi, null, null, new zzhzc(this.zzb, zzhzgVar2, null), 3, null);
    }
}
