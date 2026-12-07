package com.heytap.health.watchface.business.creation.category.template.fragment;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.oplus.aiunit.vision.TemplateUiState;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageMultiTabFragment$observeTemplateImages$1", f = "ImageMultiTabFragment.kt", i = {}, l = {163}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageMultiTabFragment$observeTemplateImages$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ImageMultiTabFragment this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageMultiTabFragment$observeTemplateImages$1$1", f = "ImageMultiTabFragment.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_SLEEP_RR_INTERVAL_DATA_DETAIL_VALUE}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.ImageMultiTabFragment$observeTemplateImages$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ImageMultiTabFragment this$0;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.ImageMultiTabFragment$observeTemplateImages$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C04481<T> implements FlowCollector {
            public final /* synthetic */ ImageMultiTabFragment i;

            public C04481(ImageMultiTabFragment imageMultiTabFragment) {
                this.i = imageMultiTabFragment;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(TemplateUiState templateUiState, Continuation<? super Unit> continuation) {
                ImageMultiTabFragment$observeTemplateImages$1$1$1$emit$1 imageMultiTabFragment$observeTemplateImages$1$1$1$emit$1;
                if (continuation instanceof ImageMultiTabFragment$observeTemplateImages$1$1$1$emit$1) {
                    imageMultiTabFragment$observeTemplateImages$1$1$1$emit$1 = (ImageMultiTabFragment$observeTemplateImages$1$1$1$emit$1) continuation;
                    int i = imageMultiTabFragment$observeTemplateImages$1$1$1$emit$1.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        imageMultiTabFragment$observeTemplateImages$1$1$1$emit$1.label = i - Integer.MIN_VALUE;
                    } else {
                        imageMultiTabFragment$observeTemplateImages$1$1$1$emit$1 = new ImageMultiTabFragment$observeTemplateImages$1$1$1$emit$1(this, continuation);
                    }
                }
                Object objWithContext = imageMultiTabFragment$observeTemplateImages$1$1$1$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = imageMultiTabFragment$observeTemplateImages$1$1$1$emit$1.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objWithContext);
                    String templateId = templateUiState.getTemplateId();
                    if (!Intrinsics.areEqual(templateId, this.i.lastObservedTemplateId)) {
                        this.i.lastObservedTemplateId = templateId;
                        this.i.presetBootstrapAttempted = false;
                        this.i.lastImageTabRefreshKey = null;
                    }
                    if (templateUiState.getImage().b().isEmpty() && !this.i.presetBootstrapAttempted) {
                        this.i.presetBootstrapAttempted = true;
                        CoroutineDispatcher io2 = Dispatchers.getIO();
                        ImageMultiTabFragment$observeTemplateImages$1$1$1$presets$1 imageMultiTabFragment$observeTemplateImages$1$1$1$presets$1 = new ImageMultiTabFragment$observeTemplateImages$1$1$1$presets$1(this.i, null);
                        imageMultiTabFragment$observeTemplateImages$1$1$1$emit$1.L$0 = templateUiState;
                        imageMultiTabFragment$observeTemplateImages$1$1$1$emit$1.L$1 = SpillingKt.nullOutSpilledVariable(templateId);
                        imageMultiTabFragment$observeTemplateImages$1$1$1$emit$1.label = 1;
                        objWithContext = BuildersKt.withContext(io2, imageMultiTabFragment$observeTemplateImages$1$1$1$presets$1, imageMultiTabFragment$observeTemplateImages$1$1$1$emit$1);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    this.i.C1(templateUiState, false, "collect");
                    return Unit.INSTANCE;
                }
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                templateUiState = (TemplateUiState) imageMultiTabFragment$observeTemplateImages$1$1$1$emit$1.L$0;
                ResultKt.throwOnFailure(objWithContext);
                List list = (List) objWithContext;
                if (!list.isEmpty()) {
                    TemplateEditViewModel.e2(this.i.p0(), list, false, 2, null);
                    return Unit.INSTANCE;
                }
                this.i.C1(templateUiState, false, "collect");
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ImageMultiTabFragment imageMultiTabFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = imageMultiTabFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<TemplateUiState> stateFlowG1 = this.this$0.p0().g1();
                C04481 c04481 = new C04481(this.this$0);
                this.label = 1;
                if (stateFlowG1.collect(c04481, this) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageMultiTabFragment$observeTemplateImages$1(ImageMultiTabFragment imageMultiTabFragment, Continuation<? super ImageMultiTabFragment$observeTemplateImages$1> continuation) {
        super(2, continuation);
        this.this$0 = imageMultiTabFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageMultiTabFragment$observeTemplateImages$1(this.this$0, continuation);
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
        return ((ImageMultiTabFragment$observeTemplateImages$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
