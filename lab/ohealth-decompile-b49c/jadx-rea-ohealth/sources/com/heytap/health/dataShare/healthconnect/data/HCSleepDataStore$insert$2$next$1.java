package com.heytap.health.dataShare.healthconnect.data;

import android.content.Context;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.records.Record;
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
@DebugMetadata(c = "com.heytap.health.dataShare.healthconnect.data.HCSleepDataStore$insert$2$next$1", f = "HCSleepDataStore.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class HCSleepDataStore$insert$2$next$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTimestamp;
    final /* synthetic */ HealthConnectClient $healthConnectClient;
    final /* synthetic */ List<Record> $sleepSessionRecordList;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HCSleepDataStore$insert$2$next$1(List<Record> list, HealthConnectClient healthConnectClient, long j, Continuation<? super HCSleepDataStore$insert$2$next$1> continuation) {
        super(2, continuation);
        this.$sleepSessionRecordList = list;
        this.$healthConnectClient = healthConnectClient;
        this.$endTimestamp = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HCSleepDataStore$insert$2$next$1(this.$sleepSessionRecordList, this.$healthConnectClient, this.$endTimestamp, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                f2b.o("HC_HCSleepDataStore", "insert sleep data to HC, size:" + this.$sleepSessionRecordList.size());
                HealthConnectClient healthConnectClient = this.$healthConnectClient;
                List<Record> list = this.$sleepSessionRecordList;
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
            f2b.o("HC_HCSleepDataStore", "updateDs, time:" + this.$endTimestamp);
            MultiProgressDataStoreRepository.Companion companion = MultiProgressDataStoreRepository.INSTANCE;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            companion.a(contextA, "hearth_connect_sp").s("1052", this.$endTimestamp);
        } catch (Exception e) {
            f2b.g("HC_HCSleepDataStore", "insert e:" + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HCSleepDataStore$insert$2$next$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
