package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zziai extends zzbir {
    final /* synthetic */ zziaq zza;
    final /* synthetic */ Function1 zzb;
    final /* synthetic */ Function1 zzc;

    public zziai(zziaq zziaqVar, Function1 function1, Function1 function12) {
        this.zza = zziaqVar;
        this.zzb = function1;
        this.zzc = function12;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        String path;
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        String path2 = dataEvent.getDataItem().getUri().getPath();
        int type = dataEvent.getType();
        if (type == 1) {
            String str = zziar.zza;
            if (Log.isLoggable(str, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(path2).length() + 49);
                sb.append("Watch face favorite was added or changed (path=");
                sb.append(path2);
                sb.append(").");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zziaq zziaqVar = this.zza;
            Object objFreeze = dataEvent.getDataItem().freeze();
            Intrinsics.checkNotNullExpressionValue(objFreeze, "freeze(...)");
            this.zzb.invoke(zziaqVar.zzQ((DataItem) objFreeze));
            return;
        }
        if (type == 2 && (path = dataEvent.getDataItem().getUri().getPath()) != null) {
            try {
                int iZzU = this.zza.zzU(path);
                String str2 = zziar.zza;
                if (Log.isLoggable(str2, 4)) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iZzU).length() + 41);
                    sb2.append("Favorites data item was deleted with id ");
                    sb2.append(iZzU);
                    sb2.append(".");
                    Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str2, it2.next());
                    }
                }
                this.zzc.invoke(Integer.valueOf(iZzU));
            } catch (NumberFormatException unused) {
                String str3 = zziar.zza;
                if (Log.isLoggable(str3, 6)) {
                    Iterator<String> it3 = StringsKt.chunked("Favorite Id not found for deleted favorite info data item.", 4064 - str3.length()).iterator();
                    while (it3.hasNext()) {
                        Log.e(str3, it3.next());
                    }
                }
            }
        }
    }
}
