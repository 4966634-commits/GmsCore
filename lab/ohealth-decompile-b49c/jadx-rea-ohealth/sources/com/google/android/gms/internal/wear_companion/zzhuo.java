package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import com.google.android.libraries.wear.companion.tiles.TileType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhuo implements TileType {
    private final ComponentName zza;
    private final String zzb;
    private final String zzc;
    private final boolean zzd;
    private final String zze;
    private final zzchg zzf;
    private final RecyclableDrawable zzg;
    private final zzbpu zzh;
    private final byte[] zzi;
    private final BitmapDrawable zzj;

    public zzhuo(ComponentName componentName, String name, String app, boolean z, String str, zzchg zzchgVar, RecyclableDrawable recyclablePreview, zzbpu zzbpuVar) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(recyclablePreview, "recyclablePreview");
        this.zza = componentName;
        this.zzb = name;
        this.zzc = app;
        this.zzd = z;
        this.zze = str;
        this.zzf = zzchgVar;
        this.zzg = recyclablePreview;
        this.zzh = zzbpuVar;
        this.zzi = zzbpuVar != null ? zzbpuVar.zza() : null;
        this.zzj = zzchgVar != null ? zzchgVar.zza() : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhuo)) {
            return false;
        }
        zzhuo zzhuoVar = (zzhuo) obj;
        return Intrinsics.areEqual(this.zza, zzhuoVar.zza) && Intrinsics.areEqual(this.zzb, zzhuoVar.zzb) && Intrinsics.areEqual(this.zzc, zzhuoVar.zzc) && this.zzd == zzhuoVar.zzd && Intrinsics.areEqual(this.zze, zzhuoVar.zze) && Intrinsics.areEqual(this.zzf, zzhuoVar.zzf) && Intrinsics.areEqual(this.zzg, zzhuoVar.zzg) && Intrinsics.areEqual(this.zzh, zzhuoVar.zzh);
    }

    @Override // com.google.android.libraries.wear.companion.tiles.TileType
    public final String getApp() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.tiles.TileType
    public final ComponentName getComponentName() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.tiles.TileType
    public final String getDescription() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.tiles.TileType
    public final String getName() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.tiles.TileType
    public final /* synthetic */ Drawable getPreviewImageDrawable() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.wear.companion.tiles.TileType
    public final RecyclableDrawable getRecyclablePreview() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.wear.companion.tiles.TileType
    public final boolean getSupportsMultiInstance() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.tiles.TileType
    public final byte[] getVendorMetadata() {
        return this.zzi;
    }

    public final int hashCode() {
        int iHashCode = (((((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + Boolean.hashCode(this.zzd);
        String str = this.zze;
        int iHashCode2 = ((iHashCode * 31) + (str == null ? 0 : str.hashCode())) * 31;
        zzchg zzchgVar = this.zzf;
        int iHashCode3 = (((iHashCode2 + (zzchgVar == null ? 0 : zzchgVar.hashCode())) * 31) + this.zzg.hashCode()) * 31;
        zzbpu zzbpuVar = this.zzh;
        return iHashCode3 + (zzbpuVar != null ? zzbpuVar.hashCode() : 0);
    }

    public final String toString() {
        ComponentName componentName = this.zza;
        int length = componentName.toString().length();
        String str = this.zzb;
        int length2 = String.valueOf(str).length();
        String str2 = this.zzc;
        int length3 = String.valueOf(str2).length();
        boolean z = this.zzd;
        int length4 = String.valueOf(z).length();
        String str3 = this.zze;
        int length5 = String.valueOf(str3).length();
        zzchg zzchgVar = this.zzf;
        int length6 = String.valueOf(zzchgVar).length();
        RecyclableDrawable recyclableDrawable = this.zzg;
        int length7 = recyclableDrawable.toString().length();
        zzbpu zzbpuVar = this.zzh;
        StringBuilder sb = new StringBuilder(length + 34 + length2 + 6 + length3 + 24 + length4 + 14 + length5 + 10 + length6 + 20 + length7 + 22 + String.valueOf(zzbpuVar).length() + 1);
        sb.append("TileTypeImpl(componentName=");
        sb.append(componentName);
        sb.append(", name=");
        sb.append(str);
        sb.append(", app=");
        sb.append(str2);
        sb.append(", supportsMultiInstance=");
        sb.append(z);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", preview=");
        sb.append(zzchgVar);
        sb.append(", recyclablePreview=");
        sb.append(recyclableDrawable);
        sb.append(", vendorMetadataBytes=");
        sb.append(zzbpuVar);
        sb.append(")");
        return sb.toString();
    }
}
