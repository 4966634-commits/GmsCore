package com.oplus.aiunit.vision;

import android.os.RemoteException;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.devicemanager.client.CDM1DeviceManager;
import com.heytap.health.devicemanager.client.params.ConnectParams;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicemanager.lock.MacKeyLockDMHashMap;
import com.heytap.health.devicemanager.manager.IDeviceManager;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.tq5;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0019\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001c\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u001aJ%\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010 \u001a\u00020\u0013¢\u0006\u0004\b!\u0010\"J\u001d\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b&\u0010'J%\u0010*\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b,\u0010\u0010J\r\u0010-\u001a\u00020\r¢\u0006\u0004\b-\u0010\u0012J\u000f\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u0004\u0018\u00010.2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\r2\u0006\u00102\u001a\u000201¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b7\u0010\u0010J\r\u00108\u001a\u00020\r¢\u0006\u0004\b8\u0010\u0012R\u0014\u0010;\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b9\u0010:R\u001c\u0010@\u001a\b\u0012\u0004\u0012\u00020=0<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010:R\u0016\u0010G\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010:¨\u0006H"}, d2 = {"Lcom/oplus/aiunit/vision/i72;", "Lcom/heytap/health/devicemanager/client/CDM1DeviceManager;", "<init>", "()V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/devicemanager/client/params/ConnectParams;", "dmParams", "Y0", "(Lcom/heytap/health/devicemanager/client/params/ConnectParams;)V", "Lcom/heytap/health/devicemanager/client/params/DMPairParams;", "a1", "(Lcom/heytap/health/devicemanager/client/params/DMPairParams;)V", "", IDeviceEvent.FLAG_MAC, "v1", "(Ljava/lang/String;)V", "l1", "()Ljava/lang/String;", "", "disWearos", "e1", "(Lcom/heytap/health/devicemanager/client/params/DMPairParams;Z)V", "bleMac", "model", "r1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "reason", "q1", "intercept", "w1", "(Ljava/lang/String;ZLjava/lang/String;)V", "autoCreate", "z1", "(Ljava/lang/String;Z)V", XmlReader.VALUE_DISABLE, "c1", "(ZLjava/lang/String;)Z", "t1", "(Ljava/lang/String;Ljava/lang/String;)V", "", ServiceNodeBundleKeys.CONNECT_STATE, "B1", "(Ljava/lang/String;ILjava/lang/String;)V", "r0", "i1", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "g1", "()Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "Lcom/oplus/aiunit/vision/tq5;", "deviceRole", "h1", "(Lcom/oplus/aiunit/vision/tq5;)Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "j1", "(Lcom/oplus/aiunit/vision/tq5;)Ljava/lang/String;", "y1", "m1", "q", "Ljava/lang/String;", "TAG", "Lcom/heytap/health/devicemanager/lock/MacKeyLockDMHashMap;", "Lcom/oplus/aiunit/vision/tea;", "r", "Lcom/heytap/health/devicemanager/lock/MacKeyLockDMHashMap;", "mInterceptMap", CmcdData.STREAMING_FORMAT_SS, "Ljava/lang/Boolean;", "mDisableTryConnect", "t", "mCurrActiveMac", "u", "mThirdpartySelectMac", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCDM2Connect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CDM2Connect.kt\ncom/heytap/health/devicemanager/client/CDM2Connect\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n*L\n1#1,275:1\n28#2,9:276\n28#2,9:285\n17#2,9:294\n*S KotlinDebug\n*F\n+ 1 CDM2Connect.kt\ncom/heytap/health/devicemanager/client/CDM2Connect\n*L\n54#1:276,9\n61#1:285,9\n166#1:294,9\n*E\n"})
/* loaded from: classes10.dex */
public class i72 extends CDM1DeviceManager {

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public Boolean mDisableTryConnect;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public volatile String mThirdpartySelectMac;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "CDM2Connect";

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public MacKeyLockDMHashMap<InterceptBean> mInterceptMap = new MacKeyLockDMHashMap<>();

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public volatile String mCurrActiveMac = "";

    public i72() {
        String strC = ifi.c(jf8.a(), "thirdparty_select_mac");
        this.mThirdpartySelectMac = strC != null ? strC : "";
    }

    public static final Unit A1(String str, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.retryConnect(str);
        return Unit.INSTANCE;
    }

