package com.heytap.device.data.sporthealth;

import com.heytap.health.protocol.workout.WorkoutProto$StrengthPrSyncAction;
import com.oplus.aiunit.vision.ActionPrSnapshotBundle;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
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
@DebugMetadata(c = "com.heytap.device.data.sporthealth.ActionPrSender$sendIfChanged$1", f = "ActionPrSender.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ActionPrSender$sendIfChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $mac;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionPrSender$sendIfChanged$1(String str, Continuation<? super ActionPrSender$sendIfChanged$1> continuation) {
        super(2, continuation);
        this.$mac = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActionPrSender$sendIfChanged$1(this.$mac, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ActionPrSnapshotBundle actionPrSnapshotBundle;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ActionPrSnapshotRepository actionPrSnapshotRepository = ActionPrSnapshotRepository.a;
                this.label = 1;
                obj = actionPrSnapshotRepository.a(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            actionPrSnapshotBundle = (ActionPrSnapshotBundle) obj;
        } catch (Exception e) {
            f2b.g("ActionPrSender", "sendIfChanged error: " + e);
        }
        if (actionPrSnapshotBundle == null) {
            return Unit.INSTANCE;
        }
        if (actionPrSnapshotBundle.getUpdatedAtMillis() <= 0) {
            f2b.o("ActionPrSender", "sendIfChanged: no PR data, skip");
            return Unit.INSTANCE;
        }
        hnh hnhVarL = hnh.l();
        ActionPrSender actionPrSender = ActionPrSender.a;
        long jR = hnhVarL.r(actionPrSender.f(this.$mac), 0L);
        if (actionPrSnapshotBundle.getUpdatedAtMillis() > jR) {
            actionPrSender.i(this.$mac, actionPrSnapshotBundle, WorkoutProto$StrengthPrSyncAction.STRENGTH_PR_SYNC_ACTION_NOTIFY, true);
            return Unit.INSTANCE;
        }
        f2b.o("ActionPrSender", "sendIfChanged: unchanged, current=" + actionPrSnapshotBundle.getUpdatedAtMillis() + ", last=" + jR);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ActionPrSender$sendIfChanged$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
