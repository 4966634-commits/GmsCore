package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzhye extends zzbir {
    final /* synthetic */ zzhyg zza;
    final /* synthetic */ ProducerScope zzb;

    public zzhye(zzhyg zzhygVar, ProducerScope producerScope) {
        this.zza = zzhygVar;
        this.zzb = producerScope;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        if (dataEvent.getType() != 1) {
            String[] strArr = this.zza.zzf;
            if (Log.isLoggable(strArr[0], 6)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                Uri uri = dataEvent.getDataItem().getUri();
                StringBuilder sb = new StringBuilder(String.valueOf(uri).length() + 44);
                sb.append("DataItem ");
                sb.append(uri);
                sb.append(" deleted. This should never happen.");
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.e(strArr[0], sb2.toString());
                }
                return;
            }
            return;
        }
        zzhyg zzhygVar = this.zza;
        String[] strArr2 = zzhygVar.zzf;
        if (Log.isLoggable(strArr2[0], zzbne.zza() ? 3 : 4)) {
            for (String str3 : StringsKt.chunked("Data event received", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb3.append(str4);
                sb3.append(" ");
                sb3.append(str3);
                Log.d(strArr2[0], sb3.toString());
            }
        }
        ProducerScope producerScope = this.zzb;
        DataItem dataItem = dataEvent.getDataItem();
        Intrinsics.checkNotNullExpressionValue(dataItem, "getDataItem(...)");
        Object objTrySendBlocking = ChannelsKt.trySendBlocking(producerScope, zzhyg.zzb(zzhygVar, dataItem));
        if (objTrySendBlocking instanceof ChannelResult.Failed) {
            Throwable thM6382exceptionOrNullimpl = ChannelResult.m6382exceptionOrNullimpl(objTrySendBlocking);
            if (thM6382exceptionOrNullimpl == null) {
                throw new IllegalStateException("trySendBlocking should never fail with a null exception");
            }
            String[] strArr3 = zzhygVar.zzf;
            if (Log.isLoggable(strArr3[0], 5)) {
                for (String str5 : StringsKt.chunked("Failed to send version info", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str6 = strArr3[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb4.append(str6);
                    sb4.append(" ");
                    sb4.append(str5);
                    Log.w(strArr3[0], sb4.toString(), thM6382exceptionOrNullimpl);
                }
            }
        }
        ChannelResult.m6378boximpl(objTrySendBlocking);
    }
}
