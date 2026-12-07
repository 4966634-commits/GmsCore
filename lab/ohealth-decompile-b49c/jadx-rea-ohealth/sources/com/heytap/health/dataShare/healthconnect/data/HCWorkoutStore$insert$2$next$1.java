package com.heytap.health.dataShare.healthconnect.data;

import androidx.health.connect.client.HealthConnectClient;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.health.dataShare.healthconnect.data.SyncWorkoutDataToHC;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.dataShare.healthconnect.data.HCWorkoutStore$insert$2$next$1", f = "HCWorkoutStore.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class HCWorkoutStore$insert$2$next$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<OneTimeSport> $dataList;
    final /* synthetic */ long $endTimestamp;
    final /* synthetic */ HealthConnectClient $healthConnectClient;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HCWorkoutStore$insert$2$next$1(HealthConnectClient healthConnectClient, List<? extends OneTimeSport> list, long j, Continuation<? super HCWorkoutStore$insert$2$next$1> continuation) {
        super(2, continuation);
        this.$healthConnectClient = healthConnectClient;
        this.$dataList = list;
        this.$endTimestamp = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HCWorkoutStore$insert$2$next$1(this.$healthConnectClient, this.$dataList, this.$endTimestamp, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SyncWorkoutDataToHC.Companion companion = SyncWorkoutDataToHC.INSTANCE;
            HealthConnectClient healthConnectClient = this.$healthConnectClient;
            List<OneTimeSport> list = this.$dataList;
            long j = this.$endTimestamp;
            this.label = 1;
            if (companion.syncWorkoutToHc(healthConnectClient, list, j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HCWorkoutStore$insert$2$next$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
