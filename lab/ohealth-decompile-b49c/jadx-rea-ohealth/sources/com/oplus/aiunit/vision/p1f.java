package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.google.protobuf.InvalidProtocolBufferException;
import com.op.proto.CapabilityHand;
import com.op.proto.CapabilitySynData;
import com.op.proto.ConnectResult;
import com.op.proto.ErrorCode;
import com.op.proto.StartSetting;
import com.op.proto.SyncOOBEState;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes10.dex */
public class p1f {
    public static MessageEvent a() {
        return new MessageEvent(11, 28, null);
    }

    public static MessageEvent b(int i) {
        return new MessageEvent(11, 6, ConnectResult.ConnectResultData.newBuilder().setConnectResult(i).setConnectResultSync(2).setSsoid(o6b.g(bm.a().n())).build().toByteArray());
    }

    public static MessageEvent c(boolean z) {
        CapabilitySynData.CapabilitySync.Builder builderNewBuilder = CapabilitySynData.CapabilitySync.newBuilder();
        if (z) {
            builderNewBuilder.setEndSyncAccept(0);
        } else {
            builderNewBuilder.setEndSyncAccept(1);
        }
        return new MessageEvent(11, 3, builderNewBuilder.setStartSyncAccept(10).setEndSyncResult(11).setMoreData(9).setStartSyncResult(12).setHasmore(true).build().toByteArray());
    }

    public static MessageEvent d() {
        return new MessageEvent(11, 9, CapabilitySynData.CapabilitySync.newBuilder().setEndSyncAccept(0).setStartSyncAccept(10).setEndSyncResult(11).setMoreData(9).setStartSyncResult(12).setHasmore(true).build().toByteArray());
    }

    public static MessageEvent e() {
        return new MessageEvent(11, 7, StartSetting.StartSettingData.newBuilder().setStartSetting(1).setStartSettingResult(2).build().toByteArray());
    }

    @Nullable
    public static SyncOOBEState.SyncState f(byte[] bArr) {
        try {
            return SyncOOBEState.SyncState.parseFrom(bArr);
        } catch (InvalidProtocolBufferException e) {
            gp4.a("ProtoBufCenter", "getOobeStatus: error " + e.getMessage());
            return null;
        }
    }

    public static MessageEvent g(int i) {
        return new MessageEvent(11, 1, CapabilityHand.Capability.newBuilder().setHandSignal(i).setHandResult(false).build().toByteArray());
    }

    public static int h(byte[] bArr) {
        gp4.a("ProtoBufCenter", "into onMessageReceived : parseSetHand");
        try {
            return ConnectResult.ConnectResultData.parseFrom(bArr).getConnectResultSync();
        } catch (InvalidProtocolBufferException unused) {
            return 1;
        }
    }

    public static boolean i(byte[] bArr) {
        ErrorCode.Code from;
        gp4.a("ProtoBufCenter", "into onMessageReceived : parseSetHand");
        try {
            from = ErrorCode.Code.parseFrom(bArr);
            gp4.a("ProtoBufCenter", "into parseSetHand : capability.handSignal=" + from.getCode());
        } catch (InvalidProtocolBufferException unused) {
        }
        return 100000 == from.getCode();
    }

    public static int j(byte[] bArr) {
        try {
            CapabilitySynData.CapabilitySync from = CapabilitySynData.CapabilitySync.parseFrom(bArr);
            gp4.a("ProtoBufCenter", "into handSettings : capability=" + from);
            gp4.a("ProtoBufCenter", "into handSettings : capability.handSignal=" + from.getEndSyncAccept());
            return from.getEndSyncAccept();
        } catch (InvalidProtocolBufferException unused) {
            return 99;
        }
    }

    public static MessageEvent k() {
        return l(18);
    }

    public static MessageEvent l(int i) {
        return new MessageEvent(11, 26, SyncOOBEState.OobeState.newBuilder().setState(i).build().toByteArray());
    }

    public static MessageEvent m() {
        return new MessageEvent(11, 27, null);
    }

    public static MessageEvent n() {
        return new MessageEvent(11, 2, CapabilitySynData.CapabilitySync.newBuilder().setStartSyncAccept(11).setStartSyncResult(10).setMoreData(9).setEndSyncAccept(12).setEndSyncResult(13).setHasmore(true).build().toByteArray());
    }
}
