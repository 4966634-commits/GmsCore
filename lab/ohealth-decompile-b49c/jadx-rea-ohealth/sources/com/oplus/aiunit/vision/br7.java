package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.VibrationEffect;
import android.os.Vibrator;
import androidx.annotation.NonNull;
import com.google.protobuf.InvalidProtocolBufferException;
import com.op.proto.FindDeviceProto;
import com.oplus.aiunit.vision.k48;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class br7 implements vq7 {
    public final wq7 i;
    public final Context j;
    public final j11 k;
    public final String l;
    public final mz0 m;
    public io.reactivex.rxjava3.disposables.a n;
    public int o = 0;
    public int p = 0;
    public Vibrator q;
    public io.reactivex.rxjava3.disposables.a r;
    public final zfd s;
    public up4.a t;
    public k48.b u;

    public class a implements zfd {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.zfd
        public void a(int i, int i2, byte[] bArr) {
            if (i == 1 && i2 == 40) {
                f2b.o("FindWatchPresenter", "notifyMessageReceived, commandId: " + i2 + "; length: " + bArr.length);
                try {
                    if (FindDeviceProto.FindDevice.parseFrom(bArr).getStatus() == 0 && br7.this.M() == 2) {
                        br7.this.i.J3(1);
                    }
                } catch (InvalidProtocolBufferException e) {
                    f2b.g("FindWatchPresenter", e.getMessage());
                }
            }
        }

        @Override // com.oplus.aiunit.vision.zfd
        public void b(int i, int i2, byte[] bArr) {
            f2b.o("FindWatchPresenter", "notifySendMessageTimeout, commandId: " + i2);
        }
    }

    public class b implements up4.a {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerConnected(@NonNull Node node) {
            String nodeId = node.getNodeId();
            if (nodeId.equals(br7.this.l)) {
                if (br7.this.M() == 1) {
                    f2b.c("FindWatchPresenter", "onPeerConnected() do nothing because current device is already connected");
                    return;
                }
                boolean zT0 = br7.this.t0();
                br7.this.w0(zT0);
                f2b.o("FindWatchPresenter", "onConnected mac: " + d7b.a(nodeId) + "; getCurStatus: " + br7.this.M() + "; isWatchStubModule: " + zT0);
                if (zT0) {
                    return;
                }
                br7.this.y0();
                if (br7.this.M() == 3) {
                    if (br7.this.n0()) {
                        br7.this.J(1);
                    } else {
                        br7.this.i.J3(1);
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerDisconnected(@NonNull Node node) {
            String nodeId = node.getNodeId();
            if (nodeId.equals(br7.this.l)) {
                if (br7.this.M() == 3) {
                    f2b.o("FindWatchPresenter", "status is already disconnected!");
                    return;
                }
                br7.this.y0();
                br7 br7Var = br7.this;
                br7Var.w0(br7Var.t0());
                br7.this.i.J3(3);
                f2b.o("FindWatchPresenter", "onDisConnected mac: " + nodeId);
            }
        }
    }

    public class c implements k48.b {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.k48.b
        public void a(int i) {
            if (i == 0 && br7.this.o == 2) {
                f2b.o("FindWatchPresenter", "background, stop bell");
                br7.this.J(0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public br7(wq7 wq7Var, String str) {
        a aVar = new a();
        this.s = aVar;
        this.t = new b();
        this.u = new c();
        this.i = wq7Var;
        Context context = (Context) wq7Var;
        this.j = context;
        this.l = str;
        this.k = k11.a();
        mz0 mz0VarH = mz0.h();
        this.m = mz0VarH;
        mz0VarH.k(context);
        mz0VarH.l(1, aVar);
        k48.k().f(this.u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0(final boolean z) {
        this.n = lki.f(new gli() { // from class: com.oplus.aiunit.vision.ar7
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.v0(z, vkiVar);
            }
        }).y(oc0.b()).v();
    }

    @Override // com.oplus.aiunit.vision.vq7
    public void B(int i) {
        this.o = i;
    }

    @Override // com.oplus.aiunit.vision.vq7
    public void E() {
        io.reactivex.rxjava3.disposables.a aVar = this.r;
        if (aVar == null || aVar.isDisposed()) {
            return;
        }
        f2b.c("FindWatchPresenter", "cancelAutoStop()");
        this.r.dispose();
    }

    @Override // com.oplus.aiunit.vision.vq7
    public void J(int i) {
        if (!x0(i)) {
            f2b.v("FindWatchPresenter", "findDevice() sending msg is failed");
            return;
        }
        int i2 = 1;
        if (i != 0 && i == 1) {
            i2 = 2;
        }
        this.i.J3(i2);
    }

    @Override // com.oplus.aiunit.vision.vq7
    public int M() {
        return this.o;
    }

    @Override // com.oplus.aiunit.vision.vq7
    public void S(boolean z) {
        if (z) {
            lo4.devicePrimary.nodeApi.h(this.t);
        } else {
            lo4.devicePrimary.nodeApi.e(this.t);
        }
    }

    @Override // com.oplus.aiunit.vision.vq7
    public void a0() {
        if (t0()) {
            this.i.K8(true);
        } else {
            this.i.J3(s0(this.l) ? 1 : 3);
        }
    }

    @Override // com.oplus.aiunit.vision.vq7
    public void d0() {
        this.p = this.o;
    }

    @Override // com.oplus.aiunit.vision.vq7
    public String getMac() {
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.vq7
    public boolean n0() {
        boolean z = this.p == 2;
        f2b.o("FindWatchPresenter", "needFind=" + z);
        return z;
    }

    @Override // com.oplus.aiunit.vision.vq7
    public void onDestroy() {
        if (this.o == 2) {
            x0(0);
        }
        S(false);
        this.m.B(1, this.s);
        io.reactivex.rxjava3.disposables.a aVar = this.n;
        if (aVar != null && !aVar.isDisposed()) {
            this.n.dispose();
        }
        E();
        k48.k().p(this.u);
    }

    public final boolean s0(String str) {
        List<String> listM = this.k.m(this.j);
        return listM != null && listM.contains(str);
    }

    @Override // com.oplus.aiunit.vision.vq7
    public void t() {
        f2b.c("FindWatchPresenter", "autoStopAfterTimeout() now timing...");
        this.r = ocd.N0(3L, TimeUnit.MINUTES).E(new a04() { // from class: com.oplus.aiunit.vision.yq7
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.u0((Long) obj);
            }
        }).C(new a04() { // from class: com.oplus.aiunit.vision.zq7
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                f2b.g("FindWatchPresenter", "stopAfterTimeout(): " + ((Throwable) obj).toString());
            }
        }).c();
    }

    public final boolean t0() {
        return ((Boolean) ur5.d(getMac()).a(new xq7())).booleanValue() && lo4.managerApi.isStubModule();
    }

    public final /* synthetic */ void u0(Long l) throws Throwable {
        f2b.c("FindWatchPresenter", "belling is timeout, mCurStatus: " + this.o);
        if (this.o == 2) {
            f2b.c("FindWatchPresenter", "auto stop belling");
            J(0);
        }
    }

    public final /* synthetic */ void v0(boolean z, vki vkiVar) throws Throwable {
        this.i.K8(z);
    }

    public boolean x0(int i) {
        boolean zT = mz0.h().t(i);
        f2b.o("FindWatchPresenter", "sendFindDeviceMsg: " + zT);
        return zT;
    }

    public void y0() {
        if (this.q == null) {
            this.q = (Vibrator) jf8.a().getSystemService("vibrator");
        }
        this.q.vibrate(VibrationEffect.createOneShot(1000L, -1));
    }
}
