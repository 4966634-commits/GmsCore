package com.google.android.libraries.wear.companion.wifi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.wear_companion.zzbax;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzq implements Parcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new zzp();
    private final String zza;
    private final String zzb;
    private final zzbax zzc;
    private final boolean zzd;
    private final boolean zze;

    public zzq(String sourceNodeId, String ssid, zzbax security, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(sourceNodeId, "sourceNodeId");
        Intrinsics.checkNotNullParameter(ssid, "ssid");
        Intrinsics.checkNotNullParameter(security, "security");
        this.zza = sourceNodeId;
        this.zzb = ssid;
        this.zzc = security;
        this.zzd = z;
        this.zze = z2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzq)) {
            return false;
        }
        zzq zzqVar = (zzq) obj;
        return Intrinsics.areEqual(this.zza, zzqVar.zza) && Intrinsics.areEqual(this.zzb, zzqVar.zzb) && this.zzc == zzqVar.zzc && this.zzd == zzqVar.zzd && this.zze == zzqVar.zze;
    }

    public final int hashCode() {
        return (((((((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + Boolean.hashCode(this.zzd)) * 31) + Boolean.hashCode(this.zze);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        zzbax zzbaxVar = this.zzc;
        int length3 = String.valueOf(zzbaxVar).length();
        boolean z = this.zzd;
        int length4 = String.valueOf(z).length();
        boolean z2 = this.zze;
        StringBuilder sb = new StringBuilder(length + 37 + length2 + 11 + length3 + 11 + length4 + 10 + String.valueOf(z2).length() + 1);
        sb.append("WifiEntryRequest(sourceNodeId=");
        sb.append(str);
        sb.append(", ssid=");
        sb.append(str2);
        sb.append(", security=");
        sb.append(zzbaxVar);
        sb.append(", isHidden=");
        sb.append(z);
        sb.append(", isRetry=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.zza);
        dest.writeString(this.zzb);
        dest.writeString(this.zzc.name());
        dest.writeInt(this.zzd ? 1 : 0);
        dest.writeInt(this.zze ? 1 : 0);
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final zzbax zzc() {
        return this.zzc;
    }

    public final boolean zzd() {
        return this.zzd;
    }

    public final boolean zze() {
        return this.zze;
    }
}
