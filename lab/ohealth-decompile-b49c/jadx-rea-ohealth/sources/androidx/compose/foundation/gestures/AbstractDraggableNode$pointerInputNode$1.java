package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.AbstractDraggableNode$pointerInputNode$1", f = "Draggable.kt", i = {}, l = {456}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes.dex */
public final class AbstractDraggableNode$pointerInputNode$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbstractDraggableNode this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AbstractDraggableNode$pointerInputNode$1$1", f = "Draggable.kt", i = {0}, l = {458}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"})
    /* renamed from: androidx.compose.foundation.gestures.AbstractDraggableNode$pointerInputNode$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PointerInputScope $$this$SuspendingPointerInputModifierNode;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AbstractDraggableNode this$0;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.gestures.AbstractDraggableNode$pointerInputNode$1$1$1", f = "Draggable.kt", i = {0, 1, 1}, l = {460, 475}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "$this$awaitPointerEventScope", "isDragSuccessful"}, s = {"L$0", "L$0", "I$0"})
        /* renamed from: androidx.compose.foundation.gestures.AbstractDraggableNode$pointerInputNode$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00181 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CoroutineScope $$this$coroutineScope;
            int I$0;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ AbstractDraggableNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00181(CoroutineScope coroutineScope, AbstractDraggableNode abstractDraggableNode, Continuation<? super C00181> continuation) {
                super(2, continuation);
                this.$$this$coroutineScope = coroutineScope;
                this.this$0 = abstractDraggableNode;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                C00181 c00181 = new C00181(this.$$this$coroutineScope, this.this$0, continuation);
                c00181.L$0 = obj;
                return c00181;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull AwaitPointerEventScope awaitPointerEventScope, @Nullable Continuation<? super Unit> continuation) {
                return ((C00181) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Can't wrap try/catch for region: R(11:26|(1:28)|95|29|30|87|31|32|93|33|(10:36|89|37|38|(0)(0)|46|47|69|19|(2:83|84)(0))) */
            /* JADX WARN: Code restructure failed: missing block: B:52:0x0125, code lost:
            
                r0 = th;
             */
            /* JADX WARN: Code restructure failed: missing block: B:53:0x0126, code lost:
            
                r3 = r3;
             */
            /* JADX WARN: Code restructure failed: missing block: B:54:0x0129, code lost:
            
                r0 = e;
             */
            /* JADX WARN: Code restructure failed: missing block: B:55:0x012a, code lost:
            
                r4 = r2;
                r3 = r3;
             */
            /* JADX WARN: Code restructure failed: missing block: B:56:0x012d, code lost:
            
                r2 = r17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:57:0x0130, code lost:
            
                r0 = th;
             */
            /* JADX WARN: Code restructure failed: missing block: B:58:0x0131, code lost:
            
                r11 = r9;
             */
            /* JADX WARN: Code restructure failed: missing block: B:59:0x0135, code lost:
            
                r0 = e;
             */
            /* JADX WARN: Code restructure failed: missing block: B:60:0x0136, code lost:
            
                r1 = r2;
                r17 = r4;
                r11 = r9;
             */
            /* JADX WARN: Code restructure failed: missing block: B:61:0x013c, code lost:
            
                r4 = r1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:62:0x013e, code lost:
            
                r0 = th;
             */
            /* JADX WARN: Code restructure failed: missing block: B:64:0x0143, code lost:
            
                r0 = e;
             */
            /* JADX WARN: Code restructure failed: missing block: B:65:0x0144, code lost:
            
                r1 = r2;
                r17 = r4;
                r11 = r6;
             */
            /* JADX WARN: Code restructure failed: missing block: B:68:0x0151, code lost:
            
                ((androidx.compose.ui.platform.ViewConfiguration) androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r3, androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration())).getMaximumFlingVelocity();
                r3.channel.mo6364trySendJP2dKIU(androidx.compose.foundation.gestures.DragEvent.DragCancelled.INSTANCE);
             */
            /* JADX WARN: Code restructure failed: missing block: B:70:0x016d, code lost:
            
                throw r0;
             */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00ee  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x0115  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x0151  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x016d A[Catch: all -> 0x016e, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x016e, blocks: (B:66:0x014b, B:70:0x016d), top: B:85:0x014b }] */
            /* JADX WARN: Removed duplicated region for block: B:74:0x017f  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x01a5  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x01af  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x01b5  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00d2 -> B:89:0x00d8). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0151 -> B:47:0x011e). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x01af -> B:19:0x0050). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                AwaitPointerEventScope awaitPointerEventScope;
                Throwable th;
                DefaultConstructorMarker defaultConstructorMarker;
                DragEvent dragStopped;
                CancellationException e;
                Object objAwaitDownAndSlop;
                Pair pair;
                Object objM358awaitDragSu4bsnU;
                DragEvent dragStopped2;
                C00181 c00181 = this;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = c00181.label;
                int i2 = 0;
                DefaultConstructorMarker defaultConstructorMarker2 = null;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    awaitPointerEventScope = (AwaitPointerEventScope) c00181.L$0;
                    if (CoroutineScopeKt.isActive(c00181.$$this$coroutineScope)) {
                    }
                } else if (i == 1) {
                    awaitPointerEventScope = (AwaitPointerEventScope) c00181.L$0;
                    ResultKt.throwOnFailure(obj);
                    objAwaitDownAndSlop = obj;
                    AwaitPointerEventScope awaitPointerEventScope2 = awaitPointerEventScope;
                    pair = (Pair) objAwaitDownAndSlop;
                    if (pair == null) {
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i3 = c00181.I$0;
                    CoroutineScope coroutineScope = (CoroutineScope) c00181.L$2;
                    final AbstractDraggableNode abstractDraggableNode = (AbstractDraggableNode) c00181.L$1;
                    AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) c00181.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objM358awaitDragSu4bsnU = obj;
                        defaultConstructorMarker = null;
                    } catch (CancellationException e2) {
                        e = e2;
                        defaultConstructorMarker = null;
                        try {
                            if (!CoroutineScopeKt.isActive(coroutineScope)) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            float maximumFlingVelocity = ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(abstractDraggableNode, CompositionLocalsKt.getLocalViewConfiguration())).getMaximumFlingVelocity();
                            if (i2 != 0) {
                                long jM3297calculateVelocityAH228Gc = abstractDraggableNode.velocityTracker.m3297calculateVelocityAH228Gc(VelocityKt.Velocity(maximumFlingVelocity, maximumFlingVelocity));
                                abstractDraggableNode.velocityTracker.resetTracking();
                                dragStopped = new DragEvent.DragStopped(Velocity.m4611timesadjELrA(jM3297calculateVelocityAH228Gc, abstractDraggableNode.getReverseDirection() ? -1.0f : 1.0f), defaultConstructorMarker);
                            } else {
                                dragStopped = DragEvent.DragCancelled.INSTANCE;
                            }
                            abstractDraggableNode.channel.mo6364trySendJP2dKIU(dragStopped);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i2 = i3;
                        defaultConstructorMarker = defaultConstructorMarker2;
                        float maximumFlingVelocity2 = ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(abstractDraggableNode, CompositionLocalsKt.getLocalViewConfiguration())).getMaximumFlingVelocity();
                        if (i2 != 0) {
                        }
                        abstractDraggableNode.channel.mo6364trySendJP2dKIU(dragStopped);
                        throw th;
                    }
                    try {
                    } catch (CancellationException e3) {
                        e = e3;
                        if (!CoroutineScopeKt.isActive(coroutineScope)) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        i2 = i3;
                        float maximumFlingVelocity22 = ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(abstractDraggableNode, CompositionLocalsKt.getLocalViewConfiguration())).getMaximumFlingVelocity();
                        if (i2 != 0) {
                        }
                        abstractDraggableNode.channel.mo6364trySendJP2dKIU(dragStopped);
                        throw th;
                    }
                    boolean zBooleanValue = ((Boolean) objM358awaitDragSu4bsnU).booleanValue();
                    float maximumFlingVelocity3 = ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(abstractDraggableNode, CompositionLocalsKt.getLocalViewConfiguration())).getMaximumFlingVelocity();
                    if (zBooleanValue) {
                        dragStopped2 = DragEvent.DragCancelled.INSTANCE;
                    } else {
                        long jM3297calculateVelocityAH228Gc2 = abstractDraggableNode.velocityTracker.m3297calculateVelocityAH228Gc(VelocityKt.Velocity(maximumFlingVelocity3, maximumFlingVelocity3));
                        abstractDraggableNode.velocityTracker.resetTracking();
                        dragStopped2 = new DragEvent.DragStopped(Velocity.m4611timesadjELrA(jM3297calculateVelocityAH228Gc2, abstractDraggableNode.getReverseDirection() ? -1.0f : 1.0f), defaultConstructorMarker);
                    }
                    abstractDraggableNode.channel.mo6364trySendJP2dKIU(dragStopped2);
                    awaitPointerEventScope = awaitPointerEventScope3;
                    c00181 = this;
                    defaultConstructorMarker2 = defaultConstructorMarker;
                    if (CoroutineScopeKt.isActive(c00181.$$this$coroutineScope)) {
                        Function1 function1 = c00181.this$0._canDrag;
                        Function0 function0 = c00181.this$0._startDragImmediately;
                        VelocityTracker velocityTracker = c00181.this$0.velocityTracker;
                        PointerDirectionConfig pointerDirectionConfig = c00181.this$0.getPointerDirectionConfig();
                        c00181.L$0 = awaitPointerEventScope;
                        c00181.L$1 = defaultConstructorMarker2;
                        c00181.L$2 = defaultConstructorMarker2;
                        c00181.label = 1;
                        objAwaitDownAndSlop = DraggableKt.awaitDownAndSlop(awaitPointerEventScope, function1, function0, velocityTracker, pointerDirectionConfig, c00181);
                        if (objAwaitDownAndSlop != coroutine_suspended) {
                            AwaitPointerEventScope awaitPointerEventScope22 = awaitPointerEventScope;
                            pair = (Pair) objAwaitDownAndSlop;
                            if (pair == null) {
                                abstractDraggableNode = c00181.this$0;
                                CoroutineScope coroutineScope2 = c00181.$$this$coroutineScope;
                                if (!abstractDraggableNode.isListeningForEvents) {
                                    abstractDraggableNode.startListeningForEvents();
                                }
                                PointerInputChange pointerInputChange = (PointerInputChange) pair.getFirst();
                                long packedValue = ((Offset) pair.getSecond()).getPackedValue();
                                VelocityTracker velocityTracker2 = abstractDraggableNode.velocityTracker;
                                DefaultConstructorMarker defaultConstructorMarker3 = defaultConstructorMarker2;
                                Channel channel = abstractDraggableNode.channel;
                                boolean reverseDirection = abstractDraggableNode.getReverseDirection();
                                Function1<PointerInputChange, Boolean> function12 = new Function1<PointerInputChange, Boolean>() { // from class: androidx.compose.foundation.gestures.AbstractDraggableNode$pointerInputNode$1$1$1$1$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    @NotNull
                                    public final Boolean invoke(@NotNull PointerInputChange pointerInputChange2) {
                                        return Boolean.valueOf(!(abstractDraggableNode.getPointerDirectionConfig().mo345calculateDeltaChangek4lQ0M(PointerEventKt.positionChangeIgnoreConsumed(pointerInputChange2)) == 0.0f));
                                    }
                                };
                                c00181.L$0 = awaitPointerEventScope22;
                                c00181.L$1 = abstractDraggableNode;
                                c00181.L$2 = coroutineScope2;
                                c00181.I$0 = 0;
                                c00181.label = 2;
                                defaultConstructorMarker = defaultConstructorMarker3;
                                CoroutineScope coroutineScope3 = coroutineScope2;
                                objM358awaitDragSu4bsnU = DraggableKt.m358awaitDragSu4bsnU(awaitPointerEventScope22, pointerInputChange, packedValue, velocityTracker2, channel, reverseDirection, function12, c00181);
                                if (objM358awaitDragSu4bsnU != coroutine_suspended) {
                                    awaitPointerEventScope3 = awaitPointerEventScope22;
                                    i3 = 0;
                                    abstractDraggableNode = abstractDraggableNode;
                                    coroutineScope = coroutineScope3;
                                    boolean zBooleanValue2 = ((Boolean) objM358awaitDragSu4bsnU).booleanValue();
                                    float maximumFlingVelocity32 = ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(abstractDraggableNode, CompositionLocalsKt.getLocalViewConfiguration())).getMaximumFlingVelocity();
                                    if (zBooleanValue2) {
                                    }
                                    abstractDraggableNode.channel.mo6364trySendJP2dKIU(dragStopped2);
                                    awaitPointerEventScope = awaitPointerEventScope3;
                                    c00181 = this;
                                    defaultConstructorMarker2 = defaultConstructorMarker;
                                    if (CoroutineScopeKt.isActive(c00181.$$this$coroutineScope)) {
                                        return Unit.INSTANCE;
                                    }
                                }
                            } else {
                                c00181 = this;
                                awaitPointerEventScope = awaitPointerEventScope22;
                                if (CoroutineScopeKt.isActive(c00181.$$this$coroutineScope)) {
                                }
                            }
                        }
                        return coroutine_suspended;
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PointerInputScope pointerInputScope, AbstractDraggableNode abstractDraggableNode, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$$this$SuspendingPointerInputModifierNode = pointerInputScope;
            this.this$0 = abstractDraggableNode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$SuspendingPointerInputModifierNode, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0046  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            CancellationException e;
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                try {
                    PointerInputScope pointerInputScope = this.$$this$SuspendingPointerInputModifierNode;
                    C00181 c00181 = new C00181(coroutineScope2, this.this$0, null);
                    this.L$0 = coroutineScope2;
                    this.label = 1;
                    if (pointerInputScope.awaitPointerEventScope(c00181, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (CancellationException e2) {
                    e = e2;
                    coroutineScope = coroutineScope2;
                    if (!CoroutineScopeKt.isActive(coroutineScope)) {
                        throw e;
                    }
                    return Unit.INSTANCE;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (CancellationException e3) {
                    e = e3;
                    if (!CoroutineScopeKt.isActive(coroutineScope)) {
                    }
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractDraggableNode$pointerInputNode$1(AbstractDraggableNode abstractDraggableNode, Continuation<? super AbstractDraggableNode$pointerInputNode$1> continuation) {
        super(2, continuation);
        this.this$0 = abstractDraggableNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        AbstractDraggableNode$pointerInputNode$1 abstractDraggableNode$pointerInputNode$1 = new AbstractDraggableNode$pointerInputNode$1(this.this$0, continuation);
        abstractDraggableNode$pointerInputNode$1.L$0 = obj;
        return abstractDraggableNode$pointerInputNode$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull PointerInputScope pointerInputScope, @Nullable Continuation<? super Unit> continuation) {
        return ((AbstractDraggableNode$pointerInputNode$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            if (!this.this$0.getEnabled()) {
                return Unit.INSTANCE;
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(pointerInputScope, this.this$0, null);
            this.label = 1;
            if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == coroutine_suspended) {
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
