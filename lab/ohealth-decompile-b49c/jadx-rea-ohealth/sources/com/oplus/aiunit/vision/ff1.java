package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;

@Deprecated
/* loaded from: classes9.dex */
public abstract class ff1<Z> implements ikm<Z> {
    public gxg i;

    @Override // com.oplus.aiunit.vision.ikm
    public void a(@Nullable gxg gxgVar) {
        this.i = gxgVar;
    }

    @Override // com.oplus.aiunit.vision.ikm
    public void c(@Nullable Drawable drawable) {
    }

    @Override // com.oplus.aiunit.vision.ikm
    public void g(@Nullable Drawable drawable) {
    }

    @Override // com.oplus.aiunit.vision.ikm
    @Nullable
    public gxg getRequest() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.ikm
    public void h(@Nullable Drawable drawable) {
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
}
