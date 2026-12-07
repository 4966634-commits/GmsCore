package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.io.OutputStream;

/* loaded from: classes4.dex */
public final class cta extends OutputStream {
    public long i = 0;

    public long h() {
        return this.i;
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.i++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.i += bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr, int i, int i2) {
        int i3;
        if (i >= 0 && i <= bArr.length && i2 >= 0 && (i3 = i + i2) <= bArr.length && i3 >= 0) {
            this.i += i2;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
