package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.google.protobuf.ByteString;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.protocol.fitness.FitnessProto$SleepData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SleepDataItemV2;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SleepDataV2;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.s4e;
import com.oplus.aiunit.vision.zxi;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001c\u001a\u00020\u001b2\b\u0010\b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/rxi;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "data", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "u0", "t0", "Lcom/heytap/health/protocol/fitness/FitnessProto$SleepData;", "deviceUniqueId", "", "k0", "(Lcom/heytap/health/protocol/fitness/FitnessProto$SleepData;Ljava/lang/String;)Z", "deviceMac", "n0", "(Ljava/lang/String;)Z", "", "i0", "(Lcom/heytap/health/protocol/fitness/FitnessProto$SleepData;)I", "j0", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SleepDataV2;", "", "q0", "(Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SleepDataV2;)V", "p0", "(Lcom/heytap/health/protocol/fitness/FitnessProto$SleepData;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class rxi extends o4e {
    public rxi() {
        super(5, 13, 14, 3);
    }

    public static final boolean l0(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.J7();
    }

    public static final boolean m0(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.M();
    }

    public static final boolean o0(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.P7();
    }

    public static final String r0(List list, int i) {
        return ((FitnessProtoV2$SleepDataItemV2) list.get(i)).getState() + Consistents.CONTACT_DOS;
    }

    public static final String s0(ByteString byteString, int i) {
        return ((int) byteString.byteAt(i)) + Consistents.CONTACT_DOS;
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "SleepDataFetcher";
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return this.j ? t0(data) : u0(data);
    }

    public final int i0(FitnessProto$SleepData data) {
        int startTime = data.getStartTime();
        return (data.getState() == null || data.getState().size() <= 0) ? startTime : startTime + ((data.getState().size() - 1) * 60) + 1;
    }

    public final int j0(FitnessProto$SleepData data) {
        int startTime = data.getStartTime();
        if (data.getState() != null && data.getState().size() != 0) {
            ByteString state = data.getState();
            for (int size = state.size() - 1; size >= 0; size--) {
                int iByteAt = state.byteAt(size) & 7;
                if (iByteAt == 1 || iByteAt == 2 || iByteAt == 3 || iByteAt == 4) {
                    return startTime + (size * 60) + 1;
                }
            }
        }
        return 0;
    }

    public final boolean k0(FitnessProto$SleepData data, String deviceUniqueId) {
        boolean zBooleanValue = ((Boolean) ur5.d(deviceUniqueId).a(new Function1() { // from class: com.oplus.aiunit.vision.oxi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(rxi.l0((uv5) obj));
            }
        })).booleanValue();
        boolean zE = zxi.INSTANCE.e(deviceUniqueId);
        boolean zBooleanValue2 = ((Boolean) ur5.d(deviceUniqueId).a(new Function1() { // from class: com.oplus.aiunit.vision.pxi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(rxi.m0((uv5) obj));
            }
        })).booleanValue();
        ByteString state = data.getState();
        int size = state.size();
        for (int i = 0; i < size; i++) {
            if (zxi.INSTANCE.d(state.byteAt(i), zBooleanValue, zBooleanValue2, zE) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean n0(String deviceMac) {
        String strC = w56.c(deviceMac);
        if (TextUtils.isEmpty(strC)) {
            return false;
        }
        return ((Boolean) ur5.e(strC).a(new Function1() { // from class: com.oplus.aiunit.vision.nxi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(rxi.o0((DeviceModel) obj));
            }
        })).booleanValue();
    }

    public final void p0(FitnessProto$SleepData data) {
        if (ml0.n()) {
            final ByteString state = data.getState();
            f2b.o("Data-Sync", "Sleep data startTime=" + yfn.a(data.getStartTime() * 1000) + ", totalCount=" + state.size());
            s4e.a("Data-Sync", "Sleep", state.size(), 60, new s4e.a() { // from class: com.oplus.aiunit.vision.mxi
                @Override // com.oplus.aiunit.vision.s4e.a
                public final String a(int i) {
                    return rxi.s0(state, i);
                }
            });
        }
    }

    public final void q0(FitnessProtoV2$SleepDataV2 data) {
        if (!ml0.n() || data == null) {
            return;
        }
        final List<FitnessProtoV2$SleepDataItemV2> dataList = data.getDataList();
        f2b.o("Data-Sync", "Sleep data startTime=" + yfn.a(data.getStartTime() * 1000) + ", totalCount=" + dataList.size());
        s4e.a("Data-Sync", "Sleep", dataList.size(), 60, new s4e.a() { // from class: com.oplus.aiunit.vision.qxi
            @Override // com.oplus.aiunit.vision.s4e.a
            public final String a(int i) {
                return rxi.r0(dataList, i);
            }
        });
    }

    public final ProcessPacketDataResult t0(byte[] data) {
        FitnessProtoV2$SleepDataV2 from;
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            from = FitnessProtoV2$SleepDataV2.parseFrom(data);
        } catch (Exception unused) {
            f2b.g("Data-Sync", T() + " errorPacketData=" + o1e.b(data));
            from = null;
        }
        if (from != null) {
            f2b.o("Data-Sync", "On SleepData packet, startTime= " + yfn.a(from.getStartTime() * 1000) + "  hasMore = " + from.getHasMore());
            q0(from);
            if (from.getDataList().isEmpty()) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            zxi.Companion aVar = zxi.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (aVar.i(from, deviceMac)) {
                int endTime = from.getEndTime();
                f2b.o("Data-Sync", " lastSleepItemTime = " + endTime);
                if (endTime > 0) {
                    r(getDataType(), endTime);
                    v(from.getStartTime());
                    u(endTime);
                    t(true);
                }
                processPacketDataResult.d(1);
                processPacketDataResult.c(endTime);
            } else {
                processPacketDataResult.d(4);
            }
        } else {
            processPacketDataResult.d(1);
        }
        return processPacketDataResult;
    }

    public final ProcessPacketDataResult u0(byte[] data) {
        FitnessProto$SleepData from;
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            from = FitnessProto$SleepData.parseFrom(data);
        } catch (Exception unused) {
            f2b.g("Data-Sync", T() + " errorPacketData=" + o1e.b(data));
            from = null;
        }
        if (from != null) {
            p0(from);
            zxi.Companion aVar = zxi.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (aVar.f(from, deviceMac)) {
                String deviceMac2 = this.e;
                Intrinsics.checkNotNullExpressionValue(deviceMac2, "deviceMac");
                int iJ0 = n0(deviceMac2) ? j0(from) : i0(from);
                f2b.o("Data-Sync", " lastSleepItemTime = " + iJ0);
                if (iJ0 > 0) {
                    r(getDataType(), iJ0);
                    v(from.getStartTime());
                    u(iJ0 - 1);
                    String deviceMac3 = this.e;
                    Intrinsics.checkNotNullExpressionValue(deviceMac3, "deviceMac");
                    t(k0(from, deviceMac3));
                }
                processPacketDataResult.d(1);
                processPacketDataResult.c(iJ0);
            } else {
                processPacketDataResult.d(4);
            }
        } else {
            processPacketDataResult.d(1);
        }
        return processPacketDataResult;
    }
}