    public static final Unit C1(String str, int i, String str2, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.updateDeviceConnectState(str, i, str2);
        return Unit.INSTANCE;
    }

    public static final Object Z0(ConnectParams connectParams, i72 i72Var, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setCurrActiveMac(connectParams.getId(), connectParams.getReason());
        it.setInterceptDevice(connectParams.getId(), false, connectParams.getReason());
        UserDeviceInfo userDeviceInfoH0 = i72Var.h0(connectParams.getId());
        if (userDeviceInfoH0 == null) {
            gp4.d(i72Var.TAG, "connectDeviceByMac no find device " + d7b.a(connectParams.getId()));
            it.connectDeviceByMac(connectParams);
            return Unit.INSTANCE;
        }
        gp4.d(i72Var.TAG, "connectDeviceByMac connectState:" + userDeviceInfoH0.getConnectionState());
        if (userDeviceInfoH0.isDisconnectedByOppo() || userDeviceInfoH0.isConnecting()) {
            it.connectDeviceByMac(connectParams);
        }
        if (i72Var.k() && (userDeviceInfoH0.isDisconnectedByWearos() || userDeviceInfoH0.isConnectedByWearosCloud())) {
            lo4.devicePrimary.wearOsNodeApi.e(b6o.a(userDeviceInfoH0), connectParams.getReason());
        }
        return userDeviceInfoH0;
    }

    public static final Unit b1(DMPairParams dMPairParams, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setCurrActiveMac(dMPairParams.getId(), dMPairParams.getReason());
        it.setInterceptDevice(dMPairParams.getId(), false, dMPairParams.getReason());
        it.connectDeviceByPair(dMPairParams);
        return Unit.INSTANCE;
    }

    public static final boolean d1(boolean z, String str, IDeviceManager it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.disableTryConnect(z, str);
    }

    public static final Object f1(i72 i72Var, DMPairParams dMPairParams, boolean z, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        UserDeviceInfo userDeviceInfoH0 = i72Var.h0(dMPairParams.getId());
        if (userDeviceInfoH0 == null) {
            gp4.d(i72Var.TAG, "disconnectDeviceByMac no find device " + d7b.a(dMPairParams.getId()));
            it.disconnectDeviceByMac(dMPairParams);
            return Unit.INSTANCE;
        }
        gp4.d(i72Var.TAG, "disconnectDeviceByMac connectState:" + userDeviceInfoH0.getConnectionState() + " disWearos:" + z);
        it.disconnectDeviceByMac(dMPairParams);
        if (z && i72Var.k() && userDeviceInfoH0.isConnectedByWearos()) {
            lo4.devicePrimary.wearOsNodeApi.disconnectNode(b6o.a(userDeviceInfoH0), dMPairParams.getReason());
        }
        return userDeviceInfoH0;
    }

    public static final String k1(i72 i72Var, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        String currActiveMac = it.getCurrActiveMac();
        Intrinsics.checkNotNullExpressionValue(currActiveMac, "getCurrActiveMac(...)");
        i72Var.mCurrActiveMac = currActiveMac;
        return i72Var.mCurrActiveMac;
    }

    public static final Unit n1(i72 i72Var, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        String currActiveMac = it.getCurrActiveMac();
        Intrinsics.checkNotNullExpressionValue(currActiveMac, "getCurrActiveMac(...)");
        i72Var.mCurrActiveMac = currActiveMac;
        return Unit.INSTANCE;
    }

    public static final Unit o1(MacKeyLockDMHashMap macKeyLockDMHashMap, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        for (Object obj : macKeyLockDMHashMap.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            InterceptBean interceptBean = (InterceptBean) value;
            it.setInterceptDevice((String) key, interceptBean.getIntercept(), "onServiceConnect sync," + interceptBean.getReason());
        }
        return Unit.INSTANCE;
    }

    public static final Unit p1(boolean z, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.disableTryConnect(z, "onServiceConnect");
        return Unit.INSTANCE;
    }

    public static final boolean s1(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return !applyInfo.J8();
    }

    public static final Unit u1(String str, String str2, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setCurrActiveMac(str, str2);
        return Unit.INSTANCE;
    }

    public static final Unit x1(String str, boolean z, String str2, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setInterceptDevice(str, z, str2);
        return Unit.INSTANCE;
    }

