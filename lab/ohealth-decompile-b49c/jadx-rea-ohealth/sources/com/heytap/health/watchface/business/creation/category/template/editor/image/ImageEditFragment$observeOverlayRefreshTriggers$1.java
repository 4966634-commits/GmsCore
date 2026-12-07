package com.heytap.health.watchface.business.creation.category.template.editor.image;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.MediaEditUiState;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1", f = "ImageEditFragment.kt", i = {}, l = {371}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageEditFragment$observeOverlayRefreshTriggers$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ImageEditFragment this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1$1", f = "ImageEditFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ImageEditFragment this$0;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1$1$1", f = "ImageEditFragment.kt", i = {}, l = {376}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nImageEditFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageEditFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditFragment$observeOverlayRefreshTriggers$1$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,677:1\n49#2:678\n51#2:682\n46#3:679\n51#3:681\n105#4:680\n*S KotlinDebug\n*F\n+ 1 ImageEditFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditFragment$observeOverlayRefreshTriggers$1$1$1\n*L\n374#1:678\n374#1:682\n374#1:679\n374#1:681\n374#1:680\n*E\n"})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C04371 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ImageEditFragment this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1$1$1$a */
            public static final class a<T> implements FlowCollector {
                public final /* synthetic */ ImageEditFragment i;

                public a(ImageEditFragment imageEditFragment) {
                    this.i = imageEditFragment;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Pair<Boolean, Boolean> pair, Continuation<? super Unit> continuation) {
                    this.i.B1();
                    TemplateImageItem value = this.i.getViewModel().B0().getValue();
                    if (value != null) {
                        ImageEditFragment imageEditFragment = this.i;
                        imageEditFragment.X0(value);
                        if (value.isCoop()) {
                            imageEditFragment.q1(value);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04371(ImageEditFragment imageEditFragment, Continuation<? super C04371> continuation) {
                super(2, continuation);
                this.this$0 = imageEditFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C04371(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final StateFlow<MediaEditUiState> stateFlowD0 = this.this$0.getViewModel().D0();
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<Pair<? extends Boolean, ? extends Boolean>>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1$1$1$invokeSuspend$$inlined$map$1

                        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ImageEditFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditFragment$observeOverlayRefreshTriggers$1$1$1\n*L\n1#1,49:1\n50#2:50\n374#3:51\n*E\n"})
                        /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1$1$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector i;

                            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                            @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1$1$1$invokeSuspend$$inlined$map$1$2", f = "ImageEditFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1$1$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                int I$0;
                                Object L$0;
                                Object L$1;
                                Object L$2;
                                Object L$3;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector) {
                                this.i = flowCollector;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.label;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.label = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                }
                                Object obj2 = anonymousClass1.result;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i2 = anonymousClass1.label;
                                if (i2 == 0) {
                                    ResultKt.throwOnFailure(obj2);
                                    FlowCollector flowCollector = this.i;
                                    MediaEditUiState mediaEditUiState = (MediaEditUiState) obj;
                                    Pair pair = TuplesKt.to(mediaEditUiState.getSupportsDof(), Boxing.boxBoolean(mediaEditUiState.getDofUserPrefer()));
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                    anonymousClass1.I$0 = 0;
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(pair, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } else {
                                    if (i2 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj2);
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public Object collect(FlowCollector<? super Pair<? extends Boolean, ? extends Boolean>> flowCollector, Continuation continuation) {
                            Object objCollect = stateFlowD0.collect(new AnonymousClass2(flowCollector), continuation);
                            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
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
                return ((C04371) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1$1$2", f = "ImageEditFragment.kt", i = {}, l = {395}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nImageEditFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageEditFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditFragment$observeOverlayRefreshTriggers$1$1$2\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,677:1\n17#2:678\n19#2:682\n46#3:679\n51#3:681\n105#4:680\n*S KotlinDebug\n*F\n+ 1 ImageEditFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditFragment$observeOverlayRefreshTriggers$1$1$2\n*L\n389#1:678\n389#1:682\n389#1:679\n389#1:681\n389#1:680\n*E\n"})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ImageEditFragment this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1$1$2$a */
            public static final class a<T> implements FlowCollector {
                public final /* synthetic */ ImageEditFragment i;

                public a(ImageEditFragment imageEditFragment) {
                    this.i = imageEditFragment;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(TemplateImageItem templateImageItem, Continuation<? super Unit> continuation) {
                    if (templateImageItem.isCoop()) {
                        this.i.q1(templateImageItem);
                    }
                    this.i.B1();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ImageEditFragment imageEditFragment, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = imageEditFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invokeSuspend$lambda$1(TemplateImageItem templateImageItem, TemplateImageItem templateImageItem2) {
                return Intrinsics.areEqual(templateImageItem.getDofBitmapPath(), templateImageItem2.getDofBitmapPath()) && templateImageItem.getDofBitmap() == templateImageItem2.getDofBitmap() && templateImageItem.getOrigin() == templateImageItem2.getOrigin();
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
                    final Flow flowFilterNotNull = FlowKt.filterNotNull(this.this$0.getViewModel().B0());
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<TemplateImageItem>() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1$1$2$invokeSuspend$$inlined$filter$1

                        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ImageEditFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditFragment$observeOverlayRefreshTriggers$1$1$2\n*L\n1#1,49:1\n18#2:50\n19#2:52\n389#3:51\n*E\n"})
                        /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1$1$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector i;

                            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                            @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1$1$2$invokeSuspend$$inlined$filter$1$2", f = "ImageEditFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                            /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$observeOverlayRefreshTriggers$1$1$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                int I$0;
                                Object L$0;
                                Object L$1;
                                Object L$2;
                                Object L$3;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector) {
                                this.i = flowCollector;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.label;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.label = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                }
                                Object obj2 = anonymousClass1.result;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i2 = anonymousClass1.label;
                                if (i2 == 0) {
                                    ResultKt.throwOnFailure(obj2);
                                    FlowCollector flowCollector = this.i;
                                    if (!((TemplateImageItem) obj).isVideoSlot()) {
                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                        anonymousClass1.I$0 = 0;
                                        anonymousClass1.label = 1;
                                        if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                } else {
                                    if (i2 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj2);
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public Object collect(FlowCollector<? super TemplateImageItem> flowCollector, Continuation continuation) {
                            Object objCollect = flowFilterNotNull.collect(new AnonymousClass2(flowCollector), continuation);
                            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                        }
                    }, new Function2() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.image.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return Boolean.valueOf(ImageEditFragment$observeOverlayRefreshTriggers$1.AnonymousClass1.AnonymousClass2.invokeSuspend$lambda$1((TemplateImageItem) obj2, (TemplateImageItem) obj3));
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
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ImageEditFragment imageEditFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = imageEditFragment;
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
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C04371(this.this$0, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditFragment$observeOverlayRefreshTriggers$1(ImageEditFragment imageEditFragment, Continuation<? super ImageEditFragment$observeOverlayRefreshTriggers$1> continuation) {
        super(2, continuation);
        this.this$0 = imageEditFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditFragment$observeOverlayRefreshTriggers$1(this.this$0, continuation);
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
        return ((ImageEditFragment$observeOverlayRefreshTriggers$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
