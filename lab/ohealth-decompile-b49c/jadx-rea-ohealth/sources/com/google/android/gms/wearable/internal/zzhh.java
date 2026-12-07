package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import com.oplus.aiunit.vision.rv4;

/* loaded from: classes3.dex */
public final class zzhh extends rv4 implements DataEvent {
    private final int zza;

    public zzhh(DataHolder dataHolder, int i, int i2) {
        super(dataHolder, i);
        this.zza = i2;
    }

    @Override // com.google.android.gms.wearable.DataEvent
    public final /* synthetic */ Object freeze() {
        return new zzhg(this);
    }

    @Override // com.google.android.gms.wearable.DataEvent
    public final DataItem getDataItem() {
        return new zzho(this.mDataHolder, this.mDataRow, this.zza);
    }

    @Override // com.google.android.gms.wearable.DataEvent
    public final int getType() {
        return getInteger("event_type");
    }

    public final String toString() {
        String str = getInteger("event_type") == 1 ? "changed" : getInteger("event_type") == 2 ? "deleted" : "unknown";
        String string = getDataItem().toString();
        StringBuilder sb = new StringBuilder(str.length() + 30 + string.length() + 2);
        sb.append("DataEventRef{ type=");
        sb.append(str);
        sb.append(", dataitem=");
        sb.append(string);
        sb.append(" }");
        return sb.toString();
    }
}
