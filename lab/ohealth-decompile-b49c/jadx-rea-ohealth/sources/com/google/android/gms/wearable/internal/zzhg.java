package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;

/* loaded from: classes3.dex */
public final class zzhg implements DataEvent {
    private final int zza;
    private final DataItem zzb;

    public zzhg(DataEvent dataEvent) {
        this.zza = dataEvent.getType();
        this.zzb = new zzhl(dataEvent.getDataItem());
    }

    @Override // com.google.android.gms.wearable.DataEvent
    public final /* bridge */ /* synthetic */ Object freeze() {
        return this;
    }

    @Override // com.google.android.gms.wearable.DataEvent
    public final DataItem getDataItem() {
        return this.zzb;
    }

    @Override // com.google.android.gms.wearable.DataEvent
    public final int getType() {
        return this.zza;
    }

    @Override // com.google.android.gms.wearable.DataEvent
    public final boolean isDataValid() {
        return true;
    }

    public final String toString() {
        int i = this.zza;
        String str = i == 1 ? "changed" : i == 2 ? "deleted" : "unknown";
        DataItem dataItem = this.zzb;
        int length = str.length();
        String string = dataItem.toString();
        StringBuilder sb = new StringBuilder(length + 33 + string.length() + 2);
        sb.append("DataEventEntity{ type=");
        sb.append(str);
        sb.append(", dataitem=");
        sb.append(string);
        sb.append(" }");
        return sb.toString();
    }
}
