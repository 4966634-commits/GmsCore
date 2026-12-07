package com.google.android.gms.internal.wear_companion;

import android.media.MediaMetadata;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdwv {
    public static final zzdwv zza = new zzdwv();

    private zzdwv() {
    }

    public final zzduf zza(zzekp zzekpVar) {
        Intrinsics.checkNotNullParameter(zzekpVar, "<this>");
        String strZza = zzekpVar.zza();
        zzeld zzeldVarZzo = zzekpVar.zzo();
        MediaMetadata mediaMetadataZzc = zzekpVar.zzc();
        Bundle bundleZzf = zzekpVar.zzf();
        return new zzduf(strZza, zzeldVarZzo, zzekpVar.zzg(), bundleZzf, mediaMetadataZzc, zzekpVar.zzd(), new zzdzw(zzekpVar.zze().getCurrentVolume(), zzekpVar.zze().getMaxVolume(), zzekpVar.zze().getVolumeControl()));
    }
}
