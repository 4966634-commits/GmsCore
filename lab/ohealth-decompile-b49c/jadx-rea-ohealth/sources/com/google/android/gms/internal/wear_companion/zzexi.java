package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzexi extends zzbir {
    private final zzeoo zza;
    private final zzbjj zzb;

    public zzexi(zzeoo notificationDismissalHandler, zzbjj liveListenerDataClient) {
        Intrinsics.checkNotNullParameter(notificationDismissalHandler, "notificationDismissalHandler");
        Intrinsics.checkNotNullParameter(liveListenerDataClient, "liveListenerDataClient");
        this.zza = notificationDismissalHandler;
        this.zzb = liveListenerDataClient;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        if (dataEvent.getType() != 2) {
            String str = zzexj.zza;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Received data item update event, ignoring", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
                return;
            }
            return;
        }
        String str2 = zzexj.zza;
        if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
            Uri uri = dataEvent.getDataItem().getUri();
            new StringBuilder(String.valueOf(uri).length() + 34);
            Objects.toString(uri);
            Iterator<String> it2 = StringsKt.chunked("Received data item deletion event ".concat(String.valueOf(uri)), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
        zzfbc zzfbcVar = zzfbd.zza;
        Uri uri2 = dataEvent.getDataItem().getUri();
        Intrinsics.checkNotNullExpressionValue(uri2, "getUri(...)");
        Intrinsics.checkNotNullParameter(uri2, "uri");
        String path = uri2.getPath();
        Intrinsics.checkNotNull(path);
        this.zza.zzb(zzfbcVar.zza(path));
    }

    public final void zzc() {
        this.zzb.zza("*", "/bridger/stream_item", this);
    }

    public final void zzd() {
        this.zzb.zzf("*", "/bridger/stream_item", this);
    }
}
