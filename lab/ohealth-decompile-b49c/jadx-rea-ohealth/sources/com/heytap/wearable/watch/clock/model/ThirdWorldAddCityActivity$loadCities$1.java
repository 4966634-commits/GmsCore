package com.heytap.wearable.watch.clock.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.wearable.watch.clock.model.ThirdWorldAddCityActivity$loadCities$1", f = "ThirdWorldAddCityActivity.kt", i = {1}, l = {147, 153}, m = "invokeSuspend", n = {"cities"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class ThirdWorldAddCityActivity$loadCities$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ ThirdWorldAddCityActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThirdWorldAddCityActivity$loadCities$1(ThirdWorldAddCityActivity thirdWorldAddCityActivity, Continuation<? super ThirdWorldAddCityActivity$loadCities$1> continuation) {
        super(2, continuation);
        this.this$0 = thirdWorldAddCityActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThirdWorldAddCityActivity$loadCities$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005d, code lost:
    
        if (r6 == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            ThirdWorldAddCityActivity$loadCities$1$cities$1 thirdWorldAddCityActivity$loadCities$1$cities$1 = new ThirdWorldAddCityActivity$loadCities$1$cities$1(null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, thirdWorldAddCityActivity$loadCities$1$cities$1, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = (List) obj;
            if (list != null) {
                this.this$0.allCities = list;
                ThirdWorldAddCityActivity thirdWorldAddCityActivity = this.this$0;
                thirdWorldAddCityActivity.Aa(thirdWorldAddCityActivity.currentKeyword);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        List list2 = (List) obj;
        this.this$0.allCities = list2;
        ThirdWorldAddCityActivity thirdWorldAddCityActivity2 = this.this$0;
        thirdWorldAddCityActivity2.Aa(thirdWorldAddCityActivity2.currentKeyword);
        CoroutineDispatcher io3 = Dispatchers.getIO();
        ThirdWorldAddCityActivity$loadCities$1$refreshed$1 thirdWorldAddCityActivity$loadCities$1$refreshed$1 = new ThirdWorldAddCityActivity$loadCities$1$refreshed$1(null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
        this.label = 2;
        obj = BuildersKt.withContext(io3, thirdWorldAddCityActivity$loadCities$1$refreshed$1, this);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThirdWorldAddCityActivity$loadCities$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
