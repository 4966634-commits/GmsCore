package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/ncn;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Landroid/net/Uri;)Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nThumbnailVideoProbe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbnailVideoProbe.kt\ncom/heytap/health/video/thumbnail/ThumbnailVideoProbe\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,40:1\n1#2:41\n*E\n"})
/* loaded from: classes10.dex */
public final class ncn {

    @NotNull
    public static final ncn a = new ncn();

    public final boolean a(@NotNull Context context, @NotNull Uri uri) {
        mb7 mb7Var;
        int iB;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        MediaExtractor mediaExtractor = new MediaExtractor();
        boolean z = false;
        try {
            try {
                mediaExtractor.setDataSource(context, uri, (Map<String, String>) null);
                mb7Var = mb7.a;
                iB = mb7Var.B(mediaExtractor);
            } catch (Throwable th) {
                Result.Companion companion = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Exception unused) {
            Result.Companion companion2 = Result.INSTANCE;
            mediaExtractor.release();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                mediaExtractor.release();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th3));
            }
            throw th2;
        }
        if (iB < 0) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                mediaExtractor.release();
                Result.m4889constructorimpl(Unit.INSTANCE);
                return false;
            } catch (Throwable th4) {
                Result.Companion companion6 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th4));
                return false;
            }
        }
        MediaFormat trackFormat = mediaExtractor.getTrackFormat(iB);
        Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
        int iF = mb7Var.f(trackFormat);
        int iG = mb7Var.g(trackFormat);
        if (iF == 6 && (iG == 6 || iG == 7)) {
            z = true;
        }
        Result.Companion companion7 = Result.INSTANCE;
        mediaExtractor.release();
        Result.m4889constructorimpl(Unit.INSTANCE);
        return z;
    }
}
