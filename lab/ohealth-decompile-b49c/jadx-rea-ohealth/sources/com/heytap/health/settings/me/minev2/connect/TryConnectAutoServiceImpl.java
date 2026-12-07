package com.heytap.health.settings.me.minev2.connect;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.api.TryConnectAutoService;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import com.heytap.health.settings.me.minev2.connect.TryConnectAutoServiceImpl;
import com.op.proto.SyncOOBEState;
import com.oplus.aiunit.vision.e21;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.h1p;
import com.oplus.aiunit.vision.kpl;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.mt9;
import com.oplus.aiunit.vision.mz0;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.ykd;
import com.oplus.aiunit.vision.yv0;
import com.oplus.aiunit.vision.z2h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

@Route(path = "/devicesetting/TryConnectAutoService")
/* loaded from: classes11.dex */
public class TryConnectAutoServiceImpl implements TryConnectAutoService {
    public WeakReference<BaseActivity> i;
    public mz0 j;
    public mt9 k;
    public ykd l = new a();

    public class a implements ykd {

        /* renamed from: com.heytap.health.settings.me.minev2.connect.TryConnectAutoServiceImpl$a$a, reason: collision with other inner class name */
        public class C0375a extends yv0<List<UserDeviceInfo>> {
            public final /* synthetic */ String i;
            public final /* synthetic */ BaseActivity j;
            public final /* synthetic */ int k;
            public final /* synthetic */ int l;
            public final /* synthetic */ int m;

            public C0375a(String str, BaseActivity baseActivity, int i, int i2, int i3) {
                this.i = str;
                this.j = baseActivity;
                this.k = i;
                this.l = i2;
                this.m = i3;
            }

            @Override // com.oplus.aiunit.vision.yv0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void next(List<UserDeviceInfo> list) {
                gp4.a("TryConnectAutoServiceImpl", "dbDeviceInfos: " + list);
                for (UserDeviceInfo userDeviceInfo : list) {
                    if (TextUtils.equals(this.i, userDeviceInfo.getDeviceUniqueId())) {
                        TryConnectAutoServiceImpl tryConnectAutoServiceImpl = TryConnectAutoServiceImpl.this;
                        tryConnectAutoServiceImpl.k = tryConnectAutoServiceImpl.g4(userDeviceInfo.getMac());
                        TryConnectAutoServiceImpl.this.k.a(this.j, this.k, userDeviceInfo.getMac(), this.l, this.m);
                    }
                }
            }
        }

        public a() {
        }

        public static /* synthetic */ List b(z2h z2hVar) {
            return (List) z2hVar.a(new ArrayList());
        }

        @Override // com.oplus.aiunit.vision.ykd
        public void a(@Nullable SyncOOBEState.SyncState syncState) {
            StringBuilder sb = new StringBuilder();
            sb.append("TryConnectAutoServiceImpl oobeStateNotifyListener, syncState is null: ");
            sb.append(syncState == null);
            gp4.a("TryConnectAutoServiceImpl", sb.toString());
            BaseActivity baseActivity = (BaseActivity) TryConnectAutoServiceImpl.this.i.get();
            if (TryConnectAutoServiceImpl.this.i == null || baseActivity == null) {
                gp4.d("TryConnectAutoServiceImpl", " onOobeStateNotifyL ,mWeak is null");
                return;
            }
            String currentConnectId = lo4.managerApi.getCurrentConnectId();
            if (TextUtils.isEmpty(currentConnectId)) {
                gp4.d("TryConnectAutoServiceImpl", " onOobeStateNotifyL ,connected devices is empty");
                return;
            }
            gp4.a("TryConnectAutoServiceImpl", "current connected device: " + kpl.b(currentConnectId));
            if (syncState == null) {
                DMLocalDeviceManager.a.H().n().e0(new g98() { // from class: com.oplus.aiunit.vision.fwn
                    @Override // com.oplus.aiunit.vision.g98
                    public final Object apply(Object obj) {
                        return TryConnectAutoServiceImpl.a.b((z2h) obj);
                    }
                }).D0(mqh.d()).h0(oc0.b()).subscribe(new C0375a(currentConnectId, baseActivity, 0, 0, 0));
                return;
            }
            int result = syncState.getResult();
            int oobeFrom = syncState.getOobeFrom();
            int oobeState = syncState.getOobeState();
            gp4.a("TryConnectAutoServiceImpl", " onOobeStateNotifyL syncState: status == " + syncState.getResult() + ";productType == " + syncState.getDeviceType() + ";oobeFrom:" + oobeFrom + ";oobeState:" + oobeState);
            TryConnectAutoServiceImpl tryConnectAutoServiceImpl = TryConnectAutoServiceImpl.this;
            tryConnectAutoServiceImpl.k = tryConnectAutoServiceImpl.g4(currentConnectId);
            TryConnectAutoServiceImpl.this.k.a(baseActivity, result, currentConnectId, oobeFrom, oobeState);
        }
    }

    @Override // com.heytap.health.devicemanager.api.TryConnectAutoService
    public void c1(BaseActivity baseActivity) {
        this.i = new WeakReference<>(baseActivity);
        this.j.a(this.l);
    }

    public final mt9 g4(String str) {
        return ((Boolean) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.ewn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).F7());
            }
        })).booleanValue() ? e21.s() : h1p.z(this.j);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        gp4.a("TryConnectAutoServiceImpl", "TryConnectAutoServiceImpl init ");
        this.j = mz0.h();
    }

    @Override // com.heytap.health.devicemanager.api.TryConnectAutoService
    public void onDestroy() {
        mz0 mz0Var = this.j;
        if (mz0Var != null) {
            mz0Var.n(this.l);
        }
        mt9 mt9Var = this.k;
        if (mt9Var != null) {
            mt9Var.onDestroy();
        }
    }

    @Override // com.heytap.health.devicemanager.api.TryConnectAutoService
    public void r3() {
        BaseActivity baseActivity;
        gp4.d("TryConnectAutoServiceImpl", "dismissInitDialog()");
        mt9 mt9Var = this.k;
        if (mt9Var != null) {
            if (mt9Var instanceof e21) {
                BaseActivity baseActivity2 = this.i.get();
                if (baseActivity2 == null || baseActivity2.isFinishing() || baseActivity2.isDestroyed()) {
                    return;
                }
                ((e21) this.k).f();
                return;
            }
            if (!(mt9Var instanceof h1p) || (baseActivity = this.i.get()) == null || baseActivity.isFinishing() || baseActivity.isDestroyed()) {
                return;
            }
            ((h1p) this.k).f();
        }
    }
}
