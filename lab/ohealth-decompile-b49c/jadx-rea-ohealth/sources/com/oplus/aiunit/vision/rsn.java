package com.oplus.aiunit.vision;

import android.os.Parcel;
import io.grpc.Status;

/* loaded from: classes12.dex */
public final class rsn {
    public static void a(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(0);
        parcel.writeInt(i);
        parcel.setDataPosition(iDataPosition);
    }

    public static String b(Status status) {
        String strO = status.o();
        return (strO == null || strO.length() <= 1000) ? strO : strO.substring(0, 1000);
    }

    public static boolean c(int i, int i2) {
        return (i & i2) != 0;
    }

    public static Status d(int i, Parcel parcel) {
        Status statusI = Status.i((16711680 & i) >> 16);
        return (i & 32) != 0 ? statusI.r(parcel.readString()) : statusI;
    }

    public static int e(Parcel parcel, Status status) {
        int iValue = status.n().value() << 16;
        String strB = b(status);
        if (strB == null) {
            return iValue;
        }
        int i = iValue | 32;
        parcel.writeString(strB);
        return i;
    }
}
