package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzeae {
    public static final zzeae zza = new zzeae();

    private zzeae() {
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003f A[PHI: r8
  0x003f: PHI (r8v1 int) = (r8v0 int), (r8v2 int) binds: [B:14:0x0023, B:26:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0041 A[PHI: r5
  0x0041: PHI (r5v2 int) = (r5v1 int), (r5v3 int), (r5v4 int) binds: [B:17:0x0029, B:19:0x002d, B:25:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zza(long j) {
        int i = 0;
        for (long j2 = 1; j2 <= j && j2 < 2147483647L; j2 += j2) {
            if ((j2 & j) != 0) {
                int i2 = (int) j2;
                int i3 = 32;
                int i4 = 1;
                if (i2 != 1) {
                    if (i2 != 2) {
                        int i5 = 4;
                        if (i2 != 4) {
                            i5 = 8;
                            if (i2 == 8) {
                                i3 = 2;
                            } else if (i2 != 16) {
                                i4 = 128;
                                if (i2 != 32) {
                                    i3 = 64;
                                    if (i2 != 64) {
                                        i3 = 512;
                                        if (i2 != 128) {
                                            i4 = 256;
                                            i3 = i2 != 256 ? i2 != 512 ? 0 : i5 : i4;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        i3 = 16;
                    }
                }
                i |= i3;
            }
        }
        return i | 1024;
    }
}
