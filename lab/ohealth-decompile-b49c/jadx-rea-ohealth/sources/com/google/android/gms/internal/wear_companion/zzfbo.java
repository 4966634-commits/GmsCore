package com.google.android.gms.internal.wear_companion;

import android.os.Bundle;
import com.google.android.gms.wearable.DataMap;
import com.google.android.libraries.wear.companion.notification.parser.ParsedWatchIntent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfbo implements ParsedWatchIntent {
    private final int zza;
    private final String zzb;
    private final String zzc;
    private final Bundle zzd;
    private final int zze;

    public zzfbo(int i, String action, String packageName, Bundle bundle, int i2) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.zza = i;
        this.zzb = action;
        this.zzc = packageName;
        this.zzd = bundle;
        this.zze = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfbo)) {
            return false;
        }
        zzfbo zzfboVar = (zzfbo) obj;
        return this.zza == zzfboVar.zza && Intrinsics.areEqual(this.zzb, zzfboVar.zzb) && Intrinsics.areEqual(this.zzc, zzfboVar.zzc) && Intrinsics.areEqual(this.zzd, zzfboVar.zzd) && this.zze == zzfboVar.zze;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedWatchIntent
    public final String getAction() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedWatchIntent
    public final Bundle getExtras() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedWatchIntent
    public final int getFlags() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedWatchIntent
    public final String getPackageName() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedWatchIntent
    public final int getType() {
        return this.zza;
    }

    public final int hashCode() {
        int iHashCode = (((Integer.hashCode(this.zza) * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode();
        Bundle bundle = this.zzd;
        return (((iHashCode * 31) + (bundle == null ? 0 : bundle.hashCode())) * 31) + Integer.hashCode(this.zze);
    }

    public final String toString() {
        int i = this.zza;
        int length = String.valueOf(i).length();
        Bundle bundle = this.zzd;
        int length2 = String.valueOf(bundle).length();
        int i2 = this.zze;
        int length3 = String.valueOf(i2).length();
        String str = this.zzb;
        int length4 = length + 36 + str.length();
        String str2 = this.zzc;
        StringBuilder sb = new StringBuilder(length4 + 14 + str2.length() + 9 + length2 + 8 + length3 + 1);
        sb.append("ParsedWatchIntentImpl(type=");
        sb.append(i);
        sb.append(", action=");
        sb.append(str);
        sb.append(", packageName=");
        sb.append(str2);
        sb.append(", extras=");
        sb.append(bundle);
        sb.append(", flags=");
        sb.append(i2);
        sb.append(")");
        return sb.toString();
    }

    public final zzadt zza() {
        zzads zzadsVarZza = zzadt.zza();
        zzadsVarZza.zzb(this.zza);
        zzadsVarZza.zzc(this.zzb);
        zzadsVarZza.zzd(this.zzc);
        zzadsVarZza.zze(this.zze);
        Bundle bundle = this.zzd;
        if (bundle != null) {
            zzadu zzaduVarZza = zzadv.zza();
            zzaduVarZza.zzb(DataMap.fromBundle(bundle));
            zzadsVarZza.zzf(zzaduVarZza.zza());
            zzadsVarZza.zza();
        }
        zzadt zzadtVarZza = zzadsVarZza.zza();
        Intrinsics.checkNotNullExpressionValue(zzadtVarZza, "build(...)");
        return zzadtVarZza;
    }
}
