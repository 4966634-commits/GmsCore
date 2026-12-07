package com.heytap.health.telecom;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.heytap.health.telecom.proto.SmsProto;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.vfe;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

@Route(path = "/telecom/phonesms")
/* loaded from: classes11.dex */
public class PhoneSmsHandler extends DMIMessageHandler {
    public Context i;

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void B3(tq5 tq5Var, String str, MessageEvent messageEvent) {
        if (messageEvent.getCommandId() == 3) {
            try {
                SmsProto.PhoneSendSms from = SmsProto.PhoneSendSms.parseFrom(messageEvent.getData());
                vfe.a(this.i, from.getSmsSlotSubId(), from.getSmsDestinationAddress(), from.getSmsContent(), from.getSmsScAddress());
            } catch (InvalidProtocolBufferException e) {
                f2b.g("TelHealth.PhoneSmsHandler", "onMessageReceived : " + e.getMessage());
            }
        }
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void J2(Context context) {
        this.i = context;
    }
}
