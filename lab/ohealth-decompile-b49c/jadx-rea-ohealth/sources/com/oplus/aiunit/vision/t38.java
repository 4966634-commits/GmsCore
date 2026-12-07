package com.oplus.aiunit.vision;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public class t38 {
    public final AssetManager d;
    public final yoc<String> a = new yoc<>();
    public final Map<yoc<String>, Typeface> b = new HashMap();
    public final Map<String, Typeface> c = new HashMap();
    public String e = ".ttf";

    public t38(Drawable.Callback callback, @Nullable r38 r38Var) {
        if (callback instanceof View) {
            this.d = ((View) callback).getContext().getAssets();
        } else {
            t2b.c("LottieDrawable must be inside of a view for images to work.");
            this.d = null;
        }
    }

    public final Typeface a(p38 p38Var) {
        String strA = p38Var.a();
        Typeface typeface = this.c.get(strA);
        if (typeface != null) {
            return typeface;
        }
        p38Var.c();
        p38Var.b();
        if (p38Var.d() != null) {
            return p38Var.d();
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.d, "fonts/" + strA + this.e);
        this.c.put(strA, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    public Typeface b(p38 p38Var) {
        this.a.b(p38Var.a(), p38Var.c());
        Typeface typeface = this.b.get(this.a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceE = e(a(p38Var), p38Var.c());
        this.b.put(this.a, typefaceE);
        return typefaceE;
    }

    public void c(String str) {
        this.e = str;
    }

    public void d(@Nullable r38 r38Var) {
    }

    public final Typeface e(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
