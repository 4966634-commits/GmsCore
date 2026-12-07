package com.heytap.health.base.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.heytap.health.base.R$styleable;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.s6h;

/* loaded from: classes8.dex */
public class RoundedImageView extends AppCompatImageView {
    public static final Shader.TileMode y = Shader.TileMode.CLAMP;
    public static final ImageView.ScaleType[] z = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    public final float[] i;
    public Drawable j;
    public ColorStateList k;
    public float l;
    public ColorFilter m;
    public boolean n;
    public Drawable o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public int t;
    public int u;
    public ImageView.ScaleType v;
    public Shader.TileMode w;
    public Shader.TileMode x;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public RoundedImageView(Context context) {
        super(context);
        this.i = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.k = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.l = 0.0f;
        this.m = null;
        this.n = false;
        this.p = false;
        this.q = false;
        this.r = false;
        Shader.TileMode tileMode = y;
        this.w = tileMode;
        this.x = tileMode;
    }

    public static Shader.TileMode f(int i) {
        if (i == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i != 2) {
            return null;
        }
        return Shader.TileMode.MIRROR;
    }

    public final void d() {
        Drawable drawable = this.o;
        if (drawable == null || !this.n) {
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.o = drawableMutate;
        if (this.p) {
            drawableMutate.setColorFilter(this.m);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public boolean e() {
        return this.q;
    }

    public final Drawable g() throws Resources.NotFoundException {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.u;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                f2b.v("RoundedImageView", "Unable to find resource: " + this.u + e);
                this.u = 0;
            }
        }
        return s6h.e(drawable);
    }

    @ColorInt
    public int getBorderColor() {
        return this.k.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.k;
    }

    public float getBorderWidth() {
        return this.l;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float fMax = 0.0f;
        for (float f : this.i) {
            fMax = Math.max(f, fMax);
        }
        return fMax;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.v;
    }

    public Shader.TileMode getTileModeX() {
        return this.w;
    }

    public Shader.TileMode getTileModeY() {
        return this.x;
    }

    public final Drawable h() throws Resources.NotFoundException {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.t;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                f2b.v("RoundedImageView", "Unable to find resource: " + this.t + e);
                this.t = 0;
            }
        }
        return s6h.e(drawable);
    }

    public void i(float f, float f2, float f3, float f4) {
        float[] fArr = this.i;
        if (fArr[0] == f && fArr[1] == f2 && fArr[2] == f4 && fArr[3] == f3) {
            return;
        }
        fArr[0] = f;
        fArr[1] = f2;
        fArr[3] = f3;
        fArr[2] = f4;
        l();
        k(false);
        invalidate();
    }

    public final void j(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof s6h) {
            s6h s6hVar = (s6h) drawable;
            s6hVar.n(scaleType).j(this.l).i(this.k).m(this.q).l(this.s).o(this.w).p(this.x);
            float[] fArr = this.i;
            if (fArr != null) {
                s6hVar.k(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            d();
            return;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                j(layerDrawable.getDrawable(i), scaleType);
            }
        }
    }

    public final void k(boolean z2) {
        if (this.r) {
            if (z2) {
                this.j = s6h.e(this.j);
            }
            j(this.j, ImageView.ScaleType.FIT_XY);
        }
    }

    public final void l() {
        j(this.o, this.v);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        ColorDrawable colorDrawable = new ColorDrawable(i);
        this.j = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.j = drawable;
        k(true);
        super.setBackgroundDrawable(this.j);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public void setBackgroundResource(@DrawableRes int i) throws Resources.NotFoundException {
        if (this.u != i) {
            this.u = i;
            Drawable drawableG = g();
            this.j = drawableG;
            setBackgroundDrawable(drawableG);
        }
    }

    public void setBorderColor(@ColorInt int i) {
        setBorderColor(ColorStateList.valueOf(i));
    }

    public void setBorderWidth(@DimenRes int i) {
        setBorderWidth(getResources().getDimension(i));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.m != colorFilter) {
            this.m = colorFilter;
            this.p = true;
            this.n = true;
            d();
            invalidate();
        }
    }

    public void setCornerRadius(float f) {
        i(f, f, f, f);
    }

    public void setCornerRadiusDimen(@DimenRes int i) throws Resources.NotFoundException {
        float dimension = getResources().getDimension(i);
        i(dimension, dimension, dimension, dimension);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.t = 0;
        this.o = s6h.d(bitmap);
        l();
        super.setImageDrawable(this.o);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.t = 0;
        this.o = s6h.e(drawable);
        l();
        super.setImageDrawable(this.o);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(@DrawableRes int i) {
        if (this.t != i) {
            this.t = i;
            this.o = h();
            l();
            super.setImageDrawable(this.o);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean z2) {
        this.q = z2;
        l();
        k(false);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (this.v != scaleType) {
            this.v = scaleType;
            switch (a.a[scaleType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    super.setScaleType(ImageView.ScaleType.FIT_XY);
                    break;
                default:
                    super.setScaleType(scaleType);
                    break;
            }
            l();
            k(false);
            invalidate();
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.w == tileMode) {
            return;
        }
        this.w = tileMode;
        l();
        k(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.x == tileMode) {
            return;
        }
        this.x = tileMode;
        l();
        k(false);
        invalidate();
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.k.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        }
        this.k = colorStateList;
        l();
        k(false);
        if (this.l > 0.0f) {
            invalidate();
        }
    }

    public void setBorderWidth(float f) {
        if (this.l == f) {
            return;
        }
        this.l = f;
        l();
        k(false);
        invalidate();
    }

    public RoundedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
        this.i = fArr;
        this.k = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.l = 0.0f;
        this.m = null;
        this.n = false;
        this.p = false;
        this.q = false;
        this.r = false;
        Shader.TileMode tileMode = y;
        this.w = tileMode;
        this.x = tileMode;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.lib_base_RoundedImageView, i, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(R$styleable.lib_base_RoundedImageView_android_scaleType, -1);
        if (i2 >= 0) {
            setScaleType(z[i2]);
        } else {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.lib_base_RoundedImageView_lib_base_riv_corner_radius, -1);
        fArr[0] = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.lib_base_RoundedImageView_lib_base_riv_corner_radius_top_left, -1);
        fArr[1] = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.lib_base_RoundedImageView_lib_base_riv_corner_radius_top_right, -1);
        fArr[2] = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.lib_base_RoundedImageView_lib_base_riv_corner_radius_bottom_right, -1);
        fArr[3] = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.lib_base_RoundedImageView_lib_base_riv_corner_radius_bottom_left, -1);
        int length = fArr.length;
        boolean z2 = false;
        for (int i3 = 0; i3 < length; i3++) {
            float[] fArr2 = this.i;
            if (fArr2[i3] < 0.0f) {
                fArr2[i3] = 0.0f;
            } else {
                z2 = true;
            }
        }
        if (!z2) {
            dimensionPixelSize = dimensionPixelSize < 0.0f ? 0.0f : dimensionPixelSize;
            int length2 = this.i.length;
            for (int i4 = 0; i4 < length2; i4++) {
                this.i[i4] = dimensionPixelSize;
            }
        }
        float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.lib_base_RoundedImageView_lib_base_riv_border_width, -1);
        this.l = dimensionPixelSize2;
        if (dimensionPixelSize2 < 0.0f) {
            this.l = 0.0f;
        }
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.lib_base_RoundedImageView_lib_base_riv_border_color);
        this.k = colorStateList;
        if (colorStateList == null) {
            this.k = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        }
        this.s = typedArrayObtainStyledAttributes.getBoolean(R$styleable.lib_base_RoundedImageView_lib_base_riv_inner_border, true);
        this.r = typedArrayObtainStyledAttributes.getBoolean(R$styleable.lib_base_RoundedImageView_lib_base_riv_mutate_background, false);
        this.q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.lib_base_RoundedImageView_lib_base_riv_oval, false);
        int i5 = typedArrayObtainStyledAttributes.getInt(R$styleable.lib_base_RoundedImageView_lib_base_riv_tile_mode, -2);
        if (i5 != -2) {
            setTileModeX(f(i5));
            setTileModeY(f(i5));
        }
        int i6 = typedArrayObtainStyledAttributes.getInt(R$styleable.lib_base_RoundedImageView_lib_base_riv_tile_mode_x, -2);
        if (i6 != -2) {
            setTileModeX(f(i6));
        }
        int i7 = typedArrayObtainStyledAttributes.getInt(R$styleable.lib_base_RoundedImageView_lib_base_riv_tile_mode_y, -2);
        if (i7 != -2) {
            setTileModeY(f(i7));
        }
        l();
        k(true);
        if (this.r) {
            super.setBackgroundDrawable(this.j);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
