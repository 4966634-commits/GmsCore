package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.gp9;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public abstract class wg1<V extends gp9> extends e61<V> {
    public aw4 n;
    public String p;
    public u51 q;
    public ExecutorService t;
    public boolean m = false;
    public long o = 0;
    public boolean r = false;
    public boolean s = false;

    public class a implements aw4 {
        public final /* synthetic */ Bundle i;

        public a(Bundle bundle) {
            this.i = bundle;
        }

        @Override // com.oplus.aiunit.vision.aw4
        public String getDeviceMac() {
            return wg1.this.p;
        }

        @Override // com.oplus.aiunit.vision.aw4
        public void v7(rh1 rh1Var) {
            int iB = rh1Var.b();
            int iA = rh1Var.a();
            long jCurrentTimeMillis = System.currentTimeMillis() - wg1.this.o;
            hnp.a(wg1.this.k, "status: " + iB + "commandId" + iA + " syncTime " + jCurrentTimeMillis);
            if (wg1.this.s) {
                wg1.this.s = false;
                wg1.this.M(this.i, iB);
            }
        }
    }

    private void B() {
        Context contextI = i();
        if (contextI != null) {
            ((AppCompatActivity) contextI).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ug1
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.G();
                }
            });
        }
    }

    public abstract void C(Bundle bundle);

    public void D(Bundle bundle) {
    }

    public final boolean E() {
        Proto.DeviceInfo deviceInfo = this.l;
        if (deviceInfo == null) {
            return true;
        }
        this.p = deviceInfo.getDeviceMac();
        return onp.l().k(this.p) == null;
    }

    public boolean F() {
        return this.m;
    }

    public final /* synthetic */ void G() {
        V vJ = j();
        if (vJ != null) {
            vJ.h();
        }
    }

    public final /* synthetic */ void H(int i) {
        V vJ = j();
        if (vJ != null) {
            if (i == 1) {
                vJ.b3();
                return;
            }
            if (i == 3) {
                vJ.c();
                return;
            }
            if (i == 2) {
                vJ.X0();
            } else if (i == 4) {
                vJ.f1();
            } else if (i == 0) {
                vJ.w2();
            }
        }
    }

    public final /* synthetic */ void I(int i, Bundle bundle) {
        hnp.d(this.k, "[onStatusChanged] start load page.status " + i);
        if (i == -1) {
            B();
            N(bundle);
            if (this.n != null) {
                onp.l().r(this.n);
            }
            this.m = true;
            return;
        }
        if (i != 6) {
            L(i);
            if (this.n != null) {
                onp.l().r(this.n);
            }
        }
    }

    public final /* synthetic */ void J(Bundle bundle) {
        V vJ = j();
        if (vJ != null) {
            D(bundle);
            vJ.z6(bundle);
            C(bundle);
        }
    }

    public void K() {
        if (this.n != null) {
            this.n = null;
        }
    }

    public final void L(final int i) {
        Context contextI = i();
        if (contextI != null) {
            ((AppCompatActivity) contextI).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.vg1
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.H(i);
                }
            });
        }
    }

    public final void M(final Bundle bundle, final int i) {
        if (this.t == null) {
            this.t = iw8.e(this.k);
        }
        this.t.submit(new Runnable() { // from class: com.oplus.aiunit.vision.tg1
            @Override // java.lang.Runnable
            public final void run() {
                this.i.I(i, bundle);
            }
        });
    }

    public final void N(final Bundle bundle) {
        u51 u51VarK = onp.l().k(this.p);
        this.q = u51VarK;
        if (u51VarK == null) {
            hnp.g(this.k, "[loadNormalView] mCurrentDataManager==null.");
            return;
        }
        if (this.l == null) {
            this.l = u51VarK.h();
        }
        Context contextI = i();
        if (contextI != null) {
            ((AppCompatActivity) contextI).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.sg1
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.J(bundle);
                }
            });
        }
    }

    public void O(Bundle bundle) {
        String str = this.p;
        if (str == null) {
            hnp.g(this.k, "[startSyncDeviceData] mDeviceMac==null");
            return;
        }
        if (str != null && lo4.managerApi.isStubModule()) {
            hnp.b(this.k, "[syncWatchFaceData] --> current operate watch  is in stub module");
            j().c();
            return;
        }
        String str2 = this.p;
        if (str2 != null && !lo4.managerApi.isConnected(str2)) {
            hnp.b(this.k, "[syncWatchFaceData] --> current operate watch  is not connected");
            j().X0();
            return;
        }
        if (!wrc.e()) {
            hnp.g(this.k, "[startSyncDeviceData] --> not network and sync failed. ");
            j().b3();
            return;
        }
        j().l();
        this.m = false;
        if (this.n == null) {
            this.n = new a(bundle);
        }
        onp.l().o(this.n);
        fvo.c(this.p);
        this.s = true;
        k8m.f().l(this.p);
    }

    public String getDeviceMac() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.e61, com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        super.k(intent);
        this.p = oea.h(intent, "currentMac");
        hnp.a(this.k, "[initArguments]  mDeviceMac " + this.p);
        this.r = E();
        if (this.l == null && TextUtils.isEmpty(this.p)) {
            r();
            hnp.g(this.k, "[initArguments]  mDeviceInfo == null &&  mDeviceMac =null.and return.");
        }
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        if (this.r) {
            this.o = System.currentTimeMillis();
            O(bundle);
        } else {
            this.p = this.l.getDeviceMac();
            this.m = true;
            N(bundle);
        }
    }

    @Override // com.oplus.aiunit.vision.e61
    public void q() {
    }

    @Override // com.oplus.aiunit.vision.e61
    public Proto.DeviceInfo s() {
        return this.l;
    }
}
