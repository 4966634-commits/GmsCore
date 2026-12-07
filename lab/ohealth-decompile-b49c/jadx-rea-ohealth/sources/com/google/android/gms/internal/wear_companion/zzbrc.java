package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import com.google.android.libraries.wear.common.result.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzbrc extends zzbir {
    final /* synthetic */ zzbrh zza;
    final /* synthetic */ ProducerScope zzb;

    public zzbrc(zzbrh zzbrhVar, ProducerScope producerScope) {
        this.zza = zzbrhVar;
        this.zzb = producerScope;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        int type = dataEvent.getType();
        if (type != 1) {
            if (type != 2) {
                return;
            }
            String[] strArr = zzbri.zzc;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("Delete event received. Ignoring.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
                return;
            }
            return;
        }
        String[] strArr2 = zzbri.zzc;
        if (Log.isLoggable(strArr2[0], 4)) {
            for (String str3 : StringsKt.chunked("Change event received", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.i(strArr2[0], sb2.toString());
            }
        }
        zzbrh zzbrhVar = this.zza;
        zzbjd zzbjdVarZzb = zzbrhVar.zzb();
        DataItem dataItem = dataEvent.getDataItem();
        Intrinsics.checkNotNullExpressionValue(dataItem, "getDataItem(...)");
        Object objTrySendBlocking = ChannelsKt.trySendBlocking(this.zzb, Result.m4794boximpl(zzbrhVar.zzl(zzbjdVarZzb.zza(dataItem), zzbri.zzc)));
        if (objTrySendBlocking instanceof ChannelResult.Failed) {
            ChannelResult.m6382exceptionOrNullimpl(objTrySendBlocking);
            String[] strArr3 = zzbri.zzc;
            if (Log.isLoggable(strArr3[0], 6)) {
                for (String str5 : StringsKt.chunked("Downstream has been cancelled or failed", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str6 = strArr3[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb3.append(str6);
                    sb3.append(" ");
                    sb3.append(str5);
                    Log.e(strArr3[0], sb3.toString());
                }
            }
        }
    }
}
