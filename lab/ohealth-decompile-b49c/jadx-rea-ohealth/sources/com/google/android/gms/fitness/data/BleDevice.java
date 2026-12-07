package com.google.android.gms.fitness.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.h5r;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

@Deprecated
/* loaded from: classes3.dex */
public class BleDevice extends AbstractSafeParcelable implements ReflectedParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<BleDevice> CREATOR = new h5r();
    private final String name;
    private final String zzld;
    private final List<String> zzle;
    private final List<DataType> zzlf;

    public BleDevice(String str, String str2, List<String> list, List<DataType> list2) {
        this.zzld = str;
        this.name = str2;
        this.zzle = Collections.unmodifiableList(list);
        this.zzlf = Collections.unmodifiableList(list2);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BleDevice)) {
            return false;
        }
        BleDevice bleDevice = (BleDevice) obj;
        return this.name.equals(bleDevice.name) && this.zzld.equals(bleDevice.zzld) && new HashSet(this.zzle).equals(new HashSet(bleDevice.zzle)) && new HashSet(this.zzlf).equals(new HashSet(bleDevice.zzlf));
    }

    @RecentlyNonNull
    public String getAddress() {
        return this.zzld;
    }

    @RecentlyNonNull
    public List<DataType> getDataTypes() {
        return this.zzlf;
    }

    @RecentlyNonNull
    public String getName() {
        return this.name;
    }

    @RecentlyNonNull
    public List<String> getSupportedProfiles() {
        return this.zzle;
    }

    public int hashCode() {
        return icd.b(this.name, this.zzld, this.zzle, this.zzlf);
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("name", this.name).a(Node.ADDRESS, this.zzld).a("dataTypes", this.zzlf).a("supportedProfiles", this.zzle).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, getAddress(), false);
        xoh.H(parcel, 2, getName(), false);
        xoh.J(parcel, 3, getSupportedProfiles(), false);
        xoh.L(parcel, 4, getDataTypes(), false);
        xoh.b(parcel, iA);
    }
}
