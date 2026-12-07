package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.manager.IDeviceManager;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.host.HDMManager;
import com.heytap.health.protocol.dm.DMProto$BatteryInfo;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u0003R\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/jj1;", "Lcom/oplus/aiunit/vision/s41;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/devicemanager/manager/IDeviceManager;", "manager", TtmlNode.TAG_P, "(Landroid/content/Context;Lcom/heytap/health/devicemanager/manager/IDeviceManager;)Lcom/oplus/aiunit/vision/s41;", "Lcom/oplus/aiunit/vision/tq5;", "j", "()Lcom/oplus/aiunit/vision/tq5;", "", "x", "(Landroid/content/Context;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "", IDeviceEvent.FLAG_MAC, "C", "(Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "w", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "D", "G", "Lcom/oplus/aiunit/vision/r2o;", "n", "Lcom/oplus/aiunit/vision/r2o;", "mUpdateDeviceJob", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
/* loaded from: classes10.dex */
public final class jj1 extends s41 {

    @NotNull
    public static final jj1 m = new jj1();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final r2o mUpdateDeviceJob = new r2o(900000, 900000);

    public jj1() {
        super("Battery");
    }

    public static final void E() throws RemoteException {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (currentConnectId == null) {
            gp4.b(m.getTAG(), "startQueryBatteryTask mac is null");
            return;
        }
        jj1 jj1Var = m;
        UserDeviceInfo boundDeviceInfoByMac = jj1Var.n().getBoundDeviceInfoByMac(currentConnectId);
        if (boundDeviceInfoByMac != null) {
            if (((Boolean) ur5.e(boundDeviceInfoByMac.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.ij1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(jj1.F((DeviceModel) obj));
                }
            })).booleanValue()) {
                return;
            }
            jj1Var.C(currentConnectId);
            return;
        }
        gp4.b(jj1Var.getTAG(), "startQueryBatteryTask not find " + d7b.a(currentConnectId));
        Unit unit = Unit.INSTANCE;
    }

    public static final boolean F(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.F8();
    }

    public final void C(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        MessageEvent messageEventP = d5c.p(mac);
        np4 np4Var = lo4.deviceMultiple.messageApi;
        tq5.a aVar = tq5.a.c;
        Intrinsics.checkNotNull(messageEventP);
        np4Var.j(aVar, messageEventP);
    }

    public final void D() {
        mUpdateDeviceJob.a(new Runnable() { // from class: com.oplus.aiunit.vision.hj1
            @Override // java.lang.Runnable
            public final void run() throws RemoteException {
                jj1.E();
            }
        });
    }

    public final void G() {
        mUpdateDeviceJob.b();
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
        m.D();
        return s41VarP;
    }

    @Override // com.oplus.aiunit.vision.s41
    public void s(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        super.s(node);
        String nodeId = node.getNodeId();
        Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
        C(nodeId);
    }

    @Override // com.oplus.aiunit.vision.s41
    public void w(@NotNull tq5.c role, @NotNull String mac, @NotNull MessageEvent event) throws RemoteException {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        super.w(role, mac, event);
        if (f5c.b(event)) {
            try {
                DMProto$BatteryInfo from = DMProto$BatteryInfo.parseFrom(event.getData());
                Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
                gp4.d(getTAG(), "batteryInfo:" + from.getBatteryPercent() + ",mac:" + d7b.a(mac) + ",isCharging:" + from.getIsCharging());
                UserDeviceInfo boundDeviceInfoByMac = n().getBoundDeviceInfoByMac(mac);
                if (boundDeviceInfoByMac == null) {
                    gp4.b(m.getTAG(), "update battery not find " + mac);
                    return;
                }
                if (boundDeviceInfoByMac.getCapacityPercent() != from.getBatteryPercent()) {
                    boundDeviceInfoByMac.setCapacityPercent(from.getBatteryPercent());
                    boundDeviceInfoByMac.setChargeStatus(from.getIsCharging());
                    IDeviceManager iDeviceManagerN = m.n();
                    HDMManager hDMManager = iDeviceManagerN instanceof HDMManager ? (HDMManager) iDeviceManagerN : null;
                    if (hDMManager != null) {
                        hDMManager.notifyBatteryListener$device_manager_impl_release(boundDeviceInfoByMac);
                    }
                }
            } catch (InvalidProtocolBufferException e) {
                gp4.b(getTAG(), "parse battery error " + e.getMessage());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.s41
    public void x(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.x(context);
        G();
    }
}
