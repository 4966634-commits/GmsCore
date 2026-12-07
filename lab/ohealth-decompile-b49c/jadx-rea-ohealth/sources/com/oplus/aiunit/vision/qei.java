package com.oplus.aiunit.vision;

import android.content.Intent;
import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import com.oplus.aiunit.vision.jdi;

/* loaded from: classes8.dex */
public class qei {
    public jdi a;

    public void a(int i, int i2, Intent intent) {
        jdi jdiVar = this.a;
        if (jdiVar != null) {
            jdiVar.q(i, i2, intent);
        }
    }

    public void b() {
        jdi jdiVar = this.a;
        if (jdiVar != null) {
            jdiVar.r();
        }
    }

    public void c(AppCompatActivity appCompatActivity, Bitmap bitmap, String str) {
        f2b.c("SharePresenter", "SharePresenter shareBitmap 3");
        jdi.c cVar = new jdi.c(appCompatActivity);
        cVar.l("image/*");
        cVar.j(bitmap);
        jdi jdiVarI = cVar.i();
        this.a = jdiVarI;
        jdiVarI.w(str);
    }

    public void d(AppCompatActivity appCompatActivity, Bitmap bitmap, String str, String str2, String str3, String str4) {
        f2b.c("SharePresenter", "SharePresenter shareBitmap");
        jdi.c cVar = new jdi.c(appCompatActivity);
        cVar.l("image/*");
        cVar.j(bitmap);
        jdi jdiVarI = cVar.i();
        this.a = jdiVarI;
        jdiVarI.x(str, str2, str3, str4);
    }

    public void e(AppCompatActivity appCompatActivity, Bitmap bitmap, String str, String str2, String str3, String str4, String str5) {
        f2b.c("SharePresenter", "SharePresenter shareBitmap 2");
        jdi.c cVar = new jdi.c(appCompatActivity);
        cVar.l("image/*");
        cVar.j(bitmap);
        jdi jdiVarI = cVar.i();
        this.a = jdiVarI;
        jdiVarI.y(str, str2, str3, str4, str5);
    }
}
