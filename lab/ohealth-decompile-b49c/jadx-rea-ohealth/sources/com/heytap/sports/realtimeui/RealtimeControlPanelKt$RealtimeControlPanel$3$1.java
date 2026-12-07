package com.heytap.sports.realtimeui;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.runtime.MutableState;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.realtimeui.RealtimeControlPanelKt$RealtimeControlPanel$3$1", f = "RealtimeControlPanel.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_RELAX_DATA_BIG_CORE_DETAIL_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class RealtimeControlPanelKt$RealtimeControlPanel$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $isDragging$delegate;
    final /* synthetic */ MutableState<Float> $panelHeightPx$delegate;
    final /* synthetic */ MutableState<Float> $releaseHeightVelocityPx$delegate;
    final /* synthetic */ float $targetHeightPx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealtimeControlPanelKt$RealtimeControlPanel$3$1(float f, MutableState<Boolean> mutableState, MutableState<Float> mutableState2, MutableState<Float> mutableState3, Continuation<? super RealtimeControlPanelKt$RealtimeControlPanel$3$1> continuation) {
        super(2, continuation);
        this.$targetHeightPx = f;
        this.$isDragging$delegate = mutableState;
        this.$panelHeightPx$delegate = mutableState2;
        this.$releaseHeightVelocityPx$delegate = mutableState3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(MutableState mutableState, Animatable animatable) {
        RealtimeControlPanelKt.W(mutableState, ((Number) animatable.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RealtimeControlPanelKt$RealtimeControlPanel$3$1(this.$targetHeightPx, this.$isDragging$delegate, this.$panelHeightPx$delegate, this.$releaseHeightVelocityPx$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RealtimeControlPanelKt$RealtimeControlPanel$3$1 realtimeControlPanelKt$RealtimeControlPanel$3$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (RealtimeControlPanelKt.X(this.$isDragging$delegate) || Math.abs(RealtimeControlPanelKt.V(this.$panelHeightPx$delegate) - this.$targetHeightPx) < 0.5f) {
                return Unit.INSTANCE;
            }
            Animatable animatableAnimatable$default = AnimatableKt.Animatable$default(RealtimeControlPanelKt.V(this.$panelHeightPx$delegate), 0.0f, 2, null);
            Float fBoxFloat = Boxing.boxFloat(this.$targetHeightPx);
            SpringSpec springSpecH1 = RealtimeControlPanelKt.h1();
            Float fBoxFloat2 = Boxing.boxFloat(RealtimeControlPanelKt.Z(this.$releaseHeightVelocityPx$delegate));
            final MutableState<Float> mutableState = this.$panelHeightPx$delegate;
            Function1 function1 = new Function1() { // from class: com.heytap.sports.realtimeui.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RealtimeControlPanelKt$RealtimeControlPanel$3$1.invokeSuspend$lambda$0(mutableState, (Animatable) obj2);
                }
            };
            this.label = 1;
            realtimeControlPanelKt$RealtimeControlPanel$3$1 = this;
            if (animatableAnimatable$default.animateTo(fBoxFloat, springSpecH1, fBoxFloat2, function1, realtimeControlPanelKt$RealtimeControlPanel$3$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            realtimeControlPanelKt$RealtimeControlPanel$3$1 = this;
        }
        RealtimeControlPanelKt.a0(realtimeControlPanelKt$RealtimeControlPanel$3$1.$releaseHeightVelocityPx$delegate, 0.0f);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RealtimeControlPanelKt$RealtimeControlPanel$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
