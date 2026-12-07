package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zziak extends zzbir {
    final /* synthetic */ zziaq zza;
    final /* synthetic */ Function2 zzb;
    final /* synthetic */ Function1 zzc;

    public zziak(zziaq zziaqVar, Function2 function2, Function1 function1) {
        this.zza = zziaqVar;
        this.zzb = function2;
        this.zzc = function1;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        String path = dataEvent.getDataItem().getUri().getPath();
        if (path == null) {
            String str = zziar.zza;
            if (Log.isLoggable(str, 6)) {
                new StringBuilder(String.valueOf(dataEvent).length() + 25);
                dataEvent.toString();
                Iterator<String> it = StringsKt.chunked("Null path for dataEvent: ".concat(String.valueOf(dataEvent)), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
                return;
            }
            return;
        }
        int type = dataEvent.getType();
        if (type != 1) {
            if (type != 2) {
                return;
            }
            String str2 = zziar.zza;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(path.length() + 31);
                sb.append("Watch face was deleted (path=");
                sb.append(path);
                sb.append(").");
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            this.zzc.invoke(path);
            return;
        }
        String str3 = zziar.zza;
        if (Log.isLoggable(str3, 4)) {
            StringBuilder sb2 = new StringBuilder(path.length() + 40);
            sb2.append("Watch face was added or changed (path=");
            sb2.append(path);
            sb2.append(").");
            Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
            while (it3.hasNext()) {
                Log.i(str3, it3.next());
            }
        }
        zziaq zziaqVar = this.zza;
        DataItem dataItem = dataEvent.getDataItem();
        Intrinsics.checkNotNullExpressionValue(dataItem, "getDataItem(...)");
        this.zzb.invoke(path, zziaqVar.zzO(dataItem));
    }
}
