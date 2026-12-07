package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.util.PbDeviceInfo;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.health.watchpair.controller.BTDevice;
import com.oplus.aiunit.vision.o06;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class j6e implements ou9 {
    public tc1 a;
    public mz0 b;
    public UserDeviceInfo c;
    public final fr9 d;
    public boolean e;
    public BaseActivity f;
    public final String h;
    public BTDevice i;
    public kzn g = new kzn();
    public zfd j = new a();
    public up4.a k = new b();

    public class a extends s5c {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.s5c, com.oplus.aiunit.vision.zfd
        public void b(int i, int i2, byte[] bArr) {
            if (i == 1 && i2 == 7) {
                gp4.e("PairDataHandleImpl", "get device info error");
                j6e.this.a.j(123);
            }
        }

        @Override // com.oplus.aiunit.vision.s5c
        public void i(PbDeviceInfo pbDeviceInfo) {
            if (pbDeviceInfo == null) {
                j6e.this.a.j(123);
                return;
            }
            if (!TextUtils.equals(pbDeviceInfo.getDeviceNode(), j6e.this.i.getMac())) {
                gp4.d("PairDataHandleImpl", "the device is not expected " + d7b.a(pbDeviceInfo.getDeviceNode()));
                return;
            }
            gp4.d("PairDataHandleImpl", "update deviceinfo : " + pbDeviceInfo.toString() + " isgetinfo success : " + j6e.this.e);
            if (j6e.this.e) {
                return;
            }
            j6e.this.e = true;
            j6e.this.g.c(pbDeviceInfo.getDeviceNode());
            j6e.this.c = b75.a(pbDeviceInfo.getConnectInfo());
            j6e.this.c.setModel(pbDeviceInfo.getDeviceModel());
            j6e.this.c.setBleSecretMetadata(j6e.this.h);
            j6e.this.c.setNodeId(j6e.this.b.j(pbDeviceInfo.getDeviceBtMac()));
            j6e.this.c.setSkuCode(pbDeviceInfo.getDeviceSku());
            j6e.this.b.x(pbDeviceInfo.getDeviceModel(), j6e.this.i.getMac(), pbDeviceInfo.getDeviceBleMac());
            j6e.this.a.h(123);
        }
    }

    public class b implements up4.a {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerConnected(@NonNull Node node) {
            String nodeId = node.getNodeId();
            if (!nodeId.equals(j6e.this.i.getMac())) {
                gp4.d("PairDataHandleImpl", "onPeerConnected other device ,connected" + nodeId);
                return;
            }
            gp4.a("PairDataHandleImpl", " NodeListener, onPeerConnected  ,nodeMac=  " + nodeId);
            lo4.devicePrimary.nodeApi.e(j6e.this.k);
            j6e.this.a.h(122);
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerDisconnected(@NonNull Node node) {
            String nodeId = node.getNodeId();
            if (!nodeId.equals(j6e.this.i.getMac())) {
                gp4.d("PairDataHandleImpl", "onPeerDisconnected other device ,connected" + nodeId);
                return;
            }
            gp4.a("PairDataHandleImpl", " NodeListener, onPeerDisconnected  ,nodeMac=  " + nodeId);
            lo4.devicePrimary.nodeApi.e(j6e.this.k);
            j6e.this.a.j(122);
        }
    }

    public class c implements i53 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.i53
        public void a() {
            j6e.this.a.h(124);
        }
    }

    public class d extends mr5 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void b(Throwable th, String str) {
            super.b(th, str);
            j6e.this.a.j(125);
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void c(Object obj) {
            super.c(obj);
            j6e.this.a.h(125);
        }
    }

    public class e extends mr5 {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void b(Throwable th, String str) {
            j6e.this.a.j(123);
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void c(Object obj) {
            String str = (String) obj;
            gp4.a("PairDataHandleImpl", "connectSuccess & request device info " + str);
            j6e.this.b.l(1, j6e.this.j);
            if (j6e.this.b.q(d5c.q(str, j6e.this.i.getMac()))) {
                return;
            }
            gp4.b("PairDataHandleImpl", "request device info error of send error ");
            j6e.this.a.j(123);
        }
    }

    public class f extends mr5<o06> {
        public f() {
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void b(Throwable th, String str) {
            super.b(th, str);
            j6e.this.a.h(126);
        }

        @Override // com.oplus.aiunit.vision.mr5
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void c(o06 o06Var) {
            o06.b bVar;
            super.c(o06Var);
            gp4.d("PairDataHandleImpl", "get bind device info success");
            List<o06.b> listB = o06Var.b();
            if (listB == null || listB.isEmpty()) {
                gp4.d("PairDataHandleImpl", "[getBindDeviceInfoFromCloud] no sku");
                j6e.this.a.h(126);
                return;
            }
            j6e.this.c.setDeviceName(o06Var.a());
            String skuCode = j6e.this.c.getSkuCode();
            int i = 0;
            while (true) {
                if (i >= listB.size()) {
                    bVar = null;
                    break;
                }
                bVar = listB.get(i);
                if (TextUtils.equals(bVar.c(), skuCode)) {
                    break;
                } else {
                    i++;
                }
            }
            if (bVar == null) {
                for (int i2 = 0; i2 < listB.size(); i2++) {
                    o06.b bVar2 = listB.get(i2);
                    if (bVar2.e()) {
                        bVar = bVar2;
                    }
                }
            }
            if (bVar != null) {
                j6e.this.c.setSku(bVar.d());
                j6e.this.B(bVar);
                gp4.a("PairDataHandleImpl", "matchSku " + bVar);
            } else {
                gp4.b("PairDataHandleImpl", "not match sku");
                hnh.l().B("picture_id", "");
            }
            j6e.this.a.h(126);
        }
    }

    public class g extends mr5 {
        public g() {
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void b(Throwable th, String str) {
            gp4.d("PairDataHandleImpl", "[queryOtherAccountMask] onFailure");
            j6e.this.a.j(142);
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void c(Object obj) {
            gp4.d("PairDataHandleImpl", "[queryOtherAccountMask] onSuccess");
            ifi.g(j6e.this.f, "oobe_other_account_name", ((n7o) obj).a());
            j6e.this.a.h(142);
        }
    }

    public class h extends mr5 {
        public h() {
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void b(Throwable th, String str) {
            super.b(th, str);
            gp4.d("PairDataHandleImpl", "error to check account by token : " + th.getMessage());
            j6e.this.a.j(NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE);
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void c(Object obj) {
            if (!(obj instanceof String)) {
                gp4.d("PairDataHandleImpl", "error to get unbind token");
                j6e.this.a.j(NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE);
            } else {
                j6e.this.g.b((String) obj);
                j6e.this.a.h(NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE);
            }
        }
    }

    public j6e(tc1 tc1Var, BaseActivity baseActivity) {
        this.f = baseActivity;
        this.a = tc1Var;
        mz0 mz0VarH = mz0.h();
        this.b = mz0VarH;
        mz0VarH.k(baseActivity);
        this.d = tp5.a();
        this.h = A();
    }

    public static /* synthetic */ Boolean m(z2h z2hVar) {
        return (Boolean) z2hVar.a(Boolean.FALSE);
    }

    public final String A() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 16; i++) {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(new SecureRandom().nextInt(62)));
        }
        return sb.toString();
    }

    public final void B(o06.b bVar) {
        List<o06.a> listB = bVar.b();
        if (listB == null || listB.isEmpty()) {
            return;
        }
        for (int i = 0; i < listB.size(); i++) {
            o06.a aVar = listB.get(i);
            if (TextUtils.equals(aVar.a(), "picture_id")) {
                hnh.l().B("picture_id", aVar.b());
                m3a.h(this.f, aVar.b(), new ImageView(this.f));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ou9
    public void a() {
        this.d.c(this.f, this.c.getModel(), 1, new f());
    }

    @Override // com.oplus.aiunit.vision.ou9
    public void b() {
        String strA = this.g.a();
        gp4.a("PairDataHandleImpl", "[queryOtherAccountMask]" + strA);
        if (!TextUtils.isEmpty(strA)) {
            this.d.d(strA, new g());
        } else {
            gp4.e("PairDataHandleImpl", "user id is null");
            this.a.j(142);
        }
    }

    @Override // com.oplus.aiunit.vision.ou9
    public void c() {
        String strA = this.g.a();
        dxg.f("610126");
        this.d.a(this.f, strA, new h());
    }

    @Override // com.oplus.aiunit.vision.ou9
    public void d() {
        if (this.f == null || TextUtils.isEmpty(this.i.getMac())) {
            gp4.b("PairDataHandleImpl", "context or mac is null");
        } else if (TextUtils.isEmpty(bm.a().n())) {
            gp4.b("PairDataHandleImpl", "ssoid is null");
        } else {
            DMLocalDeviceManager.a.z(this.i.getMac()).n().e0(new g98() { // from class: com.oplus.aiunit.vision.i6e
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return j6e.m((z2h) obj);
                }
            }).c();
        }
    }

    @Override // com.oplus.aiunit.vision.ou9
    public void e() {
        this.d.f(this.f, this.c.getModel(), new c());
    }

    @Override // com.oplus.aiunit.vision.ou9
    public void f() {
        this.a.h(NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE);
    }

    @Override // com.oplus.aiunit.vision.ou9
    public void g() {
        this.d.h(this.i.getMac(), this.i.getDeviceModel(), new d());
    }

    @Override // com.oplus.aiunit.vision.ou9
    public void h() {
        this.a.h(127);
        gp4.a("PairDataHandleImpl", "[bindDeviceByLocal] UserBoundDevice: " + this.c);
        this.d.e(this.f, this.c);
    }

    @Override // com.oplus.aiunit.vision.ou9
    public void i(BTDevice bTDevice) {
        this.i = bTDevice;
        if (bTDevice == null) {
            gp4.b("PairDataHandleImpl", "[connectCurrentDevice] nodeId is Null");
            return;
        }
        boolean z = false;
        this.e = false;
        gp4.a("PairDataHandleImpl", "[connectCurrentDevice] nodeId " + this.i.getMac() + " deviceModel=" + this.i.getDeviceModel());
        Iterator<BTDevice> it = this.b.d().iterator();
        while (it.hasNext()) {
            if (it.next().getMac().contains(this.i.getMac())) {
                z = true;
            }
        }
        gp4.a("PairDataHandleImpl", "onResult | [ClearTryList] TryList clear success containsMac=" + z);
        if (z) {
            gp4.a("PairDataHandleImpl", "[connectCurrentDevice] device is already connected ");
            this.a.h(122);
        } else {
            lo4.devicePrimary.nodeApi.h(this.k);
            lo4.managerApi.connectDeviceByPair(new DMPairParams(this.i.getMac(), this.i.getDeviceModel(), "PairDataHandleImpl"));
        }
    }

    @Override // com.oplus.aiunit.vision.ou9
    public void j() {
        this.d.b(this.f, new e());
    }

    @Override // com.oplus.aiunit.vision.ou9
    public void k() {
        lo4.managerApi.setInterceptDevice(this.c.getMac(), false, "removeNodeFromInterceptList");
    }

    @Override // com.oplus.aiunit.vision.ou9
    public void l() {
        gp4.a("PairDataHandleImpl", "reportDeviceInfo onSuccess");
        this.d.e(this.f, this.c);
        this.a.h(128);
    }

    @Override // com.oplus.aiunit.vision.ou9
    public void onDestroy() {
        gp4.a("PairDataHandleImpl", "[onDestroy]");
        this.b.B(1, this.j);
        lo4.devicePrimary.nodeApi.e(this.k);
        this.a = null;
        this.f = null;
    }
}
