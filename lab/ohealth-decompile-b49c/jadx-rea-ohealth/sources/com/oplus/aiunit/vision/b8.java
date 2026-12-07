package com.oplus.aiunit.vision;

import com.google.common.hash.Funnel;
import java.nio.charset.Charset;

/* loaded from: classes4.dex */
public abstract class b8 implements ap8 {
    @Override // com.oplus.aiunit.vision.ap8
    public <T> ap8 e(T t, Funnel<? super T> funnel) {
        funnel.funnel(t, this);
        return this;
    }

    @Override // com.oplus.aiunit.vision.ap8
    public abstract ap8 f(byte[] bArr, int i, int i2);

    @Override // com.oplus.aiunit.vision.txe
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public ap8 d(byte[] bArr) {
        return f(bArr, 0, bArr.length);
    }

    public abstract ap8 i(char c);

    @Override // com.oplus.aiunit.vision.txe
    public ap8 a(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            i(charSequence.charAt(i));
        }
        return this;
    }

    @Override // com.oplus.aiunit.vision.txe
    public ap8 b(CharSequence charSequence, Charset charset) {
        return d(charSequence.toString().getBytes(charset));
    }
}
