package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzhui extends zzbir {
    final /* synthetic */ Function1 zza;
    final /* synthetic */ zzhul zzb;
    final /* synthetic */ String zzc;

    public zzhui(Function1 function1, zzhul zzhulVar, String str) {
        this.zza = function1;
        this.zzb = zzhulVar;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        int type = dataEvent.getType();
        if (type != 1) {
            if (type != 2) {
                return;
            }
            String str = this.zzc;
            String str2 = zzhul.zzh;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40);
                sb.append("[");
                sb.append(str);
                sb.append("] Remote tile config data item deleted.");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            this.zza.invoke(null);
            return;
        }
        String str3 = this.zzc;
        String str4 = zzhul.zzh;
        if (Log.isLoggable(str4, 4)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 40);
            sb2.append("[");
            sb2.append(str3);
            sb2.append("] Remote tile config data item changed.");
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str4.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str4, it2.next());
            }
        }
        Function1 function1 = this.zza;
        zzhul zzhulVar = this.zzb;
        zzbjd zzbjdVar = zzhulVar.zzb;
        DataItem dataItem = dataEvent.getDataItem();
        Intrinsics.checkNotNullExpressionValue(dataItem, "getDataItem(...)");
        function1.invoke(zzhul.zzj(zzhulVar, zzbjdVar.zza(dataItem)));
    }
}
