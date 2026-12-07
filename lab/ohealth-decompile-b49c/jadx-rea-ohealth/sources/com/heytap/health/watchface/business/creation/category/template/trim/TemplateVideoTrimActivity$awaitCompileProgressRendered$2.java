package com.heytap.health.watchface.business.creation.category.template.trim;

import android.view.View;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$awaitCompileProgressRendered$2", f = "TemplateVideoTrimActivity.kt", i = {0}, l = {1038}, m = "invokeSuspend", n = {"$i$f$suspendCancellableCoroutine"}, s = {"I$0"})
@SourceDebugExtension({"SMAP\nTemplateVideoTrimActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoTrimActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$awaitCompileProgressRendered$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,1037:1\n351#2,11:1038\n*S KotlinDebug\n*F\n+ 1 TemplateVideoTrimActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$awaitCompileProgressRendered$2\n*L\n712#1:1038,11\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVideoTrimActivity$awaitCompileProgressRendered$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $decorView;
    int I$0;
    Object L$0;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Runnable {
        public final /* synthetic */ CancellableContinuation<Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(CancellableContinuation<? super Unit> cancellableContinuation) {
            this.i = cancellableContinuation;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.i.isActive()) {
                CancellableContinuation<Unit> cancellableContinuation = this.i;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoTrimActivity$awaitCompileProgressRendered$2(View view, Continuation<? super TemplateVideoTrimActivity$awaitCompileProgressRendered$2> continuation) {
        super(2, continuation);
        this.$decorView = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVideoTrimActivity$awaitCompileProgressRendered$2(this.$decorView, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            View view = this.$decorView;
            this.L$0 = view;
            this.I$0 = 0;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            view.postOnAnimation(new a(cancellableContinuationImpl));
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (result == coroutine_suspended) {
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
        return ((TemplateVideoTrimActivity$awaitCompileProgressRendered$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
