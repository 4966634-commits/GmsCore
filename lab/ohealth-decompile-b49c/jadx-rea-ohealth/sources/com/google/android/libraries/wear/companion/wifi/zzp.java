package com.google.android.libraries.wear.companion.wifi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.wear_companion.zzbax;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzp implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        boolean z;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        zzbax zzbaxVar = zzbax.SECURITY_NONE;
        zzbax zzbaxVar2 = (zzbax) Enum.valueOf(zzbax.class, string3);
        int i = parcel.readInt();
        int i2 = parcel.readInt();
        boolean z2 = false;
        if (i != 0) {
            z = false;
            z2 = true;
        } else {
            z = false;
        }
        return new zzq(string, string2, zzbaxVar2, z2, i2 == 0 ? z : true);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzq[i];
    }
}
