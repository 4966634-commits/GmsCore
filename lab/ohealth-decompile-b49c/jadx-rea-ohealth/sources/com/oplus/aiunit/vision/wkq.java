package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public final class wkq extends OutputStream {
    public long i = 0;

    public final long h() {
        return this.i;
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        this.i++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.i += bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr, int i, int i2) {
        int length;
        int i3;
        if (i >= 0 && i <= (length = bArr.length) && i2 >= 0 && (i3 = i + i2) <= length && i3 >= 0) {
            this.i += i2;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
