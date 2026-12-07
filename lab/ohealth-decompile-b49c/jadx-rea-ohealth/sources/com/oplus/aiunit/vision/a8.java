package com.oplus.aiunit.vision;

import com.google.common.hash.Funnel;
import com.google.common.hash.HashCode;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes4.dex */
public abstract class a8 implements zo8 {
    public HashCode hashBytes(byte[] bArr) {
        return hashBytes(bArr, 0, bArr.length);
    }

    public HashCode hashInt(int i) {
        return newHasher(4).putInt(i).c();
    }

    public HashCode hashLong(long j) {
        return newHasher(8).putLong(j).c();
    }

    @Override // com.oplus.aiunit.vision.zo8
    public <T> HashCode hashObject(T t, Funnel<? super T> funnel) {
        return newHasher().e(t, funnel).c();
    }

    @Override // com.oplus.aiunit.vision.zo8
    public HashCode hashString(CharSequence charSequence, Charset charset) {
        return newHasher().b(charSequence, charset).c();
    }

    public HashCode hashUnencodedChars(CharSequence charSequence) {
        return newHasher(charSequence.length() * 2).a(charSequence).c();
    }

    public ap8 newHasher(int i) {
        jse.h(i >= 0, "expectedInputSize must be >= 0 but was %s", i);
        return newHasher();
    }

    public HashCode hashBytes(byte[] bArr, int i, int i2) {
        jse.x(i, i + i2, bArr.length);
        return newHasher(i2).f(bArr, i, i2).c();
    }

    public HashCode hashBytes(ByteBuffer byteBuffer) {
        return newHasher(byteBuffer.remaining()).g(byteBuffer).c();
    }
}
