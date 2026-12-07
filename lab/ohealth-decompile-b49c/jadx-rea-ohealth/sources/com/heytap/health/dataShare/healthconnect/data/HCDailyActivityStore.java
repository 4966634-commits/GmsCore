package com.heytap.health.dataShare.healthconnect.data;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.PermissionController;
import androidx.health.connect.client.permission.HealthPermission;
import androidx.health.connect.client.records.StepsRecord;
import androidx.health.connect.client.records.TotalCaloriesBurnedRecord;
import androidx.health.connect.client.units.Energy;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.option.DataReadOption;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.yv0;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/heytap/health/dataShare/healthconnect/data/HCDailyActivityStore;", "Lcom/heytap/health/dataShare/healthconnect/data/IHCDataStore;", "<init>", "()V", "insert", "", "healthConnectClient", "Landroidx/health/connect/client/HealthConnectClient;", "startTimestamp", "", "endTimestamp", "(Landroidx/health/connect/client/HealthConnectClient;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HCDailyActivityStore implements IHCDataStore {
    public static final int $stable = 0;

    @NotNull
    private static final Set<String> permissions;

    @NotNull
    private static final String TAG = "HC_HCDailyActivityStore";

    @NotNull
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(new CoroutineName(TAG)));

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.healthconnect.data.HCDailyActivityStore", f = "HCDailyActivityStore.kt", i = {0, 0, 0}, l = {63}, m = "insert", n = {"healthConnectClient", "startTimestamp", "endTimestamp"}, s = {"L$0", "J$0", "J$1"})
    /* renamed from: com.heytap.health.dataShare.healthconnect.data.HCDailyActivityStore$insert$1, reason: invalid class name */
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
            return HCDailyActivityStore.this.insert(null, 0L, 0L, this);
        }
    }

    static {
        HealthPermission.Companion companion = HealthPermission.INSTANCE;
        permissions = SetsKt.setOf((Object[]) new String[]{companion.getWritePermission(Reflection.getOrCreateKotlinClass(StepsRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(TotalCaloriesBurnedRecord.class))});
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
        f2b.o(TAG, "fetch daily activity data begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setReadSportMode(-2);
        dataReadOption.setDataTable(1001);
        dataReadOption.setAggregateType(107);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).subscribe(new yv0<CommonBackBean>() { // from class: com.heytap.health.dataShare.healthconnect.data.HCDailyActivityStore.insert.2
            @Override // com.oplus.aiunit.vision.yv0
            public void next(CommonBackBean result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (result.getObj() == null) {
                    f2b.o(HCDailyActivityStore.TAG, "fetched null");
                    return;
                }
                Object obj = result.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.SportDataDetail>");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (SportDataDetail sportDataDetail : (List) obj) {
                    Instant instantOfEpochMilli = Instant.ofEpochMilli(sportDataDetail.getStartTimestamp());
                    Instant instantOfEpochMilli2 = Instant.ofEpochMilli(sportDataDetail.getTimestamp());
                    String timezone = sportDataDetail.getTimezone();
                    Intrinsics.checkNotNullExpressionValue(timezone, "getTimezone(...)");
                    ZoneOffset zoneOffsetOf = StringsKt.startsWith$default(timezone, "+", false, 2, (Object) null) ? ZoneOffset.of(sportDataDetail.getTimezone()) : ZoneId.of(sportDataDetail.getTimezone()).getRules().getOffset(instantOfEpochMilli2);
                    int steps = sportDataDetail.getSteps();
                    if (1 <= steps && steps < 1000001) {
                        long steps2 = sportDataDetail.getSteps();
                        Intrinsics.checkNotNull(instantOfEpochMilli);
                        Intrinsics.checkNotNull(instantOfEpochMilli2);
                        arrayList.add(new StepsRecord(instantOfEpochMilli, zoneOffsetOf, instantOfEpochMilli2, zoneOffsetOf, steps2, new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(sportDataDetail.getStartTimestamp()), System.currentTimeMillis(), null, 0, 103, null)));
                    }
                    long calories = sportDataDetail.getCalories();
                    if (1 <= calories && calories < 1000000001) {
                        Energy energyCalories = Energy.INSTANCE.calories(sportDataDetail.getCalories());
                        Intrinsics.checkNotNull(instantOfEpochMilli);
                        Intrinsics.checkNotNull(instantOfEpochMilli2);
                        arrayList2.add(new TotalCaloriesBurnedRecord(instantOfEpochMilli, zoneOffsetOf, instantOfEpochMilli2, zoneOffsetOf, energyCalories, new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(sportDataDetail.getStartTimestamp()), System.currentTimeMillis(), null, 0, 103, null)));
                    }
                }
                BuildersKt__Builders_commonKt.launch$default(HCDailyActivityStore.scope, null, null, new HCDailyActivityStore$insert$2$next$1(healthConnectClient, arrayList, arrayList2, j2, null), 3, null);
            }
        });
        return Unit.INSTANCE;
    }
}
