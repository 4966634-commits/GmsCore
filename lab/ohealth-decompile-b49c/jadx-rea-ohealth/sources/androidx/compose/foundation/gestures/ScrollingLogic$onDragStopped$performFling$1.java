package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.unit.Velocity;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/ui/unit/Velocity;", "velocity"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1", f = "Scrollable.kt", i = {0, 1, 1, 2, 2}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.CANOE_AND_KAYAK_VALUE, ScreenMirrorSportProto.OPPO_SPORT_TYPE.WATER_POLO_VALUE, 810}, m = "invokeSuspend", n = {"velocity", "velocity", "available", "velocity", "velocityLeft"}, s = {"J$0", "J$0", "J$1", "J$0", "J$1"})
/* loaded from: classes.dex */
public final class ScrollingLogic$onDragStopped$performFling$1 extends SuspendLambda implements Function2<Velocity, Continuation<? super Velocity>, Object> {
    /* synthetic */ long J$0;
    long J$1;
    int label;
    final /* synthetic */ ScrollingLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$onDragStopped$performFling$1(ScrollingLogic scrollingLogic, Continuation<? super ScrollingLogic$onDragStopped$performFling$1> continuation) {
        super(2, continuation);
        this.this$0 = scrollingLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$1 = new ScrollingLogic$onDragStopped$performFling$1(this.this$0, continuation);
        scrollingLogic$onDragStopped$performFling$1.J$0 = ((Velocity) obj).getPackedValue();
        return scrollingLogic$onDragStopped$performFling$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Velocity velocity, Continuation<? super Velocity> continuation) {
        return m407invokesFctU(velocity.getPackedValue(), continuation);
    }

    @Nullable
    /* renamed from: invoke-sF-c-tU, reason: not valid java name */
    public final Object m407invokesFctU(long j, @Nullable Continuation<? super Velocity> continuation) {
        return ((ScrollingLogic$onDragStopped$performFling$1) create(Velocity.m4596boximpl(j), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
    
        if (r0 != r6) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM3081dispatchPreFlingQWom1Mo;
        long j;
        Object objM395doFlingAnimationQWom1Mo;
        long j2;
        long j3;
        long j4;
        Object objM3079dispatchPostFlingRZ2iAVY;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j5 = this.J$0;
            NestedScrollDispatcher nestedScrollDispatcher = this.this$0.nestedScrollDispatcher;
            this.J$0 = j5;
            this.label = 1;
            objM3081dispatchPreFlingQWom1Mo = nestedScrollDispatcher.m3081dispatchPreFlingQWom1Mo(j5, this);
            if (objM3081dispatchPreFlingQWom1Mo != coroutine_suspended) {
                j = j5;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            j = this.J$0;
            ResultKt.throwOnFailure(obj);
            objM3081dispatchPreFlingQWom1Mo = obj;
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j6 = this.J$1;
                long j7 = this.J$0;
                ResultKt.throwOnFailure(obj);
                j2 = j7;
                j4 = j6;
                objM3079dispatchPostFlingRZ2iAVY = obj;
                return Velocity.m4596boximpl(Velocity.m4608minusAH228Gc(j2, Velocity.m4608minusAH228Gc(j4, ((Velocity) objM3079dispatchPostFlingRZ2iAVY).getPackedValue())));
            }
            j3 = this.J$1;
            j2 = this.J$0;
            ResultKt.throwOnFailure(obj);
            objM395doFlingAnimationQWom1Mo = obj;
            long packedValue = ((Velocity) objM395doFlingAnimationQWom1Mo).getPackedValue();
            NestedScrollDispatcher nestedScrollDispatcher2 = this.this$0.nestedScrollDispatcher;
            long jM4608minusAH228Gc = Velocity.m4608minusAH228Gc(j3, packedValue);
            this.J$0 = j2;
            this.J$1 = packedValue;
            this.label = 3;
            j4 = packedValue;
            objM3079dispatchPostFlingRZ2iAVY = nestedScrollDispatcher2.m3079dispatchPostFlingRZ2iAVY(jM4608minusAH228Gc, j4, this);
        }
        long jM4608minusAH228Gc2 = Velocity.m4608minusAH228Gc(j, ((Velocity) objM3081dispatchPreFlingQWom1Mo).getPackedValue());
        ScrollingLogic scrollingLogic = this.this$0;
        this.J$0 = j;
        this.J$1 = jM4608minusAH228Gc2;
        this.label = 2;
        objM395doFlingAnimationQWom1Mo = scrollingLogic.m395doFlingAnimationQWom1Mo(jM4608minusAH228Gc2, this);
        if (objM395doFlingAnimationQWom1Mo != coroutine_suspended) {
            j2 = j;
            j3 = jM4608minusAH228Gc2;
            long packedValue2 = ((Velocity) objM395doFlingAnimationQWom1Mo).getPackedValue();
            NestedScrollDispatcher nestedScrollDispatcher22 = this.this$0.nestedScrollDispatcher;
            long jM4608minusAH228Gc3 = Velocity.m4608minusAH228Gc(j3, packedValue2);
            this.J$0 = j2;
            this.J$1 = packedValue2;
            this.label = 3;
            j4 = packedValue2;
            objM3079dispatchPostFlingRZ2iAVY = nestedScrollDispatcher22.m3079dispatchPostFlingRZ2iAVY(jM4608minusAH228Gc3, j4, this);
        }
        return coroutine_suspended;
    }
}
