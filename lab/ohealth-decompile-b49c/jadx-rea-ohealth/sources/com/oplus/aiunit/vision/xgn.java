package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/xgn;", "", "<init>", "()V", "Landroid/media/MediaMetadataRetriever;", "retriever", "Lcom/oplus/aiunit/vision/vho;", "c", "(Landroid/media/MediaMetadataRetriever;)Lcom/oplus/aiunit/vision/vho;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "b", "(Landroid/content/Context;Landroid/net/Uri;)Lcom/oplus/aiunit/vision/vho;", "", "timeUs", "", "targetWidth", "targetHeight", "", "precise", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/media/MediaMetadataRetriever;JIIZ)Landroid/graphics/Bitmap;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimelineFrameExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineFrameExtractor.kt\ncom/heytap/health/video/thumbnail/TimelineFrameExtractor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
/* loaded from: classes10.dex */
public final class xgn {

    @NotNull
    public static final xgn a = new xgn();

    @Nullable
    public final Bitmap a(@NotNull MediaMetadataRetriever retriever, long timeUs, int targetWidth, int targetHeight, boolean precise) {
        Intrinsics.checkNotNullParameter(retriever, "retriever");
        int i = precise ? 3 : 2;
        Bitmap scaledFrameAtTime = retriever.getScaledFrameAtTime(timeUs, i, targetWidth, targetHeight);
        if (scaledFrameAtTime != null) {
            return scaledFrameAtTime;
        }
        Bitmap frameAtTime = retriever.getFrameAtTime(timeUs, i);
        if (frameAtTime == null) {
            return null;
        }
        if (frameAtTime.getWidth() == targetWidth && frameAtTime.getHeight() == targetHeight) {
            return frameAtTime;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(frameAtTime, targetWidth, targetHeight, true);
        if (bitmapCreateScaledBitmap != frameAtTime) {
            frameAtTime.recycle();
        }
        return bitmapCreateScaledBitmap;
    }

    @NotNull
    public final VideoMetadata b(@NotNull Context context, @NotNull Uri uri) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(context, uri);
            return c(mediaMetadataRetriever);
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    @NotNull
    public final VideoMetadata c(@NotNull MediaMetadataRetriever retriever) {
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(retriever, "retriever");
        String strExtractMetadata = retriever.extractMetadata(9);
        long jCoerceAtLeast = 0;
        if (strExtractMetadata != null && (longOrNull = StringsKt.toLongOrNull(strExtractMetadata)) != null) {
            jCoerceAtLeast = RangesKt.coerceAtLeast(longOrNull.longValue(), 0L);
        }
        long j = jCoerceAtLeast;
        String strExtractMetadata2 = retriever.extractMetadata(18);
        int iCoerceAtLeast = 1;
        int iCoerceAtLeast2 = (strExtractMetadata2 == null || (intOrNull3 = StringsKt.toIntOrNull(strExtractMetadata2)) == null) ? 1 : RangesKt.coerceAtLeast(intOrNull3.intValue(), 1);
        String strExtractMetadata3 = retriever.extractMetadata(19);
        if (strExtractMetadata3 != null && (intOrNull2 = StringsKt.toIntOrNull(strExtractMetadata3)) != null) {
            iCoerceAtLeast = RangesKt.coerceAtLeast(intOrNull2.intValue(), 1);
        }
        String strExtractMetadata4 = retriever.extractMetadata(24);
        int iIntValue = (strExtractMetadata4 == null || (intOrNull = StringsKt.toIntOrNull(strExtractMetadata4)) == null) ? 0 : intOrNull.intValue();
        return new VideoMetadata(j, (iIntValue == 90 || iIntValue == 270) ? iCoerceAtLeast : iCoerceAtLeast2, (iIntValue == 90 || iIntValue == 270) ? iCoerceAtLeast2 : iCoerceAtLeast, iIntValue);
    }
}
