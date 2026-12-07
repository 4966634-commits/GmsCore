package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.load.DecodeFormat;

/* loaded from: classes8.dex */
public class m3a {

    public interface a {
        xyg a(xyg xygVar);
    }

    public static boolean a(Context context) {
        if (context == null) {
            return false;
        }
        if (!(context instanceof Activity)) {
            return true;
        }
        Activity activity = (Activity) context;
        return (activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }

    public static void b(Context context, String str, int i, syg<Drawable> sygVar) {
        com.bumptech.glide.a.t(context).x(str).K0(sygVar).a(new xyg().f(ta6.c).q0(i)).U0();
    }

    public static void c(Context context, Object obj, int i, gtn<Bitmap> gtnVar, syg<Drawable> sygVar) {
        com.bumptech.glide.a.t(context).w(obj).K0(sygVar).a(new xyg().s0(gtnVar).f(ta6.d).q0(i).l(DecodeFormat.PREFER_RGB_565)).U0();
    }

    public static void d(Context context, String str, int i, syg<Drawable> sygVar) {
        com.bumptech.glide.a.t(context).x(str).K0(sygVar).a(new xyg().f(ta6.c).q0(i).l(DecodeFormat.PREFER_RGB_565)).U0();
    }

    public static void e(Context context, Object obj, ImageView imageView) {
        f(context, obj, imageView, null);
    }

    public static void f(Context context, Object obj, ImageView imageView, xyg xygVar) {
        if (!a(context)) {
            f2b.o("ImageShowUtil", "[show] context is invalid.");
        } else {
            if (imageView == null) {
                f2b.g("ImageShowUtil", "[show] iv is null");
                return;
            }
            if (xygVar == null) {
                xygVar = new xyg();
            }
            com.bumptech.glide.a.t(context).w(obj).a(xygVar).I0(imageView);
        }
    }

    public static void g(Context context, String str, ImageView imageView, xyg xygVar) {
        if (xygVar == null) {
            xygVar = new xyg();
        }
        aph.f(imageView, str, xygVar);
    }

    public static void h(Context context, Object obj, ImageView imageView) {
        j(context, obj, imageView, null);
    }

    public static void i(Context context, Object obj, ImageView imageView, xyg xygVar) {
        f(context, obj, imageView, xygVar.f(ta6.c));
    }

    public static void j(Context context, Object obj, ImageView imageView, a aVar) {
        xyg xygVarF = new xyg().k().f(ta6.c);
        if (aVar != null) {
            xygVarF = aVar.a(xygVarF);
        }
        f(context, obj, imageView, xygVarF);
    }
}
