package com.heytap.sports.tabEdit;

import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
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

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.tabEdit.SportsTabEditViewModel$updateCache$2", f = "SportsTabEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportsTabEditViewModel$updateCache$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends String>>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SportsTabEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsTabEditViewModel$updateCache$2(SportsTabEditViewModel sportsTabEditViewModel, Continuation<? super SportsTabEditViewModel$updateCache$2> continuation) {
        super(2, continuation);
        this.this$0 = sportsTabEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SportsTabEditViewModel$updateCache$2 sportsTabEditViewModel$updateCache$2 = new SportsTabEditViewModel$updateCache$2(this.this$0, continuation);
        sportsTabEditViewModel$updateCache$2.L$0 = obj;
        return sportsTabEditViewModel$updateCache$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<String>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SportsTabEditViewModel sportsTabEditViewModel = this.this$0;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(hnh.m("health_common_sp_name").t(sportsTabEditViewModel.spKey));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        SportsTabEditViewModel sportsTabEditViewModel2 = this.this$0;
        if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
            sportsTabEditViewModel2.cacheItems = (String) objM4889constructorimpl;
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.g("SportsEntranceViewModel", "updateCache read cache exception:" + thM4892exceptionOrNullimpl.getMessage());
        }
        return Result.m4888boximpl(objM4889constructorimpl);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<String>> continuation) {
        return ((SportsTabEditViewModel$updateCache$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
