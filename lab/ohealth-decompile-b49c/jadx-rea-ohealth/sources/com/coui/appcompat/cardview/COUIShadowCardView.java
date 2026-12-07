package com.coui.appcompat.cardView;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;
import com.oplus.aiunit.vision.gc2;
import com.oplus.aiunit.vision.hc2;
import com.oplus.aiunit.vision.kh2;
import com.oplus.aiunit.vision.ng2;
import com.support.nearx.R$attr;
import com.support.nearx.R$styleable;

/* loaded from: classes9.dex */
public class COUIShadowCardView extends FrameLayout {
    public final Path A;
    public final RectF B;
    public ng2 C;
    public boolean D;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;

    @ColorInt
    public int r;
    public int s;

    @Px
    public int t;
    public ColorStateList u;

    @IntRange(from = 0, to = 360)
    public int v;
    public float w;
    public int x;
    public ColorStateList y;
    public ShapeAppearanceModel z;

    public COUIShadowCardView(@NonNull Context context) {
        this(context, null);
    }

    public final void a() {
        ShapeAppearanceModel.Builder bottomLeftCorner = new ShapeAppearanceModel.Builder().setTopRightCorner(0, this.k).setBottomRightCorner(0, this.m).setTopLeftCorner(0, this.j).setBottomLeftCorner(0, this.l);
        if (this.p) {
            bottomLeftCorner.setTopEdge(new hc2());
        }
        if (this.q) {
            bottomLeftCorner.setBottomEdge(new hc2());
        }
        if (this.n) {
            bottomLeftCorner.setLeftEdge(new hc2());
        }
        if (this.o) {
            bottomLeftCorner.setRightEdge(new hc2());
        }
        if (this.n || this.p) {
            bottomLeftCorner.setTopLeftCorner(new gc2());
        }
        if (this.q || this.n) {
            bottomLeftCorner.setBottomLeftCorner(new gc2());
        }
        if (this.p || this.o) {
            bottomLeftCorner.setTopRightCorner(new gc2());
        }
        if (this.q || this.o) {
            bottomLeftCorner.setBottomRightCorner(new gc2());
        }
        this.z = bottomLeftCorner.build();
        this.D = true;
    }

    public final void b() {
        ng2 ng2Var = this.C;
        if (ng2Var == null) {
            this.C = new ng2(this.z);
        } else {
            ng2Var.setShapeAppearanceModel(this.z);
        }
        this.C.setShadowCompatibilityMode(2);
        this.C.initializeElevationOverlay(getContext());
        this.C.setElevation(this.s);
        this.C.setShadowColor(this.r);
        this.C.setShadowCompatRotation(this.v);
        this.C.a(this.t);
        this.C.setFillColor(this.u);
        this.C.setStroke(this.w, this.y);
    }

    public final void c() {
        setBackground(this.C);
    }

    public int getCardBLCornerRadius() {
        return this.l;
    }

    public int getCardBRCornerRadius() {
        return this.m;
    }

    public int getCardCornerRadius() {
        return this.i;
    }

    public int getCardTLCornerRadius() {
        return this.j;
    }

    public int getCardTRCornerRadius() {
        return this.k;
    }

    public ColorStateList getColorStateList() {
        return this.u;
    }

    public ng2 getMaterialShapeDrawable() {
        return this.C;
    }

    public int getShadowAngle() {
        return this.v;
    }

    public int getShadowColor() {
        return this.r;
    }

    public int getShadowOffset() {
        return this.t;
    }

    public int getShadowSize() {
        return this.s;
    }

    public int getStrokeColor() {
        return this.x;
    }

    public ColorStateList getStrokeStateColor() {
        return this.y;
    }

