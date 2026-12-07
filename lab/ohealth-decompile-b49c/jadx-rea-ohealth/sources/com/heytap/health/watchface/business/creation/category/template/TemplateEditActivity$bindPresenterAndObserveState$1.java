package com.heytap.health.watchface.business.creation.category.template;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePreviewAdapter;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.ftm;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.nva;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1", f = "TemplateEditActivity.kt", i = {}, l = {1012}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateEditActivity$bindPresenterAndObserveState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TemplateEditActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1", f = "TemplateEditActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ TemplateEditActivity this$0;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$1", f = "TemplateEditActivity.kt", i = {}, l = {1014}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C04311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TemplateEditActivity this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$1$a */
            public static final class a<T> implements FlowCollector {
                public final /* synthetic */ TemplateEditActivity i;

                public a(TemplateEditActivity templateEditActivity) {
                    this.i = templateEditActivity;
                }

                /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object a(int i, Continuation<? super Unit> continuation) {
                    int size;
                    ftm ftmVar = null;
                    if (this.i.previewAdapter == null) {
                        size = this.i.Cc().a1().getValue().size();
                    } else {
                        TemplatePreviewAdapter templatePreviewAdapter = this.i.previewAdapter;
                        if (templatePreviewAdapter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                            templatePreviewAdapter = null;
                        }
                        if (templatePreviewAdapter.getJ() > 0) {
                            TemplatePreviewAdapter templatePreviewAdapter2 = this.i.previewAdapter;
                            if (templatePreviewAdapter2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                                templatePreviewAdapter2 = null;
                            }
                            size = templatePreviewAdapter2.getJ();
                        }
                    }
                    ftm ftmVar2 = this.i.vpRefreshCoordinator;
                    if (ftmVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vpRefreshCoordinator");
                    } else {
                        ftmVar = ftmVar2;
                    }
                    ftmVar.g(Boxing.boxInt(this.i.ed(i, size)));
                    return Unit.INSTANCE;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return a(((Number) obj).intValue(), continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04311(TemplateEditActivity templateEditActivity, Continuation<? super C04311> continuation) {
                super(2, continuation);
                this.this$0 = templateEditActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C04311(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SharedFlow<Integer> sharedFlowZ0 = this.this$0.Cc().Z0();
                    a aVar = new a(this.this$0);
                    this.label = 1;
                    if (sharedFlowZ0.collect(aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C04311) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$2", f = "TemplateEditActivity.kt", i = {}, l = {AnalyticsListener.EVENT_VIDEO_CODEC_ERROR}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TemplateEditActivity this$0;

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/oplus/aiunit/vision/azm;", "frames", "", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$2$1", f = "TemplateEditActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$2$1, reason: invalid class name and collision with other inner class name */
            public static final class C04321 extends SuspendLambda implements Function2<List<? extends TemplatePreviewFrame>, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ TemplateEditActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C04321(TemplateEditActivity templateEditActivity, Continuation<? super C04321> continuation) {
                    super(2, continuation);
                    this.this$0 = templateEditActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C04321 c04321 = new C04321(this.this$0, continuation);
                    c04321.L$0 = obj;
                    return c04321;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(List<? extends TemplatePreviewFrame> list, Continuation<? super Unit> continuation) {
                    return invoke2((List<TemplatePreviewFrame>) list, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    List list = (List) this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    nva nvaVar = nva.a;
                    List<TemplatePreviewFrame> listD = nvaVar.d(nvaVar.e(this.this$0.Cc().c1()), list);
                    int size = list.size();
                    int i = this.this$0.currentPosition;
                    TemplatePreviewFrame templatePreviewFrame = (TemplatePreviewFrame) CollectionsKt.firstOrNull((List) listD);
                    ftm ftmVar = null;
                    hnp.d("TemplateEditActivity", "previewFrames.collectLatest size=" + size + " pos=" + i + " firstPage=" + (templatePreviewFrame != null ? templatePreviewFrame.getPageId() : null));
                    ftm ftmVar2 = this.this$0.vpRefreshCoordinator;
                    if (ftmVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vpRefreshCoordinator");
                    } else {
                        ftmVar = ftmVar2;
                    }
                    ftmVar.h(listD);
                    this.this$0.nd(list);
                    if (!list.isEmpty()) {
                        TemplateEditViewModel templateEditViewModelCc = this.this$0.Cc();
                        TemplateEditActivity templateEditActivity = this.this$0;
                        templateEditViewModelCc.h2(templateEditActivity.ed(templateEditActivity.currentPosition, list.size()));
                    }
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final Object invoke2(List<TemplatePreviewFrame> list, Continuation<? super Unit> continuation) {
                    return ((C04321) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(TemplateEditActivity templateEditActivity, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = templateEditActivity;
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
                    StateFlow<List<TemplatePreviewFrame>> stateFlowA1 = this.this$0.Cc().a1();
                    C04321 c04321 = new C04321(this.this$0, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(stateFlowA1, c04321, this) == coroutine_suspended) {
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

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$3", f = "TemplateEditActivity.kt", i = {}, l = {1050}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TemplateEditActivity this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$3$a */
            public static final class a<T> implements FlowCollector {
                public final /* synthetic */ TemplateEditActivity i;

                public a(TemplateEditActivity templateEditActivity) {
                    this.i = templateEditActivity;
                }

                public final Object a(int i, Continuation<? super Unit> continuation) {
                    if (this.i.previewAdapter != null) {
                        TemplatePreviewAdapter templatePreviewAdapter = this.i.previewAdapter;
                        if (templatePreviewAdapter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                            templatePreviewAdapter = null;
                        }
                        templatePreviewAdapter.v(i, this.i.currentPosition);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return a(((Number) obj).intValue(), continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(TemplateEditActivity templateEditActivity, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = templateEditActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SharedFlow<Integer> sharedFlowE1 = this.this$0.Cc().e1();
                    a aVar = new a(this.this$0);
                    this.label = 1;
                    if (sharedFlowE1.collect(aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$4", f = "TemplateEditActivity.kt", i = {}, l = {1057}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$4, reason: invalid class name */
        public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TemplateEditActivity this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$4$a */
            public static final class a<T> implements FlowCollector {
                public final /* synthetic */ TemplateEditActivity i;

                public a(TemplateEditActivity templateEditActivity) {
                    this.i = templateEditActivity;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(TemplateEditViewModel.TextPreviewLiveTint textPreviewLiveTint, Continuation<? super Unit> continuation) {
                    if (this.i.previewAdapter != null) {
                        TemplatePreviewAdapter templatePreviewAdapter = this.i.previewAdapter;
                        if (templatePreviewAdapter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                            templatePreviewAdapter = null;
                        }
                        templatePreviewAdapter.u(textPreviewLiveTint.getArgb(), textPreviewLiveTint.getSlotId(), this.i.currentPosition);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(TemplateEditActivity templateEditActivity, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.this$0 = templateEditActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SharedFlow<TemplateEditViewModel.TextPreviewLiveTint> sharedFlowD1 = this.this$0.Cc().d1();
                    a aVar = new a(this.this$0);
                    this.label = 1;
                    if (sharedFlowD1.collect(aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$5", f = "TemplateEditActivity.kt", i = {}, l = {1064}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$5, reason: invalid class name */
        public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TemplateEditActivity this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$5$a */
            public static final class a<T> implements FlowCollector {
                public final /* synthetic */ TemplateEditActivity i;

                public a(TemplateEditActivity templateEditActivity) {
                    this.i = templateEditActivity;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                    if (this.i.previewAdapter != null) {
                        TemplatePreviewAdapter templatePreviewAdapter = this.i.previewAdapter;
                        if (templatePreviewAdapter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                            templatePreviewAdapter = null;
                        }
                        templatePreviewAdapter.x(this.i.currentPosition);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(TemplateEditActivity templateEditActivity, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.this$0 = templateEditActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass5(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SharedFlow<Unit> sharedFlowB1 = this.this$0.Cc().b1();
                    a aVar = new a(this.this$0);
                    this.label = 1;
                    if (sharedFlowB1.collect(aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$6", f = "TemplateEditActivity.kt", i = {}, l = {1071}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$6, reason: invalid class name */
        public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TemplateEditActivity this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$6$a */
            public static final class a<T> implements FlowCollector {
                public final /* synthetic */ TemplateEditActivity i;

                public a(TemplateEditActivity templateEditActivity) {
                    this.i = templateEditActivity;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(TemplateUiState templateUiState, Continuation<? super Unit> continuation) {
                    this.i.fc(templateUiState);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(TemplateEditActivity templateEditActivity, Continuation<? super AnonymousClass6> continuation) {
                super(2, continuation);
                this.this$0 = templateEditActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass6(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<TemplateUiState> stateFlowG1 = this.this$0.Cc().g1();
                    a aVar = new a(this.this$0);
                    this.label = 1;
                    if (stateFlowG1.collect(aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$7", f = "TemplateEditActivity.kt", i = {}, l = {1074}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$7, reason: invalid class name */
        public static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TemplateEditActivity this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nTemplateEditActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/TemplateEditActivity$bindPresenterAndObserveState$1$1$7$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1964:1\n256#2,2:1965\n*S KotlinDebug\n*F\n+ 1 TemplateEditActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/TemplateEditActivity$bindPresenterAndObserveState$1$1$7$1\n*L\n1075#1:1965,2\n*E\n"})
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bindPresenterAndObserveState$1$1$7$a */
            public static final class a<T> implements FlowCollector {
                public final /* synthetic */ TemplateEditActivity i;

                public a(TemplateEditActivity templateEditActivity) {
                    this.i = templateEditActivity;
                }

                public final Object a(boolean z, Continuation<? super Unit> continuation) {
                    View view = this.i.applyBlockLayer;
                    View view2 = null;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("applyBlockLayer");
                        view = null;
                    }
                    view.setVisibility(z ? 0 : 8);
                    if (z) {
                        View currentFocus = this.i.getCurrentFocus();
                        if (currentFocus != null) {
                            currentFocus.clearFocus();
                        }
                        InputMethodManager inputMethodManager = (InputMethodManager) this.i.getSystemService(InputMethodManager.class);
                        if (inputMethodManager != null) {
                            View view3 = this.i.applyBlockLayer;
                            if (view3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("applyBlockLayer");
                            } else {
                                view2 = view3;
                            }
                            Boxing.boxBoolean(inputMethodManager.hideSoftInputFromWindow(view2.getWindowToken(), 0));
                        }
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return a(((Boolean) obj).booleanValue(), continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(TemplateEditActivity templateEditActivity, Continuation<? super AnonymousClass7> continuation) {
                super(2, continuation);
                this.this$0 = templateEditActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass7(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<Boolean> stateFlowF1 = this.this$0.Cc().f1();
                    a aVar = new a(this.this$0);
                    this.label = 1;
                    if (stateFlowF1.collect(aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TemplateEditActivity templateEditActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = templateEditActivity;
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
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C04311(this.this$0, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.this$0, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.this$0, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.this$0, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass6(this.this$0, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass7(this.this$0, null), 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditActivity$bindPresenterAndObserveState$1(TemplateEditActivity templateEditActivity, Continuation<? super TemplateEditActivity$bindPresenterAndObserveState$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditActivity$bindPresenterAndObserveState$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TemplateEditActivity templateEditActivity = this.this$0;
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(templateEditActivity, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(templateEditActivity, state, anonymousClass1, this) == coroutine_suspended) {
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
        return ((TemplateEditActivity$bindPresenterAndObserveState$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
