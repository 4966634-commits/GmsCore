package com.heytap.health.devicemanagerimpl.host;

import android.os.Binder;
import android.os.RemoteException;
import androidx.annotation.CallSuper;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.deviceinfo.IDeviceStateListener;
import com.heytap.health.devicemanager.lock.LockList;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.host.HDM1DeviceManager;
import com.oplus.aiunit.vision.b6e;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.evg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.huc;
import com.oplus.aiunit.vision.m0b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.n41;
import com.oplus.aiunit.vision.n93;
import com.oplus.aiunit.vision.p51;
import com.oplus.aiunit.vision.qf0;
import com.oplus.aiunit.vision.t8h;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.vvc;
import com.oplus.aiunit.vision.x8h;
import com.oplus.aiunit.vision.yc9;
import com.oplus.aiunit.vision.ze1;
import com.oplus.health.apiprovider.ClientManager;
import com.oplus.health.apiprovider.IServiceManager;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.Module;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0003J%\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010 \u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b&\u0010%J\u001d\u0010(\u001a\u00020\u00072\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0004¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0004H\u0000¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0004H\u0004¢\u0006\u0004\b-\u0010+J\u001f\u0010/\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u001eH\u0004¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001eH\u0004¢\u0006\u0004\b2\u00103J+\u00108\u001a\u00020\u00072\b\u00105\u001a\u0004\u0018\u0001042\u0010\u00107\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u000106H\u0015¢\u0006\u0004\b8\u00109R\u0014\u0010:\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b:\u0010;R \u0010=\u001a\b\u0012\u0004\u0012\u00020\u00040<8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R \u0010B\u001a\b\u0012\u0004\u0012\u00020\"0A8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E¨\u0006F"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/host/HDM1DeviceManager;", "Lcom/heytap/health/devicemanagerimpl/host/HDM0Heytap;", "<init>", "()V", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "old", "new", "", "copyDevicePartInfo", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "logAllDevice", "", "newDeviceInfos", "", "reason", "", "updateDeviceInfos", "(Ljava/util/List;Ljava/lang/String;)Z", "userDeviceInfo", "updateDeviceInfo", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Z", "", "getBoundDeviceInfos", "()Ljava/util/List;", IDeviceEvent.FLAG_MAC, "getBoundDeviceInfoByMac", "(Ljava/lang/String;)Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deleteDeviceByMac", "(Ljava/lang/String;)Z", "info", "", "connectStat", "updateConnectStateAndRunMode", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;ILjava/lang/String;)V", "Lcom/heytap/health/devicemanager/deviceinfo/IDeviceStateListener;", "listener", "addDeviceStateListener", "(Lcom/heytap/health/devicemanager/deviceinfo/IDeviceStateListener;)V", "removeDeviceStateListener", "deviceInfos", "notifyInfoUpdateListener", "(Ljava/util/List;)V", "notifyBatteryListener$device_manager_impl_release", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "notifyBatteryListener", "notifyConnectStateListener", "currState", "fixDeviceConStateToConnecting", "(Ljava/lang/String;I)I", "runMode", "runModeToConnectState", "(I)I", "Ljava/io/PrintWriter;", "writer", "", "param", "doDump", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", "TAG", "Ljava/lang/String;", "Lcom/heytap/health/devicemanager/lock/LockList;", "mDeviceInfos", "Lcom/heytap/health/devicemanager/lock/LockList;", "getMDeviceInfos", "()Lcom/heytap/health/devicemanager/lock/LockList;", "Lcom/oplus/aiunit/vision/m0b;", "mDeviceStateListener", "Lcom/oplus/aiunit/vision/m0b;", "getMDeviceStateListener", "()Lcom/oplus/aiunit/vision/m0b;", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHDM1DeviceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HDM1DeviceManager.kt\ncom/heytap/health/devicemanagerimpl/host/HDM1DeviceManager\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n+ 3 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n+ 4 ClientStrategy.kt\ncom/oplus/health/apiprovider/ClientStrategy\n*L\n1#1,347:1\n18#2,8:348\n18#2,8:356\n29#2,8:364\n29#2,8:372\n18#2,8:380\n17#2,9:393\n17#2,9:402\n31#3,5:388\n31#4,2:411\n30#4,9:413\n110#4:422\n39#4,5:423\n117#4:428\n44#4,65:429\n*S KotlinDebug\n*F\n+ 1 HDM1DeviceManager.kt\ncom/heytap/health/devicemanagerimpl/host/HDM1DeviceManager\n*L\n53#1:348,8\n100#1:356,8\n118#1:364,8\n124#1:372,8\n141#1:380,8\n205#1:393,9\n211#1:402,9\n169#1:388,5\n235#1:411,2\n235#1:413,9\n235#1:422\n235#1:423,5\n235#1:428\n235#1:429,65\n*E\n"})
/* loaded from: classes10.dex */
public abstract class HDM1DeviceManager extends HDM0Heytap {

