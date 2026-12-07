package com.heytap.sports.cast.watch.protocol;

import com.heytap.sports.cast.watch.protocol.b;
import com.oplus.aiunit.vision.SportSessionStartSnapshot;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.cast.watch.protocol.SportWatchBridge$restoreRegistrationAndQuerySessionOnReconnect$1", f = "SportWatchBridge.kt", i = {}, l = {952}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportWatchBridge$restoreRegistrationAndQuerySessionOnReconnect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<Job> $job;
    int label;
    final /* synthetic */ SportWatchBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportWatchBridge$restoreRegistrationAndQuerySessionOnReconnect$1(SportWatchBridge sportWatchBridge, Ref.ObjectRef<Job> objectRef, Continuation<? super SportWatchBridge$restoreRegistrationAndQuerySessionOnReconnect$1> continuation) {
        super(2, continuation);
        this.this$0 = sportWatchBridge;
        this.$job = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportWatchBridge$restoreRegistrationAndQuerySessionOnReconnect$1(this.this$0, this.$job, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job job;
        Job job2;
        Job job3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.N0();
                this.this$0.b0();
                SportWatchBridge sportWatchBridge = this.this$0;
                this.label = 1;
                obj = sportWatchBridge.J0(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SportSessionStartSnapshot sportSessionStartSnapshot = (SportSessionStartSnapshot) obj;
            Job job4 = this.this$0.reconnectQueryJob;
            Job job5 = this.$job.element;
            if (job5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
                job2 = null;
            } else {
                job2 = job5;
            }
            if (job4 == job2) {
                Job job6 = this.$job.element;
                if (job6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("job");
                    job3 = null;
                } else {
                    job3 = job6;
                }
                if (job3.isActive() && !this.this$0.reconnectStopped) {
                    if (sportSessionStartSnapshot == null) {
                        this.this$0.sessionGate.j("reconnect_no_session");
                    }
                    this.this$0.y0("[1.10] reconnect session snapshot: " + sportSessionStartSnapshot);
                    this.this$0.onEvent.invoke(new b.ReconnectSessionSnapshot(sportSessionStartSnapshot));
                }
            }
            return Unit.INSTANCE;
        } finally {
            Job job7 = this.this$0.reconnectQueryJob;
            Job job8 = this.$job.element;
            if (job8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
                job = null;
            } else {
                job = job8;
            }
            if (job7 == job) {
                this.this$0.reconnectQueryJob = null;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportWatchBridge$restoreRegistrationAndQuerySessionOnReconnect$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
