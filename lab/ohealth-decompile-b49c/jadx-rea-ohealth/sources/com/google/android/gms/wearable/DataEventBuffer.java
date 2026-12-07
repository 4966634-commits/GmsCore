package com.google.android.gms.wearable;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.internal.zzhh;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.zx6;

/* loaded from: classes3.dex */
public class DataEventBuffer extends zx6<DataEvent> implements p2h {
    private final Status zza;

    public DataEventBuffer(@NonNull DataHolder dataHolder) {
        super(dataHolder);
        this.zza = new Status(dataHolder.getStatusCode());
    }

    @Override // com.oplus.aiunit.vision.zx6
    @NonNull
    public final /* bridge */ /* synthetic */ DataEvent getEntry(int i, int i2) {
        return new zzhh(this.mDataHolder, i, i2);
    }

    @Override // com.oplus.aiunit.vision.zx6
    @NonNull
    public final String getPrimaryDataMarkerColumn() {
        return "path";
    }

    @Override // com.oplus.aiunit.vision.p2h
    @NonNull
    public Status getStatus() {
        return this.zza;
    }
}
