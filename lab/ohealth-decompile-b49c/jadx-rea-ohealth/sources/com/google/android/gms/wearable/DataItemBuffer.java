package com.google.android.gms.wearable;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.internal.zzho;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.zx6;

/* loaded from: classes3.dex */
public class DataItemBuffer extends zx6<DataItem> implements p2h {
    private final Status zza;

    public DataItemBuffer(@NonNull DataHolder dataHolder) {
        super(dataHolder);
        this.zza = new Status(dataHolder.getStatusCode());
    }

    @Override // com.oplus.aiunit.vision.zx6
    @NonNull
    public final /* bridge */ /* synthetic */ DataItem getEntry(int i, int i2) {
        return new zzho(this.mDataHolder, i, i2);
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
