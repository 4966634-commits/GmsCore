package com.heytap.health.cardiovascular.ui;

import com.heytap.health.cardiovascular.adapter.CardiovascularItemAdapter;
import com.heytap.health.cardiovascular.viewmodel.CardiovascularRecordsViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cardiovascular.ui.CardiovascularRecordsActivity$initView$2$onScrolled$1", f = "CardiovascularRecordsActivity.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class CardiovascularRecordsActivity$initView$2$onScrolled$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ CardiovascularRecordsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardiovascularRecordsActivity$initView$2$onScrolled$1(CardiovascularRecordsActivity cardiovascularRecordsActivity, Continuation<? super CardiovascularRecordsActivity$initView$2$onScrolled$1> continuation) {
        super(2, continuation);
        this.this$0 = cardiovascularRecordsActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CardiovascularRecordsActivity$initView$2$onScrolled$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CardiovascularRecordsActivity cardiovascularRecordsActivity;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CardiovascularRecordsActivity cardiovascularRecordsActivity2 = this.this$0;
            CardiovascularRecordsViewModel cardiovascularRecordsViewModelAa = cardiovascularRecordsActivity2.Aa();
            CardiovascularItemAdapter adapter = this.this$0.getAdapter();
            Intrinsics.checkNotNull(adapter);
            this.L$0 = cardiovascularRecordsActivity2;
            this.label = 1;
            Object objG = cardiovascularRecordsViewModelAa.G(adapter, this);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objG;
            cardiovascularRecordsActivity = cardiovascularRecordsActivity2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cardiovascularRecordsActivity = (CardiovascularRecordsActivity) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        cardiovascularRecordsActivity.Ja(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CardiovascularRecordsActivity$initView$2$onScrolled$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
