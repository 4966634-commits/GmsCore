package com.oplus.aiunit.vision;

import androidx.appcompat.app.AppCompatActivity;
import com.oplus.aiunit.vision.zde;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class ode {

    public class a implements zde.f {
        public final /* synthetic */ zde.f a;
        public final /* synthetic */ String[] b;

        public a(zde.f fVar, String[] strArr) {
            this.a = fVar;
            this.b = strArr;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            f2b.o("PermissionCompatUtil", "hasPermissions permission " + Arrays.toString(this.b));
            this.a.a();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
            this.a.b();
        }
    }

    @Deprecated
    public static void a(AppCompatActivity appCompatActivity, int i, zde.f fVar, boolean z) {
        b(appCompatActivity, i, fVar, z, rj8.d);
    }

    public static void b(AppCompatActivity appCompatActivity, int i, zde.f fVar, boolean z, String... strArr) {
        new zde.d(appCompatActivity, i).o(strArr).k(z).n(new a(fVar, strArr)).t();
    }
}
