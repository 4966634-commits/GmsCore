package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzequ extends zzbir {
    final /* synthetic */ zzerj zza;

    public zzequ(zzerj zzerjVar) {
        this.zza = zzerjVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        try {
            String str = zzerk.zza;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                int type = dataEvent.getType();
                StringBuilder sb = new StringBuilder(String.valueOf(type).length() + 57);
                sb.append("Received a data item via registered data client of type: ");
                sb.append(type);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            DataItem dataItem = dataEvent.getDataItem();
            String lastPathSegment = dataItem.getUri().getLastPathSegment();
            if (lastPathSegment == null) {
                return;
            }
            int type2 = dataEvent.getType();
            if (type2 == 1) {
                zzerj zzerjVar = this.zza;
                zzbjd zzbjdVar = zzerjVar.zzb;
                Intrinsics.checkNotNull(dataItem);
                zzerjVar.zzv(lastPathSegment, zzbjdVar.zzh(dataItem));
                return;
            }
            if (type2 == 2) {
                this.zza.zzw(lastPathSegment);
                return;
            }
            String str2 = zzerk.zza;
            if (Log.isLoggable(str2, 5)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(type2).length() + 26);
                sb2.append("Unexpected DataEventType: ");
                sb2.append(type2);
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str2, it2.next());
                }
            }
        } catch (IllegalArgumentException e) {
            String str3 = zzerk.zza;
            if (Log.isLoggable(str3, 6)) {
                new StringBuilder(e.toString().length() + 46);
                e.toString();
                Iterator<String> it3 = StringsKt.chunked("Something went wrong while parsing data item: ".concat(e.toString()), 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str3, it3.next());
                }
            }
        }
    }
}
