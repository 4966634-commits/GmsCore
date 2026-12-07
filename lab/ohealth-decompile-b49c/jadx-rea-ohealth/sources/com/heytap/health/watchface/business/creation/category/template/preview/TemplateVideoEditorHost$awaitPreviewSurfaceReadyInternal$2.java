package com.heytap.health.watchface.business.creation.category.template.preview;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$2", f = "TemplateVideoEditorHost.kt", i = {0}, l = {905}, m = "invokeSuspend", n = {"$i$f$suspendCancellableCoroutine"}, s = {"I$0"})
@SourceDebugExtension({"SMAP\nTemplateVideoEditorHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoEditorHost.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,904:1\n351#2,11:905\n*S KotlinDebug\n*F\n+ 1 TemplateVideoEditorHost.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$2\n*L\n309#1:905,11\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ TemplateVideoEditorHost this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function0<Unit> {
        public final /* synthetic */ Function0<Unit> i;
        public final /* synthetic */ CancellableContinuation<Boolean> j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function0<Unit> function0, CancellableContinuation<? super Boolean> cancellableContinuation) {
            this.i = function0;
            this.j = cancellableContinuation;
        }

        public final void a() {
            Function0<Unit> function0 = this.i;
            if (function0 != null) {
                function0.invoke();
            }
            if (this.j.isActive()) {
                CancellableContinuation<Boolean> cancellableContinuation = this.j;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Function1<Throwable, Unit> {
        public final /* synthetic */ TemplateVideoEditorHost i;

        public b(TemplateVideoEditorHost templateVideoEditorHost) {
            this.i = templateVideoEditorHost;
        }

        public final void a(Throwable th) {
            TemplateVideoEditorHost templateVideoEditorHost = this.i;
            templateVideoEditorHost.L0(templateVideoEditorHost.surfaceOnReady, this.i.surfaceOnDestroyed);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$2(TemplateVideoEditorHost templateVideoEditorHost, Continuation<? super TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$2> continuation) {
        super(2, continuation);
        this.this$0 = templateVideoEditorHost;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$2(this.this$0, continuation);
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
        if (this.this$0.depthPreview.f()) {
            return Boxing.boxBoolean(true);
        }
        TemplateVideoEditorHost templateVideoEditorHost = this.this$0;
        this.L$0 = templateVideoEditorHost;
        this.I$0 = 0;
        this.label = 1;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
        cancellableContinuationImpl.initCancellability();
        templateVideoEditorHost.L0(new a(templateVideoEditorHost.surfaceOnReady, cancellableContinuationImpl), templateVideoEditorHost.surfaceOnDestroyed);
        cancellableContinuationImpl.invokeOnCancellation(new b(templateVideoEditorHost));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
