package com.heytap.health.dataShare.healthconnect.data;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.PermissionController;
import androidx.health.connect.client.permission.HealthPermission;
import androidx.health.connect.client.records.HeartRateRecord;
import androidx.health.connect.client.records.RestingHeartRateRecord;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.HeartRate;
import com.heytap.databaseengine.model.HeartRateDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.base.sp.MultiProgressDataStoreRepository;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u000bJ&\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u0010\rJ&\u0010\u000e\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/dataShare/healthconnect/data/HCHeartRateStore;", "Lcom/heytap/health/dataShare/healthconnect/data/IHCDataStore;", "<init>", "()V", "insert", "", "healthConnectClient", "Landroidx/health/connect/client/HealthConnectClient;", "startTimestamp", "", "endTimestamp", "(Landroidx/health/connect/client/HealthConnectClient;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertHeartRate", "(JJLandroidx/health/connect/client/HealthConnectClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertRestHR", "Companion", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HCHeartRateStore implements IHCDataStore {
    public static final int $stable = 0;

    @NotNull
    private static final String TAG = "HC_HCHeartRateStore";

    @NotNull
    private static final Set<String> permissions;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.healthconnect.data.HCHeartRateStore", f = "HCHeartRateStore.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {57, 66, 67}, m = "insert", n = {"healthConnectClient", "startTimestamp", "endTimestamp", "healthConnectClient", "startTimestamp", "endTimestamp", "healthConnectClient", "startTimestamp", "endTimestamp"}, s = {"L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1"})
    /* renamed from: com.heytap.health.dataShare.healthconnect.data.HCHeartRateStore$insert$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HCHeartRateStore.this.insert(null, 0L, 0L, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.healthconnect.data.HCHeartRateStore", f = "HCHeartRateStore.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {86, 153}, m = "insertHeartRate", n = {"healthConnectClient", "dataReadOption", "startTimestamp", "endTimestamp", "realStartTimestamp", "dataSize", "healthConnectClient", "dataReadOption", "commonBackBean", "heartRateList", "heartRateRecordList", "startTimestamp", "endTimestamp", "realStartTimestamp", "dataSize"}, s = {"L$0", "L$1", "J$0", "J$1", "J$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "J$2", "I$0"})
    /* renamed from: com.heytap.health.dataShare.healthconnect.data.HCHeartRateStore$insertHeartRate$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11401 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C11401(Continuation<? super C11401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HCHeartRateStore.this.insertHeartRate(0L, 0L, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.healthconnect.data.HCHeartRateStore", f = "HCHeartRateStore.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {185, 221}, m = "insertRestHR", n = {"healthConnectClient", "dataReadOption", "startTimestamp", "endTimestamp", "realStartTimestamp", "dataSize", "healthConnectClient", "dataReadOption", "commonBackBean", "heartRateStatList", "restingHeartRateRecordList", "time", "zoneOff", "startTimestamp", "endTimestamp", "realStartTimestamp", "dataSize"}, s = {"L$0", "L$1", "J$0", "J$1", "J$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "J$1", "J$2", "I$0"})
    /* renamed from: com.heytap.health.dataShare.healthconnect.data.HCHeartRateStore$insertRestHR$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11411 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public C11411(Continuation<? super C11411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HCHeartRateStore.this.insertRestHR(0L, 0L, null, this);
        }
    }

    static {
        HealthPermission.Companion companion = HealthPermission.INSTANCE;
        permissions = SetsKt.setOf((Object[]) new String[]{companion.getWritePermission(Reflection.getOrCreateKotlinClass(HeartRateRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(RestingHeartRateRecord.class))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(16:33|(3:49|(4:52|(1:117)(3:113|59|118)|114|50)|110)(2:35|(2:37|(3:38|(1:42)(1:45)|(1:47)(1:109)))(1:48))|60|107|61|62|97|63|64|103|65|66|95|67|68|(1:119)(8:71|99|72|73|101|74|75|(0)(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:12|(3:105|13|14)|99|72|73|101|74|75|(2:92|93)(3:94|21|(2:23|70)(3:24|25|(2:27|28)(2:29|(2:31|32)(16:33|(3:49|(4:52|(1:117)(3:113|59|118)|114|50)|110)(2:35|(2:37|(3:38|(1:42)(1:45)|(1:47)(1:109)))(1:48))|60|107|61|62|97|63|64|103|65|66|95|67|68|(1:119)(8:71|99|72|73|101|74|75|(0)(0))))))) */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0319, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x031b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x031e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x031f, code lost:
    
        r5 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0321, code lost:
    
        r3 = r2;
        r2 = r42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0328, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0329, code lost:
    
        r5 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x032d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x032e, code lost:
    
        r5 = r18;
        r2 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0333, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0334, code lost:
    
        r13 = r16;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0355  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x02cd -> B:99:0x02d2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x0337 -> B:75:0x0310). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object insertHeartRate(long j, long j2, HealthConnectClient healthConnectClient, Continuation<? super Unit> continuation) {
        C11401 c11401;
        long j3;
        long j4;
        HealthConnectClient healthConnectClient2;
        C11401 c114012;
        int i;
        long j5;
        long timestamp;
        Object obj;
        HealthConnectClient healthConnectClient3;
        long j6;
        DataReadOption dataReadOption;
        HealthConnectClient healthConnectClient4;
        int i2;
        CommonBackBean commonBackBean;
        CommonBackBean commonBackBean2;
        Object obj2;
        int i3;
        Object objC;
        if (continuation instanceof C11401) {
            c11401 = (C11401) continuation;
            int i4 = c11401.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c11401.label = i4 - Integer.MIN_VALUE;
            } else {
                c11401 = new C11401(continuation);
            }
        }
        Object obj3 = c11401.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c11401.label;
        int i6 = 5000;
        int i7 = 0;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj3);
            j3 = j;
            j4 = j2;
            healthConnectClient2 = healthConnectClient;
            c114012 = c11401;
            i = 0;
            j5 = j3;
            dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
            dataReadOption.setStartTime(j5);
            dataReadOption.setEndTime(j4);
            dataReadOption.setDataTable(1008);
            dataReadOption.setSortOrder(i7);
            dataReadOption.setCount(i6);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            c114012.L$0 = healthConnectClient2;
            c114012.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            c114012.L$2 = null;
            c114012.L$3 = null;
            c114012.L$4 = null;
            c114012.J$0 = j3;
            c114012.J$1 = j4;
            c114012.J$2 = j5;
            c114012.I$0 = i;
            c114012.label = 1;
            objC = qeh.c(sportHealthData, c114012);
            if (objC != coroutine_suspended) {
            }
        } else if (i5 == 1) {
            i2 = c11401.I$0;
            timestamp = c11401.J$2;
            j4 = c11401.J$1;
            long j7 = c11401.J$0;
            DataReadOption dataReadOption2 = (DataReadOption) c11401.L$1;
            HealthConnectClient healthConnectClient5 = (HealthConnectClient) c11401.L$0;
            ResultKt.throwOnFailure(obj3);
            j6 = j7;
            dataReadOption = dataReadOption2;
            healthConnectClient4 = healthConnectClient5;
            Intrinsics.checkNotNullExpressionValue(obj3, "awaitOnce(...)");
            commonBackBean = (CommonBackBean) obj3;
            if (commonBackBean.getObj() != null) {
            }
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int size = c11401.I$0;
            timestamp = c11401.J$2;
            j4 = c11401.J$1;
            long j8 = c11401.J$0;
            List<HeartRate> list = (List) c11401.L$3;
            HealthConnectClient healthConnectClient6 = (HealthConnectClient) c11401.L$0;
            try {
                ResultKt.throwOnFailure(obj3);
                obj = coroutine_suspended;
                healthConnectClient3 = healthConnectClient6;
            } catch (Exception e) {
                Exception e2 = e;
                obj = coroutine_suspended;
                healthConnectClient3 = healthConnectClient6;
                f2b.g(TAG, "insert hr e:" + e2.getMessage());
                HealthConnectClient healthConnectClient7 = healthConnectClient3;
                C11401 c114013 = c11401;
                j5 = timestamp;
                j3 = j8;
                i = size;
                healthConnectClient2 = healthConnectClient7;
                if (i < 5000) {
                }
            }
            size = list.size();
            timestamp = ((HeartRate) list.get(list.size() - 1)).getTimestamp();
            f2b.o(TAG, "updateDs, time:" + timestamp);
            MultiProgressDataStoreRepository.Companion companion = MultiProgressDataStoreRepository.INSTANCE;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            companion.a(contextA, "hearth_connect_sp").s("1008", timestamp);
            HealthConnectClient healthConnectClient72 = healthConnectClient3;
            C11401 c1140132 = c11401;
            j5 = timestamp;
            j3 = j8;
            i = size;
            healthConnectClient2 = healthConnectClient72;
            if (i < 5000) {
                return Unit.INSTANCE;
            }
            Object obj4 = obj;
            c114012 = c1140132;
            coroutine_suspended = obj4;
            i6 = 5000;
            i7 = 0;
            dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
            dataReadOption.setStartTime(j5);
            dataReadOption.setEndTime(j4);
            dataReadOption.setDataTable(1008);
            dataReadOption.setSortOrder(i7);
            dataReadOption.setCount(i6);
            ocd<CommonBackBean> sportHealthData2 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData2, "readSportHealthData(...)");
            c114012.L$0 = healthConnectClient2;
            c114012.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            c114012.L$2 = null;
            c114012.L$3 = null;
            c114012.L$4 = null;
            c114012.J$0 = j3;
            c114012.J$1 = j4;
            c114012.J$2 = j5;
            c114012.I$0 = i;
            c114012.label = 1;
            objC = qeh.c(sportHealthData2, c114012);
            if (objC != coroutine_suspended) {
                return coroutine_suspended;
            }
            j6 = j3;
            timestamp = j5;
            c11401 = c114012;
            obj3 = objC;
            healthConnectClient4 = healthConnectClient2;
            i2 = i;
            Intrinsics.checkNotNullExpressionValue(obj3, "awaitOnce(...)");
            commonBackBean = (CommonBackBean) obj3;
            if (commonBackBean.getObj() != null) {
                f2b.o(TAG, "insertHeartRate back bean is null");
                return Unit.INSTANCE;
            }
            Object obj5 = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.HeartRate>");
            list = (List) obj5;
            if (list.isEmpty()) {
                f2b.o(TAG, "insertHeartRate data is empty");
                return Unit.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            HealthConnectClient healthConnectClient8 = healthConnectClient4;
            int i8 = 300;
            if (((int) (((HeartRate) list.get(i7)).getDataCreatedTimestamp() % 10000)) == 0) {
                commonBackBean2 = commonBackBean;
                obj2 = coroutine_suspended;
                i3 = i2;
                for (HeartRate heartRate : list) {
                    if (heartRate.getHeartRateValue() > 0 && heartRate.getHeartRateValue() <= 300 && heartRate.getDataCreatedTimestamp() <= System.currentTimeMillis()) {
                        Instant instantOfEpochMilli = Instant.ofEpochMilli(heartRate.getDataCreatedTimestamp());
                        Instant instantOfEpochMilli2 = Instant.ofEpochMilli(heartRate.getDataCreatedTimestamp());
                        ZoneOffset offset = ZoneId.systemDefault().getRules().getOffset(instantOfEpochMilli2);
                        Intrinsics.checkNotNull(instantOfEpochMilli);
                        Intrinsics.checkNotNull(instantOfEpochMilli2);
                        arrayList.add(new HeartRateRecord(instantOfEpochMilli, offset, instantOfEpochMilli2, offset, CollectionsKt.listOf(new HeartRateRecord.Sample(instantOfEpochMilli, heartRate.getHeartRateValue())), new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(heartRate.getDataCreatedTimestamp()), System.currentTimeMillis(), null, 0, 103, null)));
                    }
                }
            } else {
                int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(i7, list.size() - 1, 60);
                if (progressionLastElement >= 0) {
                    int i9 = i7;
                    while (true) {
                        if (((HeartRate) list.get(i9)).getHeartRateValue() <= 0 || ((HeartRate) list.get(i9)).getHeartRateValue() > i8 || ((HeartRate) list.get(i9)).getDataCreatedTimestamp() > System.currentTimeMillis()) {
                            commonBackBean2 = commonBackBean;
                            obj2 = coroutine_suspended;
                            i3 = i2;
                        } else {
                            Instant instantOfEpochMilli3 = Instant.ofEpochMilli(((HeartRate) list.get(i9)).getDataCreatedTimestamp());
                            Instant instantOfEpochMilli4 = Instant.ofEpochMilli(((HeartRate) list.get(i9)).getDataCreatedTimestamp());
                            commonBackBean2 = commonBackBean;
                            ZoneOffset offset2 = ZoneId.systemDefault().getRules().getOffset(instantOfEpochMilli4);
                            Intrinsics.checkNotNull(instantOfEpochMilli3);
                            Intrinsics.checkNotNull(instantOfEpochMilli4);
                            obj2 = coroutine_suspended;
                            i3 = i2;
                            arrayList.add(new HeartRateRecord(instantOfEpochMilli3, offset2, instantOfEpochMilli4, offset2, CollectionsKt.listOf(new HeartRateRecord.Sample(instantOfEpochMilli3, ((HeartRate) list.get(i9)).getHeartRateValue())), new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(((HeartRate) list.get(i9)).getDataCreatedTimestamp()), System.currentTimeMillis(), null, 0, 103, null)));
                        }
                        if (i9 == progressionLastElement) {
                            break;
                        }
                        i9 += 60;
                        commonBackBean = commonBackBean2;
                        coroutine_suspended = obj2;
                        i2 = i3;
                        i8 = 300;
                    }
                } else {
                    commonBackBean2 = commonBackBean;
                    obj2 = coroutine_suspended;
                    i3 = i2;
                }
            }
            f2b.o(TAG, "insert heart rate data to HC");
            c11401.L$0 = healthConnectClient8;
            c11401.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            c11401.L$2 = SpillingKt.nullOutSpilledVariable(commonBackBean2);
            c11401.L$3 = list;
            c11401.L$4 = SpillingKt.nullOutSpilledVariable(arrayList);
            j8 = j6;
            c11401.J$0 = j8;
            c11401.J$1 = j4;
            c11401.J$2 = timestamp;
            int i10 = i3;
            c11401.I$0 = i10;
            c11401.label = 2;
            obj = obj2;
            if (healthConnectClient8.insertRecords(arrayList, c11401) == obj) {
                return obj;
            }
            size = i10;
            healthConnectClient3 = healthConnectClient8;
            size = list.size();
            timestamp = ((HeartRate) list.get(list.size() - 1)).getTimestamp();
            f2b.o(TAG, "updateDs, time:" + timestamp);
            MultiProgressDataStoreRepository.Companion companion2 = MultiProgressDataStoreRepository.INSTANCE;
            Context contextA2 = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA2, "getAppContext(...)");
            companion2.a(contextA2, "hearth_connect_sp").s("1008", timestamp);
            HealthConnectClient healthConnectClient722 = healthConnectClient3;
            C11401 c11401322 = c11401;
            j5 = timestamp;
            j3 = j8;
            i = size;
            healthConnectClient2 = healthConnectClient722;
            if (i < 5000) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:12|82|13|14|80|61|62|84|63|64|(2:77|78)(3:79|22|(2:24|60)(3:25|26|(2:28|29)(2:30|(2:32|33)(21:34|(4:37|(3:41|51|94)(5:44|(1:46)(1:48)|47|49|93)|50|35)|92|52|86|53|54|88|55|56|90|57|58|(1:95)|80|61|62|84|63|64|(0)(0)))))) */
    /* JADX WARN: Can't wrap try/catch for region: R(21:34|(4:37|(3:41|51|94)(5:44|(1:46)(1:48)|47|49|93)|50|35)|92|52|86|53|54|88|55|56|90|57|58|(1:95)|80|61|62|84|63|64|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:12|(3:82|13|14)|80|61|62|84|63|64|(2:77|78)(3:79|22|(2:24|60)(3:25|26|(2:28|29)(2:30|(2:32|33)(21:34|(4:37|(3:41|51|94)(5:44|(1:46)(1:48)|47|49|93)|50|35)|92|52|86|53|54|88|55|56|90|57|58|(1:95)|80|61|62|84|63|64|(0)(0)))))) */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x026d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x026f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0272, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0273, code lost:
    
        r9 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0276, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0277, code lost:
    
        r9 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x027b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x027c, code lost:
    
        r9 = r16;
        r4 = r17;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0246 -> B:80:0x0249). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0282 -> B:64:0x0261). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object insertRestHR(long j, long j2, HealthConnectClient healthConnectClient, Continuation<? super Unit> continuation) {
        C11411 c11411;
        long j3;
        long j4;
        HealthConnectClient healthConnectClient2;
        C11411 c114112;
        int i;
        long j5;
        long j6;
        long jA;
        Object obj;
        HealthConnectClient healthConnectClient3;
        long j7;
        int size;
        long j8;
        DataReadOption dataReadOption;
        CommonBackBean commonBackBean;
        Object objC;
        if (continuation instanceof C11411) {
            c11411 = (C11411) continuation;
            int i2 = c11411.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c11411.label = i2 - Integer.MIN_VALUE;
            } else {
                c11411 = new C11411(continuation);
            }
        }
        Object obj2 = c11411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c11411.label;
        int i4 = 5000;
        int i5 = 0;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            j3 = j;
            j4 = j2;
            healthConnectClient2 = healthConnectClient;
            c114112 = c11411;
            i = 0;
            j5 = j3;
            dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
            dataReadOption.setStartTime(j5);
            dataReadOption.setEndTime(j4);
            dataReadOption.setDataTable(1009);
            dataReadOption.setGroupUnitType(4);
            dataReadOption.setSortOrder(i5);
            dataReadOption.setCount(i4);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            c114112.L$0 = healthConnectClient2;
            c114112.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            c114112.L$2 = null;
            c114112.L$3 = null;
            c114112.L$4 = null;
            c114112.L$5 = null;
            c114112.L$6 = null;
            c114112.J$0 = j3;
            c114112.J$1 = j4;
            c114112.J$2 = j5;
            c114112.I$0 = i;
            c114112.label = 1;
            objC = qeh.c(sportHealthData, c114112);
            if (objC != coroutine_suspended) {
            }
        } else if (i3 == 1) {
            size = c11411.I$0;
            long j9 = c11411.J$2;
            long j10 = c11411.J$1;
            long j11 = c11411.J$0;
            dataReadOption = (DataReadOption) c11411.L$1;
            HealthConnectClient healthConnectClient4 = (HealthConnectClient) c11411.L$0;
            ResultKt.throwOnFailure(obj2);
            j8 = j11;
            j6 = j10;
            jA = j9;
            healthConnectClient3 = healthConnectClient4;
            Intrinsics.checkNotNullExpressionValue(obj2, "awaitOnce(...)");
            commonBackBean = (CommonBackBean) obj2;
            if (commonBackBean.getObj() != null) {
            }
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            size = c11411.I$0;
            jA = c11411.J$2;
            j6 = c11411.J$1;
            long j12 = c11411.J$0;
            List list = (List) c11411.L$3;
            healthConnectClient3 = (HealthConnectClient) c11411.L$0;
            try {
                ResultKt.throwOnFailure(obj2);
                obj = coroutine_suspended;
                j7 = j12;
            } catch (Exception e) {
                Exception e2 = e;
                obj = coroutine_suspended;
                j7 = j12;
                f2b.g(TAG, "insert rest hr e:" + e2.getMessage());
                long j13 = j6;
                c114112 = c11411;
                j5 = jA;
                j4 = j13;
                i = size;
                healthConnectClient2 = healthConnectClient3;
                j3 = j7;
                if (i < 5000) {
                }
            }
            size = list.size();
            jA = h55.a(((HeartRateDataStat) list.get(list.size() - 1)).getDate());
            long j132 = j6;
            c114112 = c11411;
            j5 = jA;
            j4 = j132;
            i = size;
            healthConnectClient2 = healthConnectClient3;
            j3 = j7;
            if (i < 5000) {
                return Unit.INSTANCE;
            }
            i4 = 5000;
            coroutine_suspended = obj;
            i5 = 0;
            dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
            dataReadOption.setStartTime(j5);
            dataReadOption.setEndTime(j4);
            dataReadOption.setDataTable(1009);
            dataReadOption.setGroupUnitType(4);
            dataReadOption.setSortOrder(i5);
            dataReadOption.setCount(i4);
            ocd<CommonBackBean> sportHealthData2 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData2, "readSportHealthData(...)");
            c114112.L$0 = healthConnectClient2;
            c114112.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            c114112.L$2 = null;
            c114112.L$3 = null;
            c114112.L$4 = null;
            c114112.L$5 = null;
            c114112.L$6 = null;
            c114112.J$0 = j3;
            c114112.J$1 = j4;
            c114112.J$2 = j5;
            c114112.I$0 = i;
            c114112.label = 1;
            objC = qeh.c(sportHealthData2, c114112);
            if (objC != coroutine_suspended) {
                return coroutine_suspended;
            }
            j8 = j3;
            healthConnectClient3 = healthConnectClient2;
            size = i;
            long j14 = j5;
            obj2 = objC;
            c11411 = c114112;
            j6 = j4;
            jA = j14;
            Intrinsics.checkNotNullExpressionValue(obj2, "awaitOnce(...)");
            commonBackBean = (CommonBackBean) obj2;
            if (commonBackBean.getObj() != null) {
                f2b.o(TAG, "insertRestHR back bean is null");
                return Unit.INSTANCE;
            }
            Object obj3 = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.HeartRateDataStat>");
            list = (List) obj3;
            if (list.isEmpty()) {
                f2b.o(TAG, "insertRestHR data is empty");
                return Unit.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            Instant instant = null;
            ZoneOffset zoneOffset = null;
            while (it.hasNext()) {
                HeartRateDataStat heartRateDataStat = (HeartRateDataStat) it.next();
                if (heartRateDataStat.getRestHeartRate() <= 0 || heartRateDataStat.getRestHeartRate() > 300 || h55.a(heartRateDataStat.getDate()) > System.currentTimeMillis()) {
                    commonBackBean = commonBackBean;
                    dataReadOption = dataReadOption;
                    it = it;
                    coroutine_suspended = coroutine_suspended;
                } else {
                    Instant instantOfEpochMilli = Instant.ofEpochMilli(h55.a(heartRateDataStat.getDate()));
                    Intrinsics.checkNotNullExpressionValue(instantOfEpochMilli, "ofEpochMilli(...)");
                    String timezone = heartRateDataStat.getTimezone();
                    CommonBackBean commonBackBean2 = commonBackBean;
                    Intrinsics.checkNotNullExpressionValue(timezone, "getTimezone(...)");
                    Object obj4 = coroutine_suspended;
                    DataReadOption dataReadOption2 = dataReadOption;
                    Iterator it2 = it;
                    ZoneOffset zoneOffsetOf = StringsKt.startsWith$default(timezone, "+", false, 2, (Object) null) ? ZoneOffset.of(heartRateDataStat.getTimezone()) : ZoneId.of(heartRateDataStat.getTimezone()).getRules().getOffset(instantOfEpochMilli);
                    arrayList.add(new RestingHeartRateRecord(instantOfEpochMilli, zoneOffsetOf, heartRateDataStat.getRestHeartRate(), new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(h55.a(heartRateDataStat.getDate())), System.currentTimeMillis(), null, 0, 103, null)));
                    commonBackBean = commonBackBean2;
                    dataReadOption = dataReadOption2;
                    it = it2;
                    coroutine_suspended = obj4;
                    instant = instantOfEpochMilli;
                    zoneOffset = zoneOffsetOf;
                }
            }
            CommonBackBean commonBackBean3 = commonBackBean;
            Object obj5 = coroutine_suspended;
            DataReadOption dataReadOption3 = dataReadOption;
            f2b.o(TAG, "insert rest heart rate data to HC");
            c11411.L$0 = healthConnectClient3;
            c11411.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOption3);
            c11411.L$2 = SpillingKt.nullOutSpilledVariable(commonBackBean3);
            c11411.L$3 = list;
            c11411.L$4 = SpillingKt.nullOutSpilledVariable(arrayList);
            c11411.L$5 = SpillingKt.nullOutSpilledVariable(instant);
            c11411.L$6 = SpillingKt.nullOutSpilledVariable(zoneOffset);
            j7 = j8;
            c11411.J$0 = j7;
            c11411.J$1 = j6;
            c11411.J$2 = jA;
            c11411.I$0 = size;
            c11411.label = 2;
            Object objInsertRecords = healthConnectClient3.insertRecords(arrayList, c11411);
            obj = obj5;
            if (objInsertRecords == obj) {
                return obj;
            }
            size = list.size();
            jA = h55.a(((HeartRateDataStat) list.get(list.size() - 1)).getDate());
            long j1322 = j6;
            c114112 = c11411;
            j5 = jA;
            j4 = j1322;
            i = size;
            healthConnectClient2 = healthConnectClient3;
            j3 = j7;
            if (i < 5000) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ca, code lost:
    
        if (r9.insertRestHR(r10, r12, r14, r15) != r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.heytap.health.dataShare.healthconnect.data.IHCDataStore
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object insert(@NotNull HealthConnectClient healthConnectClient, long j, long j2, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        HealthConnectClient healthConnectClient2;
        long j3;
        long j4;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object grantedPermissions = anonymousClass12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass12.label;
        try {
        } catch (Exception e) {
            f2b.g(TAG, "get granted permissions e:" + e.getMessage());
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(grantedPermissions);
            PermissionController permissionController = healthConnectClient.getPermissionController();
            anonymousClass12.L$0 = healthConnectClient;
            anonymousClass12.J$0 = j;
            anonymousClass12.J$1 = j2;
            anonymousClass12.label = 1;
            grantedPermissions = permissionController.getGrantedPermissions(anonymousClass12);
            if (grantedPermissions == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i2 == 1) {
            j2 = anonymousClass12.J$1;
            j = anonymousClass12.J$0;
            healthConnectClient = (HealthConnectClient) anonymousClass12.L$0;
            ResultKt.throwOnFailure(grantedPermissions);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(grantedPermissions);
                return Unit.INSTANCE;
            }
            long j5 = anonymousClass12.J$1;
            long j6 = anonymousClass12.J$0;
            healthConnectClient2 = (HealthConnectClient) anonymousClass12.L$0;
            ResultKt.throwOnFailure(grantedPermissions);
            j4 = j5;
            j3 = j6;
            anonymousClass12.L$0 = SpillingKt.nullOutSpilledVariable(healthConnectClient2);
            anonymousClass12.J$0 = j3;
            anonymousClass12.J$1 = j4;
            anonymousClass12.label = 3;
        }
        if (!((Set) grantedPermissions).containsAll(permissions)) {
            f2b.o(TAG, "insert permissions not granted");
            return Unit.INSTANCE;
        }
        healthConnectClient2 = healthConnectClient;
        j3 = j;
        j4 = j2;
        f2b.o(TAG, "fetch heart rate data begin");
        anonymousClass12.L$0 = healthConnectClient2;
        anonymousClass12.J$0 = j3;
        anonymousClass12.J$1 = j4;
        anonymousClass12.label = 2;
        if (this.insertHeartRate(j3, j4, healthConnectClient2, anonymousClass12) != coroutine_suspended) {
            anonymousClass12.L$0 = SpillingKt.nullOutSpilledVariable(healthConnectClient2);
            anonymousClass12.J$0 = j3;
            anonymousClass12.J$1 = j4;
            anonymousClass12.label = 3;
        }
        return coroutine_suspended;
    }
}
