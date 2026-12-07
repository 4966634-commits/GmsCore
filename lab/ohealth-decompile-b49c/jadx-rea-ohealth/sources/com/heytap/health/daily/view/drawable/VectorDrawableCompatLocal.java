package com.heytap.health.daily.view.drawable;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.collection.ArrayMap;
import androidx.constraintlayout.motion.widget.Key;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.heytap.health.daily.view.drawable.a;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hbo;
import com.oplus.aiunit.vision.lc0;
import com.oplus.aiunit.vision.vc0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Stack;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes10.dex */
public class VectorDrawableCompatLocal extends hbo {
    public static final PorterDuff.Mode r = PorterDuff.Mode.SRC_IN;
    public final float[] j;
    public final Matrix k;
    public final Rect l;
    public f m;
    public PorterDuffColorFilter n;
    public ColorFilter o;
    public boolean p;
    public boolean q;

    public static class a extends d {
        public a() {
        }

        @Override // com.heytap.health.daily.view.drawable.VectorDrawableCompatLocal.d
        public boolean b() {
            return true;
        }

        public void d(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (vc0.e(xmlPullParser, "pathData")) {
                TypedArray typedArrayA = hbo.a(resources, theme, attributeSet, lc0.d);
                e(typedArrayA);
                typedArrayA.recycle();
            }
        }

