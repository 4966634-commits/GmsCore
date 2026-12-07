package com.oplus.aiunit.vision;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class s38 {
    public final AssetManager d;
    public final xoc<String> a = new xoc<>();
    public final Map<xoc<String>, Typeface> b = new HashMap();
    public final Map<String, Typeface> c = new HashMap();
    public String e = ".ttf";

    public s38(Drawable.Callback callback, @Nullable q38 q38Var) {
        if (callback instanceof View) {
            this.d = ((View) callback).getContext().getAssets();
        } else {
            p2b.c("EffectiveAnimationDrawable must be inside of a view for images to work.");
            this.d = null;
        }
    }

    public final Typeface a(o38 o38Var) {
        String strA = o38Var.a();
        Typeface typeface = this.c.get(strA);
        if (typeface != null) {
            return typeface;
        }
        o38Var.c();
        o38Var.b();
        if (o38Var.d() != null) {
            return o38Var.d();
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.d, "fonts/" + strA + this.e);
        this.c.put(strA, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    public Typeface b(o38 o38Var) {
        this.a.b(o38Var.a(), o38Var.c());
        Typeface typeface = this.b.get(this.a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceE = e(a(o38Var), o38Var.c());
        this.b.put(this.a, typefaceE);
        return typefaceE;
    }

    public void c(String str) {
        this.e = str;
    }

    public void d(@Nullable q38 q38Var) {
    }

    public final Typeface e(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
