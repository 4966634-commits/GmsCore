package com.heytap.health.settings.me.minev2.devicejob;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.device.entity.DeviceParam;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.device_settings.setting.EcgActiveStateBean;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils.EcgActiveStateUtils;
import com.heytap.health.settings.watch.sporthealthsettings.utils.research.ResearchProjectUtils;
import com.heytap.health.settings.watch.sporthealthsettings2.HrvSettingRepository;
import com.heytap.health.settings.watch.sporthealthsettings2.SHSettingManager;
import com.heytap.health.settings.watch.sporthealthsettings2.SHSettingsSyncMonitor;
import com.heytap.health.settings.watch.sporthealthsettings2.snoringriskassessment.SnoringRiskAssessmentActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SleepRapidEyeMonitorSettingActivity;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.apk;
import com.oplus.aiunit.vision.b36;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.bgh;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.e43;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.jhh;
import com.oplus.aiunit.vision.khh;
import com.oplus.aiunit.vision.l2m;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pcj;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.q36;
import com.oplus.aiunit.vision.t84;
import com.oplus.aiunit.vision.u1;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

@Route(path = "/settings/device/DeviceSettingServiceImpl")
/* loaded from: classes11.dex */
public class DeviceSettingServiceImpl implements IDeviceSettingService {
    public final String i = "DeviceSettingServiceImpl";

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void A2() {
        f2b.o("DeviceSettingServiceImpl", "removeEcgActiveStateSp()");
        EcgActiveStateUtils.b();
    }

    public final /* synthetic */ Boolean A4(bgh bghVar, bgh bghVar2) throws Throwable {
        f2b.o("DeviceSettingServiceImpl", "enable=" + bghVar + " type=" + bghVar2);
        return Boolean.valueOf("1".equals(bghVar.b()) && bbo.v(bghVar2.b()) == 0);
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void B2(final ci3<Boolean> ci3Var) {
        jhh jhhVar = new jhh(null, null);
        SportHealthSetting sportHealthSetting = SportHealthSetting.MENSTRUAL_CYCLE_ENABLE;
        jhhVar.S(sportHealthSetting, khh.a(sportHealthSetting)).D0(pz8.a()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.l36
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.y4(ci3Var, (bgh) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.m36
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                ci3Var.onResult(Boolean.TRUE);
            }
        });
    }

    public final /* synthetic */ Boolean B4(bgh bghVar) throws Throwable {
        f2b.o("DeviceSettingServiceImpl", "enable=" + bghVar);
        return Boolean.valueOf("1".equals(bghVar.b()));
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    @SuppressLint({"CheckResult"})
    public void C(String str, final ci3<Integer> ci3Var) {
        UserDeviceInfo userDeviceInfoU4 = u4(str);
        if (userDeviceInfoU4 == null) {
            f2b.g("DeviceSettingServiceImpl", "sportCastQueryMode fail");
            ci3Var.onResult(0);
            return;
        }
        jhh jhhVar = new jhh(userDeviceInfoU4.getMac(), userDeviceInfoU4.getModel());
        SportHealthSetting sportHealthSetting = SportHealthSetting.SPORT_CAST_QUERY_MODE;
        ocd ocdVarH0 = jhhVar.S(sportHealthSetting, khh.a(sportHealthSetting)).e0(new g98() { // from class: com.oplus.aiunit.vision.e36
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.E4((bgh) obj);
            }
        }).h0(oc0.b());
        Objects.requireNonNull(ci3Var);
        ocdVarH0.b(new a04() { // from class: com.oplus.aiunit.vision.f36
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                ci3Var.onResult((Integer) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.g36
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.D4(ci3Var, (Throwable) obj);
            }
        });
    }

    public final /* synthetic */ void C4(ci3 ci3Var, Boolean bool) throws Throwable {
        f2b.o("DeviceSettingServiceImpl", "Change DB device setting success, save to db result= " + bool);
        ci3Var.onResult(bool);
    }

