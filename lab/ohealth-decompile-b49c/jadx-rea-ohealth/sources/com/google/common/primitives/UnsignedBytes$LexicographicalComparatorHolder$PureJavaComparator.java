package com.google.common.primitives;

import com.oplus.aiunit.vision.z1o;
import java.util.Comparator;

/* loaded from: classes4.dex */
enum UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator implements Comparator<byte[]> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
    }

    @Override // java.util.Comparator
    public int compare(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i = 0; i < iMin; i++) {
            int iB = z1o.b(bArr[i], bArr2[i]);
            if (iB != 0) {
                return iB;
            }
        }
        return bArr.length - bArr2.length;
    }
}
