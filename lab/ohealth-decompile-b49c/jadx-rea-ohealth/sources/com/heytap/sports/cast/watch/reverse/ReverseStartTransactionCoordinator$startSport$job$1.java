package com.heytap.sports.cast.watch.reverse;

import com.heytap.sports.cast.watch.protocol.CastFailureReason;
import com.heytap.sports.cast.watch.reverse.a;
import com.oplus.aiunit.vision.ReverseStartRequest;
import com.oplus.aiunit.vision.ReverseStartSportResult;
import com.oplus.aiunit.vision.SportSessionStartSnapshot;
import com.oplus.aiunit.vision.x3h;
import java.util.concurrent.CancellationException;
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
@DebugMetadata(c = "com.heytap.sports.cast.watch.reverse.ReverseStartTransactionCoordinator$startSport$job$1", f = "ReverseStartTransactionCoordinator.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ReverseStartTransactionCoordinator$startSport$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $currentAttempt;
    final /* synthetic */ ReverseStartRequest $request;
    int label;
    final /* synthetic */ ReverseStartTransactionCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReverseStartTransactionCoordinator$startSport$job$1(ReverseStartTransactionCoordinator reverseStartTransactionCoordinator, ReverseStartRequest reverseStartRequest, long j, Continuation<? super ReverseStartTransactionCoordinator$startSport$job$1> continuation) {
        super(2, continuation);
        this.this$0 = reverseStartTransactionCoordinator;
        this.$request = reverseStartRequest;
        this.$currentAttempt = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReverseStartTransactionCoordinator$startSport$job$1(this.this$0, this.$request, this.$currentAttempt, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ReverseStartSportResult reverseStartSportResult;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                x3h x3hVar = this.this$0.gateway;
                ReverseStartRequest reverseStartRequest = this.$request;
                this.label = 1;
                obj = x3hVar.a(reverseStartRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            reverseStartSportResult = (ReverseStartSportResult) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            reverseStartSportResult = null;
        }
        try {
            if (!this.this$0.o(this.$currentAttempt)) {
                return Unit.INSTANCE;
            }
            if (reverseStartSportResult == null) {
                this.this$0.l(this.$request, CastFailureReason.UNKNOWN);
            } else if (reverseStartSportResult.c()) {
                SportSessionStartSnapshot sessionSnapshot = reverseStartSportResult.getSessionSnapshot();
                if (sessionSnapshot == null) {
                    this.this$0.l(this.$request, CastFailureReason.TIMEOUT);
                } else if (sessionSnapshot.getSessionOwner() == this.this$0.getEndpoint() && sessionSnapshot.getSportType() == this.$request.getSportType()) {
                    this.this$0.pendingRequest = null;
                    this.this$0.sessionSnapshot = sessionSnapshot;
                    this.this$0.state = ReverseStartState.STARTED;
                    this.this$0.onEvent.invoke(new a.Started(sessionSnapshot));
                } else {
                    this.this$0.l(this.$request, CastFailureReason.UNKNOWN);
                }
            } else {
                ReverseStartTransactionCoordinator reverseStartTransactionCoordinator = this.this$0;
                reverseStartTransactionCoordinator.l(this.$request, reverseStartTransactionCoordinator.m(reverseStartSportResult.getResCode()));
            }
            if (this.this$0.o(this.$currentAttempt)) {
                this.this$0.requestJob = null;
            }
            return Unit.INSTANCE;
        } finally {
            if (this.this$0.o(this.$currentAttempt)) {
                this.this$0.requestJob = null;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ReverseStartTransactionCoordinator$startSport$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
