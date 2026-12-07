package com.heytap.health.devicemanager.client;

import android.os.RemoteException;
import android.util.Base64;
import androidx.annotation.CallSuper;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.client.CDM1DeviceManager;
import com.heytap.health.devicemanager.deviceinfo.IDeviceStateListener;
import com.heytap.health.devicemanager.lock.LocKDMHashSet;
import com.heytap.health.devicemanager.lock.LockList;
import com.heytap.health.devicemanager.manager.IDeviceManager;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.wearable.oaf.proto.OafRecorder$OAFKscRecorde;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.ewp;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.kn4;
import com.oplus.aiunit.vision.lz5;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.my5;
import com.oplus.aiunit.vision.s52;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.tx5;
import com.oplus.aiunit.vision.vq5;
import com.oplus.aiunit.vision.vr5;
import com.oplus.aiunit.vision.x52;
import com.oplus.aiunit.vision.yc9;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0007*\u0001\\\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0003J#\u0010\r\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u001f¢\u0006\u0004\b\"\u0010!J\u0015\u0010$\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020#¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020#¢\u0006\u0004\b&\u0010%J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\nH\u0014¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u0004\u0018\u00010\b2\b\u0010'\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b,\u0010-J+\u00102\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010.2\u0010\u00101\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u000100H\u0015¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u0002042\b\u0010'\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b7\u0010+J\r\u00108\u001a\u00020\f¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u0004\u0018\u00010\n2\u0006\u0010:\u001a\u00020\n¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b=\u0010)J\u001d\u0010>\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010C\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\b2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u001f\u0010F\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\b2\u0006\u0010E\u001a\u00020AH\u0002¢\u0006\u0004\bF\u0010DJ)\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000H\"\u0004\b\u0000\u0010G2\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000HH\u0002¢\u0006\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0006\u0010LR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00140H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00190H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010OR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001f0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010OR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020V0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\b0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010OR\u001b\u0010a\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`¨\u0006b"}, d2 = {"Lcom/heytap/health/devicemanager/client/CDM1DeviceManager;", "Lcom/oplus/aiunit/vision/x52;", "<init>", "()V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfos", "", "reason", "", "J0", "(Ljava/util/List;Ljava/lang/String;)Z", "deviceinfo", "H0", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;Ljava/lang/String;)V", "j0", "()Ljava/util/List;", "Lcom/oplus/aiunit/vision/tx5;", "listener", "X", "(Lcom/oplus/aiunit/vision/tx5;)V", "F0", "Lcom/oplus/aiunit/vision/vr5;", "checkDB", "S", "(Lcom/oplus/aiunit/vision/vr5;Z)V", "E0", "(Lcom/oplus/aiunit/vision/vr5;)V", "Lcom/oplus/aiunit/vision/vq5;", "P", "(Lcom/oplus/aiunit/vision/vq5;)V", "D0", "Lcom/oplus/aiunit/vision/my5;", "a0", "(Lcom/oplus/aiunit/vision/my5;)V", "G0", IDeviceEvent.FLAG_MAC, "r0", "(Ljava/lang/String;)V", "f0", "(Ljava/lang/String;)Z", "h0", "(Ljava/lang/String;)Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "Ljava/io/PrintWriter;", "writer", "", "param", "f", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/tq5$c;", "l0", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/tq5$c;", "d0", "o0", "()Z", "deviceId", "n0", "(Ljava/lang/String;)Ljava/lang/String;", "p0", "y0", "(Ljava/util/List;)V", "deviceInfo", "", "state", "v0", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;I)V", "battery", "s0", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/heytap/health/devicemanager/lock/LockList;", "lockList", "e0", "(Lcom/heytap/health/devicemanager/lock/LockList;)Lcom/heytap/health/devicemanager/lock/LockList;", "Ljava/lang/String;", "TAG", "k", "Lcom/heytap/health/devicemanager/lock/LockList;", "mDeviceInfoUpdateListener", CmcdData.STREAM_TYPE_LIVE, "mDeviceConnectStateUpdateListener", CmcdData.OBJECT_TYPE_MANIFEST, "mDeviceBatteryUpdateListener", "Lcom/heytap/health/devicemanager/lock/LocKDMHashSet;", "Lcom/oplus/aiunit/vision/ewp;", "n", "Lcom/heytap/health/devicemanager/lock/LocKDMHashSet;", "mDeviceChangeListeners", "o", "mDeviceInfos", "com/heytap/health/devicemanager/client/CDM1DeviceManager$mDeviceStateBinder$2$1", TtmlNode.TAG_P, "Lkotlin/Lazy;", "m0", "()Lcom/heytap/health/devicemanager/client/CDM1DeviceManager$mDeviceStateBinder$2$1;", "mDeviceStateBinder", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCDM1DeviceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CDM1DeviceManager.kt\ncom/heytap/health/devicemanager/client/CDM1DeviceManager\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,469:1\n28#2,9:470\n28#2,9:479\n28#2,9:488\n18#2,8:497\n29#2,8:505\n29#2,8:513\n17#2,9:521\n17#2,9:530\n17#2,9:539\n17#2,9:548\n17#2,9:557\n17#2,9:566\n28#2,9:575\n28#2,9:584\n28#2,9:593\n17#2,9:602\n17#2,9:611\n28#2,9:620\n28#2,9:629\n28#2,9:638\n28#2,9:648\n28#2,5:657\n34#2,3:664\n18#2,8:669\n29#2,8:677\n28#2,9:685\n28#2,9:694\n28#2,9:703\n28#2,9:712\n1#3:647\n1869#4,2:662\n1869#4,2:667\n*S KotlinDebug\n*F\n+ 1 CDM1DeviceManager.kt\ncom/heytap/health/devicemanager/client/CDM1DeviceManager\n*L\n57#1:470,9\n58#1:479,9\n59#1:488,9\n62#1:497,8\n83#1:505,8\n122#1:513,8\n151#1:521,9\n168#1:530,9\n177#1:539,9\n196#1:548,9\n202#1:557,9\n218#1:566,9\n224#1:575,9\n225#1:584,9\n226#1:593,9\n235#1:602,9\n252#1:611,9\n265#1:620,9\n287#1:629,9\n303#1:638,9\n341#1:648,9\n421#1:657,5\n421#1:664,3\n136#1:669,8\n140#1:677,8\n269#1:685,9\n278#1:694,9\n292#1:703,9\n308#1:712,9\n423#1:662,2\n98#1:667,2\n*E\n"})
/* loaded from: classes10.dex */
public class CDM1DeviceManager extends x52 {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "CDM1DeviceManager";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final LockList<tx5> mDeviceInfoUpdateListener = new LockList<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final LockList<vr5> mDeviceConnectStateUpdateListener = new LockList<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final LockList<vq5> mDeviceBatteryUpdateListener = new LockList<>();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final LocKDMHashSet<ewp> mDeviceChangeListeners = new LocKDMHashSet<>();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final LockList<UserDeviceInfo> mDeviceInfos = new LockList<>();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy mDeviceStateBinder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.n62
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CDM1DeviceManager.q0(this.i);
        }
    });

    public static final Unit A0(tx5 tx5Var, List list) {
        tx5Var.q(list);
        return Unit.INSTANCE;
    }

    public static final void B0(CDM1DeviceManager cDM1DeviceManager, List list) {
        LocKDMHashSet<ewp> locKDMHashSet = cDM1DeviceManager.mDeviceChangeListeners;
        try {
            locKDMHashSet.readLock();
            Iterator<ewp> it = locKDMHashSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                ewp next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.a(list.size());
            }
            Unit unit = Unit.INSTANCE;
            locKDMHashSet.readUnLock();
        } catch (Throwable th) {
            locKDMHashSet.readUnLock();
            throw th;
        }
    }

    public static final Unit C0(CDM1DeviceManager cDM1DeviceManager, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addDeviceStateListener(cDM1DeviceManager.m0());
        return Unit.INSTANCE;
    }

    public static final Object I0(UserDeviceInfo userDeviceInfo, IDeviceManager it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.updateDeviceInfo(userDeviceInfo));
    }

    public static final boolean K0(List list, String str, CDM1DeviceManager cDM1DeviceManager, IDeviceManager it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            UserDeviceInfo userDeviceInfo = (UserDeviceInfo) it2.next();
            gp4.a(cDM1DeviceManager.TAG, "updateDeviceInfos reason:" + str + " " + userDeviceInfo);
        }
        return it.updateDeviceInfos(list, str);
    }

    public static final void Q(final CDM1DeviceManager cDM1DeviceManager, vq5 vq5Var) {
        if (((Boolean) cDM1DeviceManager.g("addDeviceBatteryListener", Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.m62
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CDM1DeviceManager.R(this.i, (IDeviceManager) obj));
            }
        })).booleanValue()) {
            for (UserDeviceInfo userDeviceInfo : cDM1DeviceManager.j0()) {
                vq5Var.notifyUpdateBattery(userDeviceInfo, userDeviceInfo.getCapacityPercent());
            }
        }
    }

    public static final boolean R(CDM1DeviceManager cDM1DeviceManager, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addDeviceStateListener(cDM1DeviceManager.m0());
        return true;
    }

    public static /* synthetic */ void T(CDM1DeviceManager cDM1DeviceManager, vr5 vr5Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addDeviceConnectListener");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        cDM1DeviceManager.S(vr5Var, z);
    }

    public static final void U(final CDM1DeviceManager cDM1DeviceManager, final vr5 vr5Var) {
        if (((Boolean) cDM1DeviceManager.g("addDeviceConnectListener", Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.a62
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CDM1DeviceManager.V(this.i, (IDeviceManager) obj));
            }
        })).booleanValue()) {
            kn4.a("addDeviceConnectListener", vr5Var, new Function0() { // from class: com.oplus.aiunit.vision.b62
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CDM1DeviceManager.W(this.i, vr5Var);
                }
            });
        }
    }

    public static final boolean V(CDM1DeviceManager cDM1DeviceManager, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addDeviceStateListener(cDM1DeviceManager.m0());
        return true;
    }

    public static final Unit W(CDM1DeviceManager cDM1DeviceManager, vr5 vr5Var) {
        for (UserDeviceInfo userDeviceInfo : cDM1DeviceManager.j0()) {
            vr5Var.M6(userDeviceInfo, userDeviceInfo.getConnectionState());
        }
        return Unit.INSTANCE;
    }

    public static final void Y(final CDM1DeviceManager cDM1DeviceManager, tx5 tx5Var) {
        if (((Boolean) cDM1DeviceManager.g("addDeviceInfoListener", Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.z52
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CDM1DeviceManager.Z(this.i, (IDeviceManager) obj));
            }
        })).booleanValue()) {
            List<UserDeviceInfo> listJ0 = cDM1DeviceManager.j0();
            if (listJ0.isEmpty()) {
                return;
            }
            tx5Var.q(listJ0);
        }
    }

    public static final boolean Z(CDM1DeviceManager cDM1DeviceManager, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addDeviceStateListener(cDM1DeviceManager.m0());
        return true;
    }

    public static final void b0(final CDM1DeviceManager cDM1DeviceManager, my5 my5Var) {
        if (((Boolean) cDM1DeviceManager.g("addDeviceInfoListener", Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.i62
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CDM1DeviceManager.c0(this.i, (IDeviceManager) obj));
            }
        })).booleanValue()) {
            List<UserDeviceInfo> listJ0 = cDM1DeviceManager.j0();
            if (listJ0.isEmpty()) {
                return;
            }
            my5Var.b(listJ0.size());
        }
    }

    public static final boolean c0(CDM1DeviceManager cDM1DeviceManager, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addDeviceStateListener(cDM1DeviceManager.m0());
        return true;
    }

    public static final boolean g0(String str, IDeviceManager it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.deleteDeviceByMac(str);
    }

    public static final UserDeviceInfo i0(String str, CDM1DeviceManager cDM1DeviceManager, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        UserDeviceInfo boundDeviceInfoByMac = it.getBoundDeviceInfoByMac(str);
        UserDeviceInfo userDeviceInfoM4841clone = boundDeviceInfoByMac != null ? boundDeviceInfoByMac.m4841clone() : null;
        gp4.a(cDM1DeviceManager.TAG, "getBoundDeviceInfoByMac by service " + userDeviceInfoM4841clone);
        it.addDeviceStateListener(cDM1DeviceManager.m0());
        return userDeviceInfoM4841clone;
    }

    public static final List k0(CDM1DeviceManager cDM1DeviceManager, List list, IDeviceManager api) throws RemoteException {
        Intrinsics.checkNotNullParameter(api, "api");
        api.addDeviceStateListener(cDM1DeviceManager.m0());
        List<UserDeviceInfo> boundDeviceInfos = api.getBoundDeviceInfos();
        LockList<UserDeviceInfo> lockList = cDM1DeviceManager.mDeviceInfos;
        try {
            lockList.writeLock();
            lockList.clear();
            lockList.addAll(boundDeviceInfos);
            lockList.writeUnLock();
            LockList<UserDeviceInfo> lockList2 = cDM1DeviceManager.mDeviceInfos;
            try {
                lockList2.readLock();
                Iterator<UserDeviceInfo> it = lockList2.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    UserDeviceInfo userDeviceInfoM4841clone = it.next().m4841clone();
                    Intrinsics.checkNotNullExpressionValue(userDeviceInfoM4841clone, "clone(...)");
                    list.add(userDeviceInfoM4841clone);
                }
                Unit unit = Unit.INSTANCE;
                lockList2.readUnLock();
                return list;
            } catch (Throwable th) {
                lockList2.readUnLock();
                throw th;
            }
        } catch (Throwable th2) {
            lockList.writeUnLock();
            throw th2;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.health.devicemanager.client.CDM1DeviceManager$mDeviceStateBinder$2$1] */
    public static final CDM1DeviceManager$mDeviceStateBinder$2$1 q0(final CDM1DeviceManager cDM1DeviceManager) {
        return new IDeviceStateListener.Stub() { // from class: com.heytap.health.devicemanager.client.CDM1DeviceManager$mDeviceStateBinder$2$1
            @Override // com.heytap.health.devicemanager.deviceinfo.IDeviceStateListener
            public void notifyActiveMacChange(String mac) {
                Intrinsics.checkNotNullParameter(mac, "mac");
                this.this$0.r0(mac);
            }

            @Override // com.heytap.health.devicemanager.deviceinfo.IDeviceStateListener
            public void notifyUpdateBattery(UserDeviceInfo deviceInfo, int battery) {
                Object next;
                Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
                LockList lockList = this.this$0.mDeviceInfos;
                CDM1DeviceManager cDM1DeviceManager2 = this.this$0;
                try {
                    lockList.writeLock();
                    Iterator<T> it = lockList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (UserDeviceInfo.isSameDevice((UserDeviceInfo) next, deviceInfo)) {
                                break;
                            }
                        }
                    }
                    UserDeviceInfo userDeviceInfo = (UserDeviceInfo) next;
                    if (userDeviceInfo != null) {
                        gp4.a(cDM1DeviceManager2.TAG, "udpate " + d7b.a(deviceInfo.getMac()) + " battery to " + battery);
                        userDeviceInfo.setCapacityPercent(battery);
                    } else {
                        gp4.b(cDM1DeviceManager2.TAG, "notifyUpdateBattery not find " + d7b.a(deviceInfo.getMac()));
                        Unit unit = Unit.INSTANCE;
                    }
                    lockList.writeUnLock();
                    this.this$0.s0(deviceInfo, battery);
                } catch (Throwable th) {
                    lockList.writeUnLock();
                    throw th;
                }
            }

            @Override // com.heytap.health.devicemanager.deviceinfo.IDeviceStateListener
            public void notifyUpdateConnectState(UserDeviceInfo deviceInfo, int state) {
                Object next;
                Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
                LockList lockList = this.this$0.mDeviceInfos;
                CDM1DeviceManager cDM1DeviceManager2 = this.this$0;
                try {
                    lockList.writeLock();
                    Iterator<T> it = lockList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (UserDeviceInfo.isSameDevice((UserDeviceInfo) next, deviceInfo)) {
                                break;
                            }
                        }
                    }
                    UserDeviceInfo userDeviceInfo = (UserDeviceInfo) next;
                    if (userDeviceInfo != null) {
                        gp4.a(cDM1DeviceManager2.TAG, "udpate " + d7b.a(deviceInfo.getMac()) + " connect state to " + state);
                        userDeviceInfo.setConnectionState(state);
                    } else {
                        gp4.b(cDM1DeviceManager2.TAG, "notifyUpdateConnectState not find " + d7b.a(deviceInfo.getMac()));
                        Unit unit = Unit.INSTANCE;
                    }
                    lockList.writeUnLock();
                    this.this$0.v0(deviceInfo, state);
                } catch (Throwable th) {
                    lockList.writeUnLock();
                    throw th;
                }
            }

            @Override // com.heytap.health.devicemanager.deviceinfo.IDeviceStateListener
            public void notifyUpdateDeviceInfos(List<UserDeviceInfo> deviceInfos) {
                Intrinsics.checkNotNullParameter(deviceInfos, "deviceInfos");
                LockList lockList = this.this$0.mDeviceInfos;
                CDM1DeviceManager cDM1DeviceManager2 = this.this$0;
                try {
                    lockList.writeLock();
                    lockList.clear();
                    lockList.addAll(deviceInfos);
                    gp4.a(cDM1DeviceManager2.TAG, "udpate device info list");
                    cDM1DeviceManager2.p0("notifyUpdateDeviceInfos");
                    Unit unit = Unit.INSTANCE;
                    lockList.writeUnLock();
                    this.this$0.y0(deviceInfos);
                } catch (Throwable th) {
                    lockList.writeUnLock();
                    throw th;
                }
            }
        };
    }

    public static final void t0(LockList lockList, final UserDeviceInfo userDeviceInfo, final int i) {
        try {
            lockList.readLock();
            Iterator<T> it = lockList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                final vq5 vq5Var = (vq5) next;
                kn4.a("notifyUpdateBattery", vq5Var, new Function0() { // from class: com.oplus.aiunit.vision.l62
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CDM1DeviceManager.u0(vq5Var, userDeviceInfo, i);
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

    public static final Unit u0(vq5 vq5Var, UserDeviceInfo userDeviceInfo, int i) {
        vq5Var.notifyUpdateBattery(userDeviceInfo, i);
        return Unit.INSTANCE;
    }

    public static final void w0(LockList lockList, final UserDeviceInfo userDeviceInfo, final int i) {
        try {
            lockList.readLock();
            Iterator<T> it = lockList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                final vr5 vr5Var = (vr5) next;
                kn4.a("notifyUpdateConnectState", vr5Var, new Function0() { // from class: com.oplus.aiunit.vision.h62
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CDM1DeviceManager.x0(vr5Var, userDeviceInfo, i);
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

    public static final Unit x0(vr5 vr5Var, UserDeviceInfo userDeviceInfo, int i) {
        vr5Var.M6(userDeviceInfo, i);
        return Unit.INSTANCE;
    }

    public static final void z0(LockList lockList, final List list) {
        try {
            lockList.readLock();
            Iterator<T> it = lockList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                final tx5 tx5Var = (tx5) next;
                kn4.a("notifyDeviceInfoUpdate", tx5Var, new Function0() { // from class: com.oplus.aiunit.vision.f62
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CDM1DeviceManager.A0(tx5Var, list);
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

    public final void D0(@NotNull vq5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LockList<vq5> lockList = this.mDeviceBatteryUpdateListener;
        try {
            lockList.writeLock();
            lockList.remove(listener);
        } finally {
            lockList.writeUnLock();
        }
    }

    public final void E0(@NotNull vr5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LockList<vr5> lockList = this.mDeviceConnectStateUpdateListener;
        try {
            lockList.writeLock();
            lockList.remove(listener);
        } finally {
            lockList.writeUnLock();
        }
    }

    public final void F0(@NotNull tx5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LockList<tx5> lockList = this.mDeviceInfoUpdateListener;
        try {
            lockList.writeLock();
            lockList.remove(listener);
        } finally {
            lockList.writeUnLock();
        }
    }

    public final void G0(@NotNull my5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LocKDMHashSet<ewp> locKDMHashSet = this.mDeviceChangeListeners;
        try {
            locKDMHashSet.writeLock();
            Iterator<ewp> it = locKDMHashSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ewp next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (Intrinsics.areEqual(next.getDeviceListChangeListener(), listener)) {
                    it.remove();
                    break;
                }
            }
            Unit unit = Unit.INSTANCE;
            locKDMHashSet.writeUnLock();
        } catch (Throwable th) {
            locKDMHashSet.writeUnLock();
            throw th;
        }
    }

    public final void H0(@NotNull final UserDeviceInfo deviceinfo, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(deviceinfo, "deviceinfo");
        Intrinsics.checkNotNullParameter(reason, "reason");
        gp4.d(this.TAG, "updateDeviceInfo reason:" + reason);
        g("updateDeviceInfo,reason:" + reason, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.g62
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CDM1DeviceManager.I0(deviceinfo, (IDeviceManager) obj);
            }
        });
    }

    public final boolean J0(@NotNull final List<? extends UserDeviceInfo> deviceInfos, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(deviceInfos, "deviceInfos");
        Intrinsics.checkNotNullParameter(reason, "reason");
        boolean zIsEmpty = deviceInfos.isEmpty();
        lz5.a.f(deviceInfos);
        return ((Boolean) h("updateDeviceInfos,isNullOrEmpty:" + zIsEmpty + ",reason:" + reason, !zIsEmpty, Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.p62
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CDM1DeviceManager.K0(deviceInfos, reason, this, (IDeviceManager) obj));
            }
        })).booleanValue();
    }

    public final void P(@NotNull final vq5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LockList<vq5> lockList = this.mDeviceBatteryUpdateListener;
        try {
            lockList.writeLock();
            lockList.add(listener);
            lockList.writeUnLock();
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.k62
                @Override // java.lang.Runnable
                public final void run() {
                    CDM1DeviceManager.Q(this.i, listener);
                }
            });
        } catch (Throwable th) {
            lockList.writeUnLock();
            throw th;
        }
    }

    public final void S(@NotNull final vr5 listener, boolean checkDB) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LockList<vr5> lockList = this.mDeviceConnectStateUpdateListener;
        try {
            lockList.writeLock();
            lockList.add(listener);
            lockList.writeUnLock();
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.y52
                @Override // java.lang.Runnable
                public final void run() {
                    CDM1DeviceManager.U(this.i, listener);
                }
            });
        } catch (Throwable th) {
            lockList.writeUnLock();
            throw th;
        }
    }

    public final void X(@NotNull final tx5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LockList<tx5> lockList = this.mDeviceInfoUpdateListener;
        try {
            lockList.writeLock();
            lockList.add(listener);
            lockList.writeUnLock();
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.j62
                @Override // java.lang.Runnable
                public final void run() {
                    CDM1DeviceManager.Y(this.i, listener);
                }
            });
        } catch (Throwable th) {
            lockList.writeUnLock();
            throw th;
        }
    }

    public final void a0(@NotNull final my5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LocKDMHashSet<ewp> locKDMHashSet = this.mDeviceChangeListeners;
        try {
            locKDMHashSet.writeLock();
            locKDMHashSet.add(new ewp(listener));
            locKDMHashSet.writeUnLock();
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.u62
                @Override // java.lang.Runnable
                public final void run() {
                    CDM1DeviceManager.b0(this.i, listener);
                }
            });
        } catch (Throwable th) {
            locKDMHashSet.writeUnLock();
            throw th;
        }
    }

    public final boolean d0(@Nullable String mac) {
        if (mac == null || mac.length() == 0) {
            gp4.b(this.TAG, "checkDeviceIsPairSecondary mac is null or empty");
            return false;
        }
        UserDeviceInfo userDeviceInfoH0 = h0(mac);
        if (userDeviceInfoH0 != null) {
            return userDeviceInfoH0.isBindSecondary();
        }
        return false;
    }

    public final <T> LockList<T> e0(LockList<T> lockList) {
        LockList<T> lockList2 = new LockList<>();
        lockList2.addAll(lockList);
        return lockList2;
    }

    @Override // com.oplus.aiunit.vision.x52
    @CallSuper
    public void f(@Nullable PrintWriter writer, @Nullable String[] param) {
        super.f(writer, param);
        StringBuilder sb = new StringBuilder();
        sb.append("mDeviceConnectStateUpdateListener:" + this.mDeviceConnectStateUpdateListener);
        sb.append("\nmDeviceBatteryUpdateListener:" + this.mDeviceBatteryUpdateListener);
        sb.append("\nmDeviceInfoUpdateListener:" + this.mDeviceInfoUpdateListener);
        LockList<UserDeviceInfo> lockList = this.mDeviceInfos;
        try {
            lockList.readLock();
            sb.append("\nmDeviceInfos size:" + this.mDeviceInfos.size());
            Iterator<UserDeviceInfo> it = lockList.iterator();
            while (it.hasNext()) {
                sb.append("\n" + it.next());
            }
            Unit unit = Unit.INSTANCE;
            lockList.readUnLock();
            gp4.a(this.TAG, sb.toString());
        } catch (Throwable th) {
            lockList.readUnLock();
            throw th;
        }
    }

    public final boolean f0(@Nullable final String mac) {
        if (mac != null) {
            return ((Boolean) g("deleteDeviceByMac", Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.d62
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(CDM1DeviceManager.g0(mac, (IDeviceManager) obj));
                }
            })).booleanValue();
        }
        gp4.b(this.TAG, "deleteDeviceByMac mac is null");
        return false;
    }

    @Nullable
    public final UserDeviceInfo h0(@Nullable final String mac) {
        UserDeviceInfo userDeviceInfoM4841clone;
        if (mac == null || mac.length() == 0) {
            gp4.b(this.TAG, "getBoundDeviceInfoByMac mac is null or empty");
            return null;
        }
        LockList<UserDeviceInfo> lockList = this.mDeviceInfos;
        try {
            lockList.readLock();
            if (lockList.isEmpty()) {
                userDeviceInfoM4841clone = null;
            } else {
                Iterator<UserDeviceInfo> it = lockList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (true) {
                    if (!it.hasNext()) {
                        userDeviceInfoM4841clone = null;
                        break;
                    }
                    UserDeviceInfo next = it.next();
                    if (UserDeviceInfo.isSameDevice(next, mac)) {
                        gp4.a(this.TAG, "getBoundDeviceInfoByMac find " + d7b.a(mac) + " by client");
                        userDeviceInfoM4841clone = next.m4841clone();
                        break;
                    }
                }
                if (userDeviceInfoM4841clone == null) {
                    gp4.b(this.TAG, "getBoundDeviceInfoByMac not find " + d7b.a(mac));
                    Unit unit = Unit.INSTANCE;
                }
            }
            lockList.readUnLock();
            if (userDeviceInfoM4841clone == null) {
                return (UserDeviceInfo) g("getBoundDeviceInfoByMac", null, new Function1() { // from class: com.oplus.aiunit.vision.o62
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CDM1DeviceManager.i0(mac, this, (IDeviceManager) obj);
                    }
                });
            }
            gp4.a(this.TAG, "getBoundDeviceInfoByMac by client " + userDeviceInfoM4841clone);
            return userDeviceInfoM4841clone;
        } catch (Throwable th) {
            lockList.readUnLock();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    @Override // com.oplus.aiunit.vision.x52
    @CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void i() {
        super.i();
        LockList<tx5> lockList = this.mDeviceInfoUpdateListener;
        boolean z = false;
        if (lockList != null) {
            try {
                lockList.readLock();
                if (!lockList.isEmpty()) {
                    z = true;
                } else {
                    LockList<vr5> lockList2 = this.mDeviceConnectStateUpdateListener;
                    if (lockList2 != null) {
                        try {
                            lockList2.readLock();
                            if (!(!lockList2.isEmpty())) {
                                LockList<vq5> lockList3 = this.mDeviceBatteryUpdateListener;
                                if (lockList3 != null) {
                                    try {
                                        lockList3.readLock();
                                        if (!lockList3.isEmpty()) {
                                        }
                                    } finally {
                                        lockList3.readUnLock();
                                    }
                                }
                            }
                        } finally {
                            lockList2.readUnLock();
                        }
                    }
                }
            } finally {
                lockList.readUnLock();
            }
        }
        gp4.d(this.TAG, "onServiceConnect notEmpty:" + z);
        List<UserDeviceInfo> listJ0 = j0();
        LockList<UserDeviceInfo> lockList4 = this.mDeviceInfos;
        if (lockList4 != null) {
            try {
                lockList4.writeLock();
                lockList4.clear();
                lockList4.addAll(listJ0);
                p0("onServiceConnect");
                Unit unit = Unit.INSTANCE;
            } finally {
                lockList4.writeUnLock();
            }
        }
        g("onServiceConnect", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.t62
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CDM1DeviceManager.C0(this.i, (IDeviceManager) obj);
            }
        });
        if (!listJ0.isEmpty()) {
            y0(listJ0);
        }
        for (UserDeviceInfo userDeviceInfo : listJ0) {
            v0(userDeviceInfo, userDeviceInfo.getConnectionState());
            s0(userDeviceInfo, userDeviceInfo.getCapacityPercent());
        }
    }

    @Override // com.oplus.aiunit.vision.x52
    @CallSuper
    public void j() {
        super.j();
        gp4.b(this.TAG, "onServiceDisconnect dis all device");
        LockList<UserDeviceInfo> lockList = this.mDeviceInfos;
        try {
            lockList.readLock();
            Iterator<UserDeviceInfo> it = lockList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                v0(it.next(), 103);
            }
            Unit unit = Unit.INSTANCE;
            lockList.readUnLock();
        } catch (Throwable th) {
            lockList.readUnLock();
            throw th;
        }
    }

    @NotNull
    public final List<UserDeviceInfo> j0() {
        final ArrayList arrayList = new ArrayList();
        LockList<UserDeviceInfo> lockList = this.mDeviceInfos;
        try {
            lockList.readLock();
            if (!lockList.isEmpty()) {
                Iterator<UserDeviceInfo> it = lockList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    UserDeviceInfo userDeviceInfoM4841clone = it.next().m4841clone();
                    Intrinsics.checkNotNullExpressionValue(userDeviceInfoM4841clone, "clone(...)");
                    arrayList.add(userDeviceInfoM4841clone);
                }
            }
            Unit unit = Unit.INSTANCE;
            lockList.readUnLock();
            if (arrayList.isEmpty()) {
                return (List) g("getDeviceInfos", CollectionsKt.emptyList(), new Function1() { // from class: com.oplus.aiunit.vision.q62
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CDM1DeviceManager.k0(this.i, arrayList, (IDeviceManager) obj);
                    }
                });
            }
            gp4.a(this.TAG, "getBoundDeviceInfos by client");
            return arrayList;
        } catch (Throwable th) {
            lockList.readUnLock();
            throw th;
        }
    }

    @NotNull
    public final tq5.c l0(@Nullable String mac) {
        tq5.c deviceRole;
        if (mac == null || mac.length() == 0) {
            gp4.b(this.TAG, "getDeviceRoleByMac fail mac is null or empty," + mac);
            return tq5.c.b.d;
        }
        UserDeviceInfo userDeviceInfoH0 = h0(mac);
        if (userDeviceInfoH0 != null && (deviceRole = userDeviceInfoH0.getDeviceRole()) != null) {
            return deviceRole;
        }
        gp4.b(this.TAG, "getDeviceRoleByMac not find " + d7b.a(mac));
        return tq5.c.b.d;
    }

    public final CDM1DeviceManager$mDeviceStateBinder$2$1 m0() {
        return (CDM1DeviceManager$mDeviceStateBinder$2$1) this.mDeviceStateBinder.getValue();
    }

    @Nullable
    public final String n0(@NotNull String deviceId) {
        Object next;
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Iterator<T> it = j0().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            UserDeviceInfo userDeviceInfo = (UserDeviceInfo) next;
            try {
                String strT = hnh.m("preference_device_manager").t("dm_ble_secret_meta_data_" + userDeviceInfo.getMac());
                Intrinsics.checkNotNull(strT);
                zAreEqual = Intrinsics.areEqual(s52.a(OafRecorder$OAFKscRecorde.parseFrom(Base64.decode(StringsKt.replace$default(strT, "\n", "", false, 4, (Object) null), 2)).getRemoteDeviceId().toByteArray()), deviceId);
            } catch (Exception e) {
                gp4.b("DMBaseBaseDeviceManager", "getMacByDeviceId: ex " + e);
                zAreEqual = false;
            }
            if (zAreEqual) {
                break;
            }
        }
        UserDeviceInfo userDeviceInfo2 = (UserDeviceInfo) next;
        if (userDeviceInfo2 != null) {
            return userDeviceInfo2.getMac();
        }
        return null;
    }

    public final boolean o0() {
        return yc9.InitApi.isSupportDynamicRegisterAgent();
    }

    public final void p0(String reason) {
        if (ml0.n()) {
            Iterator<UserDeviceInfo> it = this.mDeviceInfos.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                UserDeviceInfo next = it.next();
                gp4.a(this.TAG, reason + ",logDevice:" + next);
            }
        }
    }

    public void r0(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
    }

    public final void s0(final UserDeviceInfo deviceInfo, final int battery) {
        LockList<vq5> lockList = this.mDeviceBatteryUpdateListener;
        try {
            lockList.readLock();
            final LockList lockListE0 = e0(lockList);
            lockList.readUnLock();
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.e62
                @Override // java.lang.Runnable
                public final void run() {
                    CDM1DeviceManager.t0(lockListE0, deviceInfo, battery);
                }
            });
        } catch (Throwable th) {
            lockList.readUnLock();
            throw th;
        }
    }

    public final void v0(final UserDeviceInfo deviceInfo, final int state) {
        LockList<vr5> lockList = this.mDeviceConnectStateUpdateListener;
        try {
            lockList.readLock();
            final LockList lockListE0 = e0(lockList);
            lockList.readUnLock();
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.c62
                @Override // java.lang.Runnable
                public final void run() {
                    CDM1DeviceManager.w0(lockListE0, deviceInfo, state);
                }
            });
        } catch (Throwable th) {
            lockList.readUnLock();
            throw th;
        }
    }

    public final void y0(final List<? extends UserDeviceInfo> deviceInfos) {
        LockList<tx5> lockList = this.mDeviceInfoUpdateListener;
        try {
            lockList.readLock();
            final LockList lockListE0 = e0(lockList);
            lockList.readUnLock();
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.r62
                @Override // java.lang.Runnable
                public final void run() {
                    CDM1DeviceManager.z0(lockListE0, deviceInfos);
                }
            });
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.s62
                @Override // java.lang.Runnable
                public final void run() {
                    CDM1DeviceManager.B0(this.i, deviceInfos);
                }
            });
        } catch (Throwable th) {
            lockList.readUnLock();
            throw th;
        }
    }
}
