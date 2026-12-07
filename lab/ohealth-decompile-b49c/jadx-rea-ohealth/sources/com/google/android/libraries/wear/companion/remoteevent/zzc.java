package com.google.android.libraries.wear.companion.remoteevent;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzc implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        zzd zzdVar = ChargingErrorType.zza;
        return new ChargingErrorRemoteEvent((ChargingErrorType) Enum.valueOf(ChargingErrorType.class, string));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ChargingErrorRemoteEvent[i];
    }
}
