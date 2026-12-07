package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.WatchFaceHomeActivity;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ac4;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.cc4;
import com.oplus.aiunit.vision.dc4;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.iop;
import com.oplus.aiunit.vision.jfh;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.nto;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.rlp;
import com.oplus.aiunit.vision.rr6;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.wdd;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class BaseEditV2Activity extends BaseEditActivity {
    public boolean A = false;
    public ConfigHolder y;
    public ac4 z;

    public class a implements bed<Integer> {
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;

        public a(String str, String str2) {
            this.i = str;
            this.j = str2;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(Integer num) {
            if (((BaseActivity) BaseEditV2Activity.this).mContext != null) {
                BaseEditV2Activity baseEditV2Activity = BaseEditV2Activity.this;
                baseEditV2Activity.Q4(1, ((BaseActivity) baseEditV2Activity).mContext.getString(R$string.watch_face_online_dial_syncing), num.intValue());
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            hnp.a("BaseEditV2Activity", "[onComplete] ...");
            cc4.d(this.i, this.j);
            ((rr6) BaseEditV2Activity.this.k).y(this.j);
            BaseEditV2Activity.this.rb(false);
            BaseEditV2Activity.this.i0(true, true);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            hnp.b("BaseEditV2Activity", th.getMessage());
            BaseEditV2Activity.this.rb(false);
            BaseEditV2Activity.this.i0(false, true);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(boolean z, boolean z2) {
        if (!z) {
            Q4(0, getString(R$string.watch_face_set_it_as_cur_watch_face), 0.0f);
            return;
        }
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (TextUtils.isEmpty(currentConnectId)) {
            hnp.g("BaseEditV2Activity", "onTransferResult currentConnectId == null");
        } else {
            WatchFaceHomeActivity.Pa(this, true, currentConnectId);
            finish();
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditActivity
    public void Ra() {
        if (!lo4.managerApi.isCurrentConnected()) {
            iin.e(this.mContext.getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
            return;
        }
        if (this.y != null) {
            int iC = this.s.C();
            String str = this.s.B().b;
            ac4 ac4VarKb = kb(str);
            this.z = ac4VarKb;
            if (ac4VarKb == null) {
                hnp.b("BaseEditV2Activity", "[onSetCurrentClick] no config creationEditBean and return.");
                return;
            }
            String strD = ac4VarKb.d();
            boolean zIsNewCreationInteractive = this.y.isNewCreationInteractive();
            BaseWatchFaceBean baseWatchFaceBeanB = nto.b(strD);
            boolean zEquals = baseWatchFaceBeanB != null ? TextUtils.equals(baseWatchFaceBeanB.getStyleUnique(), this.s.D()) : false;
            hnp.d("BaseEditV2Activity", "[onSetCurrentClick] isNewCreation " + zIsNewCreationInteractive + " isCurrentWfStyle " + zEquals);
            if (!zIsNewCreationInteractive || zEquals) {
                qb(strD, iC, str, zIsNewCreationInteractive);
            } else {
                pb(strD, iC, str);
            }
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public abstract ac4 kb(String str);

    public final /* synthetic */ void lb(String str, add addVar) throws Throwable {
        addVar.onNext(CreationDatabase.g().f().w(this.z.a(), str));
    }

    public final /* synthetic */ void mb() {
        t0();
    }

    public final /* synthetic */ void nb(String str, String str2, u51 u51Var, String str3, List list) throws Throwable {
        dc4 dc4Var = new dc4();
        dc4Var.b = str;
        dc4Var.a = str2;
        if (list != null && !list.contains(dc4Var) && list.size() >= u51Var.f().a().a()) {
            runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.u71
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.mb();
                }
            });
            rb(false);
            return;
        }
        Q4(1, this.mContext.getString(R$string.watch_face_online_dial_syncing), 0.0f);
        String strC = this.z.c();
        hnp.a("BaseEditV2Activity", "[onSetCurrentClick] ...wfResPath " + strC);
        rlp.l().C(this.z.b(), strC).subscribe(new a(str3, str));
    }

    public final /* synthetic */ void ob(boolean z, String str, String str2, int i, Boolean bool) throws Throwable {
        if (!z) {
            cc4.c(str, i);
            finish();
        } else {
            cc4.d(str, str2);
            ((rr6) this.k).y(str2);
            rb(false);
            i0(true, true);
        }
    }

    @SuppressLint({"AutoDispose"})
    public final void pb(final String str, int i, final String str2) {
        if (this.A) {
            iin.e(this.mContext.getString(R$string.watch_face_transferring_tip));
            return;
        }
        rb(true);
        final u51 u51VarG = onp.l().g();
        final String strI = u51VarG.i();
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.s71
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lb(strI, addVar);
            }
        }).D0(mqh.d()).h0(mqh.d()).d(new a04() { // from class: com.oplus.aiunit.vision.t71
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.nb(str2, strI, u51VarG, str, (List) obj);
            }
        });
    }

    public final void qb(final String str, final int i, final String str2, final boolean z) {
        ((wdd) iop.x(str, i, str2).m(jfh.c()).P0(kfh.a(this))).d(new a04() { // from class: com.oplus.aiunit.vision.r71
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.ob(z, str, str2, i, (Boolean) obj);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ra(Bundle bundle) {
        super.ra(bundle);
        this.y = onp.l().f();
    }

    public final void rb(boolean z) {
        this.A = z;
        boolean z2 = !z;
        Xa(z2);
        Va(z2);
    }
}
