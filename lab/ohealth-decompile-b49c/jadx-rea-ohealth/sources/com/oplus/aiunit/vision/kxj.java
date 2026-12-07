package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.protobuf.ByteString;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.health.protocol.fitness.FitnessProto$Spo2V2Data;
import com.heytap.health.protocol.fitness.FitnessProtoV2$Spo2DataV2;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.fwj;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/kxj;", "Lcom/oplus/aiunit/vision/o4e;", "", CmcdConfiguration.KEY_SESSION_ID, "indexCid", "dataCid", "dataType", "<init>", "(IIII)V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "data", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "h0", "g0", "Lcom/heytap/health/protocol/fitness/FitnessProto$Spo2V2Data;", "prePacketData", "d0", "(Lcom/heytap/health/protocol/fitness/FitnessProto$Spo2V2Data;)I", "", "e0", "(Lcom/heytap/health/protocol/fitness/FitnessProto$Spo2V2Data;)V", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$Spo2DataV2;", "f0", "(Lcom/heytap/health/protocol/fitness/FitnessProtoV2$Spo2DataV2;)V", "x", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class kxj extends o4e {

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/kxj$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/kxj;", "b", "()Lcom/oplus/aiunit/vision/kxj;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.kxj$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final kxj a() {
            return new kxj(5, 84, 85, 4);
        }

        @NotNull
        public final kxj b() {
            return new kxj(5, 86, 87, 23);
        }

        public Companion() {
        }
    }

    public kxj(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "Spo2V2DataFetcher";
    }

    public final int d0(FitnessProto$Spo2V2Data prePacketData) {
        List<Integer> minuteOffsetList = prePacketData.getMinuteOffsetList();
        List<ByteString> typeSecondOffsetList = prePacketData.getTypeSecondOffsetList();
        if (minuteOffsetList.size() != typeSecondOffsetList.size() || minuteOffsetList.size() <= 0) {
            return 0;
        }
        return prePacketData.getStartTime() + (minuteOffsetList.get(minuteOffsetList.size() - 1).intValue() * 60) + ((typeSecondOffsetList.get(typeSecondOffsetList.size() - 1).toByteArray()[r0.length - 1] >> 2) & 63);
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return this.j ? g0(data) : h0(data);
    }

    public final void e0(FitnessProto$Spo2V2Data data) {
        if (ml0.n()) {
            StringBuilder sb = new StringBuilder();
            int startTime = data.getStartTime();
            List<Integer> minuteOffsetList = data.getMinuteOffsetList();
            List<ByteString> typeSecondOffsetList = data.getTypeSecondOffsetList();
            List<ByteString> spo2RdList = data.getSpo2RdList();
            if (minuteOffsetList.size() != typeSecondOffsetList.size() || typeSecondOffsetList.size() != spo2RdList.size()) {
                f2b.n("Spo2NewProtocol Data error");
                return;
            }
            if (minuteOffsetList.size() > 0) {
                int size = minuteOffsetList.size();
                int i = 0;
                while (i < size) {
                    Integer num = minuteOffsetList.get(i);
                    byte[] byteArray = typeSecondOffsetList.get(i).toByteArray();
                    byte[] byteArray2 = spo2RdList.get(i).toByteArray();
                    if (byteArray.length != byteArray2.length) {
                        f2b.o("Data-Sync", "Spo2NewProtocol Data error");
                        return;
                    }
                    int length = byteArray.length;
                    int i2 = 0;
                    while (i2 < length) {
                        int i3 = byteArray[i2] & 3;
                        int iIntValue = startTime + (num.intValue() * 60) + ((byteArray[i2] >> 2) & 63);
                        int i4 = (byteArray2[i2] >> 3) & 31;
                        if (i4 != 0) {
                            i4 += 69;
                        }
                        sb.append(" time");
                        sb.append(zzfjs.zzaO);
                        sb.append(yfn.a(iIntValue * 1000));
                        sb.append(" type");
                        sb.append(zzfjs.zzaO);
                        sb.append(i3);
                        sb.append(Consistents.CONTACT_DOS);
                        sb.append(DBAssessmentRecord.SPO2);
                        sb.append(zzfjs.zzaO);
                        sb.append(i4);
                        i2++;
                        minuteOffsetList = minuteOffsetList;
                        startTime = startTime;
                        typeSecondOffsetList = typeSecondOffsetList;
                        spo2RdList = spo2RdList;
                    }
                    int i5 = startTime;
                    List<Integer> list = minuteOffsetList;
                    f2b.o("Data-Sync", "SPO2 minute data startTime=" + yfn.a((i5 + (num.intValue() * 60)) * 1000) + " size=" + byteArray2.length + ", values=" + ((Object) sb));
                    sb.delete(0, sb.length());
                    i++;
                    minuteOffsetList = list;
                    startTime = i5;
                    typeSecondOffsetList = typeSecondOffsetList;
                    spo2RdList = spo2RdList;
                }
            }
        }
    }

    public final void f0(FitnessProtoV2$Spo2DataV2 data) {
        if (ml0.n()) {
            f2b.o("Data-Sync", " data size = " + data.getDataList().size());
            StringBuilder sb = new StringBuilder();
            int startTime = data.getStartTime();
            int size = data.getDataList().size();
            if (size > 0) {
                int i = 0;
                while (i < size) {
                    int minuteOffset = data.getDataList().get(i).getMinuteOffset();
                    byte[] byteArray = data.getDataList().get(i).getTypeSecondOffset().toByteArray();
                    byte[] byteArray2 = data.getDataList().get(i).getSpo2Rd().toByteArray();
                    if (byteArray.length != byteArray2.length) {
                        f2b.o("Data-Sync", "Spo2NewProtocol Data error");
                        return;
                    }
                    int length = byteArray.length;
                    int i2 = 0;
                    while (i2 < length) {
                        byte b = byteArray[i2];
                        int i3 = b & 3;
                        int i4 = (minuteOffset * 60) + startTime + ((b >> 2) & 63);
                        int i5 = (byteArray2[i2] >> 3) & 31;
                        if (i5 != 0) {
                            i5 += 69;
                        }
                        sb.append(" time");
                        sb.append(zzfjs.zzaO);
                        sb.append(yfn.a(i4 * 1000));
                        sb.append(" type");
                        sb.append(zzfjs.zzaO);
                        sb.append(i3);
                        sb.append(Consistents.CONTACT_DOS);
                        sb.append(DBAssessmentRecord.SPO2);
                        sb.append(zzfjs.zzaO);
                        sb.append(i5);
                        i2++;
                        i = i;
                    }
                    int i6 = i;
                    f2b.o("Data-Sync", "SPO2 minute data startTime=" + yfn.a(((minuteOffset * 60) + startTime) * 1000) + " size=" + byteArray2.length + ", values=" + ((Object) sb));
                    sb.delete(0, sb.length());
                    i = i6 + 1;
                }
            }
        }
    }

    public final ProcessPacketDataResult g0(byte[] data) {
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            FitnessProtoV2$Spo2DataV2 from = FitnessProtoV2$Spo2DataV2.parseFrom(data);
            if (from == null) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f0(from);
            if (from.getDataList().isEmpty()) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            fwj.Companion aVar = fwj.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.q(from, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int endTime = from.getEndTime();
            if (endTime > 0) {
                r(getDataType(), endTime);
                v(from.getStartTime());
                u(endTime);
                t(true);
            }
            processPacketDataResult.d(1);
            processPacketDataResult.c(endTime);
            return processPacketDataResult;
        } catch (Exception unused) {
            f2b.g("Data-Sync", T() + " errorPacketData=" + o1e.b(data));
            processPacketDataResult.d(3);
            return processPacketDataResult;
        }
    }

    public final ProcessPacketDataResult h0(byte[] data) {
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            FitnessProto$Spo2V2Data from = FitnessProto$Spo2V2Data.parseFrom(data);
            if (from == null) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            e0(from);
            fwj.Companion aVar = fwj.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.p(from, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iD0 = d0(from);
            if (iD0 > 0) {
                r(getDataType(), iD0);
                v(from.getStartTime());
                u(iD0);
                this.l = iD0;
                t(true);
            }
            processPacketDataResult.d(1);
            processPacketDataResult.c(iD0);
            return processPacketDataResult;
        } catch (Exception unused) {
            f2b.g("Data-Sync", T() + " errorPacketData=" + o1e.b(data));
            processPacketDataResult.d(3);
            return processPacketDataResult;
        }
    }
}
