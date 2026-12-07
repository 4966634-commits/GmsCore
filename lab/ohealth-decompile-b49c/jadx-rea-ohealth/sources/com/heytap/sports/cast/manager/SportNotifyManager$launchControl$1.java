package com.heytap.sports.cast.manager;

import com.heytap.sports.cast.manager.SportNotifyManager;
import com.heytap.sports.cast.watch.protocol.V1CommandResult;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.cast.manager.SportNotifyManager$launchControl$1", f = "SportNotifyManager.kt", i = {}, l = {1707}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportNotifyManager$launchControl$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<Job> $job;
    final /* synthetic */ Function2<SportNotifyManager.PendingControl, V1CommandResult, Unit> $onResult;
    final /* synthetic */ Function1<Continuation<? super V1CommandResult>, Object> $operation;
    final /* synthetic */ SportNotifyManager.PendingControl $request;
    int label;
    final /* synthetic */ SportNotifyManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SportNotifyManager$launchControl$1(Function1<? super Continuation<? super V1CommandResult>, ? extends Object> function1, SportNotifyManager sportNotifyManager, SportNotifyManager.PendingControl pendingControl, Ref.ObjectRef<Job> objectRef, Function2<? super SportNotifyManager.PendingControl, ? super V1CommandResult, Unit> function2, Continuation<? super SportNotifyManager$launchControl$1> continuation) {
        super(2, continuation);
        this.$operation = function1;
        this.this$0 = sportNotifyManager;
        this.$request = pendingControl;
        this.$job = objectRef;
        this.$onResult = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportNotifyManager$launchControl$1(this.$operation, this.this$0, this.$request, this.$job, this.$onResult, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        V1CommandResult v1CommandResult;
        Job job;
        Job job2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super V1CommandResult>, Object> function1 = this.$operation;
                this.label = 1;
                obj = function1.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            v1CommandResult = (V1CommandResult) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            v1CommandResult = new V1CommandResult(-1, null, null, null, 14, null);
        }
        Job job3 = null;
        try {
            if (this.this$0.pendingControl == this.$request) {
                Job job4 = this.this$0.controlJob;
                Job job5 = this.$job.element;
                if (job5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("job");
                    job = null;
                } else {
                    job = job5;
                }
                if (job4 == job) {
                    Job job6 = this.$job.element;
                    if (job6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("job");
                        job2 = null;
                    } else {
                        job2 = job6;
                    }
                    if (job2.isActive()) {
                        this.$onResult.invoke(this.$request, v1CommandResult);
                    }
                }
            }
            SportNotifyManager sportNotifyManager = this.this$0;
            SportNotifyManager.PendingControl pendingControl = this.$request;
            Job job7 = this.$job.element;
            if (job7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
            } else {
                job3 = job7;
            }
            sportNotifyManager.d2(pendingControl, job3);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            SportNotifyManager sportNotifyManager2 = this.this$0;
            SportNotifyManager.PendingControl pendingControl2 = this.$request;
            Job job8 = this.$job.element;
            if (job8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
            } else {
                job3 = job8;
            }
            sportNotifyManager2.d2(pendingControl2, job3);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportNotifyManager$launchControl$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
