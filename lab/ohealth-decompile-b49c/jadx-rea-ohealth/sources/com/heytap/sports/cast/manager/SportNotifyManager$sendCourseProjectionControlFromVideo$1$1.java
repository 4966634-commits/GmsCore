package com.heytap.sports.cast.manager;

import com.heytap.sports.cast.watch.protocol.SportWatchBridge;
import com.heytap.sports.cast.watch.protocol.V1CommandResult;
import com.heytap.sports.cast.watch.routing.CastControlAction;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.t2k;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.cast.manager.SportNotifyManager$sendCourseProjectionControlFromVideo$1$1", f = "SportNotifyManager.kt", i = {}, l = {1222}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportNotifyManager$sendCourseProjectionControlFromVideo$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CastControlAction $action;
    int label;
    final /* synthetic */ SportNotifyManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportNotifyManager$sendCourseProjectionControlFromVideo$1$1(SportNotifyManager sportNotifyManager, CastControlAction castControlAction, Continuation<? super SportNotifyManager$sendCourseProjectionControlFromVideo$1$1> continuation) {
        super(2, continuation);
        this.this$0 = sportNotifyManager;
        this.$action = castControlAction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(V1CommandResult v1CommandResult, SportNotifyManager sportNotifyManager, CastControlAction castControlAction) {
        if (v1CommandResult.e()) {
            sportNotifyManager.O0(castControlAction);
        } else {
            f2b.c("SportNotifyManager", "[V1] course projection " + castControlAction + " from video ignored: resCode=" + v1CommandResult.getResCode());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportNotifyManager$sendCourseProjectionControlFromVideo$1$1(this.this$0, this.$action, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SportWatchBridge sportWatchBridge = this.this$0.watchBridge;
            CastControlAction castControlAction = this.$action;
            this.label = 1;
            obj = sportWatchBridge.V0(castControlAction, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        final V1CommandResult v1CommandResult = (V1CommandResult) obj;
        t2k t2kVar = this.this$0.coroutineRuntime;
        final SportNotifyManager sportNotifyManager = this.this$0;
        final CastControlAction castControlAction2 = this.$action;
        t2kVar.c(new Function0() { // from class: com.heytap.sports.cast.manager.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager$sendCourseProjectionControlFromVideo$1$1.invokeSuspend$lambda$0(v1CommandResult, sportNotifyManager, castControlAction2);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportNotifyManager$sendCourseProjectionControlFromVideo$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
