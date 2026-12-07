package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import androidx.collection.LruCache;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: classes9.dex */
public final class lh2 {
    public static final boolean c = false;
    public static final PorterDuff.Mode d = PorterDuff.Mode.SRC_IN;
    public static final WeakHashMap<Context, lh2> e = new WeakHashMap<>();
    public static final a f = new a(6);
    public final WeakReference<Context> a;
    public SparseArray<ColorStateList> b;

    public static class a extends LruCache<Integer, PorterDuffColorFilter> {
        public a(int i) {
            super(i);
        }
    }

    public lh2(Context context) {
        this.a = new WeakReference<>(context);
    }

    public static lh2 a(Context context) {
        WeakHashMap<Context, lh2> weakHashMap = e;
        lh2 lh2Var = weakHashMap.get(context);
        if (lh2Var != null) {
            return lh2Var;
        }
        lh2 lh2Var2 = new lh2(context);
        weakHashMap.put(context, lh2Var2);
        return lh2Var2;
    }

    public Drawable b(int i) {
        return c(i, false);
    }

    public Drawable c(int i, boolean z) {
        Context context = this.a.get();
        if (context == null) {
            return null;
        }
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (drawable != null) {
            drawable = drawable.mutate();
            ColorStateList colorStateListD = d(i);
            if (colorStateListD != null) {
                Drawable drawableWrap = DrawableCompat.wrap(drawable);
                DrawableCompat.setTintList(drawableWrap, colorStateListD);
                PorterDuff.Mode modeE = e(i);
                if (modeE != null) {
                    DrawableCompat.setTintMode(drawableWrap, modeE);
                }
                return drawableWrap;
            }
            if (!f(i, drawable) && z) {
                return null;
            }
        }
        return drawable;
    }

    public final ColorStateList d(int i) {
        if (this.a.get() == null) {
            return null;
        }
        SparseArray<ColorStateList> sparseArray = this.b;
        ColorStateList colorStateList = sparseArray != null ? sparseArray.get(i) : null;
        if (colorStateList == null) {
            return colorStateList;
        }
        if (this.b == null) {
            this.b = new SparseArray<>();
        }
        this.b.append(i, colorStateList);
        return colorStateList;
    }

    public final PorterDuff.Mode e(int i) {
        return null;
    }

    public final boolean f(int i, Drawable drawable) {
        this.a.get();
        return false;
    }
}
