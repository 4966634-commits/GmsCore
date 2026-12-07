package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzgfe extends zzbir {
    final /* synthetic */ ProducerScope zza;

    public zzgfe(ProducerScope producerScope) {
        this.zza = producerScope;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Object zzgeqVar;
        Throwable thM6382exceptionOrNullimpl;
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        String lastPathSegment = dataEvent.getDataItem().getUri().getLastPathSegment();
        if (lastPathSegment == null) {
            String str = zzgfl.zzg;
            if (Log.isLoggable(str, 5)) {
                Uri uri = dataEvent.getDataItem().getUri();
                new StringBuilder(String.valueOf(uri).length() + 49);
                Objects.toString(uri);
                Iterator<String> it = StringsKt.chunked("onDataChanged: Unable to parse package name from ".concat(String.valueOf(uri)), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
                return;
            }
            return;
        }
        zzgab zzgabVar = new zzgab(lastPathSegment, AppType.WATCH);
        if (dataEvent.getType() == 1) {
            zzadg zzadgVarZza = zzadg.zza(dataEvent.getDataItem().getData());
            zzgeqVar = new zzger(new zzgag(zzgabVar, zzadgVarZza.zzb(), zzadgVarZza.zzc()));
        } else {
            zzgeqVar = new zzgeq(zzgabVar);
        }
        Object objTrySendBlocking = ChannelsKt.trySendBlocking(this.zza, zzgeqVar);
        if (!(objTrySendBlocking instanceof ChannelResult.Failed) || (thM6382exceptionOrNullimpl = ChannelResult.m6382exceptionOrNullimpl(objTrySendBlocking)) == null) {
            return;
        }
        String str2 = zzgfl.zzg;
        if (Log.isLoggable(str2, 6)) {
            Iterator<String> it2 = StringsKt.chunked("Failed to send event.", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.e(str2, it2.next(), thM6382exceptionOrNullimpl);
            }
        }
    }
}
