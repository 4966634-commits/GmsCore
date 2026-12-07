package com.google.android.gms.internal.wear_companion;

import android.media.MediaMetadata;
import android.media.session.PlaybackState;
import android.os.Bundle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzduf {
    private final String zza;
    private final zzeld zzb;
    private final List zzc;
    private final Bundle zzd;
    private final MediaMetadata zze;
    private final PlaybackState zzf;
    private final zzdzw zzg;

    public zzduf(String packageName, zzeld sessionTokenHash, List list, Bundle bundle, MediaMetadata mediaMetadata, PlaybackState playbackState, zzdzw volume) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(sessionTokenHash, "sessionTokenHash");
        Intrinsics.checkNotNullParameter(volume, "volume");
        this.zza = packageName;
        this.zzb = sessionTokenHash;
        this.zzc = list;
        this.zzd = bundle;
        this.zze = mediaMetadata;
        this.zzf = playbackState;
        this.zzg = volume;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzduf)) {
            return false;
        }
        zzduf zzdufVar = (zzduf) obj;
        return Intrinsics.areEqual(this.zza, zzdufVar.zza) && Intrinsics.areEqual(this.zzb, zzdufVar.zzb) && Intrinsics.areEqual(this.zzc, zzdufVar.zzc) && Intrinsics.areEqual(this.zzd, zzdufVar.zzd) && Intrinsics.areEqual(this.zze, zzdufVar.zze) && Intrinsics.areEqual(this.zzf, zzdufVar.zzf) && Intrinsics.areEqual(this.zzg, zzdufVar.zzg);
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() * 31) + this.zzb.hashCode();
        List list = this.zzc;
        int iHashCode2 = ((iHashCode * 31) + (list == null ? 0 : list.hashCode())) * 31;
        Bundle bundle = this.zzd;
        int iHashCode3 = (iHashCode2 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        MediaMetadata mediaMetadata = this.zze;
        int iHashCode4 = (iHashCode3 + (mediaMetadata == null ? 0 : mediaMetadata.hashCode())) * 31;
        PlaybackState playbackState = this.zzf;
        return ((iHashCode4 + (playbackState != null ? playbackState.hashCode() : 0)) * 31) + this.zzg.hashCode();
    }

    public final String toString() {
        zzeld zzeldVar = this.zzb;
        int length = zzeldVar.toString().length();
        List list = this.zzc;
        int length2 = String.valueOf(list).length();
        Bundle bundle = this.zzd;
        int length3 = String.valueOf(bundle).length();
        MediaMetadata mediaMetadata = this.zze;
        int length4 = String.valueOf(mediaMetadata).length();
        PlaybackState playbackState = this.zzf;
        int length5 = String.valueOf(playbackState).length();
        zzdzw zzdzwVar = this.zzg;
        int length6 = zzdzwVar.toString().length();
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 46 + length + 8 + length2 + 9 + length3 + 11 + length4 + 16 + length5 + 9 + length6 + 1);
        sb.append("ControllerInfo(packageName=");
        sb.append(str);
        sb.append(", sessionTokenHash=");
        sb.append(zzeldVar);
        sb.append(", items=");
        sb.append(list);
        sb.append(", extras=");
        sb.append(bundle);
        sb.append(", metadata=");
        sb.append(mediaMetadata);
        sb.append(", playbackState=");
        sb.append(playbackState);
        sb.append(", volume=");
        sb.append(zzdzwVar);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final zzeld zzb() {
        return this.zzb;
    }

    public final List zzc() {
        return this.zzc;
    }

    public final Bundle zzd() {
        return this.zzd;
    }

    public final MediaMetadata zze() {
        return this.zze;
    }

    public final PlaybackState zzf() {
        return this.zzf;
    }

    public final zzdzw zzg() {
        return this.zzg;
    }
}