    public final /* synthetic */ void D4(ci3 ci3Var, Throwable th) throws Throwable {
        f2b.g("DeviceSettingServiceImpl", "sportCastQueryMode error: " + th.getMessage());
        ci3Var.onResult(0);
    }

    public final /* synthetic */ Integer E4(bgh bghVar) throws Throwable {
        f2b.o("DeviceSettingServiceImpl", "sportCastQueryMode=" + bghVar);
        try {
            return Integer.valueOf(Integer.parseInt(bghVar.b()));
        } catch (Exception unused) {
            f2b.g("DeviceSettingServiceImpl", "sportCastQueryMode parse fail, value=" + bghVar.b());
            return 0;
        }
    }

    @SuppressLint({"CheckResult"})
    public final void F4(Context context, String str) {
        w4(context, s4(str));
    }

    public final DeviceParam G4(String str) {
        f2b.o("DeviceSettingServiceImpl", "memory:" + toString() + ", process: " + c0f.a());
        UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(str);
        DeviceParam deviceParamCreateEmpty = DeviceParam.createEmpty();
        if (boundDeviceInfoByMac == null) {
            f2b.g("DeviceSettingServiceImpl", "Device info list is empty");
            deviceParamCreateEmpty.deviceMac = str;
            return deviceParamCreateEmpty;
        }
        f2b.o("DeviceSettingServiceImpl", "createToSleepModeSettingIntent success");
        deviceParamCreateEmpty.deviceMac = boundDeviceInfoByMac.getMac();
        deviceParamCreateEmpty.deviceBleMac = boundDeviceInfoByMac.getBleMac();
        deviceParamCreateEmpty.deviceVersion = boundDeviceInfoByMac.getFirmwareVersion();
        return deviceParamCreateEmpty;
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void L(Boolean bool, final ci3<Boolean> ci3Var) {
        f2b.o("DeviceSettingServiceImpl", "set menstrual cycle enable = " + bbo.h(bool.booleanValue()));
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null) {
            f2b.o("DeviceSettingServiceImpl", "Get device info fail only change db");
            jhh jhhVar = new jhh(null, null);
            SportHealthSetting sportHealthSetting = SportHealthSetting.MENSTRUAL_CYCLE_ENABLE;
            jhhVar.a0(sportHealthSetting, bbo.h(bool.booleanValue()), System.currentTimeMillis(), khh.a(sportHealthSetting)).D0(pz8.a()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.n36
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.C4(ci3Var, (Boolean) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.o36
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    ci3Var.onResult(Boolean.FALSE);
                }
            });
            return;
        }
        SHSettingManager sHSettingManagerV = SHSettingManager.v(userDeviceInfoH.getMac(), userDeviceInfoH.getModel());
        HashMap map = new HashMap();
        SportHealthSetting sportHealthSetting2 = SportHealthSetting.MENSTRUAL_CYCLE_ENABLE;
        map.put(sportHealthSetting2, bbo.h(bool.booleanValue()));
        sHSettingManagerV.p(sportHealthSetting2, map, new e43() { // from class: com.oplus.aiunit.vision.d36
            @Override // com.oplus.aiunit.vision.e43
            public final void a(SportHealthSetting sportHealthSetting3, int i) {
                ci3Var.onResult(Boolean.valueOf(i == 0));
            }
        });
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void N3(int i, int i2, int i3, ci3<Pair<Integer, String>> ci3Var) {
        new HrvSettingRepository().b(i, i2, i3, ci3Var);
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void O(String str, Boolean bool, final ci3<Boolean> ci3Var) {
        UserDeviceInfo userDeviceInfoU4 = u4(str);
        if (userDeviceInfoU4 == null) {
            f2b.g("DeviceSettingServiceImpl", "Get device info fail");
            ci3Var.onResult(Boolean.FALSE);
        } else {
            if (!apk.a(str).U3()) {
                t4(str, ci3Var);
                return;
            }
            SHSettingManager sHSettingManagerV = SHSettingManager.v(userDeviceInfoU4.getMac(), userDeviceInfoU4.getModel());
            HashMap map = new HashMap();
            SportHealthSetting sportHealthSetting = SportHealthSetting.OSA_ENABLE;
            map.put(sportHealthSetting, bbo.h(bool.booleanValue()));
            sHSettingManagerV.p(sportHealthSetting, map, new e43() { // from class: com.oplus.aiunit.vision.s36
                @Override // com.oplus.aiunit.vision.e43
                public final void a(SportHealthSetting sportHealthSetting2, int i) {
                    ci3Var.onResult(Boolean.valueOf(i == 0));
                }
            });
        }
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void Q3(String str, boolean z, final ci3<Boolean> ci3Var) {
        UserDeviceInfo userDeviceInfoU4 = u4(str);
        if (userDeviceInfoU4 == null) {
            f2b.g("DeviceSettingServiceImpl", "Get device info fail");
            ci3Var.onResult(Boolean.FALSE);
            return;
        }
        SHSettingManager sHSettingManagerV = SHSettingManager.v(userDeviceInfoU4.getMac(), userDeviceInfoU4.getModel());
        HashMap map = new HashMap();
        SportHealthSetting sportHealthSetting = SportHealthSetting.AUTO_STOP_AUDIO_FILE_ENABLE;
        map.put(sportHealthSetting, bbo.h(z));
        sHSettingManagerV.p(sportHealthSetting, map, new e43() { // from class: com.oplus.aiunit.vision.i36
            @Override // com.oplus.aiunit.vision.e43
            public final void a(SportHealthSetting sportHealthSetting2, int i) {
                ci3Var.onResult(Boolean.valueOf(i == 0));
            }
        });
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void R2(int i, int i2, final ci3<Boolean> ci3Var) {
        f2b.o("DeviceSettingServiceImpl", " enable measure unit british type = " + i + " value = " + i2);
        ip4 ip4Var = lo4.managerApi;
        if (!ip4Var.isCurrentConnected()) {
            ci3Var.onResult(Boolean.FALSE);
            f2b.o("DeviceSettingServiceImpl", " enable measure unit british fail device disconnected");
            return;
        }
        SportHealthSetting sportHealthSetting = i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? null : SportHealthSetting.TEMPERATURE_UNIT_VALUE : SportHealthSetting.HEIGHT_UNIT_VALUE : SportHealthSetting.CONSUME_UNIT_VALUE : SportHealthSetting.WEIGHT_UNIT_VALUE : SportHealthSetting.METRIC_IMPERIAL_UNIT_VALUE;
        UserDeviceInfo boundDeviceInfoByMac = ip4Var.getBoundDeviceInfoByMac(ip4Var.getCurrentConnectId());
        if (boundDeviceInfoByMac == null) {
            f2b.g("DeviceSettingServiceImpl", "enable measure unit british get device info fail");
            ci3Var.onResult(Boolean.FALSE);
        } else {
            SHSettingManager sHSettingManagerV = SHSettingManager.v(boundDeviceInfoByMac.getMac(), boundDeviceInfoByMac.getModel());
            HashMap map = new HashMap();
            map.put(sportHealthSetting, bbo.s(i2));
            sHSettingManagerV.p(sportHealthSetting, map, new e43() { // from class: com.oplus.aiunit.vision.t36
                @Override // com.oplus.aiunit.vision.e43
                public final void a(SportHealthSetting sportHealthSetting2, int i3) {
                    ci3Var.onResult(Boolean.valueOf(i3 == 0));
                }
            });
        }
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void W1(ci3<EcgActiveStateBean> ci3Var) {
        EcgActiveStateUtils.d(ci3Var);
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void Y() {
        f2b.o("DeviceSettingServiceImpl", "syncCloudStatusToDevice");
        l2m.a();
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    @SuppressLint({"CheckResult"})
    public void Z(String str, ci3<Boolean> ci3Var) {
        UserDeviceInfo userDeviceInfoU4 = u4(str);
        if (userDeviceInfoU4 == null) {
            f2b.g("DeviceSettingServiceImpl", "Get device info fail");
            ci3Var.onResult(Boolean.FALSE);
            return;
        }
        jhh jhhVar = new jhh(userDeviceInfoU4.getMac(), userDeviceInfoU4.getModel());
        SportHealthSetting sportHealthSetting = SportHealthSetting.SLEEP_REM_ENABLE;
        ocd ocdVarH0 = jhhVar.S(sportHealthSetting, khh.a(sportHealthSetting)).e0(new g98() { // from class: com.oplus.aiunit.vision.j36
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.B4((bgh) obj);
            }
        }).h0(oc0.b());
        Objects.requireNonNull(ci3Var);
        ocdVarH0.d(new q36(ci3Var));
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public boolean b() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH != null) {
            return b36.b(userDeviceInfoH.getModel()).b();
        }
        return false;
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public boolean c() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH != null) {
            return apk.a(userDeviceInfoH.getMac()).c();
        }
        f2b.g("DeviceSettingServiceImpl", "Device info is null when physical mental health");
        return false;
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void d0() {
        ResearchProjectUtils.b(0L);
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    @SuppressLint({"CheckResult"})
    public void f3(String str, ci3<Boolean> ci3Var) {
        UserDeviceInfo userDeviceInfoU4 = u4(str);
        if (userDeviceInfoU4 == null) {
            f2b.g("DeviceSettingServiceImpl", "Get device info fail");
            ci3Var.onResult(Boolean.FALSE);
        } else {
            if (!apk.a(str).U3()) {
                v4(str, ci3Var);
                return;
            }
            jhh jhhVar = new jhh(userDeviceInfoU4.getMac(), userDeviceInfoU4.getModel());
            SportHealthSetting sportHealthSetting = SportHealthSetting.OSA_ENABLE;
            ocd ocdVarH0 = jhhVar.S(sportHealthSetting, khh.a(sportHealthSetting)).e0(new g98() { // from class: com.oplus.aiunit.vision.r36
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return this.i.z4((bgh) obj);
                }
            }).h0(oc0.b());
            Objects.requireNonNull(ci3Var);
            ocdVarH0.d(new q36(ci3Var));
        }
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void g2(Context context) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("setting_device_params", G4(pcj.b()));
        bundle.putInt("sleep_setting_page_from", 1001);
        u1.c().a("/settings/watch/SleepAndRemindSettingActivity").withBundle("sleep_setting_bundle_key", bundle).navigation();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        f2b.o("DeviceSettingServiceImpl", "init");
        SHSettingsSyncMonitor sHSettingsSyncMonitor = SHSettingsSyncMonitor.a;
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void j3(int i, int i2) {
        new HrvSettingRepository().a(i, i2);
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void k(int i, final ci3<Boolean> ci3Var) {
        f2b.o("DeviceSettingServiceImpl", "changeSportCastQueryMode = " + i);
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null) {
            f2b.g("DeviceSettingServiceImpl", "changeSportCastQueryMode fail");
            ci3Var.onResult(Boolean.FALSE);
            return;
        }
        SHSettingManager sHSettingManagerV = SHSettingManager.v(userDeviceInfoH.getMac(), userDeviceInfoH.getModel());
        HashMap map = new HashMap();
        SportHealthSetting sportHealthSetting = SportHealthSetting.SPORT_CAST_QUERY_MODE;
        map.put(sportHealthSetting, bbo.s(i));
        sHSettingManagerV.p(sportHealthSetting, map, new e43() { // from class: com.oplus.aiunit.vision.h36
            @Override // com.oplus.aiunit.vision.e43
            public final void a(SportHealthSetting sportHealthSetting2, int i2) {
                ci3Var.onResult(Boolean.valueOf(i2 == 0));
            }
        });
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void k2(Context context, String str) {
        UserDeviceInfo userDeviceInfoU4 = u4(str);
        if (userDeviceInfoU4 == null) {
            f2b.g("DeviceSettingServiceImpl", "Device info is null when open sleep rem setting page, mac=" + d7b.a(str));
            return;
        }
        DeviceParam deviceParam = new DeviceParam();
        deviceParam.deviceMac = str;
        deviceParam.deviceModel = userDeviceInfoU4.getModel();
        deviceParam.deviceBleMac = userDeviceInfoU4.getBleMac();
        deviceParam.deviceVersion = userDeviceInfoU4.getFirmwareVersion();
        Intent intent = new Intent(context, (Class<?>) SleepRapidEyeMonitorSettingActivity.class);
        intent.putExtra("setting_device_params", deviceParam);
        context.startActivity(intent);
    }

    public final DeviceParam s4(String str) {
        DeviceParam deviceParam;
        UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(str);
        if (boundDeviceInfoByMac != null) {
            f2b.o("DeviceSettingServiceImpl", "Load device info for jump to setting page success");
            deviceParam = new DeviceParam();
            deviceParam.deviceMac = boundDeviceInfoByMac.getMac();
            deviceParam.deviceBleMac = boundDeviceInfoByMac.getBleMac();
            deviceParam.deviceVersion = boundDeviceInfoByMac.getFirmwareVersion();
            deviceParam.deviceModel = boundDeviceInfoByMac.getModel();
        } else {
            deviceParam = null;
        }
        return deviceParam == null ? DeviceParam.createEmpty() : deviceParam;
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void t1(Context context, String str) {
        UserDeviceInfo userDeviceInfoU4 = u4(str);
        if (userDeviceInfoU4 == null) {
            f2b.g("DeviceSettingServiceImpl", "Device info is null when open osa setting page, mac=" + d7b.a(str));
            return;
        }
        DeviceParam deviceParam = new DeviceParam();
        deviceParam.deviceMac = str;
        deviceParam.deviceModel = userDeviceInfoU4.getModel();
        deviceParam.deviceBleMac = userDeviceInfoU4.getBleMac();
        deviceParam.deviceVersion = userDeviceInfoU4.getFirmwareVersion();
        Intent intent = new Intent(context, (Class<?>) SnoringRiskAssessmentActivity.class);
        intent.putExtra("setting_device_params", deviceParam);
        context.startActivity(intent);
    }

    public void t4(String str, final ci3<Boolean> ci3Var) {
        UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(str);
        if (boundDeviceInfoByMac == null) {
            f2b.g("DeviceSettingServiceImpl", "Get device info fail");
            ci3Var.onResult(Boolean.FALSE);
            return;
        }
        SHSettingManager sHSettingManagerV = SHSettingManager.v(boundDeviceInfoByMac.getMac(), boundDeviceInfoByMac.getModel());
        HashMap map = new HashMap();
        map.put(SportHealthSetting.OXIMETRY, bbo.h(true));
        SportHealthSetting sportHealthSetting = SportHealthSetting.OXIMETRY_TYPE;
        map.put(sportHealthSetting, bbo.s(0));
        sHSettingManagerV.p(sportHealthSetting, map, new e43() { // from class: com.oplus.aiunit.vision.u36
            @Override // com.oplus.aiunit.vision.e43
            public final void a(SportHealthSetting sportHealthSetting2, int i) {
                ci3Var.onResult(Boolean.valueOf(i == 0));
            }
        });
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void u2(final ci3<Boolean> ci3Var) {
        f2b.o("DeviceSettingServiceImpl", "enableEcgActive() start");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strA = t84.a();
        if (!TextUtils.isEmpty(strA)) {
            EcgActiveStateUtils.c(jCurrentTimeMillis, strA, true, new ci3() { // from class: com.oplus.aiunit.vision.k36
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    EcgActiveStateBean ecgActiveStateBean = (EcgActiveStateBean) obj;
                    ci3Var.onResult(Boolean.valueOf(ecgActiveStateBean != null && ecgActiveStateBean.isActive));
                }
            });
        } else {
            f2b.g("DeviceSettingServiceImpl", "enableEcgActive() area is null");
            ci3Var.onResult(Boolean.FALSE);
        }
    }

    public final UserDeviceInfo u4(String str) {
        return lo4.managerApi.getBoundDeviceInfoByMac(str);
    }

    @SuppressLint({"CheckResult"})
    public void v4(String str, ci3<Boolean> ci3Var) {
        UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(str);
        if (boundDeviceInfoByMac == null) {
            f2b.g("DeviceSettingServiceImpl", "Get device info fail");
            ci3Var.onResult(Boolean.FALSE);
            return;
        }
        jhh jhhVar = new jhh(boundDeviceInfoByMac.getMac(), boundDeviceInfoByMac.getModel());
        SportHealthSetting sportHealthSetting = SportHealthSetting.OXIMETRY;
        ocd ocdVarH0 = jhhVar.S(sportHealthSetting, khh.a(sportHealthSetting)).e1(jhhVar.S(SportHealthSetting.OXIMETRY_TYPE, khh.a(sportHealthSetting)), new mk1() { // from class: com.oplus.aiunit.vision.v36
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return this.i.A4((bgh) obj, (bgh) obj2);
            }
        }).h0(oc0.b());
        Objects.requireNonNull(ci3Var);
        ocdVarH0.d(new q36(ci3Var));
    }

    public final void w4(Context context, @NotNull DeviceParam deviceParam) {
        u1.c().a("/settings/sporthealth/SHSettingMainActivity").withParcelable("setting_device_params", deviceParam).withString("settingsDeviceMac", deviceParam.deviceMac).withBoolean("stepAndCalorie", true).navigation(context);
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    @SuppressLint({"CheckResult"})
    public void x(String str, ci3<Boolean> ci3Var) {
        UserDeviceInfo userDeviceInfoU4 = u4(str);
        if (userDeviceInfoU4 == null) {
            f2b.g("DeviceSettingServiceImpl", "Get device info fail");
            ci3Var.onResult(Boolean.FALSE);
            return;
        }
        jhh jhhVar = new jhh(userDeviceInfoU4.getMac(), userDeviceInfoU4.getModel());
        SportHealthSetting sportHealthSetting = SportHealthSetting.AUTO_STOP_AUDIO_FILE_ENABLE;
        ocd ocdVarH0 = jhhVar.S(sportHealthSetting, khh.a(sportHealthSetting)).e0(new g98() { // from class: com.oplus.aiunit.vision.p36
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.x4((bgh) obj);
            }
        }).h0(oc0.b());
        Objects.requireNonNull(ci3Var);
        ocdVarH0.d(new q36(ci3Var));
    }

    public final /* synthetic */ Boolean x4(bgh bghVar) throws Throwable {
        f2b.o("DeviceSettingServiceImpl", "enable=" + bghVar);
        return Boolean.valueOf("1".equals(bghVar.b()));
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    public void y2() {
        f2b.o("DeviceSettingServiceImpl", "syncDeviceEcgActiveState()");
        EcgActiveStateUtils.e();
    }

    public final /* synthetic */ void y4(ci3 ci3Var, bgh bghVar) throws Throwable {
        f2b.o("DeviceSettingServiceImpl", "get menstrual cycle enable =" + bghVar.b());
        ci3Var.onResult(Boolean.valueOf("1".equals(bghVar.b())));
    }

    @Override // com.heytap.health.device_settings.setting.IDeviceSettingService
    @SuppressLint({"CheckResult"})
    public void z(Context context) {
        F4(context, lo4.managerApi.getCurrActiveMac());
    }

    public final /* synthetic */ Boolean z4(bgh bghVar) throws Throwable {
        f2b.o("DeviceSettingServiceImpl", "enable=" + bghVar);
        return Boolean.valueOf("1".equals(bghVar.b()));
    }
}
