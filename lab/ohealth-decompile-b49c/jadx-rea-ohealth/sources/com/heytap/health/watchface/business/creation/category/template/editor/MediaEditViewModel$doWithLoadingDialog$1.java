package com.heytap.health.watchface.business.creation.category.template.editor;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$doWithLoadingDialog$1", f = "MediaEditViewModel.kt", i = {}, l = {1153}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$doWithLoadingDialog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super Unit>, Object> $action;
    final /* synthetic */ Integer $loadingMessageRes;
    final /* synthetic */ Function0<Unit> $onError;
    final /* synthetic */ boolean $withProgress;
    int label;
    final /* synthetic */ MediaEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MediaEditViewModel$doWithLoadingDialog$1(MediaEditViewModel mediaEditViewModel, Integer num, boolean z, Function0<Unit> function0, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super MediaEditViewModel$doWithLoadingDialog$1> continuation) {
        super(2, continuation);
        this.this$0 = mediaEditViewModel;
        this.$loadingMessageRes = num;
        this.$withProgress = z;
        this.$onError = function0;
        this.$action = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaEditViewModel$doWithLoadingDialog$1(this.this$0, this.$loadingMessageRes, this.$withProgress, this.$onError, this.$action, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaEditViewModel mediaEditViewModel = this.this$0;
            Integer num = this.$loadingMessageRes;
            boolean z = this.$withProgress;
            Function0<Unit> function0 = this.$onError;
            Function1<Continuation<? super Unit>, Object> function1 = this.$action;
            this.label = 1;
            if (mediaEditViewModel.k0(num, z, function0, function1, this) == coroutine_suspended) {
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
        return ((MediaEditViewModel$doWithLoadingDialog$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
