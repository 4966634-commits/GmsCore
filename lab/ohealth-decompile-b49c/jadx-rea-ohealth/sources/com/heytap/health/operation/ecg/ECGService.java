package com.heytap.health.operation.ecg;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.core.router.providers.IECGService;
import com.heytap.health.device_settings.setting.EcgActiveStateBean;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.operation.R$array;
import com.heytap.health.operation.ecg.ECGService;
import com.heytap.health.operation.ecg.business.EcgActivationActivity;
import com.heytap.health.operation.ecg.helper.EcgDeviceApi;
import com.heytap.health.operation.ecg.helper.EcgRegionController;
import com.heytap.health.operation.operation.OperationWebViewActivity;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.at;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.lq6;
import com.oplus.aiunit.vision.mji;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.rq6;
import com.oplus.aiunit.vision.t84;
import com.oplus.aiunit.vision.tn6;
import com.oplus.aiunit.vision.tq6;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.yp6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

@Route(path = "/operation/EcgService")
/* loaded from: classes10.dex */
public class ECGService implements IECGService {
    public static int i;

    public class a extends mji {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void Q6() {
            f2b.o("ECGService", "onLoginSuccess, sendAppShow");
            new EcgDeviceApi().f();
        }
    }

    public static /* synthetic */ void B3(OobeStatusBean oobeStatusBean) {
        f2b.o("ECGService", "EcgService observe connect:" + oobeStatusBean.isConnect() + ", oobe:" + oobeStatusBean.isOobeFinish());
        if (oobeStatusBean.isConnect()) {
            EcgDeviceApi ecgDeviceApi = new EcgDeviceApi();
            ecgDeviceApi.f();
            ecgDeviceApi.e();
        }
    }

    public static /* synthetic */ void J2(ci3 ci3Var, EcgActiveStateBean ecgActiveStateBean) {
        f2b.o("ECGService", "checkIsActiviced result" + ecgActiveStateBean);
        if (ecgActiveStateBean == null) {
            ci3Var.onResult(Boolean.FALSE);
        } else {
            ci3Var.onResult(Boolean.valueOf(ecgActiveStateBean.isActive));
        }
    }

    public static /* synthetic */ void R(View view) {
        Activity activityL = bt.j().l();
        if (activityL != null && view != null) {
            Intent intent = new Intent(activityL, (Class<?>) OperationWebViewActivity.class);
            intent.putExtra("jumpUrl", "ecg/index.html");
            at.c(activityL, intent, view);
        } else {
            Context contextA = jf8.a();
            Intent intent2 = new Intent(jf8.a(), (Class<?>) OperationWebViewActivity.class);
            intent2.addFlags(268435456);
            intent2.putExtra("jumpUrl", "ecg/index.html");
            contextA.startActivity(intent2);
        }
    }

    public static /* synthetic */ void f4(View view) {
        Activity activityN;
        if (view != null && (activityN = bt.j().n()) != null) {
            Intent intent = new Intent(activityN, (Class<?>) EcgActivationActivity.class);
            intent.addFlags(268435456);
            at.c(activityN, intent, view);
        } else {
            Context contextA = jf8.a();
            Intent intent2 = new Intent(contextA, (Class<?>) EcgActivationActivity.class);
            intent2.addFlags(268435456);
            contextA.startActivity(intent2);
        }
    }

    public static boolean n4(UserDeviceInfo userDeviceInfo) {
        if (r4(userDeviceInfo)) {
            f2b.o("ECGService", "checkByDeviceInfo family device no need active");
            return false;
        }
        f2b.o("ECGService", "checkByDeviceInfo " + userDeviceInfo.getFirmwareVersion());
        return rq6.b(userDeviceInfo.getModel()).O();
    }

    @Nullable
    public static List<UserDeviceInfo> q4() {
        List<UserDeviceInfo> boundDeviceInfos = lo4.managerApi.getBoundDeviceInfos();
        ArrayList arrayList = new ArrayList();
        for (UserDeviceInfo userDeviceInfo : boundDeviceInfos) {
            if (r4(userDeviceInfo)) {
                tn6.a("getMyBoundDeviceInfos current is family device");
            } else {
                tn6.a("getMyBoundDeviceInfos current is myself device");
                arrayList.add(userDeviceInfo);
            }
        }
        return arrayList;
    }

