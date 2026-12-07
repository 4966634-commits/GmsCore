package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video;

import androidx.lifecycle.LifecycleOwnerKt;
import com.heytap.health.videosdk.utils.FFMpegUtils;
import com.oplus.aiunit.vision.VideoBean;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoEditActivity$initGetVideoFrames$1", f = "VideoEditActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoEditActivity$initGetVideoFrames$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ VideoEditActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditActivity$initGetVideoFrames$1(VideoEditActivity videoEditActivity, Continuation<? super VideoEditActivity$initGetVideoFrames$1> continuation) {
        super(2, continuation);
        this.this$0 = videoEditActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoEditActivity$initGetVideoFrames$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        FFMpegUtils fFMpegUtils = FFMpegUtils.INSTANCE;
        String str = this.this$0.mPath;
        Intrinsics.checkNotNull(str);
        int iA = oth.a(this.this$0, 30.0f);
        final VideoEditActivity videoEditActivity = this.this$0;
        fFMpegUtils.getVideoFrames(str, iA, 0, true, new FFMpegUtils.VideoFrameArrivedInterface() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoEditActivity$initGetVideoFrames$1.1
            @Override // com.heytap.health.videosdk.utils.FFMpegUtils.VideoFrameArrivedInterface
            public void onEnd() {
                f2b.o("VideoEditActivity", "initGetVideoFrames onEnd");
            }

            @Override // com.heytap.health.videosdk.utils.FFMpegUtils.VideoFrameArrivedInterface
            public boolean onProgress(ByteBuffer frame, double timestamps, int width, int height, int rotate, int index) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                f2b.o("VideoEditActivity", "initGetVideoFrames onProgress: " + timestamps + ", width: " + width + ", height: " + height + ", rotate: " + rotate + ", index: " + index);
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(videoEditActivity), Dispatchers.getIO(), null, new VideoEditActivity$initGetVideoFrames$1$1$onProgress$1(videoEditActivity, index, width, height, frame, rotate, null), 2, null);
                return videoEditActivity.mPlayManager == null;
            }

            @Override // com.heytap.health.videosdk.utils.FFMpegUtils.VideoFrameArrivedInterface
            public double[] onStart(double duration) {
                boolean z;
                int iE = oth.e(videoEditActivity) - oth.a(videoEditActivity, 96.0f);
                int iA2 = oth.a(videoEditActivity, 30.0f);
                double d = (iE * 1.0d) / iA2;
                f2b.o("VideoEditActivity", "width: " + iE + ", bitmapWidth: " + iA2 + ", size: " + d);
                double d2 = (double) 5;
                double d3 = d2 / d;
                int i = 0;
                if (1000 * duration < 5100.0d) {
                    d3 = duration / d;
                    z = true;
                } else {
                    d *= duration / d2;
                    z = false;
                }
                int iRoundToInt = MathKt.roundToInt(d);
                if (z) {
                    d3 = duration / iRoundToInt;
                }
                double d4 = d3;
                f2b.o("VideoEditActivity", "onStart duration:" + duration + " size:" + iRoundToInt + " pts:" + d4);
                double[] dArr = new double[iRoundToInt];
                for (int i2 = 0; i2 < iRoundToInt; i2++) {
                    dArr[i2] = i2 * d4;
                }
                ArrayList arrayList = new ArrayList();
                int i3 = iRoundToInt - 1;
                while (i < i3) {
                    double d5 = d4;
                    arrayList.add(new VideoBean((long) (i * d5), iA2, null, 4, null));
                    i++;
                    d4 = d5;
                }
                double d6 = d4;
                if (z) {
                    iA2 = iE - (iA2 * i3);
                }
                arrayList.add(new VideoBean((long) (d6 * i3), iA2, null, 4, null));
                videoEditActivity.mVideoList.postValue(arrayList);
                return dArr;
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoEditActivity$initGetVideoFrames$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
