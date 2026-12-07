package com.heytap.health.watchface.business.creation.category.template.fragment;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.heytap.health.watch.watchface.business.view.ColorPickerView;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.hen;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.TimeTabFragment$observeTimeColorSelection$1", f = "TimeTabFragment.kt", i = {}, l = {404}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TimeTabFragment$observeTimeColorSelection$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TimeTabFragment this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.TimeTabFragment$observeTimeColorSelection$1$1", f = "TimeTabFragment.kt", i = {}, l = {405}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.TimeTabFragment$observeTimeColorSelection$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ TimeTabFragment this$0;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.TimeTabFragment$observeTimeColorSelection$1$1$a */
        public static final class a<T> implements FlowCollector {
            public final /* synthetic */ TimeTabFragment i;

            public a(TimeTabFragment timeTabFragment) {
                this.i = timeTabFragment;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(TemplateUiState templateUiState, Continuation<? super Unit> continuation) {
                ColorPickerView colorPickerView = this.i.colorPicker;
                if (colorPickerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("colorPicker");
                    colorPickerView = null;
                }
                if (colorPickerView.V()) {
                    return Unit.INSTANCE;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(templateUiState.getSelectedPreviewPageIndex());
                sb.append('|');
                TemplateTimeState templateTimeStateF = templateUiState.getTimeRender().f();
                sb.append(templateTimeStateF.getTimeStyleId());
                sb.append('|');
                sb.append(templateTimeStateF.getFontId());
                sb.append('|');
                sb.append(templateTimeStateF.getFontWeightId());
                sb.append('|');
                sb.append(templateTimeStateF.getColorHex());
                sb.append('|');
                sb.append(templateTimeStateF.getFinalColorHex());
                sb.append('|');
                sb.append(templateTimeStateF.getColorShade());
                sb.append('|');
                sb.append(templateUiState.getTimeColorPickSource());
                sb.append('|');
                String timeColorStyleCurrent = templateUiState.getTimeColorStyleCurrent();
                if (timeColorStyleCurrent == null) {
                    timeColorStyleCurrent = "";
                }
                sb.append(timeColorStyleCurrent);
                sb.append('|');
                sb.append(templateUiState.t().hashCode());
                String string = sb.toString();
                if (Intrinsics.areEqual(string, this.i.lastTimeColorRefreshKey)) {
                    return Unit.INSTANCE;
                }
                this.i.lastTimeColorRefreshKey = string;
                hen henVar = this.i.currentPalette;
                if (henVar == null) {
                    return Unit.INSTANCE;
                }
                this.i.U1(henVar, templateUiState.getTimeRender().f(), this.i.currentStyle);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TimeTabFragment timeTabFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = timeTabFragment;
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
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeTabFragment$observeTimeColorSelection$1(TimeTabFragment timeTabFragment, Continuation<? super TimeTabFragment$observeTimeColorSelection$1> continuation) {
        super(2, continuation);
        this.this$0 = timeTabFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeTabFragment$observeTimeColorSelection$1(this.this$0, continuation);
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
        return ((TimeTabFragment$observeTimeColorSelection$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
