package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzbko extends zzbir {
    final /* synthetic */ ProducerScope zza;
    final /* synthetic */ zzbkq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ String zzd;

    public zzbko(ProducerScope producerScope, zzbkq zzbkqVar, String str, String str2) {
        this.zza = producerScope;
        this.zzb = zzbkqVar;
        this.zzc = str;
        this.zzd = str2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        if (dataEvent.getType() == 2) {
            String str = zzbkq.zzd;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Received data item delete. Ignoring", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
                return;
            }
            return;
        }
        String str2 = this.zzc;
        String str3 = this.zzd;
        String str4 = zzbkq.zzd;
        if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 33 + String.valueOf(str3).length());
            sb.append("Received data item from ");
            sb.append(str2);
            sb.append(" on path ");
            sb.append(str3);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str4.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str4, it2.next());
            }
        }
        ProducerScope producerScope = this.zza;
        zzbjd zzbjdVar = this.zzb.zzc;
        DataItem dataItem = dataEvent.getDataItem();
        Intrinsics.checkNotNullExpressionValue(dataItem, "getDataItem(...)");
        ChannelsKt.trySendBlocking(producerScope, zzbjdVar.zza(dataItem));
    }
}
