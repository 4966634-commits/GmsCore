package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class ks6 extends fs6 implements aw4 {
    public Proto.DeviceInfo m;
    public List<BaseWatchFaceBean> n = new ArrayList();
    public List<BaseWatchFaceBean> o = new ArrayList();
    public List<BaseWatchFaceBean> p = new ArrayList();
    public ConfigHolder q;

    private void G(int i) {
        j().H9(i != 0);
    }

    public void A() {
        if (this.n.size() == 0) {
            G(this.n.size());
            return;
        }
        List<BaseWatchFaceBean> listI = onp.l().i();
        Iterator<BaseWatchFaceBean> it = this.n.iterator();
        while (it.hasNext()) {
            BaseWatchFaceBean next = it.next();
            if (!listI.contains(next)) {
                hnp.a("EditWatchFace2Presenter", "[compareAndClearList] remove " + next);
                it.remove();
            }
        }
        if (this.n.size() == listI.size()) {
            Iterator<BaseWatchFaceBean> it2 = this.n.iterator();
            while (it2.hasNext()) {
                if (it2.next().isCurrent()) {
                    it2.remove();
                }
            }
        }
        for (BaseWatchFaceBean baseWatchFaceBean : listI) {
            baseWatchFaceBean.setSelected(this.n.contains(baseWatchFaceBean));
        }
        G(this.n.size());
    }

    public final /* synthetic */ void B(Boolean bool) throws Throwable {
        hnp.d("EditWatchFace2Presenter", "[delWatchFaces] --> delete success");
        int i = 0;
        while (true) {
            if (i >= this.o.size()) {
                i = 0;
                break;
            } else {
                if (this.o.get(i).isCurrent()) {
                    hnp.d("EditWatchFace2Presenter", "[delWatchFaces] --> originPosition=" + i);
                    break;
                }
                i++;
            }
        }
        if (this.o.get(i).isSelected()) {
            hnp.a("EditWatchFace2Presenter", "[delWatchFaces] --> originPosition selected, need to reset");
            int i2 = i + 1;
            while (true) {
                if (i2 >= this.o.size()) {
                    int i3 = i - 1;
                    while (true) {
                        if (i3 < 0) {
                            break;
                        }
                        BaseWatchFaceBean baseWatchFaceBean = this.o.get(i3);
                        if (!baseWatchFaceBean.isSelected()) {
                            baseWatchFaceBean.setCurrent(true);
                            hnp.d("EditWatchFace2Presenter", "[delWatchFaces] --> reset current pos=" + i3);
                            break;
                        }
                        i3--;
                    }
                } else {
                    BaseWatchFaceBean baseWatchFaceBean2 = this.o.get(i2);
                    if (!baseWatchFaceBean2.isSelected()) {
                        baseWatchFaceBean2.setCurrent(true);
                        hnp.d("EditWatchFace2Presenter", "[delWatchFaces] --> reset current pos=" + i2);
                        break;
                    }
                    i2++;
                }
            }
        }
        Iterator<BaseWatchFaceBean> it = this.o.iterator();
        while (it.hasNext()) {
            BaseWatchFaceBean next = it.next();
            if (next.isSelected()) {
                BaseWatchFaceBean baseWatchFaceBeanB = nto.b(next.getWfUnique());
                baseWatchFaceBeanB.setUniversal(false);
                baseWatchFaceBeanB.setCurrent(false);
                it.remove();
                this.p.add(0, baseWatchFaceBeanB);
            }
        }
        int size = this.p.size();
        int maxHistoryCount = this.q.getMaxHistoryCount();
        if (size > maxHistoryCount) {
            while (size > maxHistoryCount) {
                this.p.remove(size - 1);
                size--;
            }
        }
        H(this.o);
        this.n.clear();
        G(this.n.size());
        h7l.a(-1, 4);
        cxe.e().h();
    }

    public final /* synthetic */ void C(List list, Boolean bool) throws Throwable {
        H(list);
        h7l.a(-1, 4);
        cxe.e().h();
    }

    public final /* synthetic */ void D(gs6 gs6Var) {
        gs6Var.updateData(this.o);
    }

    @NotNull
    public final void E(boolean z) {
        this.o.clear();
        this.p.clear();
        for (BaseWatchFaceBean baseWatchFaceBean : onp.l().i()) {
            if (baseWatchFaceBean.isUniversal()) {
                if (z) {
                    baseWatchFaceBean.setSelected(false);
                }
                this.o.add(baseWatchFaceBean);
            } else {
                this.p.add(baseWatchFaceBean);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void F() {
        final gs6 gs6VarJ = j();
        if (gs6VarJ != 0) {
            ((Activity) gs6VarJ).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.hs6
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.D(gs6VarJ);
                }
            });
        }
    }

    public final void H(List<BaseWatchFaceBean> list) {
        List<BaseWatchFaceBean> listI = onp.l().i();
        listI.clear();
        listI.addAll(list);
        listI.addAll(this.p);
    }

    @Override // com.oplus.aiunit.vision.aw4
    public String getDeviceMac() {
        return this.m.getDeviceMac();
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void h() {
        super.h();
        onp.l().r(this);
    }

    @Override // com.oplus.aiunit.vision.e61, com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        this.m = onp.l().h();
        this.q = onp.l().f();
        E(true);
        onp.l().o(this);
        if (j() != null) {
            j().updateData(this.o);
        }
    }

    @Override // com.oplus.aiunit.vision.fs6
    public void t() {
        if (this.n.isEmpty()) {
            return;
        }
        pkp pkpVarA = tkp.a(lo4.managerApi.getCurrentConnectId());
        if (!pkpVarA.isConnected()) {
            hnp.g("EditWatchFace2Presenter", "delWatchFaces is not Connected");
            iin.e(jf8.a().getString(pkpVarA.b2()));
            return;
        }
        u51 u51VarJ = onp.l().j(this.m);
        if (u51VarJ == null || !(u51VarJ.j() instanceof y4p)) {
            ((wdd) iop.v(this.n).m(jfh.c()).P0(kfh.a((AppCompatActivity) i()))).d(new a04() { // from class: com.oplus.aiunit.vision.js6
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.B((Boolean) obj);
                }
            });
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseWatchFaceBean baseWatchFaceBean : this.n) {
            if (baseWatchFaceBean.getCompanionWatchFace() instanceof FavoriteWatchFace) {
                arrayList.add((FavoriteWatchFace) baseWatchFaceBean.getCompanionWatchFace());
            }
        }
        ((y4p) u51VarJ.j()).c(arrayList);
    }

    @Override // com.oplus.aiunit.vision.fs6
    public int u() {
        return this.n.size();
    }

    @Override // com.oplus.aiunit.vision.fs6
    public void v(int i, boolean z) {
        if (i > this.o.size() - 1) {
            hnp.g("EditWatchFace2Presenter", "[onCheckBoxClick] position overload list size and return");
            return;
        }
        BaseWatchFaceBean baseWatchFaceBean = this.o.get(i);
        baseWatchFaceBean.setSelected(z);
        if (!z) {
            this.n.remove(baseWatchFaceBean);
        } else {
            if (this.n.size() + 1 == this.o.size()) {
                baseWatchFaceBean.setSelected(false);
                F();
                iin.e(i().getString(com.heytap.health.watch.watchface.R$string.watch_face_edit_delete_max_tips));
                return;
            }
            this.n.add(baseWatchFaceBean);
        }
        G(this.n.size());
    }

    @Override // com.oplus.aiunit.vision.aw4
    public void v7(rh1 rh1Var) {
        int iB = rh1Var.b();
        rh1Var.a();
        hnp.d("EditWatchFace2Presenter", "[onDataChanged] --> need update, status = " + iB);
        if (iB == -1) {
            A();
            E(false);
            F();
        }
    }

    @Override // com.oplus.aiunit.vision.fs6
    public void w(final List<BaseWatchFaceBean> list) {
        pkp pkpVarA = tkp.a(lo4.managerApi.getCurrentConnectId());
        if (!pkpVarA.isConnected()) {
            hnp.g("EditWatchFace2Presenter", "sortWatchFaces is not Connected");
            iin.e(jf8.a().getString(pkpVarA.b2()));
            return;
        }
        u51 u51VarJ = onp.l().j(this.m);
        if (u51VarJ == null || !(u51VarJ.j() instanceof y4p)) {
            ((wdd) iop.A(list).m(jfh.c()).P0(kfh.a((AppCompatActivity) i()))).d(new a04() { // from class: com.oplus.aiunit.vision.is6
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.C(list, (Boolean) obj);
                }
            });
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseWatchFaceBean baseWatchFaceBean : list) {
            if (baseWatchFaceBean.getCompanionWatchFace() instanceof FavoriteWatchFace) {
                arrayList.add((FavoriteWatchFace) baseWatchFaceBean.getCompanionWatchFace());
            }
        }
        ((y4p) u51VarJ.j()).e(arrayList);
    }
}
