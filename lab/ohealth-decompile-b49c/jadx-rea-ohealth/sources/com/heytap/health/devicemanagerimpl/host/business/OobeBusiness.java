package com.heytap.health.devicemanagerimpl.host.business;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.camera.core.RetryPolicy;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.deviceinfo.IOobeStateEventListener;
import com.heytap.health.devicemanager.deviceinfo.IOobeStatusListener;
import com.heytap.health.devicemanager.manager.IDMMainProcessManager;
import com.heytap.health.devicemanager.manager.IDeviceManager;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.devicemanager.util.DuplicationLiveData;
import com.heytap.health.devicemanagerimpl.host.business.OobeBusiness;
import com.op.proto.SyncOOBEState;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.evg;
import com.oplus.aiunit.vision.f5c;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.kn4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.m0b;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.p1f;
import com.oplus.aiunit.vision.s41;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.health.apiprovider.ClientManager;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010#\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001a¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00102\u0006\u0010&\u001a\u00020)H\u0007¢\u0006\u0004\b*\u0010+J'\u00100\u001a\u00020\u00102\u0006\u0010-\u001a\u00020,2\u0006\u0010!\u001a\u00020 2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b4\u0010\u001fJ\u0017\u00105\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b5\u0010\u001fR\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020)0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020%0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>R\u001c\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00040B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/host/business/OobeBusiness;", "Lcom/oplus/aiunit/vision/s41;", "Landroid/os/Handler$Callback;", "Landroidx/lifecycle/Observer;", "Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/devicemanager/manager/IDeviceManager;", "manager", TtmlNode.TAG_P, "(Landroid/content/Context;Lcom/heytap/health/devicemanager/manager/IDeviceManager;)Lcom/oplus/aiunit/vision/s41;", "Lcom/oplus/aiunit/vision/tq5;", "j", "()Lcom/oplus/aiunit/vision/tq5;", "", "x", "(Landroid/content/Context;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "t", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "u", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "", "handleMessage", "(Landroid/os/Message;)Z", "oobeStatusBean", ExifInterface.LONGITUDE_WEST, "(Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;)V", "", IDeviceEvent.FLAG_MAC, "oobeFinish", "Y", "(Ljava/lang/String;Z)V", "Lcom/heytap/health/devicemanager/deviceinfo/IOobeStateEventListener;", "listener", "J", "(Lcom/heytap/health/devicemanager/deviceinfo/IOobeStateEventListener;)V", "Lcom/heytap/health/devicemanager/deviceinfo/IOobeStatusListener;", "K", "(Lcom/heytap/health/devicemanager/deviceinfo/IOobeStatusListener;)V", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "w", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "N", "(Ljava/lang/String;)V", "Q", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/os/Handler;", "n", "Landroid/os/Handler;", "mHandler", "o", "Ljava/lang/String;", "currDelayMac", "Lcom/oplus/aiunit/vision/m0b;", "Lcom/oplus/aiunit/vision/m0b;", "mOobeStatusListeners", "q", "mOobeStateEventListeners", "Landroidx/lifecycle/MutableLiveData;", "r", "Landroidx/lifecycle/MutableLiveData;", "mOobeFinishLiveData", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
@SourceDebugExtension({"SMAP\nOobeBusiness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OobeBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/OobeBusiness\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n*L\n1#1,263:1\n17#2,9:264\n17#2,9:273\n*S KotlinDebug\n*F\n+ 1 OobeBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/OobeBusiness\n*L\n184#1:264,9\n191#1:273,9\n*E\n"})
/* loaded from: classes10.dex */
public final class OobeBusiness extends s41 implements Handler.Callback, Observer<OobeStatusBean> {

    @NotNull
    public static final OobeBusiness m;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final Handler mHandler;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static String currDelayMac;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final m0b<IOobeStatusListener> mOobeStatusListeners;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final m0b<IOobeStateEventListener> mOobeStateEventListeners;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static MutableLiveData<OobeStatusBean> mOobeFinishLiveData;

    static {
        OobeBusiness oobeBusiness = new OobeBusiness();
        m = oobeBusiness;
        mHandler = new Handler(Looper.getMainLooper(), oobeBusiness);
        currDelayMac = "";
        mOobeStatusListeners = new m0b<>();
        mOobeStateEventListeners = new m0b<>();
        mOobeFinishLiveData = new DuplicationLiveData();
    }

    private OobeBusiness() {
        super("Oobe");
    }

