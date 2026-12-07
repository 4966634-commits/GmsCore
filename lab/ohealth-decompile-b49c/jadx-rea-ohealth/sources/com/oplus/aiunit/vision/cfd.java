package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.wearable.devicemanager.bean.SyncCommonProto;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.common.Priority;
import java.security.SecureRandom;

/* loaded from: classes2.dex */
public class cfd extends sdn {
    @Override // com.oplus.aiunit.vision.sdn
    public void c(MessageEvent messageEvent, int i) {
        try {
            SyncCommonProto.Result from = SyncCommonProto.Result.parseFrom(messageEvent.getData());
            int syncType = from.getSyncType();
            long timeCheckCode = from.getTimeCheckCode();
            long timeConfirmationCode = from.getTimeConfirmationCode();
            f2b.o("OldTimeHandler", "[dealWithSyncTimeRsp] --> " + from.toString());
            if (timeCheckCode == -2 && timeConfirmationCode == -2 && syncType == 0) {
                f2b.g("OldTimeHandler", "[dealWithSyncTimeRsp] --> request time occur error, send broadcast to OOBE <FAILED>");
                g(i, SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US == ((long) from.getErrorCode()));
            } else if (timeCheckCode != -1) {
                f2b.o("OldTimeHandler", "[dealWithSyncTimeRsp] --> second send time");
                k(from.getSyncType(), from.getTimeCheckCode() + 1);
            } else {
                if (timeConfirmationCode == -1 || syncType != 0) {
                    return;
                }
                f2b.o("OldTimeHandler", "[dealWithSyncTimeRsp] --> OOBE sync time complete, send broadcast to OOBE <SUCCESS>");
                g(i, SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US == ((long) from.getErrorCode()));
            }
        } catch (InvalidProtocolBufferException e) {
            f2b.g("OldTimeHandler", "[dealWithSyncTimeRsp] --> error=" + e.getMessage());
        }
    }

    @Override // com.oplus.aiunit.vision.sdn
    public void f(int i) {
        j(i, new SecureRandom().nextLong(), -1L);
    }

    public final void j(int i, long j, long j2) {
        SyncCommonProto.TimeInfo.Builder timeConfirmationCode = SyncCommonProto.TimeInfo.newBuilder().setTime(System.currentTimeMillis()).setSyncType(i).setTimeCheckCode(j).setTimeConfirmationCode(j2);
        fdn.a(lo4.managerApi.getCurrentConnectId()).O3(timeConfirmationCode);
        SyncCommonProto.TimeInfo timeInfoBuild = timeConfirmationCode.build();
        f2b.o("OldTimeHandler", "[requestSyncTime] --> " + timeInfoBuild.toString());
        MessageEvent messageEvent = new MessageEvent(1, 5, timeInfoBuild.toByteArray());
        messageEvent.setPriority(Priority.PRIORITY_HIGH);
        lo4.devicePrimary.messageApi.b(messageEvent);
    }

    public void k(int i, long j) {
        j(i, -1L, j);
    }
}
