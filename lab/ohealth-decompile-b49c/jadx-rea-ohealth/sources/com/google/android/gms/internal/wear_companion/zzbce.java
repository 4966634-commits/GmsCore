package com.google.android.gms.internal.wear_companion;

import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.vision.f98;

/* loaded from: classes3.dex */
final class zzbce extends zzbcm {
    private final String zza;
    private final boolean zzb;
    private final Class zzc;
    private final boolean zzd;
    private final ImmutableList zze;
    private final ImmutableList zzf;
    private final f98 zzg;
    private final zzbcl zzh;
    private final int zzi;

    public /* synthetic */ zzbce(String str, boolean z, Class cls, int i, boolean z2, ImmutableList immutableList, ImmutableList immutableList2, zzm zzmVar, f98 f98Var, zzbcl zzbclVar, byte[] bArr) {
        this.zza = str;
        this.zzb = z;
        this.zzc = cls;
        this.zzi = i;
        this.zzd = z2;
        this.zze = immutableList;
        this.zzf = immutableList2;
        this.zzg = f98Var;
        this.zzh = zzbclVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbcm) {
            zzbcm zzbcmVar = (zzbcm) obj;
            if (this.zza.equals(zzbcmVar.zza()) && this.zzb == zzbcmVar.zzb() && this.zzc.equals(zzbcmVar.zzc()) && this.zzi == zzbcmVar.zzj() && this.zzd == zzbcmVar.zzd() && this.zze.equals(zzbcmVar.zze()) && this.zzf.equals(zzbcmVar.zzf())) {
                zzbcmVar.zzg();
                f98 f98Var = this.zzg;
                if (f98Var != null ? f98Var.equals(zzbcmVar.zzh()) : zzbcmVar.zzh() == null) {
                    zzbcl zzbclVar = this.zzh;
                    if (zzbclVar != null ? zzbclVar.equals(zzbcmVar.zzi()) : zzbcmVar.zzi() == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        boolean z = this.zzb;
        int i = zzfjm.zzp;
        int iHashCode2 = ((((((iHashCode * 1000003) ^ (true != z ? 1237 : 1231)) * 1000003) ^ this.zzc.hashCode()) * 1000003) ^ zzo.zza(this.zzi)) * 1000003;
        if (true != this.zzd) {
            i = 1237;
        }
        int iHashCode3 = ((((iHashCode2 ^ i) * 1000003) ^ this.zze.hashCode()) * 1000003) ^ this.zzf.hashCode();
        f98 f98Var = this.zzg;
        int iHashCode4 = ((iHashCode3 * (-721379959)) ^ (f98Var == null ? 0 : f98Var.hashCode())) * 1000003;
        zzbcl zzbclVar = this.zzh;
        return iHashCode4 ^ (zzbclVar != null ? zzbclVar.hashCode() : 0);
    }

    public final String toString() {
        zzbcl zzbclVar = this.zzh;
        f98 f98Var = this.zzg;
        ImmutableList immutableList = this.zzf;
        ImmutableList immutableList2 = this.zze;
        int i = this.zzi;
        String string = this.zzc.toString();
        String string$ar$edu = zzo.toString$ar$edu(i);
        String string2 = immutableList2.toString();
        String string3 = immutableList.toString();
        String strValueOf = String.valueOf(f98Var);
        String strValueOf2 = String.valueOf(zzbclVar);
        boolean z = this.zzb;
        int length = String.valueOf(z).length();
        int length2 = string.length();
        int length3 = string$ar$edu.length();
        boolean z2 = this.zzd;
        int length4 = String.valueOf(z2).length();
        int length5 = string2.length();
        int length6 = string3.length();
        int length7 = strValueOf.length();
        int length8 = strValueOf2.length();
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 29 + length + 14 + length2 + 19 + length3 + 29 + length4 + 10 + length5 + 10 + length6 + 39 + length7 + 21 + length8 + 1);
        sb.append("DataSpec{path=");
        sb.append(str);
        sb.append(", isPathPrefix=");
        sb.append(z);
        sb.append(", payloadType=");
        sb.append(string);
        sb.append(", autoSyncSchedule=");
        sb.append(string$ar$edu);
        sb.append(", isOnDemandRefreshSupported=");
        sb.append(z2);
        sb.append(", readers=");
        sb.append(string2);
        sb.append(", writers=");
        sb.append(string3);
        sb.append(", legacyCreator=null, toBytesConverter=");
        sb.append(strValueOf);
        sb.append(", fromBytesConverter=");
        sb.append(strValueOf2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcm
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcm
    public final boolean zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcm
    public final Class zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcm
    public final boolean zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcm
    public final ImmutableList zze() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcm
    public final ImmutableList zzf() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcm
    public final zzm zzg() {
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcm
    public final f98 zzh() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcm
    public final zzbcl zzi() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcm
    public final int zzj() {
        return this.zzi;
    }
}