    public static final void L(final IOobeStatusListener iOobeStatusListener, final OobeStatusBean oobeStatusBean) {
        kn4.a("addOobeStatusListener notify", iOobeStatusListener, new Function0() { // from class: com.oplus.aiunit.vision.qjd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OobeBusiness.M(iOobeStatusListener, oobeStatusBean);
            }
        });
    }

    public static final Unit M(IOobeStatusListener iOobeStatusListener, OobeStatusBean oobeStatusBean) throws RemoteException {
        iOobeStatusListener.oobeStatusChange(oobeStatusBean);
        return Unit.INSTANCE;
    }

    public static final boolean O(String str, uv5 applyInfo) {
        IDMMainProcessManager iDMMainProcessManager;
        boolean zSendEmptyMessageDelayed;
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        boolean zM = applyInfo.M();
        if (!zM) {
            for (int i = 1; i < 4; i++) {
                lo4.deviceMultiple.messageApi.n(tq5.a.c, str, new MessageEvent(11, 11, null));
            }
        }
        Handler handler = mHandler;
        synchronized (handler) {
            try {
                handler.removeCallbacksAndMessages(null);
                currDelayMac = str;
                long j = zM ? 1000L : (c0f.c(m.l()) && (iDMMainProcessManager = (IDMMainProcessManager) ClientManager.getInstance().getBuildService("dm_main_process", true, new ClientManager.a() { // from class: com.oplus.aiunit.vision.njd
                    @Override // com.oplus.health.apiprovider.ClientManager.a
                    public final Object a(IBinder iBinder) {
                        return IDMMainProcessManager.Stub.asInterface(iBinder);
                    }
                })) != null && iDMMainProcessManager.checkIsOobeing()) ? RetryPolicy.DEFAULT_RETRY_TIMEOUT_IN_MILLIS : 2000L;
                gp4.d(m.getTAG(), "getOobeStatus delay:" + j);
                zSendEmptyMessageDelayed = handler.sendEmptyMessageDelayed(1, j);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zSendEmptyMessageDelayed;
    }

    public static final void P() {
        mOobeFinishLiveData.observeForever(m);
    }

    public static final void R(final OobeStatusBean oobeStatusBean) {
        evg.b(mOobeStateEventListeners, "notifyOobeStateEventUpdateListener", new Function1() { // from class: com.oplus.aiunit.vision.sjd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeBusiness.S(oobeStatusBean, (IOobeStateEventListener) obj);
            }
        });
    }

    public static final Unit S(OobeStatusBean oobeStatusBean, IOobeStateEventListener broadcastItem) throws RemoteException {
        Intrinsics.checkNotNullParameter(broadcastItem, "broadcastItem");
        broadcastItem.oobeStateEventChange(oobeStatusBean);
        return Unit.INSTANCE;
    }

    public static final void U(final OobeStatusBean oobeStatusBean) {
        try {
            int iBeginBroadcast = mOobeStatusListeners.beginBroadcast();
            for (int i = 0; i < iBeginBroadcast; i++) {
                final IOobeStatusListener broadcastItem = mOobeStatusListeners.getBroadcastItem(i);
                gp4.a(m.getTAG(), "notifyOobeStatueUpdateListener -> " + broadcastItem);
                kn4.a("notifyOobeStatueUpdateListener", broadcastItem, new Function0() { // from class: com.oplus.aiunit.vision.rjd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OobeBusiness.V(broadcastItem, oobeStatusBean);
                    }
                });
            }
        } catch (RemoteException e) {
            gp4.b(m.getTAG(), "notifyOobeStatueUpdateListener error " + e.getMessage());
        } finally {
            mOobeStatusListeners.finishBroadcast();
        }
    }

    public static final Unit V(IOobeStatusListener iOobeStatusListener, OobeStatusBean oobeStatusBean) throws RemoteException {
        iOobeStatusListener.oobeStatusChange(oobeStatusBean);
        return Unit.INSTANCE;
    }

    public static final void X(OobeStatusBean oobeStatusBean) {
        if (oobeStatusBean.isOobeFinish()) {
            ip4 ip4Var = lo4.managerApi;
            Node nodeByMac = ip4Var.getNodeByMac(oobeStatusBean.getMac());
            if (nodeByMac != null) {
                ip4Var.a("DeviceBondConn", nodeByMac, mvc.a.e);
                return;
            }
            gp4.b(m.getTAG(), "notify device oobe finish,but not find node," + oobeStatusBean);
        }
    }

    public final void J(@NotNull IOobeStateEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        m0b<IOobeStateEventListener> m0bVar = mOobeStateEventListeners;
        try {
            m0bVar.writeLock();
            m0bVar.register(listener);
        } finally {
            m0bVar.writeUnLock();
        }
    }

    @SuppressLint({"NullSafeMutableLiveData"})
    public final void K(@NotNull final IOobeStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        m0b<IOobeStatusListener> m0bVar = mOobeStatusListeners;
        try {
            m0bVar.writeLock();
            m0bVar.register(listener);
            m0bVar.writeUnLock();
            final OobeStatusBean value = mOobeFinishLiveData.getValue();
            if (value != null) {
                mOobeFinishLiveData.postValue(value);
                m().execute(new Runnable() { // from class: com.oplus.aiunit.vision.mjd
                    @Override // java.lang.Runnable
                    public final void run() {
                        OobeBusiness.L(listener, value);
                    }
                });
            }
        } catch (Throwable th) {
            m0bVar.writeUnLock();
            throw th;
        }
    }

    public final void N(final String mac) {
        ur5.d(mac).a(new Function1() { // from class: com.oplus.aiunit.vision.ljd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OobeBusiness.O(mac, (uv5) obj));
            }
        });
    }

    public final void Q(final OobeStatusBean oobeStatusBean) {
        m().execute(new Runnable() { // from class: com.oplus.aiunit.vision.ojd
            @Override // java.lang.Runnable
            public final void run() {
                OobeBusiness.R(oobeStatusBean);
            }
        });
    }

    public final void T(final OobeStatusBean oobeStatusBean) {
        m().execute(new Runnable() { // from class: com.oplus.aiunit.vision.pjd
            @Override // java.lang.Runnable
            public final void run() {
                OobeBusiness.U(oobeStatusBean);
            }
        });
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull final OobeStatusBean oobeStatusBean) {
        Intrinsics.checkNotNullParameter(oobeStatusBean, "oobeStatusBean");
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.kjd
            @Override // java.lang.Runnable
            public final void run() {
                OobeBusiness.X(oobeStatusBean);
            }
        });
        m.T(oobeStatusBean);
    }

    public final void Y(@NotNull String mac, boolean oobeFinish) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        gp4.d(getTAG(), "setOobeStatue mac:" + d7b.a(mac) + ", oobeFinish:" + oobeFinish);
        OobeStatusBean oobeStatusBean = new OobeStatusBean(mac, oobeFinish, true);
        mOobeFinishLiveData.postValue(oobeStatusBean);
        Q(oobeStatusBean);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NotNull Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (TextUtils.isEmpty(currentConnectId)) {
            gp4.a(getTAG(), "oobe timeout currentConnectId==null");
            return true;
        }
        currDelayMac = "";
        OobeStatusBean oobeStatusBean = new OobeStatusBean(currentConnectId, true, true);
        gp4.a(getTAG(), "oobe timeout " + oobeStatusBean);
        mOobeFinishLiveData.postValue(oobeStatusBean);
        return true;
    }

    @Override // com.oplus.aiunit.vision.s41
    @NotNull
    public tq5 j() {
        return tq5.a.c;
    }

    @Override // com.oplus.aiunit.vision.s41
    @NotNull
    public s41 p(@NotNull Context context, @NotNull IDeviceManager manager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(manager, "manager");
        s41 s41VarP = super.p(context, manager);
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.jjd
            @Override // java.lang.Runnable
            public final void run() {
                OobeBusiness.P();
            }
        });
        return s41VarP;
    }

    @Override // com.oplus.aiunit.vision.s41
    public void t(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        super.t(node);
        String nodeId = node.getNodeId();
        Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
        N(nodeId);
    }

    @Override // com.oplus.aiunit.vision.s41
    public void u(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        super.u(node);
        Handler handler = mHandler;
        synchronized (handler) {
            try {
                if (Intrinsics.areEqual(currDelayMac, node.getNodeId())) {
                    currDelayMac = "";
                    handler.removeCallbacksAndMessages(null);
                } else {
                    gp4.b(m.getTAG(), "onDeviceDisconnec currDelayMac != currmac");
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        mOobeFinishLiveData.postValue(new OobeStatusBean(node.getNodeId(), false, false));
    }

    @Override // com.oplus.aiunit.vision.s41
    public void w(@NotNull tq5.c role, @NotNull String mac, @NotNull MessageEvent event) {
        OobeStatusBean value;
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        super.w(role, mac, event);
        int commandId = event.getCommandId();
        if (f5c.f(event)) {
            Handler handler = mHandler;
            synchronized (handler) {
                try {
                    if (Intrinsics.areEqual(currDelayMac, mac)) {
                        currDelayMac = "";
                        handler.removeCallbacksAndMessages(null);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
            gp4.a(getTAG(), "oobe received cid:" + commandId);
            SyncOOBEState.SyncState syncStateF = p1f.f(event.getData());
            if (syncStateF == null) {
                gp4.b(getTAG(), "oobe received data==null!!!");
                return;
            }
            boolean zG = g5d.g(mac, syncStateF.getResult());
            boolean z = !zG;
            if (zG && (value = mOobeFinishLiveData.getValue()) != null && Intrinsics.areEqual(value.getMac(), mac) && value.isOobeFinish()) {
                gp4.b(getTAG(), d7b.a(mac) + " already OobeFinish");
                return;
            }
            OobeStatusBean oobeStatusBean = new OobeStatusBean(mac, z, true);
            gp4.a(getTAG(), "oobe received " + oobeStatusBean + ",oobestatus:" + syncStateF.getResult());
            mOobeFinishLiveData.postValue(oobeStatusBean);
        }
    }

    @Override // com.oplus.aiunit.vision.s41
    public void x(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.x(context);
        Handler handler = mHandler;
        synchronized (handler) {
            handler.removeCallbacksAndMessages(null);
            currDelayMac = "";
            Unit unit = Unit.INSTANCE;
        }
        mOobeFinishLiveData.removeObserver(this);
    }
}
