package com.heytap.sports.track.worker;

import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.track.worker.TrackReplay", f = "TrackReplay.kt", i = {0, 0, 0, 0, 0, 1, 2}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.SURFING_VALUE, 622, 623}, m = "replaying", n = {"animator", "$this$iv", "$receiver$iv", "$i$f$await", "$i$f$suspendCancellableCoroutine", "animator", "animator"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$0"})
/* loaded from: classes7.dex */
public final class TrackReplay$replaying$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TrackReplay this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackReplay$replaying$1(TrackReplay trackReplay, Continuation<? super TrackReplay$replaying$1> continuation) {
        super(continuation);
        this.this$0 = trackReplay;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.U(this);
    }
}
