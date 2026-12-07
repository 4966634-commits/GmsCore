package com.heytap.sports.cast.manager;

import com.oplus.aiunit.vision.SportCastScreenPowerSnapshot;
import com.oplus.aiunit.vision.f2b;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.cast.manager.SportNotifyManager$applyAodTransportEffects$1$1$1", f = "SportNotifyManager.kt", i = {}, l = {449}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportNotifyManager$applyAodTransportEffects$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SportNotifyManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportNotifyManager$applyAodTransportEffects$1$1$1(SportNotifyManager sportNotifyManager, Continuation<? super SportNotifyManager$applyAodTransportEffects$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = sportNotifyManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportNotifyManager$applyAodTransportEffects$1$1$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SportCastScreenPowerObserver sportCastScreenPowerObserverL2 = this.this$0.l2();
            this.label = 1;
            obj = sportCastScreenPowerObserverL2.h(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SportCastScreenPowerSnapshot sportCastScreenPowerSnapshot = (SportCastScreenPowerSnapshot) obj;
        f2b.o("SportNotifyManager", "[ScreenPower] debounce state: raw=" + sportCastScreenPowerSnapshot.getRawDisplayState() + ", mapped=" + sportCastScreenPowerSnapshot.getMappedState());
        SportNotifyManager sportNotifyManager = this.this$0;
        sportNotifyManager.H0(CollectionsKt.plus((Collection) sportNotifyManager.aodTransportCoordinator.f(sportCastScreenPowerSnapshot.getMappedState()), (Iterable) this.this$0.aodTransportCoordinator.e()));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportNotifyManager$applyAodTransportEffects$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
