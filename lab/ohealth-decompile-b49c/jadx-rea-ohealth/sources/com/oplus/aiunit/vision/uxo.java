package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.heytap.health.watch.watchface.business.main.bean.WatchFaceBean;
import com.oplus.aiunit.vision.hyo;
import java.util.List;

/* loaded from: classes2.dex */
public class uxo extends pxo implements hyo.c {
    public String k;

    @Override // com.oplus.aiunit.vision.hyo.c
    public void a(final int i) {
        f2b.c("WatchFaceOverViewPresenter", "[onFailed] syncWatchFaceData onFailed errorCode = " + i);
        if (j() != null) {
            ((Activity) j()).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.sxo
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.v(i);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("currentMac");
        this.k = stringExtra;
        if (stringExtra != null) {
            f2b.c("WatchFaceOverViewPresenter", "[initArguments] --> setConnectWatchFaceMacAddress=" + this.k);
            hvo.b(this.k);
        }
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
    }

    @Override // com.oplus.aiunit.vision.hyo.c
    public void onStatus(final int i) {
        f2b.c("WatchFaceOverViewPresenter", "[onStatus] syncWatchFaceData onStatus status = " + i);
        if (j() != null) {
            ((Activity) j()).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.rxo
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.w(i);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.hyo.c
    public void onSuccess(List<WatchFaceBean> list) {
        f2b.c("WatchFaceOverViewPresenter", "[onSuccess] syncWatchFaceData  watchFaceBeans = " + list);
        if (j() != null) {
            j().L2(list);
        }
    }

    @Override // com.oplus.aiunit.vision.pxo
    public void q() {
        hyo.i().removeLoadStatusListener(this);
    }

    @Override // com.oplus.aiunit.vision.pxo
    public void r(WatchFaceBean watchFaceBean, eli<Boolean> eliVar) {
        byd.b().d(watchFaceBean, eliVar);
    }

    @Override // com.oplus.aiunit.vision.pxo
    public void s(boolean z) {
        f2b.o("WatchFaceOverViewPresenter", "syncWatchFaceData showDefaultLoading=" + z + " mOperateMacAddress=" + this.k + " connectWatchFaceMac=" + hvo.a());
        ip4 ip4Var = lo4.managerApi;
        String currentConnectId = ip4Var.getCurrentConnectId();
        StringBuilder sb = new StringBuilder();
        sb.append("[syncWatchFaceData] current connect device mac is ");
        sb.append(currentConnectId);
        hnp.a("WatchFaceOverViewPresenter", sb.toString());
        String str = this.k;
        if (str == null || ip4Var.isConnected(str)) {
            hyo.i().addLoadStatusListener(this);
            hyo.i().w();
        } else {
            h7l.a(2, 2);
            hnp.b("WatchFaceOverViewPresenter", "[syncWatchFaceData] --> current operate watch  is not connected");
            j().W();
        }
    }

    public final /* synthetic */ void v(int i) {
        if (j() == null) {
            return;
        }
        if (i == 1) {
            j().o();
            return;
        }
        if (i == 0) {
            j().j();
            return;
        }
        if (i == 2) {
            j().W();
            return;
        }
        if (i == 3) {
            j().c();
        } else if (i == 4) {
            j().r1();
        } else if (i == 5) {
            j().H2();
        }
    }

    public final /* synthetic */ void w(int i) {
        if (j() == null) {
            return;
        }
        if (i == 1) {
            j().l();
        } else if (i == 0) {
            j().h();
        }
    }
}
