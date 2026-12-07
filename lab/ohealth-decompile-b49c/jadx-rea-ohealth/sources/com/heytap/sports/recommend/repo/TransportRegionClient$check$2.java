package com.heytap.sports.recommend.repo;

import android.os.RemoteException;
import com.heytap.sports.recommend.service.AiCoachRegionState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/sports/recommend/service/AiCoachRegionState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.repo.TransportRegionClient$check$2", f = "TransportRegionClient.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class TransportRegionClient$check$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AiCoachRegionState>, Object> {
    final /* synthetic */ String $accountCountry;
    final /* synthetic */ String $requestScope;
    int label;
    final /* synthetic */ TransportRegionClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransportRegionClient$check$2(TransportRegionClient transportRegionClient, String str, String str2, Continuation<? super TransportRegionClient$check$2> continuation) {
        super(2, continuation);
        this.this$0 = transportRegionClient;
        this.$accountCountry = str;
        this.$requestScope = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransportRegionClient$check$2(this.this$0, this.$accountCountry, this.$requestScope, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws RemoteException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        TransportRegionClient transportRegionClient = this.this$0;
        String str = this.$accountCountry;
        String str2 = this.$requestScope;
        this.label = 1;
        Object objD = transportRegionClient.d(str, str2, this);
        return objD == coroutine_suspended ? coroutine_suspended : objD;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AiCoachRegionState> continuation) {
        return ((TransportRegionClient$check$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
