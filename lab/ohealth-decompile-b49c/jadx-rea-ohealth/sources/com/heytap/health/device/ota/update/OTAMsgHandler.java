package com.heytap.health.device.ota.update;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.device.ota.OTAUpdateMainApi;
import com.heytap.health.device.ota.check.OTADeviceQueryManager;
import com.heytap.health.device.ota.check.OTADeviceTransManager;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.oplus.aiunit.vision.f2b;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import heytap.health.device.protocol.ota.OTAProto$QueryParams;
import heytap.health.device.protocol.ota.OTAProto$RequestTransfer;
import heytap.health.device.protocol.ota.OTAProto$RspUpdFileDataVerify;
import heytap.health.device.protocol.ota.OTAProto$RspUpdFileVerify;
import heytap.health.device.protocol.ota.OTAProto$RspUpdFinish;
import heytap.health.device.protocol.ota.OTAProto$RspUpdInfo;
import heytap.health.device.protocol.ota.OTAProto$RspUpdNegotiate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/ota/msg")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/device/ota/update/OTAMsgHandler;", "Lcom/heytap/health/devicemanager/client/impl/arouter/DMIMessageHandler;", "<init>", "()V", "Landroid/content/Context;", "context", "", "J2", "(Landroid/content/Context;)V", "", "nodeId", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "messageEvent", "e4", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "i4", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OTAMsgHandler extends DMIMessageHandler {
    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void J2(@Nullable Context context) {
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void e4(@NotNull String nodeId, @NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        try {
            i4(nodeId, messageEvent);
        } catch (Exception e) {
            f2b.g("OTAMsgHandler", e.getMessage());
            a.o().u(e.getMessage());
        }
    }

    public final void i4(String nodeId, MessageEvent messageEvent) throws InvalidProtocolBufferException {
        int commandId = messageEvent.getCommandId();
        if (commandId == 2) {
            OTAProto$RspUpdInfo from = OTAProto$RspUpdInfo.parseFrom(messageEvent.getData());
            f2b.o("OTAMsgHandler", "CID_OTA_RES_UPD: " + from);
            if (a.o().m(2)) {
                a.o().C(from);
                return;
            }
            return;
        }
        if (commandId == 4) {
            OTAProto$RspUpdNegotiate from2 = OTAProto$RspUpdNegotiate.parseFrom(messageEvent.getData());
            f2b.o("OTAMsgHandler", "CID_OTA_RSP_UPD_NEGOTIATE_VALUE: " + from2);
            if (a.o().m(4)) {
                a.o().D(from2);
                return;
            }
            return;
        }
        if (commandId == 7) {
            OTAProto$RspUpdFileDataVerify from3 = OTAProto$RspUpdFileDataVerify.parseFrom(messageEvent.getData());
            f2b.o("OTAMsgHandler", "handleMessageEvent: OTA_A7 rspUpdFileDataVerify:" + from3 + a.J());
            if (a.o().n(7, from3.getVerifySeed())) {
                a.o().L(from3);
                return;
            }
            return;
        }
        if (commandId == 9) {
            OTAProto$RspUpdFileVerify from4 = OTAProto$RspUpdFileVerify.parseFrom(messageEvent.getData());
            f2b.o("OTAMsgHandler", "handleMessageEvent: OTA_A9 rspUpdFileVerify:" + from4 + a.J());
            if (a.o().n(9, from4.getVerifySeed())) {
                a.o().v(from4);
                return;
            }
            return;
        }
        if (commandId == 11) {
            f2b.o("OTAMsgHandler", "handleMessageEvent: OTA_A11 status: " + OTAProto$RspUpdFinish.parseFrom(messageEvent.getData()).getStatusType() + ", time: " + a.J());
            a.o().w();
            return;
        }
        switch (commandId) {
            case 16:
                OTAProto$QueryParams from5 = OTAProto$QueryParams.parseFrom(messageEvent.getData());
                OTADeviceQueryManager oTADeviceQueryManager = OTADeviceQueryManager.a;
                String language = from5.getLanguage();
                Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
                oTADeviceQueryManager.b(nodeId, language);
                break;
            case 17:
                OTAUpdateMainApi.INSTANCE.d();
                break;
            case 18:
                OTAProto$RequestTransfer from6 = OTAProto$RequestTransfer.parseFrom(messageEvent.getData());
                f2b.o("OTAMsgHandler", "request transfer: " + from6);
                OTADeviceTransManager oTADeviceTransManager = OTADeviceTransManager.a;
                Intrinsics.checkNotNull(from6);
                oTADeviceTransManager.j(nodeId, from6);
                break;
        }
    }
}
