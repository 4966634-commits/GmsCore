package com.oplus.aiunit.vision;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.oplus.aiunit.vision.zde;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class uhk {

    public class a implements zde.f {
        public final /* synthetic */ zde.f a;
        public final /* synthetic */ List b;
        public final /* synthetic */ AppCompatActivity c;

        /* renamed from: com.oplus.aiunit.vision.uhk$a$a, reason: collision with other inner class name */
        public class C0572a implements zde.f {
            public C0572a() {
            }

            @Override // com.oplus.aiunit.vision.zde.f
            public void a() {
                a.this.a.a();
            }

            @Override // com.oplus.aiunit.vision.zde.f
            public void b() {
                a.this.a.b();
            }
        }

        public a(zde.f fVar, List list, AppCompatActivity appCompatActivity) {
            this.a = fVar;
            this.b = list;
            this.c = appCompatActivity;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            if (this.b.isEmpty()) {
                this.a.a();
            } else {
                new zde.d(this.c, 5).o((String[]) this.b.toArray(new String[0])).n(new C0572a()).t();
            }
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
            this.a.b();
        }
    }

    public void a(AppCompatActivity appCompatActivity, View view, List<String> list, zde.f fVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (list.size() <= 1 || !"android.permission.ACCESS_BACKGROUND_LOCATION".equals(list.get(i))) {
                arrayList.add(list.get(i));
            } else {
                arrayList2.add(list.get(i));
            }
        }
        new zde.d(appCompatActivity, 5).o((String[]) arrayList.toArray(new String[0])).n(new a(fVar, arrayList2, appCompatActivity)).t();
    }
}
