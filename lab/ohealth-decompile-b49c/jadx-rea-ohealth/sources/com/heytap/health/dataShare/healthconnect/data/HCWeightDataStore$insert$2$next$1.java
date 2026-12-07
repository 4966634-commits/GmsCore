package com.heytap.health.dataShare.healthconnect.data;

import android.content.Context;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.records.WeightRecord;
import com.heytap.health.base.sp.MultiProgressDataStoreRepository;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.dataShare.healthconnect.data.HCWeightDataStore$insert$2$next$1", f = "HCWeightDataStore.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class HCWeightDataStore$insert$2$next$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTimestamp;
    final /* synthetic */ HealthConnectClient $healthConnectClient;
    final /* synthetic */ List<WeightRecord> $records;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HCWeightDataStore$insert$2$next$1(HealthConnectClient healthConnectClient, List<WeightRecord> list, long j, Continuation<? super HCWeightDataStore$insert$2$next$1> continuation) {
        super(2, continuation);
        this.$healthConnectClient = healthConnectClient;
        this.$records = list;
        this.$endTimestamp = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HCWeightDataStore$insert$2$next$1(this.$healthConnectClient, this.$records, this.$endTimestamp, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                f2b.o("HC_HCWeightDataStore", "insert weight data to HC");
                HealthConnectClient healthConnectClient = this.$healthConnectClient;
                List<WeightRecord> list = this.$records;
                this.label = 1;
                if (healthConnectClient.insertRecords(list, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            f2b.o("HC_HCWeightDataStore", "updateDs, time:" + this.$endTimestamp);
            MultiProgressDataStoreRepository.Companion companion = MultiProgressDataStoreRepository.INSTANCE;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            companion.a(contextA, "hearth_connect_sp").s("1021", this.$endTimestamp);
        } catch (Exception e) {
            f2b.g("HC_HCWeightDataStore", "insert e:" + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HCWeightDataStore$insert$2$next$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
