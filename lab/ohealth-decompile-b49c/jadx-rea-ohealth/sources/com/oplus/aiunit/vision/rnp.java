package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch0.watchface.datamanager.common.ConfigHolder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class rnp {
    public HashMap<String, t51> a;
    public List<zv4> b;

    public static class a {
        public static final rnp a = new rnp();
    }

    public static rnp j() {
        return a.a;
    }

    public final synchronized void a(Proto.WatchFaceMessage watchFaceMessage) {
        try {
            t51 t51Var = this.a.get(gvo.a());
            if (t51Var != null) {
                t51Var.b(watchFaceMessage);
            } else {
                hnp.b("WfMessageDistributor", "[dispatchMsg] --> no data manager found");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void b(Proto.WatchFaceMessage watchFaceMessage) {
        if (watchFaceMessage == null) {
            hnp.b("WfMessageDistributor", "[execute] --> Proto msg==null");
            return;
        }
        hnp.a("WfMessageDistributor", "[execute] --> received msg =" + watchFaceMessage.toString());
        Proto.MessageHeader header = watchFaceMessage.getHeader();
        boolean isAck = header.getIsAck();
        int commandId = header.getCommandId();
        String actionAnchor = header.getActionAnchor();
        if (commandId == 3) {
            f6c.b().g();
        }
        if (isAck) {
            if (commandId != 2) {
                f6c.b().e(actionAnchor);
                return;
            }
            return;
        }
        f6c.b().h(qvo.a(actionAnchor, commandId));
        if (commandId == 6) {
            vza.e().d(watchFaceMessage);
            return;
        }
        if (commandId == 1) {
            l(watchFaceMessage);
            return;
        }
        if (header.getProtocolVersion() == 0 && commandId == 3) {
            l(watchFaceMessage);
        }
        a(watchFaceMessage);
    }

    public ConfigHolder c() {
        ConfigHolder configHolderC;
        Iterator<t51> it = this.a.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                configHolderC = null;
                break;
            }
            t51 next = it.next();
            if (TextUtils.equals(next.e(), gvo.a())) {
                configHolderC = next.c();
                hnp.d("WfMessageDistributor", "[getConfigHolder] --> connected is rs");
                break;
            }
        }
        if (configHolderC == null) {
            hnp.b("WfMessageDistributor", "[getConfigHolder] --> connected is watch, no SpecialBean");
        }
        return configHolderC;
    }

    public t51 d() {
        Proto.DeviceInfo deviceInfoD;
        Iterator<t51> it = this.a.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                deviceInfoD = null;
                break;
            }
            t51 next = it.next();
            if (TextUtils.equals(next.e(), gvo.a())) {
                deviceInfoD = next.d();
                break;
            }
        }
        if (deviceInfoD != null) {
            return g(deviceInfoD);
        }
        hnp.b("WfMessageDistributor", "[getCurrentDataManager] --> dataManager == null");
        return null;
    }

    public Proto.DeviceInfo e() {
        Proto.DeviceInfo deviceInfoD;
        Iterator<t51> it = this.a.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                deviceInfoD = null;
                break;
            }
            t51 next = it.next();
            if (TextUtils.equals(next.e(), gvo.a())) {
                deviceInfoD = next.d();
                break;
            }
        }
        if (deviceInfoD == null) {
            hnp.b("WfMessageDistributor", "[getCurrentDeviceInfo] --> deviceInfo == null");
        }
        return deviceInfoD;
    }

    public List<BaseWatchFaceBean> f() {
        List<BaseWatchFaceBean> listG;
        Iterator<t51> it = this.a.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                listG = null;
                break;
            }
            t51 next = it.next();
            if (TextUtils.equals(next.e(), gvo.a())) {
                listG = next.g();
                break;
            }
        }
        if (listG == null) {
            hnp.b("WfMessageDistributor", "[getCurrentFavorites] --> favorites == null");
        }
        return listG;
    }

    public t51 g(Proto.DeviceInfo deviceInfo) {
        return h(deviceInfo.getDeviceMac());
    }

    public t51 h(String str) {
        for (t51 t51Var : this.a.values()) {
            if (TextUtils.equals(t51Var.e(), str)) {
                return t51Var;
            }
        }
        hnp.g("WfMessageDistributor", "[getDataManager] --> dataManager is null , id=" + kpl.b(str));
        return null;
    }

    public HashMap<String, t51> i() {
        return this.a;
    }

    public synchronized void k(String str, int i, int i2) {
        hnp.a("WfMessageDistributor", "[notifyDataChange] --> deviceMac=" + str + " , status=" + i);
        for (zv4 zv4Var : this.b) {
            if (TextUtils.equals(str, zv4Var.getDeviceMac())) {
                zv4Var.g8(i, i2);
            }
        }
    }

    public final synchronized void l(Proto.WatchFaceMessage watchFaceMessage) {
        try {
            int protocolVersion = watchFaceMessage.getHeader().getProtocolVersion();
            if (protocolVersion == 0) {
                String strA = gvo.a();
                if (this.a.get(strA) == null) {
                    Proto.WatchFacesStatusSync statusSync = watchFaceMessage.getBody().getStatusSync();
                    Proto.DeviceInfo.Builder builderNewBuilder = Proto.DeviceInfo.newBuilder();
                    String model = statusSync.getModel();
                    builderNewBuilder.setDeviceMac(strA).setDeviceUniqueId(strA).setDeviceCategory(String.valueOf(1)).setModel(model).setSku(statusSync.getSkuCode()).setScreenHeight(statusSync.getScreenHeight()).setScreenWidth(statusSync.getScreenWidth()).setDensity(statusSync.getDensity()).setScaledDensity(statusSync.getScaledDensity()).setScreenType(Proto.ScreenType.SCREEN_TYPE_SQUARE);
                    if (model.equalsIgnoreCase("OW19W1") || model.equalsIgnoreCase("OW19W3")) {
                        builderNewBuilder.setScreenRadius(72);
                    } else {
                        builderNewBuilder.setScreenRadius(54);
                    }
                    hnp.a("WfMessageDistributor", "[onGetDeviceInfo] --> v0 create oppo dataManager, model=" + model + " , address=" + strA);
                    this.a.put(strA, new und(builderNewBuilder.build()));
                } else {
                    hnp.d("WfMessageDistributor", "[onGetDeviceInfo] --> v0, dateManager already exist!");
                }
            } else if (protocolVersion == 1) {
                Proto.DeviceInfo deviceInfo = watchFaceMessage.getEnhanceBody().getDeviceInfo();
                String deviceMac = deviceInfo.getDeviceMac();
                t51 t51Var = this.a.get(deviceMac);
                if (t51Var != null) {
                    hnp.d("WfMessageDistributor", "[onGetDeviceInfo] --> v1, dataManager already exist, update");
                    t51Var.q(deviceInfo);
                } else if (bt3.a(3, deviceInfo)) {
                    hnp.a("WfMessageDistributor", "[onGetDeviceInfo] --> v1 create rs dataManager, deviceMac=" + deviceMac);
                    this.a.put(deviceMac, new e8h(deviceInfo));
                } else if (bt3.a(1, deviceInfo)) {
                    hnp.a("WfMessageDistributor", "[onGetDeviceInfo] --> v1 create oppo dataManager, deviceMac=" + deviceMac);
                    this.a.put(deviceMac, new und(deviceInfo));
                } else {
                    hnp.b("WfMessageDistributor", "[onGetDeviceInfo] --> v1 not support device category, category=" + deviceInfo.getDeviceCategory());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void m(zv4 zv4Var) {
        if (zv4Var != null) {
            if (!this.b.contains(zv4Var)) {
                this.b.add(zv4Var);
                hnp.a("WfMessageDistributor", "[register] --> " + zv4Var.getClass().toString() + " register success");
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
    public synchronized void n(zv4 zv4Var) {
        if (zv4Var != null) {
            if (this.b.contains(zv4Var)) {
                Iterator<zv4> it = this.b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (it.next() == zv4Var) {
                        break;
                    }
                }
            }
        }
    }

    public rnp() {
        this.a = new HashMap<>();
        this.b = new ArrayList();
    }
}
