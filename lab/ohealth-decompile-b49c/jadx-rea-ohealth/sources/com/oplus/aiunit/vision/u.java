package com.oplus.aiunit.vision;

import com.oplus.wearable.crypto.AESCipher;

/* loaded from: classes12.dex */
public class u implements xp9 {
    public final AESCipher a = new AESCipher();

    @Override // com.oplus.aiunit.vision.xp9
    public byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return this.a.e(bArr, bArr2, bArr3);
    }

    @Override // com.oplus.aiunit.vision.xp9
    public byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return this.a.d(bArr, bArr2, bArr3);
    }

    @Override // com.oplus.aiunit.vision.xp9
    public byte[] c(long j, long j2) {
        return this.a.c(j, j2);
    }
}
