package com.heytap.health.video.thumbnail;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.internal.export.NormalSdrThumbnailExtractor;
import com.heytap.health.video.internal.export.r;
import com.oplus.aiunit.vision.VideoMetadata;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.thumbnail.TimelineThumbnailBatchLoader$loadFrames$miss$1", f = "TimelineThumbnailBatchLoader.kt", i = {0, 0, 1, 1}, l = {60, 66}, m = "invokeSuspend", n = {"thumbSession", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "thumbSession", "frameMiss"}, s = {"L$0", "I$0", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class TimelineThumbnailBatchLoader$loadFrames$miss$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    final /* synthetic */ VideoMetadata $meta;
    final /* synthetic */ Function3<Integer, Bitmap, Continuation<? super Boolean>, Object> $onFrame;
    final /* synthetic */ int $outH;
    final /* synthetic */ int $outW;
    final /* synthetic */ boolean $precise;
    final /* synthetic */ long[] $timesUs;
    final /* synthetic */ Uri $uri;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TimelineThumbnailBatchLoader this$0;

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "index", "", "bitmap", "Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.video.thumbnail.TimelineThumbnailBatchLoader$loadFrames$miss$1$1", f = "TimelineThumbnailBatchLoader.kt", i = {0, 0}, l = {68}, m = "invokeSuspend", n = {"bitmap", "index"}, s = {"L$0", "I$0"})
    /* renamed from: com.heytap.health.video.thumbnail.TimelineThumbnailBatchLoader$loadFrames$miss$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function3<Integer, Bitmap, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Ref.IntRef $frameMiss;
        final /* synthetic */ Function3<Integer, Bitmap, Continuation<? super Boolean>, Object> $onFrame;
        /* synthetic */ int I$0;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Ref.IntRef intRef, Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function3, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$frameMiss = intRef;
            this.$onFrame = function3;
        }

        public final Object invoke(int i, Bitmap bitmap, Continuation<? super Boolean> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$frameMiss, this.$onFrame, continuation);
            anonymousClass1.I$0 = i;
            anonymousClass1.L$0 = bitmap;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            Bitmap bitmap = (Bitmap) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            if (bitmap == null) {
                this.$frameMiss.element++;
            }
            Function3<Integer, Bitmap, Continuation<? super Boolean>, Object> function3 = this.$onFrame;
            Integer numBoxInt = Boxing.boxInt(i);
            this.L$0 = SpillingKt.nullOutSpilledVariable(bitmap);
            this.I$0 = i;
            this.label = 1;
            Object objInvoke = function3.invoke(numBoxInt, bitmap, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Bitmap bitmap, Continuation<? super Boolean> continuation) {
            return invoke(num.intValue(), bitmap, continuation);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TimelineThumbnailBatchLoader$loadFrames$miss$1(TimelineThumbnailBatchLoader timelineThumbnailBatchLoader, Uri uri, int i, int i2, VideoMetadata videoMetadata, boolean z, long[] jArr, Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function3, Continuation<? super TimelineThumbnailBatchLoader$loadFrames$miss$1> continuation) {
        super(2, continuation);
        this.this$0 = timelineThumbnailBatchLoader;
        this.$uri = uri;
        this.$outW = i;
        this.$outH = i2;
        this.$meta = videoMetadata;
        this.$precise = z;
        this.$timesUs = jArr;
        this.$onFrame = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimelineThumbnailBatchLoader$loadFrames$miss$1(this.this$0, this.$uri, this.$outW, this.$outH, this.$meta, this.$precise, this.$timesUs, this.$onFrame, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0078, code lost:
    
        if (r14 == r0) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0078 -> B:21:0x007b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        NormalSdrThumbnailExtractor normalSdrThumbnailExtractor;
        Ref.IntRef intRef;
        int length;
        int i;
        NormalSdrThumbnailExtractor normalSdrThumbnailExtractor2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.this$0.appContext;
            Intrinsics.checkNotNullExpressionValue(context, "access$getAppContext$p(...)");
            NormalSdrThumbnailExtractor normalSdrThumbnailExtractorA = new r(context).a(this.$uri, this.$outW, this.$outH, this.$meta.getRotationDegrees(), this.$precise);
            if (normalSdrThumbnailExtractorA == null) {
                length = this.$timesUs.length;
                i = 0;
                normalSdrThumbnailExtractor2 = normalSdrThumbnailExtractorA;
                if (i < length) {
                }
                return Boxing.boxInt(this.$timesUs.length);
            }
            Ref.IntRef intRef2 = new Ref.IntRef();
            try {
                long[] jArr = this.$timesUs;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(intRef2, this.$onFrame, null);
                this.L$0 = normalSdrThumbnailExtractorA;
                this.L$1 = intRef2;
                this.label = 2;
                Object objT = normalSdrThumbnailExtractorA.T(jArr, anonymousClass1, this);
                if (objT != coroutine_suspended) {
                    obj = objT;
                    normalSdrThumbnailExtractor = normalSdrThumbnailExtractorA;
                    intRef = intRef2;
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                normalSdrThumbnailExtractor = normalSdrThumbnailExtractorA;
                normalSdrThumbnailExtractor.close();
                throw th;
            }
        }
        if (i2 == 1) {
            length = this.I$1;
            i = this.I$0;
            normalSdrThumbnailExtractor2 = (NormalSdrThumbnailExtractor) this.L$0;
            ResultKt.throwOnFailure(obj);
            if (!((Boolean) obj).booleanValue()) {
                i++;
                if (i < length) {
                    Function3<Integer, Bitmap, Continuation<? super Boolean>, Object> function3 = this.$onFrame;
                    Integer numBoxInt = Boxing.boxInt(i);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(normalSdrThumbnailExtractor2);
                    this.I$0 = i;
                    this.I$1 = length;
                    this.label = 1;
                    obj = function3.invoke(numBoxInt, null, this);
                }
            }
            return Boxing.boxInt(this.$timesUs.length);
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        intRef = (Ref.IntRef) this.L$1;
        normalSdrThumbnailExtractor = (NormalSdrThumbnailExtractor) this.L$0;
        try {
            ResultKt.throwOnFailure(obj);
        } catch (Throwable th3) {
            th = th3;
            normalSdrThumbnailExtractor.close();
            throw th;
        }
        ((Number) obj).intValue();
        normalSdrThumbnailExtractor.close();
        return Boxing.boxInt(intRef.element);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((TimelineThumbnailBatchLoader$loadFrames$miss$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
