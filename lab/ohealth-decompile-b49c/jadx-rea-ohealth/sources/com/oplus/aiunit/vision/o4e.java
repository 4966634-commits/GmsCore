package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.protocol.fitness.FitnessProto$PacketDataRequest;
import com.heytap.health.protocol.fitness.FitnessProto$PacketIndexData;
import com.heytap.health.protocol.fitness.FitnessProto$TimeRangeRequest;
import com.heytap.health.protocol.fitness.FitnessProtoV2$PacketSummary;
import com.oplus.aiunit.vision.jjc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b!\u0010\u001dJ\u000f\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\fJ\u0017\u0010#\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b#\u0010\u001dJ\u0017\u0010$\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010\fJ\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b/\u0010\u001f\u001a\u0004\b0\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b3\u0010\u001f\u001a\u0004\b4\u0010\u000eR\u0014\u00106\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u001fR\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010\u001fR\u0018\u0010?\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010D¨\u0006F"}, d2 = {"Lcom/oplus/aiunit/vision/o4e;", "Lcom/oplus/aiunit/vision/oen;", "Lcom/oplus/aiunit/vision/wze;", "", CmcdConfiguration.KEY_SESSION_ID, "indexCid", "dataCid", "dataType", "<init>", "(IIII)V", "", "w", "()V", "R", "()I", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "data", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "c0", "U", UserInfo.SEX_OTHER, "Lcom/oplus/aiunit/vision/jjc$a;", "result", ExifInterface.LONGITUDE_WEST, "(Lcom/oplus/aiunit/vision/jjc$a;)V", "prePacketDataResult", "I", "(Lcom/oplus/aiunit/vision/xze;)V", "X", "L", "Y", "b0", "([B)V", "H", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_MESSAGE, "Lcom/heytap/health/protocol/fitness/FitnessProto$PacketIndexData;", "Z", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Lcom/heytap/health/protocol/fitness/FitnessProto$PacketIndexData;", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$PacketSummary;", "a0", "([B)Lcom/heytap/health/protocol/fitness/FitnessProtoV2$PacketSummary;", "n", "getSid", "o", TtmlNode.TAG_P, "q", "S", "r", "DEBUG_TIME_OUT", "Ljava/util/concurrent/atomic/AtomicInteger;", CmcdData.STREAMING_FORMAT_SS, "Ljava/util/concurrent/atomic/AtomicInteger;", "currentFetchIndex", "t", "errorPacket", "u", "Lcom/heytap/health/protocol/fitness/FitnessProto$PacketIndexData;", "packetIndexData", "v", "Ljava/lang/String;", "packetSessionId", "Lcom/oplus/aiunit/vision/p4e;", "Lcom/oplus/aiunit/vision/p4e;", "packetDataSaveJob", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class o4e extends oen implements wze {

    /* renamed from: n, reason: from kotlin metadata */
    public final int sid;

    /* renamed from: o, reason: from kotlin metadata */
    public final int indexCid;

    /* renamed from: p, reason: from kotlin metadata */
    public final int dataCid;

    /* renamed from: q, reason: from kotlin metadata */
    public final int dataType;

    /* renamed from: r, reason: from kotlin metadata */
    public final int DEBUG_TIME_OUT = 15000;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public AtomicInteger currentFetchIndex = new AtomicInteger(0);

    /* renamed from: t, reason: from kotlin metadata */
    public volatile int errorPacket;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public volatile FitnessProto$PacketIndexData packetIndexData;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public String packetSessionId;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public volatile p4e packetDataSaveJob;

    public o4e(int i, int i2, int i3, int i4) {
        this.sid = i;
        this.indexCid = i2;
        this.dataCid = i3;
        this.dataType = i4;
    }

    public static final void J(final o4e o4eVar, final jjc.a aVar) {
        gy4.k.execute(new Runnable() { // from class: com.oplus.aiunit.vision.n4e
            @Override // java.lang.Runnable
            public final void run() {
                o4e.K(this.i, aVar);
            }
        });
    }

    public static final void K(o4e o4eVar, jjc.a aVar) {
        Intrinsics.checkNotNull(aVar);
        o4eVar.X(aVar);
    }

    public static final void M(final o4e o4eVar, final long j, final jjc.a aVar) {
        gy4.k.execute(new Runnable() { // from class: com.oplus.aiunit.vision.j4e
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                o4e.N(this.i, j, aVar);
            }
        });
    }

    public static final void N(o4e o4eVar, long j, jjc.a aVar) throws InterruptedException {
        f2b.o("Data-Sync", o4eVar.T() + " device data received cost = " + (System.currentTimeMillis() - j));
        Intrinsics.checkNotNull(aVar);
        o4eVar.Y(aVar);
    }

    public static final void P(final o4e o4eVar, final jjc.a result) {
        Intrinsics.checkNotNullParameter(result, "result");
        gy4.k.execute(new Runnable() { // from class: com.oplus.aiunit.vision.k4e
            @Override // java.lang.Runnable
            public final void run() {
                o4e.Q(this.i, result);
            }
        });
    }

    public static final void Q(o4e o4eVar, jjc.a aVar) {
        o4eVar.W(aVar);
    }

    public static final boolean V(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.I7();
    }

    public final synchronized void H() {
        if (this.packetDataSaveJob != null) {
            return;
        }
        this.packetDataSaveJob = new p4e(this, T());
    }

    public final void I(ProcessPacketDataResult prePacketDataResult) {
        if (this.packetIndexData == null) {
            return;
        }
        int iAddAndGet = this.currentFetchIndex.addAndGet(1);
        FitnessProto$PacketIndexData fitnessProto$PacketIndexData = this.packetIndexData;
        Intrinsics.checkNotNull(fitnessProto$PacketIndexData);
        if (iAddAndGet > fitnessProto$PacketIndexData.getPackTotal()) {
            return;
        }
        FitnessProto$PacketIndexData fitnessProto$PacketIndexData2 = this.packetIndexData;
        Intrinsics.checkNotNull(fitnessProto$PacketIndexData2);
        int startTimestamp = fitnessProto$PacketIndexData2.getStartTimestamp();
        if (prePacketDataResult != null && iAddAndGet > 1) {
            startTimestamp = prePacketDataResult.getNextPacketStartTime();
        }
        FitnessProto$PacketDataRequest.Builder builderNewBuilder = FitnessProto$PacketDataRequest.newBuilder();
        builderNewBuilder.setIndex(iAddAndGet);
        builderNewBuilder.setStartTimestamp(startTimestamp);
        if (!TextUtils.isEmpty(this.packetSessionId)) {
            builderNewBuilder.setSessionId(this.packetSessionId);
        }
        MessageEvent messageEvent = new MessageEvent(this.sid, this.dataCid, builderNewBuilder.build().toByteArray());
        f2b.o("Data-Sync", "Send request packet data, index=" + iAddAndGet + ", dataType=" + this.dataType);
        this.c.M(messageEvent, new jjc() { // from class: com.oplus.aiunit.vision.m4e
            @Override // com.oplus.aiunit.vision.jjc
            public final void e(jjc.a aVar) {
                o4e.J(this.i, aVar);
            }
        });
    }

    public final void L() {
        FitnessProto$TimeRangeRequest fitnessProto$TimeRangeRequestX = x(this.dataType);
        f2b.o("Data-Sync", T() + " Start new agreement packet data request, dataType=" + rck.a(this.dataType) + ", TimeRange=" + yfn.a(this.l * 1000) + "~" + yfn.a(this.m * 1000));
        MessageEvent messageEvent = new MessageEvent(this.sid, this.dataCid, fitnessProto$TimeRangeRequestX.toByteArray());
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String strT = T();
        StringBuilder sb = new StringBuilder();
        sb.append(strT);
        sb.append(" start to request data from device");
        f2b.o("Data-Sync", sb.toString());
        this.c.L(messageEvent, ml0.s() ? U() : this.DEBUG_TIME_OUT, new jjc() { // from class: com.oplus.aiunit.vision.i4e
            @Override // com.oplus.aiunit.vision.jjc
            public final void e(jjc.a aVar) {
                o4e.M(this.i, jCurrentTimeMillis, aVar);
            }
        });
    }

    public final void O() {
        FitnessProto$TimeRangeRequest fitnessProto$TimeRangeRequestX = x(this.dataType);
        f2b.o("Data-Sync", T() + " Start packet index request, dataType=" + rck.a(this.dataType) + ", TimeRange=" + yfn.a(this.l * 1000) + "~" + yfn.a(this.m * 1000));
        this.c.L(new MessageEvent(this.sid, this.indexCid, fitnessProto$TimeRangeRequestX.toByteArray()), ml0.s() ? U() : this.DEBUG_TIME_OUT, new jjc() { // from class: com.oplus.aiunit.vision.h4e
            @Override // com.oplus.aiunit.vision.jjc
            public final void e(jjc.a aVar) {
                o4e.P(this.i, aVar);
            }
        });
    }

    public final int R() {
        return this.currentFetchIndex.get();
    }

    /* renamed from: S, reason: from getter */
    public final int getDataType() {
        return this.dataType;
    }

    @NotNull
    public abstract String T();

    public final int U() {
        return (this.dataType == 23 && ((Boolean) ur5.d(this.e).a(new Function1() { // from class: com.oplus.aiunit.vision.l4e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(o4e.V((uv5) obj));
            }
        })).booleanValue()) ? 60000 : 30000;
    }

    public final void W(jjc.a result) {
        if (!result.e()) {
            f2b.g("Data-Sync", T() + " Request packet index fail:" + result.a());
            q(result.f() ? 5 : 2);
            return;
        }
        MessageEvent messageEventD = result.d();
        Intrinsics.checkNotNullExpressionValue(messageEventD, "getRespMsg(...)");
        FitnessProto$PacketIndexData fitnessProto$PacketIndexDataZ = Z(messageEventD);
        if (fitnessProto$PacketIndexDataZ == null) {
            q(3);
            return;
        }
        this.packetSessionId = fitnessProto$PacketIndexDataZ.getSessionId();
        f2b.o("Data-Sync", T() + " Packet index resp, packTotal=" + fitnessProto$PacketIndexDataZ.getPackTotal() + " dayCount:" + fitnessProto$PacketIndexDataZ.getMaxDayCnt() + " startTime:" + yfn.a(fitnessProto$PacketIndexDataZ.getStartTimestamp() * 1000));
        if (fitnessProto$PacketIndexDataZ.getPackTotal() <= 0) {
            q(1);
            return;
        }
        this.packetIndexData = fitnessProto$PacketIndexDataZ;
        this.currentFetchIndex.set(0);
        I(null);
    }

    public final void X(jjc.a result) {
        ProcessPacketDataResult processPacketDataResultE;
        if (!result.e()) {
            this.errorPacket++;
            f2b.g("Data-Sync", T() + " On receive packet data error=" + result.a() + ", index=" + this.currentFetchIndex);
        }
        try {
            byte[] data = result.d().getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            processPacketDataResultE = e(data);
        } catch (Exception e) {
            f2b.o("Data-Sync", "processPacketData error " + e.getMessage());
            q(3);
            processPacketDataResultE = null;
        }
        if (processPacketDataResultE == null) {
            q(3);
            f2b.o("Data-Sync", T() + " processPacketResult is null");
            return;
        }
        if (this.errorPacket > 0) {
            q(processPacketDataResultE.getProcessCode());
            return;
        }
        int i = this.currentFetchIndex.get();
        FitnessProto$PacketIndexData fitnessProto$PacketIndexData = this.packetIndexData;
        Intrinsics.checkNotNull(fitnessProto$PacketIndexData);
        if (i < fitnessProto$PacketIndexData.getPackTotal()) {
            I(processPacketDataResultE);
            return;
        }
        this.packetIndexData = null;
        this.currentFetchIndex.set(0);
        q(this.errorPacket != 0 ? 3 : 1);
    }

    public final void Y(jjc.a result) throws InterruptedException {
        if (result.e()) {
            if (result.d().getData() == null) {
                q(1);
                return;
            }
            H();
            byte[] data = result.d().getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            b0(data);
            return;
        }
        f2b.g("Data-Sync", T() + " Request packet index fail:" + result.a());
        p4e p4eVar = this.packetDataSaveJob;
        if (p4eVar != null) {
            p4eVar.j();
        }
        q(result.f() ? 5 : 2);
    }

    public final FitnessProto$PacketIndexData Z(MessageEvent msg) {
        try {
            return FitnessProto$PacketIndexData.parseFrom(msg.getData());
        } catch (InvalidProtocolBufferException e) {
            f2b.g("Data-Sync", "parseIndexData: ex " + e.getMessage());
            return null;
        }
    }

    public final FitnessProtoV2$PacketSummary a0(byte[] data) {
        try {
            return FitnessProtoV2$PacketSummary.parseFrom(data);
        } catch (InvalidProtocolBufferException e) {
            f2b.g("Data-Sync", "parseIndexData: ex " + e.getMessage());
            return null;
        }
    }

    public final void b0(byte[] data) throws InterruptedException {
        FitnessProtoV2$PacketSummary fitnessProtoV2$PacketSummaryA0 = a0(data);
        if (fitnessProtoV2$PacketSummaryA0 == null) {
            f2b.o("Data-Sync", T() + " processHasMorePacketData is null");
            p4e p4eVar = this.packetDataSaveJob;
            if (p4eVar != null) {
                p4eVar.j();
            }
            q(3);
            return;
        }
        f2b.o("Data-Sync", T() + " Packet data resp, hasMore=" + fitnessProtoV2$PacketSummaryA0.getHasMore() + " data startTime = " + yfn.a(fitnessProtoV2$PacketSummaryA0.getStartTime() * 1000) + " endTime = " + yfn.a(fitnessProtoV2$PacketSummaryA0.getEndTime() * 1000));
        p4e p4eVar2 = this.packetDataSaveJob;
        if (p4eVar2 != null) {
            p4eVar2.f(data);
        }
        p4e p4eVar3 = this.packetDataSaveJob;
        Boolean boolValueOf = p4eVar3 != null ? Boolean.valueOf(p4eVar3.g()) : null;
        if (!fitnessProtoV2$PacketSummaryA0.getHasMore() || Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            p4e p4eVar4 = this.packetDataSaveJob;
            Integer numValueOf = p4eVar4 != null ? Integer.valueOf(p4eVar4.j()) : null;
            q(numValueOf != null ? numValueOf.intValue() : 1);
        } else {
            this.l = fitnessProtoV2$PacketSummaryA0.getEndTime();
            this.m = (int) (System.currentTimeMillis() / 1000);
            L();
        }
    }

    public final void c0() {
        this.d = true;
        this.packetIndexData = null;
        this.errorPacket = 0;
        this.currentFetchIndex.set(0);
    }

    @NotNull
    public abstract ProcessPacketDataResult e(@NotNull byte[] data);

    @Override // com.oplus.aiunit.vision.gy4
    public synchronized void w() {
        try {
            if (this.d) {
                return;
            }
            c0();
            this.d = true;
            if (!k()) {
                q(2);
            } else if (!this.j || this.dataType == 18) {
                O();
            } else {
                L();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
