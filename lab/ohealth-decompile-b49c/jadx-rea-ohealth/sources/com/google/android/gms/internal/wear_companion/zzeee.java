package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeee {
    private final byte[] zza;
    private final Uri zzb;

    public zzeee(byte[] bArr, Uri uri) {
        this.zza = bArr;
        this.zzb = uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzeee)) {
            return false;
        }
        byte[] bArr = this.zza;
        if (bArr != null) {
            if (!Arrays.equals(bArr, ((zzeee) obj).zza)) {
                return false;
            }
        } else if (((zzeee) obj).zza != null) {
            return false;
        }
        return Intrinsics.areEqual(this.zzb, ((zzeee) obj).zzb);
    }

    public final int hashCode() {
        byte[] bArr = this.zza;
        int iHashCode = bArr != null ? Arrays.hashCode(bArr) : 0;
        Uri uri = this.zzb;
        return (iHashCode * 31) + (uri != null ? uri.hashCode() : 0);
    }

    public final String toString() {
        String string = Arrays.toString(this.zza);
        int length = String.valueOf(string).length();
        Uri uri = this.zzb;
        StringBuilder sb = new StringBuilder(length + 38 + String.valueOf(uri).length() + 1);
        sb.append("MediaArtwork(artworkData=");
        sb.append(string);
        sb.append(", artworkUri=");
        sb.append(uri);
        sb.append(")");
        return sb.toString();
    }

    public final byte[] zza() {
        return this.zza;
    }

    public zzeee() {
        this(null, null);
    }
}
