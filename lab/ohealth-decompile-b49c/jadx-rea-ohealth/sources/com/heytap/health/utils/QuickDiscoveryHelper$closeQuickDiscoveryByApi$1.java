package com.heytap.health.utils;

import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.u13;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.utils.QuickDiscoveryHelper$closeQuickDiscoveryByApi$1", f = "QuickDiscoveryHelper.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class QuickDiscoveryHelper$closeQuickDiscoveryByApi$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $tag;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickDiscoveryHelper$closeQuickDiscoveryByApi$1(String str, Continuation<? super QuickDiscoveryHelper$closeQuickDiscoveryByApi$1> continuation) {
        super(2, continuation);
        this.$tag = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuickDiscoveryHelper$closeQuickDiscoveryByApi$1(this.$tag, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            QuickDiscoveryHelper quickDiscoveryHelper = QuickDiscoveryHelper.j;
            this.label = 1;
            obj = quickDiscoveryHelper.g(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        u13 u13Var = (u13) obj;
        if (u13Var != null) {
            String str = this.$tag;
            try {
                Result.Companion companion = Result.INSTANCE;
                u13Var.a(false, 60000L);
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                gp4.b("QuickDiscoveryHelper", str + " error," + thM4892exceptionOrNullimpl.getMessage());
            }
            if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
                gp4.d("QuickDiscoveryHelper", str + " success");
                QuickDiscoveryHelper.handler.removeMessages(1);
                QuickDiscoveryHelper.handler.removeMessages(2);
                QuickDiscoveryHelper.handler.sendEmptyMessageDelayed(1, 55000L);
                QuickDiscoveryHelper.quickDiscoveryIsOpen = false;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((QuickDiscoveryHelper$closeQuickDiscoveryByApi$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
