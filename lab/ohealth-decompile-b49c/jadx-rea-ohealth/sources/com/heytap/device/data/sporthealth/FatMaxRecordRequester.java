package com.heytap.device.data.sporthealth;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.device.data.sporthealth.FatMaxRecordRequester;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.vg7;
import com.oplus.aiunit.vision.y9k;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/heytap/device/data/sporthealth/FatMaxRecordRequester;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "", "c", "(Ljava/lang/String;)V", "e", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class FatMaxRecordRequester {

    @NotNull
    public static final FatMaxRecordRequester a = new FatMaxRecordRequester();

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/device/data/sporthealth/FatMaxRecordRequester$a", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements kp4 {
        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            byte[] data = response.getData();
            f2b.o("FatMaxRecordRequester", "CID 91 response ok, payloadBytes=" + (data != null ? data.length : 0));
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.v("FatMaxRecordRequester", "CID 91 request failed: " + throwable.getMessage());
        }
    }

    @JvmStatic
    public static final void c(@Nullable String mac) {
        if (mac == null || mac.length() == 0) {
            f2b.o("FatMaxRecordRequester", "requestOnConnected: mac empty");
            return;
        }
        if (((Boolean) ur5.d(mac).a(new Function1() { // from class: com.oplus.aiunit.vision.xg7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FatMaxRecordRequester.d((uv5) obj));
            }
        })).booleanValue()) {
            f2b.o("FatMaxRecordRequester", "requestOnConnected: family device, skip");
            return;
        }
        if (!y9k.a(mac).R()) {
            f2b.o("FatMaxRecordRequester", "requestOnConnected: device not support FatMax record sync");
        } else if (lo4.managerApi.isConnected(mac)) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("FatMaxReq")), null, null, new FatMaxRecordRequester$requestOnConnected$2(mac, null), 3, null);
        } else {
            f2b.o("FatMaxRecordRequester", "requestOnConnected: device not connected");
        }
    }

    public static final boolean d(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.e9();
    }

    public final void e(String mac) {
        vg7 vg7Var = vg7.a;
        try {
            nn4.m(lo4.devicePrimary.callApi, mac, new MessageEvent(vg7Var.e(), vg7Var.d(), null), new a(), null, 5000L, 0, 40, null);
            f2b.o("FatMaxRecordRequester", "CID 91 request sent");
        } catch (Exception e) {
            f2b.g("FatMaxRecordRequester", "send CID 91 failed: " + e.getMessage());
        }
    }
}
