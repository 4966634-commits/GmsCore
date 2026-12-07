package com.heytap.sports.track;

import com.heytap.sports.R$id;
import com.heytap.sports.track.worker.ScreenCapture;
import com.heytap.sports.track.worker.a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
@DebugMetadata(c = "com.heytap.sports.track.TrackAniActivity$captureReady$1", f = "TrackAniActivity.kt", i = {}, l = {322}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class TrackAniActivity$captureReady$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TrackAniActivity this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements FlowCollector {
        public final /* synthetic */ TrackAniActivity i;

        public a(TrackAniActivity trackAniActivity) {
            this.i = trackAniActivity;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(com.heytap.sports.track.worker.a aVar, Continuation<? super Unit> continuation) {
            TrackAniActivity trackAniActivity = this.i;
            boolean z = false;
            if (!Intrinsics.areEqual(aVar, a.C0497a.a)) {
                if (Intrinsics.areEqual(aVar, a.b.a)) {
                    this.i.findViewById(R$id.iv_play).callOnClick();
                    z = true;
                } else {
                    if (!(aVar instanceof a.Succeed)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.i.Fc(((a.Succeed) aVar).getPath());
                }
            }
            trackAniActivity.capturing = z;
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackAniActivity$captureReady$1(TrackAniActivity trackAniActivity, Continuation<? super TrackAniActivity$captureReady$1> continuation) {
        super(2, continuation);
        this.this$0 = trackAniActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TrackAniActivity$captureReady$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ScreenCapture screenCapture = this.this$0.screenRecorder;
            Intrinsics.checkNotNull(screenCapture);
            StateFlow<com.heytap.sports.track.worker.a> stateFlowF = screenCapture.f();
            a aVar = new a(this.this$0);
            this.label = 1;
            if (stateFlowF.collect(aVar, this) == coroutine_suspended) {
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
        return ((TrackAniActivity$captureReady$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
