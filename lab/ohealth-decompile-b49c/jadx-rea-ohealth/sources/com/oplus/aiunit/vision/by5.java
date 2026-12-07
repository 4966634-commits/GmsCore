package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class by5 extends gb1 {
    public final gb1 a = g();
    public final cy5 b;

    public by5(cy5 cy5Var) {
        this.b = cy5Var;
    }

    @Override // com.oplus.aiunit.vision.gb1
    public void a(Context context, cy5 cy5Var) {
        this.a.a(context, cy5Var);
    }

    @Override // com.oplus.aiunit.vision.gb1
    public void b(Context context, cy5 cy5Var) {
        fvo.c(cy5Var.c());
        this.a.b(context, cy5Var);
    }

    @Override // com.oplus.aiunit.vision.gb1
    public void c(AppCompatActivity appCompatActivity, cy5 cy5Var) {
        this.a.c(appCompatActivity, cy5Var);
    }

    public final gb1 g() {
        cy5 cy5Var = this.b;
        if (cy5Var == null || cy5Var.c() == null) {
            hnp.a("DeviceSkipPageProxy", "[getSkipPageModel] mDeviceSkipWfInfo == null ");
            return null;
        }
        String strC = this.b.c();
        if (((Boolean) ur5.d(strC).a(new Function1() { // from class: com.oplus.aiunit.vision.yx5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).F7());
            }
        })).booleanValue()) {
            return new b21();
        }
        if (((Boolean) ur5.d(strC).a(new Function1() { // from class: com.oplus.aiunit.vision.zx5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).R7());
            }
        })).booleanValue() || ((Boolean) ur5.d(strC).a(new Function1() { // from class: com.oplus.aiunit.vision.ay5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).J7());
            }
        })).booleanValue()) {
            return new bhd();
        }
        if (tkp.a(strC).m1()) {
            return new vwn();
        }
        return null;
    }

    public void h(AppCompatActivity appCompatActivity, int i) {
        cy5 cy5Var = this.b;
        if (cy5Var == null || cy5Var.c() == null) {
            hnp.g("DeviceSkipPageProxy", "[skipPage] mDeviceSkipWfInfo == null ");
            return;
        }
        if (this.a == null) {
            hnp.g("DeviceSkipPageProxy", "[skipPage] mBaseSkipPage == null,and return. ");
            return;
        }
        if (i == 0) {
            b(appCompatActivity, this.b);
            return;
        }
        if (i == 1) {
            a(appCompatActivity, this.b);
            return;
        }
        if (i == 2) {
            c(appCompatActivity, this.b);
            return;
        }
        hnp.a("DeviceSkipPageProxy", "[skipWfPage] no support pageType = " + i);
    }
}
