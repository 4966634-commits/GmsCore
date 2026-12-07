package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzian extends zzbir {
    final /* synthetic */ zziaq zza;
    final /* synthetic */ Function1 zzb;
    final /* synthetic */ Function1 zzc;

    public zzian(zziaq zziaqVar, Function1 function1, Function1 function12) {
        this.zza = zziaqVar;
        this.zzb = function1;
        this.zzc = function12;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        if (dataEvent.getDataItem().getUri().getPath() == null) {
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
        String path = dataEvent.getDataItem().getUri().getPath();
        Intrinsics.checkNotNull(path);
        int type = dataEvent.getType();
        if (type != 1) {
            if (type != 2) {
                return;
            }
            String str2 = zziar.zza;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(path).length() + 38);
                sb.append("Watch face flavor was deleted (path=");
                sb.append(path);
                sb.append(").");
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            this.zzb.invoke(path);
            return;
        }
        String str3 = zziar.zza;
        if (Log.isLoggable(str3, 4)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(path).length() + 47);
            sb2.append("Watch face flavor was added or changed (path=");
            sb2.append(path);
            sb2.append(").");
            Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
            while (it3.hasNext()) {
                Log.i(str3, it3.next());
            }
        }
        Object objFreeze = dataEvent.getDataItem().freeze();
        Intrinsics.checkNotNullExpressionValue(objFreeze, "freeze(...)");
        zziaq zziaqVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zziaqVar.zze), null, null, new zziam(zziaqVar, (DataItem) objFreeze, this.zzc, null), 3, null);
    }
}
