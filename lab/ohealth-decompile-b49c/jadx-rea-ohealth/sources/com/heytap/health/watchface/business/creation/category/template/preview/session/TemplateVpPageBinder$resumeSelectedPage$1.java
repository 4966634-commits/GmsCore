package com.heytap.health.watchface.business.creation.category.template.preview.session;

import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$resumeSelectedPage$1", f = "TemplateVpPageBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$resumeSelectedPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplatePreviewFrame $frame;
    final /* synthetic */ int $generation;
    int label;
    final /* synthetic */ TemplateVpPageBinder this$0;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$resumeSelectedPage$1$1", f = "TemplateVpPageBinder.kt", i = {}, l = {1837}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$resumeSelectedPage$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ TemplatePreviewFrame $frame;
        final /* synthetic */ int $generation;
        int label;
        final /* synthetic */ TemplateVpPageBinder this$0;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$resumeSelectedPage$1$1$1", f = "TemplateVpPageBinder.kt", i = {}, l = {1848}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$resumeSelectedPage$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C04551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ TemplatePreviewFrame $frame;
            final /* synthetic */ int $generation;
            int label;
            final /* synthetic */ TemplateVpPageBinder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04551(int i, TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, Continuation<? super C04551> continuation) {
                super(2, continuation);
                this.$generation = i;
                this.this$0 = templateVpPageBinder;
                this.$frame = templatePreviewFrame;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C04551(this.$generation, this.this$0, this.$frame, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$generation != this.this$0.getBindGeneration()) {
                        return Unit.INSTANCE;
                    }
                    hnp.a(this.this$0.logTag, "vp_preview resumeSelected resume page=" + this.$frame.getPageId() + " scene=" + this.this$0.getLastRenderedScene());
                    i iVar = this.this$0.callbacks;
                    if (iVar != null) {
                        TemplateVpPreviewScene lastRenderedScene = this.this$0.getLastRenderedScene();
                        if (lastRenderedScene == null) {
                            lastRenderedScene = TemplateVpPreviewScene.IMAGE_STATIC;
                        }
                        iVar.l(lastRenderedScene, true, this.$frame);
                    }
                    TemplateVpPageBinder templateVpPageBinder = this.this$0;
                    TemplatePreviewFrame templatePreviewFrame = this.$frame;
                    int i2 = this.$generation;
                    boolean zB1 = templateVpPageBinder.B1(templatePreviewFrame, "resumeSelectedPage");
                    this.label = 1;
                    if (TemplateVpPageBinder.U0(templateVpPageBinder, templatePreviewFrame, "resumeSelectedPage", i2, zB1, null, this, 16, null) == coroutine_suspended) {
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
                return ((C04551) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$generation = i;
            this.this$0 = templateVpPageBinder;
            this.$frame = templatePreviewFrame;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$generation, this.this$0, this.$frame, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$generation != this.this$0.getBindGeneration()) {
                    return Unit.INSTANCE;
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C04551 c04551 = new C04551(this.$generation, this.this$0, this.$frame, null);
                this.label = 1;
                if (BuildersKt.withContext(main, c04551, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$resumeSelectedPage$1(TemplateVpPageBinder templateVpPageBinder, int i, TemplatePreviewFrame templatePreviewFrame, Continuation<? super TemplateVpPageBinder$resumeSelectedPage$1> continuation) {
        super(2, continuation);
        this.this$0 = templateVpPageBinder;
        this.$generation = i;
        this.$frame = templatePreviewFrame;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVpPageBinder$resumeSelectedPage$1(this.this$0, this.$generation, this.$frame, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        a aVar = this.this$0.session;
        int i = this.$generation;
        aVar.g0(i, new AnonymousClass1(i, this.this$0, this.$frame, null));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpPageBinder$resumeSelectedPage$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
