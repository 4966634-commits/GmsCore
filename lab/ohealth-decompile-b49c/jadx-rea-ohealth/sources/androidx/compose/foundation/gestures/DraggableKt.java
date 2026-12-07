package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.input.pointer.util.VelocityTrackerKt;
import androidx.compose.ui.unit.Velocity;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import java.util.List;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u009c\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u001a!\u0010\b\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0007¢\u0006\u0002\u0010\t\u001aR\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b*\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u0017\u001aY\u0010\u0018\u001a\u00020\u0010*\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u00102\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001aÉ\u0001\u0010\"\u001a\u00020#*\u00020#2\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020\u00102\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\b\b\u0002\u0010\u0011\u001a\u00020\u00102>\b\u0002\u0010*\u001a8\b\u0001\u0012\u0004\u0012\u00020,\u0012\u0013\u0012\u00110\r¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000700\u0012\u0006\u0012\u0004\u0018\u0001010+¢\u0006\u0002\b22>\b\u0002\u00103\u001a8\b\u0001\u0012\u0004\u0012\u00020,\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(4\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000700\u0012\u0006\u0012\u0004\u0018\u0001010+¢\u0006\u0002\b22\b\b\u0002\u0010\u001e\u001a\u00020\u0010¢\u0006\u0002\u00105\u001aG\u00106\u001a\u00020\u0010*\u00020\u000e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u00052\u0006\u00107\u001a\u0002082\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b:\u0010;\u001a\u001e\u0010<\u001a\u00020\u0006*\u00020\r2\u0006\u0010%\u001a\u00020&H\u0002ø\u0001\u0000¢\u0006\u0004\b=\u0010>\u001a\u001e\u0010<\u001a\u00020\u0006*\u00020?2\u0006\u0010%\u001a\u00020&H\u0002ø\u0001\u0000¢\u0006\u0004\b@\u0010>\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A"}, d2 = {"NoOpDragScope", "Landroidx/compose/foundation/gestures/DragScope;", "DraggableState", "Landroidx/compose/foundation/gestures/DraggableState;", "onDelta", "Lkotlin/Function1;", "", "", "rememberDraggableState", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/gestures/DraggableState;", "awaitDownAndSlop", "Lkotlin/Pair;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "canDrag", "", "startDragImmediately", "Lkotlin/Function0;", "velocityTracker", "Landroidx/compose/ui/input/pointer/util/VelocityTracker;", "pointerDirectionConfig", "Landroidx/compose/foundation/gestures/PointerDirectionConfig;", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/input/pointer/util/VelocityTracker;Landroidx/compose/foundation/gestures/PointerDirectionConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitDrag", "startEvent", "initialDelta", AppConfig.CHANNEL, "Lkotlinx/coroutines/channels/SendChannel;", "Landroidx/compose/foundation/gestures/DragEvent;", "reverseDirection", "hasDragged", "awaitDrag-Su4bsnU", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/ui/input/pointer/PointerInputChange;JLandroidx/compose/ui/input/pointer/util/VelocityTracker;Lkotlinx/coroutines/channels/SendChannel;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "draggable", "Landroidx/compose/ui/Modifier;", "state", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "enabled", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "onDragStarted", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/ParameterName;", "name", "startedPosition", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "onDragStopped", "velocity", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/DraggableState;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Z)Landroidx/compose/ui/Modifier;", "onDragOrUp", "pointerId", "Landroidx/compose/ui/input/pointer/PointerId;", "onDrag", "onDragOrUp-Axegvzg", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Lkotlin/jvm/functions/Function1;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toFloat", "toFloat-3MmeM6k", "(JLandroidx/compose/foundation/gestures/Orientation;)F", "Landroidx/compose/ui/unit/Velocity;", "toFloat-sF-c-tU", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Draggable.kt\nandroidx/compose/foundation/gestures/DraggableKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,680:1\n25#2:681\n1116#3,6:682\n659#4,10:688\n669#4,4:707\n673#4,38:718\n579#4,6:756\n613#4,4:762\n617#4,2:775\n619#4,8:784\n586#4,10:792\n116#5,2:698\n33#5,6:700\n118#5:706\n33#5,6:711\n118#5:717\n116#5,2:766\n33#5,6:768\n118#5:774\n33#5,6:777\n118#5:783\n*S KotlinDebug\n*F\n+ 1 Draggable.kt\nandroidx/compose/foundation/gestures/DraggableKt\n*L\n144#1:681\n144#1:682,6\n593#1:688,10\n593#1:707,4\n593#1:718,38\n640#1:756,6\n640#1:762,4\n640#1:775,2\n640#1:784,8\n640#1:792,10\n593#1:698,2\n593#1:700,6\n593#1:706\n593#1:711,6\n593#1:717\n640#1:766,2\n640#1:768,6\n640#1:774\n640#1:777,6\n640#1:783\n*E\n"})
/* loaded from: classes.dex */
public final class DraggableKt {

