package com.heytap.health.dataShare.healthconnect.data;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.PermissionController;
import androidx.health.connect.client.records.DistanceRecord;
import androidx.health.connect.client.records.ElevationGainedRecord;
import androidx.health.connect.client.records.ExerciseRoute;
import androidx.health.connect.client.records.ExerciseSegment;
import androidx.health.connect.client.records.ExerciseSessionRecord;
import androidx.health.connect.client.records.FloorsClimbedRecord;
import androidx.health.connect.client.records.HeartRateRecord;
import androidx.health.connect.client.records.SpeedRecord;
import androidx.health.connect.client.records.StepsCadenceRecord;
import androidx.health.connect.client.records.StepsRecord;
import androidx.health.connect.client.records.TotalCaloriesBurnedRecord;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.health.connect.client.units.Energy;
import androidx.health.connect.client.units.Length;
import androidx.health.connect.client.units.Velocity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.base.sp.MultiProgressDataStoreRepository;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fuf;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.o56;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/dataShare/healthconnect/data/SyncWorkoutDataToHC;", "", "<init>", "()V", "Companion", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SyncWorkoutDataToHC {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = "HC_SyncWorkoutDataToHC";

    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\fH\u0002JD\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J2\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J.\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J8\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0002J.\u0010$\u001a\u0004\u0018\u00010%2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u001c\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050'2\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0010\u0010(\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010)\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/heytap/health/dataShare/healthconnect/data/SyncWorkoutDataToHC$Companion;", "", "<init>", "()V", "TAG", "", "syncWorkoutToHc", "", "healthConnectClient", "Landroidx/health/connect/client/HealthConnectClient;", "oneTimeSportList", "", "Lcom/heytap/databaseengine/model/OneTimeSport;", "dataMaxEndTimestamp", "", "(Landroidx/health/connect/client/HealthConnectClient;Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getExerciseSessionRecord", "Landroidx/health/connect/client/records/ExerciseSessionRecord;", "segmentData", "Landroidx/health/connect/client/records/ExerciseSegment;", "startTime", "Ljava/time/Instant;", "zoneOff", "Ljava/time/ZoneOffset;", "endTime", "data", "getSegment", "totalTime", "deviceType", "sportMode", "", "buildDeviceSegments", "buildSpeedSeries", "Landroidx/health/connect/client/records/SpeedRecord;", "buildStepRateSeries", "Landroidx/health/connect/client/records/StepsCadenceRecord;", "buildHeartRateSeries", "Landroidx/health/connect/client/records/HeartRateRecord;", "parseData", "", "getSegmentType", "getExerciseType", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSyncWorkoutDataToHC.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncWorkoutDataToHC.kt\ncom/heytap/health/dataShare/healthconnect/data/SyncWorkoutDataToHC$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,698:1\n739#2,9:699\n739#2,9:712\n739#2,9:725\n739#2,9:738\n37#3:708\n36#3,3:709\n37#3:721\n36#3,3:722\n37#3:734\n36#3,3:735\n37#3:747\n36#3,3:748\n*S KotlinDebug\n*F\n+ 1 SyncWorkoutDataToHC.kt\ncom/heytap/health/dataShare/healthconnect/data/SyncWorkoutDataToHC$Companion\n*L\n338#1:699,9\n405#1:712,9\n464#1:725,9\n526#1:738,9\n339#1:708\n339#1:709,3\n406#1:721\n406#1:722,3\n465#1:734\n465#1:735,3\n527#1:747\n527#1:748,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0079 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final List<ExerciseSegment> buildDeviceSegments(String data, Instant startTime, Instant endTime, int sportMode) {
            List<ExerciseSegment> list;
            List listEmptyList;
            String[] strArr;
            int i;
            int i2;
            String[] strArr2;
            ArrayList arrayList;
            Instant instant;
            List<ExerciseSegment> list2;
            long epochMilli;
            long epochMilli2;
            long epochMilli3;
            List<ExerciseSegment> list3 = null;
            if (data == null || data.length() == 0 || data.length() <= 2) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                int i3 = 0;
                List<String> listSplit = new Regex(Consistents.CONTACT_DOS).split(data, 0);
                int i4 = 1;
                if (!listSplit.isEmpty()) {
                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                    while (listIterator.hasPrevious()) {
                        if (listIterator.previous().length() != 0) {
                            listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    listEmptyList = CollectionsKt.emptyList();
                    strArr = (String[]) listEmptyList.toArray(new String[0]);
                    i = (int) Double.parseDouble(strArr[0]);
                    i2 = i + 1;
                    if (strArr.length > i2 + i) {
                        return null;
                    }
                    Instant instant2 = startTime;
                    int i5 = 0;
                    while (i2 < strArr.length) {
                        long j = (long) Double.parseDouble(strArr[i2]);
                        int i6 = (int) Double.parseDouble(strArr[i2 + 1]);
                        i2 += i;
                        if (i6 >= 0) {
                            Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
                            Intrinsics.checkNotNullExpressionValue(instantOfEpochMilli, "ofEpochMilli(...)");
                            try {
                                try {
                                    if (instantOfEpochMilli.isBefore(startTime)) {
                                        instant = endTime;
                                    } else {
                                        instant = endTime;
                                        if (!instantOfEpochMilli.isAfter(instant)) {
                                            if (i6 == i4 && i5 == 0) {
                                                arrayList2.add(new ExerciseSegment(instant2, instantOfEpochMilli, getSegmentType(sportMode), i4));
                                                i5 = i4;
                                            } else if (i6 == 0 && i5 == i4) {
                                                arrayList2.add(new ExerciseSegment(instant2, instantOfEpochMilli, 39, i4));
                                                i5 = i3;
                                            }
                                            instant2 = instantOfEpochMilli;
                                        }
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    strArr2 = strArr;
                                    sb.append("state time must between startTime and endTime continue, ");
                                    sb.append(epochMilli);
                                    sb.append(", startTime:");
                                    sb.append(epochMilli2);
                                    sb.append(", endTime:");
                                    sb.append(epochMilli3);
                                    f2b.v(SyncWorkoutDataToHC.TAG, sb.toString());
                                    arrayList2 = arrayList;
                                    list3 = list;
                                    strArr = strArr2;
                                    i3 = 0;
                                    i4 = 1;
                                } catch (Exception e) {
                                    e = e;
                                }
                                epochMilli = instantOfEpochMilli.toEpochMilli();
                                epochMilli2 = startTime.toEpochMilli();
                                epochMilli3 = instant.toEpochMilli();
                                list = list2;
                            } catch (Exception e2) {
                                e = e2;
                                list = list2;
                            }
                            list2 = list3;
                            arrayList = arrayList2;
                        }
                        strArr2 = strArr;
                        list = list3;
                        arrayList = arrayList2;
                        arrayList2 = arrayList;
                        list3 = list;
                        strArr = strArr2;
                        i3 = 0;
                        i4 = 1;
                    }
                    return arrayList2;
                }
                listEmptyList = CollectionsKt.emptyList();
                strArr = (String[]) listEmptyList.toArray(new String[0]);
                i = (int) Double.parseDouble(strArr[0]);
                i2 = i + 1;
                if (strArr.length > i2 + i) {
                }
            } catch (Exception e3) {
                e = e3;
                list = list3;
            }
            f2b.v(SyncWorkoutDataToHC.TAG, "buildDeviceSegments() e:" + e.getMessage());
            return list;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x007d A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x007e A[Catch: Exception -> 0x0058, LOOP:1: B:28:0x007e->B:56:0x0101, LOOP_START, PHI: r2 r3 r4
  0x007e: PHI (r2v5 androidx.health.connect.client.records.HeartRateRecord) = 
  (r2v0 androidx.health.connect.client.records.HeartRateRecord)
  (r2v6 androidx.health.connect.client.records.HeartRateRecord)
 binds: [B:26:0x007b, B:56:0x0101] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r3v9 int) = (r3v8 int), (r3v10 int) binds: [B:26:0x007b, B:56:0x0101] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r4v4 int) = (r4v3 int), (r4v5 int) binds: [B:26:0x007b, B:56:0x0101] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {Exception -> 0x0058, blocks: (B:11:0x001e, B:13:0x0031, B:14:0x0039, B:16:0x003f, B:19:0x004c, B:25:0x0065, B:28:0x007e, B:30:0x0081, B:36:0x00a0, B:24:0x0061), top: B:68:0x001e }] */
        /* JADX WARN: Removed duplicated region for block: B:61:0x012b  */
        /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final HeartRateRecord buildHeartRateSeries(String data, Instant startTime, Instant endTime, ZoneOffset zoneOff) {
            Instant instant;
            HeartRateRecord heartRateRecord;
            List listEmptyList;
            String[] strArr;
            int i;
            int i2;
            int i3;
            Instant instant2;
            long epochMilli;
            long epochMilli2;
            HeartRateRecord heartRateRecord2 = null;
            if (data == null || data.length() == 0 || data.length() <= 2) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            try {
                List<String> listSplit = new Regex(Consistents.CONTACT_DOS).split(data, 0);
                if (listSplit.isEmpty()) {
                    listEmptyList = CollectionsKt.emptyList();
                    strArr = (String[]) listEmptyList.toArray(new String[0]);
                    i = (int) Double.parseDouble(strArr[0]);
                    i2 = i + 1;
                    if (strArr.length > i2 + i) {
                    }
                } else {
                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                    while (listIterator.hasPrevious()) {
                        if (listIterator.previous().length() != 0) {
                            listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    listEmptyList = CollectionsKt.emptyList();
                    strArr = (String[]) listEmptyList.toArray(new String[0]);
                    i = (int) Double.parseDouble(strArr[0]);
                    i2 = i + 1;
                    if (strArr.length > i2 + i) {
                        return null;
                    }
                    while (i2 < strArr.length) {
                        long j = (long) Double.parseDouble(strArr[i2]);
                        int i4 = (int) Double.parseDouble(strArr[i2 + 1]);
                        i2 += i;
                        if (i4 >= 1 && i4 <= 300) {
                            Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
                            Intrinsics.checkNotNullExpressionValue(instantOfEpochMilli, "ofEpochMilli(...)");
                            instant = startTime;
                            try {
                                if (instantOfEpochMilli.isBefore(instant)) {
                                    instant2 = endTime;
                                } else {
                                    instant2 = endTime;
                                    try {
                                        if (!instantOfEpochMilli.isAfter(instant2)) {
                                            arrayList.add(new HeartRateRecord.Sample(instantOfEpochMilli, i4));
                                        }
                                    } catch (Exception e) {
                                        e = e;
                                        heartRateRecord = heartRateRecord2;
                                        f2b.v(SyncWorkoutDataToHC.TAG, "buildHeartRateSeries() e:" + e.getMessage());
                                        if (arrayList.size() > 0) {
                                        }
                                    }
                                }
                                epochMilli = instantOfEpochMilli.toEpochMilli();
                                epochMilli2 = instant.toEpochMilli();
                                heartRateRecord = heartRateRecord2;
                                i3 = i;
                            } catch (Exception e2) {
                                e = e2;
                                heartRateRecord = heartRateRecord2;
                                f2b.v(SyncWorkoutDataToHC.TAG, "buildHeartRateSeries() e:" + e.getMessage());
                                if (arrayList.size() > 0) {
                                }
                            }
                            try {
                                f2b.v(SyncWorkoutDataToHC.TAG, "heart rate time must between startTime and endTime continue, " + epochMilli + ", startTime:" + epochMilli2 + ", endTime:" + instant2.toEpochMilli());
                                heartRateRecord2 = heartRateRecord;
                                i = i3;
                            } catch (Exception e3) {
                                e = e3;
                                f2b.v(SyncWorkoutDataToHC.TAG, "buildHeartRateSeries() e:" + e.getMessage());
                                if (arrayList.size() > 0) {
                                }
                            }
                        }
                        heartRateRecord = heartRateRecord2;
                        i3 = i;
                        heartRateRecord2 = heartRateRecord;
                        i = i3;
                    }
                    instant = startTime;
                    heartRateRecord = heartRateRecord2;
                }
            } catch (Exception e4) {
                e = e4;
                instant = startTime;
            }
            if (arrayList.size() > 0) {
                return heartRateRecord;
            }
            return new HeartRateRecord(instant, zoneOff, endTime, zoneOff, arrayList, new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(instant.toEpochMilli()), System.currentTimeMillis(), null, 0, 103, null));
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x007d A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x007e A[Catch: Exception -> 0x0058, LOOP:1: B:28:0x007e->B:54:0x0109, LOOP_START, PHI: r2 r3 r4
  0x007e: PHI (r2v5 androidx.health.connect.client.records.SpeedRecord) = (r2v0 androidx.health.connect.client.records.SpeedRecord), (r2v6 androidx.health.connect.client.records.SpeedRecord) binds: [B:26:0x007b, B:54:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r3v9 int) = (r3v8 int), (r3v10 int) binds: [B:26:0x007b, B:54:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r4v4 int) = (r4v3 int), (r4v5 int) binds: [B:26:0x007b, B:54:0x0109] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x0058, blocks: (B:11:0x001e, B:13:0x0030, B:14:0x0038, B:16:0x003e, B:19:0x004b, B:25:0x0065, B:28:0x007e, B:30:0x0081, B:32:0x0094, B:24:0x0061), top: B:64:0x001e }] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0133  */
        /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final SpeedRecord buildSpeedSeries(String data, Instant startTime, Instant endTime, ZoneOffset zoneOff) {
            Instant instant;
            Instant instant2;
            SpeedRecord speedRecord;
            List listEmptyList;
            String[] strArr;
            int i;
            int i2;
            int i3;
            SpeedRecord speedRecord2 = null;
            if (data == null || data.length() == 0 || data.length() <= 2) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            try {
                List<String> listSplit = new Regex(Consistents.CONTACT_DOS).split(data, 0);
                if (listSplit.isEmpty()) {
                    listEmptyList = CollectionsKt.emptyList();
                    strArr = (String[]) listEmptyList.toArray(new String[0]);
                    i = (int) Double.parseDouble(strArr[0]);
                    i2 = i + 1;
                    if (strArr.length > i2 + i) {
                    }
                } else {
                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                    while (listIterator.hasPrevious()) {
                        if (listIterator.previous().length() != 0) {
                            listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    listEmptyList = CollectionsKt.emptyList();
                    strArr = (String[]) listEmptyList.toArray(new String[0]);
                    i = (int) Double.parseDouble(strArr[0]);
                    i2 = i + 1;
                    if (strArr.length > i2 + i) {
                        return null;
                    }
                    while (i2 < strArr.length) {
                        long j = (long) Double.parseDouble(strArr[i2]);
                        int i4 = (int) Double.parseDouble(strArr[i2 + 1]);
                        i2 += i;
                        if (i4 > 0) {
                            Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
                            Intrinsics.checkNotNullExpressionValue(instantOfEpochMilli, "ofEpochMilli(...)");
                            instant = startTime;
                            try {
                                if (instantOfEpochMilli.isBefore(instant)) {
                                    instant2 = endTime;
                                } else {
                                    instant2 = endTime;
                                    try {
                                        if (!instantOfEpochMilli.isAfter(instant2)) {
                                            arrayList.add(new SpeedRecord.Sample(instantOfEpochMilli, Velocity.INSTANCE.metersPerSecond(1000.0d / i4)));
                                        }
                                    } catch (Exception e) {
                                        e = e;
                                        speedRecord = speedRecord2;
                                        f2b.v(SyncWorkoutDataToHC.TAG, "buildSpeedSeries() e:" + e.getMessage());
                                        if (arrayList.size() <= 0) {
                                        }
                                    }
                                }
                                long epochMilli = instantOfEpochMilli.toEpochMilli();
                                long epochMilli2 = instant.toEpochMilli();
                                speedRecord = speedRecord2;
                                i3 = i;
                                try {
                                    f2b.v(SyncWorkoutDataToHC.TAG, "pace time must between startTime and endTime continue, " + epochMilli + ", startTime:" + epochMilli2 + ", endTime:" + instant2.toEpochMilli());
                                    speedRecord2 = speedRecord;
                                    i = i3;
                                } catch (Exception e2) {
                                    e = e2;
                                    f2b.v(SyncWorkoutDataToHC.TAG, "buildSpeedSeries() e:" + e.getMessage());
                                    if (arrayList.size() <= 0) {
                                    }
                                }
                            } catch (Exception e3) {
                                e = e3;
                                instant2 = endTime;
                                speedRecord = speedRecord2;
                                f2b.v(SyncWorkoutDataToHC.TAG, "buildSpeedSeries() e:" + e.getMessage());
                                if (arrayList.size() <= 0) {
                                }
                            }
                        }
                        speedRecord = speedRecord2;
                        i3 = i;
                        speedRecord2 = speedRecord;
                        i = i3;
                    }
                    instant = startTime;
                    instant2 = endTime;
                    speedRecord = speedRecord2;
                }
            } catch (Exception e4) {
                e = e4;
                instant = startTime;
            }
            return arrayList.size() <= 0 ? new SpeedRecord(instant, zoneOff, instant2, zoneOff, arrayList, new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(instant.toEpochMilli()), System.currentTimeMillis(), null, 0, 103, null)) : speedRecord;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x007d A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x007e A[Catch: Exception -> 0x0058, LOOP:1: B:28:0x007e->B:60:0x011c, LOOP_START, PHI: r2 r3 r4
  0x007e: PHI (r2v5 androidx.health.connect.client.records.StepsCadenceRecord) = 
  (r2v0 androidx.health.connect.client.records.StepsCadenceRecord)
  (r2v6 androidx.health.connect.client.records.StepsCadenceRecord)
 binds: [B:26:0x007b, B:60:0x011c] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r3v9 int) = (r3v8 int), (r3v10 int) binds: [B:26:0x007b, B:60:0x011c] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r4v4 int) = (r4v3 int), (r4v5 int) binds: [B:26:0x007b, B:60:0x011c] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {Exception -> 0x0058, blocks: (B:11:0x001e, B:13:0x0030, B:14:0x0038, B:16:0x003e, B:19:0x004b, B:25:0x0065, B:28:0x007e, B:30:0x0081, B:36:0x00a3, B:38:0x00b2, B:40:0x00c0, B:39:0x00b7, B:24:0x0061), top: B:72:0x001e }] */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0146  */
        /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final StepsCadenceRecord buildStepRateSeries(String data, Instant startTime, Instant endTime, ZoneOffset zoneOff, String deviceType) {
            Instant instant;
            Instant instant2;
            StepsCadenceRecord stepsCadenceRecord;
            List listEmptyList;
            String[] strArr;
            int i;
            int i2;
            int i3;
            long epochMilli;
            long epochMilli2;
            StepsCadenceRecord stepsCadenceRecord2 = null;
            if (data == null || data.length() == 0 || data.length() <= 2) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            try {
                List<String> listSplit = new Regex(Consistents.CONTACT_DOS).split(data, 0);
                if (listSplit.isEmpty()) {
                    listEmptyList = CollectionsKt.emptyList();
                    strArr = (String[]) listEmptyList.toArray(new String[0]);
                    i = (int) Double.parseDouble(strArr[0]);
                    i2 = i + 1;
                    if (strArr.length > i2 + i) {
                    }
                } else {
                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                    while (listIterator.hasPrevious()) {
                        if (listIterator.previous().length() != 0) {
                            listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    listEmptyList = CollectionsKt.emptyList();
                    strArr = (String[]) listEmptyList.toArray(new String[0]);
                    i = (int) Double.parseDouble(strArr[0]);
                    i2 = i + 1;
                    if (strArr.length > i2 + i) {
                        return null;
                    }
                    while (i2 < strArr.length) {
                        long j = (long) Double.parseDouble(strArr[i2]);
                        int i4 = (int) Double.parseDouble(strArr[i2 + 1]);
                        i2 += i;
                        if (i4 > 0 && i4 <= 10000) {
                            String[] PHONE_DEVICE = o56.j;
                            Intrinsics.checkNotNullExpressionValue(PHONE_DEVICE, "PHONE_DEVICE");
                            Instant instantOfEpochMilli = !ArraysKt.contains(PHONE_DEVICE, deviceType) ? Instant.ofEpochMilli(j) : Instant.ofEpochMilli(startTime.toEpochMilli() + j);
                            Intrinsics.checkNotNull(instantOfEpochMilli);
                            instant = startTime;
                            try {
                                if (instantOfEpochMilli.isBefore(instant)) {
                                    instant2 = endTime;
                                } else {
                                    instant2 = endTime;
                                    try {
                                        if (!instantOfEpochMilli.isAfter(instant2)) {
                                            arrayList.add(new StepsCadenceRecord.Sample(instantOfEpochMilli, i4));
                                        }
                                    } catch (Exception e) {
                                        e = e;
                                        stepsCadenceRecord = stepsCadenceRecord2;
                                        f2b.v(SyncWorkoutDataToHC.TAG, "buildStepRateSeries() e:" + e.getMessage());
                                        if (arrayList.size() <= 0) {
                                        }
                                    }
                                }
                                epochMilli = instantOfEpochMilli.toEpochMilli();
                                epochMilli2 = instant.toEpochMilli();
                                stepsCadenceRecord = stepsCadenceRecord2;
                                i3 = i;
                            } catch (Exception e2) {
                                e = e2;
                                instant2 = endTime;
                                stepsCadenceRecord = stepsCadenceRecord2;
                                f2b.v(SyncWorkoutDataToHC.TAG, "buildStepRateSeries() e:" + e.getMessage());
                                if (arrayList.size() <= 0) {
                                }
                            }
                            try {
                                f2b.v(SyncWorkoutDataToHC.TAG, "frequency time must between startTime and endTime continue, " + epochMilli + ", startTime:" + epochMilli2 + ", endTime:" + instant2.toEpochMilli());
                                stepsCadenceRecord2 = stepsCadenceRecord;
                                i = i3;
                            } catch (Exception e3) {
                                e = e3;
                                f2b.v(SyncWorkoutDataToHC.TAG, "buildStepRateSeries() e:" + e.getMessage());
                                if (arrayList.size() <= 0) {
                                }
                            }
                        }
                        stepsCadenceRecord = stepsCadenceRecord2;
                        i3 = i;
                        stepsCadenceRecord2 = stepsCadenceRecord;
                        i = i3;
                    }
                    instant = startTime;
                    instant2 = endTime;
                    stepsCadenceRecord = stepsCadenceRecord2;
                }
            } catch (Exception e4) {
                e = e4;
                instant = startTime;
            }
            return arrayList.size() <= 0 ? new StepsCadenceRecord(instant, zoneOff, instant2, zoneOff, arrayList, new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(instant.toEpochMilli()), System.currentTimeMillis(), null, 0, 103, null)) : stepsCadenceRecord;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0051 A[Catch: Exception -> 0x0066, TRY_LEAVE, TryCatch #1 {Exception -> 0x0066, blocks: (B:5:0x0010, B:8:0x0028, B:10:0x002e, B:12:0x0034, B:13:0x0039, B:15:0x0043, B:17:0x0051), top: B:43:0x0010 }] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00f7 A[Catch: Exception -> 0x010c, TRY_LEAVE, TryCatch #0 {Exception -> 0x010c, blocks: (B:22:0x00b6, B:25:0x00ce, B:27:0x00d4, B:29:0x00da, B:30:0x00df, B:32:0x00e9, B:34:0x00f7), top: B:40:0x00b6 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final ExerciseSessionRecord getExerciseSessionRecord(List<ExerciseSegment> segmentData, Instant startTime, ZoneOffset zoneOff, Instant endTime, OneTimeSport data) {
            String string;
            SportMetaData sportMetaData;
            String sportName;
            String string2;
            SportMetaData sportMetaData2;
            String sportName2;
            if (segmentData != null) {
                int exerciseType = getExerciseType(data.getSportMode());
                try {
                    sportMetaData2 = (SportMetaData) GsonUtil.a(data.getMetaData(), SportMetaData.class);
                } catch (Exception unused) {
                    string2 = "SportMode:" + data.getSportMode();
                }
                if (!Intrinsics.areEqual(data.getDeviceType(), o56.i) || sportMetaData2 == null || (sportName2 = sportMetaData2.getSportName()) == null || sportName2.length() <= 0) {
                    Integer numE = fuf.e(data.getSportMode());
                    if (numE != null) {
                        string2 = jf8.a().getString(numE.intValue());
                        if (string2 == null) {
                            string2 = "SportMode:" + data.getSportMode();
                        }
                    }
                    return new ExerciseSessionRecord(startTime, zoneOff, endTime, zoneOff, exerciseType, string2, (String) null, new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(data.getStartTimestamp()), System.currentTimeMillis(), null, 0, 103, null), segmentData, (List) null, (ExerciseRoute) null, 1600, (DefaultConstructorMarker) null);
                }
                string2 = sportMetaData2.getSportName();
                return new ExerciseSessionRecord(startTime, zoneOff, endTime, zoneOff, exerciseType, string2, (String) null, new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(data.getStartTimestamp()), System.currentTimeMillis(), null, 0, 103, null), segmentData, (List) null, (ExerciseRoute) null, 1600, (DefaultConstructorMarker) null);
            }
            int exerciseType2 = getExerciseType(data.getSportMode());
            try {
                sportMetaData = (SportMetaData) GsonUtil.a(data.getMetaData(), SportMetaData.class);
            } catch (Exception unused2) {
                string = "SportMode:" + data.getSportMode();
            }
            if (!Intrinsics.areEqual(data.getDeviceType(), o56.i) || sportMetaData == null || (sportName = sportMetaData.getSportName()) == null || sportName.length() <= 0) {
                Integer numE2 = fuf.e(data.getSportMode());
                if (numE2 != null) {
                    string = jf8.a().getString(numE2.intValue());
                    if (string == null) {
                        string = "SportMode:" + data.getSportMode();
                    }
                }
                return new ExerciseSessionRecord(startTime, zoneOff, endTime, zoneOff, exerciseType2, string, (String) null, new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(data.getStartTimestamp()), System.currentTimeMillis(), null, 0, 103, null), (List) null, (List) null, (ExerciseRoute) null, 1856, (DefaultConstructorMarker) null);
            }
            string = sportMetaData.getSportName();
            return new ExerciseSessionRecord(startTime, zoneOff, endTime, zoneOff, exerciseType2, string, (String) null, new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(data.getStartTimestamp()), System.currentTimeMillis(), null, 0, 103, null), (List) null, (List) null, (ExerciseRoute) null, 1856, (DefaultConstructorMarker) null);
        }

        private final int getExerciseType(int sportMode) {
            if (sportMode == 1) {
                return 79;
            }
            if (sportMode == 2) {
                return 56;
            }
            if (sportMode == 3) {
                return 8;
            }
            if (sportMode == 7) {
                return 74;
            }
            if (sportMode == 8) {
                return 32;
            }
            if (sportMode == 21) {
                return 57;
            }
            if (sportMode != 22 && sportMode != 43 && sportMode != 44) {
                switch (sportMode) {
                    case 10:
                    case 40:
                    case 127:
                        break;
                    case 207:
                        return 27;
                    case 209:
                        return 13;
                    case 215:
                        return 11;
                    case 225:
                        return 34;
                    case WUSHU_VALUE:
                        return 44;
                    case 290:
                        return 70;
                    case 401:
                    case 402:
                    case 403:
                    case 404:
                    case 405:
                    case 406:
                    case 407:
                    case 408:
                    case 409:
                    case 410:
                        return 16;
                    case 504:
                        return 51;
                    case 506:
                        return 37;
                    case 607:
                        return 78;
                    case 608:
                        return 75;
                    case 609:
                        return 52;
                    case 610:
                        return 76;
                    case 611:
                        return 29;
                    case 702:
                        return 38;
                    case 705:
                        return 61;
                    case SURFING_VALUE:
                        return 72;
                    case SAILBOAT_VALUE:
                        return 58;
                    case ROWING_VALUE:
                        return 53;
                    case WATER_POLO_VALUE:
                        return 80;
                    case 904:
                        return 31;
                    default:
                        switch (sportMode) {
                            case 12:
                                return 83;
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                                return 56;
                            case 19:
                                return 79;
                            default:
                                switch (sportMode) {
                                    case 31:
                                        return 2;
                                    case 32:
                                        return 25;
                                    case 33:
                                        return 54;
                                    case 34:
                                        return 9;
                                    default:
                                        switch (sportMode) {
                                            default:
                                                switch (sportMode) {
                                                    case 310:
                                                        break;
                                                    case 311:
                                                        return 48;
                                                    case 312:
                                                    case 313:
                                                        return 83;
                                                    default:
                                                        switch (sportMode) {
                                                            case 601:
                                                                return 14;
                                                            case 602:
                                                                return 4;
                                                            case 603:
                                                                return 28;
                                                            case 604:
                                                                return 5;
                                                            case 605:
                                                                return 65;
                                                            default:
                                                                return 0;
                                                        }
                                                }
                                            case 301:
                                            case 302:
                                            case 303:
                                            case 304:
                                            case 305:
                                            case 306:
                                            case 307:
                                            case 308:
                                                return 83;
                                        }
                                }
                        }
                }
            }
            return 56;
        }

        private final List<ExerciseSegment> getSegment(String data, Instant startTime, Instant endTime, long totalTime, String deviceType, int sportMode) {
            String[] PHONE_DEVICE = o56.j;
            Intrinsics.checkNotNullExpressionValue(PHONE_DEVICE, "PHONE_DEVICE");
            if (!ArraysKt.contains(PHONE_DEVICE, deviceType)) {
                return buildDeviceSegments(data, startTime, endTime, sportMode);
            }
            if (endTime.toEpochMilli() - startTime.toEpochMilli() <= totalTime) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Instant instantOfEpochMilli = Instant.ofEpochMilli(startTime.toEpochMilli() + totalTime);
            Intrinsics.checkNotNullExpressionValue(instantOfEpochMilli, "ofEpochMilli(...)");
            arrayList.add(new ExerciseSegment(instantOfEpochMilli, endTime, 39, 1));
            Instant instantOfEpochMilli2 = Instant.ofEpochMilli(startTime.toEpochMilli() + totalTime);
            Intrinsics.checkNotNullExpressionValue(instantOfEpochMilli2, "ofEpochMilli(...)");
            arrayList.add(new ExerciseSegment(startTime, instantOfEpochMilli2, SyncWorkoutDataToHC.INSTANCE.getSegmentType(sportMode), 1));
            return arrayList;
        }

        private final int getSegmentType(int sportMode) {
            if (sportMode == 1) {
                return 64;
            }
            if (sportMode == 2) {
                return 46;
            }
            if (sportMode == 3) {
                return 7;
            }
            if (sportMode == 7) {
                return 62;
            }
            if (sportMode == 10 || sportMode == 40) {
                return 46;
            }
            if (sportMode == 290) {
                return 24;
            }
            if (sportMode == 21) {
                return 47;
            }
            if (sportMode == 22 || sportMode == 43 || sportMode == 44) {
                return 46;
            }
            switch (sportMode) {
                case 12:
                    return 67;
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                    return 46;
                case 19:
                    return 64;
                default:
                    switch (sportMode) {
                        case 32:
                            return 21;
                        case 33:
                            return 45;
                        case 34:
                            return 8;
                        default:
                            switch (sportMode) {
                                default:
                                    switch (sportMode) {
                                        case 310:
                                            break;
                                        case 311:
                                            return 40;
                                        case 312:
                                        case 313:
                                            return 67;
                                        default:
                                            return 38;
                                    }
                                case 301:
                                case 302:
                                case 303:
                                case 304:
                                case 305:
                                case 306:
                                case 307:
                                case 308:
                                    return 67;
                            }
                    }
            }
        }

        private final Map<String, String> parseData(String data) {
            try {
                Object objFromJson = new Gson().fromJson(data, new TypeToken<Map<String, ? extends String>>() { // from class: com.heytap.health.dataShare.healthconnect.data.SyncWorkoutDataToHC$Companion$parseData$1
                }.getType());
                Intrinsics.checkNotNull(objFromJson);
                return (Map) objFromJson;
            } catch (Exception e) {
                f2b.g(SyncWorkoutDataToHC.TAG, "parseData Exception :" + e.getMessage());
                return new HashMap();
            }
        }

        /* JADX WARN: Can't wrap try/catch for region: R(29:58|(1:61)|62|(1:65)|66|(1:70)|71|(1:74)|75|(1:79)(1:78)|80|(18:82|(0)(1:86)|88|(1:90)|91|(1:93)|94|(1:96)|123|97|98|125|99|100|131|101|(4:104|135|105|106)|103)|87|88|(0)|91|(0)|94|(0)|123|97|98|125|99|100|131|101|(0)|103) */
        /* JADX WARN: Can't wrap try/catch for region: R(8:12|(3:139|13|14)|135|105|106|107|48|(5:50|(3:54|117|118)(2:55|(2:57|141)(29:58|(1:61)|62|(1:65)|66|(1:70)|71|(1:74)|75|(1:79)(1:78)|80|(18:82|(0)(1:86)|88|(1:90)|91|(1:93)|94|(1:96)|123|97|98|125|99|100|131|101|(4:104|135|105|106)|103)|87|88|(0)|91|(0)|94|(0)|123|97|98|125|99|100|131|101|(0)|103))|107|48|(2:119|120)(0))(0)) */
        /* JADX WARN: Code restructure failed: missing block: B:108:0x0454, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:110:0x0456, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:111:0x0457, code lost:
        
            r7 = r3;
            r5 = r8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:112:0x045a, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:113:0x045b, code lost:
        
            r1 = 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:114:0x045d, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:115:0x045e, code lost:
        
            r3 = r20;
         */
        /* JADX WARN: Path cross not found for [B:82:0x030f, B:87:0x0364], limit reached: 140 */
        /* JADX WARN: Removed duplicated region for block: B:104:0x0422  */
        /* JADX WARN: Removed duplicated region for block: B:119:0x0484  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00cb A[Catch: Exception -> 0x00d3, TRY_LEAVE, TryCatch #8 {Exception -> 0x00d3, blocks: (B:34:0x00bb, B:36:0x00cb, B:31:0x00af), top: B:137:0x00af }] */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0109  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0378  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x0389  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x03ad  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x0422 -> B:135:0x0424). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x0461 -> B:106:0x044e). Please report as a decompilation issue!!! */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object syncWorkoutToHc(@NotNull HealthConnectClient healthConnectClient, @NotNull List<? extends OneTimeSport> list, long j, @NotNull Continuation<? super Unit> continuation) {
            SyncWorkoutDataToHC$Companion$syncWorkoutToHc$1 syncWorkoutDataToHC$Companion$syncWorkoutToHc$1;
            HealthConnectClient healthConnectClient2;
            List<? extends OneTimeSport> list2;
            long j2;
            PermissionController permissionController;
            SyncWorkoutDataToHC$Companion$syncWorkoutToHc$1 syncWorkoutDataToHC$Companion$syncWorkoutToHc$12;
            HealthConnectClient healthConnectClient3;
            List<? extends OneTimeSport> list3;
            long j3;
            Iterator<? extends OneTimeSport> it;
            char c;
            Instant instant;
            ZoneOffset zoneOffset;
            Instant instant2;
            SpeedRecord speedRecordBuildSpeedSeries;
            HeartRateRecord heartRateRecordBuildHeartRateSeries;
            StepsCadenceRecord stepsCadenceRecordBuildStepRateSeries;
            HealthConnectClient healthConnectClient4;
            Companion companion = this;
            if (continuation instanceof SyncWorkoutDataToHC$Companion$syncWorkoutToHc$1) {
                syncWorkoutDataToHC$Companion$syncWorkoutToHc$1 = (SyncWorkoutDataToHC$Companion$syncWorkoutToHc$1) continuation;
                int i = syncWorkoutDataToHC$Companion$syncWorkoutToHc$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    syncWorkoutDataToHC$Companion$syncWorkoutToHc$1.label = i - Integer.MIN_VALUE;
                } else {
                    syncWorkoutDataToHC$Companion$syncWorkoutToHc$1 = new SyncWorkoutDataToHC$Companion$syncWorkoutToHc$1(companion, continuation);
                }
            }
            Object grantedPermissions = syncWorkoutDataToHC$Companion$syncWorkoutToHc$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = syncWorkoutDataToHC$Companion$syncWorkoutToHc$1.label;
            char c2 = 2;
            if (i2 == 0) {
                ResultKt.throwOnFailure(grantedPermissions);
                try {
                    permissionController = healthConnectClient.getPermissionController();
                    healthConnectClient2 = healthConnectClient;
                } catch (Exception e) {
                    e = e;
                    healthConnectClient2 = healthConnectClient;
                }
                try {
                    syncWorkoutDataToHC$Companion$syncWorkoutToHc$1.L$0 = healthConnectClient2;
                    list2 = list;
                } catch (Exception e2) {
                    e = e2;
                    list2 = list;
                    j2 = j;
                    f2b.g(SyncWorkoutDataToHC.TAG, "get granted permissions e:" + e.getMessage());
                    syncWorkoutDataToHC$Companion$syncWorkoutToHc$12 = syncWorkoutDataToHC$Companion$syncWorkoutToHc$1;
                    healthConnectClient3 = healthConnectClient2;
                    list3 = list2;
                    j3 = j2;
                    it = list2.iterator();
                    if (it.hasNext()) {
                    }
                }
                try {
                    syncWorkoutDataToHC$Companion$syncWorkoutToHc$1.L$1 = list2;
                    j2 = j;
                } catch (Exception e3) {
                    e = e3;
                    j2 = j;
                    f2b.g(SyncWorkoutDataToHC.TAG, "get granted permissions e:" + e.getMessage());
                    syncWorkoutDataToHC$Companion$syncWorkoutToHc$12 = syncWorkoutDataToHC$Companion$syncWorkoutToHc$1;
                    healthConnectClient3 = healthConnectClient2;
                    list3 = list2;
                    j3 = j2;
                    it = list2.iterator();
                    if (it.hasNext()) {
                    }
                }
                try {
                    syncWorkoutDataToHC$Companion$syncWorkoutToHc$1.J$0 = j2;
                    syncWorkoutDataToHC$Companion$syncWorkoutToHc$1.label = 1;
                    grantedPermissions = permissionController.getGrantedPermissions(syncWorkoutDataToHC$Companion$syncWorkoutToHc$1);
                } catch (Exception e4) {
                    e = e4;
                    f2b.g(SyncWorkoutDataToHC.TAG, "get granted permissions e:" + e.getMessage());
                    syncWorkoutDataToHC$Companion$syncWorkoutToHc$12 = syncWorkoutDataToHC$Companion$syncWorkoutToHc$1;
                    healthConnectClient3 = healthConnectClient2;
                    list3 = list2;
                    j3 = j2;
                    it = list2.iterator();
                    if (it.hasNext()) {
                    }
                }
                if (grantedPermissions == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!((Set) grantedPermissions).containsAll(HCWorkoutStore.INSTANCE.getPermissions())) {
                }
            } else if (i2 == 1) {
                long j4 = syncWorkoutDataToHC$Companion$syncWorkoutToHc$1.J$0;
                List<? extends OneTimeSport> list4 = (List) syncWorkoutDataToHC$Companion$syncWorkoutToHc$1.L$1;
                HealthConnectClient healthConnectClient5 = (HealthConnectClient) syncWorkoutDataToHC$Companion$syncWorkoutToHc$1.L$0;
                try {
                    ResultKt.throwOnFailure(grantedPermissions);
                    list2 = list4;
                    healthConnectClient2 = healthConnectClient5;
                    j2 = j4;
                    if (!((Set) grantedPermissions).containsAll(HCWorkoutStore.INSTANCE.getPermissions())) {
                        f2b.o(SyncWorkoutDataToHC.TAG, "insert permissions not granted");
                        return Unit.INSTANCE;
                    }
                } catch (Exception e5) {
                    e = e5;
                    list2 = list4;
                    healthConnectClient2 = healthConnectClient5;
                    j2 = j4;
                    f2b.g(SyncWorkoutDataToHC.TAG, "get granted permissions e:" + e.getMessage());
                    syncWorkoutDataToHC$Companion$syncWorkoutToHc$12 = syncWorkoutDataToHC$Companion$syncWorkoutToHc$1;
                    healthConnectClient3 = healthConnectClient2;
                    list3 = list2;
                    j3 = j2;
                    it = list2.iterator();
                    if (it.hasNext()) {
                    }
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j5 = syncWorkoutDataToHC$Companion$syncWorkoutToHc$1.J$0;
                it = (Iterator) syncWorkoutDataToHC$Companion$syncWorkoutToHc$1.L$2;
                List<? extends OneTimeSport> list5 = (List) syncWorkoutDataToHC$Companion$syncWorkoutToHc$1.L$1;
                healthConnectClient3 = (HealthConnectClient) syncWorkoutDataToHC$Companion$syncWorkoutToHc$1.L$0;
                try {
                    ResultKt.throwOnFailure(grantedPermissions);
                    syncWorkoutDataToHC$Companion$syncWorkoutToHc$12 = syncWorkoutDataToHC$Companion$syncWorkoutToHc$1;
                    j3 = j5;
                    list3 = list5;
                    c = 2;
                } catch (Exception e6) {
                    Exception e7 = e6;
                    syncWorkoutDataToHC$Companion$syncWorkoutToHc$12 = syncWorkoutDataToHC$Companion$syncWorkoutToHc$1;
                    j3 = j5;
                    list3 = list5;
                    c = 2;
                    f2b.g(SyncWorkoutDataToHC.TAG, "insert e:" + e7.getMessage());
                    c2 = c;
                    companion = this;
                    if (it.hasNext()) {
                    }
                }
                f2b.o(SyncWorkoutDataToHC.TAG, "updateDs, time:" + j3);
                MultiProgressDataStoreRepository.Companion companion2 = MultiProgressDataStoreRepository.INSTANCE;
                Context contextA = jf8.a();
                Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
                companion2.a(contextA, "hearth_connect_sp").s("1004", j3);
                c2 = c;
                companion = this;
                if (it.hasNext()) {
                    OneTimeSport next = it.next();
                    if (next.getEndTimestamp() <= next.getStartTimestamp() || next.getStartTimestamp() <= 0) {
                        HealthConnectClient healthConnectClient6 = healthConnectClient3;
                        char c3 = c2;
                        Iterator<? extends OneTimeSport> it2 = it;
                        f2b.v(SyncWorkoutDataToHC.TAG, "data's time is not right");
                        healthConnectClient3 = healthConnectClient6;
                        it = it2;
                        c2 = c3;
                    } else {
                        Instant instantOfEpochMilli = Instant.ofEpochMilli(next.getStartTimestamp());
                        Instant instantOfEpochMilli2 = Instant.ofEpochMilli(next.getEndTimestamp());
                        ZoneOffset offset = ZoneId.systemDefault().getRules().getOffset(instantOfEpochMilli2);
                        SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(next.getMetaData(), SportMetaData.class);
                        if (sportMetaData != null) {
                            String data = next.getData();
                            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                            Map<String, String> data2 = companion.parseData(data);
                            f2b.o(SyncWorkoutDataToHC.TAG, "insert onetime sport data to HC");
                            ArrayList arrayList = new ArrayList();
                            String str = data2.get("state");
                            Intrinsics.checkNotNull(instantOfEpochMilli);
                            Intrinsics.checkNotNull(instantOfEpochMilli2);
                            Iterator<? extends OneTimeSport> it3 = it;
                            HealthConnectClient healthConnectClient7 = healthConnectClient3;
                            arrayList.add(companion.getExerciseSessionRecord(companion.getSegment(str, instantOfEpochMilli, instantOfEpochMilli2, sportMetaData.getTotalTime(), next.getDeviceType(), next.getSportMode()), instantOfEpochMilli, offset, instantOfEpochMilli2, next));
                            int totalSteps = sportMetaData.getTotalSteps();
                            if (1 <= totalSteps && totalSteps < 1000001) {
                                arrayList.add(new StepsRecord(instantOfEpochMilli, offset, instantOfEpochMilli2, offset, sportMetaData.getTotalSteps(), new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(next.getStartTimestamp()), System.currentTimeMillis(), null, 0, 103, null)));
                            }
                            int totalDistance = sportMetaData.getTotalDistance();
                            if (1 <= totalDistance && totalDistance < 1000001) {
                                arrayList.add(new DistanceRecord(instantOfEpochMilli, offset, instantOfEpochMilli2, offset, Length.INSTANCE.meters(sportMetaData.getTotalDistance()), new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(next.getStartTimestamp()), System.currentTimeMillis(), null, 0, 103, null)));
                            }
                            long totalCalories = sportMetaData.getTotalCalories();
                            if (1 <= totalCalories && totalCalories < 1000000001) {
                                arrayList.add(new TotalCaloriesBurnedRecord(instantOfEpochMilli, offset, instantOfEpochMilli2, offset, Energy.INSTANCE.calories(sportMetaData.getTotalCalories()), new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(next.getStartTimestamp()), System.currentTimeMillis(), null, 0, 103, null)));
                            }
                            int totalClimb = sportMetaData.getTotalClimb();
                            if (1 <= totalClimb && totalClimb < 3000001) {
                                arrayList.add(new ElevationGainedRecord(instantOfEpochMilli, offset, instantOfEpochMilli2, offset, Length.INSTANCE.meters(sportMetaData.getTotalClimb()), new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(next.getStartTimestamp()), System.currentTimeMillis(), null, 0, 103, null)));
                            }
                            int totalClimb2 = sportMetaData.getTotalClimb();
                            if (1 > totalClimb2 || totalClimb2 >= 3000001) {
                                instant = instantOfEpochMilli;
                            } else {
                                instant = instantOfEpochMilli;
                                arrayList.add(new FloorsClimbedRecord(instantOfEpochMilli, offset, instantOfEpochMilli2, offset, sportMetaData.getTotalClimb() / 3.0d, new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(next.getStartTimestamp()), System.currentTimeMillis(), null, 0, 103, null)));
                            }
                            RunExtra runExtra = (RunExtra) GsonUtil.a(sportMetaData.getRunExtra(), RunExtra.class);
                            if (runExtra != null) {
                                double vo2max = runExtra.getVo2max();
                                if (0.1d <= vo2max && vo2max <= 100.0d) {
                                    Vo2MaxRecord vo2MaxRecord = new Vo2MaxRecord(instantOfEpochMilli2, offset, runExtra.getVo2max(), 0, new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(next.getStartTimestamp()), System.currentTimeMillis(), null, 0, 103, null), 8, null);
                                    instant2 = instantOfEpochMilli2;
                                    zoneOffset = offset;
                                    arrayList.add(vo2MaxRecord);
                                }
                                speedRecordBuildSpeedSeries = companion.buildSpeedSeries(data2.get(RecordCombinedLineChart.KEY_PACE), instant, instant2, zoneOffset);
                                if (speedRecordBuildSpeedSeries != null) {
                                    arrayList.add(speedRecordBuildSpeedSeries);
                                }
                                heartRateRecordBuildHeartRateSeries = companion.buildHeartRateSeries(data2.get(RecordCombinedLineChart.KEY_HEART_RATE), instant, instant2, zoneOffset);
                                if (heartRateRecordBuildHeartRateSeries != null) {
                                    arrayList.add(heartRateRecordBuildHeartRateSeries);
                                }
                                stepsCadenceRecordBuildStepRateSeries = companion.buildStepRateSeries(data2.get(RecordCombinedLineChart.KEY_STEP_CADENCE), instant, instant2, zoneOffset, next.getDeviceType());
                                Instant instant3 = instant;
                                Instant instant4 = instant2;
                                ZoneOffset zoneOffset2 = zoneOffset;
                                if (stepsCadenceRecordBuildStepRateSeries != null) {
                                    arrayList.add(stepsCadenceRecordBuildStepRateSeries);
                                }
                                f2b.o(SyncWorkoutDataToHC.TAG, "insert record size:" + arrayList.size());
                                healthConnectClient4 = healthConnectClient7;
                                syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$0 = healthConnectClient4;
                                syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                                syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$2 = it3;
                                syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$3 = SpillingKt.nullOutSpilledVariable(next);
                                syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$4 = SpillingKt.nullOutSpilledVariable(instant3);
                                syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$5 = SpillingKt.nullOutSpilledVariable(instant4);
                                syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$6 = SpillingKt.nullOutSpilledVariable(zoneOffset2);
                                syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$7 = SpillingKt.nullOutSpilledVariable(sportMetaData);
                                syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$8 = SpillingKt.nullOutSpilledVariable(data2);
                                syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$9 = SpillingKt.nullOutSpilledVariable(arrayList);
                                syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$10 = SpillingKt.nullOutSpilledVariable(runExtra);
                                syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$11 = SpillingKt.nullOutSpilledVariable(speedRecordBuildSpeedSeries);
                                syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$12 = SpillingKt.nullOutSpilledVariable(heartRateRecordBuildHeartRateSeries);
                                syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$13 = SpillingKt.nullOutSpilledVariable(stepsCadenceRecordBuildStepRateSeries);
                                syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.J$0 = j3;
                                c = 2;
                                syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.label = 2;
                                if (healthConnectClient4.insertRecords(arrayList, syncWorkoutDataToHC$Companion$syncWorkoutToHc$12) != coroutine_suspended) {
                                    healthConnectClient3 = healthConnectClient4;
                                    it = it3;
                                    f2b.o(SyncWorkoutDataToHC.TAG, "updateDs, time:" + j3);
                                    MultiProgressDataStoreRepository.Companion companion22 = MultiProgressDataStoreRepository.INSTANCE;
                                    Context contextA2 = jf8.a();
                                    Intrinsics.checkNotNullExpressionValue(contextA2, "getAppContext(...)");
                                    companion22.a(contextA2, "hearth_connect_sp").s("1004", j3);
                                    c2 = c;
                                }
                                return coroutine_suspended;
                            }
                            zoneOffset = offset;
                            instant2 = instantOfEpochMilli2;
                            speedRecordBuildSpeedSeries = companion.buildSpeedSeries(data2.get(RecordCombinedLineChart.KEY_PACE), instant, instant2, zoneOffset);
                            if (speedRecordBuildSpeedSeries != null) {
                            }
                            heartRateRecordBuildHeartRateSeries = companion.buildHeartRateSeries(data2.get(RecordCombinedLineChart.KEY_HEART_RATE), instant, instant2, zoneOffset);
                            if (heartRateRecordBuildHeartRateSeries != null) {
                            }
                            stepsCadenceRecordBuildStepRateSeries = companion.buildStepRateSeries(data2.get(RecordCombinedLineChart.KEY_STEP_CADENCE), instant, instant2, zoneOffset, next.getDeviceType());
                            Instant instant32 = instant;
                            Instant instant42 = instant2;
                            ZoneOffset zoneOffset22 = zoneOffset;
                            if (stepsCadenceRecordBuildStepRateSeries != null) {
                            }
                            f2b.o(SyncWorkoutDataToHC.TAG, "insert record size:" + arrayList.size());
                            healthConnectClient4 = healthConnectClient7;
                            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$0 = healthConnectClient4;
                            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$2 = it3;
                            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$3 = SpillingKt.nullOutSpilledVariable(next);
                            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$4 = SpillingKt.nullOutSpilledVariable(instant32);
                            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$5 = SpillingKt.nullOutSpilledVariable(instant42);
                            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$6 = SpillingKt.nullOutSpilledVariable(zoneOffset22);
                            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$7 = SpillingKt.nullOutSpilledVariable(sportMetaData);
                            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$8 = SpillingKt.nullOutSpilledVariable(data2);
                            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$9 = SpillingKt.nullOutSpilledVariable(arrayList);
                            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$10 = SpillingKt.nullOutSpilledVariable(runExtra);
                            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$11 = SpillingKt.nullOutSpilledVariable(speedRecordBuildSpeedSeries);
                            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$12 = SpillingKt.nullOutSpilledVariable(heartRateRecordBuildHeartRateSeries);
                            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.L$13 = SpillingKt.nullOutSpilledVariable(stepsCadenceRecordBuildStepRateSeries);
                            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.J$0 = j3;
                            c = 2;
                            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12.label = 2;
                            if (healthConnectClient4.insertRecords(arrayList, syncWorkoutDataToHC$Companion$syncWorkoutToHc$12) != coroutine_suspended) {
                            }
                            return coroutine_suspended;
                        }
                        healthConnectClient3 = healthConnectClient3;
                        it = it;
                        c2 = c2;
                    }
                    companion = this;
                    if (it.hasNext()) {
                        return Unit.INSTANCE;
                    }
                }
            }
            syncWorkoutDataToHC$Companion$syncWorkoutToHc$12 = syncWorkoutDataToHC$Companion$syncWorkoutToHc$1;
            healthConnectClient3 = healthConnectClient2;
            list3 = list2;
            j3 = j2;
            it = list2.iterator();
            if (it.hasNext()) {
            }
        }

        private Companion() {
        }
    }
}
