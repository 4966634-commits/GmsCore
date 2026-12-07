package com.heytap.sports.track;

import androidx.lifecycle.LiveData;
import com.heytap.sports.track.e;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.track.TrackAniActivity$observeState$1", f = "TrackAniActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class TrackAniActivity$observeState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TrackAniActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackAniActivity$observeState$1(TrackAniActivity trackAniActivity, Continuation<? super TrackAniActivity$observeState$1> continuation) {
        super(2, continuation);
        this.this$0 = trackAniActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(final TrackAniActivity trackAniActivity, final a aVar) {
        f2b.o("track_ani", "edit flow change " + aVar);
        trackAniActivity.runOnUiThread(new Runnable() { // from class: com.heytap.sports.track.d
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                TrackAniActivity.Cb(trackAniActivity, aVar);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TrackAniActivity$observeState$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LiveData<a> liveDataI0 = this.this$0.qc().i0();
        final TrackAniActivity trackAniActivity = this.this$0;
        liveDataI0.observe(trackAniActivity, new e.a(new Function1() { // from class: com.heytap.sports.track.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TrackAniActivity$observeState$1.invokeSuspend$lambda$1(trackAniActivity, (a) obj2);
            }
        }));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TrackAniActivity$observeState$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
