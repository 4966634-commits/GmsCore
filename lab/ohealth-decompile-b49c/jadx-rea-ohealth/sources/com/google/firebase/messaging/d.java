package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes4.dex */
public class d implements Parcelable.Creator<RemoteMessage> {
    public static void c(RemoteMessage remoteMessage, Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.j(parcel, 2, remoteMessage.bundle, false);
        xoh.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    @Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RemoteMessage createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        Bundle bundleF = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            if (SafeParcelReader.x(iF) != 2) {
                SafeParcelReader.O(parcel, iF);
            } else {
                bundleF = SafeParcelReader.f(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new RemoteMessage(bundleF);
    }

    @Override // android.os.Parcelable.Creator
    @Nullable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteMessage[] newArray(int i) {
        return new RemoteMessage[i];
    }
}
