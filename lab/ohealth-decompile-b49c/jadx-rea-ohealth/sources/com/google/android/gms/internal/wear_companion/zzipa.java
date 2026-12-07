package com.google.android.gms.internal.wear_companion;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzipa {
    public static final /* synthetic */ ImmutableList zza(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(collection);
        Intrinsics.checkNotNullExpressionValue(immutableListCopyOf, "copyOf(...)");
        return immutableListCopyOf;
    }

    public static final /* synthetic */ ImmutableMap zzb(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(map);
        Intrinsics.checkNotNullExpressionValue(immutableMapCopyOf, "copyOf(...)");
        return immutableMapCopyOf;
    }
}
