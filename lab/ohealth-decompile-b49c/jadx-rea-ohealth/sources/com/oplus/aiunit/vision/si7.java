package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\b\u0005*\u0002\u0010\u0014\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J'\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/si7;", "", "<init>", "()V", "", "g", "f", "", "deviceId", "otaVersion", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "d", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "e", "(Ljava/lang/String;)Ljava/lang/String;", "com/oplus/aiunit/vision/si7$b", "b", "Lcom/oplus/aiunit/vision/si7$b;", "nodeListener", "com/oplus/aiunit/vision/si7$a", "c", "Lcom/oplus/aiunit/vision/si7$a;", "deviceInfoListener", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class si7 {

    @NotNull
    public static final si7 a = new si7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final b nodeListener = new b();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final a deviceInfoListener = new a();

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/si7$a", "Lcom/oplus/aiunit/vision/tx5;", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "list", "", "q", "(Ljava/util/List;)V", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFatmaxSportCapabilitySynchronizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatmaxSportCapabilitySynchronizer.kt\ncom/heytap/sports/recommend/service/FatmaxSportCapabilitySynchronizer$deviceInfoListener$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,127:1\n1761#2,3:128\n*S KotlinDebug\n*F\n+ 1 FatmaxSportCapabilitySynchronizer.kt\ncom/heytap/sports/recommend/service/FatmaxSportCapabilitySynchronizer$deviceInfoListener$1\n*L\n51#1:128,3\n*E\n"})
    public static final class a implements tx5 {
        @Override // com.oplus.aiunit.vision.tx5
        public void q(List<? extends UserDeviceInfo> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            String currActiveMac = lo4.managerApi.getCurrActiveMac();
            if (currActiveMac.length() > 0) {
                List<? extends UserDeviceInfo> list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    return;
                }
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (UserDeviceInfo.isSameDevice((UserDeviceInfo) it.next(), currActiveMac)) {
                        f2b.o("FatmaxSportSync", "device info updated, check FatMax OTA version");
                        si7.a.f();
                        return;
                    }
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/si7$b", "Lcom/oplus/aiunit/vision/up4$a;", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements up4.a {
        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerConnected(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            si7 si7Var = si7.a;
            String nodeId = node.getNodeId();
            Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
            f2b.o("FatmaxSportSync", "primary device connected, check FatMax cache: " + si7Var.e(nodeId));
            si7Var.f();
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerDisconnected(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            si7 si7Var = si7.a;
            String nodeId = node.getNodeId();
            Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
            f2b.o("FatmaxSportSync", "primary device disconnected: " + si7Var.e(nodeId));
            qi7.a.d();
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/si7$c", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements kp4 {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            si7.a.d(mac, this.a, response);
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.v("FatmaxSportSync", "CID 90 failed: " + throwable.getMessage());
        }
    }

    public final void d(String deviceId, String otaVersion, MessageEvent response) {
        try {
            Set<Integer> setA = oi7.a.a(response.getData());
            qi7.a.e(deviceId, otaVersion, setA);
            f2b.o("FatmaxSportSync", "CID 90 response saved, sportCount=" + setA.size());
        } catch (Exception e) {
            f2b.g("FatmaxSportSync", "parse CID 90 failed: " + e.getMessage());
        }
    }

    public final String e(String deviceId) {
        return "***" + StringsKt.takeLast(deviceId, 4);
    }

    public final void f() {
        qi7 qi7Var = qi7.a;
        qi7Var.d();
        ip4 ip4Var = lo4.managerApi;
        String currActiveMac = ip4Var.getCurrActiveMac();
        if (currActiveMac.length() == 0 || !ip4Var.isConnected(currActiveMac)) {
            f2b.o("FatmaxSportSync", "skip CID 90: current primary device is not connected");
            return;
        }
        UserDeviceInfo boundDeviceInfoByMac = ip4Var.getBoundDeviceInfoByMac(currActiveMac);
        String strD = ri7.d(boundDeviceInfoByMac != null ? boundDeviceInfoByMac.getOtaVersion() : null);
        if (!ri7.e(qi7Var.c(currActiveMac), strD)) {
            f2b.o("FatmaxSportSync", "skip CID 90: OTA version unchanged");
            return;
        }
        oi7 oi7Var = oi7.a;
        try {
            nn4.m(lo4.devicePrimary.callApi, currActiveMac, new MessageEvent(oi7Var.c(), oi7Var.b(), null), new c(strD), null, 5000L, 0, 40, null);
        } catch (Exception e) {
            f2b.g("FatmaxSportSync", "send CID 90 failed: " + e.getMessage());
        }
    }

    public final void g() {
        lo4.devicePrimary.nodeApi.h(nodeListener);
        lo4.managerApi.e(deviceInfoListener);
    }
}
