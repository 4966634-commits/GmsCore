package com.google.common.hash;

import com.oplus.aiunit.vision.a8;
import com.oplus.aiunit.vision.ap8;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.k5a;
import com.oplus.aiunit.vision.p7;
import java.io.Serializable;
import java.util.zip.Checksum;

/* loaded from: classes4.dex */
final class ChecksumHashFunction extends a8 implements Serializable {
    private static final long serialVersionUID = 0;
    private final int bits;
    private final k5a<? extends Checksum> checksumSupplier;
    private final String toString;

    public final class b extends p7 {
        public final Checksum b;

        @Override // com.oplus.aiunit.vision.ap8
        public HashCode c() {
            long value = this.b.getValue();
            return ChecksumHashFunction.this.bits == 32 ? HashCode.fromInt((int) value) : HashCode.fromLong(value);
        }

        @Override // com.oplus.aiunit.vision.p7
        public void k(byte b) {
            this.b.update(b);
        }

        @Override // com.oplus.aiunit.vision.p7
        public void n(byte[] bArr, int i, int i2) {
            this.b.update(bArr, i, i2);
        }

        public b(Checksum checksum) {
            this.b = (Checksum) jse.s(checksum);
        }
    }

    public ChecksumHashFunction(k5a<? extends Checksum> k5aVar, int i, String str) {
        this.checksumSupplier = (k5a) jse.s(k5aVar);
        jse.h(i == 32 || i == 64, "bits (%s) must be either 32 or 64", i);
        this.bits = i;
        this.toString = (String) jse.s(str);
    }

    public int bits() {
        return this.bits;
    }

    @Override // com.oplus.aiunit.vision.zo8
    public ap8 newHasher() {
        return new b(this.checksumSupplier.get());
    }

    public String toString() {
        return this.toString;
    }
}
