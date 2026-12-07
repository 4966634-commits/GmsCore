package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zziaj extends zzbir {
    final /* synthetic */ zziaq zza;
    final /* synthetic */ Function1 zzb;

    public zziaj(zziaq zziaqVar, Function1 function1) {
        this.zza = zziaqVar;
        this.zzb = function1;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) throws zzjkj {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        int type = dataEvent.getType();
        if (type != 1) {
            if (type != 2) {
                return;
            }
            String str = zziar.zza;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Favorites order data item was deleted. Ignoring.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
                return;
            }
            return;
        }
        zziaq zziaqVar = this.zza;
        DataItem dataItem = dataEvent.getDataItem();
        Intrinsics.checkNotNullExpressionValue(dataItem, "getDataItem(...)");
        List listZzI = zziaqVar.zzI(dataItem);
        String str2 = zziar.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Favorites order data item was changed.", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        this.zzb.invoke(listZzI);
    }
}
