package com.oplus.aiunit.vision;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.heytap.health.watch0.watchface.business.main.bean.WatchFaceGroupBean;
import com.oplus.aiunit.vision.eq7;
import java.util.List;

/* loaded from: classes2.dex */
public class nq7 extends vp7 {
    public eq7 c;
    public eq7.b d = new a();

    public class a implements eq7.b {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.eq7.b
        public void a(List<WatchFaceGroupBean> list, boolean z, int i) {
            if (nq7.this.i() != null) {
                ((wp7) nq7.this.i()).N2(list, z, i);
            }
        }

        @Override // com.oplus.aiunit.vision.eq7.b
        public void j() {
            hnp.g("FindPresenter", "onFailedServer");
            if (nq7.this.i() != null) {
                ((wp7) nq7.this.i()).j();
            }
        }

        @Override // com.oplus.aiunit.vision.eq7.b
        public void o() {
            hnp.g("FindPresenter", "onFailedNetwork");
            if (nq7.this.i() != null) {
                ((wp7) nq7.this.i()).o();
            }
        }
    }

    public nq7(eq7 eq7Var) {
        this.c = eq7Var;
    }

    public final /* synthetic */ void B(Boolean bool) throws Throwable {
        wp7 wp7VarI = i();
        if (wp7VarI != null) {
            Dialog dialogY0 = wp7VarI.y0();
            if (dialogY0 != null && dialogY0.isShowing()) {
                dialogY0.dismiss();
            }
            wp7VarI.W7();
        }
    }

    public final void C() {
        ocd.d0(Boolean.TRUE).D0(mqh.d()).h0(oc0.b()).d(new a04() { // from class: com.oplus.aiunit.vision.mq7
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.B((Boolean) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void j(Intent intent) {
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void k(Bundle bundle) {
    }

    @Override // com.oplus.aiunit.vision.vp7
    public void p() {
        this.c.f(this.d);
    }

    @Override // com.oplus.aiunit.vision.vp7
    public void q() {
        Context contextH = h();
        if (contextH == null) {
            return;
        }
        this.c.j(contextH);
    }

    @Override // com.oplus.aiunit.vision.vp7
    public void r() {
        hnp.a("FindPresenter", "getNewWatchFaceData");
        Context contextH = h();
        if (contextH == null) {
            return;
        }
        i().u3();
        this.c.k(contextH);
    }

    @Override // com.oplus.aiunit.vision.vp7
    public void s() {
        C();
        r();
    }

    @Override // com.oplus.aiunit.vision.vp7
    public void t() {
        this.c.p(this.d);
    }
}
