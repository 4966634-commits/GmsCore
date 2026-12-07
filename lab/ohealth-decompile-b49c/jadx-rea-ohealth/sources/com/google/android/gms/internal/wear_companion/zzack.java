package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzack {
    final DataMap zza;

    public zzack(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        dataMap2.putAll(dataMap);
    }

    public static zzacj zzb() {
        return new zzacj(null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzack) {
            return this.zza.equals(((zzack) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final byte[] zza() {
        return this.zza.toByteArray();
    }

    public final List zzc() {
        DataMap dataMap = this.zza;
        if (!dataMap.containsKey("dismissals")) {
            return ImmutableList.of();
        }
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        ArrayList<DataMap> dataMapArrayList = dataMap.getDataMapArrayList("dismissals");
        int size = dataMapArrayList.size();
        for (int i = 0; i < size; i++) {
            aVarBuilder.a(new zzaci(dataMapArrayList.get(i)));
        }
        return aVarBuilder.e();
    }
}
