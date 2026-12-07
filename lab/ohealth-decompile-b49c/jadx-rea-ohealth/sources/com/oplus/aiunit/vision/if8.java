package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import java.io.File;

/* loaded from: classes8.dex */
public class if8 {
    public static void a(Context context, int i, ImageView imageView) {
        com.bumptech.glide.a.t(context).v(Integer.valueOf(i)).f(ta6.d).I0(imageView);
    }

    public static void b(Context context, String str, int i, ImageView imageView) {
        com.bumptech.glide.a.t(context).x(str).j(i).o0(true).f(ta6.b).I0(imageView);
    }

    public static void c(Context context, String str, ImageView imageView) {
        com.bumptech.glide.a.t(context).x(str).I0(imageView);
    }

    public static void d(Context context, String str, ImageView imageView, int i) {
        com.bumptech.glide.a.t(context).x(str).b0(i).f(ta6.d).I0(imageView);
    }

    public static void e(Context context, String str, int i, ImageView imageView) {
        com.bumptech.glide.a.t(context).x(str).d0(i).f(ta6.d).I0(imageView);
    }

    public static void f(Context context, String str, int i, vji<Bitmap> vjiVar) {
        com.bumptech.glide.a.t(context).e().d0(i).j(i).Q0(str).g().f(i1f.c() ? ta6.d : ta6.c).F0(vjiVar);
    }

    public static void g(Context context, String str, ImageView imageView) {
        com.bumptech.glide.a.t(context).x(str).f(ta6.d).I0(imageView);
    }

    public static void h(Context context, String str, vji<Bitmap> vjiVar) {
        com.bumptech.glide.a.t(context).e().Q0(str).F0(vjiVar);
    }

    public static void i(Context context, String str, int i, int i2, int i3, ImageView imageView) {
        com.bumptech.glide.a.t(context).x(str).d0(i).c0(i2, i3).c().f(ta6.d).I0(imageView);
    }

    public static gcd j(File file) {
        return new gcd(file.lastModified() + ":" + file.length());
    }
}
