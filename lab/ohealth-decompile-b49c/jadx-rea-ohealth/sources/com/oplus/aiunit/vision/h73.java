package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.health.band.cities.CityBean;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class h73 implements bd1 {
    public Context i;
    public g73 j = null;
    public f73 k;
    public ArrayList<CityBean> l;

    public class a implements bed<ArrayList<CityBean>> {
        public final /* synthetic */ String i;

        public a(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(ArrayList<CityBean> arrayList) {
            h73.this.k.u8(this.i, arrayList);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            h73.this.k.u8(this.i, null);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class b implements odd<ArrayList<CityBean>> {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // com.oplus.aiunit.vision.odd
        public void a(add<ArrayList<CityBean>> addVar) throws Exception {
            h73 h73Var = h73.this;
            if (h73Var.j == null) {
                h73Var.j = new g73();
            }
            ArrayList<CityBean> arrayListA = h73.this.j.a(this.a);
            if (arrayListA == null) {
                addVar.onError(new Throwable("data is null"));
            } else {
                addVar.onNext(arrayListA);
            }
        }
    }

    public class c implements bed<ArrayList<CityBean>> {
        public final /* synthetic */ String i;

        public c(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(ArrayList<CityBean> arrayList) {
            if (!TextUtils.isEmpty(this.i)) {
                h73.this.k.p(arrayList);
                return;
            }
            h73.this.l = arrayList;
            h73 h73Var = h73.this;
            h73Var.k.p(h73Var.l);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            f2b.o("citiespresenter", "onError: " + th.toString());
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class d implements odd<ArrayList<CityBean>> {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // com.oplus.aiunit.vision.odd
        public void a(add<ArrayList<CityBean>> addVar) throws Exception {
            h73 h73Var = h73.this;
            if (h73Var.j == null) {
                h73Var.j = new g73();
            }
            ArrayList<CityBean> arrayListA = h73.this.j.a(this.a);
            if (arrayListA == null) {
                addVar.onError(new Throwable("data is null"));
            } else {
                addVar.onNext(arrayListA);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h73(f73 f73Var) {
        this.i = (Context) f73Var;
        this.k = f73Var;
    }

    public void O(String str) {
        if (this.l == null || !TextUtils.isEmpty(str)) {
            ocd.q(new d(str)).h0(oc0.b()).D0(mqh.d()).subscribe(new c(str));
        } else {
            this.k.p(this.l);
        }
    }

    public void Z(String str) {
        ocd.q(new b(str)).h0(oc0.b()).D0(mqh.d()).subscribe(new a(str));
    }
}