    @NotNull
    private static final DragScope NoOpDragScope = new DragScope() { // from class: androidx.compose.foundation.gestures.DraggableKt$NoOpDragScope$1
        @Override // androidx.compose.foundation.gestures.DragScope
        public void dragBy(float pixels) {
        }
    };

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DraggableKt", f = "Draggable.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, l = {575, 584, 689, 731}, m = "awaitDownAndSlop", n = {"$this$awaitDownAndSlop", "canDrag", "startDragImmediately", "velocityTracker", "pointerDirectionConfig", "$this$awaitDownAndSlop", "velocityTracker", "pointerDirectionConfig", "pointerDirectionConfig", "initialDelta", "postPointerSlop", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlop$iv", "totalPositionChange$iv", "pointerDirectionConfig", "initialDelta", "postPointerSlop", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "dragEvent$iv", "touchSlop$iv", "totalPositionChange$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "F$0", "J$0"})
    /* renamed from: androidx.compose.foundation.gestures.DraggableKt$awaitDownAndSlop$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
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
            return DraggableKt.awaitDownAndSlop(null, null, null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "it", "Landroidx/compose/ui/geometry/Offset;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DraggableKt$draggable$1", f = "Draggable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.gestures.DraggableKt$draggable$1, reason: invalid class name and case insensitive filesystem */
    public static final class C07291 extends SuspendLambda implements Function3<CoroutineScope, Offset, Continuation<? super Unit>, Object> {
        int label;

        public C07291(Continuation<? super C07291> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Offset offset, Continuation<? super Unit> continuation) {
            return m363invoked4ec7I(coroutineScope, offset.getPackedValue(), continuation);
        }

        @Nullable
        /* renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m363invoked4ec7I(@NotNull CoroutineScope coroutineScope, long j, @Nullable Continuation<? super Unit> continuation) {
            return new C07291(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "it", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DraggableKt$draggable$2", f = "Draggable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.gestures.DraggableKt$draggable$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<CoroutineScope, Float, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Float f, Continuation<? super Unit> continuation) {
            return invoke(coroutineScope, f.floatValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, float f, @Nullable Continuation<? super Unit> continuation) {
            return new AnonymousClass2(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "velocity", "Landroidx/compose/ui/unit/Velocity;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DraggableKt$draggable$5", f = "Draggable.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.gestures.DraggableKt$draggable$5, reason: invalid class name */
    public static final class AnonymousClass5 extends SuspendLambda implements Function3<CoroutineScope, Velocity, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function3<CoroutineScope, Float, Continuation<? super Unit>, Object> $onDragStopped;
        final /* synthetic */ Orientation $orientation;
        /* synthetic */ long J$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass5(Function3<? super CoroutineScope, ? super Float, ? super Continuation<? super Unit>, ? extends Object> function3, Orientation orientation, Continuation<? super AnonymousClass5> continuation) {
            super(3, continuation);
            this.$onDragStopped = function3;
            this.$orientation = orientation;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Velocity velocity, Continuation<? super Unit> continuation) {
            return m364invokeLuvzFrg(coroutineScope, velocity.getPackedValue(), continuation);
        }

        @Nullable
        /* renamed from: invoke-LuvzFrg, reason: not valid java name */
        public final Object m364invokeLuvzFrg(@NotNull CoroutineScope coroutineScope, long j, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$onDragStopped, this.$orientation, continuation);
            anonymousClass5.L$0 = coroutineScope;
            anonymousClass5.J$0 = j;
            return anonymousClass5.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                long j = this.J$0;
                Function3<CoroutineScope, Float, Continuation<? super Unit>, Object> function3 = this.$onDragStopped;
                Float fBoxFloat = Boxing.boxFloat(DraggableKt.m361toFloatsFctU(j, this.$orientation));
                this.label = 1;
                if (function3.invoke(coroutineScope, fBoxFloat, this) == coroutine_suspended) {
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

    @NotNull
    public static final DraggableState DraggableState(@NotNull Function1<? super Float, Unit> function1) {
        return new DefaultDraggableState(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0131, code lost:
    
        if (r1 == r3) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0287 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0253 -> B:76:0x0256). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitDownAndSlop(AwaitPointerEventScope awaitPointerEventScope, Function1<? super PointerInputChange, Boolean> function1, Function0<Boolean> function0, VelocityTracker velocityTracker, PointerDirectionConfig pointerDirectionConfig, Continuation<? super Pair<PointerInputChange, Offset>> continuation) {
        AnonymousClass1 anonymousClass1;
        Function0<Boolean> function02;
        AwaitPointerEventScope awaitPointerEventScope2;
        PointerDirectionConfig pointerDirectionConfig2;
        Function1<? super PointerInputChange, Boolean> function12;
        final VelocityTracker velocityTracker2;
        AwaitPointerEventScope awaitPointerEventScope3;
        final Ref.LongRef longRef;
        Function2 function2;
        float fM343pointerSlopE8SPZFQ;
        Ref.LongRef longRef2;
        long jM1834getZeroF1C5BW0;
        PointerEventPass pointerEventPass;
        PointerEventPass pointerEventPass2;
        Ref.LongRef longRef3;
        long j;
        Ref.LongRef longRef4;
        AnonymousClass1 anonymousClass12;
        float f;
        PointerEvent pointerEvent;
        int size;
        PointerEvent pointerEvent2;
        float f2;
        Object obj;
        PointerInputChange pointerInputChange;
        Object obj2;
        Object objAwaitPointerEvent$default;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object objAwaitFirstDown = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        int i3 = 3;
        int i4 = 0;
        int i5 = 1;
        PointerEventPass pointerEventPass3 = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwaitFirstDown);
            PointerEventPass pointerEventPass4 = PointerEventPass.Initial;
            anonymousClass1.L$0 = awaitPointerEventScope;
            anonymousClass1.L$1 = function1;
            function02 = function0;
            anonymousClass1.L$2 = function02;
            anonymousClass1.L$3 = velocityTracker;
            anonymousClass1.L$4 = pointerDirectionConfig;
            anonymousClass1.label = 1;
            objAwaitFirstDown = TapGestureDetectorKt.awaitFirstDown(awaitPointerEventScope, false, pointerEventPass4, anonymousClass1);
            if (objAwaitFirstDown != coroutine_suspended) {
                awaitPointerEventScope2 = awaitPointerEventScope;
                pointerDirectionConfig2 = pointerDirectionConfig;
                function12 = function1;
                velocityTracker2 = velocityTracker;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            pointerDirectionConfig2 = (PointerDirectionConfig) anonymousClass1.L$4;
            velocityTracker2 = (VelocityTracker) anonymousClass1.L$3;
            function02 = (Function0) anonymousClass1.L$2;
            function12 = (Function1) anonymousClass1.L$1;
            awaitPointerEventScope2 = (AwaitPointerEventScope) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objAwaitFirstDown);
        } else if (i2 == 2) {
            pointerDirectionConfig2 = (PointerDirectionConfig) anonymousClass1.L$2;
            velocityTracker2 = (VelocityTracker) anonymousClass1.L$1;
            awaitPointerEventScope3 = (AwaitPointerEventScope) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objAwaitFirstDown);
            PointerInputChange pointerInputChange2 = (PointerInputChange) objAwaitFirstDown;
            VelocityTrackerKt.addPointerInputChange(velocityTracker2, pointerInputChange2);
            longRef = new Ref.LongRef();
            Offset.Companion companion = Offset.INSTANCE;
            longRef.element = companion.m1834getZeroF1C5BW0();
            function2 = new Function2<PointerInputChange, Offset, Unit>() { // from class: androidx.compose.foundation.gestures.DraggableKt$awaitDownAndSlop$postPointerSlop$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange3, Offset offset) {
                    m362invokeUv8p0NA(pointerInputChange3, offset.getPackedValue());
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke-Uv8p0NA, reason: not valid java name */
                public final void m362invokeUv8p0NA(@NotNull PointerInputChange pointerInputChange3, long j2) {
                    VelocityTrackerKt.addPointerInputChange(velocityTracker2, pointerInputChange3);
                    pointerInputChange3.consume();
                    longRef.element = j2;
                }
            };
            long id = pointerInputChange2.getId();
            int type = pointerInputChange2.getType();
            if (!DragGestureDetectorKt.m342isPointerUpDmW0f2w(awaitPointerEventScope3.getCurrentEvent(), id)) {
                fM343pointerSlopE8SPZFQ = DragGestureDetectorKt.m343pointerSlopE8SPZFQ(awaitPointerEventScope3.getViewConfiguration(), type);
                longRef2 = new Ref.LongRef();
                longRef2.element = id;
                jM1834getZeroF1C5BW0 = companion.m1834getZeroF1C5BW0();
                anonymousClass1.L$0 = pointerDirectionConfig2;
                anonymousClass1.L$1 = longRef;
                anonymousClass1.L$2 = function2;
                anonymousClass1.L$3 = awaitPointerEventScope3;
                anonymousClass1.L$4 = longRef2;
                anonymousClass1.L$5 = pointerEventPass3;
                anonymousClass1.F$0 = fM343pointerSlopE8SPZFQ;
                anonymousClass1.J$0 = jM1834getZeroF1C5BW0;
                anonymousClass1.label = i3;
                objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope3, pointerEventPass3, anonymousClass1, i5, pointerEventPass3);
                if (objAwaitPointerEvent$default != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            pointerEventPass = null;
            pointerEventPass2 = null;
            if (pointerEventPass == null) {
            }
        } else if (i2 == 3) {
            long j2 = anonymousClass1.J$0;
            float f3 = anonymousClass1.F$0;
            longRef4 = (Ref.LongRef) anonymousClass1.L$4;
            AwaitPointerEventScope awaitPointerEventScope4 = (AwaitPointerEventScope) anonymousClass1.L$3;
            function2 = (Function2) anonymousClass1.L$2;
            longRef3 = (Ref.LongRef) anonymousClass1.L$1;
            PointerDirectionConfig pointerDirectionConfig3 = (PointerDirectionConfig) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objAwaitFirstDown);
            AnonymousClass1 anonymousClass13 = anonymousClass1;
            f = f3;
            pointerDirectionConfig2 = pointerDirectionConfig3;
            j = j2;
            anonymousClass12 = anonymousClass13;
            awaitPointerEventScope3 = awaitPointerEventScope4;
            pointerEvent = (PointerEvent) objAwaitFirstDown;
            List<PointerInputChange> changes = pointerEvent.getChanges();
            size = changes.size();
            while (true) {
                if (i4 < size) {
                }
                i4++;
                f = f2;
                pointerEvent = pointerEvent2;
                pointerEventPass3 = pointerEventPass2;
            }
            pointerInputChange = (PointerInputChange) obj;
            if (pointerInputChange != 0) {
                if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                }
                i4 = 0;
                i5 = 1;
                anonymousClass1.L$0 = pointerDirectionConfig2;
                anonymousClass1.L$1 = longRef;
                anonymousClass1.L$2 = function2;
                anonymousClass1.L$3 = awaitPointerEventScope3;
                anonymousClass1.L$4 = longRef2;
                anonymousClass1.L$5 = pointerEventPass3;
                anonymousClass1.F$0 = fM343pointerSlopE8SPZFQ;
                anonymousClass1.J$0 = jM1834getZeroF1C5BW0;
                anonymousClass1.label = i3;
                objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope3, pointerEventPass3, anonymousClass1, i5, pointerEventPass3);
                if (objAwaitPointerEvent$default != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            longRef = longRef3;
            pointerEventPass = pointerEventPass2;
            if (pointerEventPass == null) {
            }
        } else {
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = anonymousClass1.J$0;
            float f4 = anonymousClass1.F$0;
            PointerInputChange pointerInputChange3 = (PointerInputChange) anonymousClass1.L$5;
            longRef4 = (Ref.LongRef) anonymousClass1.L$4;
            AwaitPointerEventScope awaitPointerEventScope5 = (AwaitPointerEventScope) anonymousClass1.L$3;
            Function2 function22 = (Function2) anonymousClass1.L$2;
            Ref.LongRef longRef5 = (Ref.LongRef) anonymousClass1.L$1;
            PointerDirectionConfig pointerDirectionConfig4 = (PointerDirectionConfig) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objAwaitFirstDown);
            fM343pointerSlopE8SPZFQ = f4;
            pointerDirectionConfig2 = pointerDirectionConfig4;
            pointerEventPass2 = null;
            long jM1823plusMKHz9U = j3;
            awaitPointerEventScope3 = awaitPointerEventScope5;
            function2 = function22;
            longRef3 = longRef5;
            if (!pointerInputChange3.isConsumed()) {
                longRef2 = longRef4;
                longRef = longRef3;
                pointerEventPass3 = pointerEventPass2;
                i3 = 3;
                jM1834getZeroF1C5BW0 = jM1823plusMKHz9U;
                i4 = 0;
                i5 = 1;
                anonymousClass1.L$0 = pointerDirectionConfig2;
                anonymousClass1.L$1 = longRef;
                anonymousClass1.L$2 = function2;
                anonymousClass1.L$3 = awaitPointerEventScope3;
                anonymousClass1.L$4 = longRef2;
                anonymousClass1.L$5 = pointerEventPass3;
                anonymousClass1.F$0 = fM343pointerSlopE8SPZFQ;
                anonymousClass1.J$0 = jM1834getZeroF1C5BW0;
                anonymousClass1.label = i3;
                objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope3, pointerEventPass3, anonymousClass1, i5, pointerEventPass3);
                if (objAwaitPointerEvent$default != coroutine_suspended) {
                    j = jM1834getZeroF1C5BW0;
                    longRef3 = longRef;
                    longRef4 = longRef2;
                    anonymousClass12 = anonymousClass1;
                    f = fM343pointerSlopE8SPZFQ;
                    objAwaitFirstDown = objAwaitPointerEvent$default;
                    pointerEvent = (PointerEvent) objAwaitFirstDown;
                    List<PointerInputChange> changes2 = pointerEvent.getChanges();
                    size = changes2.size();
                    while (true) {
                        if (i4 < size) {
                            pointerEvent2 = pointerEvent;
                            f2 = f;
                            pointerEventPass2 = pointerEventPass3;
                            obj = pointerEventPass2;
                            break;
                        }
                        obj = changes2.get(i4);
                        pointerEventPass2 = pointerEventPass3;
                        pointerEvent2 = pointerEvent;
                        f2 = f;
                        if (PointerId.m3179equalsimpl0(((PointerInputChange) obj).getId(), longRef4.element)) {
                            break;
                        }
                        i4++;
                        f = f2;
                        pointerEvent = pointerEvent2;
                        pointerEventPass3 = pointerEventPass2;
                    }
                    pointerInputChange = (PointerInputChange) obj;
                    if (pointerInputChange != 0 && !pointerInputChange.isConsumed()) {
                        if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                            jM1823plusMKHz9U = Offset.m1823plusMKHz9U(j, Offset.m1822minusMKHz9U(pointerInputChange.getPosition(), pointerInputChange.getPreviousPosition()));
                            if (pointerDirectionConfig2.mo345calculateDeltaChangek4lQ0M(jM1823plusMKHz9U) < f2) {
                                PointerEventPass pointerEventPass5 = PointerEventPass.Final;
                                anonymousClass12.L$0 = pointerDirectionConfig2;
                                anonymousClass12.L$1 = longRef3;
                                anonymousClass12.L$2 = function2;
                                anonymousClass12.L$3 = awaitPointerEventScope3;
                                anonymousClass12.L$4 = longRef4;
                                anonymousClass12.L$5 = pointerInputChange;
                                float f5 = f2;
                                anonymousClass12.F$0 = f5;
                                anonymousClass12.J$0 = jM1823plusMKHz9U;
                                anonymousClass12.label = 4;
                                if (awaitPointerEventScope3.awaitPointerEvent(pointerEventPass5, anonymousClass12) != coroutine_suspended) {
                                    anonymousClass1 = anonymousClass12;
                                    pointerInputChange3 = pointerInputChange;
                                    fM343pointerSlopE8SPZFQ = f5;
                                    if (!pointerInputChange3.isConsumed()) {
                                    }
                                }
                            } else {
                                float f6 = f2;
                                function2.invoke(pointerInputChange, Offset.m1807boximpl(pointerDirectionConfig2.mo346calculatePostSlopOffset8S9VItk(jM1823plusMKHz9U, f6)));
                                if (pointerInputChange.isConsumed()) {
                                    longRef = longRef3;
                                    pointerEventPass = pointerInputChange;
                                } else {
                                    anonymousClass1 = anonymousClass12;
                                    longRef2 = longRef4;
                                    longRef = longRef3;
                                    jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
                                    fM343pointerSlopE8SPZFQ = f6;
                                    pointerEventPass3 = pointerEventPass2;
                                    i3 = 3;
                                }
                            }
                        } else {
                            List<PointerInputChange> changes3 = pointerEvent2.getChanges();
                            int size2 = changes3.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size2) {
                                    obj2 = pointerEventPass2;
                                    break;
                                }
                                obj2 = changes3.get(i6);
                                if (((PointerInputChange) obj2).getPressed()) {
                                    break;
                                }
                                i6++;
                            }
                            PointerInputChange pointerInputChange4 = (PointerInputChange) obj2;
                            if (pointerInputChange4 != null) {
                                longRef4.element = pointerInputChange4.getId();
                                fM343pointerSlopE8SPZFQ = f2;
                                anonymousClass1 = anonymousClass12;
                                longRef2 = longRef4;
                                longRef = longRef3;
                                jM1834getZeroF1C5BW0 = j;
                                pointerEventPass3 = pointerEventPass2;
                                i3 = 3;
                            }
                        }
                        i4 = 0;
                        i5 = 1;
                        anonymousClass1.L$0 = pointerDirectionConfig2;
                        anonymousClass1.L$1 = longRef;
                        anonymousClass1.L$2 = function2;
                        anonymousClass1.L$3 = awaitPointerEventScope3;
                        anonymousClass1.L$4 = longRef2;
                        anonymousClass1.L$5 = pointerEventPass3;
                        anonymousClass1.F$0 = fM343pointerSlopE8SPZFQ;
                        anonymousClass1.J$0 = jM1834getZeroF1C5BW0;
                        anonymousClass1.label = i3;
                        objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope3, pointerEventPass3, anonymousClass1, i5, pointerEventPass3);
                        if (objAwaitPointerEvent$default != coroutine_suspended) {
                        }
                    }
                    return pointerEventPass == null ? TuplesKt.to(pointerEventPass, Offset.m1807boximpl(longRef.element)) : pointerEventPass2;
                }
                return coroutine_suspended;
            }
            longRef = longRef3;
            pointerEventPass = pointerEventPass2;
            if (pointerEventPass == null) {
            }
        }
        PointerInputChange pointerInputChange5 = (PointerInputChange) objAwaitFirstDown;
        if (!function12.invoke(pointerInputChange5).booleanValue()) {
            return null;
        }
        if (function02.invoke().booleanValue()) {
            pointerInputChange5.consume();
            VelocityTrackerKt.addPointerInputChange(velocityTracker2, pointerInputChange5);
            return TuplesKt.to(pointerInputChange5, Offset.m1807boximpl(Offset.INSTANCE.m1834getZeroF1C5BW0()));
        }
        anonymousClass1.L$0 = awaitPointerEventScope2;
        anonymousClass1.L$1 = velocityTracker2;
        anonymousClass1.L$2 = pointerDirectionConfig2;
        anonymousClass1.L$3 = null;
        anonymousClass1.L$4 = null;
        anonymousClass1.label = 2;
        AwaitPointerEventScope awaitPointerEventScope6 = awaitPointerEventScope2;
        objAwaitFirstDown = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope6, false, null, anonymousClass1, 2, null);
        awaitPointerEventScope3 = awaitPointerEventScope6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: awaitDrag-Su4bsnU, reason: not valid java name */
    public static final Object m358awaitDragSu4bsnU(AwaitPointerEventScope awaitPointerEventScope, PointerInputChange pointerInputChange, long j, final VelocityTracker velocityTracker, final SendChannel<? super DragEvent> sendChannel, final boolean z, Function1<? super PointerInputChange, Boolean> function1, Continuation<? super Boolean> continuation) {
        sendChannel.mo6364trySendJP2dKIU(new DragEvent.DragStarted(Offset.m1822minusMKHz9U(pointerInputChange.getPosition(), OffsetKt.Offset(Offset.m1818getXimpl(j) * Math.signum(Offset.m1818getXimpl(pointerInputChange.getPosition())), Offset.m1819getYimpl(j) * Math.signum(Offset.m1819getYimpl(pointerInputChange.getPosition())))), null));
        sendChannel.mo6364trySendJP2dKIU(new DragEvent.DragDelta(z ? Offset.m1825timestuRUvjQ(j, -1.0f) : j, null));
        return m359onDragOrUpAxegvzg(awaitPointerEventScope, function1, pointerInputChange.getId(), new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.gestures.DraggableKt$awaitDrag$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange2) {
                invoke2(pointerInputChange2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull PointerInputChange pointerInputChange2) {
                VelocityTrackerKt.addPointerInputChange(velocityTracker, pointerInputChange2);
                if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
                    return;
                }
                long jPositionChange = PointerEventKt.positionChange(pointerInputChange2);
                pointerInputChange2.consume();
                SendChannel<DragEvent> sendChannel2 = sendChannel;
                if (z) {
                    jPositionChange = Offset.m1825timestuRUvjQ(jPositionChange, -1.0f);
                }
                sendChannel2.mo6364trySendJP2dKIU(new DragEvent.DragDelta(jPositionChange, null));
            }
        }, continuation);
    }

    @NotNull
    public static final Modifier draggable(@NotNull Modifier modifier, @NotNull DraggableState draggableState, @NotNull Orientation orientation, boolean z, @Nullable MutableInteractionSource mutableInteractionSource, final boolean z2, @NotNull Function3<? super CoroutineScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Function3<? super CoroutineScope, ? super Float, ? super Continuation<? super Unit>, ? extends Object> function32, boolean z3) {
        return modifier.then(new DraggableElement(draggableState, new Function1<PointerInputChange, Boolean>() { // from class: androidx.compose.foundation.gestures.DraggableKt.draggable.3
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull PointerInputChange pointerInputChange) {
                return Boolean.TRUE;
            }
        }, orientation, z, mutableInteractionSource, new Function0<Boolean>() { // from class: androidx.compose.foundation.gestures.DraggableKt.draggable.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(z2);
            }
        }, function3, new AnonymousClass5(function32, orientation, null), z3));
    }

    public static /* synthetic */ Modifier draggable$default(Modifier modifier, DraggableState draggableState, Orientation orientation, boolean z, MutableInteractionSource mutableInteractionSource, boolean z2, Function3 function3, Function3 function32, boolean z3, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return draggable(modifier, draggableState, orientation, z, (i & 8) != 0 ? null : mutableInteractionSource, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? new C07291(null) : function3, (i & 64) != 0 ? new AnonymousClass2(null) : function32, (i & 128) != 0 ? false : z3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f6, code lost:
    
        if (r1.invoke(r14).booleanValue() != false) goto L48;
     */
    /* JADX WARN: Path cross not found for [B:46:0x00ec, B:35:0x00c3], limit reached: 65 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0085 -> B:23:0x008a). Please report as a decompilation issue!!! */
    /* renamed from: onDragOrUp-Axegvzg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m359onDragOrUpAxegvzg(AwaitPointerEventScope awaitPointerEventScope, Function1<? super PointerInputChange, Boolean> function1, long j, Function1<? super PointerInputChange, Unit> function12, Continuation<? super Boolean> continuation) {
        DraggableKt$onDragOrUp$1 draggableKt$onDragOrUp$1;
        long id;
        AwaitPointerEventScope awaitPointerEventScope2;
        Function1<? super PointerInputChange, Unit> function13;
        DraggableKt$onDragOrUp$1 draggableKt$onDragOrUp$12;
        Function1<? super PointerInputChange, Boolean> function14;
        PointerInputChange pointerInputChange;
        Ref.LongRef longRef;
        AwaitPointerEventScope awaitPointerEventScope3;
        Object objAwaitPointerEvent$default;
        Unit unit;
        AwaitPointerEventScope awaitPointerEventScope4;
        PointerInputChange pointerInputChange2;
        PointerInputChange pointerInputChange3;
        if (continuation instanceof DraggableKt$onDragOrUp$1) {
            draggableKt$onDragOrUp$1 = (DraggableKt$onDragOrUp$1) continuation;
            int i = draggableKt$onDragOrUp$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                draggableKt$onDragOrUp$1.label = i - Integer.MIN_VALUE;
            } else {
                draggableKt$onDragOrUp$1 = new DraggableKt$onDragOrUp$1(continuation);
            }
        }
        Object obj = draggableKt$onDragOrUp$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = draggableKt$onDragOrUp$1.label;
        int i3 = 1;
        PointerEventPass pointerEventPass = null;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.LongRef longRef2 = (Ref.LongRef) draggableKt$onDragOrUp$1.L$4;
            awaitPointerEventScope3 = (AwaitPointerEventScope) draggableKt$onDragOrUp$1.L$3;
            AwaitPointerEventScope awaitPointerEventScope5 = (AwaitPointerEventScope) draggableKt$onDragOrUp$1.L$2;
            Function1<? super PointerInputChange, Unit> function15 = (Function1) draggableKt$onDragOrUp$1.L$1;
            Function1<? super PointerInputChange, Boolean> function16 = (Function1) draggableKt$onDragOrUp$1.L$0;
            ResultKt.throwOnFailure(obj);
            draggableKt$onDragOrUp$12 = draggableKt$onDragOrUp$1;
            function14 = function16;
            longRef = longRef2;
            function13 = function15;
            PointerEvent pointerEvent = (PointerEvent) obj;
            List<PointerInputChange> changes = pointerEvent.getChanges();
            int size = changes.size();
            int i4 = 0;
            while (true) {
                if (i4 < size) {
                    awaitPointerEventScope4 = awaitPointerEventScope3;
                    pointerInputChange2 = null;
                    break;
                }
                pointerInputChange2 = changes.get(i4);
                awaitPointerEventScope4 = awaitPointerEventScope3;
                if (PointerId.m3179equalsimpl0(pointerInputChange2.getId(), longRef.element)) {
                    break;
                }
                i4++;
                awaitPointerEventScope3 = awaitPointerEventScope4;
            }
            pointerInputChange = pointerInputChange2;
            if (pointerInputChange == null) {
                if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                    List<PointerInputChange> changes2 = pointerEvent.getChanges();
                    int size2 = changes2.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size2) {
                            pointerInputChange3 = null;
                            break;
                        }
                        pointerInputChange3 = changes2.get(i5);
                        if (pointerInputChange3.getPressed()) {
                            break;
                        }
                        i5++;
                    }
                    PointerInputChange pointerInputChange4 = pointerInputChange3;
                    if (pointerInputChange4 != null) {
                        longRef.element = pointerInputChange4.getId();
                        awaitPointerEventScope3 = awaitPointerEventScope4;
                        awaitPointerEventScope2 = awaitPointerEventScope5;
                        i3 = 1;
                        pointerEventPass = null;
                        draggableKt$onDragOrUp$12.L$0 = function14;
                        draggableKt$onDragOrUp$12.L$1 = function13;
                        draggableKt$onDragOrUp$12.L$2 = awaitPointerEventScope2;
                        draggableKt$onDragOrUp$12.L$3 = awaitPointerEventScope3;
                        draggableKt$onDragOrUp$12.L$4 = longRef;
                        draggableKt$onDragOrUp$12.label = i3;
                        objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope3, pointerEventPass, draggableKt$onDragOrUp$12, i3, pointerEventPass);
                        if (objAwaitPointerEvent$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        awaitPointerEventScope5 = awaitPointerEventScope2;
                        obj = objAwaitPointerEvent$default;
                        PointerEvent pointerEvent2 = (PointerEvent) obj;
                        List<PointerInputChange> changes3 = pointerEvent2.getChanges();
                        int size3 = changes3.size();
                        int i42 = 0;
                        while (true) {
                            if (i42 < size3) {
                            }
                            i42++;
                            awaitPointerEventScope3 = awaitPointerEventScope4;
                        }
                        pointerInputChange = pointerInputChange2;
                        if (pointerInputChange == null) {
                            pointerInputChange = null;
                        }
                    }
                }
            }
            if (pointerInputChange == null || pointerInputChange.isConsumed()) {
                pointerInputChange = null;
            } else if (!PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                function13.invoke(pointerInputChange);
                awaitPointerEventScope2 = awaitPointerEventScope5;
                pointerEventPass = null;
                id = pointerInputChange.getId();
                i3 = 1;
                longRef = new Ref.LongRef();
                longRef.element = id;
                awaitPointerEventScope3 = awaitPointerEventScope2;
                draggableKt$onDragOrUp$12.L$0 = function14;
                draggableKt$onDragOrUp$12.L$1 = function13;
                draggableKt$onDragOrUp$12.L$2 = awaitPointerEventScope2;
                draggableKt$onDragOrUp$12.L$3 = awaitPointerEventScope3;
                draggableKt$onDragOrUp$12.L$4 = longRef;
                draggableKt$onDragOrUp$12.label = i3;
                objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope3, pointerEventPass, draggableKt$onDragOrUp$12, i3, pointerEventPass);
                if (objAwaitPointerEvent$default == coroutine_suspended) {
                }
            }
            if (pointerInputChange == null) {
                function13.invoke(pointerInputChange);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            return Boxing.boxBoolean(unit == null);
        }
        ResultKt.throwOnFailure(obj);
        id = j;
        if (DragGestureDetectorKt.m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), id)) {
            function13 = function12;
            pointerInputChange = null;
            if (pointerInputChange == null) {
            }
            return Boxing.boxBoolean(unit == null);
        }
        awaitPointerEventScope2 = awaitPointerEventScope;
        function13 = function12;
        draggableKt$onDragOrUp$12 = draggableKt$onDragOrUp$1;
        function14 = function1;
        longRef = new Ref.LongRef();
        longRef.element = id;
        awaitPointerEventScope3 = awaitPointerEventScope2;
        draggableKt$onDragOrUp$12.L$0 = function14;
        draggableKt$onDragOrUp$12.L$1 = function13;
        draggableKt$onDragOrUp$12.L$2 = awaitPointerEventScope2;
        draggableKt$onDragOrUp$12.L$3 = awaitPointerEventScope3;
        draggableKt$onDragOrUp$12.L$4 = longRef;
        draggableKt$onDragOrUp$12.label = i3;
        objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope3, pointerEventPass, draggableKt$onDragOrUp$12, i3, pointerEventPass);
        if (objAwaitPointerEvent$default == coroutine_suspended) {
        }
    }

    @Composable
    @NotNull
    public static final DraggableState rememberDraggableState(@NotNull Function1<? super Float, Unit> function1, @Nullable Composer composer, int i) {
        composer.startReplaceableGroup(-183245213);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-183245213, i, -1, "androidx.compose.foundation.gestures.rememberDraggableState (Draggable.kt:141)");
        }
        final State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function1, composer, i & 14);
        composer.startReplaceableGroup(-492369756);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = DraggableState(new Function1<Float, Unit>() { // from class: androidx.compose.foundation.gestures.DraggableKt$rememberDraggableState$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                    invoke(f.floatValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(float f) {
                    stateRememberUpdatedState.getValue().invoke(Float.valueOf(f));
                }
            });
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        DraggableState draggableState = (DraggableState) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return draggableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: toFloat-3MmeM6k, reason: not valid java name */
    public static final float m360toFloat3MmeM6k(long j, Orientation orientation) {
        return orientation == Orientation.Vertical ? Offset.m1819getYimpl(j) : Offset.m1818getXimpl(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: toFloat-sF-c-tU, reason: not valid java name */
    public static final float m361toFloatsFctU(long j, Orientation orientation) {
        return orientation == Orientation.Vertical ? Velocity.m4606getYimpl(j) : Velocity.m4605getXimpl(j);
    }
}
