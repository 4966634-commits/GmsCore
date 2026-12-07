package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
/* loaded from: classes9.dex */
public class ux2 implements yx2 {
    @Override // com.oplus.aiunit.vision.yx2
    public void a(wx2 wx2Var) {
        m(wx2Var, g(wx2Var));
    }

    @Override // com.oplus.aiunit.vision.yx2
    public float b(wx2 wx2Var) {
        return r(wx2Var).d();
    }

    @Override // com.oplus.aiunit.vision.yx2
    public void c(wx2 wx2Var, Context context, ColorStateList colorStateList, float f, float f2, float f3, float f4, float f5) {
        wx2Var.setCardBackground(new h6h(colorStateList, f, f4, f5));
        View cardView = wx2Var.getCardView();
        cardView.setClipToOutline(true);
        cardView.setElevation(f2);
        m(wx2Var, f3);
    }

    @Override // com.oplus.aiunit.vision.yx2
    public void d(wx2 wx2Var, float f) {
        r(wx2Var).p(f);
    }

    @Override // com.oplus.aiunit.vision.yx2
    public void e(wx2 wx2Var, float f) {
        wx2Var.getCardView().setElevation(f);
    }

    @Override // com.oplus.aiunit.vision.yx2
    public ColorStateList f(wx2 wx2Var) {
        return r(wx2Var).e();
    }

    @Override // com.oplus.aiunit.vision.yx2
    public float g(wx2 wx2Var) {
        return r(wx2Var).f();
    }

    @Override // com.oplus.aiunit.vision.yx2
    public float h(wx2 wx2Var) {
        return r(wx2Var).g();
    }

    @Override // com.oplus.aiunit.vision.yx2
    public float i(wx2 wx2Var) {
        return wx2Var.getCardView().getElevation();
    }

    @Override // com.oplus.aiunit.vision.yx2
    public void initStatic() {
    }

    @Override // com.oplus.aiunit.vision.yx2
    public float j(wx2 wx2Var) {
        return h(wx2Var) * 2.0f;
    }

    @Override // com.oplus.aiunit.vision.yx2
    public float k(wx2 wx2Var) {
        return h(wx2Var) * 2.0f;
    }

    @Override // com.oplus.aiunit.vision.yx2
    public void l(wx2 wx2Var, @Nullable ColorStateList colorStateList) {
        r(wx2Var).m(colorStateList);
    }

    @Override // com.oplus.aiunit.vision.yx2
    public void m(wx2 wx2Var, float f) {
        r(wx2Var).n(f, wx2Var.getUseCompatPadding(), wx2Var.getPreventCornerOverlap());
        s(wx2Var);
    }

    @Override // com.oplus.aiunit.vision.yx2
    public void n(wx2 wx2Var) {
        m(wx2Var, g(wx2Var));
    }

    @Override // com.oplus.aiunit.vision.yx2
    public float o(wx2 wx2Var) {
        return r(wx2Var).h();
    }

    @Override // com.oplus.aiunit.vision.yx2
    public void p(wx2 wx2Var, float f) {
        r(wx2Var).l(f);
    }

    @Override // com.oplus.aiunit.vision.yx2
    public void q(wx2 wx2Var, float f) {
        r(wx2Var).o(f);
    }

    public final h6h r(wx2 wx2Var) {
        return (h6h) wx2Var.getCardBackground();
    }

    public void s(wx2 wx2Var) {
        if (!wx2Var.getUseCompatPadding()) {
            wx2Var.setShadowPadding(0, 0, 0, 0);
            return;
        }
        float fG = g(wx2Var);
        float fH = h(wx2Var);
        int iCeil = (int) Math.ceil(i6h.a(fG, fH, wx2Var.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(i6h.b(fG, fH, wx2Var.getPreventCornerOverlap()));
        wx2Var.setShadowPadding(iCeil, iCeil2, iCeil, iCeil2);
    }
}
