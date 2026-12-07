package com.heytap.health.watchface.business.creation.category.template.fragment;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.sporthealth.blib.adapter.JVBrecvAdapter;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.x4a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment$onViewCreated$1$2$1", f = "ImageNormalTabFragment.kt", i = {}, l = {377}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageNormalTabFragment$onViewCreated$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ JVBrecvAdapter<x4a> $brecvAdapter;
    int label;
    final /* synthetic */ ImageNormalTabFragment this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment$onViewCreated$1$2$1$1", f = "ImageNormalTabFragment.kt", i = {}, l = {378}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nImageNormalTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageNormalTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageNormalTabFragment$onViewCreated$1$2$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,1224:1\n49#2:1225\n51#2:1229\n46#3:1226\n51#3:1228\n105#4:1227\n*S KotlinDebug\n*F\n+ 1 ImageNormalTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageNormalTabFragment$onViewCreated$1$2$1$1\n*L\n378#1:1225\n378#1:1229\n378#1:1226\n378#1:1228\n378#1:1227\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment$onViewCreated$1$2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ JVBrecvAdapter<x4a> $brecvAdapter;
        int label;
        final /* synthetic */ ImageNormalTabFragment this$0;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nImageNormalTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageNormalTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageNormalTabFragment$onViewCreated$1$2$1$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1224:1\n1573#2:1225\n1604#2,4:1226\n*S KotlinDebug\n*F\n+ 1 ImageNormalTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageNormalTabFragment$onViewCreated$1$2$1$1$2\n*L\n379#1:1225\n379#1:1226,4\n*E\n"})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment$onViewCreated$1$2$1$1$a */
        public static final class a<T> implements FlowCollector {
            public final /* synthetic */ ImageNormalTabFragment i;
            public final /* synthetic */ JVBrecvAdapter<x4a> j;

            public a(ImageNormalTabFragment imageNormalTabFragment, JVBrecvAdapter<x4a> jVBrecvAdapter) {
                this.i = imageNormalTabFragment;
                this.j = jVBrecvAdapter;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<TemplateImageItem> list, Continuation<? super Unit> continuation) {
                List<TemplateImageItem> list2 = list;
                ImageNormalTabFragment imageNormalTabFragment = this.i;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                int i = 0;
                for (T t : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(new x4a(imageNormalTabFragment.m0(), (TemplateImageItem) t, i));
                    i = i2;
                }
                List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
                mutableList.add(0, new x4a(this.i.m0(), null, 0, 6, null));
                JVBrecvAdapter<x4a> jVBrecvAdapter = this.j;
                if (jVBrecvAdapter != null) {
                    jVBrecvAdapter.refreshAllData(mutableList);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ImageNormalTabFragment imageNormalTabFragment, JVBrecvAdapter<x4a> jVBrecvAdapter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = imageNormalTabFragment;
            this.$brecvAdapter = jVBrecvAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$brecvAdapter, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final StateFlow<TemplateUiState> stateFlowG1 = this.this$0.p0().g1();
                Flow<List<? extends TemplateImageItem>> flow = new Flow<List<? extends TemplateImageItem>>() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment$onViewCreated$1$2$1$1$invokeSuspend$$inlined$map$1

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ImageNormalTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageNormalTabFragment$onViewCreated$1$2$1$1\n*L\n1#1,49:1\n50#2:50\n378#3:51\n*E\n"})
                    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment$onViewCreated$1$2$1$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector i;

                        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment$onViewCreated$1$2$1$1$invokeSuspend$$inlined$map$1$2", f = "ImageNormalTabFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                        /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment$onViewCreated$1$2$1$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
                                List<TemplateImageItem> listB = ((TemplateUiState) obj).getImage().b();
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(listB, anonymousClass1) == coroutine_suspended) {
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
                    public Object collect(FlowCollector<? super List<? extends TemplateImageItem>> flowCollector, Continuation continuation) {
                        Object objCollect = stateFlowG1.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                a aVar = new a(this.this$0, this.$brecvAdapter);
                this.label = 1;
                if (flow.collect(aVar, this) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageNormalTabFragment$onViewCreated$1$2$1(ImageNormalTabFragment imageNormalTabFragment, JVBrecvAdapter<x4a> jVBrecvAdapter, Continuation<? super ImageNormalTabFragment$onViewCreated$1$2$1> continuation) {
        super(2, continuation);
        this.this$0 = imageNormalTabFragment;
        this.$brecvAdapter = jVBrecvAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageNormalTabFragment$onViewCreated$1$2$1(this.this$0, this.$brecvAdapter, continuation);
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$brecvAdapter, null);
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
        return ((ImageNormalTabFragment$onViewCreated$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
