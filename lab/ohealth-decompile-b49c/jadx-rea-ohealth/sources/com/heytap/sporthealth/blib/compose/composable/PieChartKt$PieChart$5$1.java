package com.heytap.sporthealth.blib.compose.composable;

import android.util.Log;
import android.util.Range;
import androidx.camera.video.AudioStats;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.media3.extractor.ts.TsExtractor;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sporthealth.blib.compose.composable.PieChartKt$PieChart$5$1", f = "PieChart.kt", i = {0}, l = {TsExtractor.TS_STREAM_TYPE_DTS_HD}, m = "invokeSuspend", n = {"$this$pointerInput"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class PieChartKt$PieChart$5$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Float> $angles;
    final /* synthetic */ Function1<Integer, Unit> $clickPositionCallback;
    final /* synthetic */ float $defaultAngle;
    final /* synthetic */ List<Float> $points;
    final /* synthetic */ float $radius;
    final /* synthetic */ MutableState<Integer> $showSelectIndex$delegate;
    final /* synthetic */ float $strokeWidth;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PieChartKt$PieChart$5$1(float f, float f2, List<Float> list, float f3, List<Float> list2, Function1<? super Integer, Unit> function1, MutableState<Integer> mutableState, Continuation<? super PieChartKt$PieChart$5$1> continuation) {
        super(2, continuation);
        this.$radius = f;
        this.$defaultAngle = f2;
        this.$angles = list;
        this.$strokeWidth = f3;
        this.$points = list2;
        this.$clickPositionCallback = function1;
        this.$showSelectIndex$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(float f, float f2, List list, float f3, List list2, Function1 function1, MutableState mutableState, Offset offset) {
        float fM1818getXimpl = Offset.m1818getXimpl(offset.getPackedValue()) - f;
        float fM1819getYimpl = Offset.m1819getYimpl(offset.getPackedValue()) - f;
        float fSqrt = (float) Math.sqrt((fM1818getXimpl * fM1818getXimpl) + (fM1819getYimpl * fM1819getYimpl));
        double degrees = Math.toDegrees(Math.atan2(fM1819getYimpl, fM1818getXimpl));
        Log.d("pointerInput", "originTouchAngle" + degrees);
        double d = degrees - ((double) f2);
        while (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
            d += LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
        }
        while (d >= 360.0d) {
            d -= LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
        }
        int iH = PieChartKt.H(list, d, fSqrt, new Range(Float.valueOf(f - f3), Float.valueOf(f)));
        Log.d("pointerInput", "touchAngle" + d + "; selectPosition" + iH);
        if (iH >= 0 && iH < list2.size()) {
            PieChartKt.y(mutableState, iH);
            if (function1 != null) {
                function1.invoke(Integer.valueOf(iH));
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PieChartKt$PieChart$5$1 pieChartKt$PieChart$5$1 = new PieChartKt$PieChart$5$1(this.$radius, this.$defaultAngle, this.$angles, this.$strokeWidth, this.$points, this.$clickPositionCallback, this.$showSelectIndex$delegate, continuation);
        pieChartKt$PieChart$5$1.L$0 = obj;
        return pieChartKt$PieChart$5$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((PieChartKt$PieChart$5$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final float f = this.$radius;
            final float f2 = this.$defaultAngle;
            final List<Float> list = this.$angles;
            final float f3 = this.$strokeWidth;
            final List<Float> list2 = this.$points;
            final Function1<Integer, Unit> function1 = this.$clickPositionCallback;
            final MutableState<Integer> mutableState = this.$showSelectIndex$delegate;
            Function1 function12 = new Function1() { // from class: com.heytap.sporthealth.blib.compose.composable.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PieChartKt$PieChart$5$1.invokeSuspend$lambda$0(f, f2, list, f3, list2, function1, mutableState, (Offset) obj2);
                }
            };
            this.L$0 = SpillingKt.nullOutSpilledVariable(pointerInputScope);
            this.label = 1;
            if (TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, function12, this, 7, null) == coroutine_suspended) {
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
