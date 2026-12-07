package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/jjo;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "videoUri", "", "d", "(Landroid/content/Context;Ljava/lang/String;)I", "Landroid/net/Uri;", "uri", "c", "(Landroid/content/Context;Landroid/net/Uri;)I", "e", "(Ljava/lang/String;)Landroid/net/Uri;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/media/MediaExtractor;", "extractor", "b", "(Landroid/media/MediaExtractor;)I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoTrimSourceFps.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoTrimSourceFps.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/util/VideoTrimSourceFps\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
/* loaded from: classes2.dex */
public final class jjo {

    @NotNull
    public static final jjo a = new jjo();

    public final int a(Context context, Uri uri) {
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            mediaExtractor.setDataSource(context.getApplicationContext(), uri, (Map<String, String>) null);
            int iB = b(mediaExtractor);
            mediaExtractor.release();
            return iB;
        } catch (Exception unused) {
            mediaExtractor.release();
            return 0;
        } catch (Throwable th) {
            mediaExtractor.release();
            throw th;
        }
    }

    public final int b(MediaExtractor extractor) {
        int trackCount = extractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            MediaFormat trackFormat = extractor.getTrackFormat(i);
            Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
            String string = trackFormat.getString("mime");
            if (string != null && StringsKt.startsWith$default(string, "video/", false, 2, (Object) null) && trackFormat.containsKey("frame-rate")) {
                return RangesKt.coerceAtLeast(trackFormat.getInteger("frame-rate"), 1);
            }
        }
        return 0;
    }

    public final int c(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        int iA = a(context, uri);
        if (iA > 0) {
            return iA;
        }
        return 24;
    }

    public final int d(@NotNull Context context, @NotNull String videoUri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoUri, "videoUri");
        return c(context, e(videoUri));
    }

    public final Uri e(String videoUri) {
        if (StringsKt.startsWith$default(videoUri, "content://", false, 2, (Object) null) || StringsKt.startsWith$default(videoUri, "file://", false, 2, (Object) null)) {
            Uri uri = Uri.parse(videoUri);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            return uri;
        }
        Uri uriFromFile = Uri.fromFile(new File(videoUri));
        Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
        return uriFromFile;
    }
}
