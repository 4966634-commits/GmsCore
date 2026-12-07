package com.oplus.aiunit.vision;

import com.google.common.hash.Funnel;
import com.google.common.hash.HashCode;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes4.dex */
public interface ap8 extends txe {
    @Override // com.oplus.aiunit.vision.txe
    ap8 a(CharSequence charSequence);

    @Override // com.oplus.aiunit.vision.txe
    ap8 b(CharSequence charSequence, Charset charset);

    HashCode c();

    <T> ap8 e(T t, Funnel<? super T> funnel);

    ap8 f(byte[] bArr, int i, int i2);

    ap8 g(ByteBuffer byteBuffer);

    @Override // com.oplus.aiunit.vision.txe
    ap8 putInt(int i);

    @Override // com.oplus.aiunit.vision.txe
    ap8 putLong(long j);
}
