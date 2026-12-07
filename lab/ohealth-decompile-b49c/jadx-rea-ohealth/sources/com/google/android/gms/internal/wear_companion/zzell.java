package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzell implements MessageClient.OnMessageReceivedListener {
    private static final zzelj zza = new zzelj(null);
    private static final String zzh;
    private final CoroutineDispatcher zzb;
    private final zzemi zzc;
    private final zzelx zzd;
    private final zzemq zze;
    private final zzelh zzf;
    private final CoroutineScope zzg;

    static {
        String strZzb = zzbne.zzb("MessageRedirector");
        zzbni.zzb(strZzb);
        zzh = strZzb;
    }

    public zzell(CoroutineDispatcher mainDispatcher, zzemi routeListingRequestHandler, zzelx openPermissionSettingsRequestHandler, zzemq routeTransferRequestHandler, zzelh availabilityStatusRequestHandler) {
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(routeListingRequestHandler, "routeListingRequestHandler");
        Intrinsics.checkNotNullParameter(openPermissionSettingsRequestHandler, "openPermissionSettingsRequestHandler");
        Intrinsics.checkNotNullParameter(routeTransferRequestHandler, "routeTransferRequestHandler");
        Intrinsics.checkNotNullParameter(availabilityStatusRequestHandler, "availabilityStatusRequestHandler");
        this.zzb = mainDispatcher;
        this.zzc = routeListingRequestHandler;
        this.zzd = openPermissionSettingsRequestHandler;
        this.zze = routeTransferRequestHandler;
        this.zzf = availabilityStatusRequestHandler;
        this.zzg = CoroutineScopeKt.CoroutineScope(mainDispatcher);
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String str = zzh;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("onMessageReceived: ".concat(String.valueOf(messageEvent.getPath())), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.zzg, null, null, new zzelk(messageEvent, this, null), 3, null);
    }
}
