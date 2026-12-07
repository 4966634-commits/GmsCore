package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.device_manager_base.ScreenType;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.es5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class onp {
    public HashMap<String, u51> a;
    public List<aw4> b;

    public static class a {
        public static final onp a = new onp();
    }

    public static onp l() {
        return a.a;
    }

    public final u51 c() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null) {
            hnp.d("WfMessageDistributor", "Reverse sync fail， device not connect");
            return null;
        }
        ExtraInfo extraInfo = userDeviceInfoH.getExtraInfo();
        if (extraInfo == null) {
            hnp.g("WfMessageDistributor", "extraInfo is null,check device is new devices.");
            return null;
        }
        Proto.DeviceInfo.Builder builderNewBuilder = Proto.DeviceInfo.newBuilder();
        builderNewBuilder.setDeviceMac(userDeviceInfoH.getMac()).setDeviceUniqueId(userDeviceInfoH.getDeviceUniqueId()).setModel(userDeviceInfoH.getModel()).setSku(userDeviceInfoH.getSkuCode()).setSkuName(userDeviceInfoH.getSku()).setFirmwareVersion(userDeviceInfoH.getOtaVersion()).setScreenHeight(extraInfo.getHeightPixel()).setScreenWidth(extraInfo.getWidthPixel()).setDeviceCategory(extraInfo.getH5DeviceType()).setScreenRadius(extraInfo.getScreenRadius()).setScreenType(extraInfo.getScreenType() == ScreenType.SCREEN_TYPE_SQUARE ? Proto.ScreenType.SCREEN_TYPE_SQUARE : Proto.ScreenType.SCREEN_TYPE_OVAL);
        Proto.DeviceInfo deviceInfoBuild = builderNewBuilder.build();
        hnp.a("WfMessageDistributor", "deviceInfo " + deviceInfoBuild);
        return p(deviceInfoBuild);
    }

    public final synchronized void d(Proto.WatchFaceMessage watchFaceMessage) {
        try {
            Proto.MessageHeader header = watchFaceMessage.getHeader();
            int protocolVersion = header.getProtocolVersion();
            String deviceUniqueId = "";
            if (protocolVersion == 0) {
                deviceUniqueId = rc8.a.d();
            } else if (protocolVersion == 1 || protocolVersion == 2) {
                deviceUniqueId = header.getDeviceUniqueId();
            }
            if (TextUtils.isEmpty(deviceUniqueId)) {
                UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
                if (userDeviceInfoH == null) {
                    hnp.d("WfMessageDistributor", "dispatchMsg sync fail， device not connect");
                } else {
                    deviceUniqueId = userDeviceInfoH.getDeviceUniqueId();
                }
            }
            u51 u51Var = this.a.get(deviceUniqueId);
            if (u51Var != null) {
                u51Var.d(watchFaceMessage);
            } else {
                hnp.d("WfMessageDistributor", "[dispatchMsg] --> try create deviceInfo to add manager ");
                u51 u51VarC = c();
                if (u51VarC != null) {
                    u51VarC.d(watchFaceMessage);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void e(Proto.WatchFaceMessage watchFaceMessage) {
        if (watchFaceMessage == null) {
            hnp.b("WfMessageDistributor", "[execute] --> Proto msg==null");
            return;
        }
        hnp.a("WfMessageDistributor", "[execute] --> received msg =" + watchFaceMessage.toString());
        Proto.MessageHeader header = watchFaceMessage.getHeader();
        boolean isAck = header.getIsAck();
        int commandId = header.getCommandId();
        String actionAnchor = header.getActionAnchor();
        if (commandId == 1 || commandId == 3) {
            e6c.b().g();
        }
        if (isAck) {
            if (header.getErrorCode() == 11) {
                e6c.b().d(watchFaceMessage, 11);
                return;
            } else {
                if (commandId != 2) {
                    e6c.b().e(actionAnchor);
                    return;
                }
                return;
            }
        }
        e6c.b().h(rvo.a(actionAnchor, commandId));
        if (commandId == 6) {
            return;
        }
        if (commandId == 1) {
            n(watchFaceMessage);
            return;
        }
        if (commandId == 25) {
            h7l.a(-1, 3);
            return;
        }
        if (header.getProtocolVersion() == 0 && commandId == 3) {
            n(watchFaceMessage);
        }
        d(watchFaceMessage);
    }

    public synchronized ConfigHolder f() {
        ConfigHolder configHolderE;
        try {
            String strD = rc8.a.d();
            Iterator<u51> it = this.a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    configHolderE = null;
                    break;
                }
                u51 next = it.next();
                if (TextUtils.equals(next.i(), strD)) {
                    configHolderE = next.e();
                    hnp.d("WfMessageDistributor", "[getConfigHolder] --> connected is rs");
                    break;
                }
            }
            if (configHolderE == null) {
                hnp.b("WfMessageDistributor", "[getConfigHolder] --> connected is watch, no SpecialBean");
            }
        } catch (Throwable th) {
            throw th;
        }
        return configHolderE;
    }

    public synchronized u51 g() {
        Proto.DeviceInfo deviceInfoH;
        try {
            Iterator<u51> it = this.a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    deviceInfoH = null;
                    break;
                }
                u51 next = it.next();
                if (TextUtils.equals(next.i(), rc8.a.d())) {
                    deviceInfoH = next.h();
                    break;
                }
            }
            if (deviceInfoH == null) {
                hnp.b("WfMessageDistributor", "[getCurrentDataManager] --> dataManager == null");
                return null;
            }
            return j(deviceInfoH);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Proto.DeviceInfo h() {
        Proto.DeviceInfo deviceInfoH;
        try {
            Iterator<u51> it = this.a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    deviceInfoH = null;
                    break;
                }
                u51 next = it.next();
                if (TextUtils.equals(next.i(), rc8.a.d())) {
                    deviceInfoH = next.h();
                    break;
                }
            }
            if (deviceInfoH == null) {
                hnp.b("WfMessageDistributor", "[getCurrentDeviceInfo] --> deviceInfo == null");
            }
        } catch (Throwable th) {
            throw th;
        }
        return deviceInfoH;
    }

    public synchronized List<BaseWatchFaceBean> i() {
        List<BaseWatchFaceBean> listK;
        try {
            String strD = rc8.a.d();
            Iterator<u51> it = this.a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    listK = null;
                    break;
                }
                u51 next = it.next();
                if (TextUtils.equals(next.i(), strD)) {
                    listK = next.k();
                    break;
                }
            }
            if (listK == null) {
                hnp.b("WfMessageDistributor", "[getCurrentFavorites] --> favorites == null");
            }
        } catch (Throwable th) {
            throw th;
        }
        return listK;
    }

    public synchronized u51 j(Proto.DeviceInfo deviceInfo) {
        return k(deviceInfo.getDeviceMac());
    }

    public synchronized u51 k(String str) {
        for (u51 u51Var : this.a.values()) {
            if (TextUtils.equals(u51Var.i(), str)) {
                return u51Var;
            }
        }
        hnp.b("WfMessageDistributor", "[getDataManager] --> dataManager is null , id=" + kpl.b(str));
        return null;
    }

    public synchronized void m(String str, rh1 rh1Var) {
        hnp.a("WfMessageDistributor", "[notifyDataChange] --> deviceMac=" + str + " , status=" + rh1Var);
        for (aw4 aw4Var : this.b) {
            if (TextUtils.equals(str, aw4Var.getDeviceMac())) {
                aw4Var.v7(rh1Var);
            }
        }
    }

    public final synchronized void n(Proto.WatchFaceMessage watchFaceMessage) {
        try {
            int protocolVersion = watchFaceMessage.getHeader().getProtocolVersion();
            if (protocolVersion == 0) {
                String strD = rc8.a.d();
                if (this.a.get(strD) == null) {
                    Proto.WatchFacesStatusSync statusSync = watchFaceMessage.getBody().getStatusSync();
                    Proto.DeviceInfo.Builder builderNewBuilder = Proto.DeviceInfo.newBuilder();
                    String model = statusSync.getModel();
                    builderNewBuilder.setDeviceMac(strD).setDeviceUniqueId(strD).setDeviceCategory(String.valueOf(1)).setModel(model).setSku(statusSync.getSkuCode()).setScreenHeight(statusSync.getScreenHeight()).setScreenWidth(statusSync.getScreenWidth()).setDensity(statusSync.getDensity()).setScaledDensity(statusSync.getScaledDensity()).setScreenType(Proto.ScreenType.SCREEN_TYPE_SQUARE);
                    if (model.equalsIgnoreCase("OW19W1") || model.equalsIgnoreCase("OW19W3")) {
                        builderNewBuilder.setScreenRadius(72);
                    } else {
                        builderNewBuilder.setScreenRadius(54);
                    }
                    hnp.a("WfMessageDistributor", "[onGetDeviceInfo] --> v0 create oplus dataManager, model=" + model + " , address=" + strD);
                    this.a.put(strD, new t0e(builderNewBuilder.build()));
                } else {
                    hnp.d("WfMessageDistributor", "[onGetDeviceInfo] --> v0, dateManager already exist!");
                }
            } else if (protocolVersion == 1 || protocolVersion == 2) {
                Proto.DeviceInfo deviceInfo = watchFaceMessage.getEnhanceBody().getDeviceInfo();
                u51 u51Var = this.a.get(deviceInfo.getDeviceUniqueId());
                deviceInfo.getModel();
                if (u51Var == null) {
                    p(deviceInfo);
                } else {
                    hnp.d("WfMessageDistributor", "[onGetDeviceInfo] --> v1, dataManager already exist update");
                    u51Var.G(deviceInfo);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void o(aw4 aw4Var) {
        if (aw4Var != null) {
            if (!this.b.contains(aw4Var)) {
                this.b.add(aw4Var);
                hnp.a("WfMessageDistributor", "[register] --> " + aw4Var.getClass().toString() + " register success");
            }
        }
    }

    public final u51 p(Proto.DeviceInfo deviceInfo) {
        String model = deviceInfo.getModel();
        String deviceUniqueId = deviceInfo.getDeviceUniqueId();
        if (((Boolean) ur5.e(model).a(new Function1() { // from class: com.oplus.aiunit.vision.jnp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).I7());
            }
        })).booleanValue()) {
            bbd bbdVar = new bbd(deviceInfo);
            this.a.put(deviceUniqueId, bbdVar);
            return bbdVar;
        }
        if (((Boolean) ur5.e(model).a(new Function1() { // from class: com.oplus.aiunit.vision.knp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).j8());
            }
        })).booleanValue()) {
            t0e t0eVar = new t0e(deviceInfo);
            this.a.put(deviceUniqueId, t0eVar);
            return t0eVar;
        }
        if (((Boolean) ur5.e(model).a(new Function1() { // from class: com.oplus.aiunit.vision.lnp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                DeviceModel deviceModel = (DeviceModel) obj;
                return Boolean.valueOf(deviceModel.S5() && !deviceModel.p8());
            }
        })).booleanValue()) {
            t4p t4pVar = new t4p(deviceInfo);
            this.a.put(deviceUniqueId, t4pVar);
            return t4pVar;
        }
        if (((Boolean) ur5.e(model).a(new Function1() { // from class: com.oplus.aiunit.vision.mnp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                DeviceModel deviceModel = (DeviceModel) obj;
                return Boolean.valueOf(deviceModel.e8() || deviceModel.D8(es5.BaseDevice.a.c.c));
            }
        })).booleanValue()) {
            tbd tbdVar = new tbd(deviceInfo);
            this.a.put(deviceUniqueId, tbdVar);
            return tbdVar;
        }
        if (((Boolean) ur5.e(model).a(new Function1() { // from class: com.oplus.aiunit.vision.nnp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).p8());
            }
        })).booleanValue()) {
            qmm qmmVar = new qmm(deviceInfo);
            this.a.put(deviceUniqueId, qmmVar);
            return qmmVar;
        }
        hnp.b("WfMessageDistributor", "[onGetDeviceInfo] --> v1 not support device category, category=" + deviceInfo.getDeviceCategory());
        return null;
    }

    public synchronized void q(String str) {
        Iterator<Map.Entry<String, u51>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            u51 value = it.next().getValue();
            if (value != null && TextUtils.equals(value.i(), str)) {
                value.C();
                it.remove();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        r0.remove();
        com.oplus.aiunit.vision.hnp.a("WfMessageDistributor", "[unregister] --> " + r4.getClass().toString() + " unregister success");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void r(aw4 aw4Var) {
        if (aw4Var != null) {
            if (this.b.contains(aw4Var)) {
                Iterator<aw4> it = this.b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (it.next() == aw4Var) {
                        break;
                    }
                }
            }
        }
    }

    public onp() {
        this.a = new HashMap<>();
        this.b = new ArrayList();
    }
}
