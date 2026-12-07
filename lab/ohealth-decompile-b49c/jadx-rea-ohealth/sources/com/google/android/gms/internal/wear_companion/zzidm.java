package com.google.android.gms.internal.wear_companion;

import android.graphics.Rect;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* loaded from: classes3.dex */
public final class zzidm implements zzidk {
    @Override // com.google.android.gms.internal.wear_companion.zzidk
    public final List zza(zzayf complicationStates) {
        Intrinsics.checkNotNullParameter(complicationStates, "complicationStates");
        Map mapZza = complicationStates.zza();
        Intrinsics.checkNotNullExpressionValue(mapZza, "getIdToStateMap(...)");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : mapZza.entrySet()) {
            zzayb zzaybVar = (zzayb) entry.getValue();
            Integer num = (Integer) entry.getKey();
            zzazz zzazzVarZza = zzaybVar.zza();
            Intrinsics.checkNotNullExpressionValue(zzazzVarZza, "getBounds(...)");
            Rect rect = new Rect(zzazzVarZza.zza().zzc(), zzazzVarZza.zzb().zzc(), zzazzVarZza.zzc().zzc(), zzazzVarZza.zzd().zzc());
            ComplicationType[] complicationTypeArrValues = ComplicationType.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(complicationTypeArrValues.length), 16));
            for (ComplicationType complicationType : complicationTypeArrValues) {
                linkedHashMap.put(Integer.valueOf(complicationType.getZza()), complicationType);
            }
            List listZzb = zzaybVar.zzb();
            Intrinsics.checkNotNullExpressionValue(listZzb, "getSupportedTypesList(...)");
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listZzb.iterator();
            while (it.hasNext()) {
                ComplicationType complicationType2 = (ComplicationType) linkedHashMap.get((Integer) it.next());
                if (complicationType2 != null) {
                    arrayList2.add(complicationType2);
                }
            }
            Intrinsics.checkNotNull(num);
            arrayList.add(new zzidy(num.intValue(), rect, arrayList2, zzaybVar.zzc().zzc(), zzaybVar.zzd().zzc()));
        }
        return arrayList;
    }
}
