package com.oplus.aiunit.vision;

import java.io.IOException;

/* loaded from: classes12.dex */
public final class jy0 {
    public static final byte[] a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    public static final byte[] b = new byte[256];

    static {
        for (int i = 0; i < 256; i++) {
            b[i] = -1;
        }
        for (byte b2 = 0; b2 < 64; b2 = (byte) (b2 + 1)) {
            b[a[b2]] = b2;
        }
        b[61] = 0;
    }

    public static tva a(byte[] bArr, int i, int i2, wzp wzpVar, tva tvaVar) throws IOException {
        throw null;
    }

    public static tva b(byte[] bArr, int i, int i2, wzp wzpVar, tva tvaVar) throws IOException {
        throw null;
    }
}
