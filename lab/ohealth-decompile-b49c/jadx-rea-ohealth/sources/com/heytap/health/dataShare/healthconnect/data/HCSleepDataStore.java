package com.heytap.health.dataShare.healthconnect.data;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.PermissionController;
import androidx.health.connect.client.permission.HealthPermission;
import androidx.health.connect.client.records.SleepSessionRecord;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayFrgData;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.heytap.databaseengine.model.sleepdaystat.SleepPiece;
import com.heytap.databaseengine.option.DataReadOption;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.yv0;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/dataShare/healthconnect/data/HCSleepDataStore;", "Lcom/heytap/health/dataShare/healthconnect/data/IHCDataStore;", "<init>", "()V", "insert", "", "healthConnectClient", "Landroidx/health/connect/client/HealthConnectClient;", "startTimestamp", "", "endTimestamp", "(Landroidx/health/connect/client/HealthConnectClient;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateSleepStages", "", "Landroidx/health/connect/client/records/SleepSessionRecord$Stage;", "data", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayFrgData;", "getStage", "", "sleepType", "Companion", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHCSleepDataStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HCSleepDataStore.kt\ncom/heytap/health/dataShare/healthconnect/data/HCSleepDataStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,154:1\n1056#2:155\n1869#2,2:156\n*S KotlinDebug\n*F\n+ 1 HCSleepDataStore.kt\ncom/heytap/health/dataShare/healthconnect/data/HCSleepDataStore\n*L\n129#1:155\n129#1:156,2\n*E\n"})
/* loaded from: classes10.dex */
public final class HCSleepDataStore implements IHCDataStore {
    public static final int $stable = 0;

    @NotNull
    private static final String TAG = "HC_HCSleepDataStore";

    @NotNull
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(new CoroutineName(TAG)));

    @NotNull
    private static final Set<String> permissions = SetsKt.setOf(HealthPermission.INSTANCE.getWritePermission(Reflection.getOrCreateKotlinClass(SleepSessionRecord.class)));

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.healthconnect.data.HCSleepDataStore", f = "HCSleepDataStore.kt", i = {0, 0, 0}, l = {59}, m = "insert", n = {"healthConnectClient", "startTimestamp", "endTimestamp"}, s = {"L$0", "J$0", "J$1"})
    /* renamed from: com.heytap.health.dataShare.healthconnect.data.HCSleepDataStore$insert$1, reason: invalid class name */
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
            return HCSleepDataStore.this.insert(null, 0L, 0L, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<SleepSessionRecord.Stage> generateSleepStages(SleepDayFrgData data) {
        ArrayList arrayList = new ArrayList();
        if (data.getSleepUnitDataList().isEmpty()) {
            return arrayList;
        }
        for (SleepPiece sleepPiece : CollectionsKt.sortedWith(data.getSleepUnitDataList(), new Comparator() { // from class: com.heytap.health.dataShare.healthconnect.data.HCSleepDataStore$generateSleepStages$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((SleepPiece) t).getStartTimestamp()), Long.valueOf(((SleepPiece) t2).getStartTimestamp()));
            }
        })) {
            Instant instantOfEpochMilli = Instant.ofEpochMilli(sleepPiece.getStartTimestamp());
            Intrinsics.checkNotNullExpressionValue(instantOfEpochMilli, "ofEpochMilli(...)");
            Instant instantOfEpochMilli2 = Instant.ofEpochMilli(sleepPiece.getTimestamp());
            Intrinsics.checkNotNullExpressionValue(instantOfEpochMilli2, "ofEpochMilli(...)");
            arrayList.add(new SleepSessionRecord.Stage(instantOfEpochMilli, instantOfEpochMilli2, getStage(sleepPiece.getSleepType())));
        }
        f2b.o(TAG, "sleepStage size:" + arrayList.size() + ", date:" + data.getDate());
        return arrayList;
    }

    private final int getStage(int sleepType) {
        switch (sleepType) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 5;
            case 3:
                return 6;
            case 4:
                return 4;
            case 5:
                return 1;
            case 6:
                return 3;
            default:
                return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.dataShare.healthconnect.data.IHCDataStore
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object insert(@NotNull final HealthConnectClient healthConnectClient, long j, final long j2, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object grantedPermissions = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(grantedPermissions);
                PermissionController permissionController = healthConnectClient.getPermissionController();
                anonymousClass1.L$0 = healthConnectClient;
                anonymousClass1.J$0 = j;
                anonymousClass1.J$1 = j2;
                anonymousClass1.label = 1;
                grantedPermissions = permissionController.getGrantedPermissions(anonymousClass1);
                if (grantedPermissions == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = anonymousClass1.J$1;
                j = anonymousClass1.J$0;
                healthConnectClient = (HealthConnectClient) anonymousClass1.L$0;
                ResultKt.throwOnFailure(grantedPermissions);
            }
            if (!((Set) grantedPermissions).containsAll(permissions)) {
                f2b.o(TAG, "insert permissions not granted");
                return Unit.INSTANCE;
            }
        } catch (Exception e) {
            f2b.g(TAG, "get granted permissions e:" + e.getMessage());
        }
        f2b.o(TAG, "fetch sleep data begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1052);
        dataReadOption.setSortOrder(0);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).subscribe(new yv0<CommonBackBean>() { // from class: com.heytap.health.dataShare.healthconnect.data.HCSleepDataStore.insert.2
            @Override // com.oplus.aiunit.vision.yv0
            public void next(CommonBackBean result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (result.getObj() == null) {
                    f2b.o(HCSleepDataStore.TAG, "fetched null");
                    return;
                }
                Object obj = result.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                List list = (List) obj;
                ArrayList<SleepDayStat> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (Object obj2 : list) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.heytap.databaseengine.model.sleepdaystat.SleepDayStat");
                    arrayList.add((SleepDayStat) obj2);
                }
                ArrayList arrayList2 = new ArrayList();
                for (SleepDayStat sleepDayStat : arrayList) {
                    if (!sleepDayStat.getSleepDayFrgDataList().isEmpty()) {
                        for (SleepDayFrgData sleepDayFrgData : sleepDayStat.getSleepDayFrgDataList()) {
                            Instant instantOfEpochMilli = Instant.ofEpochMilli(sleepDayFrgData.getSleepInTime());
                            Instant instantOfEpochMilli2 = Instant.ofEpochMilli(sleepDayFrgData.getSleepOutTime());
                            ZoneOffset offset = ZoneId.systemDefault().getRules().getOffset(instantOfEpochMilli2);
                            Intrinsics.checkNotNull(instantOfEpochMilli);
                            Intrinsics.checkNotNull(instantOfEpochMilli2);
                            arrayList2.add(new SleepSessionRecord(instantOfEpochMilli, offset, instantOfEpochMilli2, offset, null, null, HCSleepDataStore.this.generateSleepStages(sleepDayFrgData), new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(sleepDayFrgData.getSleepInTime()), System.currentTimeMillis(), null, 0, 103, null), 48, null));
                        }
                    }
                }
                BuildersKt__Builders_commonKt.launch$default(HCSleepDataStore.scope, null, null, new HCSleepDataStore$insert$2$next$1(arrayList2, healthConnectClient, j2, null), 3, null);
            }
        });
        return Unit.INSTANCE;
    }
}
