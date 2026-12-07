package com.heytap.health.devicemanagerimpl.host;

import android.content.Context;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.constant.Constants;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.devicemanager.connect.IDeviceRefreshListener;
import com.heytap.health.devicemanager.connect.IDevicesRemoveRefreshListener;
import com.heytap.health.devicemanager.deviceinfo.IOobeStateEventListener;
import com.heytap.health.devicemanager.deviceinfo.IOobeStatusListener;
import com.heytap.health.devicemanager.deviceinfo.IParentalControlEnableListener;
import com.heytap.health.devicemanager.listener.IDeviceAppListChangeListener;
import com.heytap.health.devicemanager.processor.bean.AppListBean;
import com.heytap.health.devicemanagerimpl.host.HDM3Business;
import com.heytap.health.devicemanagerimpl.host.business.DeviceAppListBusiness;
import com.heytap.health.devicemanagerimpl.host.business.OobeBusiness;
import com.heytap.health.devicemanagerimpl.host.business.PairSecondBusiness;
import com.heytap.health.devicemanagerimpl.host.business.PrivacyPolicyBusiness;
import com.heytap.health.devicemanagerimpl.host.business.ReportDeviceInfoBusiness;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.d6e;
import com.oplus.aiunit.vision.h8e;
import com.oplus.aiunit.vision.ika;
import com.oplus.aiunit.vision.jj1;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mfe;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.np4;
import com.oplus.aiunit.vision.nq5;
import com.oplus.aiunit.vision.r26;
import com.oplus.aiunit.vision.r4f;
import com.oplus.aiunit.vision.s41;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\b \u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J5\u0010\f\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JS\u0010\u0018\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\u00132\u0019\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00018\u00000\t¢\u0006\u0002\b\u00142\u0006\u0010\u0016\u001a\u00028\u00012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0082\b¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010!\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010\"J\u001f\u0010$\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b$\u0010\"J\u001f\u0010%\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b%\u0010\"J\u0017\u0010&\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010\u0011J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\n2\u0006\u0010(\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J'\u00104\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u000eH\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\n2\u0006\u0010(\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\n2\u0006\u0010(\u001a\u000209H\u0016¢\u0006\u0004\b<\u0010;J\u0017\u0010>\u001a\u00020\n2\u0006\u0010(\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\n2\u0006\u0010(\u001a\u00020=H\u0016¢\u0006\u0004\b@\u0010?J\u0017\u0010B\u001a\u00020\n2\u0006\u0010(\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\n2\u0006\u0010(\u001a\u00020AH\u0016¢\u0006\u0004\bD\u0010CJ\u0017\u0010F\u001a\u00020\n2\u0006\u0010E\u001a\u00020.H\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\n2\u0006\u0010(\u001a\u00020HH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\n2\u0006\u0010(\u001a\u00020HH\u0016¢\u0006\u0004\bK\u0010JJ\u001f\u0010O\u001a\u00020N2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bO\u0010PJ\u0019\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\n2\u0006\u0010T\u001a\u00020.H\u0016¢\u0006\u0004\bU\u0010GJ'\u0010Y\u001a\u00020\n2\u0006\u0010W\u001a\u00020V2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020\u000eH\u0016¢\u0006\u0004\bY\u0010ZJ+\u0010[\u001a\u00020\n2\u0006\u0010W\u001a\u00020V2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010X\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b[\u0010ZJ\u0017\u0010\\\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\\\u0010]J+\u0010b\u001a\u00020\n2\b\u0010_\u001a\u0004\u0018\u00010^2\u0010\u0010a\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010`H\u0014¢\u0006\u0004\bb\u0010cR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010e¨\u0006f"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/host/HDM3Business;", "Lcom/heytap/health/devicemanagerimpl/host/HDM2Connect;", "Lcom/oplus/aiunit/vision/np4$a;", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/s41;", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "Lkotlin/Function1;", "", Constants.EXTRA_INTENT_ACTION, "forEachByRole", "(Ljava/util/List;Lcom/oplus/aiunit/vision/tq5$c;Lkotlin/jvm/functions/Function1;)V", "", IDeviceEvent.FLAG_MAC, "sendAppVersionCode", "(Ljava/lang/String;)V", ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlin/ExtensionFunctionType;", "block", "defRtn", "callback", "businessConvert", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "init0", "(Landroid/content/Context;)V", "release", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "onDevicePreConnected", "(Lcom/oplus/aiunit/vision/tq5$c;Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onDeviceConnected", "onDeviceBondConnected", "onDeviceDisconnected", "requestDeviceBattery", "Lcom/heytap/health/devicemanager/deviceinfo/IOobeStatusListener;", "listener", "addOobeStatusListener", "(Lcom/heytap/health/devicemanager/deviceinfo/IOobeStatusListener;)V", "Lcom/heytap/health/devicemanager/deviceinfo/IOobeStateEventListener;", "addOobeStateEventListener", "(Lcom/heytap/health/devicemanager/deviceinfo/IOobeStateEventListener;)V", "", "oobeFinish", "setOobeStatue", "(Ljava/lang/String;Z)V", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "onMessageReceived", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "reason", "notifyUnbindStart", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/heytap/health/devicemanager/connect/IDeviceRefreshListener;", "addRefreshDeviceListener", "(Lcom/heytap/health/devicemanager/connect/IDeviceRefreshListener;)V", "removeRefreshDeviceListener", "Lcom/heytap/health/devicemanager/connect/IDevicesRemoveRefreshListener;", "addDevicesRemoveRefreshListener", "(Lcom/heytap/health/devicemanager/connect/IDevicesRemoveRefreshListener;)V", "removeDevicesRemoveRefreshListener", "Lcom/heytap/health/devicemanager/deviceinfo/IParentalControlEnableListener;", "addParentalControlEnableChangeListener", "(Lcom/heytap/health/devicemanager/deviceinfo/IParentalControlEnableListener;)V", "removeParentalControlEnableChangeListener", XmlReader.VALUE_ENABLE, "notifyParentalControlEnableChangeListener", "(Z)V", "Lcom/heytap/health/devicemanager/listener/IDeviceAppListChangeListener;", "addDeviceAppListChangeListener", "(Lcom/heytap/health/devicemanager/listener/IDeviceAppListChangeListener;)V", "removeDeviceAppListChangeListener", "", "appIds", "", "findDeviceAppStatusByMacAndAppIds", "(Ljava/lang/String;[I)I", "Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "findDeviceAppListByMac", "(Ljava/lang/String;)Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "refreshCloud", "notifyPushResult", "Landroid/os/IBinder;", zzfjs.zzad, "model", "addPairMonitor", "(Landroid/os/IBinder;Ljava/lang/String;Ljava/lang/String;)V", "removePairMonitor", "getDeviceBindPhoneMac", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/io/PrintWriter;", "writer", "", "param", "doDump", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", "businessList", "Ljava/util/List;", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHDM3Business.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HDM3Business.kt\ncom/heytap/health/devicemanagerimpl/host/HDM3Business\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,278:1\n215#1,7:283\n215#1,7:290\n215#1,7:297\n215#1,7:304\n215#1,7:311\n215#1,7:318\n215#1,7:325\n215#1,7:332\n215#1,7:339\n215#1,7:346\n215#1,7:353\n215#1,7:360\n215#1,7:367\n215#1,7:374\n215#1,7:381\n215#1,7:388\n215#1,7:395\n215#1,7:402\n215#1,7:409\n215#1,7:416\n1869#2,2:279\n1869#2,2:281\n1869#2,2:423\n*S KotlinDebug\n*F\n+ 1 HDM3Business.kt\ncom/heytap/health/devicemanagerimpl/host/HDM3Business\n*L\n126#1:283,7\n132#1:290,7\n138#1:297,7\n144#1:304,7\n156#1:311,7\n162#1:318,7\n168#1:325,7\n174#1:332,7\n180#1:339,7\n186#1:346,7\n192#1:353,7\n198#1:360,7\n225#1:367,7\n231#1:374,7\n237#1:381,7\n243#1:388,7\n249#1:395,7\n255#1:402,7\n261#1:409,7\n267#1:416,7\n68#1:279,2\n93#1:281,2\n274#1:423,2\n*E\n"})
/* loaded from: classes10.dex */
public abstract class HDM3Business extends HDM2Connect implements np4.a {

    @NotNull
    private final List<s41> businessList = new ArrayList();

    private final <T, R> R businessConvert(Function1<? super s41, ? extends T> block, R defRtn, Function1<? super T, ? extends R> callback) {
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            T tInvoke = block.invoke(it.next());
            if (tInvoke != null) {
                return callback.invoke(tInvoke);
            }
        }
        return defRtn;
    }

    private final void forEachByRole(List<s41> list, tq5.c cVar, Function1<? super s41, Unit> function1) {
        for (s41 s41Var : list) {
            if (s41Var.j().b(cVar)) {
                function1.invoke(s41Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDeviceBondConnected$lambda$4(Node node, s41 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.s(node);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDeviceConnected$lambda$2(Node node, s41 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.t(node);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDeviceDisconnected$lambda$5(Node node, s41 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.u(node);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDevicePreConnected$lambda$1(Node node, s41 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.v(node);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMessageReceived$lambda$13(tq5.c cVar, String str, MessageEvent messageEvent, s41 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.w(cVar, str, messageEvent);
        return Unit.INSTANCE;
    }

    private final void sendAppVersionCode(String mac) {
        int iG = ml0.g();
        np4 np4Var = lo4.deviceMultiple.messageApi;
        tq5.a aVar = tq5.a.c;
        MessageEvent messageEventA = d5c.A(iG, 1);
        Intrinsics.checkNotNullExpressionValue(messageEventA, "getHealthVersionCode(...)");
        np4Var.f(aVar, mac, messageEventA, null);
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void addDeviceAppListChangeListener(@NotNull IDeviceAppListChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            DeviceAppListBusiness deviceAppListBusinessD = it.next().d();
            if (deviceAppListBusinessD != null) {
                deviceAppListBusinessD.E(listener);
                return;
            }
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void addDevicesRemoveRefreshListener(@NotNull IDevicesRemoveRefreshListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            r26 r26VarC = it.next().c();
            if (r26VarC != null) {
                r26VarC.C(listener);
                return;
            }
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void addOobeStateEventListener(@NotNull IOobeStateEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            OobeBusiness oobeBusinessE = it.next().e();
            if (oobeBusinessE != null) {
                oobeBusinessE.J(listener);
                return;
            }
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void addOobeStatusListener(@NotNull IOobeStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            OobeBusiness oobeBusinessE = it.next().e();
            if (oobeBusinessE != null) {
                oobeBusinessE.K(listener);
                return;
            }
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void addPairMonitor(@NotNull IBinder token, @NotNull String mac, @NotNull String model) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(model, "model");
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            d6e d6eVarF = it.next().f();
            if (d6eVarF != null) {
                d6eVarF.A(token, mac, model);
                return;
            }
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void addParentalControlEnableChangeListener(@NotNull IParentalControlEnableListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            h8e h8eVarG = it.next().g();
            if (h8eVarG != null) {
                h8eVarG.C(listener);
                return;
            }
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void addRefreshDeviceListener(@NotNull IDeviceRefreshListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            r4f r4fVarI = it.next().i();
            if (r4fVarI != null) {
                r4fVarI.C(listener);
                return;
            }
        }
    }

    @Override // com.heytap.health.devicemanagerimpl.host.HDM2Connect, com.heytap.health.devicemanagerimpl.host.HDM1DeviceManager, com.heytap.health.devicemanagerimpl.host.HDM0Heytap
    public void doDump(@Nullable PrintWriter writer, @Nullable String[] param) {
        super.doDump(writer, param);
        Iterator<T> it = this.businessList.iterator();
        while (it.hasNext()) {
            ((s41) it.next()).k(writer, param);
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    @Nullable
    public AppListBean findDeviceAppListByMac(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            DeviceAppListBusiness deviceAppListBusinessD = it.next().d();
            if (deviceAppListBusinessD != null) {
                return deviceAppListBusinessD.G(mac);
            }
        }
        return null;
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public int findDeviceAppStatusByMacAndAppIds(@NotNull String mac, @NotNull int[] appIds) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(appIds, "appIds");
        int status = nq5.b.c.getStatus();
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            DeviceAppListBusiness deviceAppListBusinessD = it.next().d();
            if (deviceAppListBusinessD != null) {
                return deviceAppListBusinessD.H(mac, Arrays.copyOf(appIds, appIds.length)).getStatus();
            }
        }
        return status;
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    @NotNull
    public String getDeviceBindPhoneMac(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            mfe mfeVarH = it.next().h();
            if (mfeVarH != null) {
                return mfeVarH.A(mac);
            }
        }
        return "";
    }

    @Override // com.heytap.health.devicemanagerimpl.host.HDM2Connect
    public void init0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.init0(context);
        lo4.deviceMultiple.messageApi.p(tq5.a.c, this);
        this.businessList.add(jj1.m.p(context, this));
        this.businessList.add(OobeBusiness.m.p(context, this));
        this.businessList.add(d6e.m.p(context, this));
        this.businessList.add(r4f.m.p(context, this));
        this.businessList.add(ReportDeviceInfoBusiness.m.p(context, this));
        this.businessList.add(r26.m.p(context, this));
        this.businessList.add(DeviceAppListBusiness.m.p(context, this));
        this.businessList.add(h8e.m.p(context, this));
        this.businessList.add(PrivacyPolicyBusiness.m.p(context, this));
        this.businessList.add(mfe.m.p(context, this));
        this.businessList.add(PairSecondBusiness.m.p(context, this));
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void notifyParentalControlEnableChangeListener(boolean enable) {
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            h8e h8eVarG = it.next().g();
            if (h8eVarG != null) {
                h8eVarG.D(enable);
                return;
            }
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void notifyPushResult(boolean refreshCloud) {
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            r4f r4fVarI = it.next().i();
            if (r4fVarI != null) {
                r4fVarI.D(refreshCloud);
                return;
            }
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void notifyUnbindStart(@NotNull String mac, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            r4f r4fVarI = it.next().i();
            if (r4fVarI != null) {
                r4fVarI.G(mac, reason);
                return;
            }
        }
    }

    @Override // com.heytap.health.devicemanagerimpl.host.HDM2Connect
    public void onDeviceBondConnected(@NotNull tq5.c role, @NotNull final Node node) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(node, "node");
        super.onDeviceBondConnected(role, node);
        forEachByRole(this.businessList, role, new Function1() { // from class: com.oplus.aiunit.vision.bm8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HDM3Business.onDeviceBondConnected$lambda$4(node, (s41) obj);
            }
        });
    }

    @Override // com.heytap.health.devicemanagerimpl.host.HDM2Connect
    public void onDeviceConnected(@NotNull tq5.c role, @NotNull final Node node) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(node, "node");
        super.onDeviceConnected(role, node);
        forEachByRole(this.businessList, role, new Function1() { // from class: com.oplus.aiunit.vision.cm8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HDM3Business.onDeviceConnected$lambda$2(node, (s41) obj);
            }
        });
        ika.a().c();
        String nodeId = node.getNodeId();
        Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
        sendAppVersionCode(nodeId);
    }

    @Override // com.heytap.health.devicemanagerimpl.host.HDM2Connect
    public void onDeviceDisconnected(@NotNull tq5.c role, @NotNull final Node node) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(node, "node");
        super.onDeviceDisconnected(role, node);
        forEachByRole(this.businessList, role, new Function1() { // from class: com.oplus.aiunit.vision.fm8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HDM3Business.onDeviceDisconnected$lambda$5(node, (s41) obj);
            }
        });
    }

    @Override // com.heytap.health.devicemanagerimpl.host.HDM2Connect
    public void onDevicePreConnected(@NotNull tq5.c role, @NotNull final Node node) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(node, "node");
        super.onDevicePreConnected(role, node);
        forEachByRole(this.businessList, role, new Function1() { // from class: com.oplus.aiunit.vision.em8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HDM3Business.onDevicePreConnected$lambda$1(node, (s41) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.np4.a
    public void onMessageReceived(@NotNull final tq5.c role, @NotNull final String mac, @NotNull final MessageEvent event) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        forEachByRole(this.businessList, role, new Function1() { // from class: com.oplus.aiunit.vision.dm8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HDM3Business.onMessageReceived$lambda$13(role, mac, event, (s41) obj);
            }
        });
    }

    @Override // com.heytap.health.devicemanagerimpl.host.HDM2Connect
    public void release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.release(context);
        Iterator<T> it = this.businessList.iterator();
        while (it.hasNext()) {
            ((s41) it.next()).x(context);
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void removeDeviceAppListChangeListener(@NotNull IDeviceAppListChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            DeviceAppListBusiness deviceAppListBusinessD = it.next().d();
            if (deviceAppListBusinessD != null) {
                deviceAppListBusinessD.Q(listener);
                return;
            }
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void removeDevicesRemoveRefreshListener(@NotNull IDevicesRemoveRefreshListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            r26 r26VarC = it.next().c();
            if (r26VarC != null) {
                r26VarC.H(listener);
                return;
            }
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void removePairMonitor(@NotNull IBinder token, @Nullable String mac, @Nullable String model) {
        Intrinsics.checkNotNullParameter(token, "token");
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            d6e d6eVarF = it.next().f();
            if (d6eVarF != null) {
                d6eVarF.C(token, mac, model);
                return;
            }
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void removeParentalControlEnableChangeListener(@NotNull IParentalControlEnableListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            h8e h8eVarG = it.next().g();
            if (h8eVarG != null) {
                h8eVarG.G(listener);
                return;
            }
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void removeRefreshDeviceListener(@NotNull IDeviceRefreshListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            r4f r4fVarI = it.next().i();
            if (r4fVarI != null) {
                r4fVarI.H(listener);
                return;
            }
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void requestDeviceBattery(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            jj1 jj1VarB = it.next().b();
            if (jj1VarB != null) {
                jj1VarB.C(mac);
                return;
            }
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void setOobeStatue(@NotNull String mac, boolean oobeFinish) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Unit unit = Unit.INSTANCE;
        Iterator<s41> it = this.businessList.iterator();
        while (it.hasNext()) {
            OobeBusiness oobeBusinessE = it.next().e();
            if (oobeBusinessE != null) {
                oobeBusinessE.Y(mac, oobeFinish);
                return;
            }
        }
    }
}
