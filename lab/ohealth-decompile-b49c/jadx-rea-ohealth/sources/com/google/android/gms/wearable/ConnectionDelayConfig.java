package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

@zzv
/* loaded from: classes3.dex */
public class ConnectionDelayConfig extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ConnectionDelayConfig> CREATOR = new zzl();
    private final long zza;
    private final long zzb;

    @zzv
    public static abstract class Builder {
        @NonNull
        @zzv
        public abstract ConnectionDelayConfig build();

        @NonNull
        @zzv
        public abstract Builder setDataItemsDelay(long j);

        @NonNull
        @zzv
        public abstract Builder setMessageDelay(long j);
    }

    public ConnectionDelayConfig(long j, long j2) {
        this.zza = j;
        this.zzb = j2;
    }

    @NonNull
    @zzv
    public static Builder builder() {
        zze zzeVar = new zze();
        zzeVar.setMessageDelay(0L);
        zzeVar.setDataItemsDelay(0L);
        return zzeVar;
    }

    @zzv
    public long getDataItemsDelay() {
        return this.zzb;
    }

    @zzv
    public long getMessageDelay() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.z(parcel, 1, getMessageDelay());
        xoh.z(parcel, 2, getDataItemsDelay());
        xoh.b(parcel, iA);
    }
}
