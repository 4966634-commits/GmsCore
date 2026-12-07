package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;

/* loaded from: classes9.dex */
public class u52 implements d0h<byte[]> {
    public final byte[] i;

    public u52(byte[] bArr) {
        this.i = (byte[]) pse.d(bArr);
    }

    @Override // com.oplus.aiunit.vision.d0h
    @NonNull
    public Class<byte[]> a() {
        return byte[].class;
    }

    @Override // com.oplus.aiunit.vision.d0h
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.d0h
    public int getSize() {
        return this.i.length;
    }

    @Override // com.oplus.aiunit.vision.d0h
    public void recycle() {
    }
}
