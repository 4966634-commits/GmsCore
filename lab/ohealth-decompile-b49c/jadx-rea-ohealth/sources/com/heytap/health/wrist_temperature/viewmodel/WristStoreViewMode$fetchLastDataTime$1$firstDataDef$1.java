package com.heytap.health.wrist_temperature.viewmodel;

import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.wrist_temperature.viewmodel.WristStoreViewMode$fetchLastDataTime$1$firstDataDef$1", f = "WristStoreViewMode.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class WristStoreViewMode$fetchLastDataTime$1$firstDataDef$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WristTemperatureStat>, Object> {
    int label;
    final /* synthetic */ WristStoreViewMode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WristStoreViewMode$fetchLastDataTime$1$firstDataDef$1(WristStoreViewMode wristStoreViewMode, Continuation<? super WristStoreViewMode$fetchLastDataTime$1$firstDataDef$1> continuation) {
        super(2, continuation);
        this.this$0 = wristStoreViewMode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WristStoreViewMode$fetchLastDataTime$1$firstDataDef$1(this.this$0, continuation);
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
        WristStoreViewMode wristStoreViewMode = this.this$0;
        this.label = 1;
        Object objV = wristStoreViewMode.v(this);
        return objV == coroutine_suspended ? coroutine_suspended : objV;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WristTemperatureStat> continuation) {
        return ((WristStoreViewMode$fetchLastDataTime$1$firstDataDef$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
