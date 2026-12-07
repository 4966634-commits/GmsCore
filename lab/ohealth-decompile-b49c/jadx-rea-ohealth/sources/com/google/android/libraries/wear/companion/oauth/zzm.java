package com.google.android.libraries.wear.companion.oauth;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzm implements Parcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new zzl();
    private final int zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;

    public zzm(int i, String requestUrl, String packageName, String sourceNodeId) {
        Intrinsics.checkNotNullParameter(requestUrl, "requestUrl");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(sourceNodeId, "sourceNodeId");
        this.zza = i;
        this.zzb = requestUrl;
        this.zzc = packageName;
        this.zzd = sourceNodeId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzm)) {
            return false;
        }
        zzm zzmVar = (zzm) obj;
        return this.zza == zzmVar.zza && Intrinsics.areEqual(this.zzb, zzmVar.zzb) && Intrinsics.areEqual(this.zzc, zzmVar.zzc) && Intrinsics.areEqual(this.zzd, zzmVar.zzd);
    }

    public final int hashCode() {
        return (((((Integer.hashCode(this.zza) * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode();
    }

    public final String toString() {
        int i = this.zza;
        int length = String.valueOf(i).length();
        String str = this.zzb;
        int length2 = String.valueOf(str).length();
        String str2 = this.zzc;
        int length3 = String.valueOf(str2).length();
        String str3 = this.zzd;
        StringBuilder sb = new StringBuilder(length + 46 + length2 + 14 + length3 + 15 + String.valueOf(str3).length() + 1);
        sb.append("OAuthRequestParcelable(requestId=");
        sb.append(i);
        sb.append(", requestUrl=");
        sb.append(str);
        sb.append(", packageName=");
        sb.append(str2);
        sb.append(", sourceNodeId=");
        sb.append(str3);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.zza);
        dest.writeString(this.zzb);
        dest.writeString(this.zzc);
        dest.writeString(this.zzd);
    }

    public final int zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zzc;
    }

    public final String zzd() {
        return this.zzd;
    }
}
