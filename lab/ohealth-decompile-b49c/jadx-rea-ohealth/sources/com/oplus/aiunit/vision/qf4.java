package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes9.dex */
public abstract class qf4<T> implements ikm<T> {
    public final int i;
    public final int j;

    @Nullable
    public gxg k;

    public qf4() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.oplus.aiunit.vision.ikm
    public final void a(@Nullable gxg gxgVar) {
        this.k = gxgVar;
    }

    @Override // com.oplus.aiunit.vision.ikm
    public final void d(@NonNull bqi bqiVar) {
    }

    @Override // com.oplus.aiunit.vision.ikm
    public void g(@Nullable Drawable drawable) {
    }

    @Override // com.oplus.aiunit.vision.ikm
    @Nullable
    public final gxg getRequest() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.ikm
    public void h(@Nullable Drawable drawable) {
    }

    @Override // com.oplus.aiunit.vision.ikm
    public final void i(@NonNull bqi bqiVar) {
        bqiVar.d(this.i, this.j);
    }

    @Override // com.oplus.aiunit.vision.xta
    public void onDestroy() {
    }

    @Override // com.oplus.aiunit.vision.xta
    public void onStart() {
    }

    @Override // com.oplus.aiunit.vision.xta
    public void onStop() {
    }

    public qf4(int i, int i2) {
        if (e9o.v(i, i2)) {
            this.i = i;
            this.j = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }
}
