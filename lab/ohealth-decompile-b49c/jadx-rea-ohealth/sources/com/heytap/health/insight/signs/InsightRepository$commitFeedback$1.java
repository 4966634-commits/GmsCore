package com.heytap.health.insight.signs;

import com.google.gson.JsonArray;
import com.heytap.accessory.constant.Constants;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.l8a;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.insight.signs.InsightRepository$commitFeedback$1", f = "InsightRepository.kt", i = {0, 0}, l = {187}, m = "invokeSuspend", n = {Constants.EXTRA_PARAMS, "jsonArray"}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class InsightRepository$commitFeedback$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $code;
    final /* synthetic */ boolean $result;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsightRepository$commitFeedback$1(String str, boolean z, Continuation<? super InsightRepository$commitFeedback$1> continuation) {
        super(2, continuation);
        this.$code = str;
        this.$result = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InsightRepository$commitFeedback$1(this.$code, this.$result, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            HashMap map = new HashMap();
            map.put("surveyCode", "senseInsight");
            JsonArray jsonArray = new JsonArray();
            String str = this.$code;
            boolean z = this.$result;
            jsonArray.add(str);
            jsonArray.add(Boxing.boxBoolean(z));
            jsonArray.add("");
            map.put("answer", jsonArray.toString());
            l8a l8aVar = (l8a) k3h.b(l8a.class);
            this.L$0 = SpillingKt.nullOutSpilledVariable(map);
            this.L$1 = SpillingKt.nullOutSpilledVariable(jsonArray);
            this.label = 1;
            if (l8aVar.a(map, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InsightRepository$commitFeedback$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
