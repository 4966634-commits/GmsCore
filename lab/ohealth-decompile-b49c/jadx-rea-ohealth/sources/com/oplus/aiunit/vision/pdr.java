package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzer;
import com.google.android.gms.internal.wear_companion.zzfjm;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.apache.commons.codec.CharEncoding;

/* loaded from: classes3.dex */
public final class pdr {
    public static final Charset a;
    public static final byte[] b;

    static {
        Charset.forName(CharEncoding.US_ASCII);
        a = Charset.forName("UTF-8");
        Charset.forName(CharEncoding.ISO_8859_1);
        byte[] bArr = new byte[0];
        b = bArr;
        ByteBuffer.wrap(bArr);
        int i = y6r.a;
        try {
            new o6r(bArr, 0, 0, false, null).c(0);
        } catch (zzer e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(boolean z) {
        if (z) {
            return zzfjm.zzp;
        }
        return 1237;
    }

    public static int b(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    public static Object c(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("messageType");
    }
}
