package com.oplus.aiunit.vision;

import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.watchpair.controller.BTDevice;
import com.oplus.aiunit.vision.j5p;
import com.oplus.aiunit.vision.my1;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class kvc implements ivc, pu9 {
    public final BaseActivity a;
    public final hvc b;
    public final qu9 c;
    public final j5p d;
    public final mz0 e;
    public f22 f = new a();
    public j5p.b g = new b();

    public class a implements f22 {

        /* renamed from: com.oplus.aiunit.vision.kvc$a$a, reason: collision with other inner class name */
        public class C0541a implements my1.b {
            public C0541a() {
            }

            @Override // com.oplus.aiunit.vision.my1.b
            public void a(List<BTDevice> list) {
                gp4.a("NodeListPairPresenter", "[onDeviceFilter] list" + list);
                if (list.isEmpty() || list.size() == 0) {
                    kvc.this.a(114);
                    return;
                }
                for (BTDevice bTDevice : list) {
                    bTDevice.setDeviceModel((String) ur5.a(bTDevice.getName()).a(new Function1() { // from class: com.oplus.aiunit.vision.jvc
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ((DeviceModel) obj).getModel();
                        }
                    }));
                }
                kvc.this.b.b1(list);
            }
        }

        public a() {
        }

        @Override // com.oplus.aiunit.vision.f22
        public void a() {
            gp4.e("NodeListPairPresenter", "[getConnectedNodeList] ERROR");
            kvc.this.i();
        }

        @Override // com.oplus.aiunit.vision.f22
        public void onSuccess(List<BTDevice> list) {
            gp4.a("NodeListPairPresenter", "[getConnectedNodeList] onSuccess");
            if (!list.isEmpty()) {
                my1.a(list, kvc.this.a, new C0541a());
            } else {
                gp4.a("NodeListPairPresenter", "[getConnectedNodeList] is empty");
                kvc.this.i();
            }
        }
    }

    public class b implements j5p.b {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.j5p.b
        public void a() {
            gp4.d("NodeListPairPresenter", "onWearOsReady");
            kvc.this.a(114);
        }

        @Override // com.oplus.aiunit.vision.j5p.b
        public void b() {
            gp4.d("NodeListPairPresenter", "onWearOsUninstall");
            kvc.this.a(110);
        }
    }

    public kvc(hvc hvcVar) {
        BaseActivity context = hvcVar.getContext();
        this.a = context;
        this.b = hvcVar;
        this.c = h7e.a(this);
        this.d = new j5p(context);
        this.e = mz0.h();
    }

    @Override // com.oplus.aiunit.vision.pu9
    public void a(int i) {
        gp4.a("NodeListPairPresenter", "[updatePairResult] " + i);
        this.b.u5(i);
    }

    @Override // com.oplus.aiunit.vision.ivc
    public void b() {
        this.c.c();
    }

    @Override // com.oplus.aiunit.vision.ivc
    public void c() {
        this.e.c(this.f);
    }

    @Override // com.oplus.aiunit.vision.ivc
    public void d() {
        gp4.a("NodeListPairPresenter", "[updateHealthApp]");
        BaseActivity baseActivity = this.a;
        al0.d(baseActivity, baseActivity.getPackageName());
    }

    @Override // com.oplus.aiunit.vision.ivc
    public void e(BTDevice bTDevice) {
        this.c.e(bTDevice);
    }

    @Override // com.oplus.aiunit.vision.pu9
    public BaseActivity getContext() {
        return this.a;
    }

    public final void i() {
        this.d.c(this.g);
    }

    @Override // com.oplus.aiunit.vision.ivc
    public void onDestroy() {
        this.c.onDestroy();
        mz0 mz0Var = this.e;
        if (mz0Var != null) {
            mz0Var.m(this.f);
        }
    }
}
