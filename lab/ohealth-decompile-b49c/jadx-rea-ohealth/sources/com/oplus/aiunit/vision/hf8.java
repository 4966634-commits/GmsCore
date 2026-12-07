package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;

/* loaded from: classes2.dex */
public class hf8 {
    public static void a(Context context, String str, int i, ImageView imageView) {
        com.bumptech.glide.a.t(context).x(str).j(i).o0(true).f(ta6.b).I0(imageView);
    }

    public static void b(Context context, String str, ImageView imageView) {
        com.bumptech.glide.a.t(context).x(str).I0(imageView);
    }

    public static void c(Context context, Fragment fragment, String str, ImageView imageView, int i) {
        tyg tygVarT = context != null ? com.bumptech.glide.a.t(context) : fragment != null ? com.bumptech.glide.a.v(fragment) : null;
        if (tygVarT == null) {
            return;
        }
        tygVarT.x(str).d0(i).f(ta6.d).I0(imageView);
    }

    public static void d(Context context, String str, int i, ImageView imageView) {
        com.bumptech.glide.a.t(context).x(str).d0(i).f(ta6.d).I0(imageView);
    }

    public static void e(Context context, String str, vji<Bitmap> vjiVar) {
        com.bumptech.glide.a.t(context).e().Q0(str).F0(vjiVar);
    }
}
