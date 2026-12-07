package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes9.dex */
public final class tvc extends zk6<Drawable> {
    public tvc(Drawable drawable) {
        super(drawable);
    }

    @Nullable
    public static d0h<Drawable> c(@Nullable Drawable drawable) {
        if (drawable != null) {
            return new tvc(drawable);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.d0h
    @NonNull
    public Class<Drawable> a() {
        return this.i.getClass();
    }

    @Override // com.oplus.aiunit.vision.d0h
    public int getSize() {
        return Math.max(1, this.i.getIntrinsicWidth() * this.i.getIntrinsicHeight() * 4);
    }

    @Override // com.oplus.aiunit.vision.d0h
    public void recycle() {
    }
}