    public final void B1(@NotNull final String mac, final int connectState, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(reason, "reason");
        g("updateDeviceConnectState,reason:" + reason, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.y62
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i72.C1(mac, connectState, reason, (IDeviceManager) obj);
            }
        });
    }

    public final void Y0(@NotNull final ConnectParams dmParams) {
        Intrinsics.checkNotNullParameter(dmParams, "dmParams");
        h("connectDeviceByMac,reason:" + dmParams.getReason(), true, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.d72
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i72.Z0(dmParams, this, (IDeviceManager) obj);
            }
        });
    }

    public final void a1(@NotNull final DMPairParams dmParams) {
        Intrinsics.checkNotNullParameter(dmParams, "dmParams");
        v1(dmParams.getId());
        h("connectDeviceByPair,reason:" + dmParams.getReason(), true, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.e72
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i72.b1(dmParams, (IDeviceManager) obj);
            }
        });
    }

    public final boolean c1(final boolean disable, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        gp4.d(this.TAG, "disableTryConnect " + disable + ",reason:" + reason);
        this.mDisableTryConnect = Boolean.valueOf(disable);
        return ((Boolean) g("disableTryConnect " + reason, Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.v62
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(i72.d1(disable, reason, (IDeviceManager) obj));
            }
        })).booleanValue();
    }

    public final void e1(@NotNull final DMPairParams dmParams, final boolean disWearos) {
        Intrinsics.checkNotNullParameter(dmParams, "dmParams");
        h("disconnectDeviceByMac,reason:" + dmParams.getReason(), true, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.z62
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i72.f1(this.i, dmParams, disWearos, (IDeviceManager) obj);
            }
        });
    }

    @Nullable
    public final UserDeviceInfo g1() {
        return h1(tq5.c.b.d);
    }

    @Nullable
    public final UserDeviceInfo h1(@NotNull tq5 deviceRole) {
        Intrinsics.checkNotNullParameter(deviceRole, "deviceRole");
        return h0(j1(deviceRole));
    }

    @Override // com.heytap.health.devicemanager.client.CDM1DeviceManager, com.oplus.aiunit.vision.x52
    public void i() {
        super.i();
        final MacKeyLockDMHashMap<InterceptBean> macKeyLockDMHashMap = this.mInterceptMap;
        boolean z = false;
        if (macKeyLockDMHashMap != null) {
            try {
                macKeyLockDMHashMap.readLock();
                if (!macKeyLockDMHashMap.isEmpty()) {
                    z = true;
                }
            } finally {
            }
        }
        g("onServiceConnect getCurrActiveMac", "", new Function1() { // from class: com.oplus.aiunit.vision.h72
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i72.n1(this.i, (IDeviceManager) obj);
            }
        });
        gp4.d(this.TAG, "onServiceConnect mCurrActiveMac:" + d7b.a(this.mCurrActiveMac));
        if (z && (macKeyLockDMHashMap = this.mInterceptMap) != null) {
            try {
                macKeyLockDMHashMap.readLock();
                g("onServiceConnect", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.w62
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return i72.o1(macKeyLockDMHashMap, (IDeviceManager) obj);
                    }
                });
            } finally {
            }
        }
        Boolean bool = this.mDisableTryConnect;
        if (bool != null) {
            final boolean zBooleanValue = bool.booleanValue();
            g("onServiceConnect", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.x62
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i72.p1(zBooleanValue, (IDeviceManager) obj);
                }
            });
        }
    }

    @NotNull
    public final String i1() {
        return j1(tq5.c.b.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005c  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String j1(@NotNull tq5 deviceRole) {
        String str;
        Intrinsics.checkNotNullParameter(deviceRole, "deviceRole");
        if (this.mCurrActiveMac.length() > 0) {
            gp4.a(this.TAG, "getCurrActiveMac " + d7b.a(this.mCurrActiveMac) + " by client");
            str = this.mCurrActiveMac;
        } else {
            str = (String) g("getCurrActiveMac", "", new Function1() { // from class: com.oplus.aiunit.vision.b72
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i72.k1(this.i, (IDeviceManager) obj);
                }
            });
        }
        UserDeviceInfo userDeviceInfoH0 = h0(str);
        if (userDeviceInfoH0 != null) {
            if (userDeviceInfoH0.isSecondary()) {
                tq5.c deviceRole2 = userDeviceInfoH0.getDeviceRole();
                Intrinsics.checkNotNullExpressionValue(deviceRole2, "getDeviceRole(...)");
                String str2 = deviceRole.b(deviceRole2) ? str : "";
                if (str2 != null) {
                    return str2;
                }
            }
        }
        return str;
    }

    @NotNull
    public final String l1() {
        String strD = ifi.d(jf8.a(), "curr_pair_mac", "");
        gp4.d(this.TAG, "getCurrPairMac:" + d7b.a(strD));
        Intrinsics.checkNotNull(strD);
        return strD;
    }

    @NotNull
    public final String m1() {
        gp4.d(this.TAG, "getThirdpartySelectMac " + d7b.a(this.mThirdpartySelectMac));
        return this.mThirdpartySelectMac;
    }

    public final void q1(@Nullable String mac, @Nullable String model, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Node nodeA = nvc.a(model, mac, null);
        if (nodeA != null) {
            yc9.NodeApi.removeBond(nodeA, reason, null);
        }
    }

    @Override // com.heytap.health.devicemanager.client.CDM1DeviceManager
    public void r0(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        super.r0(mac);
        gp4.d(this.TAG, "notifyActiveMacChangeUpdate " + d7b.a(mac));
        this.mCurrActiveMac = mac;
    }

    public final void r1(@Nullable String mac, @Nullable String bleMac, @Nullable String model) {
        Node nodeA = nvc.a(model, mac, bleMac);
        if (nodeA == null || !((Boolean) ur5.d(mac).a(new Function1() { // from class: com.oplus.aiunit.vision.g72
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(i72.s1((uv5) obj));
            }
        })).booleanValue()) {
            return;
        }
        gp4.a(this.TAG, "setBleMacAndEnableAutoConnect");
        yc9.NodeApi.connectNode(nodeA, true, "setBleMacAndEnableAutoConnect");
    }

    public final void t1(@NotNull final String mac, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(reason, "reason");
        g("setCurrActiveMac,reason:" + reason, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.f72
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i72.u1(mac, reason, (IDeviceManager) obj);
            }
        });
    }

    public final void v1(@Nullable String mac) {
        if (mac != null) {
            ifi.g(jf8.a(), "curr_pair_mac", mac);
        }
        gp4.d(this.TAG, "setCurrPairMac:" + d7b.a(mac));
    }

    public final void w1(@NotNull final String mac, final boolean intercept, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(reason, "reason");
        MacKeyLockDMHashMap<InterceptBean> macKeyLockDMHashMap = this.mInterceptMap;
        try {
            macKeyLockDMHashMap.writeLock();
            macKeyLockDMHashMap.put(mac, new InterceptBean(intercept, reason));
            macKeyLockDMHashMap.writeUnLock();
            gp4.d(this.TAG, "setInterceptDevice mac:" + d7b.a(mac) + ",intercept:" + intercept + ",reason:" + reason + ",InterceptMap:" + this.mInterceptMap);
            StringBuilder sb = new StringBuilder();
            sb.append("setInterceptDevice,reason:");
            sb.append(reason);
            g(sb.toString(), Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.a72
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i72.x1(mac, intercept, reason, (IDeviceManager) obj);
                }
            });
        } catch (Throwable th) {
            macKeyLockDMHashMap.writeUnLock();
            throw th;
        }
    }

    public final void y1(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        gp4.d(this.TAG, "setThirdpartySelectMac " + d7b.a(mac));
        if (TextUtils.equals(mac, this.mThirdpartySelectMac)) {
            return;
        }
        this.mThirdpartySelectMac = mac;
        ifi.g(jf8.a(), "thirdparty_select_mac", mac);
    }

    public final void z1(@NotNull final String reason, boolean autoCreate) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!lo4.managerApi.getConnectedNodes().isEmpty()) {
            gp4.d(this.TAG, "tryConnect is connect,not retry,reason:" + reason);
            return;
        }
        if (yx1.a.l()) {
            h("tryConnect," + reason, autoCreate || !j0().isEmpty(), Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.c72
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i72.A1(reason, (IDeviceManager) obj);
                }
            });
            return;
        }
        gp4.b(this.TAG, "tryConnect not 12 bluetooth permission,not retry,reason:" + reason);
    }
}
