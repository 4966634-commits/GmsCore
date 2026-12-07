package com.heytap.health.video.depth;

import androidx.health.connect.client.records.CervicalMucusRecord;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.depth.DepthCompositePlayerView", f = "DepthCompositePlayerView.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {ScreenMirrorSportProto.DataType.DETAIL_AVG_VERTICAL_OSCILLATION_VALUE, 683}, m = "applyFusedStage", n = {"spec", "spec", "currentFusedUri", "prevActiveUri", "currentDepth", "currentOutline", "targetDepth", "targetOutline", "fusedUriChanged", "fusedContentRefresh", "needFusedTrack", "prevSplit", "depthChanged", "outlineChanged", "wasFusedStage", "held", "promotedPrewarmedStage", CervicalMucusRecord.Sensation.HEAVY}, s = {"L$0", "L$0", "L$1", "L$2", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "I$1", "I$2", "Z$4", "I$3", "I$4", "Z$5", "I$5", "I$6", "I$7"})
/* loaded from: classes10.dex */
public final class DepthCompositePlayerView$applyFusedStage$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    int I$7;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    boolean Z$3;
    boolean Z$4;
    boolean Z$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DepthCompositePlayerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthCompositePlayerView$applyFusedStage$1(DepthCompositePlayerView depthCompositePlayerView, Continuation<? super DepthCompositePlayerView$applyFusedStage$1> continuation) {
        super(continuation);
        this.this$0 = depthCompositePlayerView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.q1(null, this);
    }
}
