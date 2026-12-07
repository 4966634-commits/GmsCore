package com.heytap.health.sport.moving;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.sport.moving.ISportLifecycle;
import com.oplus.aiunit.vision.ct9;
import com.oplus.aiunit.vision.f2b;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sport.moving.MoveLifecycleManager$changeState$2", f = "MoveLifecycleManager.kt", i = {0, 0}, l = {FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE}, m = "invokeSuspend", n = {"it", "$i$a$-let-MoveLifecycleManager$changeState$2$2"}, s = {"L$1", "I$0"})
/* loaded from: classes11.dex */
public final class MoveLifecycleManager$changeState$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ISportLifecycle.State $state;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoveLifecycleManager$changeState$2(ISportLifecycle.State state, Continuation<? super MoveLifecycleManager$changeState$2> continuation) {
        super(2, continuation);
        this.$state = state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(ISportLifecycle iSportLifecycle) {
        iSportLifecycle.a();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(ISportLifecycle.State state, ISportLifecycle iSportLifecycle) {
        MoveLifecycleManager.a.j(iSportLifecycle, state);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MoveLifecycleManager$changeState$2(this.$state, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ISportLifecycle.State state;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (ISportLifecycle.State.STOP == this.$state) {
                MoveLifecycleManager.a.n(MoveLifecycleManager.mMovingStateObserver, new Function1() { // from class: com.heytap.health.sport.moving.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return MoveLifecycleManager$changeState$2.invokeSuspend$lambda$0((ISportLifecycle) obj2);
                    }
                });
            }
            ct9 ct9Var = MoveLifecycleManager.mMovingActionObserver;
            if (ct9Var != null) {
                ISportLifecycle.State state2 = this.$state;
                MoveLifecycleManager moveLifecycleManager = MoveLifecycleManager.a;
                this.L$0 = state2;
                this.L$1 = SpillingKt.nullOutSpilledVariable(ct9Var);
                this.I$0 = 0;
                this.label = 1;
                if (moveLifecycleManager.i(ct9Var, state2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                state = state2;
            }
            f2b.o("MoveLifecycleManager", "current state " + this.$state);
            MoveLifecycleManager moveLifecycleManager2 = MoveLifecycleManager.a;
            ConcurrentHashMap concurrentHashMap = MoveLifecycleManager.mMovingStateObserver;
            final ISportLifecycle.State state3 = this.$state;
            moveLifecycleManager2.n(concurrentHashMap, new Function1() { // from class: com.heytap.health.sport.moving.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MoveLifecycleManager$changeState$2.invokeSuspend$lambda$2(state3, (ISportLifecycle) obj2);
                }
            });
            if (this.$state == ISportLifecycle.State.STOP) {
                MoveLifecycleManager.currentSportMode = -1;
                MoveLifecycleManager.l(moveLifecycleManager2, ISportLifecycle.State.DEFAULT, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        state = (ISportLifecycle.State) this.L$0;
        ResultKt.throwOnFailure(obj);
        if (ISportLifecycle.State.STOP == state) {
            MoveLifecycleManager.mMovingActionObserver = null;
        }
        f2b.o("MoveLifecycleManager", "current state " + this.$state);
        MoveLifecycleManager moveLifecycleManager22 = MoveLifecycleManager.a;
        ConcurrentHashMap concurrentHashMap2 = MoveLifecycleManager.mMovingStateObserver;
        final ISportLifecycle.State state32 = this.$state;
        moveLifecycleManager22.n(concurrentHashMap2, new Function1() { // from class: com.heytap.health.sport.moving.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return MoveLifecycleManager$changeState$2.invokeSuspend$lambda$2(state32, (ISportLifecycle) obj2);
            }
        });
        if (this.$state == ISportLifecycle.State.STOP) {
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MoveLifecycleManager$changeState$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
