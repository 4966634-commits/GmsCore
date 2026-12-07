package com.heytap.health.sunshine.ui.compose;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import com.oplus.aiunit.vision.SunshineAdviceItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.ui.compose.DayDetailKt$SunshineAdviceChart$3$1", f = "DayDetail.kt", i = {0}, l = {674}, m = "invokeSuspend", n = {"$this$pointerInput"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nDayDetail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DayDetail.kt\ncom/heytap/health/sunshine/ui/compose/DayDetailKt$SunshineAdviceChart$3$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,991:1\n154#2:992\n154#2:993\n*S KotlinDebug\n*F\n+ 1 DayDetail.kt\ncom/heytap/health/sunshine/ui/compose/DayDetailKt$SunshineAdviceChart$3$1\n*L\n679#1:992\n694#1:993\n*E\n"})
/* loaded from: classes11.dex */
public final class DayDetailKt$SunshineAdviceChart$3$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<IntSize> $chartSize$delegate;
    final /* synthetic */ List<SunshineAdviceItem> $items;
    final /* synthetic */ int $maxUv;
    final /* synthetic */ MutableState<Integer> $selectedIndex$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DayDetailKt$SunshineAdviceChart$3$1(List<SunshineAdviceItem> list, int i, MutableState<IntSize> mutableState, MutableState<Integer> mutableState2, Continuation<? super DayDetailKt$SunshineAdviceChart$3$1> continuation) {
        super(2, continuation);
        this.$items = list;
        this.$maxUv = i;
        this.$chartSize$delegate = mutableState;
        this.$selectedIndex$delegate = mutableState2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(List list, PointerInputScope pointerInputScope, int i, MutableState mutableState, MutableState mutableState2, Offset offset) {
        float fM4540getWidthimpl = IntSize.m4540getWidthimpl(DayDetailKt.a0(mutableState));
        float fM4539getHeightimpl = IntSize.m4539getHeightimpl(DayDetailKt.a0(mutableState));
        if (list.isEmpty() || fM4540getWidthimpl <= 0.0f) {
            return Unit.INSTANCE;
        }
        float fMo305toPx0680j_4 = fM4539getHeightimpl - pointerInputScope.mo305toPx0680j_4(Dp.m4370constructorimpl(40));
        if (Offset.m1819getYimpl(offset.getPackedValue()) < 0.0f || Offset.m1819getYimpl(offset.getPackedValue()) > fMo305toPx0680j_4) {
            DayDetailKt.X(mutableState2, -1);
            return Unit.INSTANCE;
        }
        float size = list.size() > 1 ? fM4540getWidthimpl / (list.size() - 1) : 0.0f;
        if (size <= 0.0f) {
            DayDetailKt.X(mutableState2, -1);
            return Unit.INSTANCE;
        }
        int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(Offset.m1818getXimpl(offset.getPackedValue()) / size), 0, list.size() - 1);
        if (Offset.m1819getYimpl(offset.getPackedValue()) < (fMo305toPx0680j_4 - (((((SunshineAdviceItem) list.get(iCoerceIn)).getUvIndex() != null ? r6.intValue() : 0) / i) * fMo305toPx0680j_4)) - pointerInputScope.mo305toPx0680j_4(Dp.m4370constructorimpl(20))) {
            DayDetailKt.X(mutableState2, -1);
            return Unit.INSTANCE;
        }
        DayDetailKt.X(mutableState2, DayDetailKt.W(mutableState2) != iCoerceIn ? iCoerceIn : -1);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DayDetailKt$SunshineAdviceChart$3$1 dayDetailKt$SunshineAdviceChart$3$1 = new DayDetailKt$SunshineAdviceChart$3$1(this.$items, this.$maxUv, this.$chartSize$delegate, this.$selectedIndex$delegate, continuation);
        dayDetailKt$SunshineAdviceChart$3$1.L$0 = obj;
        return dayDetailKt$SunshineAdviceChart$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((DayDetailKt$SunshineAdviceChart$3$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final List<SunshineAdviceItem> list = this.$items;
            final int i2 = this.$maxUv;
            final MutableState<IntSize> mutableState = this.$chartSize$delegate;
            final MutableState<Integer> mutableState2 = this.$selectedIndex$delegate;
            Function1 function1 = new Function1() { // from class: com.heytap.health.sunshine.ui.compose.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return DayDetailKt$SunshineAdviceChart$3$1.invokeSuspend$lambda$0(list, pointerInputScope, i2, mutableState, mutableState2, (Offset) obj2);
                }
            };
            this.L$0 = SpillingKt.nullOutSpilledVariable(pointerInputScope);
            this.label = 1;
            if (TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, function1, this, 7, null) == coroutine_suspended) {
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
}
