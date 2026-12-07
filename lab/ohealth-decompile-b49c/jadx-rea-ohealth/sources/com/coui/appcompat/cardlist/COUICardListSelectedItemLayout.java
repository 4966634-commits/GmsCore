package com.coui.appcompat.cardlist;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.preference.ListSelectedItemLayout;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.d6h;
import com.oplus.aiunit.vision.og2;
import com.oplus.aiunit.vision.ps3;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.th2;
import com.oplus.aiunit.vision.yg2;
import com.oplus.aiunit.vision.zb2;
import com.oplus.graphics.OplusPathAdapter;
import com.support.appcompat.R$attr;
import com.support.preference.R$dimen;
import com.support.preference.R$styleable;

/* loaded from: classes9.dex */
public class COUICardListSelectedItemLayout extends ListSelectedItemLayout {
    public boolean A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public OplusPathAdapter I;
    public float[] L;
    public int M;
    public View Q;
    public final int r;
    public final RectF s;
    public final Paint t;
    public final Drawable u;
    public final ViewOutlineProvider v;
    public float w;
    public int x;
    public Path y;
    public boolean z;

    public class a extends Drawable {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            if (!COUICardListSelectedItemLayout.this.G) {
                canvas.drawColor(COUICardListSelectedItemLayout.this.H);
            } else {
                COUICardListSelectedItemLayout.this.t.setColor(COUICardListSelectedItemLayout.this.H);
                canvas.drawPath(COUICardListSelectedItemLayout.this.y, COUICardListSelectedItemLayout.this.t);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (Build.VERSION.SDK_INT >= 32) {
                outline.setPath(COUICardListSelectedItemLayout.this.y);
                COUICardListSelectedItemLayout.this.F = true;
            }
        }
    }

    public COUICardListSelectedItemLayout(Context context) {
        this(context, null);
    }

    private void setCardRadiusStyle(int i) {
        if (i == 4) {
            this.z = true;
            this.A = true;
        } else if (i == 1) {
            this.z = true;
            this.A = false;
        } else if (i == 3) {
            this.z = false;
            this.A = true;
        } else {
            this.z = false;
            this.A = false;
        }
    }

    private void setPadding(int i) {
        int i2;
        if (i == 1) {
            i = this.r;
            i2 = 0;
        } else if (i == 3) {
            i2 = this.r;
        } else {
            i = i == 4 ? this.r : 0;
            i2 = i;
        }
        setMinimumHeight(this.B + i + i2);
        View view = this.Q;
        if (view != null) {
            view.setPaddingRelative(view.getPaddingStart(), getPaddingTop() + i, this.Q.getPaddingEnd(), getPaddingBottom() + i2);
        } else {
            setPaddingRelative(getPaddingStart(), this.C + i, getPaddingEnd(), this.D + i2);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.G || (Build.VERSION.SDK_INT >= 32 && this.F)) {
            o();
            super.draw(canvas);
        } else {
            canvas.save();
            canvas.clipPath(this.y);
            super.draw(canvas);
            canvas.restore();
        }
    }

    public boolean getIsSelected() {
        return this.E;
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout
    public Path getLayoutPath() {
        if (this.y == null) {
            this.y = new Path();
        }
        return this.y;
    }

    public int getMarginHorizontal() {
        return this.x;
    }

    public float getRadius() {
        return this.w;
    }

    public final void m(Context context, boolean z) {
        if (z) {
            this.x = context.getResources().getDimensionPixelOffset(R$dimen.coui_preference_card_margin_horizontal_tiny);
        } else {
            this.x = context.getResources().getDimensionPixelOffset(R$dimen.coui_preference_card_margin_horizontal);
        }
        this.H = zb2.a(context, R$attr.couiColorCardBackground);
        this.B = getMinimumHeight();
        this.C = getPaddingTop();
        this.D = getPaddingBottom();
        setBackground(this.u);
    }

    public void n(boolean z, boolean z2) {
        if (this.E != z) {
            this.E = z;
            Drawable background = getBackground();
            if (background instanceof yg2) {
                ((yg2) background).f(1, z, z, z2);
            }
        }
    }

    public final void o() {
        this.y.reset();
        this.s.set(this.x, 0.0f, getWidth() - this.x, getHeight());
        if (d6h.a() != 1) {
            Path path = this.y;
            RectF rectF = this.s;
            float f = this.w;
            boolean z = this.z;
            boolean z2 = this.A;
            og2.b(path, rectF, f, z, z, z2, z2);
            return;
        }
        if (this.I == null) {
            this.I = new OplusPathAdapter(this.y, 1);
        }
        if (th2.c() > 37) {
            this.w = this.M;
        }
        float[] fArr = this.L;
        boolean z3 = this.z;
        fArr[0] = z3 ? this.w : 0.0f;
        fArr[1] = z3 ? this.w : 0.0f;
        fArr[2] = z3 ? this.w : 0.0f;
        fArr[3] = z3 ? this.w : 0.0f;
        boolean z4 = this.A;
        fArr[4] = z4 ? this.w : 0.0f;
        fArr[5] = z4 ? this.w : 0.0f;
        fArr[6] = z4 ? this.w : 0.0f;
        fArr[7] = z4 ? this.w : 0.0f;
        if (th2.c() > 37) {
            this.I.addSmoothRoundRect(this.s, this.L, Path.Direction.CCW, 3.0f);
        } else {
            this.I.addSmoothRoundRect(this.s, this.L, Path.Direction.CCW);
        }
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        o();
        if (this.G || Build.VERSION.SDK_INT < 32) {
            this.F = false;
            setClipToOutline(false);
        } else {
            setOutlineProvider(this.v);
            setClipToOutline(true);
        }
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout
    public void setConfigurationChangeListener(ps3 ps3Var) {
    }

    public void setIsSelected(boolean z) {
        n(z, false);
    }

    public void setMainLayoutToSetExtraPadding(View view) {
        this.Q = view;
    }

    public void setMarginHorizontal(int i) {
        this.x = i;
        requestLayout();
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout
    public void setPositionInGroup(int i) {
        if (i > 0) {
            setPadding(i);
            setCardRadiusStyle(i);
            o();
        }
    }

    public void setRadius(float f) {
        this.w = f;
        o();
        invalidate();
    }

    public COUICardListSelectedItemLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICardListSelectedItemLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUICardListSelectedItemLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.r = getResources().getDimensionPixelOffset(R$dimen.coui_list_card_head_or_tail_padding);
        this.s = new RectF();
        this.t = new Paint();
        this.u = new a();
        this.v = new b();
        this.z = true;
        this.A = true;
        this.F = false;
        this.L = new float[8];
        cc2.c(this, false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICardListSelectedItemLayout, i, i2);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICardListSelectedItemLayout_listIsTiny, false);
        this.w = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUICardListSelectedItemLayout_couiCardRadius, zb2.c(context, R$attr.couiRoundCornerM));
        m(getContext(), z);
        this.x = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUICardListSelectedItemLayout_couiCardListHorizontalMargin, this.x);
        this.M = getResources().getDimensionPixelSize(R$dimen.coui_card_list_os_16_1_radius_17_dp);
        typedArrayObtainStyledAttributes.recycle();
        if (getId() != -1) {
            try {
                if ("single_card".equals(getContext().getResources().getResourceEntryName(getId()))) {
                    a(true);
                }
            } catch (Resources.NotFoundException e) {
                sd2.c("COUICardListSelectedItemLayout", e.getMessage());
            }
        }
    }
}
