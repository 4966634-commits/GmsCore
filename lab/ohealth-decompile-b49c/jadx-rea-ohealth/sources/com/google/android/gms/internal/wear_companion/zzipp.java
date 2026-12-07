package com.google.android.gms.internal.wear_companion;

import com.google.common.annotations.GoogleInternal;
import java.io.File;

/* loaded from: classes3.dex */
final class zzipp extends zzipq {
    private final String zzb;
    private final String zzc;
    private final int zzd;
    private final String zze;
    private int zzf = 0;

    public /* synthetic */ zzipp(String str, String str2, int i, String str3, byte[] bArr) {
        this.zzb = str;
        this.zzc = str2;
        this.zzd = i;
        this.zze = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzipp) {
            zzipp zzippVar = (zzipp) obj;
            if (this.zzc.equals(zzippVar.zzc) && this.zzd == zzippVar.zzd) {
                String str = this.zzb;
                String str2 = zzippVar.zzb;
                if (str != str2) {
                    if (str.length() == str2.length()) {
                        for (int i = 0; i < str.length(); i++) {
                            char cCharAt = str.charAt(i);
                            char cCharAt2 = str2.charAt(i);
                            if (cCharAt == cCharAt2 || ((cCharAt & 65534) == 46 && (cCharAt ^ cCharAt2) == 1)) {
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzf;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((this.zzc.hashCode() + 4867) * 31) + this.zzd;
        this.zzf = iHashCode;
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzipq
    public final String zza() {
        return this.zzb.replace('/', '.');
    }

    @Override // com.google.android.gms.internal.wear_companion.zzipq
    public final String zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzipq
    public final int zzc() {
        return (char) this.zzd;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzipq
    public final String zzd() {
        String str = this.zze;
        return str.substring(str.lastIndexOf(File.separatorChar) + 1);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzipq
    @GoogleInternal
    public final String zze() {
        return this.zze;
    }
}
