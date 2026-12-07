package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.protobuf.ByteString;
import com.heytap.databaseengine.model.HealthOriginData;
import com.heytap.databaseengine.model.Spo2Warning;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.health.protocol.fitness.FitnessProto$SPO2NormalData;
import com.heytap.health.protocol.fitness.FitnessProto$SPO2SleepData;
import com.heytap.health.protocol.fitness.FitnessProto$Spo2Content;
import com.heytap.health.protocol.fitness.FitnessProto$Spo2Data;
import com.heytap.health.protocol.fitness.FitnessProto$Spo2V2Data;
import com.heytap.health.protocol.fitness.FitnessProtoV2$Spo2DataV2;
import com.heytap.health.protocol.fitness.FitnessProtoV2$Spo2ItemDataV2;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.c05;
import com.oplus.aiunit.vision.fwj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/fwj;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class fwj {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010 \u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J%\u0010$\u001a\u00020\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0014J\u001d\u0010%\u001a\u00020\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00190\u0011H\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0011H\u0002¢\u0006\u0004\b'\u0010(J1\u0010+\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001c2\b\u0010*\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010,J%\u0010-\u001a\u00020\u00152\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u0015H\u0002¢\u0006\u0004\b0\u00101J/\u00103\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u000e\u0010#\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u00104J%\u00105\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010#\u001a\b\u0012\u0004\u0012\u0002020\u0011H\u0002¢\u0006\u0004\b5\u00106J/\u00107\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u0010!J/\u0010:\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u00109\u001a\u0002082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u000208H\u0002¢\u0006\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lcom/oplus/aiunit/vision/fwj$a;", "", "<init>", "()V", "Lcom/heytap/health/protocol/fitness/FitnessProto$Spo2V2Data;", "data", "", "deviceUniqueId", "", TtmlNode.TAG_P, "(Lcom/heytap/health/protocol/fitness/FitnessProto$Spo2V2Data;Ljava/lang/String;)Z", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$Spo2DataV2;", "q", "(Lcom/heytap/health/protocol/fitness/FitnessProtoV2$Spo2DataV2;Ljava/lang/String;)Z", "Lcom/heytap/health/protocol/fitness/FitnessProto$Spo2Data;", "j", "(Lcom/heytap/health/protocol/fitness/FitnessProto$Spo2Data;Ljava/lang/String;)Z", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$Spo2Content;", "r", "(Ljava/util/List;Ljava/lang/String;)Z", "", "startTime", DBAssessmentRecord.SPO2, "spo2Type", "Lcom/heytap/databaseengine/model/SportHealthData;", "u", "(IILjava/lang/String;I)Lcom/heytap/databaseengine/model/SportHealthData;", "", "timestamp", "type", "Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturation;", "e", "(IJILjava/lang/String;)Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturation;", "Lcom/oplus/aiunit/vision/a8j;", "dataList", "t", "k", "(Ljava/util/List;)Z", "g", "(Ljava/util/List;)Ljava/lang/String;", "endTime", "jsonData", CmcdData.STREAMING_FORMAT_SS, "(JJLjava/lang/String;Ljava/lang/String;)Z", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;Ljava/lang/String;)I", "reliability", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(II)Z", "Lcom/heytap/health/protocol/fitness/FitnessProto$SPO2SleepData;", "o", "(ILjava/util/List;Ljava/lang/String;)Z", "f", "(ILjava/util/List;)Ljava/lang/String;", "c", "Lcom/heytap/health/protocol/fitness/FitnessProto$SPO2NormalData;", "normalData", CmcdData.OBJECT_TYPE_MANIFEST, "(ILcom/heytap/health/protocol/fitness/FitnessProto$SPO2NormalData;Ljava/lang/String;I)Z", "d", "(ILcom/heytap/health/protocol/fitness/FitnessProto$SPO2NormalData;)Ljava/lang/String;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.fwj$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final boolean l(uv5 applyInfo) {
            Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
            return applyInfo.F7();
        }

        public static final boolean n(uv5 applyInfo) {
            Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
            return applyInfo.F7() || applyInfo.J7();
        }

        public final BloodOxygenSaturation c(int spo2, long timestamp, int type, String deviceUniqueId) {
            BloodOxygenSaturation bloodOxygenSaturation = new BloodOxygenSaturation();
            bloodOxygenSaturation.setBloodOxygenSaturationType(type);
            bloodOxygenSaturation.setBloodOxygenSaturationValue(spo2);
            bloodOxygenSaturation.setDataCreatedTimestamp(timestamp);
            bloodOxygenSaturation.setDisplay(1);
            bloodOxygenSaturation.setSsoid(mz4.h());
            bloodOxygenSaturation.setDeviceUniqueId(deviceUniqueId);
            bloodOxygenSaturation.setSyncStatus(0);
            return bloodOxygenSaturation;
        }

        public final String d(int startTime, FitnessProto$SPO2NormalData data) {
            StringBuilder sb = new StringBuilder("3,value,reliability,timeOffset");
            if (data.getSecondOffsetCount() != data.getSpo2().size() || data.getSecondOffsetCount() != data.getReliability().size()) {
                return null;
            }
            int secondOffsetCount = data.getSecondOffsetCount();
            int i = -1;
            int i2 = 0;
            while (i2 < secondOffsetCount) {
                sb.append(Consistents.CONTACT_DOS);
                sb.append((int) data.getSpo2().byteAt(i2));
                sb.append(Consistents.CONTACT_DOS);
                sb.append((int) data.getReliability().byteAt(i2));
                sb.append(Consistents.CONTACT_DOS);
                int secondOffset = data.getSecondOffset(i2) + startTime;
                if (i == -1) {
                    sb.append(0);
                } else {
                    sb.append(Math.max(secondOffset - i, 0));
                }
                i2++;
                i = secondOffset;
            }
            return sb.toString();
        }

        public final BloodOxygenSaturation e(int spo2, long timestamp, int type, String deviceUniqueId) {
            BloodOxygenSaturation bloodOxygenSaturation = new BloodOxygenSaturation();
            if (type == 0) {
                bloodOxygenSaturation.setBloodOxygenSaturationType(1);
            } else if (type != 1) {
                bloodOxygenSaturation.setBloodOxygenSaturationType(10);
            } else {
                bloodOxygenSaturation.setBloodOxygenSaturationType(3);
            }
            bloodOxygenSaturation.setBloodOxygenSaturationValue(spo2);
            bloodOxygenSaturation.setDataCreatedTimestamp(timestamp);
            bloodOxygenSaturation.setDisplay(1);
            bloodOxygenSaturation.setSsoid(c05.INSTANCE.d());
            bloodOxygenSaturation.setDeviceUniqueId(deviceUniqueId);
            bloodOxygenSaturation.setSyncStatus(0);
            return bloodOxygenSaturation;
        }

        public final String f(int startTime, List<FitnessProto$SPO2SleepData> dataList) {
            StringBuilder sb = new StringBuilder("3,value,reliability,timeOffset");
            int i = -1;
            for (FitnessProto$SPO2SleepData fitnessProto$SPO2SleepData : dataList) {
                int size = fitnessProto$SPO2SleepData.getSpo2().size();
                int i2 = 0;
                while (i2 < size) {
                    sb.append(Consistents.CONTACT_DOS);
                    sb.append((int) fitnessProto$SPO2SleepData.getSpo2().byteAt(i2));
                    sb.append(Consistents.CONTACT_DOS);
                    sb.append((int) fitnessProto$SPO2SleepData.getReliability().byteAt(i2));
                    sb.append(Consistents.CONTACT_DOS);
                    int minuteOffset = (fitnessProto$SPO2SleepData.getMinuteOffset() * 60) + startTime + (fitnessProto$SPO2SleepData.getInterval() * i2);
                    if (i == -1) {
                        sb.append(0);
                    } else {
                        sb.append(Math.max(minuteOffset - i, 0));
                    }
                    i2++;
                    i = minuteOffset;
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final String g(List<? extends a8j> dataList) {
            StringBuilder sb = new StringBuilder("3,value,reliability,timeOffset");
            int i = -1;
            for (a8j a8jVar : dataList) {
                sb.append(Consistents.CONTACT_DOS);
                sb.append(a8jVar.c());
                sb.append(Consistents.CONTACT_DOS);
                sb.append(a8jVar.a());
                sb.append(Consistents.CONTACT_DOS);
                int iB = a8jVar.b();
                if (i == -1) {
                    sb.append(0);
                } else {
                    sb.append(Math.max(iB - i, 0));
                }
                i = iB;
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final int h(List<Integer> dataList, String deviceUniqueId) {
            double size;
            Collections.sort(dataList);
            double d = 0.9d;
            if (!y9k.a(deviceUniqueId).G1()) {
                return dataList.get((int) ((dataList.size() - 1) * 0.9d)).intValue();
            }
            ArrayList arrayList = new ArrayList();
            int size2 = dataList.size();
            for (int i = 0; i < size2; i++) {
                if (dataList.get(i).intValue() != 0) {
                    arrayList.add(dataList.get(i));
                }
            }
            if (arrayList.size() <= 0) {
                f2b.o("Data-Sync", "minute spo2 data is all 0");
                return 0;
            }
            CollectionsKt.sort(arrayList);
            if (y9k.a(deviceUniqueId).D5()) {
                size = arrayList.size() - 1;
                d = 0.95d;
            } else {
                size = arrayList.size() - 1;
            }
            return ((Number) arrayList.get((int) (size * d))).intValue();
        }

        public final boolean i(int spo2, int reliability) {
            if (spo2 >= 90) {
                return true;
            }
            int i = (reliability >> 4) & 15;
            if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5) {
                int i2 = reliability & 15;
                if (1 <= spo2 && spo2 < 85) {
                    return i2 >= 3;
                }
                if (spo2 >= 85 && i2 >= 2) {
                    return true;
                }
            }
            return false;
        }

        @JvmStatic
        public final boolean j(@NotNull FitnessProto$Spo2Data data, @NotNull String deviceUniqueId) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            FitnessProto$SPO2NormalData normalData = data.getNormalData();
            List<FitnessProto$SPO2SleepData> sleepDataList = data.getSleepDataList();
            boolean zO = (sleepDataList == null || sleepDataList.size() <= 0) ? false : o(data.getStartTime(), sleepDataList, deviceUniqueId);
            if (normalData != null && normalData.getSecondOffsetCount() > 0) {
                int i = 3;
                if (((Boolean) ur5.d(deviceUniqueId).a(new Function1() { // from class: com.oplus.aiunit.vision.dwj
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(fwj.Companion.l((uv5) obj));
                    }
                })).booleanValue()) {
                    i = data.getType() == 1 ? 3 : 0;
                }
                zO = m(data.getStartTime(), normalData, deviceUniqueId, i);
            }
            if (!zO) {
                f2b.o("Data-Sync", "Blood Oxygen, save fail, startTime=" + data.getStartTime());
            }
            return zO;
        }

        public final boolean k(List<? extends SportHealthData> dataList) {
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1014);
            dataInsertOption.setDatas(dataList);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            return u8mVar.a();
        }

        public final boolean m(int startTime, FitnessProto$SPO2NormalData normalData, String deviceUniqueId, int spo2Type) {
            boolean z;
            Companion companion;
            ArrayList arrayList;
            int i;
            int i2;
            boolean zS;
            if (normalData.getSpo2() == null || normalData.getSpo2().size() == 0) {
                return true;
            }
            ByteString spo2 = normalData.getSpo2();
            ByteString reliability = normalData.getReliability();
            List<Integer> secondOffsetList = normalData.getSecondOffsetList();
            int size = spo2.size();
            int size2 = secondOffsetList.size();
            int size3 = reliability.size();
            if (size != size2 || size != size3) {
                f2b.g("Data-Sync", "Blood oxygen data error, size not equal");
                return false;
            }
            ArrayList arrayList2 = new ArrayList();
            boolean zBooleanValue = ((Boolean) ur5.d(deviceUniqueId).a(new Function1() { // from class: com.oplus.aiunit.vision.ewj
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(fwj.Companion.n((uv5) obj));
                }
            })).booleanValue();
            String str = "get(...)";
            if (zBooleanValue) {
                z = true;
                companion = this;
                int iE = (int) (c05.INSTANCE.e(startTime) / 1000);
                int i3 = startTime > iE ? startTime - iE : 0;
                ArrayList arrayList3 = new ArrayList();
                int i4 = 0;
                int i5 = 0;
                while (i4 < size) {
                    byte bByteAt = spo2.byteAt(i4);
                    byte bByteAt2 = reliability.byteAt(i4);
                    int i6 = iE;
                    Integer num = secondOffsetList.get(i4);
                    Intrinsics.checkNotNullExpressionValue(num, "get(...)");
                    int iIntValue = (i3 + num.intValue()) / 60;
                    if (iIntValue != i5) {
                        if (arrayList3.size() > 0) {
                            i2 = iIntValue;
                            i = i4;
                            arrayList = arrayList3;
                            arrayList2.add(companion.c(companion.h(arrayList3, deviceUniqueId), (i6 + (i5 * 60)) * 1000, spo2Type, deviceUniqueId));
                        } else {
                            i2 = iIntValue;
                            arrayList = arrayList3;
                            i = i4;
                        }
                        arrayList.clear();
                        i5 = i2;
                    } else {
                        arrayList = arrayList3;
                        i = i4;
                    }
                    if (companion.i(bByteAt, bByteAt2)) {
                        arrayList3 = arrayList;
                        arrayList3.add(Integer.valueOf(bByteAt));
                    } else {
                        arrayList3 = arrayList;
                    }
                    i4 = i + 1;
                    iE = i6;
                }
                int i7 = iE;
                if (arrayList3.size() > 0) {
                    arrayList2.add(companion.c(companion.h(arrayList3, deviceUniqueId), (i7 + (i5 * 60)) * 1000, spo2Type, deviceUniqueId));
                }
            } else {
                int i8 = 0;
                while (i8 < size) {
                    Intrinsics.checkNotNullExpressionValue(secondOffsetList.get(i8), str);
                    arrayList2.add(c(spo2.byteAt(i8), (r1.intValue() + startTime) * 1000, spo2Type, deviceUniqueId));
                    i8++;
                    str = str;
                }
                z = true;
                companion = this;
            }
            if (arrayList2.size() <= 0) {
                return z;
            }
            boolean zK = companion.k(arrayList2);
            if (zBooleanValue) {
                zS = companion.s((startTime + normalData.getSecondOffset(0)) * 1000, (startTime + normalData.getSecondOffset(normalData.getSecondOffsetCount() - 1)) * 1000, d(startTime, normalData), deviceUniqueId);
            } else {
                zS = z;
            }
            if (zK && zS) {
                return z;
            }
            return false;
        }

        public final boolean o(int startTime, List<FitnessProto$SPO2SleepData> dataList, String deviceUniqueId) {
            List<FitnessProto$SPO2SleepData> list = dataList;
            if (list == null || list.isEmpty()) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator<FitnessProto$SPO2SleepData> it = dataList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                FitnessProto$SPO2SleepData next = it.next();
                int size = next.getSpo2().size();
                arrayList2.clear();
                for (int i = 0; i < size; i++) {
                    byte bByteAt = next.getSpo2().byteAt(i);
                    if (i(bByteAt, next.getReliability().byteAt(i))) {
                        arrayList2.add(Integer.valueOf(bByteAt));
                    }
                }
                if (arrayList2.size() > 0) {
                    int iH = h(arrayList2, deviceUniqueId);
                    long minuteOffset = (startTime + (next.getMinuteOffset() * 60)) * 1000;
                    if (iH >= 85 || arrayList2.size() >= 30) {
                        arrayList.add(c(iH, minuteOffset, 1, deviceUniqueId));
                    } else {
                        f2b.g("Data-Sync", "Drop one minute spo2 data, spo2<85 and size<30, statTime=" + ((next.getMinuteOffset() * 60) + startTime));
                    }
                } else {
                    f2b.g("Data-Sync", "Drop one minute spo2 data, effective size=0, statTime=" + ((next.getMinuteOffset() * 60) + startTime));
                }
            }
            boolean zK = arrayList.size() > 0 ? k(arrayList) : true;
            FitnessProto$SPO2SleepData fitnessProto$SPO2SleepData = dataList.get(dataList.size() - 1);
            return zK && s(((long) ((dataList.get(0).getMinuteOffset() * 60) + startTime)) * 1000, ((long) (((fitnessProto$SPO2SleepData.getMinuteOffset() * 60) + startTime) + (fitnessProto$SPO2SleepData.getInterval() * fitnessProto$SPO2SleepData.getSpo2().size()))) * 1000, f(startTime, dataList), deviceUniqueId);
        }

        public final boolean p(@NotNull FitnessProto$Spo2V2Data data, @NotNull String deviceUniqueId) {
            Companion companion = this;
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            int startTime = data.getStartTime();
            List<Integer> minuteOffsetList = data.getMinuteOffsetList();
            List<ByteString> typeSecondOffsetList = data.getTypeSecondOffsetList();
            List<ByteString> spo2RdList = data.getSpo2RdList();
            if (minuteOffsetList.size() != typeSecondOffsetList.size() || minuteOffsetList.size() != spo2RdList.size()) {
                f2b.n("error bloodOxygen data v2");
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            if (minuteOffsetList.size() > 0) {
                int size = minuteOffsetList.size();
                int i = 0;
                while (i < size) {
                    arrayList4.clear();
                    Integer num = minuteOffsetList.get(i);
                    byte[] byteArray = typeSecondOffsetList.get(i).toByteArray();
                    byte[] byteArray2 = spo2RdList.get(i).toByteArray();
                    int i2 = size;
                    int i3 = i;
                    if (byteArray.length == byteArray2.length) {
                        int length = byteArray.length;
                        int i4 = 0;
                        while (i4 < length) {
                            byte b = byteArray[i4];
                            int i5 = length;
                            int i6 = b & 3;
                            int i7 = (b >> 2) & 63;
                            byte b2 = byteArray2[i4];
                            int i8 = i4;
                            int i9 = b2 & 3;
                            int i10 = (b2 >> 3) & 31;
                            if (i10 != 0) {
                                i10 += 69;
                            }
                            Integer num2 = num;
                            int i11 = i10;
                            byte[] bArr = byteArray;
                            if (i6 == 0) {
                                a8j a8jVar = new a8j();
                                a8jVar.f(i11);
                                a8jVar.d(i9);
                                a8jVar.e((num2.intValue() * 60) + startTime + i7);
                                arrayList3.add(a8jVar);
                            }
                            if (i6 == 0) {
                                arrayList4.add(Integer.valueOf(i11));
                            } else {
                                SportHealthData sportHealthDataU = companion.u((num2.intValue() * 60) + startTime + i7, i11, deviceUniqueId, i6);
                                if (sportHealthDataU != null) {
                                    arrayList2.add(sportHealthDataU);
                                }
                            }
                            i4 = i8 + 1;
                            length = i5;
                            byteArray = bArr;
                            num = num2;
                        }
                        Integer num3 = num;
                        if (arrayList4.size() > 0) {
                            int iH = companion.h(arrayList4, deviceUniqueId);
                            long jIntValue = (startTime + (num3.intValue() * 60)) * 1000;
                            if (iH > 0) {
                                companion = this;
                                arrayList.add(companion.e(iH, jIntValue, 0, deviceUniqueId));
                            } else {
                                companion = this;
                                f2b.g("Data-Sync", "Drop one minute spo2 data is all 0, statTime=" + yfn.a(jIntValue));
                            }
                        }
                    }
                    i = i3 + 1;
                    size = i2;
                }
            }
            boolean zK = arrayList.size() > 0 ? companion.k(arrayList) : true;
            boolean zK2 = arrayList2.size() > 0 ? companion.k(arrayList2) : true;
            boolean zT = arrayList3.size() > 0 ? companion.t(arrayList3, deviceUniqueId) : true;
            f2b.o("Data-Sync", "Blood Oxygen V2, save, sleepO2result =" + zK + " normalO2result =" + zK2 + " sleepO2OriginDataResult =" + zT);
            return zK && zK2 && zT;
        }

        public final boolean q(@NotNull FitnessProtoV2$Spo2DataV2 data, @NotNull String deviceUniqueId) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            int startTime = data.getStartTime();
            List<FitnessProtoV2$Spo2ItemDataV2> dataList = data.getDataList();
            int size = data.getDataList().size();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            if (size > 0) {
                int size2 = dataList.size();
                for (int i = 0; i < size2; i++) {
                    arrayList4.clear();
                    int minuteOffset = dataList.get(i).getMinuteOffset();
                    byte[] byteArray = dataList.get(i).getTypeSecondOffset().toByteArray();
                    byte[] byteArray2 = dataList.get(i).getSpo2Rd().toByteArray();
                    if (byteArray.length == byteArray2.length) {
                        int length = byteArray.length;
                        int i2 = 0;
                        while (i2 < length) {
                            byte b = byteArray[i2];
                            int i3 = b & 3;
                            int i4 = (b >> 2) & 63;
                            byte b2 = byteArray2[i2];
                            byte[] bArr = byteArray;
                            int i5 = (b2 >> 1) & 3;
                            int i6 = (b2 >> 3) & 31;
                            if (i6 != 0) {
                                i6 += 69;
                            }
                            byte[] bArr2 = byteArray2;
                            int i7 = i6;
                            int i8 = length;
                            if (i3 == 0) {
                                a8j a8jVar = new a8j();
                                a8jVar.f(i7);
                                a8jVar.d(i5);
                                a8jVar.e((minuteOffset * 60) + startTime + i4);
                                arrayList3.add(a8jVar);
                            }
                            if (i3 == 0) {
                                arrayList4.add(Integer.valueOf(i7));
                            } else {
                                SportHealthData sportHealthDataU = fwj.INSTANCE.u((minuteOffset * 60) + startTime + i4, i7, deviceUniqueId, i3);
                                if (sportHealthDataU != null) {
                                    arrayList2.add(sportHealthDataU);
                                }
                            }
                            i2++;
                            byteArray = bArr;
                            length = i8;
                            byteArray2 = bArr2;
                        }
                        if (arrayList4.size() > 0) {
                            Companion companion = fwj.INSTANCE;
                            int iH = companion.h(arrayList4, deviceUniqueId);
                            long j = (startTime + (minuteOffset * 60)) * 1000;
                            if (iH > 0) {
                                arrayList.add(companion.e(iH, j, 0, deviceUniqueId));
                            } else {
                                f2b.g("Data-Sync", "Drop one minute spo2 data is all 0, statTime=" + yfn.a(j));
                            }
                        }
                    }
                }
            }
            boolean zK = arrayList.size() > 0 ? fwj.INSTANCE.k(arrayList) : true;
            boolean zK2 = arrayList2.size() > 0 ? fwj.INSTANCE.k(arrayList2) : true;
            boolean zT = arrayList3.size() > 0 ? fwj.INSTANCE.t(arrayList3, deviceUniqueId) : true;
            f2b.o("Data-Sync", "Blood Oxygen V2, save, sleepO2result =" + zK + ", normalO2result =" + zK2 + ", sleepO2OriginDataResult =" + zT);
            return zK && zK2 && zT;
        }

        public final boolean r(@NotNull List<FitnessProto$Spo2Content> data, @NotNull String deviceUniqueId) throws InterruptedException {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            ArrayList arrayList = new ArrayList();
            if (data.isEmpty()) {
                f2b.g("Data-Sync", "Spo2 notice data is null");
                return true;
            }
            for (FitnessProto$Spo2Content fitnessProto$Spo2Content : data) {
                Spo2Warning spo2Warning = new Spo2Warning();
                spo2Warning.setSsoid(c05.INSTANCE.d());
                spo2Warning.setDeviceUniqueId(deviceUniqueId);
                spo2Warning.setStartTimestamp(fitnessProto$Spo2Content.getStartTime() * 1000);
                spo2Warning.setEndTimestamp(fitnessProto$Spo2Content.getEndTime() * 1000);
                spo2Warning.setLowestValue(fitnessProto$Spo2Content.getSpo2ValueLowest());
                spo2Warning.setHighestValue(fitnessProto$Spo2Content.getSpo2ValueHighest());
                arrayList.add(spo2Warning);
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1050);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.g("Data-Sync", "Spo2 notice data save fail, data size=" + data.size());
            }
            return zA;
        }

        public final boolean s(long startTime, long endTime, String jsonData, String deviceUniqueId) {
            HealthOriginData healthOriginData = new HealthOriginData();
            c05.Companion companion = c05.INSTANCE;
            healthOriginData.setSsoid(companion.d());
            healthOriginData.setDeviceUniqueId(deviceUniqueId);
            healthOriginData.setDataType(1);
            healthOriginData.setStartTimestamp(startTime);
            healthOriginData.setEndTimestamp(endTime);
            healthOriginData.setDeviceType(companion.c(deviceUniqueId));
            healthOriginData.setData(jsonData);
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1016);
            dataInsertOption.setDatas(CollectionsKt.listOf(healthOriginData));
            u8m u8mVar = new u8m();
            companion.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            return u8mVar.a();
        }

        public final boolean t(List<? extends a8j> dataList, String deviceUniqueId) {
            return s(dataList.get(0).b() * 1000, dataList.get(dataList.size() - 1).b() * 1000, g(dataList), deviceUniqueId);
        }

        public final SportHealthData u(int startTime, int spo2, String deviceUniqueId, int spo2Type) {
            return e(spo2, startTime * 1000, spo2Type, deviceUniqueId);
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final boolean a(@NotNull FitnessProto$Spo2Data fitnessProto$Spo2Data, @NotNull String str) {
        return INSTANCE.j(fitnessProto$Spo2Data, str);
    }
}
