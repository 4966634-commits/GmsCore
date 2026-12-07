package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.tiles.Tile;
import com.google.android.libraries.wear.companion.tiles.TileType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhun implements Tile {
    private final int zza;
    private final TileType zzb;
    private final zzbpu zzc;
    private final byte[] zzd;

    public zzhun(int i, TileType type, zzbpu zzbpuVar) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.zza = i;
        this.zzb = type;
        this.zzc = zzbpuVar;
        this.zzd = zzbpuVar != null ? zzbpuVar.zza() : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhun)) {
            return false;
        }
        zzhun zzhunVar = (zzhun) obj;
        return this.zza == zzhunVar.zza && Intrinsics.areEqual(this.zzb, zzhunVar.zzb) && Intrinsics.areEqual(this.zzc, zzhunVar.zzc);
    }

    @Override // com.google.android.libraries.wear.companion.tiles.Tile
    public final int getId() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.tiles.Tile
    public final TileType getType() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.tiles.Tile
    public final byte[] getVendorMetadata() {
        return this.zzd;
    }

    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.zza) * 31) + this.zzb.hashCode();
        zzbpu zzbpuVar = this.zzc;
        return (iHashCode * 31) + (zzbpuVar == null ? 0 : zzbpuVar.hashCode());
    }

    public final String toString() {
        int i = this.zza;
        int length = String.valueOf(i).length();
        TileType tileType = this.zzb;
        int length2 = tileType.toString().length();
        zzbpu zzbpuVar = this.zzc;
        StringBuilder sb = new StringBuilder(length + 19 + length2 + 22 + String.valueOf(zzbpuVar).length() + 1);
        sb.append("TileImpl(id=");
        sb.append(i);
        sb.append(", type=");
        sb.append(tileType);
        sb.append(", vendorMetadataBytes=");
        sb.append(zzbpuVar);
        sb.append(")");
        return sb.toString();
    }
}
