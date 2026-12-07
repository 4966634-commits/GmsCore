package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.CapabilityInfo;
import com.google.android.gms.wearable.Node;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;

/* loaded from: classes3.dex */
public final class zzbhz {
    public static final Set zza(CapabilityInfo capabilityInfo) {
        Set<Node> nodes;
        if (capabilityInfo != null && (nodes = capabilityInfo.getNodes()) != null) {
            Set<Node> set = nodes;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((Node) it.next()).getId());
            }
            Set set2 = CollectionsKt.toSet(arrayList);
            if (set2 != null) {
                return set2;
            }
        }
        return SetsKt.emptySet();
    }
}
