package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import com.google.android.libraries.wear.companion.connectionparams.ConnectionParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcva implements ConnectionParams.DataItemFilter {
    private final Uri zza;
    private final ConnectionParams.DataItemFilter.FilterType zzb;

    public zzcva(Uri uri, ConnectionParams.DataItemFilter.FilterType filterType) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        this.zza = uri;
        this.zzb = filterType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcva)) {
            return false;
        }
        zzcva zzcvaVar = (zzcva) obj;
        return Intrinsics.areEqual(this.zza, zzcvaVar.zza) && this.zzb == zzcvaVar.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.connectionparams.ConnectionParams.DataItemFilter
    public final ConnectionParams.DataItemFilter.FilterType getFilterType() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.connectionparams.ConnectionParams.DataItemFilter
    public final Uri getUri() {
        return this.zza;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        Uri uri = this.zza;
        int length = String.valueOf(uri).length();
        ConnectionParams.DataItemFilter.FilterType filterType = this.zzb;
        StringBuilder sb = new StringBuilder(length + 36 + String.valueOf(filterType).length() + 1);
        sb.append("DataItemFilterImpl(uri=");
        sb.append(uri);
        sb.append(", filterType=");
        sb.append(filterType);
        sb.append(")");
        return sb.toString();
    }
}
