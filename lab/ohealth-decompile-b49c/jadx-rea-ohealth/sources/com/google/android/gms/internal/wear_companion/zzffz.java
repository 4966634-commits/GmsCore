package com.google.android.gms.internal.wear_companion;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class zzffz {
    public static int zza(byte[] bArr, byte[] bArr2) {
        BigInteger bigIntegerZzc = zzc(bArr);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr2);
        int length = bArr2.length / 40;
        zzfgb zzfgbVar = new zzfgb();
        BigInteger bigIntegerPow = new BigInteger("2").pow(bArr.length * 8);
        for (int i = 0; i < length; i++) {
            int i2 = 0;
            while (i2 < 2) {
                zzfgbVar.zzb(Arrays.copyOf(zzb(bigIntegerZzc, 20), 64));
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(20);
                byteBufferAllocate.putInt(zzfgbVar.zza);
                byteBufferAllocate.putInt(zzfgbVar.zzb);
                byteBufferAllocate.putInt(zzfgbVar.zzc);
                byteBufferAllocate.putInt(zzfgbVar.zzd);
                byteBufferAllocate.putInt(zzfgbVar.zze);
                BigInteger bigIntegerZzc2 = zzc(byteBufferAllocate.array());
                zzfgb zzfgbVar2 = new zzfgb();
                bigIntegerZzc = bigIntegerZzc.add(BigInteger.ONE).add(bigIntegerZzc2).mod(bigIntegerPow);
                byteBufferWrap.put(zzb(bigIntegerZzc2, 20));
                i2++;
                zzfgbVar = zzfgbVar2;
            }
        }
        return 0;
    }

    public static byte[] zzb(BigInteger bigInteger, int i) {
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        if (length == i) {
            return byteArray;
        }
        if (length > i) {
            return Arrays.copyOfRange(byteArray, length - i, length);
        }
        byte[] bArr = new byte[i];
        System.arraycopy(byteArray, 0, bArr, i - length, length);
        return bArr;
    }

    public static BigInteger zzc(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 1, length);
        bArr2[0] = 0;
        return new BigInteger(bArr2);
    }
}
