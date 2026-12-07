package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbir;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes4.dex */
public final class zzp extends zzbir {
    final /* synthetic */ zzr zza;

    public zzp(zzr zzrVar) {
        this.zza = zzrVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        if (dataEvent.getType() == 2) {
            String str = zzr.zzg;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Data event is TYPE_DELETED. Ignoring.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
                return;
            }
            return;
        }
        String path = dataEvent.getDataItem().getUri().getPath();
        if (path != null && StringsKt.startsWith$default(path, "/contacts3/contact/", false, 2, (Object) null)) {
            Object objFreeze = dataEvent.getDataItem().freeze();
            Intrinsics.checkNotNullExpressionValue(objFreeze, "freeze(...)");
            zzr zzrVar = this.zza;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzrVar.zze), null, null, new zzo(zzrVar, (DataItem) objFreeze, path, null), 3, null);
            return;
        }
        String str2 = zzr.zzg;
        if (Log.isLoggable(str2, 5)) {
            Iterator<String> it2 = StringsKt.chunked("DataItem received with unexpected path: ".concat(String.valueOf(path)), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str2, it2.next());
            }
        }
    }
}
