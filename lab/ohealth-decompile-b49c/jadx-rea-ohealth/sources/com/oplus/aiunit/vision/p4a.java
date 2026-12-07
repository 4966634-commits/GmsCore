package com.oplus.aiunit.vision;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.utn;

/* loaded from: classes9.dex */
public abstract class p4a<Z> extends ulo<ImageView, Z> implements utn.a {

    @Nullable
    public Animatable q;

    public p4a(ImageView imageView) {
        super(imageView);
    }

    @Override // com.oplus.aiunit.vision.utn.a
    @Nullable
    public Drawable b() {
        return ((ImageView) this.j).getDrawable();
    }

    @Override // com.oplus.aiunit.vision.ulo, com.oplus.aiunit.vision.ff1, com.oplus.aiunit.vision.ikm
    public void c(@Nullable Drawable drawable) {
        super.c(drawable);
        Animatable animatable = this.q;
        if (animatable != null) {
            animatable.stop();
        }
        p(null);
        e(drawable);
    }

    @Override // com.oplus.aiunit.vision.utn.a
    public void e(Drawable drawable) {
        ((ImageView) this.j).setImageDrawable(drawable);
    }

    @Override // com.oplus.aiunit.vision.ikm
    public void f(@NonNull Z z, @Nullable utn<? super Z> utnVar) {
        if (utnVar == null || !utnVar.a(z, this)) {
            p(z);
        } else {
            n(z);
        }
    }

    @Override // com.oplus.aiunit.vision.ulo, com.oplus.aiunit.vision.ff1, com.oplus.aiunit.vision.ikm
    public void g(@Nullable Drawable drawable) {
        super.g(drawable);
        p(null);
        e(drawable);
    }

    @Override // com.oplus.aiunit.vision.ff1, com.oplus.aiunit.vision.ikm
    public void h(@Nullable Drawable drawable) {
        super.h(drawable);
        p(null);
        e(drawable);
    }

    public final void n(@Nullable Z z) {
        if (!(z instanceof Animatable)) {
            this.q = null;
            return;
        }
        Animatable animatable = (Animatable) z;
        this.q = animatable;
        animatable.start();
    }

    public abstract void o(@Nullable Z z);

    @Override // com.oplus.aiunit.vision.ff1, com.oplus.aiunit.vision.xta
    public void onStart() {
        Animatable animatable = this.q;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.oplus.aiunit.vision.ff1, com.oplus.aiunit.vision.xta
    public void onStop() {
        Animatable animatable = this.q;
        if (animatable != null) {
            animatable.stop();
        }
    }

    public final void p(@Nullable Z z) {
        o(z);
        n(z);
    }
}
