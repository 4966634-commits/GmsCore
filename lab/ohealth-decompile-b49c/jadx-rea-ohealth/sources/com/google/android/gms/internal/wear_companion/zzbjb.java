package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbjb {
    private final Uri zza;
    private final byte[] zzb;
    private final Map zzc;

    public zzbjb(Uri uri, byte[] payload, Map assets) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.zza = uri;
        this.zzb = payload;
        this.zzc = assets;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbjb)) {
            return false;
        }
        zzbjb zzbjbVar = (zzbjb) obj;
        return Intrinsics.areEqual(this.zza, zzbjbVar.zza) && Arrays.equals(this.zzb, zzbjbVar.zzb) && Intrinsics.areEqual(this.zzc, zzbjbVar.zzc);
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + Arrays.hashCode(this.zzb)) * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        int size = this.zzc.size();
        Uri uri = this.zza;
        int length = String.valueOf(uri).length();
        int length2 = this.zzb.length;
        StringBuilder sb = new StringBuilder(length + 11 + String.valueOf(length2).length() + 8 + String.valueOf(size).length() + 8);
        sb.append("DataItem(");
        sb.append(uri);
        sb.append(Consistents.SPLIT_DOS);
        sb.append(length2);
        sb.append(" bytes, ");
        sb.append(size);
        sb.append(" assets)");
        return sb.toString();
    }

    public final Uri zza() {
        return this.zza;
    }

    public final byte[] zzb() {
        return this.zzb;
    }

    public final Map zzc() {
        return this.zzc;
    }

    public final String zzd() {
        return this.zza.getPath();
    }

    public final String zze() {
        return this.zza.getAuthority();
    }
}
