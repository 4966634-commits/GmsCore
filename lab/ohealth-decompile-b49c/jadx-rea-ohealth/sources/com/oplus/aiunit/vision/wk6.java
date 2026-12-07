package com.oplus.aiunit.vision;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.oplus.aiunit.vision.utn;

/* loaded from: classes9.dex */
public class wk6 implements utn<Drawable> {
    public final int a;
    public final boolean b;

    public wk6(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override // com.oplus.aiunit.vision.utn
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean a(Drawable drawable, utn.a aVar) {
        Drawable drawableB = aVar.b();
        if (drawableB == null) {
            drawableB = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawableB, drawable});
        transitionDrawable.setCrossFadeEnabled(this.b);
        transitionDrawable.startTransition(this.a);
        aVar.e(transitionDrawable);
        return true;
    }
}