    public static boolean r4(UserDeviceInfo userDeviceInfo) {
        return ((Boolean) ur5.b(userDeviceInfo).a(new Function1() { // from class: com.oplus.aiunit.vision.wo6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).e9());
            }
        })).booleanValue();
    }

    public static boolean z4(UserDeviceInfo userDeviceInfo) {
        if (userDeviceInfo != null) {
            return n4(userDeviceInfo);
        }
        List<UserDeviceInfo> listQ4 = q4();
        if (listQ4 != null && !listQ4.isEmpty()) {
            Iterator<UserDeviceInfo> it = listQ4.iterator();
            while (it.hasNext()) {
                if (n4(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void A4(@Nullable final View view) {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.uo6
            @Override // java.lang.Runnable
            public final void run() {
                ECGService.f4(view);
            }
        });
    }

    /* renamed from: B4, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void w4(@Nullable final View view) {
        f2b.o("ECGService", "toEcgH5");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.zo6
            @Override // java.lang.Runnable
            public final void run() {
                ECGService.R(view);
            }
        });
    }

    public void C4() {
        f2b.o("ECGService", "updateEcgWhiteRegionList");
        new EcgRegionController().n();
    }

    @Override // com.heytap.health.core.router.providers.IECGService
    public boolean M1(String str) {
        return new EcgRegionController().i(str);
    }

    @Override // com.heytap.health.core.router.providers.IECGService
    public boolean e2() {
        String strA = t84.a();
        boolean z = r2(strA) || M1(strA);
        f2b.c("ECGService", "watchNeedShowEcg country:" + strA + ",watchNeedShowEcg:" + z);
        return z;
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    @SuppressLint({"CheckResult"})
    public void init(Context context) {
        tn6.a(Thread.currentThread().getName() + " -- ECGService --> init：" + context);
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ro6
            @Override // java.lang.Runnable
            public final void run() {
                this.i.y4();
            }
        });
    }

    @Override // com.heytap.health.core.router.providers.IECGService
    @SuppressLint({"CheckResult"})
    public Intent m(boolean z, final View view) {
        if (!z) {
            w4(view);
            return null;
        }
        final int i2 = tq6.i;
        ocd.W0(lq6.b(null), bm.a().getAge(), new mk1() { // from class: com.oplus.aiunit.vision.xo6
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return this.i.x4(i2, view, (Pair) obj, (Integer) obj2);
            }
        }).d(new a04() { // from class: com.oplus.aiunit.vision.yo6
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                tn6.a("ecgRecordsActivityIntent result nothing use:" + ((Boolean) obj));
            }
        });
        return null;
    }

    public final void o4(final ci3<Boolean> ci3Var) {
        f2b.o("ECGService", "checkIsActiviced >>>>>  ");
        ((IDeviceSettingService) u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation()).W1(new ci3() { // from class: com.oplus.aiunit.vision.to6
            @Override // com.oplus.aiunit.vision.ci3
            public final void onResult(Object obj) {
                ECGService.J2(ci3Var, (EcgActiveStateBean) obj);
            }
        });
    }

    public final boolean p4(boolean z, final boolean z2, final View view, final Runnable runnable) {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH != null && userDeviceInfoH.isConnect()) {
            if (z4(userDeviceInfoH)) {
                o4(new ci3() { // from class: com.oplus.aiunit.vision.so6
                    @Override // com.oplus.aiunit.vision.ci3
                    public final void onResult(Object obj) {
                        this.a.t4(runnable, z2, view, (Boolean) obj);
                    }
                });
                return true;
            }
            f2b.o("ECGService", "ecgActiveCheck after >> no support active current is device ignore active ");
            runnable.run();
            return false;
        }
        boolean zZ4 = z4(null);
        if (z2 || !zZ4) {
            tn6.a("ecgActiveCheck no connect have data 有历史数据 to ecg page");
            runnable.run();
        } else {
            tn6.a("ecgActiveCheck no connect 没数据 绑定着需要激活的设备");
            o4(new ci3() { // from class: com.oplus.aiunit.vision.dp6
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    this.a.s4(runnable, view, (Boolean) obj);
                }
            });
        }
        return false;
    }

    @Override // com.heytap.health.core.router.providers.IECGService
    public boolean r2(String str) {
        return new EcgRegionController().h(str);
    }

    public final /* synthetic */ void s4(Runnable runnable, View view, Boolean bool) {
        tn6.a("checkIsActiviced after >> 没连接 没历史数据 要看是否有设备激活过 : " + bool);
        if (bool.booleanValue()) {
            runnable.run();
        } else {
            tn6.a("checkIsActiviced after >> 没连接 没历史数据 进入激活页面 ");
            A4(view);
        }
    }

    public final /* synthetic */ void t4(Runnable runnable, boolean z, View view, Boolean bool) {
        tn6.a("checkIsActiviced after >> active result : " + bool);
        if (bool.booleanValue()) {
            runnable.run();
        } else if (z) {
            runnable.run();
        } else {
            A4(view);
        }
    }

    @Override // com.heytap.health.core.router.providers.IECGService
    public void u1() {
        f2b.o("ECGService", "onMainActivityOnCreate");
        C4();
        new EcgDeviceApi().f();
    }

    @Override // com.heytap.health.core.router.providers.IECGService
    public String x1(ECGRecord eCGRecord) throws Resources.NotFoundException, NumberFormatException {
        if (eCGRecord == null) {
            f2b.o("ECGService", "getEcgResultDesc record == null");
            return "";
        }
        String ecgResultId = eCGRecord.getEcgResultId();
        f2b.o("ECGService", "getEcgResultDesc resultIndex:" + ecgResultId);
        try {
            int i2 = Integer.parseInt(ecgResultId);
            String[] stringArray = jf8.a().getApplicationContext().getResources().getStringArray(R$array.operation_ecg_result_title);
            if (i2 < stringArray.length) {
                return stringArray[i2];
            }
            f2b.g("ECGService", "getEcgResultDesc length error");
            return "";
        } catch (Exception e) {
            f2b.g("ECGService", "getEcgResultDesc error:" + e.getMessage());
            return "";
        }
    }

    public final /* synthetic */ Boolean x4(int i2, final View view, Pair pair, Integer num) throws Throwable {
        i = num.intValue();
        f2b.o("ECGService", "resultObservable: (" + pair.getFirst() + Consistents.CONTACT_DOS + pair.getSecond() + ")");
        StringBuilder sb = new StringBuilder();
        sb.append("ageObservable: ");
        sb.append(num);
        f2b.o("ECGService", sb.toString());
        if (((Boolean) pair.getFirst()).booleanValue()) {
            return Boolean.valueOf(p4(num.intValue() < i2, Boolean.TRUE.equals(lq6.a.c()), view, new Runnable() { // from class: com.oplus.aiunit.vision.ap6
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.u4(view);
                }
            }));
        }
        if (((Boolean) pair.getSecond()).booleanValue()) {
            return Boolean.valueOf(p4(num.intValue() < i2, true, view, new Runnable() { // from class: com.oplus.aiunit.vision.bp6
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.v4(view);
                }
            }));
        }
        return Boolean.valueOf(p4(num.intValue() < i2, false, view, new Runnable() { // from class: com.oplus.aiunit.vision.cp6
            @Override // java.lang.Runnable
            public final void run() {
                this.i.w4(view);
            }
        }));
    }

    @Override // com.heytap.health.core.router.providers.IECGService
    public void y0(View view, boolean z) {
        f2b.o("ECGService", "onClickEcgCard , isDataEmpty = " + z);
        new yp6().j(view, z);
    }

    public final /* synthetic */ void y4() {
        lo4.devicePrimary.nodeApi.c().observeForever(new Observer() { // from class: com.oplus.aiunit.vision.vo6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ECGService.B3((OobeStatusBean) obj);
            }
        });
        bm.a().w(new a());
    }
}
