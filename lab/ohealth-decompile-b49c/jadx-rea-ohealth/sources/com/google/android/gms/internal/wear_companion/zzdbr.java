package com.google.android.gms.internal.wear_companion;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdbr implements Parcelable {
    public static final Parcelable.Creator<zzdbr> CREATOR = new zzdbq();
    private final String zza;

    public zzdbr(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.zza = message;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzdbr) && Intrinsics.areEqual(this.zza, ((zzdbr) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20);
        sb.append("LogMessage(message=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.zza);
    }

    public final String zza() {
        return this.zza;
    }
}