    @NotNull
    private final String TAG = "HDM1DeviceManager";

    @NotNull
    private final LockList<UserDeviceInfo> mDeviceInfos = new LockList<>();

    @NotNull
    private final m0b<IDeviceStateListener> mDeviceStateListener = new m0b<>();

    private final void copyDevicePartInfo(UserDeviceInfo old, UserDeviceInfo userDeviceInfo) {
        userDeviceInfo.setConnectionState(old.getConnectionState());
        userDeviceInfo.setCapacityPercent(old.getCapacityPercent());
        String mac = userDeviceInfo.getMac();
        Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
        int iFixDeviceConStateToConnecting = fixDeviceConStateToConnecting(mac, userDeviceInfo.getConnectionState());
        if (iFixDeviceConStateToConnecting != 0) {
            userDeviceInfo.setConnectionState(iFixDeviceConStateToConnecting);
        }
    }

    private final void logAllDevice() {
        if (ml0.n()) {
            Iterator<UserDeviceInfo> it = this.mDeviceInfos.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                UserDeviceInfo next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                gp4.a(this.TAG, "logDevice:" + next);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyBatteryListener$lambda$20(HDM1DeviceManager hDM1DeviceManager, final UserDeviceInfo userDeviceInfo) {
        evg.b(hDM1DeviceManager.mDeviceStateListener, "notifyBatteryListener", new Function1() { // from class: com.oplus.aiunit.vision.ql8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HDM1DeviceManager.notifyBatteryListener$lambda$20$lambda$19(userDeviceInfo, (IDeviceStateListener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit notifyBatteryListener$lambda$20$lambda$19(UserDeviceInfo userDeviceInfo, IDeviceStateListener broadcastItem) throws RemoteException {
        Intrinsics.checkNotNullParameter(broadcastItem, "broadcastItem");
        broadcastItem.notifyUpdateBattery(userDeviceInfo, userDeviceInfo.getCapacityPercent());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyConnectStateListener$lambda$22(HDM1DeviceManager hDM1DeviceManager, final UserDeviceInfo userDeviceInfo) {
        evg.b(hDM1DeviceManager.mDeviceStateListener, "notifyConnectStateListener", new Function1() { // from class: com.oplus.aiunit.vision.ml8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HDM1DeviceManager.notifyConnectStateListener$lambda$22$lambda$21(userDeviceInfo, (IDeviceStateListener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit notifyConnectStateListener$lambda$22$lambda$21(UserDeviceInfo userDeviceInfo, IDeviceStateListener broadcastItem) throws RemoteException {
        Intrinsics.checkNotNullParameter(broadcastItem, "broadcastItem");
        broadcastItem.notifyUpdateConnectState(userDeviceInfo, userDeviceInfo.getConnectionState());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyInfoUpdateListener$lambda$16(HDM1DeviceManager hDM1DeviceManager, final List list) {
        evg.b(hDM1DeviceManager.mDeviceStateListener, "notifyInfoUpdateListener", new Function1() { // from class: com.oplus.aiunit.vision.nl8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HDM1DeviceManager.notifyInfoUpdateListener$lambda$16$lambda$15(list, (IDeviceStateListener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit notifyInfoUpdateListener$lambda$16$lambda$15(List list, IDeviceStateListener item) throws RemoteException {
        Intrinsics.checkNotNullParameter(item, "item");
        item.notifyUpdateDeviceInfos(new ArrayList(list));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyInfoUpdateListener$lambda$18(List list, HDM1DeviceManager hDM1DeviceManager) {
        boolean zC;
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                UserDeviceInfo userDeviceInfo = (UserDeviceInfo) it.next();
                i++;
                if (userDeviceInfo.isConnect()) {
                    i2++;
                }
                arrayList.add((uv5) ur5.b(userDeviceInfo).a(new Function1() { // from class: com.oplus.aiunit.vision.ll8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HDM1DeviceManager.notifyInfoUpdateListener$lambda$18$lambda$17((uv5) obj);
                    }
                }));
            }
            n93 n93Var = n93.a;
            String str = "have device,deviceSize:" + i + ",connectSize:" + i2;
            f2b.c("ClientStrategy", "notifyStrategyByListForeach " + n93Var.a() + ",strategyBean:" + arrayList + ",reason:" + str);
            ClientManager clientManager = ClientManager.getInstance();
            for (qf0 qf0Var : clientManager.getConfigMap().values()) {
                ze1 ze1Var = qf0Var.e;
                Intrinsics.checkNotNull(ze1Var);
                if (!(ze1Var instanceof vvc)) {
                    Class clsA = ze1Var.a();
                    if (!clsA.isAssignableFrom(uv5.class)) {
                        f2b.c("ClientStrategy", qf0Var + " isAssignableFrom continue,strategyTClass:" + clsA + ",dataTClass:" + uv5.class);
                    } else if (arrayList.isEmpty()) {
                        if (!n93Var.a().isEmpty() && n93Var.a().contains(qf0Var)) {
                            clientManager.removeService(qf0Var.b, qf0Var.c);
                            n93Var.a().remove(qf0Var);
                        }
                        f2b.c("ClientStrategy", "strategyBean.isEmpty()");
                    } else {
                        if (ze1Var instanceof n41) {
                            Iterator it2 = arrayList.iterator();
                            zC = false;
                            while (it2.hasNext()) {
                                zC |= ((n41) ze1Var).c(it2.next());
                                if (zC) {
                                    break;
                                }
                            }
                        } else if (ze1Var instanceof p51) {
                            zC = ((p51) ze1Var).b(arrayList);
                        }
                        f2b.c("ClientStrategy", "notifyStrategyByListForeach ApiConfig:" + qf0Var + " strategyResult:" + zC);
                        if (n93Var.a().contains(qf0Var)) {
                            if (!zC) {
                                clientManager.removeService(qf0Var.b, qf0Var.c);
                                n93Var.a().remove(qf0Var);
                            }
                        } else if (zC) {
                            try {
                                IServiceManager iServiceManagerE = clientManager.getHelper().e(qf0Var.c, true);
                                if (iServiceManagerE != null) {
                                    iServiceManagerE.getService(qf0Var.b, true);
                                    List<qf0> listA = n93Var.a();
                                    Intrinsics.checkNotNull(qf0Var);
                                    listA.add(qf0Var);
                                }
                            } catch (Exception e) {
                                f2b.g("ClientStrategy", "Exception e:" + e);
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            gp4.b(hDM1DeviceManager.TAG, "notifyStrategy error " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uv5 notifyInfoUpdateListener$lambda$18$lambda$17(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateConnectStateAndRunMode$lambda$12$lambda$11(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.R7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateDeviceInfos$lambda$2$lambda$1(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.v8();
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void addDeviceStateListener(@NotNull IDeviceStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        gp4.a(this.TAG, "addDeviceStateListener: " + Binder.getCallingPid() + " " + listener.asBinder());
        m0b<IDeviceStateListener> m0bVar = this.mDeviceStateListener;
        try {
            m0bVar.writeLock();
            m0bVar.register(listener);
        } finally {
            m0bVar.writeUnLock();
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public boolean deleteDeviceByMac(@Nullable String mac) {
        boolean z;
        LockList<UserDeviceInfo> lockList = this.mDeviceInfos;
        try {
            lockList.writeLock();
            Iterator<UserDeviceInfo> it = lockList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                UserDeviceInfo next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (UserDeviceInfo.isSameDevice(next, mac)) {
                    it.remove();
                    gp4.d(this.TAG, "deleteDeviceByMac " + d7b.a(mac));
                    notifyInfoUpdateListener(lockList);
                    z = true;
                    break;
                }
            }
            if (lockList.isEmpty()) {
                setCurrActiveMac("", "delete device,not devices");
            }
            lockList.writeUnLock();
            return z;
        } catch (Throwable th) {
            lockList.writeUnLock();
            throw th;
        }
    }

    @Override // com.heytap.health.devicemanagerimpl.host.HDM0Heytap
    @CallSuper
    public void doDump(@Nullable PrintWriter writer, @Nullable String[] param) {
        super.doDump(writer, param);
        logAllDevice();
    }

    public final int fixDeviceConStateToConnecting(@NotNull String mac, int currState) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        int wearosConnectState = UserDeviceInfo.getWearosConnectState(currState);
        if (wearosConnectState == 0 && UserDeviceInfo.isConnecteding(currState)) {
            return 101;
        }
        String currConnectIngMac = getCurrConnectIngMac();
        if (currConnectIngMac == null || !isIdenticalNode(mac, currConnectIngMac)) {
            return currState;
        }
        int i = wearosConnectState + 101;
        gp4.d(this.TAG, "copyDevicePartInfo " + d7b.a(currConnectIngMac) + " change connect state to connecting 101");
        return i;
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    @Nullable
    public UserDeviceInfo getBoundDeviceInfoByMac(@Nullable String mac) {
        UserDeviceInfo userDeviceInfo;
        LockList<UserDeviceInfo> lockList = this.mDeviceInfos;
        try {
            lockList.readLock();
            Iterator<UserDeviceInfo> it = lockList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                if (!it.hasNext()) {
                    userDeviceInfo = null;
                    break;
                }
                UserDeviceInfo next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                userDeviceInfo = next;
                if (UserDeviceInfo.isSameDevice(userDeviceInfo, mac)) {
                    gp4.a(this.TAG, "getBoundDeviceInfoByMac find " + d7b.a(mac) + " by service");
                    break;
                }
            }
            if (userDeviceInfo == null) {
                gp4.b(this.TAG, "getBoundDeviceInfoByMac not find " + d7b.a(mac));
                Unit unit = Unit.INSTANCE;
            }
            lockList.readUnLock();
            return userDeviceInfo;
        } catch (Throwable th) {
            lockList.readUnLock();
            throw th;
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    @NotNull
    public List<UserDeviceInfo> getBoundDeviceInfos() {
        LockList<UserDeviceInfo> lockList = this.mDeviceInfos;
        try {
            lockList.readLock();
            return new ArrayList(lockList);
        } finally {
            lockList.readUnLock();
        }
    }

    @NotNull
    public final LockList<UserDeviceInfo> getMDeviceInfos() {
        return this.mDeviceInfos;
    }

    @NotNull
    public final m0b<IDeviceStateListener> getMDeviceStateListener() {
        return this.mDeviceStateListener;
    }

    public final void notifyBatteryListener$device_manager_impl_release(@NotNull final UserDeviceInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        gp4.d(this.TAG, "notifyBatteryListener " + d7b.a(info.getMac()) + ",battery:" + info.getCapacityPercent());
        getMDispatchThread().execute(new Runnable() { // from class: com.oplus.aiunit.vision.ol8
            @Override // java.lang.Runnable
            public final void run() {
                HDM1DeviceManager.notifyBatteryListener$lambda$20(this.i, info);
            }
        });
    }

    public final void notifyConnectStateListener(@NotNull final UserDeviceInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        gp4.d(this.TAG, "notifyConnectStateListener " + d7b.a(info.getMac()) + ",connectstate:" + info.getConnectionState());
        getMDispatchThread().execute(new Runnable() { // from class: com.oplus.aiunit.vision.rl8
            @Override // java.lang.Runnable
            public final void run() {
                HDM1DeviceManager.notifyConnectStateListener$lambda$22(this.i, info);
            }
        });
    }

    public final void notifyInfoUpdateListener(@NotNull final List<? extends UserDeviceInfo> deviceInfos) {
        Intrinsics.checkNotNullParameter(deviceInfos, "deviceInfos");
        getMDispatchThread().execute(new Runnable() { // from class: com.oplus.aiunit.vision.sl8
            @Override // java.lang.Runnable
            public final void run() {
                HDM1DeviceManager.notifyInfoUpdateListener$lambda$16(this.i, deviceInfos);
            }
        });
        getMDispatchThread().execute(new Runnable() { // from class: com.oplus.aiunit.vision.tl8
            @Override // java.lang.Runnable
            public final void run() {
                HDM1DeviceManager.notifyInfoUpdateListener$lambda$18(deviceInfos, this);
            }
        });
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void removeDeviceStateListener(@Nullable IDeviceStateListener listener) {
        m0b<IDeviceStateListener> m0bVar = this.mDeviceStateListener;
        try {
            m0bVar.writeLock();
            m0bVar.unregister(listener);
        } finally {
            m0bVar.writeUnLock();
        }
    }

    public final int runModeToConnectState(int runMode) {
        if (x8h.a(runMode)) {
            return 105;
        }
        if (x8h.b(runMode)) {
            return 104;
        }
        return x8h.c(runMode) ? 103 : 102;
    }

    public final void updateConnectStateAndRunMode(@NotNull UserDeviceInfo info, int connectStat, @NotNull String reason) {
        Module mainModule;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(reason, "reason");
        String mac = info.getMac();
        gp4.d(this.TAG, "updateConnectStateAndRunMode " + d7b.a(mac) + " connectStat:" + connectStat + " reason:" + reason);
        huc hucVar = yc9.NodeApi;
        Node nodeByMac = hucVar.getNodeByMac(mac);
        if (nodeByMac == null || (mainModule = nodeByMac.getMainModule()) == null) {
            return;
        }
        Module stubModule = nodeByMac.getStubModule();
        Object objA = b6e.a(info);
        if (!(objA instanceof DeviceModel)) {
            throw new RuntimeException(objA + " not is " + DeviceModel.class.getCanonicalName());
        }
        int runMode = 0;
        if (((DeviceModel) objA).L8()) {
            if (hucVar.isConnected(mainModule.getMacAddress())) {
                t8h t8hVar = yc9.RunModeApi;
                String macAddress = mainModule.getMacAddress();
                Intrinsics.checkNotNullExpressionValue(macAddress, "getMacAddress(...)");
                runMode = t8hVar.getRunMode(macAddress);
            } else {
                gp4.d(this.TAG, "updateConnectStateAndRunMode device not connect");
            }
        } else if (stubModule != null && stubModule.getState() == 2 && ((Boolean) ur5.b(info).a(new Function1() { // from class: com.oplus.aiunit.vision.pl8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(HDM1DeviceManager.updateConnectStateAndRunMode$lambda$12$lambda$11((uv5) obj));
            }
        })).booleanValue()) {
            runMode = 4;
        } else if (hucVar.isConnected(mac) || UserDeviceInfo.isConnected(connectStat)) {
            runMode = 1;
        }
        int iRunModeToConnectState = runModeToConnectState(runMode);
        gp4.d(this.TAG, "curr mac:" + d7b.a(info.getMac()) + ",connectState:" + info.getConnectionState() + ",newconnectState:" + iRunModeToConnectState + ",runMode:" + runMode + ",reason:" + reason);
        if (info.checkConnectEqual(iRunModeToConnectState)) {
            return;
        }
        info.setConnectionState(iRunModeToConnectState);
        notifyConnectStateListener(info);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004b, code lost:
    
        r0.remove(r3);
        r0.add(r6);
        notifyInfoUpdateListener(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0054, code lost:
    
        r1 = true;
     */
    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean updateDeviceInfo(@NotNull UserDeviceInfo userDeviceInfo) {
        Intrinsics.checkNotNullParameter(userDeviceInfo, "userDeviceInfo");
        boolean z = false;
        if (getBoundDeviceInfoByMac(userDeviceInfo.getMac()) == null) {
            gp4.b(this.TAG, "updateDeviceInfo not fin " + d7b.a(userDeviceInfo.getMac()));
            return false;
        }
        gp4.a(this.TAG, "updateDeviceInfo " + userDeviceInfo);
        LockList<UserDeviceInfo> lockList = this.mDeviceInfos;
        try {
            lockList.writeLock();
            Iterator<UserDeviceInfo> it = lockList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                UserDeviceInfo next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                UserDeviceInfo userDeviceInfo2 = next;
                if (UserDeviceInfo.isSameDevice(userDeviceInfo2, userDeviceInfo)) {
                    break;
                }
            }
            return z;
        } finally {
            lockList.writeUnLock();
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public boolean updateDeviceInfos(@NotNull List<? extends UserDeviceInfo> newDeviceInfos, @NotNull String reason) {
        boolean z;
        Intrinsics.checkNotNullParameter(newDeviceInfos, "newDeviceInfos");
        Intrinsics.checkNotNullParameter(reason, "reason");
        gp4.d(this.TAG, "updateDeviceInfos: " + Binder.getCallingPid() + " reason:" + reason + " " + ((Object) (ml0.n() ? newDeviceInfos.toString() : "")));
        LockList<UserDeviceInfo> lockList = this.mDeviceInfos;
        try {
            lockList.writeLock();
            if (newDeviceInfos.isEmpty()) {
                gp4.d(this.TAG, "updateDeviceInfos is empty");
                setCurrActiveMac("", "device is empty");
                lockList.clear();
                notifyInfoUpdateListener(lockList);
                z = false;
            } else {
                for (UserDeviceInfo userDeviceInfo : newDeviceInfos) {
                    Iterator<UserDeviceInfo> it = lockList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        UserDeviceInfo next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        UserDeviceInfo userDeviceInfo2 = next;
                        if (UserDeviceInfo.isSameDevice(userDeviceInfo2, userDeviceInfo)) {
                            copyDevicePartInfo(userDeviceInfo2, userDeviceInfo);
                        }
                    }
                }
                if (Intrinsics.areEqual(lockList, newDeviceInfos)) {
                    gp4.b(this.TAG, "updateDeviceInfos no update,reason:" + reason);
                } else {
                    lockList.clear();
                    lockList.addAll(newDeviceInfos);
                    Iterator<UserDeviceInfo> it2 = lockList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        UserDeviceInfo next2 = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                        UserDeviceInfo userDeviceInfo3 = next2;
                        String currActiveMac = getCurrActiveMac();
                        if ((currActiveMac == null || currActiveMac.length() == 0) && ((Boolean) ur5.e(userDeviceInfo3.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.ul8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(HDM1DeviceManager.updateDeviceInfos$lambda$2$lambda$1((DeviceModel) obj));
                            }
                        })).booleanValue()) {
                            setCurrActiveMac(userDeviceInfo3.getMac(), "updateDeviceInfos set first device active," + reason);
                        }
                        updateConnectStateAndRunMode(userDeviceInfo3, userDeviceInfo3.getConnectionState(), reason);
                    }
                    logAllDevice();
                    notifyInfoUpdateListener(lockList);
                }
                z = true;
            }
            return z;
        } finally {
            lockList.writeUnLock();
        }
    }
}
