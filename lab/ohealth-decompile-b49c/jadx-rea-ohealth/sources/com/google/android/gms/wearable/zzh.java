package com.google.android.gms.wearable;

import android.net.Uri;
import com.google.android.gms.wearable.DataItemFilter;

/* loaded from: classes3.dex */
final class zzh extends DataItemFilter.Builder {
    private Uri zza;
    private int zzb;
    private byte zzc;

    public zzh() {
    }

    @Override // com.google.android.gms.wearable.DataItemFilter.Builder
    public final DataItemFilter build() {
        if (this.zzc == 1 && this.zza != null) {
            return new DataItemFilter(this.zza, this.zzb);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" uri");
        }
        if (this.zzc == 0) {
            sb.append(" filterType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.gms.wearable.DataItemFilter.Builder
    public final DataItemFilter.Builder setFilterType(int i) {
        this.zzb = i;
        this.zzc = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.wearable.DataItemFilter.Builder
    public final DataItemFilter.Builder setUri(Uri uri) {
        if (uri == null) {
            throw new NullPointerException("Null uri");
        }
        this.zza = uri;
        return this;
    }

    public zzh(DataItemFilter dataItemFilter) {
        this.zza = dataItemFilter.getUri();
        this.zzb = dataItemFilter.getFilterType();
        this.zzc = (byte) 1;
    }
}
