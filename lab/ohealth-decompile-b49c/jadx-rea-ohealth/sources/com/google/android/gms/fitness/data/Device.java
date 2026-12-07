package com.google.android.gms.fitness.data;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.mos;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.zts;

/* loaded from: classes3.dex */
public final class Device extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<Device> CREATOR = new mos();
    public static final int TYPE_CHEST_STRAP = 4;
    public static final int TYPE_HEAD_MOUNTED = 6;
    public static final int TYPE_PHONE = 1;
    public static final int TYPE_SCALE = 5;
    public static final int TYPE_TABLET = 2;
    public static final int TYPE_UNKNOWN = 0;
    public static final int TYPE_WATCH = 3;
    private final int type;
    private final String zzms;
    private final String zzmt;
    private final String zzmu;
    private final int zzmv;

    public Device(@RecentlyNonNull String str, @RecentlyNonNull String str2, @RecentlyNonNull String str3, int i) {
        this(str, str2, str3, i, 0);
    }

    @RecentlyNonNull
    public static Device getLocalDevice(@RecentlyNonNull Context context) {
        int iB = zts.b(context);
        return new Device(Build.MANUFACTURER, Build.MODEL, zts.a(context), iB, 2);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Device)) {
            return false;
        }
        Device device = (Device) obj;
        return icd.a(this.zzms, device.zzms) && icd.a(this.zzmt, device.zzmt) && icd.a(this.zzmu, device.zzmu) && this.type == device.type && this.zzmv == device.zzmv;
    }

    @RecentlyNonNull
    public final String getManufacturer() {
        return this.zzms;
    }

    @RecentlyNonNull
    public final String getModel() {
        return this.zzmt;
    }

    public final String getStreamIdentifier() {
        return String.format("%s:%s:%s", this.zzms, this.zzmt, this.zzmu);
    }

    public final int getType() {
        return this.type;
    }

    @RecentlyNonNull
    public final String getUid() {
        return this.zzmu;
    }

    public final int hashCode() {
        return icd.b(this.zzms, this.zzmt, this.zzmu, Integer.valueOf(this.type));
    }

    @RecentlyNonNull
    public final String toString() {
        return String.format("Device{%s:%s:%s}", getStreamIdentifier(), Integer.valueOf(this.type), Integer.valueOf(this.zzmv));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, getManufacturer(), false);
        xoh.H(parcel, 2, getModel(), false);
        xoh.H(parcel, 4, getUid(), false);
        xoh.u(parcel, 5, getType());
        xoh.u(parcel, 6, this.zzmv);
        xoh.b(parcel, iA);
    }

    public Device(@RecentlyNonNull String str, @RecentlyNonNull String str2, @RecentlyNonNull String str3, int i, int i2) {
        this.zzms = (String) ise.l(str);
        this.zzmt = (String) ise.l(str2);
        if (str3 == null) {
            throw new IllegalStateException("Device UID is null.");
        }
        this.zzmu = str3;
        this.type = i;
        this.zzmv = i2;
    }
}
