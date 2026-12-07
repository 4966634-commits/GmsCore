package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes3.dex */
public final class zzgeg extends zzbir {
    final /* synthetic */ zzgeh zza;

    public zzgeg(zzgeh zzgehVar) {
        this.zza = zzgehVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        zzgcy zzgcyVar;
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        String lastPathSegment = dataEvent.getDataItem().getUri().getLastPathSegment();
        if (lastPathSegment == null) {
            return;
        }
        String str = zzgei.zzb;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            int type = dataEvent.getType();
            StringBuilder sb = new StringBuilder(lastPathSegment.length() + 39 + String.valueOf(type).length());
            sb.append("Received update. Package name: ");
            sb.append(lastPathSegment);
            sb.append("; type: ");
            sb.append(type);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        int type2 = dataEvent.getType();
        if (type2 == 1) {
            zzgcyVar = zzgcy.zza;
        } else if (type2 != 2) {
            return;
        } else {
            zzgcyVar = zzgcy.zzb;
        }
        zzgeh zzgehVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzgehVar.zzf, null, null, new zzgef(zzgehVar, lastPathSegment, zzgcyVar, null), 3, null);
    }
}
