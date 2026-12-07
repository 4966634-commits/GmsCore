package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.Context;
import android.service.notification.NotificationListenerService;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.notification.service.CompanionNotificationListenerService;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfci implements zzdsr {
    private final com.google.android.libraries.wear.companion.watch.impl.zzbr zza;
    private final Context zzb;

    public zzfci(com.google.android.libraries.wear.companion.watch.impl.zzbr watchApi, Context context) {
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(context, "context");
        this.zza = watchApi;
        this.zzb = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzc(zzfci zzfciVar, Result result) {
        Object zza = result.getZza();
        if (true == (zza instanceof com.google.android.libraries.wear.common.result.zza)) {
            zza = null;
        }
        List list = (List) zza;
        if (list != null && !list.isEmpty()) {
            String str = zzfcj.zza;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Watch paired, rebinding notification listener if unbound", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            NotificationListenerService.requestRebind(new ComponentName(zzfciVar.zzb, CompanionNotificationListenerService.class.getName()));
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        this.zza.getPairedWatches().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzfch
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzfci.zzc(this.zza, (Result) obj);
            }
        });
    }
}
