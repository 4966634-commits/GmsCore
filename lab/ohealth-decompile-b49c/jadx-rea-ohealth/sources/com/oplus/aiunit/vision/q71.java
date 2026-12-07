package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class q71 extends rr6 {
    public int k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o = -1;
    public String p = "";
    public String q;

    public class a implements eli<List<ec4>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<ec4> list) {
            sr6 sr6Var = (sr6) q71.this.j();
            if (sr6Var == null) {
                hnp.b("BaseEditPresenter", "[prepareRecords] --> error,view is null");
            } else if (list != null && list.size() > 0) {
                sr6Var.X(list);
            } else {
                sr6Var.X(new ArrayList());
                hnp.b("BaseEditPresenter", "[prepareRecords] --> error,view or records is null");
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            hnp.b("BaseEditPresenter", "[onError] --> error=" + th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public final /* synthetic */ void B(vki vkiVar) throws Throwable {
        List<dc4> listW = CreationDatabase.g().f().w(this.k, onp.l().h().getDeviceMac());
        if (!listW.isEmpty()) {
            boolean zV = v();
            hnp.a("BaseEditPresenter", "prepareRecords onGetRecords " + listW + " isByStyleUnique " + zV);
            if (zV) {
                BaseWatchFaceBean baseWatchFaceBeanB = nto.b(this.q);
                if (baseWatchFaceBeanB != null) {
                    int i = 0;
                    while (true) {
                        if (i >= listW.size()) {
                            listW.get(0).f = true;
                            break;
                        }
                        if (TextUtils.equals(baseWatchFaceBeanB.getStyleUnique(), listW.get(i).b)) {
                            listW.get(i).f = true;
                            break;
                        }
                        i++;
                    }
                } else {
                    hnp.g("BaseEditPresenter", "[prepareRecords] styleUnique not find wfBean ");
                    listW.get(0).f = true;
                }
            } else {
                int i2 = this.o;
                if (i2 < 0 || i2 >= listW.size()) {
                    listW.get(0).f = true;
                    hnp.b("BaseEditPresenter", "[prepareRecords] --> with wrong styleIndex");
                } else {
                    listW.get(this.o).f = true;
                }
            }
        }
        hnp.a("BaseEditPresenter", "prepareRecords after onGetRecords " + listW);
        vkiVar.onSuccess(ec4.b(listW));
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        if (intent != null) {
            this.k = intent.getIntExtra("tag_type", 0);
            this.l = intent.getBooleanExtra("tag_add_new", false);
            this.n = intent.getBooleanExtra("tag_jump", true);
        }
        List<BaseWatchFaceBean> listI = onp.l().i();
        this.q = bc4.d(this.k);
        Iterator<BaseWatchFaceBean> it = listI.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BaseWatchFaceBean next = it.next();
            if (TextUtils.equals(next.getWfUnique(), this.q)) {
                this.m = next.isCurrent();
                this.o = next.getCurrentStyleIndex();
                this.p = next.getStyleUnique();
                break;
            }
        }
        if (this.o == -1 && this.k == 1 && !this.l) {
            this.o = 0;
        }
        if (this.k == 0) {
            hnp.b("BaseEditPresenter", "[confirmCreationType] --> error, type=0");
        }
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        w();
    }

    @Override // com.oplus.aiunit.vision.rr6
    public boolean q() {
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.rr6
    public int r() {
        return this.o;
    }

    @Override // com.oplus.aiunit.vision.rr6
    public String s() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.rr6
    public String t() {
        return this.q;
    }

    @Override // com.oplus.aiunit.vision.rr6
    public boolean u() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.rr6
    public boolean v() {
        return onp.l().f().isNewCreationInteractive();
    }

    @Override // com.oplus.aiunit.vision.rr6
    public void w() {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.p71
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.B(vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(new a());
    }

    @Override // com.oplus.aiunit.vision.rr6
    public void x(int i) {
        this.o = i;
    }

    @Override // com.oplus.aiunit.vision.rr6
    public void y(String str) {
        this.p = str;
    }
}
