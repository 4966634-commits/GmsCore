package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.l7t;
import com.oplus.aiunit.vision.xoh;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class LocationSettingsRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationSettingsRequest> CREATOR = new l7t();
    private final List zza;
    private final boolean zzb;
    private final boolean zzc;

    public LocationSettingsRequest(List list, boolean z, boolean z2) {
        this.zza = list;
        this.zzb = z;
        this.zzc = z2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.L(parcel, 1, Collections.unmodifiableList(this.zza), false);
        xoh.g(parcel, 2, this.zzb);
        xoh.g(parcel, 3, this.zzc);
        xoh.b(parcel, iA);
    }
}
