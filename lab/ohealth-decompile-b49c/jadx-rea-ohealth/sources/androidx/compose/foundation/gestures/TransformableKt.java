package androidx.compose.foundation.gestures;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.gestures.TransformEvent;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.constraintlayout.motion.widget.Key;
import androidx.core.app.NotificationCompat;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.Channel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a<\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\tH\u0082@¢\u0006\u0002\u0010\u000b\u001a<\u0010\f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\t2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u0004H\u0007\u001a&\u0010\f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u0004¨\u0006\u0012"}, d2 = {"detectZoom", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "panZoomLock", "", AppConfig.CHANNEL, "Lkotlinx/coroutines/channels/Channel;", "Landroidx/compose/foundation/gestures/TransformEvent;", "canPan", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;ZLkotlinx/coroutines/channels/Channel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transformable", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/gestures/TransformableState;", "lockRotationOnZoomPan", "enabled", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransformable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,277:1\n101#2,2:278\n33#2,6:280\n103#2:286\n33#2,6:287\n101#2,2:293\n33#2,6:295\n103#2:301\n101#2,2:302\n33#2,6:304\n103#2:310\n*S KotlinDebug\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableKt\n*L\n219#1:278,2\n219#1:280,6\n219#1:286\n253#1:287,6\n264#1:293,2\n264#1:295,6\n264#1:301\n265#1:302,2\n265#1:304,6\n265#1:310\n*E\n"})
/* loaded from: classes.dex */
public final class TransformableKt {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableKt", f = "Transformable.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {216, 218, 262}, m = "detectZoom", n = {"$this$detectZoom", AppConfig.CHANNEL, "canPan", "panZoomLock", Key.ROTATION, "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "$this$detectZoom", AppConfig.CHANNEL, "canPan", "panZoomLock", Key.ROTATION, "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "$this$detectZoom", AppConfig.CHANNEL, "canPan", NotificationCompat.CATEGORY_EVENT, "panZoomLock", Key.ROTATION, "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "canceled"}, s = {"L$0", "L$1", "L$2", "Z$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "L$0", "L$1", "L$2", "Z$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "L$0", "L$1", "L$2", "L$3", "Z$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "I$2"})
    /* renamed from: androidx.compose.foundation.gestures.TransformableKt$detectZoom$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        float F$1;
        float F$2;
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TransformableKt.detectZoom(null, false, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x02b2, code lost:
    
        if (r6 != 0) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02b4, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02b9 A[EDGE_INSN: B:103:0x02b9->B:92:0x02b9 BREAK  A[LOOP:0: B:86:0x02a4->B:91:0x02b6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x014d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02c9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0288 -> B:85:0x0297). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object detectZoom(AwaitPointerEventScope awaitPointerEventScope, boolean z, Channel<TransformEvent> channel, Function1<? super Offset, Boolean> function1, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Channel<TransformEvent> channel2;
        Function1<? super Offset, Boolean> function12;
        boolean z2;
        float f;
        long j;
        int i;
        int i2;
        float f2;
        float f3;
        AwaitPointerEventScope awaitPointerEventScope2;
        Function1<? super Offset, Boolean> function13;
        AwaitPointerEventScope awaitPointerEventScope3;
        float f4;
        float f5;
        Channel<TransformEvent> channel3;
        int size;
        int i3;
        int i4;
        AnonymousClass1 anonymousClass12;
        float f6;
        long j2;
        int i5;
        int i6;
        Object objAwaitPointerEvent;
        AwaitPointerEventScope awaitPointerEventScope4;
        PointerEvent pointerEvent;
        float f7;
        int i7;
        int i8;
        Channel<TransformEvent> channel4;
        long j3;
        float f8;
        long j4;
        int size2;
        int i9;
        int size3;
        int i10;
        int size4;
        int i11;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i12 = anonymousClass1.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i12 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        AnonymousClass1 anonymousClass13 = anonymousClass1;
        Object objAwaitPointerEvent$default = anonymousClass13.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i13 = anonymousClass13.label;
        if (i13 == 0) {
            ResultKt.throwOnFailure(objAwaitPointerEvent$default);
            long jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
            float touchSlop = awaitPointerEventScope.getViewConfiguration().getTouchSlop();
            anonymousClass13.L$0 = awaitPointerEventScope;
            channel2 = channel;
            anonymousClass13.L$1 = channel2;
            function12 = function1;
            anonymousClass13.L$2 = function12;
            z2 = z;
            anonymousClass13.Z$0 = z2;
            anonymousClass13.F$0 = 0.0f;
            anonymousClass13.F$1 = 1.0f;
            anonymousClass13.J$0 = jM1834getZeroF1C5BW0;
            anonymousClass13.I$0 = 0;
            anonymousClass13.F$2 = touchSlop;
            anonymousClass13.I$1 = 0;
            anonymousClass13.label = 1;
            if (TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope, false, null, anonymousClass13, 2, null) != coroutine_suspended) {
                f = touchSlop;
                j = jM1834getZeroF1C5BW0;
                i = 0;
                i2 = 0;
                f2 = 1.0f;
                f3 = 0.0f;
                awaitPointerEventScope2 = awaitPointerEventScope;
            }
            return coroutine_suspended;
        }
        if (i13 != 1) {
            if (i13 != 2) {
                if (i13 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = anonymousClass13.I$2;
                i7 = anonymousClass13.I$1;
                f7 = anonymousClass13.F$2;
                i8 = anonymousClass13.I$0;
                j3 = anonymousClass13.J$0;
                float f9 = anonymousClass13.F$1;
                f3 = anonymousClass13.F$0;
                boolean z3 = anonymousClass13.Z$0;
                pointerEvent = (PointerEvent) anonymousClass13.L$3;
                Function1<? super Offset, Boolean> function14 = (Function1) anonymousClass13.L$2;
                Channel<TransformEvent> channel5 = (Channel) anonymousClass13.L$1;
                AwaitPointerEventScope awaitPointerEventScope5 = (AwaitPointerEventScope) anonymousClass13.L$0;
                ResultKt.throwOnFailure(objAwaitPointerEvent$default);
                f2 = f9;
                channel4 = channel5;
                awaitPointerEventScope4 = awaitPointerEventScope5;
                function12 = function14;
                z2 = z3;
                objAwaitPointerEvent = objAwaitPointerEvent$default;
                List<PointerInputChange> changes = ((PointerEvent) objAwaitPointerEvent).getChanges();
                size3 = changes.size();
                Object obj = coroutine_suspended;
                i10 = 0;
                while (true) {
                    if (i10 >= size3) {
                        break;
                    }
                    if (changes.get(i10).isConsumed()) {
                        break;
                    }
                    i10++;
                }
                boolean z4 = false;
                if (i4 == 0 && !z4) {
                    List<PointerInputChange> changes2 = pointerEvent.getChanges();
                    size4 = changes2.size();
                    for (i11 = 0; i11 < size4; i11++) {
                        if (changes2.get(i11).getPressed()) {
                            i = i7;
                            f = f7;
                            i2 = i8;
                            channel2 = channel4;
                            j = j3;
                            awaitPointerEventScope2 = awaitPointerEventScope4;
                            coroutine_suspended = obj;
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            i = anonymousClass13.I$1;
            f = anonymousClass13.F$2;
            i2 = anonymousClass13.I$0;
            j = anonymousClass13.J$0;
            float f10 = anonymousClass13.F$1;
            float f11 = anonymousClass13.F$0;
            boolean z5 = anonymousClass13.Z$0;
            Function1<? super Offset, Boolean> function15 = (Function1) anonymousClass13.L$2;
            Channel<TransformEvent> channel6 = (Channel) anonymousClass13.L$1;
            AwaitPointerEventScope awaitPointerEventScope6 = (AwaitPointerEventScope) anonymousClass13.L$0;
            ResultKt.throwOnFailure(objAwaitPointerEvent$default);
            f5 = f10;
            channel3 = channel6;
            z2 = z5;
            f4 = f11;
            function13 = function15;
            awaitPointerEventScope3 = awaitPointerEventScope6;
            PointerEvent pointerEvent2 = (PointerEvent) objAwaitPointerEvent$default;
            List<PointerInputChange> changes3 = pointerEvent2.getChanges();
            size = changes3.size();
            int i14 = i;
            i3 = 0;
            while (true) {
                if (i3 >= size) {
                    i4 = 0;
                    break;
                }
                if (changes3.get(i3).isConsumed()) {
                    i4 = 1;
                    break;
                }
                i3++;
            }
            if (i4 != 0) {
                float fCalculateZoom = TransformGestureDetectorKt.calculateZoom(pointerEvent2);
                float fCalculateRotation = TransformGestureDetectorKt.calculateRotation(pointerEvent2);
                float f12 = f5;
                float f13 = f4;
                long jCalculatePan = TransformGestureDetectorKt.calculatePan(pointerEvent2);
                if (i2 == 0) {
                    f6 = f12 * fCalculateZoom;
                    float f14 = f13 + fCalculateRotation;
                    long jM1823plusMKHz9U = Offset.m1823plusMKHz9U(j, jCalculatePan);
                    int i15 = i2;
                    float fCalculateCentroidSize = TransformGestureDetectorKt.calculateCentroidSize(pointerEvent2, false);
                    float fAbs = Math.abs(1 - f6) * fCalculateCentroidSize;
                    float fAbs2 = Math.abs(((3.1415927f * f14) * fCalculateCentroidSize) / 180.0f);
                    float fM1816getDistanceimpl = Offset.m1816getDistanceimpl(jM1823plusMKHz9U);
                    if (fAbs > f || fAbs2 > f || (fM1816getDistanceimpl > f && function13.invoke(Offset.m1807boximpl(jCalculatePan)).booleanValue())) {
                        i5 = (!z2 || fAbs2 >= f) ? 0 : 1;
                        channel3.mo6364trySendJP2dKIU(TransformEvent.TransformStarted.INSTANCE);
                        j4 = jM1823plusMKHz9U;
                        i6 = 1;
                    } else {
                        i5 = i14;
                        j4 = jM1823plusMKHz9U;
                        i6 = i15;
                    }
                    f8 = f14;
                } else {
                    f6 = f12;
                    f8 = f13;
                    j4 = j;
                    i5 = i14;
                    i6 = i2;
                }
                if (i6 == 0) {
                    anonymousClass12 = anonymousClass13;
                } else {
                    float f15 = i5 != 0 ? 0.0f : fCalculateRotation;
                    if (f15 == 0.0f && fCalculateZoom == 1.0f) {
                        anonymousClass12 = anonymousClass13;
                        if (!Offset.m1815equalsimpl0(jCalculatePan, Offset.INSTANCE.m1834getZeroF1C5BW0()) && function13.invoke(Offset.m1807boximpl(jCalculatePan)).booleanValue()) {
                        }
                        List<PointerInputChange> changes4 = pointerEvent2.getChanges();
                        size2 = changes4.size();
                        for (i9 = 0; i9 < size2; i9++) {
                            PointerInputChange pointerInputChange = changes4.get(i9);
                            if (PointerEventKt.positionChanged(pointerInputChange)) {
                                pointerInputChange.consume();
                            }
                        }
                    } else {
                        anonymousClass12 = anonymousClass13;
                    }
                    channel3.mo6364trySendJP2dKIU(new TransformEvent.TransformDelta(fCalculateZoom, jCalculatePan, f15, null));
                    List<PointerInputChange> changes42 = pointerEvent2.getChanges();
                    size2 = changes42.size();
                    while (i9 < size2) {
                    }
                }
                j2 = j4;
                f3 = f8;
            } else {
                int i16 = i2;
                anonymousClass12 = anonymousClass13;
                channel3.mo6364trySendJP2dKIU(TransformEvent.TransformStopped.INSTANCE);
                f6 = f5;
                f3 = f4;
                j2 = j;
                i5 = i14;
                i6 = i16;
            }
            PointerEventPass pointerEventPass = PointerEventPass.Final;
            AnonymousClass1 anonymousClass14 = anonymousClass12;
            anonymousClass14.L$0 = awaitPointerEventScope3;
            anonymousClass14.L$1 = channel3;
            anonymousClass14.L$2 = function13;
            anonymousClass14.L$3 = pointerEvent2;
            anonymousClass14.Z$0 = z2;
            anonymousClass14.F$0 = f3;
            anonymousClass14.F$1 = f6;
            anonymousClass14.J$0 = j2;
            anonymousClass14.I$0 = i6;
            anonymousClass14.F$2 = f;
            anonymousClass14.I$1 = i5;
            anonymousClass14.I$2 = i4;
            anonymousClass14.label = 3;
            objAwaitPointerEvent = awaitPointerEventScope3.awaitPointerEvent(pointerEventPass, anonymousClass14);
            if (objAwaitPointerEvent != coroutine_suspended) {
                awaitPointerEventScope4 = awaitPointerEventScope3;
                function12 = function13;
                pointerEvent = pointerEvent2;
                long j5 = j2;
                f7 = f;
                i7 = i5;
                i8 = i6;
                channel4 = channel3;
                anonymousClass13 = anonymousClass14;
                f2 = f6;
                j3 = j5;
                List<PointerInputChange> changes5 = ((PointerEvent) objAwaitPointerEvent).getChanges();
                size3 = changes5.size();
                Object obj2 = coroutine_suspended;
                i10 = 0;
                while (true) {
                    if (i10 >= size3) {
                    }
                    i10++;
                }
                boolean z42 = false;
                if (i4 == 0) {
                    List<PointerInputChange> changes22 = pointerEvent.getChanges();
                    size4 = changes22.size();
                    while (i11 < size4) {
                    }
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        i = anonymousClass13.I$1;
        f = anonymousClass13.F$2;
        i2 = anonymousClass13.I$0;
        j = anonymousClass13.J$0;
        f2 = anonymousClass13.F$1;
        f3 = anonymousClass13.F$0;
        boolean z6 = anonymousClass13.Z$0;
        function12 = (Function1) anonymousClass13.L$2;
        Channel<TransformEvent> channel7 = (Channel) anonymousClass13.L$1;
        awaitPointerEventScope2 = (AwaitPointerEventScope) anonymousClass13.L$0;
        ResultKt.throwOnFailure(objAwaitPointerEvent$default);
        z2 = z6;
        channel2 = channel7;
        anonymousClass13.L$0 = awaitPointerEventScope2;
        anonymousClass13.L$1 = channel2;
        anonymousClass13.L$2 = function12;
        anonymousClass13.L$3 = null;
        anonymousClass13.Z$0 = z2;
        anonymousClass13.F$0 = f3;
        anonymousClass13.F$1 = f2;
        anonymousClass13.J$0 = j;
        anonymousClass13.I$0 = i2;
        anonymousClass13.F$2 = f;
        anonymousClass13.I$1 = i;
        anonymousClass13.label = 2;
        objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, null, anonymousClass13, 1, null);
        if (objAwaitPointerEvent$default != coroutine_suspended) {
            float f16 = f3;
            f5 = f2;
            channel3 = channel2;
            f4 = f16;
            AwaitPointerEventScope awaitPointerEventScope7 = awaitPointerEventScope2;
            function13 = function12;
            awaitPointerEventScope3 = awaitPointerEventScope7;
            PointerEvent pointerEvent22 = (PointerEvent) objAwaitPointerEvent$default;
            List<PointerInputChange> changes32 = pointerEvent22.getChanges();
            size = changes32.size();
            int i142 = i;
            i3 = 0;
            while (true) {
                if (i3 >= size) {
                }
                i3++;
            }
            if (i4 != 0) {
            }
            PointerEventPass pointerEventPass2 = PointerEventPass.Final;
            AnonymousClass1 anonymousClass142 = anonymousClass12;
            anonymousClass142.L$0 = awaitPointerEventScope3;
            anonymousClass142.L$1 = channel3;
            anonymousClass142.L$2 = function13;
            anonymousClass142.L$3 = pointerEvent22;
            anonymousClass142.Z$0 = z2;
            anonymousClass142.F$0 = f3;
            anonymousClass142.F$1 = f6;
            anonymousClass142.J$0 = j2;
            anonymousClass142.I$0 = i6;
            anonymousClass142.F$2 = f;
            anonymousClass142.I$1 = i5;
            anonymousClass142.I$2 = i4;
            anonymousClass142.label = 3;
            objAwaitPointerEvent = awaitPointerEventScope3.awaitPointerEvent(pointerEventPass2, anonymousClass142);
            if (objAwaitPointerEvent != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    @NotNull
    public static final Modifier transformable(@NotNull Modifier modifier, @NotNull TransformableState transformableState, boolean z, boolean z2) {
        return transformable(modifier, transformableState, new Function1<Offset, Boolean>() { // from class: androidx.compose.foundation.gestures.TransformableKt.transformable.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Offset offset) {
                return m413invokek4lQ0M(offset.getPackedValue());
            }

            @NotNull
            /* renamed from: invoke-k-4lQ0M, reason: not valid java name */
            public final Boolean m413invokek4lQ0M(long j) {
                return Boolean.TRUE;
            }
        }, z, z2);
    }

    public static /* synthetic */ Modifier transformable$default(Modifier modifier, TransformableState transformableState, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        return transformable(modifier, transformableState, z, z2);
    }

    @ExperimentalFoundationApi
    @NotNull
    public static final Modifier transformable(@NotNull Modifier modifier, @NotNull TransformableState transformableState, @NotNull Function1<? super Offset, Boolean> function1, boolean z, boolean z2) {
        return modifier.then(new TransformableElement(transformableState, function1, z, z2));
    }

    public static /* synthetic */ Modifier transformable$default(Modifier modifier, TransformableState transformableState, Function1 function1, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        return transformable(modifier, transformableState, function1, z, z2);
    }
}
