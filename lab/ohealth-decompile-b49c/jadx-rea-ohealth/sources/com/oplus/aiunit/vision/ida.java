package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class ida {
    public byte[] a;
    public int[] b;

    public static void a(ida idaVar, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int[] iArr = idaVar.b;
            byte[] bArr = idaVar.a;
            int i3 = i2 * 4;
            iArr[i2] = ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
        }
    }

    public static void b(ida idaVar, byte[] bArr, int[] iArr) {
        idaVar.a = bArr;
        idaVar.b = iArr;
    }
}
