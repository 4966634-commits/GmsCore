package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.wearable.devicemanager.proto.S1NfcTapWf$NfcTapWfInfo;
import com.oplus.aiunit.vision.kq4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/wsc;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "", "isSupportNfc", "", "firmwareVersionCode", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;ZI)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class wsc {

    @NotNull
    public static final wsc a = new wsc();

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/wsc$a", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements kp4 {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ int b;

        public a(boolean z, int i) {
            this.a = z;
            this.b = i;
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            hnp.d("NfcTapInfoSync", "response " + response);
            ysc.k(mac, this.a ? 1 : 2);
            ysc.g(mac, this.b);
            ysc.i(mac, System.currentTimeMillis());
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            hnp.b("NfcTapInfoSync", "error:" + throwable.getMessage());
        }
    }

    public final void a(@NotNull String mac, boolean isSupportNfc, int firmwareVersionCode) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        hnp.d("NfcTapInfoSync", "sendMsgToWatch " + isSupportNfc + " firmwareVersionCode " + firmwareVersionCode);
        lo4.deviceMultiple.callApi.i(lo4.managerApi.m(), mac, new MessageEvent(1, 166, S1NfcTapWf$NfcTapWfInfo.newBuilder().setIsPhoneSupport(isSupportNfc).build().toByteArray()), new a(isSupportNfc, firmwareVersionCode), new kq4.b(1, 166), 30000L, 0);
    }
}
