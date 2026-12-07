package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.oplus.aiunit.vision.ojo;

/* loaded from: classes7.dex */
public class wxn {
    public static /* synthetic */ void a(int i, qei qeiVar, ViewGroup viewGroup, Bitmap bitmap) {
        if (i == 9) {
            qeiVar.d((AppCompatActivity) xt7.h(viewGroup), bitmap, "90202", "6", "90203", "6");
        } else if (i == 12) {
            qeiVar.d((AppCompatActivity) xt7.h(viewGroup), bitmap, "90202", "7", "90203", "7");
        } else {
            qeiVar.c((AppCompatActivity) xt7.h(viewGroup), bitmap, null);
        }
    }

    public static void b(final qei qeiVar, final ViewGroup viewGroup, Bitmap bitmap, final int i) {
        new ojo.c(viewGroup).g(new sc5()).e(new a4c(bitmap)).h(new ojo.d() { // from class: com.oplus.aiunit.vision.vxn
            @Override // com.oplus.aiunit.vision.ojo.d
            public final void a(Bitmap bitmap2) {
                wxn.a(i, qeiVar, viewGroup, bitmap2);
            }
        }).f().e();
    }

    public static void c(ImageView imageView, String str) {
        xyg xygVar = new xyg();
        int i = com.heytap.health.base.R$drawable.lib_base_avatar_def;
        com.bumptech.glide.a.u(imageView).x(str).a(xygVar.d0(i).j(i).o0(true)).I0(imageView);
    }

    @SuppressLint({"DefaultLocale"})
    public static String d(int i) {
        int i2 = i / 1000;
        int i3 = i2 % 60;
        int i4 = (i2 / 60) % 60;
        int i5 = i2 / 3600;
        return i5 > 0 ? d3d.d(i5, i4, i3) : d3d.c(i4, i3);
    }
}
