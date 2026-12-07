package com.heytap.health.devicemanager.client.impl;

import android.os.Bundle;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.connect.rawapi.IResult;
import com.heytap.health.devicemanager.client.params.ConnectParams;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.in4;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.iz5;
import com.oplus.aiunit.vision.jn4;
import com.oplus.aiunit.vision.mo4;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.my5;
import com.oplus.aiunit.vision.pp0;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.tx5;
import com.oplus.aiunit.vision.vq5;
import com.oplus.aiunit.vision.vr5;
import com.oplus.aiunit.vision.yc9;
import com.oplus.aiunit.vision.z82;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001}B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\fJ-\u0010\u0017\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001a\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0018J'\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010\u0010J\u001f\u0010!\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001bH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\rH\u0016¢\u0006\u0004\b(\u0010\u0012J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010.\u001a\u0004\u0018\u00010)2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b0\u00101J'\u00104\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u00103\u001a\u0002022\u0006\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b6\u0010\u0010J\u000f\u00107\u001a\u00020\rH\u0016¢\u0006\u0004\b7\u0010\u0012J\u0019\u00108\u001a\u00020\u001b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u001bH\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u001bH\u0016¢\u0006\u0004\b<\u0010;J\u000f\u0010=\u001a\u00020\u001bH\u0016¢\u0006\u0004\b=\u0010;J\u000f\u0010>\u001a\u00020\u001bH\u0016¢\u0006\u0004\b>\u0010;J\u0011\u0010?\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b?\u0010\u0012J\u0011\u0010@\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b@\u0010\u0012J\u0015\u0010C\u001a\b\u0012\u0004\u0012\u00020B0AH\u0016¢\u0006\u0004\bC\u0010DJ\u001b\u0010E\u001a\u0004\u0018\u00010B2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\bE\u0010FJ'\u0010J\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010G\u001a\u00020B2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u001b\u0010L\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\u00072\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u0016\u0010R\u001a\b\u0012\u0004\u0012\u00020)0AH\u0096\u0001¢\u0006\u0004\bR\u0010DJ\u001c\u0010S\u001a\u0004\u0018\u00010)2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0001¢\u0006\u0004\bS\u0010TJ\u001c\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0A0UH\u0096\u0001¢\u0006\u0004\bV\u0010WJ\"\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0U2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0001¢\u0006\u0004\bX\u0010YJ&\u0010[\u001a\u00020\u001b2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020)0A2\u0006\u0010\u0019\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b[\u0010\\J \u0010]\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020)2\u0006\u0010\u0019\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b]\u0010^J\u001a\u0010_\u001a\u00020\u001b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0001¢\u0006\u0004\b_\u00109J\u0018\u0010b\u001a\u00020\u00072\u0006\u0010a\u001a\u00020`H\u0096\u0001¢\u0006\u0004\bb\u0010cJ\u0018\u0010d\u001a\u00020\u00072\u0006\u0010a\u001a\u00020`H\u0096\u0001¢\u0006\u0004\bd\u0010cJ\u0018\u0010f\u001a\u00020\u00072\u0006\u0010a\u001a\u00020eH\u0096\u0001¢\u0006\u0004\bf\u0010gJ\u0018\u0010h\u001a\u00020\u00072\u0006\u0010a\u001a\u00020eH\u0096\u0001¢\u0006\u0004\bh\u0010gJ\u0018\u0010j\u001a\u00020\u00072\u0006\u0010a\u001a\u00020iH\u0096\u0001¢\u0006\u0004\bj\u0010kJ\u0018\u0010l\u001a\u00020\u00072\u0006\u0010a\u001a\u00020iH\u0096\u0001¢\u0006\u0004\bl\u0010kJ\u0018\u0010n\u001a\u00020\u00072\u0006\u0010a\u001a\u00020mH\u0096\u0001¢\u0006\u0004\bn\u0010oJ\u001a\u0010q\u001a\u00020p2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0001¢\u0006\u0004\bq\u0010rJ\u0010\u0010s\u001a\u00020pH\u0096\u0001¢\u0006\u0004\bs\u0010tJ\u001a\u0010u\u001a\u00020\u001b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0001¢\u0006\u0004\bu\u00109J\u0010\u0010v\u001a\u00020\u001bH\u0096\u0001¢\u0006\u0004\bv\u0010;J\u001a\u0010x\u001a\u0004\u0018\u00010\r2\u0006\u0010w\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\bx\u0010MR\u0011\u0010|\u001a\u00020y8F¢\u0006\u0006\u001a\u0004\bz\u0010{¨\u0006~"}, d2 = {"Lcom/heytap/health/devicemanager/client/impl/DMManagerImpl;", "Lcom/oplus/aiunit/vision/ip4;", "Lcom/oplus/aiunit/vision/jn4;", "<init>", "()V", "Lcom/heytap/health/devicemanager/client/params/ConnectParams;", "dmParams", "", "connectDeviceByMac", "(Lcom/heytap/health/devicemanager/client/params/ConnectParams;)V", "Lcom/heytap/health/devicemanager/client/params/DMPairParams;", "connectDeviceByPair", "(Lcom/heytap/health/devicemanager/client/params/DMPairParams;)V", "", IDeviceEvent.FLAG_MAC, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;)V", "r", "()Ljava/lang/String;", "disconnectDeviceByMac", "d", "bleMac", "model", "x", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "reason", "w", "", "intercept", "setInterceptDevice", "(Ljava/lang/String;ZLjava/lang/String;)V", "b", "autoCreate", "k", "(Ljava/lang/String;Z)V", XmlReader.VALUE_DISABLE, "disableTryConnect", "(ZLjava/lang/String;)Z", "setCurrActiveMac", "(Ljava/lang/String;Ljava/lang/String;)V", "getCurrActiveMac", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "Lcom/oplus/aiunit/vision/tq5;", "deviceRole", "f", "(Lcom/oplus/aiunit/vision/tq5;)Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/tq5;)Ljava/lang/String;", "", ServiceNodeBundleKeys.CONNECT_STATE, "updateDeviceConnectState", "(Ljava/lang/String;ILjava/lang/String;)V", "y", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "isConnected", "(Ljava/lang/String;)Z", "isCurrentConnected", "()Z", "isMainModule", "isStubModule", "isOafEnabled", "getActiveNodeId", "getCurrentConnectId", "", "Lcom/oplus/wearable/linkservice/sdk/Node;", "getConnectedNodes", "()Ljava/util/List;", "getNodeByMac", "(Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "Lcom/oplus/aiunit/vision/mvc;", "status", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "getWearOSNodeIdByMac", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/mo4;", "result", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/mo4;)V", "getBoundDeviceInfos", "getBoundDeviceInfoByMac", "(Ljava/lang/String;)Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "Lcom/oplus/aiunit/vision/pp0;", "g", "()Lcom/oplus/aiunit/vision/pp0;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/pp0;", "deviceInfos", "updateDeviceInfos", "(Ljava/util/List;Ljava/lang/String;)Z", "v", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;Ljava/lang/String;)V", "deleteDeviceByMac", "Lcom/oplus/aiunit/vision/tx5;", "listener", "e", "(Lcom/oplus/aiunit/vision/tx5;)V", "t", "Lcom/oplus/aiunit/vision/vr5;", "q", "(Lcom/oplus/aiunit/vision/vr5;)V", "B", "Lcom/oplus/aiunit/vision/vq5;", "o", "(Lcom/oplus/aiunit/vision/vq5;)V", "n", "Lcom/oplus/aiunit/vision/my5;", "j", "(Lcom/oplus/aiunit/vision/my5;)V", "Lcom/oplus/aiunit/vision/tq5$c;", "c", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/tq5$c;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/oplus/aiunit/vision/tq5$c;", "u", "isSupportDynamicRegisterAgent", "deviceId", "z", "Lcom/oplus/aiunit/vision/z82;", "C", "()Lcom/oplus/aiunit/vision/z82;", "manager", "IResultWrapper", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DMManagerImpl implements ip4, jn4 {
    public final /* synthetic */ in4 a = new in4();

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/devicemanager/client/impl/DMManagerImpl$IResultWrapper;", "Lcom/heytap/health/connect/rawapi/IResult$Stub;", "Lcom/oplus/aiunit/vision/mo4;", "result", "<init>", "(Lcom/heytap/health/devicemanager/client/impl/DMManagerImpl;Lcom/oplus/aiunit/vision/mo4;)V", "", "success", "", "reason", "Landroid/os/Bundle;", "inExtra", "", "onResult", "(ZLjava/lang/String;Landroid/os/Bundle;)V", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lcom/oplus/aiunit/vision/mo4;", "getResult", "()Lcom/oplus/aiunit/vision/mo4;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class IResultWrapper extends IResult.Stub {

        @NotNull
        private final mo4 result;
        final /* synthetic */ DMManagerImpl this$0;

        public IResultWrapper(@NotNull DMManagerImpl dMManagerImpl, mo4 result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.this$0 = dMManagerImpl;
            this.result = result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(IResultWrapper.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.devicemanager.client.impl.DMManagerImpl.IResultWrapper");
            return Intrinsics.areEqual(this.result, ((IResultWrapper) other).result);
        }

        @NotNull
        public final mo4 getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        @Override // com.heytap.health.connect.rawapi.IResult
        public void onResult(boolean success, @NotNull String reason, @Nullable Bundle inExtra) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.result.onResult(success, reason, inExtra);
        }
    }

    @Override // com.oplus.aiunit.vision.ip4
    public void A(@Nullable String mac) {
        C().v1(mac);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public void B(@NotNull vr5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.B(listener);
    }

    @NotNull
    public final z82 C() {
        return iz5.a.a();
    }

    @Override // com.oplus.aiunit.vision.ip4
    public void a(@NotNull String reason, @NotNull Node node, @NotNull mvc status) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(status, "status");
        yc9.NodeApi.a(reason, node, status);
    }

    @Override // com.oplus.aiunit.vision.ip4
    public void b(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        k(reason, false);
    }

    @Override // com.oplus.aiunit.vision.jn4
    @NotNull
    public tq5.c c(@Nullable String mac) {
        return this.a.c(mac);
    }

    @Override // com.oplus.aiunit.vision.ip4
    public void connectDeviceByMac(@NotNull ConnectParams dmParams) {
        Intrinsics.checkNotNullParameter(dmParams, "dmParams");
        C().Y0(dmParams);
    }

    @Override // com.oplus.aiunit.vision.ip4
    public void connectDeviceByPair(@NotNull DMPairParams dmParams) {
        Intrinsics.checkNotNullParameter(dmParams, "dmParams");
        C().a1(dmParams);
    }

    @Override // com.oplus.aiunit.vision.ip4
    public void d(@NotNull DMPairParams dmParams) {
        Intrinsics.checkNotNullParameter(dmParams, "dmParams");
        C().e1(dmParams, false);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public boolean deleteDeviceByMac(@Nullable String mac) {
        return this.a.deleteDeviceByMac(mac);
    }

    @Override // com.oplus.aiunit.vision.ip4
    public boolean disableTryConnect(boolean disable, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return C().c1(disable, reason);
    }

    @Override // com.oplus.aiunit.vision.ip4
    public void disconnectDeviceByMac(@NotNull DMPairParams dmParams) {
        Intrinsics.checkNotNullParameter(dmParams, "dmParams");
        C().e1(dmParams, true);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public void e(@NotNull tx5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.e(listener);
    }

    @Override // com.oplus.aiunit.vision.ip4
    @Nullable
    public UserDeviceInfo f(@NotNull tq5 deviceRole) {
        Intrinsics.checkNotNullParameter(deviceRole, "deviceRole");
        return C().h1(deviceRole);
    }

    @Override // com.oplus.aiunit.vision.jn4
    @NotNull
    public pp0<List<UserDeviceInfo>> g() {
        return this.a.g();
    }

    @Override // com.oplus.aiunit.vision.ip4
    @Nullable
    public String getActiveNodeId() {
        return yc9.NodeApi.getActiveNodeId();
    }

    @Override // com.oplus.aiunit.vision.jn4
    @Nullable
    public UserDeviceInfo getBoundDeviceInfoByMac(@Nullable String mac) {
        return this.a.getBoundDeviceInfoByMac(mac);
    }

    @Override // com.oplus.aiunit.vision.jn4
    @NotNull
    public List<UserDeviceInfo> getBoundDeviceInfos() {
        return this.a.getBoundDeviceInfos();
    }

    @Override // com.oplus.aiunit.vision.ip4
    @NotNull
    public List<Node> getConnectedNodes() {
        return yc9.NodeApi.getConnectedNodes();
    }

    @Override // com.oplus.aiunit.vision.ip4
    @NotNull
    public String getCurrActiveMac() {
        return C().i1();
    }

    @Override // com.oplus.aiunit.vision.ip4
    @Nullable
    public String getCurrentConnectId() {
        return yc9.NodeApi.getCurrentConnectId();
    }

    @Override // com.oplus.aiunit.vision.ip4
    @Nullable
    public Node getNodeByMac(@Nullable String mac) {
        return yc9.NodeApi.getNodeByMac(mac);
    }

    @Override // com.oplus.aiunit.vision.ip4
    @Nullable
    public String getWearOSNodeIdByMac(@Nullable String mac) {
        return yc9.NodeApi.getWearOSNodeIdByMac(mac);
    }

    @Override // com.oplus.aiunit.vision.ip4
    @Nullable
    public UserDeviceInfo h() {
        return C().g1();
    }

    @Override // com.oplus.aiunit.vision.ip4
    @NotNull
    public String i() {
        return C().m1();
    }

    @Override // com.oplus.aiunit.vision.ip4
    public boolean isConnected(@Nullable String mac) {
        return yc9.NodeApi.isConnected(mac);
    }

    @Override // com.oplus.aiunit.vision.ip4
    public boolean isCurrentConnected() {
        return yc9.NodeApi.isCurrentConnected();
    }

    @Override // com.oplus.aiunit.vision.ip4
    public boolean isMainModule() {
        return yc9.NodeApi.isMainModule();
    }

    @Override // com.oplus.aiunit.vision.ip4
    public boolean isOafEnabled() {
        return yc9.NodeApi.isOafEnabled();
    }

    @Override // com.oplus.aiunit.vision.ip4
    public boolean isStubModule() {
        return yc9.NodeApi.isStubModule();
    }

    @Override // com.oplus.aiunit.vision.jn4
    public boolean isSupportDynamicRegisterAgent() {
        return this.a.isSupportDynamicRegisterAgent();
    }

    @Override // com.oplus.aiunit.vision.jn4
    public void j(@NotNull my5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.j(listener);
    }

    @Override // com.oplus.aiunit.vision.ip4
    public void k(@NotNull String reason, boolean autoCreate) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C().z1(reason, autoCreate);
    }

    @Override // com.oplus.aiunit.vision.jn4
    @NotNull
    public pp0<UserDeviceInfo> l(@Nullable String mac) {
        return this.a.l(mac);
    }

    @Override // com.oplus.aiunit.vision.jn4
    @NotNull
    public tq5.c m() {
        return this.a.m();
    }

    @Override // com.oplus.aiunit.vision.jn4
    public void n(@NotNull vq5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.n(listener);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public void o(@NotNull vq5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.o(listener);
    }

    @Override // com.oplus.aiunit.vision.ip4
    @NotNull
    public String p(@NotNull tq5 deviceRole) {
        Intrinsics.checkNotNullParameter(deviceRole, "deviceRole");
        return C().j1(deviceRole);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public void q(@NotNull vr5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.q(listener);
    }

    @Override // com.oplus.aiunit.vision.ip4
    @NotNull
    public String r() {
        return C().l1();
    }

    @Override // com.oplus.aiunit.vision.ip4
    public void s(@NotNull mo4 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        yc9.NodeApi.getConnectedNodesOfWearOS(new IResultWrapper(this, result));
    }

    @Override // com.oplus.aiunit.vision.ip4
    public void setCurrActiveMac(@NotNull String mac, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C().t1(mac, reason);
    }

    @Override // com.oplus.aiunit.vision.ip4
    public void setInterceptDevice(@NotNull String mac, boolean intercept, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C().w1(mac, intercept, reason);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public void t(@NotNull tx5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.t(listener);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public boolean u(@Nullable String mac) {
        return this.a.u(mac);
    }

    @Override // com.oplus.aiunit.vision.ip4
    public void updateDeviceConnectState(@NotNull String mac, int connectState, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C().B1(mac, connectState, reason);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public boolean updateDeviceInfos(@NotNull List<? extends UserDeviceInfo> deviceInfos, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(deviceInfos, "deviceInfos");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return this.a.updateDeviceInfos(deviceInfos, reason);
    }

    @Override // com.oplus.aiunit.vision.jn4
    public void v(@NotNull UserDeviceInfo deviceInfos, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(deviceInfos, "deviceInfos");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.a.v(deviceInfos, reason);
    }

    @Override // com.oplus.aiunit.vision.ip4
    public void w(@Nullable String mac, @Nullable String model, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C().q1(mac, model, reason);
    }

    @Override // com.oplus.aiunit.vision.ip4
    public void x(@Nullable String mac, @Nullable String bleMac, @Nullable String model) {
        C().r1(mac, bleMac, model);
    }

    @Override // com.oplus.aiunit.vision.ip4
    public void y(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        C().y1(mac);
    }

    @Override // com.oplus.aiunit.vision.jn4
    @Nullable
    public String z(@NotNull String deviceId) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        return this.a.z(deviceId);
    }
}
