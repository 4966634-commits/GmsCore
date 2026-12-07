package com.heytap.health.devicemanagerimpl.host.business;

import android.annotation.SuppressLint;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.devicemanager.listener.IDeviceAppListChangeListener;
import com.heytap.health.devicemanager.lock.MacKeyLockDMHashMap;
import com.heytap.health.devicemanager.processor.bean.AppListBean;
import com.heytap.health.devicemanagerimpl.host.business.DeviceAppListBusiness;
import com.heytap.health.protocol.dm.DMProto$AppItemData;
import com.heytap.health.protocol.dm.DMProto$DeviceAppList;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f5c;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.kn4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nq5;
import com.oplus.aiunit.vision.rq5;
import com.oplus.aiunit.vision.s41;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u0018J!\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u000f2\n\u0010\u001c\u001a\u00020\u001a\"\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b \u0010!J+\u0010&\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"2\u0010\u0010%\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\n (*\u0004\u0018\u00010\u000f0\u000fH\u0002¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040+H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b.\u0010/J!\u00102\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u0015048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00040+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/host/business/DeviceAppListBusiness;", "Lcom/oplus/aiunit/vision/s41;", "<init>", "()V", "Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "appListBean", "", "L", "(Lcom/heytap/health/devicemanager/processor/bean/AppListBean;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "v", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "w", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/listener/IDeviceAppListChangeListener;", "listener", ExifInterface.LONGITUDE_EAST, "(Lcom/heytap/health/devicemanager/listener/IDeviceAppListChangeListener;)V", "Q", "", "", "appIds", "Lcom/oplus/aiunit/vision/nq5;", "H", "(Ljava/lang/String;[I)Lcom/oplus/aiunit/vision/nq5;", "G", "(Ljava/lang/String;)Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "Ljava/io/PrintWriter;", "writer", "", "param", "k", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", "kotlin.jvm.PlatformType", "I", "()Ljava/lang/String;", "Lcom/heytap/health/devicemanager/lock/MacKeyLockDMHashMap;", "R", "(Lcom/heytap/health/devicemanager/lock/MacKeyLockDMHashMap;)V", UserInfo.SEX_OTHER, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", "change", "J", "(Lcom/heytap/health/devicemanager/processor/bean/AppListBean;Z)V", "Landroid/os/RemoteCallbackList;", "n", "Landroid/os/RemoteCallbackList;", "mDeviceAppListChangeListeners", "o", "Lcom/heytap/health/devicemanager/lock/MacKeyLockDMHashMap;", "mAppListMap", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
@SourceDebugExtension({"SMAP\nDeviceAppListBusiness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceAppListBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/DeviceAppListBusiness\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,230:1\n1878#2,3:231\n*S KotlinDebug\n*F\n+ 1 DeviceAppListBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/DeviceAppListBusiness\n*L\n116#1:231,3\n*E\n"})
/* loaded from: classes10.dex */
public final class DeviceAppListBusiness extends s41 {

    @NotNull
    public static final DeviceAppListBusiness m;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final RemoteCallbackList<IDeviceAppListChangeListener> mDeviceAppListChangeListeners;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static MacKeyLockDMHashMap<AppListBean> mAppListMap;

    static {
        Object objM4889constructorimpl;
        DeviceAppListBusiness deviceAppListBusiness = new DeviceAppListBusiness();
        m = deviceAppListBusiness;
        mDeviceAppListChangeListeners = new RemoteCallbackList<>();
        try {
            Result.Companion companion = Result.INSTANCE;
            String strI = deviceAppListBusiness.I();
            gp4.a(deviceAppListBusiness.getTAG(), "init cache " + strI);
            MacKeyLockDMHashMap macKeyLockDMHashMap = (MacKeyLockDMHashMap) new Gson().fromJson(strI, new TypeToken<MacKeyLockDMHashMap<AppListBean>>() { // from class: com.heytap.health.devicemanagerimpl.host.business.DeviceAppListBusiness$1$1
            }.getType());
            if (macKeyLockDMHashMap == null) {
                macKeyLockDMHashMap = new MacKeyLockDMHashMap();
            }
            objM4889constructorimpl = Result.m4889constructorimpl(macKeyLockDMHashMap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b(m.getTAG(), "init error " + thM4892exceptionOrNullimpl.getMessage());
        }
        MacKeyLockDMHashMap macKeyLockDMHashMap2 = new MacKeyLockDMHashMap();
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = macKeyLockDMHashMap2;
        }
        MacKeyLockDMHashMap<AppListBean> macKeyLockDMHashMap3 = (MacKeyLockDMHashMap) objM4889constructorimpl;
        mAppListMap = macKeyLockDMHashMap3;
        if (!macKeyLockDMHashMap3.isEmpty()) {
            Iterator<Map.Entry<String, AppListBean>> it = mAppListMap.entrySet().iterator();
            while (it.hasNext()) {
                AppListBean value = it.next().getValue();
                if (!value.getInstallAppSet().isEmpty()) {
                    m.J(value, false);
                }
            }
        }
        gp4.d(m.getTAG(), "init " + mAppListMap);
    }

    public DeviceAppListBusiness() {
        super("AppList");
    }

    public static final Unit F(IDeviceAppListChangeListener iDeviceAppListChangeListener, Map.Entry entry) throws RemoteException {
        iDeviceAppListChangeListener.appListChange((AppListBean) entry.getValue());
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void K(DeviceAppListBusiness deviceAppListBusiness, AppListBean appListBean, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        deviceAppListBusiness.J(appListBean, z);
    }

    private final void L(final AppListBean appListBean) {
        m().execute(new Runnable() { // from class: com.oplus.aiunit.vision.kq5
            @Override // java.lang.Runnable
            public final void run() {
                DeviceAppListBusiness.M(appListBean);
            }
        });
    }

    public static final void M(final AppListBean appListBean) {
        try {
            gp4.d(m.getTAG(), "notifyAppListChange:" + appListBean);
            int iBeginBroadcast = mDeviceAppListChangeListeners.beginBroadcast();
            for (int i = 0; i < iBeginBroadcast; i++) {
                final IDeviceAppListChangeListener iDeviceAppListChangeListener = (IDeviceAppListChangeListener) mDeviceAppListChangeListeners.getBroadcastItem(i);
                kn4.a("notifyAppListChange", iDeviceAppListChangeListener, new Function0() { // from class: com.oplus.aiunit.vision.lq5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceAppListBusiness.N(iDeviceAppListChangeListener, appListBean);
                    }
                });
            }
        } catch (RemoteException e) {
            gp4.b(m.getTAG(), "notifyAppListChange error " + e.getMessage());
        } finally {
            mDeviceAppListChangeListeners.finishBroadcast();
        }
    }

    public static final Unit N(IDeviceAppListChangeListener iDeviceAppListChangeListener, AppListBean appListBean) throws RemoteException {
        iDeviceAppListChangeListener.appListChange(appListBean);
        return Unit.INSTANCE;
    }

    public static final void P(String str, DMProto$DeviceAppList dMProto$DeviceAppList) {
        gp4.d(m.getTAG(), "parseDeviceAppList,mac:" + d7b.a(str) + ",pb:" + dMProto$DeviceAppList);
        HashSet<Integer> hashSet = new HashSet<>();
        List<DMProto$AppItemData> dataList = dMProto$DeviceAppList.getDataList();
        Intrinsics.checkNotNullExpressionValue(dataList, "getDataList(...)");
        int i = 0;
        for (Object obj : dataList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((DMProto$AppItemData) obj).getAppStatus() == 1) {
                hashSet.add(Integer.valueOf(i2));
            }
            i = i2;
        }
        AppListBean appListBean = mAppListMap.get((Object) str);
        if (appListBean == null) {
            appListBean = new AppListBean(str, null, 2, null);
        }
        DeviceAppListBusiness deviceAppListBusiness = m;
        gp4.d(deviceAppListBusiness.getTAG(), "preSet:" + appListBean);
        gp4.d(deviceAppListBusiness.getTAG(), "newSet:" + hashSet);
        if (Intrinsics.areEqual(appListBean.getInstallAppSet(), hashSet)) {
            return;
        }
        gp4.d(deviceAppListBusiness.getTAG(), "pre != new,update");
        appListBean.setInstallAppSet(hashSet);
        K(deviceAppListBusiness, appListBean, false, 2, null);
    }

    public final void E(@NotNull final IDeviceAppListChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        mDeviceAppListChangeListeners.register(listener);
        if (mAppListMap.isEmpty()) {
            return;
        }
        for (final Map.Entry<String, AppListBean> entry : mAppListMap.entrySet()) {
            kn4.a("addDeviceAppListChangeListener", listener, new Function0() { // from class: com.oplus.aiunit.vision.jq5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DeviceAppListBusiness.F(listener, entry);
                }
            });
        }
    }

    @Nullable
    public final AppListBean G(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return mAppListMap.get((Object) mac);
    }

    @NotNull
    public final nq5 H(@NotNull String mac, @NotNull int... appIds) {
        nq5 nq5Var;
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(appIds, "appIds");
        if (!rq5.a(mac).G3()) {
            gp4.b(getTAG(), "findDeviceAppStatusByMacAndPackageName " + d7b.a(mac) + " not support,return install");
            return nq5.b.c;
        }
        AppListBean appListBean = mAppListMap.get((Object) mac);
        if (appListBean != null) {
            gp4.d(m.getTAG(), "findDeviceAppStatusByMacAndPackageName currMac:" + d7b.a(mac) + " appList:" + appListBean);
            if (appListBean.getInstallAppSet().isEmpty()) {
                nq5Var = nq5.b.c;
            } else {
                boolean zContains = true;
                for (int i : appIds) {
                    zContains &= appListBean.getInstallAppSet().contains(Integer.valueOf(i));
                }
                String strO = m.getTAG();
                String string = Arrays.toString(appIds);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                gp4.d(strO, "findDeviceAppStatusByMacAndPackageName query:" + string + " result:" + zContains);
                nq5Var = zContains ? nq5.b.c : nq5.c.c;
            }
            if (nq5Var != null) {
                return nq5Var;
            }
        }
        gp4.b(m.getTAG(), "findDeviceAppStatusByMacAndPackageName no find mac " + d7b.a(mac) + ",return install");
        return nq5.b.c;
    }

    public final String I() {
        return hnh.m(getTAG()).u("spkey_applist", "");
    }

    public final void J(AppListBean appListBean, boolean change) {
        if (change) {
            mAppListMap.put(appListBean.getMac(), appListBean);
            R(mAppListMap);
        }
        L(appListBean.m4840clone());
    }

    public final void O(final String mac, MessageEvent event) {
        Object objM4889constructorimpl;
        if (!rq5.a(mac).G3()) {
            gp4.b(getTAG(), "parseDeviceAppList " + d7b.a(mac) + " not support device app uninstall");
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(DMProto$DeviceAppList.parseFrom(event.getData()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b(m.getTAG(), "parseDeviceAppList error:" + thM4892exceptionOrNullimpl.getMessage());
        }
        if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
            final DMProto$DeviceAppList dMProto$DeviceAppList = (DMProto$DeviceAppList) objM4889constructorimpl;
            m.m().execute(new Runnable() { // from class: com.oplus.aiunit.vision.iq5
                @Override // java.lang.Runnable
                public final void run() {
                    DeviceAppListBusiness.P(mac, dMProto$DeviceAppList);
                }
            });
        }
    }

    public final void Q(@NotNull IDeviceAppListChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        mDeviceAppListChangeListeners.unregister(listener);
    }

    public final void R(MacKeyLockDMHashMap<AppListBean> appListBean) {
        hnh.m(getTAG()).B("spkey_applist", new Gson().toJson(appListBean));
    }

    @Override // com.oplus.aiunit.vision.s41
    public void k(@Nullable PrintWriter writer, @Nullable String[] param) throws NumberFormatException {
        boolean zRemove;
        super.k(writer, param);
        if (param == null || param.length == 0) {
            gp4.a(getTAG(), "mAppListMap:" + mAppListMap);
            return;
        }
        String currActiveMac = lo4.managerApi.getCurrActiveMac();
        AppListBean appListBean = mAppListMap.get((Object) currActiveMac);
        if (appListBean == null) {
            appListBean = new AppListBean(currActiveMac, null, 2, null);
        }
        int i = Integer.parseInt(param[1]);
        int i2 = Integer.parseInt(param[0]);
        if (i == 1) {
            zRemove = appListBean.getInstallAppSet().remove(Integer.valueOf(i2));
        } else if (i != 2) {
            return;
        } else {
            zRemove = appListBean.getInstallAppSet().add(Integer.valueOf(i2));
        }
        if (zRemove) {
            K(this, appListBean, false, 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.s41
    public void v(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        super.v(node);
        if (rq5.a(node.getNodeId()).G3()) {
            jp4 jp4Var = lo4.devicePrimary.messageApi;
            String nodeId = node.getNodeId();
            Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
            jp4Var.g(nodeId, new MessageEvent(1, 104, null), null);
            return;
        }
        gp4.b(getTAG(), "onDeviceConnect " + d7b.a(node.getNodeId()) + " not support device app uninstall");
    }

    @Override // com.oplus.aiunit.vision.s41
    public void w(@NotNull tq5.c role, @NotNull String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        super.w(role, mac, event);
        if (f5c.d(event)) {
            O(mac, event);
        }
    }
}
