package com.appaac.haptic.sync;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.t5q;

/* loaded from: classes9.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new t5q();
    public String a;
    public int b;
    public int c;

    public b(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "loop='" + this.b + "',interval='" + this.c + "'," + this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
    }

    public b(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }
}
