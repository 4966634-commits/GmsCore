package com.heytap.health.sleep.snore.arithmetic;

import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.ocd;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a \u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u0003 \u0004*\u000f\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u0003\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengine/model/UserInfo;", "Lkotlin/jvm/internal/EnhancedNullability;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/ocd;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$1$1$userInfo$1", f = "OsaProcess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class OsaProcess$calculate2$1$1$result$1$1$1$userInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ocd<UserInfo>>, Object> {
    int label;
    final /* synthetic */ OsaProcess this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OsaProcess$calculate2$1$1$result$1$1$1$userInfo$1(OsaProcess osaProcess, Continuation<? super OsaProcess$calculate2$1$1$result$1$1$1$userInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = osaProcess;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OsaProcess$calculate2$1$1$result$1$1$1$userInfo$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.sleepDayDataRepository.g0();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ocd<UserInfo>> continuation) {
        return ((OsaProcess$calculate2$1$1$result$1$1$1$userInfo$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
