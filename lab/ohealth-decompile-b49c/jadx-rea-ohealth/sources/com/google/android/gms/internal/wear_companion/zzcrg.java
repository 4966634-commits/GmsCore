package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzcrg {
    private final Set zza;
    private final zzbmh zzb;

    public zzcrg(Set handlers, zzbmh ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(handlers, "handlers");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        this.zza = handlers;
        this.zzb = ioCoroutineDispatcher;
    }

    public final String toString() {
        Set set = this.zza;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzcre) it.next()).zza());
        }
        StringBuilder sb = new StringBuilder(arrayList.toString().length() + 22);
        sb.append("NodeMigrationManager(");
        sb.append(arrayList);
        sb.append(")");
        return sb.toString();
    }

    public final void zza(String nodeId, DataItemBuffer archive) {
        boolean z;
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(archive, "archive");
        int count = archive.getCount();
        String[] strArr = zzcrh.zza;
        int i = 0;
        boolean z2 = true;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            Set set = this.zza;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((zzcre) it.next()).zza());
            }
            int length2 = String.valueOf(nodeId).length();
            StringBuilder sb = new StringBuilder(length2 + 34 + String.valueOf(count).length() + 12 + arrayList.toString().length());
            sb.append("[");
            sb.append(nodeId);
            sb.append("] onNodeMigrated started: items: ");
            sb.append(count);
            sb.append(", handlers: ");
            sb.append(arrayList);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                int i2 = i;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[i2], sb2.toString());
                i = i2;
            }
        }
        int i3 = i;
        Set<zzcre> set2 = this.zza;
        Set set3 = set2;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set3, 10)), 16));
        for (Object obj : set3) {
            linkedHashMap.put(obj, new ArrayList());
        }
        Iterator<DataItem> it2 = archive.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        int i4 = i3;
        while (true) {
            DataItem dataItem = null;
            if (!it2.hasNext()) {
                break;
            }
            DataItem next = it2.next();
            String path = next.getUri().getPath();
            if (path != null) {
                for (zzcre zzcreVar : set2) {
                    if (zzcreVar.zzb(nodeId, path)) {
                        if (dataItem == null) {
                            Object objFreeze = next.freeze();
                            z = z2;
                            Intrinsics.checkNotNullExpressionValue(objFreeze, "also(...)");
                            i4++;
                            dataItem = (DataItem) objFreeze;
                        } else {
                            z = z2;
                        }
                        Object obj2 = linkedHashMap.get(zzcreVar);
                        Intrinsics.checkNotNull(obj2);
                        ((List) obj2).add(dataItem);
                        z2 = z;
                    }
                }
            }
        }
        boolean z3 = z2;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzcrf((zzcre) entry.getKey(), nodeId, (List) entry.getValue(), null), 3, null);
        }
        String[] strArr2 = zzcrh.zza;
        if (Log.isLoggable(strArr2[i3], 4)) {
            int length3 = (4063 - strArr2[z3 ? 1 : 0].length()) - strArr2[i3].length();
            int length4 = String.valueOf(nodeId).length();
            StringBuilder sb3 = new StringBuilder(length4 + 35 + String.valueOf(count).length() + 11 + String.valueOf(i4).length());
            sb3.append("[");
            sb3.append(nodeId);
            sb3.append("] onNodeMigrated complete: total: ");
            sb3.append(count);
            sb3.append(", handled: ");
            sb3.append(i4);
            for (String str3 : StringsKt.chunked(sb3.toString(), length3)) {
                String str4 = strArr2[z3 ? 1 : 0];
                StringBuilder sb4 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb4.append(str4);
                sb4.append(" ");
                sb4.append(str3);
                Log.i(strArr2[i3], sb4.toString());
            }
        }
    }
}
