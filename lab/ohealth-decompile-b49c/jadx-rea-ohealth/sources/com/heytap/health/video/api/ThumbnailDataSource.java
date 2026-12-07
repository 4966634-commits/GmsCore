package com.heytap.health.video.api;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.VideoMetadata;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\u000eJ\u0084\u0001\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00112H\u0010\u0019\u001aD\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013H\u0096@¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/video/api/ThumbnailDataSource;", "", "Landroid/net/Uri;", "uri", "Lcom/oplus/aiunit/vision/vho;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/net/Uri;)Lcom/oplus/aiunit/vision/vho;", "", "timeUs", "", "targetWidth", "targetHeight", "Landroid/graphics/Bitmap;", "b", "(Landroid/net/Uri;JII)Landroid/graphics/Bitmap;", "", "timesUs", "", "precise", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "index", "bitmap", "Lkotlin/coroutines/Continuation;", "onFrame", "", "c", "(Landroid/net/Uri;[JIIZLkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface ThumbnailDataSource {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0094 -> B:20:0x009a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object d(ThumbnailDataSource thumbnailDataSource, Uri uri, long[] jArr, int i, int i2, boolean z, Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function3, Continuation<? super Unit> continuation) {
        ThumbnailDataSource$loadTimelineFrames$1 thumbnailDataSource$loadTimelineFrames$1;
        int i3;
        ThumbnailDataSource thumbnailDataSource2;
        int length;
        long[] jArr2;
        Uri uri2;
        Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function32;
        ThumbnailDataSource$loadTimelineFrames$1 thumbnailDataSource$loadTimelineFrames$12;
        int i4;
        boolean z2;
        int i5;
        if (continuation instanceof ThumbnailDataSource$loadTimelineFrames$1) {
            thumbnailDataSource$loadTimelineFrames$1 = (ThumbnailDataSource$loadTimelineFrames$1) continuation;
            int i6 = thumbnailDataSource$loadTimelineFrames$1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                thumbnailDataSource$loadTimelineFrames$1.label = i6 - Integer.MIN_VALUE;
            } else {
                thumbnailDataSource$loadTimelineFrames$1 = new ThumbnailDataSource$loadTimelineFrames$1(thumbnailDataSource, continuation);
            }
        }
        Object obj = thumbnailDataSource$loadTimelineFrames$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = thumbnailDataSource$loadTimelineFrames$1.label;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            i3 = 0;
            thumbnailDataSource2 = thumbnailDataSource;
            length = jArr.length;
            jArr2 = jArr;
            uri2 = uri;
            function32 = function3;
            thumbnailDataSource$loadTimelineFrames$12 = thumbnailDataSource$loadTimelineFrames$1;
            i4 = i2;
            z2 = z;
            i5 = i;
            if (i3 < length) {
            }
            return Unit.INSTANCE;
        }
        if (i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        length = thumbnailDataSource$loadTimelineFrames$1.I$3;
        int i8 = thumbnailDataSource$loadTimelineFrames$1.I$2;
        boolean z3 = thumbnailDataSource$loadTimelineFrames$1.Z$0;
        int i9 = thumbnailDataSource$loadTimelineFrames$1.I$1;
        int i10 = thumbnailDataSource$loadTimelineFrames$1.I$0;
        Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function33 = (Function3) thumbnailDataSource$loadTimelineFrames$1.L$3;
        long[] jArr3 = (long[]) thumbnailDataSource$loadTimelineFrames$1.L$2;
        Uri uri3 = (Uri) thumbnailDataSource$loadTimelineFrames$1.L$1;
        ThumbnailDataSource thumbnailDataSource3 = (ThumbnailDataSource) thumbnailDataSource$loadTimelineFrames$1.L$0;
        ResultKt.throwOnFailure(obj);
        i4 = i9;
        long[] jArr4 = jArr3;
        i5 = i10;
        Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function34 = function33;
        thumbnailDataSource$loadTimelineFrames$12 = thumbnailDataSource$loadTimelineFrames$1;
        z2 = z3;
        uri2 = uri3;
        if (!((Boolean) obj).booleanValue()) {
            i3 = i8 + 1;
            jArr2 = jArr4;
            thumbnailDataSource2 = thumbnailDataSource3;
            function32 = function34;
            if (i3 < length) {
                Bitmap bitmapB = thumbnailDataSource2.b(uri2, jArr2[i3], i5, i4);
                Integer numBoxInt = Boxing.boxInt(i3);
                thumbnailDataSource$loadTimelineFrames$12.L$0 = thumbnailDataSource2;
                thumbnailDataSource$loadTimelineFrames$12.L$1 = uri2;
                thumbnailDataSource$loadTimelineFrames$12.L$2 = jArr2;
                thumbnailDataSource$loadTimelineFrames$12.L$3 = function32;
                thumbnailDataSource$loadTimelineFrames$12.L$4 = SpillingKt.nullOutSpilledVariable(bitmapB);
                thumbnailDataSource$loadTimelineFrames$12.I$0 = i5;
                thumbnailDataSource$loadTimelineFrames$12.I$1 = i4;
                thumbnailDataSource$loadTimelineFrames$12.Z$0 = z2;
                thumbnailDataSource$loadTimelineFrames$12.I$2 = i3;
                thumbnailDataSource$loadTimelineFrames$12.I$3 = length;
                thumbnailDataSource$loadTimelineFrames$12.label = 1;
                Object objInvoke = function32.invoke(numBoxInt, bitmapB, thumbnailDataSource$loadTimelineFrames$12);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                long[] jArr5 = jArr2;
                obj = objInvoke;
                jArr4 = jArr5;
                function34 = function32;
                thumbnailDataSource3 = thumbnailDataSource2;
                i8 = i3;
                if (!((Boolean) obj).booleanValue()) {
                }
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    VideoMetadata a(@NotNull Uri uri);

    @Nullable
    Bitmap b(@NotNull Uri uri, long timeUs, int targetWidth, int targetHeight);

    @Nullable
    default Object c(@NotNull Uri uri, @NotNull long[] jArr, int i, int i2, boolean z, @NotNull Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function3, @NotNull Continuation<? super Unit> continuation) {
        return d(this, uri, jArr, i, i2, z, function3, continuation);
    }
}
