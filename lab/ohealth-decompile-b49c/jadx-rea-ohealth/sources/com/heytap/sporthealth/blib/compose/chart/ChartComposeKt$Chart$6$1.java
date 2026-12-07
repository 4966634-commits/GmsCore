package com.heytap.sporthealth.blib.compose.chart;

import android.view.View;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Velocity;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sporthealth.blib.compose.chart.ChartComposeKt$Chart$6$1", f = "ChartCompose.kt", i = {0}, l = {492}, m = "invokeSuspend", n = {"$this$pointerInput"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class ChartComposeKt$Chart$6$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $canScroll;
    final /* synthetic */ float $chartRectBottomPx;
    final /* synthetic */ float $chartRectLeftPx;
    final /* synthetic */ float $chartRectRightPx;
    final /* synthetic */ float $chartRectTopPx;
    final /* synthetic */ State<Float> $currentMarkerHitRadiusPx$delegate;
    final /* synthetic */ State<MutableState<Integer>> $currentMarkerIndexState$delegate;
    final /* synthetic */ State<List<Long>> $currentMarkerTimestamps$delegate;
    final /* synthetic */ State<Function1<Integer, Unit>> $currentOnMarkerChange$delegate;
    final /* synthetic */ State<Function2<Long, ChartScrollDirection, Long>> $currentOnScrollEnd$delegate;
    final /* synthetic */ State<Function1<Long, Unit>> $currentOnVisibleStartChange$delegate;
    final /* synthetic */ MutableState<Long> $currentVisibleStart$delegate;
    final /* synthetic */ float $minFlingVelocityPx;
    final /* synthetic */ Pair<Long, Long> $minMax;
    final /* synthetic */ float $parentHandoffSlop;
    final /* synthetic */ long $scrollMax;
    final /* synthetic */ ChartScrollSnapUnit $scrollSnapUnit;
    final /* synthetic */ MutableState<Pair<Long, Long>> $snapAnimationRequest$delegate;
    final /* synthetic */ View $view;
    final /* synthetic */ ViewConfiguration $viewConfiguration;
    final /* synthetic */ float $xPxUnitGesture;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sporthealth.blib.compose.chart.ChartComposeKt$Chart$6$1$1", f = "ChartCompose.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {493, 574, 577}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "velocityTracker", "dragStartX", "latestPointerX", "latestPointerUptime", "visibleStartAtDown", "latestVisibleStart", "isDragging", "hasConsumedDrag", "isLongPressSelecting", "longPressCheckFinished", "totalDragX", "elapsed", "remaining", "$this$awaitEachGesture", "down", "velocityTracker", "dragStartX", "latestPointerX", "latestPointerUptime", "visibleStartAtDown", "latestVisibleStart", "isDragging", "hasConsumedDrag", "isLongPressSelecting", "longPressCheckFinished", "totalDragX"}, s = {"L$0", "L$0", "L$1", "L$2", "F$0", "F$1", "J$0", "J$1", "J$2", "I$0", "I$1", "I$2", "I$3", "F$2", "J$3", "J$4", "L$0", "L$1", "L$2", "F$0", "F$1", "J$0", "J$1", "J$2", "I$0", "I$1", "I$2", "I$3", "F$2"})
    @SourceDebugExtension({"SMAP\nChartCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartCompose.kt\ncom/heytap/sporthealth/blib/compose/chart/ChartComposeKt$Chart$6$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1394:1\n2423#2,14:1395\n*S KotlinDebug\n*F\n+ 1 ChartCompose.kt\ncom/heytap/sporthealth/blib/compose/chart/ChartComposeKt$Chart$6$1$1\n*L\n527#1:1395,14\n*E\n"})
    /* renamed from: com.heytap.sporthealth.blib.compose.chart.ChartComposeKt$Chart$6$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $canScroll;
        final /* synthetic */ float $chartRectBottomPx;
        final /* synthetic */ float $chartRectLeftPx;
        final /* synthetic */ float $chartRectRightPx;
        final /* synthetic */ float $chartRectTopPx;
        final /* synthetic */ State<Float> $currentMarkerHitRadiusPx$delegate;
        final /* synthetic */ State<MutableState<Integer>> $currentMarkerIndexState$delegate;
        final /* synthetic */ State<List<Long>> $currentMarkerTimestamps$delegate;
        final /* synthetic */ State<Function1<Integer, Unit>> $currentOnMarkerChange$delegate;
        final /* synthetic */ State<Function2<Long, ChartScrollDirection, Long>> $currentOnScrollEnd$delegate;
        final /* synthetic */ State<Function1<Long, Unit>> $currentOnVisibleStartChange$delegate;
        final /* synthetic */ MutableState<Long> $currentVisibleStart$delegate;
        final /* synthetic */ float $minFlingVelocityPx;
        final /* synthetic */ Pair<Long, Long> $minMax;
        final /* synthetic */ float $parentHandoffSlop;
        final /* synthetic */ long $scrollMax;
        final /* synthetic */ ChartScrollSnapUnit $scrollSnapUnit;
        final /* synthetic */ MutableState<Pair<Long, Long>> $snapAnimationRequest$delegate;
        final /* synthetic */ View $view;
        final /* synthetic */ ViewConfiguration $viewConfiguration;
        final /* synthetic */ float $xPxUnitGesture;
        float F$0;
        float F$1;
        float F$2;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        long J$1;
        long J$2;
        long J$3;
        long J$4;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(float f, float f2, float f3, float f4, View view, ViewConfiguration viewConfiguration, float f5, Pair<Long, Long> pair, long j, boolean z, float f6, float f7, MutableState<Pair<Long, Long>> mutableState, MutableState<Long> mutableState2, State<? extends MutableState<Integer>> state, State<? extends List<Long>> state2, State<Float> state3, State<? extends Function1<? super Integer, Unit>> state4, State<? extends Function1<? super Long, Unit>> state5, ChartScrollSnapUnit chartScrollSnapUnit, State<? extends Function2<? super Long, ? super ChartScrollDirection, Long>> state6, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$chartRectLeftPx = f;
            this.$chartRectRightPx = f2;
            this.$chartRectTopPx = f3;
            this.$chartRectBottomPx = f4;
            this.$view = view;
            this.$viewConfiguration = viewConfiguration;
            this.$xPxUnitGesture = f5;
            this.$minMax = pair;
            this.$scrollMax = j;
            this.$canScroll = z;
            this.$parentHandoffSlop = f6;
            this.$minFlingVelocityPx = f7;
            this.$snapAnimationRequest$delegate = mutableState;
            this.$currentVisibleStart$delegate = mutableState2;
            this.$currentMarkerIndexState$delegate = state;
            this.$currentMarkerTimestamps$delegate = state2;
            this.$currentMarkerHitRadiusPx$delegate = state3;
            this.$currentOnMarkerChange$delegate = state4;
            this.$currentOnVisibleStartChange$delegate = state5;
            this.$scrollSnapUnit = chartScrollSnapUnit;
            this.$currentOnScrollEnd$delegate = state6;
        }

        private static final boolean invokeSuspend$selectMarkerAt(float f, float f2, State<? extends MutableState<Integer>> state, State<? extends List<Long>> state2, State<Float> state3, State<? extends Function1<? super Integer, Unit>> state4, float f3, long j, boolean z, boolean z2, boolean z3) {
            Integer num;
            MutableState mutableStateP = ChartComposeKt.p(state);
            if (mutableStateP == null || f <= 0.0f) {
                return false;
            }
            List listO = ChartComposeKt.o(state2);
            int iIntValue = -1;
            if (!listO.isEmpty()) {
                long j2 = j + ((long) ((f3 - f2) / f));
                Iterator<Integer> it = CollectionsKt.getIndices(listO).iterator();
                if (it.hasNext()) {
                    Integer next = it.next();
                    if (it.hasNext()) {
                        long jAbs = Math.abs(((Number) listO.get(next.intValue())).longValue() - j2);
                        do {
                            Integer next2 = it.next();
                            long jAbs2 = Math.abs(((Number) listO.get(next2.intValue())).longValue() - j2);
                            if (jAbs > jAbs2) {
                                next = next2;
                                jAbs = jAbs2;
                            }
                        } while (it.hasNext());
                    }
                    num = next;
                } else {
                    num = null;
                }
                Integer num2 = num;
                int iIntValue2 = num2 != null ? num2.intValue() : 0;
                float fLongValue = f2 + ((((Number) listO.get(iIntValue2)).longValue() - j) * f);
                if (!z || ((Number) mutableStateP.getValue()).intValue() != iIntValue2) {
                    if (Math.abs(f3 - fLongValue) <= ChartComposeKt.t(state3)) {
                        iIntValue = iIntValue2;
                    } else if (z2) {
                        iIntValue = ((Number) mutableStateP.getValue()).intValue();
                    }
                }
            } else if (z2) {
                iIntValue = ((Number) mutableStateP.getValue()).intValue();
            }
            boolean z4 = ((Number) mutableStateP.getValue()).intValue() != iIntValue;
            if (z4 || z3) {
                mutableStateP.setValue(Integer.valueOf(iIntValue));
                Function1 function1Q = ChartComposeKt.q(state4);
                if (function1Q != null) {
                    function1Q.invoke(Integer.valueOf(iIntValue));
                }
            }
            return z4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$chartRectLeftPx, this.$chartRectRightPx, this.$chartRectTopPx, this.$chartRectBottomPx, this.$view, this.$viewConfiguration, this.$xPxUnitGesture, this.$minMax, this.$scrollMax, this.$canScroll, this.$parentHandoffSlop, this.$minFlingVelocityPx, this.$snapAnimationRequest$delegate, this.$currentVisibleStart$delegate, this.$currentMarkerIndexState$delegate, this.$currentMarkerTimestamps$delegate, this.$currentMarkerHitRadiusPx$delegate, this.$currentOnMarkerChange$delegate, this.$currentOnVisibleStartChange$delegate, this.$scrollSnapUnit, this.$currentOnScrollEnd$delegate, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x00a8, code lost:
        
            if (r1 == r6) goto L14;
         */
        /* JADX WARN: Path cross not found for [B:72:0x02fd, B:73:0x02ff], limit reached: 117 */
        /* JADX WARN: Path cross not found for [B:75:0x0305, B:72:0x02fd], limit reached: 117 */
        /* JADX WARN: Removed duplicated region for block: B:115:0x0416  */
        /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0112 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x01dd  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x01f5  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0252  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0368  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0135 -> B:41:0x01f3). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x01dd -> B:40:0x01e2). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            float f;
            Object objAwaitFirstDown$default;
            PointerInputChange pointerInputChange;
            VelocityTracker velocityTracker;
            long jK;
            float fM1818getXimpl;
            float f2;
            long uptimeMillis;
            long j;
            float f3;
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            VelocityTracker velocityTracker2;
            Object objAwaitPointerEvent$default;
            Object obj2;
            PointerInputChange pointerInputChange2;
            long j2;
            int i7;
            PointerEvent pointerEvent;
            long j3;
            VelocityTracker velocityTracker3;
            float f4;
            boolean z;
            long j4;
            AwaitPointerEventScope awaitPointerEventScope;
            AwaitPointerEventScope awaitPointerEventScope2 = (AwaitPointerEventScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i8 = this.label;
            if (i8 == 0) {
                f = 0.0f;
                ResultKt.throwOnFailure(obj);
                this.L$0 = awaitPointerEventScope2;
                this.label = 1;
                objAwaitFirstDown$default = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope2, false, null, this, 2, null);
            } else if (i8 == 1) {
                f = 0.0f;
                ResultKt.throwOnFailure(obj);
                objAwaitFirstDown$default = obj;
            } else if (i8 == 2) {
                f = 0.0f;
                float f5 = this.F$2;
                int i9 = this.I$3;
                int i10 = this.I$2;
                int i11 = this.I$1;
                int i12 = this.I$0;
                long j5 = this.J$2;
                long j6 = this.J$1;
                long j7 = this.J$0;
                float f6 = this.F$1;
                float f7 = this.F$0;
                f3 = f5;
                VelocityTracker velocityTracker4 = (VelocityTracker) this.L$2;
                PointerInputChange pointerInputChange3 = (PointerInputChange) this.L$1;
                ResultKt.throwOnFailure(obj);
                i7 = i9;
                i5 = i10;
                j2 = j5;
                i3 = i11;
                pointerInputChange2 = pointerInputChange3;
                pointerEvent = (PointerEvent) obj;
                uptimeMillis = j7;
                j3 = j6;
                velocityTracker3 = velocityTracker4;
                obj2 = coroutine_suspended;
                f4 = f6;
                f2 = f7;
                i4 = i12;
                i2 = i5;
                if (pointerEvent != null) {
                }
                if (i4 != 0) {
                }
                i5 = i2;
                long j8 = jK;
                long j9 = j;
                this.L$0 = awaitPointerEventScope2;
                this.L$1 = pointerInputChange;
                this.L$2 = velocityTracker;
                this.F$0 = f2;
                this.F$1 = fM1818getXimpl;
                this.J$0 = uptimeMillis;
                this.J$1 = j8;
                this.J$2 = j9;
                this.I$0 = i4;
                this.I$1 = i3;
                this.I$2 = i5;
                i6 = i;
                this.I$3 = i6;
                PointerInputChange pointerInputChange4 = pointerInputChange;
                this.F$2 = f3;
                this.label = 3;
                velocityTracker2 = velocityTracker;
                objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, null, this, 1, null);
                obj2 = coroutine_suspended;
                if (objAwaitPointerEvent$default != obj2) {
                }
            } else {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                float f8 = this.F$2;
                int i13 = this.I$3;
                int i14 = this.I$2;
                int i15 = this.I$1;
                int i16 = this.I$0;
                long j10 = this.J$2;
                long j11 = this.J$1;
                f = 0.0f;
                long j12 = this.J$0;
                float f9 = this.F$1;
                float f10 = this.F$0;
                f3 = f8;
                VelocityTracker velocityTracker5 = (VelocityTracker) this.L$2;
                PointerInputChange pointerInputChange5 = (PointerInputChange) this.L$1;
                ResultKt.throwOnFailure(obj);
                i5 = i14;
                velocityTracker2 = velocityTracker5;
                objAwaitPointerEvent$default = obj;
                long j13 = j10;
                f2 = f10;
                i4 = i16;
                fM1818getXimpl = f9;
                uptimeMillis = j12;
                long j14 = j11;
                i6 = i13;
                i3 = i15;
                obj2 = coroutine_suspended;
                pointerInputChange2 = pointerInputChange5;
                VelocityTracker velocityTracker6 = velocityTracker2;
                pointerEvent = (PointerEvent) objAwaitPointerEvent$default;
                velocityTracker3 = velocityTracker6;
                j3 = j14;
                f4 = fM1818getXimpl;
                j2 = j13;
                i7 = i6;
                i2 = i5;
                if (pointerEvent != null) {
                    AwaitPointerEventScope awaitPointerEventScope3 = awaitPointerEventScope2;
                    PointerInputChange pointerInputChange6 = (PointerInputChange) CollectionsKt.firstOrNull((List) pointerEvent.getChanges());
                    if (pointerInputChange6 != null) {
                        velocityTracker3.m3295addPositionUv8p0NA(pointerInputChange6.getUptimeMillis(), pointerInputChange6.getPosition());
                        fM1818getXimpl = Offset.m1818getXimpl(pointerInputChange6.getPosition());
                        uptimeMillis = pointerInputChange6.getUptimeMillis();
                        if (i2 != 0) {
                            ChartComposeKt.g0(this.$view, true);
                            if (invokeSuspend$selectMarkerAt(this.$xPxUnitGesture, this.$chartRectLeftPx, this.$currentMarkerIndexState$delegate, this.$currentMarkerTimestamps$delegate, this.$currentMarkerHitRadiusPx$delegate, this.$currentOnMarkerChange$delegate, Offset.m1818getXimpl(pointerInputChange6.getPosition()), j3, false, true, false)) {
                                this.$view.performHapticFeedback(4);
                            }
                            pointerInputChange6.consume();
                            if (pointerInputChange6.getPressed()) {
                                coroutine_suspended = obj2;
                                velocityTracker = velocityTracker3;
                                pointerInputChange = pointerInputChange2;
                                j = j2;
                                i = i7;
                                jK = j3;
                                awaitPointerEventScope2 = awaitPointerEventScope3;
                            } else {
                                ChartComposeKt.g0(this.$view, false);
                            }
                        } else {
                            float fM1818getXimpl2 = Offset.m1818getXimpl(pointerInputChange6.getPosition()) - Offset.m1818getXimpl(pointerInputChange6.getPreviousPosition());
                            f3 += fM1818getXimpl2;
                            if (i4 == 0 && Math.abs(f3) > this.$viewConfiguration.getTouchSlop()) {
                                i4 = 1;
                            }
                            if (i4 != 0 && fM1818getXimpl2 != f) {
                                float f11 = this.$xPxUnitGesture;
                                if (f11 > f) {
                                    long jCoerceIn = RangesKt.coerceIn(j2 + ((long) ((-fM1818getXimpl2) / f11)), this.$minMax.getFirst().longValue(), this.$scrollMax);
                                    if (jCoerceIn != j2) {
                                        ChartComposeKt.g0(this.$view, true);
                                        pointerInputChange6.consume();
                                        ChartComposeKt.l(this.$currentVisibleStart$delegate, jCoerceIn);
                                        Function1 function1R = ChartComposeKt.r(this.$currentOnVisibleStartChange$delegate);
                                        if (function1R != null) {
                                            function1R.invoke(Boxing.boxLong(jCoerceIn));
                                        }
                                        j4 = jCoerceIn;
                                        z = false;
                                        i3 = 1;
                                        if (pointerInputChange6.getPressed()) {
                                        }
                                    } else if (this.$canScroll || Math.abs(f3) > this.$parentHandoffSlop) {
                                        z = false;
                                        ChartComposeKt.g0(this.$view, false);
                                        j4 = j2;
                                        if (pointerInputChange6.getPressed()) {
                                            coroutine_suspended = obj2;
                                            velocityTracker = velocityTracker3;
                                            pointerInputChange = pointerInputChange2;
                                            i = i7;
                                            j = j4;
                                            jK = j3;
                                            awaitPointerEventScope2 = awaitPointerEventScope3;
                                        } else {
                                            ChartComposeKt.g0(this.$view, z);
                                            if (i4 == 0 || (!this.$canScroll && i3 == 0 && Math.abs(f3) <= this.$parentHandoffSlop)) {
                                                Boxing.boxBoolean(invokeSuspend$selectMarkerAt(this.$xPxUnitGesture, this.$chartRectLeftPx, this.$currentMarkerIndexState$delegate, this.$currentMarkerTimestamps$delegate, this.$currentMarkerHitRadiusPx$delegate, this.$currentOnMarkerChange$delegate, f2, j3, true, false, true));
                                            } else if (i3 != 0) {
                                                float fM4605getXimpl = Velocity.m4605getXimpl(velocityTracker3.m3296calculateVelocity9UxMQ8M());
                                                ChartScrollDirection chartScrollDirection = Math.abs(fM4605getXimpl) < this.$minFlingVelocityPx ? ChartScrollDirection.NORMAL : fM4605getXimpl < f ? ChartScrollDirection.FORWARD : ChartScrollDirection.BACKWARD;
                                                long jR = ChartComposeKt.R(this.$scrollSnapUnit, this.$minMax, this.$scrollMax, j4);
                                                if (chartScrollDirection == ChartScrollDirection.NORMAL) {
                                                    ChartComposeKt.n(this.$snapAnimationRequest$delegate, TuplesKt.to(Boxing.boxLong(j4), Boxing.boxLong(jR)));
                                                } else {
                                                    Function2 function2S = ChartComposeKt.s(this.$currentOnScrollEnd$delegate);
                                                    if (function2S != null) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        ChartComposeKt.g0(this.$view, true);
                                    }
                                }
                            }
                            z = false;
                            j4 = j2;
                            if (pointerInputChange6.getPressed()) {
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (ChartComposeKt.p(this.$currentMarkerIndexState$delegate) == null || ChartComposeKt.o(this.$currentMarkerTimestamps$delegate).isEmpty() || this.$xPxUnitGesture <= f) {
                    awaitPointerEventScope = awaitPointerEventScope2;
                } else {
                    ChartComposeKt.g0(this.$view, true);
                    awaitPointerEventScope = awaitPointerEventScope2;
                    invokeSuspend$selectMarkerAt(this.$xPxUnitGesture, this.$chartRectLeftPx, this.$currentMarkerIndexState$delegate, this.$currentMarkerTimestamps$delegate, this.$currentMarkerHitRadiusPx$delegate, this.$currentOnMarkerChange$delegate, f4, j3, false, true, false);
                    this.$view.performHapticFeedback(0);
                    i2 = 1;
                }
                coroutine_suspended = obj2;
                velocityTracker = velocityTracker3;
                pointerInputChange = pointerInputChange2;
                j = j2;
                fM1818getXimpl = f4;
                jK = j3;
                awaitPointerEventScope2 = awaitPointerEventScope;
                i = 1;
                if (i4 != 0 && i2 == 0 && i == 0) {
                    Object obj3 = coroutine_suspended;
                    i5 = i2;
                    long j15 = j;
                    long jCoerceAtLeast = RangesKt.coerceAtLeast(uptimeMillis - pointerInputChange.getUptimeMillis(), 0L);
                    long longPressTimeoutMillis = this.$viewConfiguration.getLongPressTimeoutMillis() - jCoerceAtLeast;
                    if (longPressTimeoutMillis > 0) {
                        ChartComposeKt$Chart$6$1$1$event$1 chartComposeKt$Chart$6$1$1$event$1 = new ChartComposeKt$Chart$6$1$1$event$1(null);
                        this.L$0 = awaitPointerEventScope2;
                        this.L$1 = pointerInputChange;
                        this.L$2 = velocityTracker;
                        this.F$0 = f2;
                        this.F$1 = fM1818getXimpl;
                        this.J$0 = uptimeMillis;
                        this.J$1 = jK;
                        long j16 = jK;
                        j2 = j15;
                        this.J$2 = j2;
                        this.I$0 = i4;
                        this.I$1 = i3;
                        this.I$2 = i5;
                        int i17 = i;
                        this.I$3 = i17;
                        i7 = i17;
                        this.F$2 = f3;
                        this.J$3 = jCoerceAtLeast;
                        this.J$4 = longPressTimeoutMillis;
                        this.label = 2;
                        Object objWithTimeoutOrNull = awaitPointerEventScope2.withTimeoutOrNull(longPressTimeoutMillis, chartComposeKt$Chart$6$1$1$event$1, this);
                        coroutine_suspended = obj3;
                        if (objWithTimeoutOrNull != coroutine_suspended) {
                            pointerInputChange2 = pointerInputChange;
                            pointerEvent = (PointerEvent) objWithTimeoutOrNull;
                            uptimeMillis = uptimeMillis;
                            j3 = j16;
                            velocityTracker3 = velocityTracker;
                            obj2 = coroutine_suspended;
                            f4 = fM1818getXimpl;
                            f2 = f2;
                            i4 = i4;
                            i2 = i5;
                            if (pointerEvent != null) {
                            }
                            if (i4 != 0) {
                            }
                            i5 = i2;
                            long j82 = jK;
                            long j92 = j;
                            this.L$0 = awaitPointerEventScope2;
                            this.L$1 = pointerInputChange;
                            this.L$2 = velocityTracker;
                            this.F$0 = f2;
                            this.F$1 = fM1818getXimpl;
                            this.J$0 = uptimeMillis;
                            this.J$1 = j82;
                            this.J$2 = j92;
                            this.I$0 = i4;
                            this.I$1 = i3;
                            this.I$2 = i5;
                            i6 = i;
                            this.I$3 = i6;
                            PointerInputChange pointerInputChange42 = pointerInputChange;
                            this.F$2 = f3;
                            this.label = 3;
                            velocityTracker2 = velocityTracker;
                            objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, null, this, 1, null);
                            obj2 = coroutine_suspended;
                            if (objAwaitPointerEvent$default != obj2) {
                            }
                        }
                        return coroutine_suspended;
                    }
                    pointerInputChange2 = pointerInputChange;
                    velocityTracker3 = velocityTracker;
                    j3 = jK;
                    f4 = fM1818getXimpl;
                    j2 = j15;
                    obj2 = obj3;
                    i2 = i5;
                    pointerEvent = null;
                    i7 = i;
                    if (pointerEvent != null) {
                    }
                    if (i4 != 0) {
                    }
                    i5 = i2;
                    long j822 = jK;
                    long j922 = j;
                    this.L$0 = awaitPointerEventScope2;
                    this.L$1 = pointerInputChange;
                    this.L$2 = velocityTracker;
                    this.F$0 = f2;
                    this.F$1 = fM1818getXimpl;
                    this.J$0 = uptimeMillis;
                    this.J$1 = j822;
                    this.J$2 = j922;
                    this.I$0 = i4;
                    this.I$1 = i3;
                    this.I$2 = i5;
                    i6 = i;
                    this.I$3 = i6;
                    PointerInputChange pointerInputChange422 = pointerInputChange;
                    this.F$2 = f3;
                    this.label = 3;
                    velocityTracker2 = velocityTracker;
                    objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, null, this, 1, null);
                    obj2 = coroutine_suspended;
                    if (objAwaitPointerEvent$default != obj2) {
                    }
                } else {
                    i5 = i2;
                    long j8222 = jK;
                    long j9222 = j;
                    this.L$0 = awaitPointerEventScope2;
                    this.L$1 = pointerInputChange;
                    this.L$2 = velocityTracker;
                    this.F$0 = f2;
                    this.F$1 = fM1818getXimpl;
                    this.J$0 = uptimeMillis;
                    this.J$1 = j8222;
                    this.J$2 = j9222;
                    this.I$0 = i4;
                    this.I$1 = i3;
                    this.I$2 = i5;
                    i6 = i;
                    this.I$3 = i6;
                    PointerInputChange pointerInputChange4222 = pointerInputChange;
                    this.F$2 = f3;
                    this.label = 3;
                    velocityTracker2 = velocityTracker;
                    objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, null, this, 1, null);
                    obj2 = coroutine_suspended;
                    if (objAwaitPointerEvent$default != obj2) {
                        return obj2;
                    }
                    j13 = j9222;
                    j14 = j8222;
                    pointerInputChange2 = pointerInputChange4222;
                    VelocityTracker velocityTracker62 = velocityTracker2;
                    pointerEvent = (PointerEvent) objAwaitPointerEvent$default;
                    velocityTracker3 = velocityTracker62;
                    j3 = j14;
                    f4 = fM1818getXimpl;
                    j2 = j13;
                    i7 = i6;
                    i2 = i5;
                    if (pointerEvent != null) {
                    }
                    if (i4 != 0) {
                    }
                    i5 = i2;
                    long j82222 = jK;
                    long j92222 = j;
                    this.L$0 = awaitPointerEventScope2;
                    this.L$1 = pointerInputChange;
                    this.L$2 = velocityTracker;
                    this.F$0 = f2;
                    this.F$1 = fM1818getXimpl;
                    this.J$0 = uptimeMillis;
                    this.J$1 = j82222;
                    this.J$2 = j92222;
                    this.I$0 = i4;
                    this.I$1 = i3;
                    this.I$2 = i5;
                    i6 = i;
                    this.I$3 = i6;
                    PointerInputChange pointerInputChange42222 = pointerInputChange;
                    this.F$2 = f3;
                    this.label = 3;
                    velocityTracker2 = velocityTracker;
                    objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, null, this, 1, null);
                    obj2 = coroutine_suspended;
                    if (objAwaitPointerEvent$default != obj2) {
                    }
                }
            }
            pointerInputChange = (PointerInputChange) objAwaitFirstDown$default;
            float fM1818getXimpl3 = Offset.m1818getXimpl(pointerInputChange.getPosition());
            if (this.$chartRectLeftPx <= fM1818getXimpl3 && fM1818getXimpl3 <= this.$chartRectRightPx) {
                float fM1819getYimpl = Offset.m1819getYimpl(pointerInputChange.getPosition());
                if (this.$chartRectTopPx <= fM1819getYimpl && fM1819getYimpl <= this.$chartRectBottomPx) {
                    ChartComposeKt.n(this.$snapAnimationRequest$delegate, null);
                    ChartComposeKt.g0(this.$view, true);
                    velocityTracker = new VelocityTracker();
                    velocityTracker.m3295addPositionUv8p0NA(pointerInputChange.getUptimeMillis(), pointerInputChange.getPosition());
                    float fM1818getXimpl4 = Offset.m1818getXimpl(pointerInputChange.getPosition());
                    long uptimeMillis2 = pointerInputChange.getUptimeMillis();
                    jK = ChartComposeKt.k(this.$currentVisibleStart$delegate);
                    fM1818getXimpl = fM1818getXimpl4;
                    f2 = fM1818getXimpl;
                    uptimeMillis = uptimeMillis2;
                    j = jK;
                    f3 = f;
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    if (i4 != 0) {
                    }
                    i5 = i2;
                    long j822222 = jK;
                    long j922222 = j;
                    this.L$0 = awaitPointerEventScope2;
                    this.L$1 = pointerInputChange;
                    this.L$2 = velocityTracker;
                    this.F$0 = f2;
                    this.F$1 = fM1818getXimpl;
                    this.J$0 = uptimeMillis;
                    this.J$1 = j822222;
                    this.J$2 = j922222;
                    this.I$0 = i4;
                    this.I$1 = i3;
                    this.I$2 = i5;
                    i6 = i;
                    this.I$3 = i6;
                    PointerInputChange pointerInputChange422222 = pointerInputChange;
                    this.F$2 = f3;
                    this.label = 3;
                    velocityTracker2 = velocityTracker;
                    objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, null, this, 1, null);
                    obj2 = coroutine_suspended;
                    if (objAwaitPointerEvent$default != obj2) {
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChartComposeKt$Chart$6$1(float f, float f2, float f3, float f4, View view, ViewConfiguration viewConfiguration, float f5, Pair<Long, Long> pair, long j, boolean z, float f6, float f7, MutableState<Pair<Long, Long>> mutableState, MutableState<Long> mutableState2, State<? extends MutableState<Integer>> state, State<? extends List<Long>> state2, State<Float> state3, State<? extends Function1<? super Integer, Unit>> state4, State<? extends Function1<? super Long, Unit>> state5, ChartScrollSnapUnit chartScrollSnapUnit, State<? extends Function2<? super Long, ? super ChartScrollDirection, Long>> state6, Continuation<? super ChartComposeKt$Chart$6$1> continuation) {
        super(2, continuation);
        this.$chartRectLeftPx = f;
        this.$chartRectRightPx = f2;
        this.$chartRectTopPx = f3;
        this.$chartRectBottomPx = f4;
        this.$view = view;
        this.$viewConfiguration = viewConfiguration;
        this.$xPxUnitGesture = f5;
        this.$minMax = pair;
        this.$scrollMax = j;
        this.$canScroll = z;
        this.$parentHandoffSlop = f6;
        this.$minFlingVelocityPx = f7;
        this.$snapAnimationRequest$delegate = mutableState;
        this.$currentVisibleStart$delegate = mutableState2;
        this.$currentMarkerIndexState$delegate = state;
        this.$currentMarkerTimestamps$delegate = state2;
        this.$currentMarkerHitRadiusPx$delegate = state3;
        this.$currentOnMarkerChange$delegate = state4;
        this.$currentOnVisibleStartChange$delegate = state5;
        this.$scrollSnapUnit = chartScrollSnapUnit;
        this.$currentOnScrollEnd$delegate = state6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChartComposeKt$Chart$6$1 chartComposeKt$Chart$6$1 = new ChartComposeKt$Chart$6$1(this.$chartRectLeftPx, this.$chartRectRightPx, this.$chartRectTopPx, this.$chartRectBottomPx, this.$view, this.$viewConfiguration, this.$xPxUnitGesture, this.$minMax, this.$scrollMax, this.$canScroll, this.$parentHandoffSlop, this.$minFlingVelocityPx, this.$snapAnimationRequest$delegate, this.$currentVisibleStart$delegate, this.$currentMarkerIndexState$delegate, this.$currentMarkerTimestamps$delegate, this.$currentMarkerHitRadiusPx$delegate, this.$currentOnMarkerChange$delegate, this.$currentOnVisibleStartChange$delegate, this.$scrollSnapUnit, this.$currentOnScrollEnd$delegate, continuation);
        chartComposeKt$Chart$6$1.L$0 = obj;
        return chartComposeKt$Chart$6$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((ChartComposeKt$Chart$6$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$chartRectLeftPx, this.$chartRectRightPx, this.$chartRectTopPx, this.$chartRectBottomPx, this.$view, this.$viewConfiguration, this.$xPxUnitGesture, this.$minMax, this.$scrollMax, this.$canScroll, this.$parentHandoffSlop, this.$minFlingVelocityPx, this.$snapAnimationRequest$delegate, this.$currentVisibleStart$delegate, this.$currentMarkerIndexState$delegate, this.$currentMarkerTimestamps$delegate, this.$currentMarkerHitRadiusPx$delegate, this.$currentOnMarkerChange$delegate, this.$currentOnVisibleStartChange$delegate, this.$scrollSnapUnit, this.$currentOnScrollEnd$delegate, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(pointerInputScope);
            this.label = 1;
            if (ForEachGestureKt.awaitEachGesture(pointerInputScope, anonymousClass1, this) == coroutine_suspended) {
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
