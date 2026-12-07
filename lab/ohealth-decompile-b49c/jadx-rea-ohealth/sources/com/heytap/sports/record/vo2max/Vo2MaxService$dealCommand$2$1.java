package com.heytap.sports.record.vo2max;

import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.health.vo2.para.Output;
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
@DebugMetadata(c = "com.heytap.sports.record.vo2max.Vo2MaxService$dealCommand$2$1", f = "Vo2MaxService.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class Vo2MaxService$dealCommand$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $recordId;
    final /* synthetic */ int $startId;
    int label;
    final /* synthetic */ Vo2MaxService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Vo2MaxService$dealCommand$2$1(String str, Vo2MaxService vo2MaxService, int i, Continuation<? super Vo2MaxService$dealCommand$2$1> continuation) {
        super(2, continuation);
        this.$recordId = str;
        this.this$0 = vo2MaxService;
        this.$startId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Vo2MaxService$dealCommand$2$1(this.$recordId, this.this$0, this.$startId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Vo2MaxUtil vo2MaxUtil = Vo2MaxUtil.a;
            String str = this.$recordId;
            this.label = 1;
            obj = vo2MaxUtil.H(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        OneTimeSport oneTimeSport = (OneTimeSport) obj;
        if (oneTimeSport == null) {
            this.this$0.stopSelf(this.$startId);
            return Unit.INSTANCE;
        }
        Vo2MaxService vo2MaxService = this.this$0;
        Output outputZ = vo2MaxService.z(oneTimeSport, vo2MaxService.mChecksumStr);
        if (outputZ != null) {
            this.this$0.L(this.$recordId, outputZ);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((Vo2MaxService$dealCommand$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
