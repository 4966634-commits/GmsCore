package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzbaf extends zzjjo implements zzjlh {
    private static final zzbaf zze;
    private static volatile zzjlo zzf;
    private zzjkg zzb = zzjjo.zzaF();

    static {
        zzbaf zzbafVar = new zzbaf();
        zze = zzbafVar;
        zzjjo.zzaw(zzbaf.class, zzbafVar);
    }

    private zzbaf() {
    }

    public static zzbaf zzb(byte[] bArr) throws zzjkj {
        return (zzbaf) zzjjo.zzaI(zze, bArr);
    }

    public static zzbaf zzc(InputStream inputStream) throws IOException {
        return (zzbaf) zzjjo.zzaJ(zze, inputStream);
    }

    public static zzbaf zzd() {
        return zze;
    }

    public final List zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzbad.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzbaf();
            case 2:
                return new zzbae(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", zzbai.class});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzbaf.class) {
                    try {
                        zzjjjVar = zzf;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zze);
                            zzf = zzjjjVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return zzjjjVar;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }
}
