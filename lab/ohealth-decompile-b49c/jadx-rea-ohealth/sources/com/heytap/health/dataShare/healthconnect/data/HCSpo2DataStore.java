package com.heytap.health.dataShare.healthconnect.data;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.PermissionController;
import androidx.health.connect.client.permission.HealthPermission;
import androidx.health.connect.client.records.OxygenSaturationRecord;
import androidx.health.connect.client.units.Percentage;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/heytap/health/dataShare/healthconnect/data/HCSpo2DataStore;", "Lcom/heytap/health/dataShare/healthconnect/data/IHCDataStore;", "<init>", "()V", "insert", "", "healthConnectClient", "Landroidx/health/connect/client/HealthConnectClient;", "startTimestamp", "", "endTimestamp", "(Landroidx/health/connect/client/HealthConnectClient;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HCSpo2DataStore implements IHCDataStore {
    public static final int $stable = 0;

    @NotNull
    private static final String TAG = "HC_HCSpo2DataStore";

    @NotNull
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(new CoroutineName(TAG)));

    @NotNull
    private static final Set<String> permissions = SetsKt.setOf(HealthPermission.INSTANCE.getWritePermission(Reflection.getOrCreateKotlinClass(OxygenSaturationRecord.class)));

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.healthconnect.data.HCSpo2DataStore", f = "HCSpo2DataStore.kt", i = {0, 0, 0}, l = {58}, m = "insert", n = {"healthConnectClient", "startTimestamp", "endTimestamp"}, s = {"L$0", "J$0", "J$1"})
    /* renamed from: com.heytap.health.dataShare.healthconnect.data.HCSpo2DataStore$insert$1, reason: invalid class name */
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
            return HCSpo2DataStore.this.insert(null, 0L, 0L, this);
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
        f2b.o(TAG, "fetch spo2 data begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1014);
        dataReadOption.setReadHealthDataType(10);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).subscribe(new yv0<CommonBackBean>() { // from class: com.heytap.health.dataShare.healthconnect.data.HCSpo2DataStore.insert.2
            @Override // com.oplus.aiunit.vision.yv0
            public void next(CommonBackBean result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (result.getObj() == null) {
                    f2b.o(HCSpo2DataStore.TAG, "fetched null");
                    return;
                }
                Object obj = result.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation>");
                ArrayList arrayList = new ArrayList();
                for (BloodOxygenSaturation bloodOxygenSaturation : (List) obj) {
                    if (bloodOxygenSaturation.getBloodOxygenSaturationValue() > 0 && bloodOxygenSaturation.getBloodOxygenSaturationValue() <= 100 && bloodOxygenSaturation.getDataCreatedTimestamp() <= System.currentTimeMillis()) {
                        Instant instantOfEpochMilli = Instant.ofEpochMilli(bloodOxygenSaturation.getDataCreatedTimestamp());
                        ZoneOffset offset = ZoneId.systemDefault().getRules().getOffset(instantOfEpochMilli);
                        Intrinsics.checkNotNull(instantOfEpochMilli);
                        arrayList.add(new OxygenSaturationRecord(instantOfEpochMilli, offset, new Percentage(bloodOxygenSaturation.getBloodOxygenSaturationValue()), new androidx.health.connect.client.records.metadata.Metadata(null, null, null, String.valueOf(bloodOxygenSaturation.getDataCreatedTimestamp()), System.currentTimeMillis(), null, 0, 103, null)));
                    }
                }
                BuildersKt__Builders_commonKt.launch$default(HCSpo2DataStore.scope, null, null, new HCSpo2DataStore$insert$2$next$1(healthConnectClient, arrayList, j2, null), 3, null);
            }
        });
        return Unit.INSTANCE;
    }
}
