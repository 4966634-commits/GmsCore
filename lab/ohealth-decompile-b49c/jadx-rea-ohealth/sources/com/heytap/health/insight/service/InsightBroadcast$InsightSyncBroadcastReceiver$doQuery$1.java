package com.heytap.health.insight.service;

import android.os.IBinder;
import android.os.RemoteException;
import com.oplus.aiunit.vision.f2b;
import com.oplus.health.apiprovider.ClientManager;
import insight.IInsightQueryService;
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
@DebugMetadata(c = "com.heytap.health.insight.service.InsightBroadcast$InsightSyncBroadcastReceiver$doQuery$1", f = "InsightBroadcast.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InsightBroadcast$InsightSyncBroadcastReceiver$doQuery$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $needDelay;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsightBroadcast$InsightSyncBroadcastReceiver$doQuery$1(boolean z, Continuation<? super InsightBroadcast$InsightSyncBroadcastReceiver$doQuery$1> continuation) {
        super(2, continuation);
        this.$needDelay = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InsightBroadcast$InsightSyncBroadcastReceiver$doQuery$1(this.$needDelay, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f2b.o("InsightBroadcast", "doQuery " + this.$needDelay);
        try {
            IInsightQueryService iInsightQueryService = (IInsightQueryService) ClientManager.getInstance().getBuildService("insight_query_provider", new ClientManager.a() { // from class: com.oplus.aiunit.vision.o8a
                @Override // com.oplus.health.apiprovider.ClientManager.a
                public final Object a(IBinder iBinder) {
                    return IInsightQueryService.Stub.asInterface(iBinder);
                }
            });
            if (iInsightQueryService != null) {
                f2b.o("InsightBroadcast", "doQuery call service query");
                iInsightQueryService.query(this.$needDelay);
            } else {
                f2b.g("InsightBroadcast", "doQuery obtain service error");
            }
        } catch (RemoteException e) {
            f2b.g("InsightBroadcast", "doQuery " + this.$needDelay + ", error:" + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InsightBroadcast$InsightSyncBroadcastReceiver$doQuery$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