    public float getStrokeWidth() {
        return this.w;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent != null) {
            ((ViewGroup) parent).setClipChildren(false);
        }
    }

    @Override // android.view.View
    @SuppressLint({"RestrictedApi"})
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.D) {
            this.B.set(getBackground().getBounds());
            ShapeAppearancePathProvider.getInstance().calculatePath(this.z, 1.0f, this.B, this.A);
            this.D = false;
        }
        canvas.clipPath(this.A);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.D = true;
    }

    public void setCardBLCornerRadius(int i) {
        this.l = i;
        a();
        b();
        c();
    }

    public void setCardBRCornerRadius(int i) {
        this.m = i;
        a();
        b();
        c();
    }

    public void setCardCornerRadius(int i) {
        this.i = i;
        this.l = i;
        this.m = i;
        this.j = i;
        this.k = i;
        a();
        b();
        c();
    }

    public void setCardTLCornerRadius(int i) {
        this.j = i;
        a();
        b();
        c();
    }

    public void setCardTRCornerRadius(int i) {
        this.k = i;
        a();
        b();
        c();
    }

    public void setColorStateList(ColorStateList colorStateList) {
        this.u = colorStateList;
        a();
        b();
        c();
    }

    public void setHideBottomShadow(boolean z) {
        this.q = z;
        a();
        b();
        c();
    }

    public void setHideLeftShadow(boolean z) {
        this.n = z;
        a();
        b();
        c();
    }

    public void setHideRightShadow(boolean z) {
        this.o = z;
        a();
        b();
        c();
    }

    public void setHideTopShadow(boolean z) {
        this.p = z;
        a();
        b();
        c();
    }

    public void setShadowAngle(@IntRange(from = 0, to = 360) int i) {
        this.v = i;
        a();
        b();
        c();
    }

    public void setShadowColor(@ColorInt int i) {
        this.r = i;
        a();
        b();
        c();
    }

    public void setShadowOffset(int i) {
        this.t = i;
        a();
        b();
        c();
    }

    public void setShadowSize(int i) {
        this.s = i;
        a();
        b();
        c();
    }

    public void setStrokeColor(int i) {
        this.x = i;
        setStrokeStateColor(ColorStateList.valueOf(i));
    }

    public void setStrokeStateColor(ColorStateList colorStateList) {
        this.y = colorStateList;
        a();
        b();
        c();
    }

    public void setStrokeWidth(float f) {
        this.w = f;
        a();
        b();
        c();
    }

    public COUIShadowCardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIShadowCardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.w = 0.0f;
        this.x = 0;
        this.y = ColorStateList.valueOf(0);
        this.A = new Path();
        this.B = new RectF();
        this.D = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIShadowCardView);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIShadowCardView_couiCardCornerRadius, 0);
        this.i = dimensionPixelSize;
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIShadowCardView_couiCardTLCornerRadius, dimensionPixelSize);
        this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIShadowCardView_couiCardTRCornerRadius, this.i);
        this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIShadowCardView_couiCardBLCornerRadius, this.i);
        this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIShadowCardView_couiCardBRCornerRadius, this.i);
        this.n = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIShadowCardView_couiHideLeftShadow, false);
        this.o = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIShadowCardView_couiHideRightShadow, false);
        this.p = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIShadowCardView_couiHideTopShadow, false);
        this.q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIShadowCardView_couiHideBottomShadow, false);
        this.r = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIShadowCardView_couiShadowColor, 14606046);
        this.s = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIShadowCardView_couiShadowSize, 0);
        this.v = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIShadowCardView_couiShadowAngle, 0);
        this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIShadowCardView_couiShadowOffset, 7);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUIShadowCardView_couiCardBackgroundColor);
        this.u = colorStateList;
        if (colorStateList == null) {
            this.u = ColorStateList.valueOf(kh2.a(context, R$attr.couiColorBackgroundWithCard));
        }
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUIShadowCardView_couiStrokeColor);
        this.y = colorStateList2;
        if (colorStateList2 == null) {
            this.y = ColorStateList.valueOf(0);
        }
        this.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIShadowCardView_couiStrokeWidth, 0);
        a();
        b();
        c();
        typedArrayObtainStyledAttributes.recycle();
    }
}
