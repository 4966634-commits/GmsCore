package com.heytap.health.devicemanager.client;

import android.os.IBinder;
import android.os.RemoteException;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.client.CDM3Business;
import com.heytap.health.devicemanager.connect.IDeviceRefreshListener;
import com.heytap.health.devicemanager.deviceinfo.IOobeStateEventListener;
import com.heytap.health.devicemanager.deviceinfo.IOobeStatusListener;
import com.heytap.health.devicemanager.listener.IDeviceAppListChangeListener;
import com.heytap.health.devicemanager.lock.LocKDMHashSet;
import com.heytap.health.devicemanager.lock.LockList;
import com.heytap.health.devicemanager.manager.IDeviceManager;
import com.heytap.health.devicemanager.processor.bean.AppListBean;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.processor.bean.VirtualAccountData;
import com.heytap.health.devicemanager.util.DuplicationLiveData;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.dwp;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i72;
import com.oplus.aiunit.vision.kn4;
import com.oplus.aiunit.vision.mq5;
import com.oplus.aiunit.vision.nq5;
import com.oplus.aiunit.vision.o26;
import com.oplus.aiunit.vision.zkd;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0006*\u0004X^ch\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\rJ%\u0010!\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t¢\u0006\u0004\b!\u0010\"J%\u0010#\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t¢\u0006\u0004\b#\u0010\"J\u0015\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b(\u0010'J\u0015\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0004¢\u0006\u0004\b*\u0010\bJ\u0017\u0010,\u001a\u00020+2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u0004\u0018\u00010.2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\u00062\u0006\u0010%\u001a\u000201¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010%\u001a\u000201¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020\u00062\u0006\u0010%\u001a\u000201¢\u0006\u0004\b6\u00103J%\u0010:\u001a\u0004\u0018\u0001092\b\u0010\n\u001a\u0004\u0018\u00010\t2\n\u00108\u001a\u000207\"\u00020+¢\u0006\u0004\b:\u0010;J\u0019\u0010<\u001a\u0004\u0018\u00010\u00122\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b<\u0010=J\u001d\u0010?\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010>\u001a\u00020\u0004¢\u0006\u0004\b?\u0010\rJ\u0015\u0010@\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\bG\u0010ER\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001a0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020$0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010OR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u000e0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010]\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010Z\u001a\u0004\b`\u0010aR\u001b\u0010g\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010Z\u001a\u0004\be\u0010fR\u001b\u0010l\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010Z\u001a\u0004\bj\u0010k¨\u0006m"}, d2 = {"Lcom/heytap/health/devicemanager/client/CDM3Business;", "Lcom/oplus/aiunit/vision/i72;", "<init>", "()V", "", "refreshClould", "", "I2", "(Z)V", "", IDeviceEvent.FLAG_MAC, "oobeFinish", "K2", "(Ljava/lang/String;Z)V", "Lcom/oplus/aiunit/vision/dwp;", "wrapperDeviceAppListChangeListener", "l2", "(Lcom/oplus/aiunit/vision/dwp;)V", "Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "appListBean", "H2", "(Lcom/heytap/health/devicemanager/processor/bean/AppListBean;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "X2", "(Ljava/lang/String;)V", "Landroidx/lifecycle/LiveData;", "Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;", "z2", "()Landroidx/lifecycle/LiveData;", "a3", "Landroid/os/IBinder;", zzfjs.zzad, "model", "h2", "(Landroid/os/IBinder;Ljava/lang/String;Ljava/lang/String;)V", "T2", "Lcom/oplus/aiunit/vision/o26;", "listener", "j2", "(Lcom/oplus/aiunit/vision/o26;)V", "V2", "refreshCloud", "L2", "", "r2", "(Ljava/lang/String;)I", "Lcom/heytap/health/devicemanager/processor/bean/VirtualAccountData;", "C2", "(Ljava/lang/String;)Lcom/heytap/health/devicemanager/processor/bean/VirtualAccountData;", "Lcom/oplus/aiunit/vision/mq5;", "f2", "(Lcom/oplus/aiunit/vision/mq5;)V", "g2", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/mq5;)V", "R2", "", "packageName", "Lcom/oplus/aiunit/vision/nq5;", "p2", "(Ljava/lang/String;[I)Lcom/oplus/aiunit/vision/nq5;", "n2", "(Ljava/lang/String;)Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "result", "Z2", "u2", "(Ljava/lang/String;)Z", "s2", "(Ljava/lang/String;)Ljava/lang/String;", "v", "Ljava/lang/String;", "TAG", "w", "IWATCH_CALL_SPNAME", "Lcom/heytap/health/devicemanager/util/DuplicationLiveData;", "x", "Lcom/heytap/health/devicemanager/util/DuplicationLiveData;", "mOobeStatusBeanMutableLiveData", "Lcom/heytap/health/devicemanager/lock/LockList;", "y", "Lcom/heytap/health/devicemanager/lock/LockList;", "mDeviceRefreshLists", "Lcom/oplus/aiunit/vision/zkd;", "z", "mOobeStatusEventListeners", "Lcom/heytap/health/devicemanager/lock/LocKDMHashSet;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/health/devicemanager/lock/LocKDMHashSet;", "mDeviceAppChangeListeners", "com/heytap/health/devicemanager/client/CDM3Business$mOobeStatusListener$2$1", "B", "Lkotlin/Lazy;", "y2", "()Lcom/heytap/health/devicemanager/client/CDM3Business$mOobeStatusListener$2$1;", "mOobeStatusListener", "com/heytap/health/devicemanager/client/CDM3Business$mOobeStateEventListenerBinder$2$1", "C", "x2", "()Lcom/heytap/health/devicemanager/client/CDM3Business$mOobeStateEventListenerBinder$2$1;", "mOobeStateEventListenerBinder", "com/heytap/health/devicemanager/client/CDM3Business$mDeviceRefreshBinder$2$1", "D", "w2", "()Lcom/heytap/health/devicemanager/client/CDM3Business$mDeviceRefreshBinder$2$1;", "mDeviceRefreshBinder", "com/heytap/health/devicemanager/client/CDM3Business$mDeviceAppListChangeBinder$2$1", ExifInterface.LONGITUDE_EAST, "v2", "()Lcom/heytap/health/devicemanager/client/CDM3Business$mDeviceAppListChangeBinder$2$1;", "mDeviceAppListChangeBinder", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCDM3Business.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CDM3Business.kt\ncom/heytap/health/devicemanager/client/CDM3Business\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n*L\n1#1,323:1\n17#2,9:324\n17#2,9:333\n28#2,9:342\n17#2,9:351\n17#2,9:360\n28#2,9:369\n17#2,9:378\n17#2,9:387\n28#2,9:396\n*S KotlinDebug\n*F\n+ 1 CDM3Business.kt\ncom/heytap/health/devicemanager/client/CDM3Business\n*L\n126#1:324,9\n135#1:333,9\n152#1:342,9\n185#1:351,9\n194#1:360,9\n200#1:369,9\n220#1:378,9\n229#1:387,9\n247#1:396,9\n*E\n"})
/* loaded from: classes10.dex */
public class CDM3Business extends i72 {

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "CDM3Business";

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final String IWATCH_CALL_SPNAME = "IWatchCall";

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final DuplicationLiveData<OobeStatusBean> mOobeStatusBeanMutableLiveData = new DuplicationLiveData<>();

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final LockList<o26> mDeviceRefreshLists = new LockList<>();

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final LockList<zkd> mOobeStatusEventListeners = new LockList<>();

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final LocKDMHashSet<dwp> mDeviceAppChangeListeners = new LocKDMHashSet<>();

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final Lazy mOobeStatusListener = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.e82
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CDM3Business.G2(this.i);
        }
    });

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final Lazy mOobeStateEventListenerBinder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.f82
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CDM3Business.F2(this.i);
        }
    });

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Lazy mDeviceRefreshBinder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.k72
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CDM3Business.E2(this.i);
        }
    });

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final Lazy mDeviceAppListChangeBinder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.l72
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CDM3Business.D2(this.i);
        }
    });

    public static final void A2(final CDM3Business cDM3Business) {
        cDM3Business.g("getOobeStatusLiveData", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.m72
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CDM3Business.B2(this.i, (IDeviceManager) obj);
            }
        });
    }

    public static final Unit B2(CDM3Business cDM3Business, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addOobeStatusListener(cDM3Business.y2());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.health.devicemanager.client.CDM3Business$mDeviceAppListChangeBinder$2$1] */
    public static final CDM3Business$mDeviceAppListChangeBinder$2$1 D2(final CDM3Business cDM3Business) {
        return new IDeviceAppListChangeListener.Stub() { // from class: com.heytap.health.devicemanager.client.CDM3Business$mDeviceAppListChangeBinder$2$1
            @Override // com.heytap.health.devicemanager.listener.IDeviceAppListChangeListener
            public void appListChange(AppListBean appListBean) {
                Intrinsics.checkNotNullParameter(appListBean, "appListBean");
                this.this$0.H2(appListBean);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.health.devicemanager.client.CDM3Business$mDeviceRefreshBinder$2$1] */
    public static final CDM3Business$mDeviceRefreshBinder$2$1 E2(final CDM3Business cDM3Business) {
        return new IDeviceRefreshListener.Stub() { // from class: com.heytap.health.devicemanager.client.CDM3Business$mDeviceRefreshBinder$2$1
            @Override // com.heytap.health.devicemanager.connect.IDeviceRefreshListener
            public void onResult(boolean refreshClould) {
                this.this$0.I2(refreshClould);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.health.devicemanager.client.CDM3Business$mOobeStateEventListenerBinder$2$1] */
    public static final CDM3Business$mOobeStateEventListenerBinder$2$1 F2(final CDM3Business cDM3Business) {
        return new IOobeStateEventListener.Stub() { // from class: com.heytap.health.devicemanager.client.CDM3Business$mOobeStateEventListenerBinder$2$1
            @Override // com.heytap.health.devicemanager.deviceinfo.IOobeStateEventListener
            public void oobeStateEventChange(OobeStatusBean oobeStatusBean) {
                Intrinsics.checkNotNullParameter(oobeStatusBean, "oobeStatusBean");
                CDM3Business cDM3Business2 = this.this$0;
                String mac = oobeStatusBean.getMac();
                Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
                cDM3Business2.K2(mac, oobeStatusBean.isOobeFinish());
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.health.devicemanager.client.CDM3Business$mOobeStatusListener$2$1] */
    public static final CDM3Business$mOobeStatusListener$2$1 G2(final CDM3Business cDM3Business) {
        return new IOobeStatusListener.Stub() { // from class: com.heytap.health.devicemanager.client.CDM3Business$mOobeStatusListener$2$1
            @Override // com.heytap.health.devicemanager.deviceinfo.IOobeStatusListener
            public void oobeStatusChange(OobeStatusBean oobeStatusBean) throws RemoteException {
                Intrinsics.checkNotNullParameter(oobeStatusBean, "oobeStatusBean");
                gp4.d(this.this$0.TAG, "binder callback " + oobeStatusBean);
                this.this$0.mOobeStatusBeanMutableLiveData.postValue(oobeStatusBean);
            }
        };
    }

    public static final Unit J2(o26 o26Var, boolean z) {
        o26Var.a(z);
        return Unit.INSTANCE;
    }

    public static final Unit M2(boolean z, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.notifyPushResult(z);
        return Unit.INSTANCE;
    }

    public static final Unit N2(CDM3Business cDM3Business, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addRefreshDeviceListener(cDM3Business.w2());
        return Unit.INSTANCE;
    }

    public static final Unit O2(CDM3Business cDM3Business, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addOobeStatusListener(cDM3Business.y2());
        return Unit.INSTANCE;
    }

    public static final Unit P2(CDM3Business cDM3Business, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addOobeStateEventListener(cDM3Business.x2());
        return Unit.INSTANCE;
    }

    public static final Unit Q2(CDM3Business cDM3Business, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addDeviceAppListChangeListener(cDM3Business.v2());
        return Unit.INSTANCE;
    }

    public static final Unit S2(CDM3Business cDM3Business, IDeviceManager manager) throws RemoteException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        manager.removeDeviceAppListChangeListener(cDM3Business.v2());
        return Unit.INSTANCE;
    }

    public static final Unit U2(IBinder iBinder, String str, String str2, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.removePairMonitor(iBinder, str, str2);
        return Unit.INSTANCE;
    }

    public static final Unit W2(CDM3Business cDM3Business, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.removeRefreshDeviceListener(cDM3Business.w2());
        return Unit.INSTANCE;
    }

    public static final Unit Y2(String str, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.requestDeviceBattery(str);
        return Unit.INSTANCE;
    }

    public static final Unit b3(String str, boolean z, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setOobeStatue(str, z);
        return Unit.INSTANCE;
    }

    public static final Unit i2(IBinder iBinder, String str, String str2, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addPairMonitor(iBinder, str, str2);
        return Unit.INSTANCE;
    }

    public static final Unit k2(CDM3Business cDM3Business, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addRefreshDeviceListener(cDM3Business.w2());
        return Unit.INSTANCE;
    }

    public static final Unit m2(CDM3Business cDM3Business, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addDeviceAppListChangeListener(cDM3Business.v2());
        return Unit.INSTANCE;
    }

    public static final AppListBean o2(String str, IDeviceManager it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.findDeviceAppListByMac(str);
    }

    public static final nq5 q2(String str, int[] iArr, IDeviceManager it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return nq5.INSTANCE.a(it.findDeviceAppStatusByMacAndAppIds(str, iArr));
    }

    public static final String t2(String str, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        String deviceBindPhoneMac = it.getDeviceBindPhoneMac(str);
        Intrinsics.checkNotNullExpressionValue(deviceBindPhoneMac, "getDeviceBindPhoneMac(...)");
        return deviceBindPhoneMac;
    }

    @Nullable
    public final VirtualAccountData C2(@Nullable String mac) {
        UserDeviceInfo userDeviceInfoH0 = h0(mac);
        if (userDeviceInfoH0 == null) {
            return null;
        }
        return userDeviceInfoH0.getVirtualAccountData();
    }

    public final void H2(AppListBean appListBean) {
        LocKDMHashSet<dwp> locKDMHashSet = this.mDeviceAppChangeListeners;
        try {
            locKDMHashSet.readLock();
            Iterator<dwp> it = locKDMHashSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                dwp next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.a(appListBean);
            }
            Unit unit = Unit.INSTANCE;
            locKDMHashSet.readUnLock();
        } catch (Throwable th) {
            locKDMHashSet.readUnLock();
            throw th;
        }
    }

    public final void I2(final boolean refreshClould) {
        LockList<o26> lockList = this.mDeviceRefreshLists;
        try {
            lockList.readLock();
            Iterator<o26> it = lockList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                o26 next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                final o26 o26Var = next;
                kn4.a("notifyDeviceRefresh", o26Var, new Function0() { // from class: com.oplus.aiunit.vision.j72
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CDM3Business.J2(o26Var, refreshClould);
                    }
                });
            }
            Unit unit = Unit.INSTANCE;
            lockList.readUnLock();
        } catch (Throwable th) {
            lockList.readUnLock();
            throw th;
        }
    }

    public final void K2(String mac, boolean oobeFinish) {
        LockList<zkd> lockList = this.mOobeStatusEventListeners;
        try {
            lockList.readLock();
            Iterator<zkd> it = lockList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                zkd next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.a(mac, oobeFinish);
            }
            Unit unit = Unit.INSTANCE;
            lockList.readUnLock();
        } catch (Throwable th) {
            lockList.readUnLock();
            throw th;
        }
    }

    public final void L2(final boolean refreshCloud) {
        g("notifyRefreshDevice", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.s72
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CDM3Business.M2(refreshCloud, (IDeviceManager) obj);
            }
        });
    }

    public final void R2(@NotNull mq5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LocKDMHashSet<dwp> locKDMHashSet = this.mDeviceAppChangeListeners;
        try {
            locKDMHashSet.writeLock();
            Iterator<dwp> it = locKDMHashSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                dwp next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (Intrinsics.areEqual(next.getDeviceAppListChangeListener(), listener)) {
                    it.remove();
                    break;
                }
            }
            if (locKDMHashSet.isEmpty()) {
                g("removeDeviceAppListChangeListener", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.a82
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CDM3Business.S2(this.i, (IDeviceManager) obj);
                    }
                });
            }
            Unit unit = Unit.INSTANCE;
            locKDMHashSet.writeUnLock();
        } catch (Throwable th) {
            locKDMHashSet.writeUnLock();
            throw th;
        }
    }

    public final void T2(@NotNull final IBinder token, @NotNull final String mac, @NotNull final String model) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(model, "model");
        g("removePairMonitor", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.u72
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CDM3Business.U2(token, mac, model, (IDeviceManager) obj);
            }
        });
    }

    public final void V2(@NotNull o26 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LockList<o26> lockList = this.mDeviceRefreshLists;
        try {
            lockList.writeLock();
            lockList.remove(listener);
            lockList.writeUnLock();
            if (this.mDeviceRefreshLists.isEmpty()) {
                g("removeRefreshDeviceListener", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.v72
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CDM3Business.W2(this.i, (IDeviceManager) obj);
                    }
                });
            }
        } catch (Throwable th) {
            lockList.writeUnLock();
            throw th;
        }
    }

    public final void X2(@Nullable final String mac) {
        if (mac != null) {
            g("requestDeviceBattery", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.b82
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CDM3Business.Y2(mac, (IDeviceManager) obj);
                }
            });
        } else {
            gp4.b(this.TAG, "requestDeviceBattery mac is null");
        }
    }

    public final void Z2(@NotNull String mac, boolean result) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        hnh.m(this.IWATCH_CALL_SPNAME).D(this.IWATCH_CALL_SPNAME + "_" + mac, result);
    }

    public final void a3(@Nullable final String mac, final boolean oobeFinish) {
        gp4.a(this.TAG, "setOobeStatue " + d7b.a(mac) + ",oobeFinish:" + oobeFinish);
        if (oobeFinish) {
            v1("");
        }
        if (mac != null) {
            g("oobeFinish", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.z72
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CDM3Business.b3(mac, oobeFinish, (IDeviceManager) obj);
                }
            });
        } else {
            gp4.b(this.TAG, "oobeFinish mac is null");
        }
    }

    public final void f2(@NotNull mq5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        l2(new dwp(listener, null, 2, null));
    }

    public final void g2(@Nullable String mac, @NotNull mq5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (mac != null && mac.length() != 0) {
            l2(new dwp(listener, mac));
            return;
        }
        gp4.b(this.TAG, "addDeviceAppListChangeListenerByMac mac is null or empty,any:" + listener);
    }

    public final void h2(@NotNull final IBinder token, @NotNull final String mac, @NotNull final String model) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(model, "model");
        g("addPairMonitor", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.n72
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CDM3Business.i2(token, mac, model, (IDeviceManager) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.i72, com.heytap.health.devicemanager.client.CDM1DeviceManager, com.oplus.aiunit.vision.x52
    public void i() {
        super.i();
        if (this.mDeviceRefreshLists != null && (!r0.isEmpty())) {
            g("addRefreshDeviceListener,onServiceConnect", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.o72
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CDM3Business.N2(this.i, (IDeviceManager) obj);
                }
            });
        }
        Unit unit = Unit.INSTANCE;
        g("addOobeStatusListener,onServiceConnect", unit, new Function1() { // from class: com.oplus.aiunit.vision.p72
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CDM3Business.O2(this.i, (IDeviceManager) obj);
            }
        });
        if (this.mOobeStatusEventListeners != null && (!r2.isEmpty())) {
            g("addSetOobeStatueEventListener,onServiceConnect", unit, new Function1() { // from class: com.oplus.aiunit.vision.q72
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CDM3Business.P2(this.i, (IDeviceManager) obj);
                }
            });
        }
        if (this.mDeviceAppChangeListeners == null || !(!r2.isEmpty())) {
            return;
        }
        g("addDeviceAppListChangeListener,onServiceConnect", unit, new Function1() { // from class: com.oplus.aiunit.vision.r72
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CDM3Business.Q2(this.i, (IDeviceManager) obj);
            }
        });
    }

    public final void j2(@NotNull o26 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LockList<o26> lockList = this.mDeviceRefreshLists;
        try {
            lockList.writeLock();
            lockList.add(listener);
            lockList.writeUnLock();
            g("addRefreshDeviceListener", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.w72
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CDM3Business.k2(this.i, (IDeviceManager) obj);
                }
            });
        } catch (Throwable th) {
            lockList.writeUnLock();
            throw th;
        }
    }

    public final void l2(dwp wrapperDeviceAppListChangeListener) {
        LocKDMHashSet<dwp> locKDMHashSet = this.mDeviceAppChangeListeners;
        try {
            locKDMHashSet.writeLock();
            locKDMHashSet.add(wrapperDeviceAppListChangeListener);
            locKDMHashSet.writeUnLock();
            g("addDeviceAppListChangeListener", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.y72
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CDM3Business.m2(this.i, (IDeviceManager) obj);
                }
            });
        } catch (Throwable th) {
            locKDMHashSet.writeUnLock();
            throw th;
        }
    }

    @Nullable
    public final AppListBean n2(@Nullable final String mac) {
        if (mac == null) {
            return null;
        }
        return (AppListBean) g("findDeviceAppListByMac", null, new Function1() { // from class: com.oplus.aiunit.vision.t72
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CDM3Business.o2(mac, (IDeviceManager) obj);
            }
        });
    }

    @Nullable
    public final nq5 p2(@Nullable final String mac, @NotNull final int... packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (mac != null && mac.length() != 0) {
            return (nq5) g("findDeviceAppStatusByMacAndAppIds", null, new Function1() { // from class: com.oplus.aiunit.vision.d82
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CDM3Business.q2(mac, packageName, (IDeviceManager) obj);
                }
            });
        }
        gp4.b(this.TAG, "findDeviceAppStatusByMacAndAppIds mac is null or empty");
        return null;
    }

    public final int r2(@Nullable String mac) {
        if (mac == null) {
            gp4.b(this.TAG, "getDeviceBattery mac is null");
            return 0;
        }
        UserDeviceInfo userDeviceInfoH0 = h0(mac);
        if (userDeviceInfoH0 != null) {
            return userDeviceInfoH0.getCapacityPercent();
        }
        gp4.b(this.TAG, "getDeviceBattery not find " + d7b.a(mac));
        return 0;
    }

    @NotNull
    public final String s2(@Nullable final String mac) {
        if (mac != null && mac.length() != 0) {
            return (String) g("getDeviceBindPhoneMac", "", new Function1() { // from class: com.oplus.aiunit.vision.x72
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CDM3Business.t2(mac, (IDeviceManager) obj);
                }
            });
        }
        gp4.b(this.TAG, "getDeviceBindPhoneMac mac is null or empty");
        return "";
    }

    public final boolean u2(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return hnh.m(this.IWATCH_CALL_SPNAME).h(this.IWATCH_CALL_SPNAME + "_" + mac, true);
    }

    public final CDM3Business$mDeviceAppListChangeBinder$2$1 v2() {
        return (CDM3Business$mDeviceAppListChangeBinder$2$1) this.mDeviceAppListChangeBinder.getValue();
    }

    public final CDM3Business$mDeviceRefreshBinder$2$1 w2() {
        return (CDM3Business$mDeviceRefreshBinder$2$1) this.mDeviceRefreshBinder.getValue();
    }

    public final CDM3Business$mOobeStateEventListenerBinder$2$1 x2() {
        return (CDM3Business$mOobeStateEventListenerBinder$2$1) this.mOobeStateEventListenerBinder.getValue();
    }

    public final CDM3Business$mOobeStatusListener$2$1 y2() {
        return (CDM3Business$mOobeStatusListener$2$1) this.mOobeStatusListener.getValue();
    }

    @NotNull
    public final LiveData<OobeStatusBean> z2() {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.c82
            @Override // java.lang.Runnable
            public final void run() {
                CDM3Business.A2(this.i);
            }
        });
        return this.mOobeStatusBeanMutableLiveData;
    }
}
