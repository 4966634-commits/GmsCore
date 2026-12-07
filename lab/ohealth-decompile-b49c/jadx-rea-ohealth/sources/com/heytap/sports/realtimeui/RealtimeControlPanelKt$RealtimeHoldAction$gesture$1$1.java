package com.heytap.sports.realtimeui;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.IntSize;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.realtimeui.RealtimeControlPanelKt$RealtimeHoldAction$gesture$1$1", f = "RealtimeControlPanel.kt", i = {0}, l = {826}, m = "invokeSuspend", n = {"$this$pointerInput"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class RealtimeControlPanelKt$RealtimeHoldAction$gesture$1$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $pressed$delegate;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.realtimeui.RealtimeControlPanelKt$RealtimeHoldAction$gesture$1$1$1", f = "RealtimeControlPanel.kt", i = {0, 1, 1}, l = {827, 830}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down"}, s = {"L$0", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nRealtimeControlPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealtimeControlPanel.kt\ncom/heytap/sports/realtimeui/RealtimeControlPanelKt$RealtimeHoldAction$gesture$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,954:1\n295#2,2:955\n*S KotlinDebug\n*F\n+ 1 RealtimeControlPanel.kt\ncom/heytap/sports/realtimeui/RealtimeControlPanelKt$RealtimeHoldAction$gesture$1$1$1\n*L\n831#1:955,2\n*E\n"})
    /* renamed from: com.heytap.sports.realtimeui.RealtimeControlPanelKt$RealtimeHoldAction$gesture$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<Boolean> $pressed$delegate;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MutableState<Boolean> mutableState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pressed$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$pressed$delegate, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
        
            if (r13 == r0) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
        
            if (r13 != r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
        
            return r0;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x004f -> B:17:0x0052). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            AnonymousClass1 anonymousClass1;
            PointerInputChange pointerInputChange;
            Object next;
            AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = awaitPointerEventScope;
                this.label = 1;
                anonymousClass1 = this;
                obj = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope, false, null, anonymousClass1, 2, null);
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                anonymousClass1 = this;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pointerInputChange = (PointerInputChange) this.L$1;
                ResultKt.throwOnFailure(obj);
                anonymousClass1 = this;
                Iterator<T> it = ((PointerEvent) obj).getChanges().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (PointerId.m3179equalsimpl0(((PointerInputChange) next).getId(), pointerInputChange.getId())) {
                        break;
                    }
                }
                PointerInputChange pointerInputChange2 = (PointerInputChange) next;
                Offset offsetM1807boximpl = pointerInputChange2 != null ? Offset.m1807boximpl(pointerInputChange2.getPosition()) : null;
                boolean z = offsetM1807boximpl != null && (Offset.m1818getXimpl(offsetM1807boximpl.getPackedValue()) < 0.0f || Offset.m1819getYimpl(offsetM1807boximpl.getPackedValue()) < 0.0f || Offset.m1818getXimpl(offsetM1807boximpl.getPackedValue()) > ((float) IntSize.m4540getWidthimpl(awaitPointerEventScope.mo3109getSizeYbymL2g())) || Offset.m1819getYimpl(offsetM1807boximpl.getPackedValue()) > ((float) IntSize.m4539getHeightimpl(awaitPointerEventScope.mo3109getSizeYbymL2g())));
                if (pointerInputChange2 == null || !pointerInputChange2.getPressed() || z || !RealtimeControlPanelKt.x0(anonymousClass1.$pressed$delegate)) {
                    RealtimeControlPanelKt.y0(anonymousClass1.$pressed$delegate, false);
                    return Unit.INSTANCE;
                }
                anonymousClass1.L$0 = awaitPointerEventScope;
                anonymousClass1.L$1 = pointerInputChange;
                anonymousClass1.label = 2;
                obj = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope, null, anonymousClass1, 1, null);
            }
            RealtimeControlPanelKt.y0(anonymousClass1.$pressed$delegate, true);
            pointerInputChange = (PointerInputChange) obj;
            anonymousClass1.L$0 = awaitPointerEventScope;
            anonymousClass1.L$1 = pointerInputChange;
            anonymousClass1.label = 2;
            obj = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope, null, anonymousClass1, 1, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealtimeControlPanelKt$RealtimeHoldAction$gesture$1$1(MutableState<Boolean> mutableState, Continuation<? super RealtimeControlPanelKt$RealtimeHoldAction$gesture$1$1> continuation) {
        super(2, continuation);
        this.$pressed$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RealtimeControlPanelKt$RealtimeHoldAction$gesture$1$1 realtimeControlPanelKt$RealtimeHoldAction$gesture$1$1 = new RealtimeControlPanelKt$RealtimeHoldAction$gesture$1$1(this.$pressed$delegate, continuation);
        realtimeControlPanelKt$RealtimeHoldAction$gesture$1$1.L$0 = obj;
        return realtimeControlPanelKt$RealtimeHoldAction$gesture$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((RealtimeControlPanelKt$RealtimeHoldAction$gesture$1$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$pressed$delegate, null);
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
