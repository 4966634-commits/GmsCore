package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.annotation.NonNull;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.device.ota.check.OTACheckHelper;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.kq4;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes10.dex */
public class r6d {
    public final Map<String, DMProto$ConnectDeviceInfo> a;

    public class a implements up4.a {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerConnected(@NotNull Node node) {
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerDisconnected(@NonNull Node node) {
            f2b.o("OTADeviceInfoManager", "onDisconnect, clear device info");
            r6d.this.a.remove(node.getNodeId());
            q8d.m(node.getNodeId());
        }
    }

    public class b implements kp4 {
        public final /* synthetic */ yv5 a;
        public final /* synthetic */ String b;

        public b(yv5 yv5Var, String str) {
            this.a = yv5Var;
            this.b = str;
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(@NonNull String str, @NonNull MessageEvent messageEvent) {
            try {
                DMProto$ConnectDeviceInfo from = DMProto$ConnectDeviceInfo.parseFrom(messageEvent.getData());
                f2b.c("OTADeviceInfoManager", from.toString());
                r6d.this.a.put(this.b, from);
                OTACheckHelper.b(this.b, from.getDeviceOtaVersion());
                this.a.a(from);
            } catch (InvalidProtocolBufferException e) {
                f2b.g("OTADeviceInfoManager", "error get device info: " + e.getMessage());
                this.a.a(null);
            }
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(@NonNull DMCallException dMCallException) {
            f2b.g("OTADeviceInfoManager", "onError: " + dMCallException.getMessage());
            this.a.a(null);
        }
    }

    public static final class c {
        public static final r6d a = new r6d();
    }

    public static r6d c() {
        return c.a;
    }

    public void d(final String str, final yv5 yv5Var) {
        if (TextUtils.isEmpty(str)) {
            f2b.v("OTADeviceInfoManager", "request device version with empty mac");
            yv5Var.a(null);
        } else {
            if (!TextUtils.equals(str, lo4.managerApi.getCurrentConnectId())) {
                f2b.v("OTADeviceInfoManager", "getCurrentConnectId is different with mac");
                yv5Var.a(null);
                return;
            }
            DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo = this.a.get(str);
            if (dMProto$ConnectDeviceInfo != null) {
                yv5Var.a(dMProto$ConnectDeviceInfo);
            } else {
                qx5.d(str).j(new Function1() { // from class: com.oplus.aiunit.vision.q6d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return this.i.e(yv5Var, str, (z2h) obj);
                    }
                });
            }
        }
    }

    public final /* synthetic */ Unit e(yv5 yv5Var, String str, z2h z2hVar) {
        try {
            lo4.devicePrimary.callApi.h(str, (MessageEvent) z2hVar.c(), new b(yv5Var, str), kq4.c.a, 5000L, 0);
        } catch (Exception e) {
            f2b.g("OTADeviceInfoManager", e.getMessage());
            yv5Var.a(null);
        }
        return Unit.INSTANCE;
    }

    public r6d() {
        this.a = new ArrayMap();
        lo4.devicePrimary.nodeApi.h(new a());
    }
}