        public final void e(TypedArray typedArray) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.a = com.heytap.health.daily.view.drawable.a.d(string2);
            }
        }

        public a(a aVar) {
            super(aVar);
        }
    }

    public static class f extends Drawable.ConstantState {
        public e a;
        public ColorStateList b;
        public Paint c;
        public PorterDuff.Mode d;
        public Bitmap e;
        public ColorStateList f;
        public PorterDuff.Mode g;
        public int h;
        public int i;
        public boolean j;
        public boolean k;
        public boolean l;

        public f(f fVar) {
            this.b = null;
            this.d = VectorDrawableCompatLocal.r;
            if (fVar != null) {
                this.h = fVar.h;
                this.a = new e(fVar.a);
                if (fVar.a.g != null) {
                    this.a.g = new Paint(fVar.a.g);
                }
                if (fVar.a.f != null) {
                    this.a.f = new Paint(fVar.a.f);
                }
                this.b = fVar.b;
                this.d = fVar.d;
                this.k = fVar.k;
            }
        }

        public boolean a(int i, int i2) {
            return i == this.e.getWidth() && i2 == this.e.getHeight();
        }

        public boolean b() {
            return !this.l && this.f == this.b && this.g == this.d && this.j == this.k && this.i == this.a.t();
        }

        public void c(int i, int i2) {
            if (this.e == null || !a(i, i2)) {
                this.e = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.l = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.e, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.c == null) {
                Paint paint = new Paint();
                this.c = paint;
                paint.setFilterBitmap(true);
            }
            this.c.setAlpha(this.a.t());
            this.c.setColorFilter(colorFilter);
            return this.c;
        }

        public boolean f() {
            return ((float) this.a.t()) < 255.0f;
        }

        public void g() {
            this.f = this.b;
            this.g = this.d;
            this.i = this.a.t();
            this.j = this.k;
            this.l = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.h;
        }

        public void h(int i, int i2) {
            this.e.eraseColor(0);
            this.a.o(new Canvas(this.e), i, i2, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new VectorDrawableCompatLocal(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new VectorDrawableCompatLocal(this);
        }

        public f() {
            this.b = null;
            this.d = VectorDrawableCompatLocal.r;
            this.a = new e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(int i, float f2) {
        return (i & ViewCompat.MEASURED_SIZE_MASK) | (((int) (Color.alpha(i) * f2)) << 24);
    }

    public static PorterDuff.Mode g(int i) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return PorterDuff.Mode.SRC_IN;
        }
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(@NonNull Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.i;
        if (drawable == null) {
            return false;
        }
        DrawableCompat.canApplyTheme(drawable);
        return false;
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.l);
        if (this.l.width() <= 0 || this.l.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.o;
        if (colorFilter == null) {
            colorFilter = this.n;
        }
        canvas.getMatrix(this.k);
        this.k.getValues(this.j);
        float fAbs = Math.abs(this.j[0]);
        float fAbs2 = Math.abs(this.j[4]);
        float fAbs3 = Math.abs(this.j[1]);
        float fAbs4 = Math.abs(this.j[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iMin = Math.min(2048, (int) (this.l.width() * fAbs));
        int iMin2 = Math.min(2048, (int) (this.l.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.l;
        canvas.translate(rect.left, rect.top);
        if (f()) {
            canvas.translate(this.l.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.l.offsetTo(0, 0);
        this.m.c(iMin, iMin2);
        if (!this.q) {
            this.m.h(iMin, iMin2);
        } else if (!this.m.b()) {
            this.m.h(iMin, iMin2);
            this.m.g();
        }
        this.m.d(canvas, colorFilter, this.l);
        canvas.restoreToCount(iSave);
    }

    public final void e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        f fVar = this.m;
        e eVar = fVar.a;
        Stack stack = new Stack();
        stack.push(eVar.a);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1) {
            if (xmlPullParser.getDepth() < depth && eventType == 3) {
                return;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                c cVar = (c) stack.peek();
                if (TextUtils.equals("path", name)) {
                    b bVar = new b();
                    bVar.f(resources, attributeSet, theme, xmlPullParser);
                    cVar.a.add(bVar);
                    if (bVar.a() != null) {
                        eVar.b.put(bVar.a(), bVar);
                    }
                    fVar.h = bVar.c | fVar.h;
                } else if (TextUtils.equals("clip-path", name)) {
                    a aVar = new a();
                    aVar.d(resources, attributeSet, theme, xmlPullParser);
                    cVar.a.add(aVar);
                    if (aVar.a() != null) {
                        eVar.b.put(aVar.a(), aVar);
                    }
                    fVar.h = aVar.c | fVar.h;
                } else if (TextUtils.equals("group", name)) {
                    c cVar2 = new c();
                    cVar2.d(resources, attributeSet, theme, xmlPullParser);
                    cVar.a.add(cVar2);
                    stack.push(cVar2);
                    if (cVar2.c() != null) {
                        eVar.b.put(cVar2.c(), cVar2);
                    }
                    fVar.h = cVar2.e | fVar.h;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                stack.pop();
            }
            eventType = xmlPullParser.next();
        }
    }

    @SuppressLint({"NewApi", "WrongConstant"})
    public final boolean f() {
        return isAutoMirrored() && getLayoutDirection() == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.i;
        return drawable != null ? DrawableCompat.getAlpha(drawable) : this.m.a.t();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.i;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.m.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ ColorFilter getColorFilter() {
        return super.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.i != null) {
            return new g(this.i.getConstantState());
        }
        this.m.h = getChangingConfigurations();
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    @NonNull
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.i;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.m.a.k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.i;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.m.a.j;
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.i;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(@NonNull Rect rect) {
        return super.getPadding(rect);
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    @NonNull
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    public final void h(TypedArray typedArray, XmlPullParser xmlPullParser) throws XmlPullParserException {
        f fVar = this.m;
        e eVar = fVar.a;
        fVar.d = g(vc0.d(typedArray, xmlPullParser, "tintMode", 6));
        ColorStateList colorStateList = typedArray.getColorStateList(1);
        if (colorStateList != null) {
            fVar.b = colorStateList;
        }
        fVar.k = vc0.a(typedArray, xmlPullParser, "autoMirrored", 5, fVar.k);
        eVar.l = vc0.c(typedArray, xmlPullParser, "viewportWidth", 7, eVar.l);
        eVar.m = vc0.c(typedArray, xmlPullParser, "viewportHeight", 8, eVar.m);
        if (eVar.l <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (eVar.m <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        eVar.j = typedArray.getDimension(3, eVar.j);
        eVar.k = typedArray.getDimension(2, eVar.k);
        if (eVar.j <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (eVar.k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        eVar.u(vc0.c(typedArray, xmlPullParser, "alpha", 4, eVar.r()));
        String string = typedArray.getString(0);
        if (string != null) {
            eVar.i = string;
            eVar.b.put(string, eVar);
        }
    }

    public final PorterDuffColorFilter i(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(@NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.i;
        if (drawable == null) {
            inflate(resources, xmlPullParser, attributeSet, null);
            return;
        }
        try {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } catch (IOException | XmlPullParserException unused) {
            f2b.g("VectorLocal", "[inflate] --> IOException | XmlPullParserException");
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.i;
        return drawable != null ? DrawableCompat.isAutoMirrored(drawable) : this.m.k;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = this.i;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        f fVar = this.m;
        return (fVar == null || (colorStateList = fVar.b) == null || !colorStateList.isStateful()) ? false : true;
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.p && super.mutate() == this) {
            this.m = new f(this.m);
            this.p = true;
        }
        return this;
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.i;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        f fVar = this.m;
        ColorStateList colorStateList = fVar.b;
        if (colorStateList == null || (mode = fVar.d) == null) {
            return false;
        }
        this.n = i(colorStateList, mode);
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(@NonNull Runnable runnable, long j) {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.m.a.t() != i) {
            this.m.a.v(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.i;
        if (drawable != null) {
            DrawableCompat.setAutoMirrored(drawable, z);
        } else {
            this.m.k = z;
        }
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, @NonNull PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f2, float f3) {
        super.setHotspot(f2, f3);
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // com.oplus.aiunit.vision.hbo, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(@NonNull int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        Drawable drawable = this.i;
        if (drawable != null) {
            DrawableCompat.setTint(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.i;
        if (drawable != null) {
            DrawableCompat.setTintList(drawable, colorStateList);
            return;
        }
        f fVar = this.m;
        if (fVar.b != colorStateList) {
            fVar.b = colorStateList;
            this.n = i(colorStateList, fVar.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        Drawable drawable = this.i;
        if (drawable != null) {
            DrawableCompat.setTintMode(drawable, mode);
            return;
        }
        f fVar = this.m;
        if (fVar.d != mode) {
            fVar.d = mode;
            this.n = i(fVar.b, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.i;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(@NonNull Runnable runnable) {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public static class d {
        public a.b[] a;
        public String b;
        public int c;

        public d() {
            this.a = null;
        }

        public String a() {
            return this.b;
        }

        public boolean b() {
            return false;
        }

        public void c(Path path) {
            path.reset();
            a.b[] bVarArr = this.a;
            if (bVarArr != null) {
                a.b.d(bVarArr, path);
            }
        }

        public d(d dVar) {
            this.a = null;
            this.b = dVar.b;
            this.c = dVar.c;
            this.a = com.heytap.health.daily.view.drawable.a.e(dVar.a);
        }
    }

    public static class g extends Drawable.ConstantState {
        public final Drawable.ConstantState a;

        public g(Drawable.ConstantState constantState) {
            this.a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            VectorDrawableCompatLocal vectorDrawableCompatLocal = new VectorDrawableCompatLocal();
            vectorDrawableCompatLocal.i = this.a.newDrawable();
            return vectorDrawableCompatLocal;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            VectorDrawableCompatLocal vectorDrawableCompatLocal = new VectorDrawableCompatLocal();
            vectorDrawableCompatLocal.i = this.a.newDrawable(resources);
            return vectorDrawableCompatLocal;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            VectorDrawableCompatLocal vectorDrawableCompatLocal = new VectorDrawableCompatLocal();
            vectorDrawableCompatLocal.i = this.a.newDrawable(resources, theme);
            return vectorDrawableCompatLocal;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.o = colorFilter;
            invalidateSelf();
        }
    }

    private VectorDrawableCompatLocal() {
        this.j = new float[9];
        this.k = new Matrix();
        this.l = new Rect();
        this.q = true;
        this.m = new f();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(@NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme) {
        try {
            Drawable drawable = this.i;
            if (drawable != null) {
                DrawableCompat.inflate(drawable, resources, xmlPullParser, attributeSet, theme);
                return;
            }
            f fVar = this.m;
            fVar.a = new e();
            TypedArray typedArrayA = hbo.a(resources, theme, attributeSet, lc0.a);
            h(typedArrayA, xmlPullParser);
            typedArrayA.recycle();
            fVar.h = getChangingConfigurations();
            fVar.l = true;
            e(resources, xmlPullParser, attributeSet, theme);
            this.n = i(fVar.b, fVar.d);
        } catch (IOException | XmlPullParserException unused) {
            f2b.g("VectorLocal", "[inflate] --> IOException | XmlPullParserException");
        }
    }

    public VectorDrawableCompatLocal(@NonNull f fVar) {
        this.j = new float[9];
        this.k = new Matrix();
        this.l = new Rect();
        this.q = true;
        this.m = fVar;
        this.n = i(fVar.b, fVar.d);
    }

    public static class b extends d {
        public int d;
        public float e;
        public int f;
        public float g;
        public int h;
        public float i;
        public float j;
        public float k;
        public float l;
        public Paint.Cap m;
        public Paint.Join n;
        public float o;
        public int[] p;

        public b() {
            this.d = 0;
            this.e = 0.0f;
            this.f = 0;
            this.g = 1.0f;
            this.i = 1.0f;
            this.j = 0.0f;
            this.k = 1.0f;
            this.l = 0.0f;
            this.m = Paint.Cap.BUTT;
            this.n = Paint.Join.MITER;
            this.o = 4.0f;
        }

        @Override // com.heytap.health.daily.view.drawable.VectorDrawableCompatLocal.d
        public /* bridge */ /* synthetic */ String a() {
            return super.a();
        }

        @Override // com.heytap.health.daily.view.drawable.VectorDrawableCompatLocal.d
        public /* bridge */ /* synthetic */ boolean b() {
            return super.b();
        }

        @Override // com.heytap.health.daily.view.drawable.VectorDrawableCompatLocal.d
        public /* bridge */ /* synthetic */ void c(Path path) {
            super.c(path);
        }

        public final Paint.Cap d(int i, Paint.Cap cap) {
            return i != 0 ? i != 1 ? i != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        public final Paint.Join e(int i, Paint.Join join) {
            return i != 0 ? i != 1 ? i != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        public void f(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayA = hbo.a(resources, theme, attributeSet, lc0.c);
            g(typedArrayA, xmlPullParser);
            typedArrayA.recycle();
        }

        public final void g(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.p = null;
            if (vc0.e(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.a = com.heytap.health.daily.view.drawable.a.d(string2);
                }
                int iD = vc0.d(typedArray, xmlPullParser, "strokeLineJoin", 9);
                int iD2 = vc0.d(typedArray, xmlPullParser, "strokeLineCap", 8);
                this.f = vc0.b(typedArray, xmlPullParser, "fillColor", 1, this.f);
                this.i = vc0.c(typedArray, xmlPullParser, "fillAlpha", 12, this.i);
                this.m = d(iD2, this.m);
                this.n = e(iD, this.n);
                this.o = vc0.c(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.o);
                this.d = vc0.b(typedArray, xmlPullParser, "strokeColor", 3, this.d);
                this.g = vc0.c(typedArray, xmlPullParser, "strokeAlpha", 11, this.g);
                this.e = vc0.c(typedArray, xmlPullParser, "strokeWidth", 4, this.e);
                this.k = vc0.c(typedArray, xmlPullParser, "trimPathEnd", 6, this.k);
                this.l = vc0.c(typedArray, xmlPullParser, "trimPathOffset", 7, this.l);
                this.j = vc0.c(typedArray, xmlPullParser, "trimPathStart", 5, this.j);
            }
        }

        public b(b bVar) {
            super(bVar);
            this.d = 0;
            this.e = 0.0f;
            this.f = 0;
            this.g = 1.0f;
            this.i = 1.0f;
            this.j = 0.0f;
            this.k = 1.0f;
            this.l = 0.0f;
            this.m = Paint.Cap.BUTT;
            this.n = Paint.Join.MITER;
            this.o = 4.0f;
            this.p = bVar.p;
            this.d = bVar.d;
            this.e = bVar.e;
            this.g = bVar.g;
            this.f = bVar.f;
            this.h = bVar.h;
            this.i = bVar.i;
            this.j = bVar.j;
            this.k = bVar.k;
            this.l = bVar.l;
            this.m = bVar.m;
            this.n = bVar.n;
            this.o = bVar.o;
        }
    }

    public static class e {
        public static final Matrix p = new Matrix();
        public final c a;
        public final ArrayMap<String, Object> b;
        public final Path c;
        public final Path d;
        public final Matrix e;
        public Paint f;
        public Paint g;
        public PathMeasure h;
        public String i;
        public float j;
        public float k;
        public float l;
        public float m;
        public int n;
        public int o;

        public e() {
            this.b = new ArrayMap<>();
            this.e = new Matrix();
            this.i = null;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 0.0f;
            this.n = 255;
            this.a = new c();
            this.c = new Path();
            this.d = new Path();
        }

        public static float n(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        public void o(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            p(this.a, p, canvas, i, i2, colorFilter);
        }

        public final void p(c cVar, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            c cVar2 = cVar;
            cVar2.c.set(matrix);
            cVar2.c.preConcat(cVar2.b);
            canvas.save();
            int i3 = 0;
            while (i3 < cVar2.a.size()) {
                Object obj = cVar2.a.get(i3);
                if (obj instanceof c) {
                    p((c) obj, cVar2.c, canvas, i, i2, colorFilter);
                } else if (obj instanceof d) {
                    q(cVar2, (d) obj, canvas, i, i2, colorFilter);
                }
                i3++;
                cVar2 = cVar;
            }
            canvas.restore();
        }

        public final void q(c cVar, d dVar, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f = i / this.l;
            float f2 = i2 / this.m;
            float fMin = Math.min(f, f2);
            Matrix matrix = cVar.c;
            this.e.set(matrix);
            this.e.postScale(f, f2);
            float fS = s(matrix);
            if (fS == 0.0f) {
                return;
            }
            dVar.c(this.c);
            Path path = this.c;
            this.d.reset();
            if (dVar.b()) {
                this.d.addPath(path, this.e);
                canvas.clipPath(this.d);
                return;
            }
            b bVar = (b) dVar;
            float f3 = bVar.j;
            if (f3 != 0.0f || bVar.k != 1.0f) {
                float f4 = bVar.l;
                float f5 = (f3 + f4) % 1.0f;
                float f6 = (bVar.k + f4) % 1.0f;
                if (this.h == null) {
                    this.h = new PathMeasure();
                }
                this.h.setPath(this.c, false);
                float length = this.h.getLength();
                float f7 = f5 * length;
                float f8 = f6 * length;
                path.reset();
                if (f7 > f8) {
                    this.h.getSegment(f7, length, path, true);
                    this.h.getSegment(0.0f, f8, path, true);
                } else {
                    this.h.getSegment(f7, f8, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.d.addPath(path, this.e);
            if (bVar.f != 0) {
                if (this.g == null) {
                    Paint paint = new Paint();
                    this.g = paint;
                    paint.setStyle(Paint.Style.FILL);
                    this.g.setAntiAlias(true);
                }
                Paint paint2 = this.g;
                paint2.setColor(VectorDrawableCompatLocal.d(bVar.f, bVar.i));
                paint2.setColorFilter(colorFilter);
                canvas.drawPath(this.d, paint2);
            }
            if (bVar.d != 0) {
                if (this.f == null) {
                    Paint paint3 = new Paint();
                    this.f = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                    this.f.setAntiAlias(true);
                }
                Paint paint4 = this.f;
                Paint.Join join = bVar.n;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = bVar.m;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(bVar.o);
                paint4.setColor(VectorDrawableCompatLocal.d(bVar.d, bVar.g));
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(bVar.e * fMin * fS);
                canvas.drawPath(this.d, paint4);
            }
        }

        public float r() {
            return t() / 255.0f;
        }

        public final float s(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fN = n(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fN) / fMax;
            }
            return 0.0f;
        }

        public int t() {
            return this.n;
        }

        public void u(float f) {
            v((int) (f * 255.0f));
        }

        public void v(int i) {
            this.n = i;
        }

        public e(e eVar) {
            ArrayMap<String, Object> arrayMap = new ArrayMap<>();
            this.b = arrayMap;
            this.e = new Matrix();
            this.i = null;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 0.0f;
            this.n = 255;
            this.a = new c(eVar.a, arrayMap);
            this.c = new Path(eVar.c);
            this.d = new Path(eVar.d);
            this.j = eVar.j;
            this.k = eVar.k;
            this.l = eVar.l;
            this.m = eVar.m;
            this.o = eVar.o;
            this.n = eVar.n;
            this.i = eVar.i;
            String str = eVar.i;
            if (str != null) {
                arrayMap.put(str, this);
            }
        }
    }

    public static class c {
        public final ArrayList<Object> a;
        public final Matrix b;
        public final Matrix c;
        public float d;
        public int e;
        public float f;
        public float g;
        public float h;
        public float i;
        public float j;
        public float k;
        public int[] l;
        public String m;

        public c(c cVar, ArrayMap<String, Object> arrayMap) {
            d aVar;
            this.a = new ArrayList<>();
            Matrix matrix = new Matrix();
            this.b = matrix;
            this.c = new Matrix();
            this.d = 0.0f;
            this.f = 0.0f;
            this.g = 0.0f;
            this.h = 1.0f;
            this.i = 1.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.m = null;
            this.d = cVar.d;
            this.f = cVar.f;
            this.g = cVar.g;
            this.h = cVar.h;
            this.i = cVar.i;
            this.j = cVar.j;
            this.k = cVar.k;
            this.l = cVar.l;
            String str = cVar.m;
            this.m = str;
            this.e = cVar.e;
            if (str != null) {
                arrayMap.put(str, this);
            }
            matrix.set(cVar.b);
            ArrayList<Object> arrayList = cVar.a;
            for (int i = 0; i < arrayList.size(); i++) {
                Object obj = arrayList.get(i);
                if (obj instanceof c) {
                    this.a.add(new c((c) obj, arrayMap));
                } else {
                    if (obj instanceof b) {
                        aVar = new b((b) obj);
                    } else {
                        if (!(obj instanceof a)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        aVar = new a((a) obj);
                    }
                    this.a.add(aVar);
                    String str2 = aVar.b;
                    if (str2 != null) {
                        arrayMap.put(str2, aVar);
                    }
                }
            }
        }

        public String c() {
            return this.m;
        }

        public void d(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayA = hbo.a(resources, theme, attributeSet, lc0.b);
            f(typedArrayA, xmlPullParser);
            typedArrayA.recycle();
        }

        public final void e() {
            this.b.reset();
            this.b.postTranslate(-this.f, -this.g);
            this.b.postScale(this.h, this.i);
            this.b.postRotate(this.d, 0.0f, 0.0f);
            this.b.postTranslate(this.j + this.f, this.k + this.g);
        }

        public final void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.l = null;
            this.d = vc0.c(typedArray, xmlPullParser, Key.ROTATION, 5, this.d);
            this.f = typedArray.getFloat(1, this.f);
            this.g = typedArray.getFloat(2, this.g);
            this.h = vc0.c(typedArray, xmlPullParser, "scaleX", 3, this.h);
            this.i = vc0.c(typedArray, xmlPullParser, "scaleY", 4, this.i);
            this.j = vc0.c(typedArray, xmlPullParser, "translateX", 6, this.j);
            this.k = vc0.c(typedArray, xmlPullParser, "translateY", 7, this.k);
            String string = typedArray.getString(0);
            if (string != null) {
                this.m = string;
            }
            e();
        }

        public c() {
            this.a = new ArrayList<>();
            this.b = new Matrix();
            this.c = new Matrix();
            this.d = 0.0f;
            this.f = 0.0f;
            this.g = 0.0f;
            this.h = 1.0f;
            this.i = 1.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.m = null;
        }
    }
}
