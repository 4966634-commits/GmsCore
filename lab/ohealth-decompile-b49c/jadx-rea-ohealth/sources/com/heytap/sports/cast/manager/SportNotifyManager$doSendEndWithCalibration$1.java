package com.heytap.sports.cast.manager;

import com.heytap.sports.cast.manager.SportNotifyManager;
import com.heytap.sports.cast.watch.protocol.SportWatchBridge;
import com.heytap.sports.cast.watch.protocol.V1CommandResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/d;", "<anonymous>", "()Lcom/heytap/sports/cast/watch/protocol/d;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.sports.cast.manager.SportNotifyManager$doSendEndWithCalibration$1", f = "SportNotifyManager.kt", i = {}, l = {1617}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportNotifyManager$doSendEndWithCalibration$1 extends SuspendLambda implements Function1<Continuation<? super V1CommandResult>, Object> {
    final /* synthetic */ SportNotifyManager.PendingControl $request;
    int label;
    final /* synthetic */ SportNotifyManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportNotifyManager$doSendEndWithCalibration$1(SportNotifyManager sportNotifyManager, SportNotifyManager.PendingControl pendingControl, Continuation<? super SportNotifyManager$doSendEndWithCalibration$1> continuation) {
        super(1, continuation);
        this.this$0 = sportNotifyManager;
        this.$request = pendingControl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SportNotifyManager$doSendEndWithCalibration$1(this.this$0, this.$request, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
        SportWatchBridge sportWatchBridge = this.this$0.watchBridge;
        Integer distanceMeters = this.$request.getDistanceMeters();
        Integer floorLayers = this.$request.getFloorLayers();
        this.label = 1;
        Object objB1 = sportWatchBridge.b1(distanceMeters, floorLayers, this);
        return objB1 == coroutine_suspended ? coroutine_suspended : objB1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super V1CommandResult> continuation) {
        return ((SportNotifyManager$doSendEndWithCalibration$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
