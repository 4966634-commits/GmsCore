package com.heytap.health.watchface.business.creation.category.template.editor.fragment;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment$observeTemplateItem$1;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.MediaEditUiState;
import com.oplus.aiunit.vision.yr6;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment$observeTemplateItem$1", f = "BaseEditFragment.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BaseEditFragment$observeTemplateItem$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BaseEditFragment this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment$observeTemplateItem$1$1", f = "BaseEditFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment$observeTemplateItem$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BaseEditFragment this$0;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment$observeTemplateItem$1$1$1", f = "BaseEditFragment.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment$observeTemplateItem$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C04351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ BaseEditFragment this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment$observeTemplateItem$1$1$1$a */
            public static final class a<T> implements FlowCollector {
                public final /* synthetic */ BaseEditFragment i;

                public a(BaseEditFragment baseEditFragment) {
                    this.i = baseEditFragment;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(TemplateImageItem templateImageItem, Continuation<? super Unit> continuation) {
                    yr6.a.d("EditFragment", "cutout switch (origin)changed enabled=" + templateImageItem.getCutoutEnabled() + " dofEnabled=" + templateImageItem.getDofEnabled() + " bgColor=" + templateImageItem.getBgColor() + " source=" + templateImageItem.getSourceUri());
                    this.i.r0(templateImageItem);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04351(BaseEditFragment baseEditFragment, Continuation<? super C04351> continuation) {
                super(2, continuation);
                this.this$0 = baseEditFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invokeSuspend$lambda$0(TemplateImageItem templateImageItem, TemplateImageItem templateImageItem2) {
                return templateImageItem.getCutoutEnabled() == templateImageItem2.getCutoutEnabled() && Intrinsics.areEqual(templateImageItem.getBgColor(), templateImageItem2.getBgColor()) && Intrinsics.areEqual(templateImageItem.getOrigin(), templateImageItem2.getOrigin());
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C04351(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(this.this$0.getViewModel().B0()), new Function2() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.fragment.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return Boolean.valueOf(BaseEditFragment$observeTemplateItem$1.AnonymousClass1.C04351.invokeSuspend$lambda$0((TemplateImageItem) obj2, (TemplateImageItem) obj3));
                        }
                    });
                    a aVar = new a(this.this$0);
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(aVar, this) == coroutine_suspended) {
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
                return ((C04351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment$observeTemplateItem$1$1$2", f = "BaseEditFragment.kt", i = {}, l = {NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment$observeTemplateItem$1$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ BaseEditFragment this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment$observeTemplateItem$1$1$2$1, reason: invalid class name and collision with other inner class name */
            public static final /* synthetic */ class C04361 extends FunctionReferenceImpl implements Function2<MediaEditUiState, MediaEditUiState, Boolean> {
                public C04361(Object obj) {
                    super(2, obj, BaseEditFragment.class, "isDofStrokeUiStateEquivalent", "isDofStrokeUiStateEquivalent(Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditUiState;Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditUiState;)Z", 0);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Boolean invoke(MediaEditUiState p0, MediaEditUiState p1) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    Intrinsics.checkNotNullParameter(p1, "p1");
                    return Boolean.valueOf(((BaseEditFragment) this.receiver).n0(p0, p1));
                }
            }

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment$observeTemplateItem$1$1$2$a */
            public static final class a<T> implements FlowCollector {
                public final /* synthetic */ BaseEditFragment i;

                public a(BaseEditFragment baseEditFragment) {
                    this.i = baseEditFragment;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(MediaEditUiState mediaEditUiState, Continuation<? super Unit> continuation) {
                    StrokeParams params = mediaEditUiState.getStroke().getParams();
                    yr6.a.d("EditFragment", "dof switch changed enabled=" + mediaEditUiState.getDofState() + " strokeParams=" + params);
                    TemplateImageItem value = this.i.getViewModel().B0().getValue();
                    if (value != null) {
                        this.i.r0(value);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(BaseEditFragment baseEditFragment, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = baseEditFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(this.this$0.getViewModel().D0(), new C04361(this.this$0));
                    a aVar = new a(this.this$0);
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(aVar, this) == coroutine_suspended) {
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
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BaseEditFragment baseEditFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = baseEditFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C04351(this.this$0, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseEditFragment$observeTemplateItem$1(BaseEditFragment baseEditFragment, Continuation<? super BaseEditFragment$observeTemplateItem$1> continuation) {
        super(2, continuation);
        this.this$0 = baseEditFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseEditFragment$observeTemplateItem$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LifecycleOwner viewLifecycleOwner = this.this$0.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(viewLifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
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
        return ((BaseEditFragment$observeTemplateItem$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
