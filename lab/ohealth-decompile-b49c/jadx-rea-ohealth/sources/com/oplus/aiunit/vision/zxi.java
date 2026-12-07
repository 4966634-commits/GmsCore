package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.ByteString;
import com.heytap.databaseengine.model.Sleep;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.protocol.fitness.FitnessProto$SleepData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SleepDataItemV2;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SleepDataV2;
import com.oplus.aiunit.vision.c05;
import com.oplus.aiunit.vision.zxi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/zxi;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class zxi {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/zxi$a;", "", "<init>", "()V", "Lcom/heytap/health/protocol/fitness/FitnessProto$SleepData;", "data", "", "deviceUniqueId", "", "f", "(Lcom/heytap/health/protocol/fitness/FitnessProto$SleepData;Ljava/lang/String;)Z", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SleepDataV2;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SleepDataV2;Ljava/lang/String;)Z", "", "sleepByte", "isOnePlus", "isIWatch", "isSupportShowWake20", "Lcom/heytap/databaseengine/model/Sleep;", "d", "(BZZZ)Lcom/heytap/databaseengine/model/Sleep;", "e", "(Ljava/lang/String;)Z", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.zxi$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final boolean g(uv5 applyInfo) {
            Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
            return applyInfo.J7();
        }

        public static final boolean h(uv5 applyInfo) {
            Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
            return applyInfo.M();
        }

        public static final boolean j(uv5 applyInfo) {
            Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
            return applyInfo.M();
        }

        @Nullable
        public final Sleep d(byte sleepByte, boolean isOnePlus, boolean isIWatch, boolean isSupportShowWake20) throws JSONException {
            Sleep sleep;
            int i = sleepByte & 7;
            if (i == 1) {
                sleep = new Sleep();
                sleep.setSleepState(4);
            } else if (i == 2) {
                sleep = new Sleep();
                sleep.setSleepState(2);
            } else if (i == 3) {
                sleep = new Sleep();
                sleep.setSleepState(3);
            } else if (i == 4) {
                sleep = new Sleep();
                sleep.setSleepState(5);
            } else if (i == 0 && (((sleepByte >> 4) & 1) == 1 || ((sleepByte >> 5) & 1) == 1)) {
                sleep = new Sleep();
                sleep.setSleepState(0);
            } else if (i == 0 && isIWatch) {
                sleep = new Sleep();
                sleep.setSleepState(5);
            } else {
                sleep = null;
            }
            if (sleep != null) {
                if (isOnePlus) {
                    sleep.setDataVersion(10);
                } else if (isSupportShowWake20) {
                    sleep.setDataVersion(11);
                }
                if (isSupportShowWake20) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(((sleepByte >> 4) & 1) == 1 ? "1" : str);
                    sb.append(((sleepByte >> 5) & 1) == 1 ? "1" : str);
                    sb.append(((sleepByte >> 3) & 1) == 1 ? "1" : 0);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("state", sb.toString());
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append((sleepByte >> 6) & 1);
                        sb2.append((sleepByte >> 7) & 1);
                        jSONObject.put("sleep_data_6_7_bit", sb2.toString());
                    } catch (JSONException e) {
                        f2b.g("Data-Sync", "buildSleep: ex " + e);
                    }
                    sleep.setMetadata(jSONObject.toString());
                }
            }
            return sleep;
        }

        public final boolean e(@Nullable String deviceUniqueId) {
            return y9k.a(deviceUniqueId).K4();
        }

        public final boolean f(@NotNull FitnessProto$SleepData data, @NotNull String deviceUniqueId) throws JSONException, InterruptedException {
            Companion companion = this;
            String deviceUniqueId2 = deviceUniqueId;
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceUniqueId2, "deviceUniqueId");
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1010);
            ArrayList arrayList = new ArrayList();
            long jE = c05.INSTANCE.e(data.getStartTime());
            ByteString state = data.getState();
            boolean zBooleanValue = ((Boolean) ur5.d(deviceUniqueId2).a(new Function1() { // from class: com.oplus.aiunit.vision.wxi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(zxi.Companion.g((uv5) obj));
                }
            })).booleanValue();
            boolean zBooleanValue2 = ((Boolean) ur5.d(deviceUniqueId2).a(new Function1() { // from class: com.oplus.aiunit.vision.xxi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(zxi.Companion.h((uv5) obj));
                }
            })).booleanValue();
            boolean zE = companion.e(deviceUniqueId2);
            int size = state.size();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                long j = jE;
                if (i >= size) {
                    break;
                }
                Sleep sleepD = companion.d(state.byteAt(i), zBooleanValue, zBooleanValue2, zE);
                if (sleepD != null) {
                    if (zBooleanValue2) {
                        sleepD.setDataVersion(12);
                    }
                    int sleepState = sleepD.getSleepState();
                    if (sleepState == 2) {
                        i4++;
                    } else if (sleepState == 3) {
                        i5++;
                    } else if (sleepState == 4) {
                        i3++;
                    } else if (sleepState == 5) {
                        i2++;
                    }
                    sleepD.setSsoid(c05.INSTANCE.d());
                    sleepD.setDisplay(1);
                    sleepD.setDeviceUniqueId(deviceUniqueId2);
                    sleepD.setStartTimestamp((i * 60 * 1000) + j);
                    sleepD.setEndTimestamp(sleepD.getStartTimestamp() + 60000);
                    arrayList.add(sleepD);
                }
                i++;
                companion = this;
                deviceUniqueId2 = deviceUniqueId;
                jE = j;
            }
            if (arrayList.size() == 0) {
                long startTime = data.getStartTime() * 1000;
                c05.Companion companion2 = c05.INSTANCE;
                f2b.o("Data-Sync", "Save sleep data, startTime=" + companion2.a(startTime) + " endTime=" + companion2.a(startTime + (data.getState().size() * 60000)) + ", all data is awake");
                return true;
            }
            long startTime2 = data.getStartTime() * 1000;
            long endTimestamp = arrayList.get(arrayList.size() - 1).getEndTimestamp();
            c05.Companion companion3 = c05.INSTANCE;
            f2b.o("Data-Sync", "Save sleep data, startTime=" + companion3.a(startTime2) + " endTime=" + companion3.a(endTimestamp) + " all=" + state.size() + " light=" + i3 + " deep=" + i4 + " rem=" + i5 + " shortWake=" + i2);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            companion3.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.o("Data-Sync", "Save sleep data, startTime=" + companion3.a(startTime2) + " endTime=" + companion3.a(endTimestamp) + ", Save fail, light=" + i3 + " deep=" + i4);
            }
            return zA;
        }

        public final boolean i(@Nullable FitnessProtoV2$SleepDataV2 data, @NotNull String deviceUniqueId) throws JSONException, InterruptedException {
            List<FitnessProtoV2$SleepDataItemV2> list;
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            boolean z = false;
            if (data == null) {
                f2b.o("Data-Sync", "sleep data is null");
                return false;
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1010);
            ArrayList arrayList = new ArrayList();
            long jE = c05.INSTANCE.e(data.getStartTime());
            List<FitnessProtoV2$SleepDataItemV2> dataList = data.getDataList();
            int size = dataList.size();
            boolean zBooleanValue = ((Boolean) ur5.d(deviceUniqueId).a(new Function1() { // from class: com.oplus.aiunit.vision.yxi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(zxi.Companion.j((uv5) obj));
                }
            })).booleanValue();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i < size) {
                long j = jE;
                Sleep sleepD = d((byte) dataList.get(i).getState(), z, zBooleanValue, true);
                if (sleepD == null) {
                    list = dataList;
                } else {
                    if (zBooleanValue) {
                        sleepD.setDataVersion(12);
                    }
                    int sleepState = sleepD.getSleepState();
                    if (sleepState == 2) {
                        i3++;
                    } else if (sleepState == 3) {
                        i4++;
                    } else if (sleepState == 4) {
                        i2++;
                    } else if (sleepState == 5) {
                        i5++;
                    }
                    sleepD.setSsoid(c05.INSTANCE.d());
                    sleepD.setDisplay(1);
                    sleepD.setDeviceUniqueId(deviceUniqueId);
                    list = dataList;
                    sleepD.setStartTimestamp((dataList.get(i).getTimeOffset() * 60 * 1000) + j);
                    sleepD.setEndTimestamp(sleepD.getStartTimestamp() + 60000);
                    arrayList.add(sleepD);
                }
                i++;
                dataList = list;
                jE = j;
                z = false;
            }
            if (arrayList.size() == 0) {
                f2b.o("Data-Sync", "Save sleep data, startTime=" + c05.INSTANCE.a(data.getStartTime() * 1000) + " , all data is awake");
                return true;
            }
            long startTime = data.getStartTime() * 1000;
            long endTimestamp = arrayList.get(arrayList.size() - 1).getEndTimestamp();
            c05.Companion companion = c05.INSTANCE;
            f2b.o("Data-Sync", "Save sleep data, startTime=" + companion.a(startTime) + " endTime=" + companion.a(endTimestamp) + " all=" + size + " light=" + i2 + " deep=" + i3 + " rem=" + i4 + " shortWake=" + i5);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            companion.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.o("Data-Sync", "Save sleep data, startTime=" + companion.a(startTime) + " endTime=" + companion.a(endTimestamp) + ", Save fail, light=" + i2 + " deep=" + i3);
            }
            return zA;
        }

        public Companion() {
        }
    }
}
