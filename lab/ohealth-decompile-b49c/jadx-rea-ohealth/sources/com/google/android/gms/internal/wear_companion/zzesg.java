package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes3.dex */
public final class zzesg extends zzbir {
    final /* synthetic */ zzesi zza;

    public zzesg(zzesi zzesiVar) {
        this.zza = zzesiVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        try {
            String str = zzesj.zza;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                int type = dataEvent.getType();
                Uri uri = dataEvent.getDataItem().getUri();
                StringBuilder sb = new StringBuilder(String.valueOf(type).length() + 64 + String.valueOf(uri).length());
                sb.append("Received a data item via registered data client of type: ");
                sb.append(type);
                sb.append(", uri: ");
                sb.append(uri);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            if (dataEvent.getType() == 1) {
                DataItem dataItem = dataEvent.getDataItem();
                zzesi zzesiVar = this.zza;
                zzbjd zzbjdVar = zzesiVar.zzd;
                Intrinsics.checkNotNull(dataItem);
                DataMap dataMapZzh = zzbjdVar.zzh(dataItem);
                Uri uri2 = dataItem.getUri();
                Intrinsics.checkNotNullExpressionValue(uri2, "getUri(...)");
                BuildersKt__Builders_commonKt.launch$default(zzesiVar.zzf, null, null, new zzesh(zzesiVar, uri2, dataMapZzh, null), 3, null);
            }
        } catch (IllegalArgumentException e) {
            String str2 = zzesj.zza;
            if (Log.isLoggable(str2, 6)) {
                new StringBuilder(e.toString().length() + 46);
                e.toString();
                Iterator<String> it2 = StringsKt.chunked("Something went wrong while parsing data item: ".concat(e.toString()), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next());
                }
            }
        }
    }
}
