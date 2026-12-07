package com.google.android.gms.internal.smartdevice;

/* loaded from: classes3.dex */
final class zzea implements zzdo {
    private final zzdr zza;
    private final String zzb = "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001";
    private final Object[] zzc;
    private final int zzd;

    public zzea(zzdr zzdrVar, String str, Object[] objArr) {
        this.zza = zzdrVar;
        this.zzc = objArr;
        char cCharAt = "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001".charAt(0);
        if (cCharAt < 55296) {
            this.zzd = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 1;
        int i3 = 13;
        while (true) {
            int i4 = i2 + 1;
            char cCharAt2 = "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001".charAt(i2);
            if (cCharAt2 < 55296) {
                this.zzd = (cCharAt2 << i3) | i;
                return;
            } else {
                i |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i2 = i4;
            }
        }
    }

    @Override // com.google.android.gms.internal.smartdevice.zzdo
    public final zzdr zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzdo
    public final boolean zzb() {
        return (this.zzd & 2) == 2;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzdo
    public final int zzc() {
        int i = this.zzd;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 4) == 4 ? 3 : 2;
    }

    public final String zzd() {
        return this.zzb;
    }

    public final Object[] zze() {
        return this.zzc;
    }
}
