package com.heytap.health.video.timeline;

import android.graphics.Bitmap;
import android.net.Uri;
import com.heytap.health.video.api.ThumbnailDataSource;
import com.oplus.aiunit.vision.ThumbnailFrame;
import com.oplus.aiunit.vision.TimelineSpec;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.timeline.DefaultTimelineSession$runThumbnailLoad$3", f = "DefaultTimelineSession.kt", i = {}, l = {295}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class DefaultTimelineSession$runThumbnailLoad$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<ThumbnailFrame> $frames;
    final /* synthetic */ int $requestId;
    final /* synthetic */ TimelineSpec $squareSpec;
    final /* synthetic */ int $startIndex;
    final /* synthetic */ int $thumbSidePx;
    final /* synthetic */ long[] $timesUs;
    int label;
    final /* synthetic */ DefaultTimelineSession this$0;

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "index", "", "bitmap", "Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.video.timeline.DefaultTimelineSession$runThumbnailLoad$3$1", f = "DefaultTimelineSession.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.video.timeline.DefaultTimelineSession$runThumbnailLoad$3$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function3<Integer, Bitmap, Continuation<? super Boolean>, Object> {
        final /* synthetic */ List<ThumbnailFrame> $frames;
        final /* synthetic */ int $requestId;
        final /* synthetic */ TimelineSpec $squareSpec;
        final /* synthetic */ int $startIndex;
        /* synthetic */ int I$0;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DefaultTimelineSession this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, DefaultTimelineSession defaultTimelineSession, int i2, List<ThumbnailFrame> list, TimelineSpec timelineSpec, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$requestId = i;
            this.this$0 = defaultTimelineSession;
            this.$startIndex = i2;
            this.$frames = list;
            this.$squareSpec = timelineSpec;
        }

        public final Object invoke(int i, Bitmap bitmap, Continuation<? super Boolean> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$requestId, this.this$0, this.$startIndex, this.$frames, this.$squareSpec, continuation);
            anonymousClass1.I$0 = i;
            anonymousClass1.L$0 = bitmap;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            Bitmap bitmap = (Bitmap) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$requestId != this.this$0.loadGeneration.get() || this.this$0.hostPaused) {
                if (this.this$0.hostPaused && this.$requestId == this.this$0.loadGeneration.get()) {
                    this.this$0.loadSoftStopped = true;
                }
                if (bitmap != null) {
                    bitmap.recycle();
                }
                return Boxing.boxBoolean(true);
            }
            if (bitmap == null) {
                return Boxing.boxBoolean(false);
            }
            int i2 = this.$startIndex + i;
            this.$frames.add(new ThumbnailFrame(i2, i2 * this.$squareSpec.getStepMs(), bitmap));
            this.this$0.u(this.$requestId, this.$frames);
            return Boxing.boxBoolean(false);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Bitmap bitmap, Continuation<? super Boolean> continuation) {
            return invoke(num.intValue(), bitmap, continuation);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultTimelineSession$runThumbnailLoad$3(DefaultTimelineSession defaultTimelineSession, TimelineSpec timelineSpec, long[] jArr, int i, int i2, int i3, List<ThumbnailFrame> list, Continuation<? super DefaultTimelineSession$runThumbnailLoad$3> continuation) {
        super(2, continuation);
        this.this$0 = defaultTimelineSession;
        this.$squareSpec = timelineSpec;
        this.$timesUs = jArr;
        this.$thumbSidePx = i;
        this.$requestId = i2;
        this.$startIndex = i3;
        this.$frames = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultTimelineSession$runThumbnailLoad$3(this.this$0, this.$squareSpec, this.$timesUs, this.$thumbSidePx, this.$requestId, this.$startIndex, this.$frames, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ThumbnailDataSource thumbnailDataSource = this.this$0.thumbnailSource;
            Uri videoUri = this.$squareSpec.getVideoUri();
            long[] jArr = this.$timesUs;
            int i2 = this.$thumbSidePx;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$requestId, this.this$0, this.$startIndex, this.$frames, this.$squareSpec, null);
            this.label = 1;
            if (thumbnailDataSource.c(videoUri, jArr, i2, i2, false, anonymousClass1, this) == coroutine_suspended) {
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

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DefaultTimelineSession$runThumbnailLoad$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
