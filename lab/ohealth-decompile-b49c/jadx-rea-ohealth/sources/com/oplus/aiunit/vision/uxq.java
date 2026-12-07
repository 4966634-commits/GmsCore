package com.oplus.aiunit.vision;

import android.os.Parcel;

/* loaded from: classes3.dex */
public final class uxq {
    public static final ClassLoader a = uxq.class.getClassLoader();

    public static void a(Parcel parcel, boolean z) {
        parcel.writeInt(1);
    }

    public static boolean b(Parcel parcel) {
        return parcel.readInt() != 0;
    }
}
