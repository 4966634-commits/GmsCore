package com.oplus.aiunit.vision;

import androidx.appcompat.app.AppCompatActivity;
import com.oplus.aiunit.vision.zde;

/* loaded from: classes2.dex */
public class nde {

    public class a implements zde.f {
        public final /* synthetic */ zde.f a;
        public final /* synthetic */ String[] b;

        public a(zde.f fVar, String[] strArr) {
            this.a = fVar;
            this.b = strArr;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            hnp.d("PermissionCompatUtil", "hasPermissions permission " + this.b);
            this.a.a();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
            this.a.b();
        }
    }

    public static void a(AppCompatActivity appCompatActivity, zde.f fVar) {
        c(appCompatActivity, fVar, rj8.d);
    }

    public static void b(AppCompatActivity appCompatActivity, zde.f fVar) {
        c(appCompatActivity, fVar, rj8.a);
    }

    public static void c(AppCompatActivity appCompatActivity, zde.f fVar, String... strArr) {
        new zde.d(appCompatActivity, 6).o(strArr).n(new a(fVar, strArr)).t();
    }
}
