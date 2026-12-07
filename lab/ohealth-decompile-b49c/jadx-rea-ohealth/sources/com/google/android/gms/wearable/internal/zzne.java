package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.RestoreCompletedEvent;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzne extends AbstractSafeParcelable implements RestoreCompletedEvent {
    public static final Parcelable.Creator<zzne> CREATOR = new zznf();
    private final String zza;

    public zzne(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.wearable.RestoreCompletedEvent
    public final String getNodeId() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        String str = this.zza;
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, str, false);
        xoh.b(parcel, iA);
    }
}
