package com.google.android.gms.internal.smartdevice;

import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
final class zzez {
    private static final zzex zza;

    static {
        if (zzev.zzx() && zzev.zzy()) {
            int i = zzbj.zza;
        }
        zza = new zzey();
    }

    public static /* bridge */ /* synthetic */ int zza(byte[] bArr, int i, int i2) {
        int i3 = i2 - i;
        byte b = bArr[i - 1];
        if (i3 == 0) {
            if (b <= -12) {
                return b;
            }
            return -1;
        }
        if (i3 == 1) {
            byte b2 = bArr[i];
            if (b > -12 || b2 > -65) {
                return -1;
            }
            return (b2 << 8) ^ b;
        }
        if (i3 != 2) {
            throw new AssertionError();
        }
        byte b3 = bArr[i];
        byte b4 = bArr[i + 1];
        if (b > -12 || b3 > -65 || b4 > -65) {
            return -1;
        }
        return (b4 << 16) ^ ((b3 << 8) ^ b);
    }

    public static String zzb(ByteBuffer byteBuffer, int i, int i2) throws zzcx {
        zzex zzexVar = zza;
        if (byteBuffer.hasArray()) {
            return zzexVar.zza(byteBuffer.array(), byteBuffer.arrayOffset() + i, i2);
        }
        return byteBuffer.isDirect() ? zzex.zzb(byteBuffer, i, i2) : zzex.zzb(byteBuffer, i, i2);
    }

    public static String zzc(byte[] bArr, int i, int i2) throws zzcx {
        return zza.zza(bArr, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0076 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x007a A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean zzd(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i >= i2) {
            return true;
        }
        while (i < i2) {
            int i3 = i + 1;
            int iZza = bArr[i];
            if (iZza >= 0) {
                i = i3;
            } else if (iZza < -32) {
                if (i3 >= i2) {
                    return iZza == 0;
                }
                if (iZza < -62) {
                    return false;
                }
                i += 2;
                if (bArr[i3] > 65471) {
                    return false;
                }
            } else if (iZza < -16) {
                if (i3 >= i2 - 1) {
                    iZza = zza(bArr, i3, i2);
                    if (iZza == 0) {
                    }
                } else {
                    int i4 = i + 2;
                    char c = bArr[i3];
                    if (c > 65471) {
                        return false;
                    }
                    if (iZza == -32 && c < 65440) {
                        return false;
                    }
                    if (iZza == -19 && c >= 65440) {
                        return false;
                    }
                    i += 3;
                    if (bArr[i4] > 65471) {
                        return false;
                    }
                }
            } else if (i3 >= i2 - 2) {
                iZza = zza(bArr, i3, i2);
                if (iZza == 0) {
                }
            } else {
                int i5 = i + 2;
                int i6 = bArr[i3];
                if (i6 > -65 || (((iZza << 28) + (i6 + 112)) >> 30) != 0) {
                    return false;
                }
                int i7 = i + 3;
                if (bArr[i5] > 65471) {
                    return false;
                }
                i += 4;
                if (bArr[i7] > 65471) {
                    return false;
                }
            }
        }
        return true;
    }
}
