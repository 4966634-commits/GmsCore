package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class a61 extends hj5 {
    public int k;
    public String l;
    public int m;
    public String n;
    public boolean o;

    public class a implements eli<List<ec4>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<ec4> list) {
            ij5 ij5Var = (ij5) a61.this.j();
            if (ij5Var == null) {
                hnp.b("DeletePresenter", "[prepareRecords] --> error,view is null");
            } else if (list != null && list.size() > 0) {
                ij5Var.X(list);
            } else {
                ij5Var.X(new ArrayList());
                hnp.b("DeletePresenter", "[prepareRecords] --> error,view or records is null");
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            hnp.b("DeletePresenter", "[onError] --> error=" + th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class b implements eli<Boolean> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            ij5 ij5Var = (ij5) a61.this.j();
            if (ij5Var == null || !bool.booleanValue()) {
                hnp.b("DeletePresenter", "[prepareRecords] --> error,view or records is null");
            } else {
                ij5Var.A();
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            hnp.b("DeletePresenter", "[onError] --> error=" + th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public static /* synthetic */ void x(int i, vki vkiVar) {
        List<dc4> listW = CreationDatabase.g().f().w(i, onp.l().h().getDeviceMac());
        hnp.a("DeletePresenter", "[prepareRecords] --> records " + listW);
        vkiVar.onSuccess(ec4.b(listW));
    }

    public abstract void B(List<ec4> list);

    public abstract boolean C(String str);

    public final /* synthetic */ void D(List list, vki vkiVar) throws Throwable {
        B(list);
        List<dc4> listA = ec4.a(list);
        hnp.a("DeletePresenter", "[delete] -->records " + listA);
        for (dc4 dc4Var : listA) {
            if (C(dc4Var.b)) {
                dc4Var.j = true;
                CreationDatabase.g().f().m(dc4Var);
            } else {
                CreationDatabase.g().f().p(dc4Var);
            }
        }
        vkiVar.onSuccess(Boolean.TRUE);
    }

    public void E(List<String> list, String str) {
        iop.s(str, list).m(jfh.c()).d(new a04() { // from class: com.oplus.aiunit.vision.z51
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.a("DeletePresenter", "sendDeleteMessage success");
            }
        });
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        if (intent != null) {
            this.k = oea.e(intent, "tag_type", 0);
            this.m = oea.e(intent, "tag_style_index", 0);
            this.n = oea.h(intent, "tag_style_unique");
            hnp.a("DeletePresenter", "[confirmCreationType] --> mPreStyleIndex " + this.m + " mPreStyleUnique " + this.n);
            this.l = oea.h(intent, "tag_name");
        }
        if (this.k == 0) {
            hnp.b("DeletePresenter", "[confirmCreationType] --> error, type=0");
        }
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        ij5 ij5VarJ = j();
        if (ij5VarJ != null) {
            String str = this.l;
            if (str == null) {
                str = "";
            }
            ij5VarJ.P(str);
        }
        u(this.k);
        this.o = onp.l().g().e().isNewCreationInteractive();
    }

    @Override // com.oplus.aiunit.vision.hj5
    public void q(final List<ec4> list) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.y51
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.D(list, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(new b());
    }

    @Override // com.oplus.aiunit.vision.hj5
    public int r() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.hj5
    public int s() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.hj5
    public String t() {
        return this.n;
    }

    @Override // com.oplus.aiunit.vision.hj5
    public void u(final int i) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.x51
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) {
                a61.x(i, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(new a());
    }

    @Override // com.oplus.aiunit.vision.hj5
    public void v(int i) {
        this.m = i;
    }
}
