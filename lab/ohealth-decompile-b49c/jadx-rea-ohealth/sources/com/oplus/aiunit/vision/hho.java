package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011JE\u0010\u0016\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\"J!\u0010$\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010 ¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/hho;", "", "<init>", "()V", "", "videoPath", "", "fallbackMs", "", "fps", "b", "(Ljava/lang/String;JI)J", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Landroid/net/Uri;JI)J", "metadataMs", "cfrTimelineEndMs", "ptsOnlyMs", "sampleCount", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;IIJ)J", "lastSampleUs", "j", "(J)J", "e", "(Landroid/content/Context;Landroid/net/Uri;)I", "f", "(Ljava/lang/String;)I", "c", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/Long;", "d", "(Ljava/lang/String;)Ljava/lang/Long;", CmcdData.STREAMING_FORMAT_HLS, "g", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoExportDurationResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoExportDurationResolver.kt\ncom/heytap/health/video/utils/VideoExportDurationResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1#2:220\n*E\n"})
/* loaded from: classes10.dex */
public final class hho {

    @NotNull
    public static final hho a = new hho();

    public final long a(@NotNull Context context, @NotNull Uri uri, long fallbackMs, int fps) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Long lG = g(context, uri);
        Long lC = c(context, uri);
        int iE = e(context, uri);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(fps, 1);
        return i(lG, lC != null ? Long.valueOf(((lC.longValue() + (1000000 / iCoerceAtLeast)) + 999) / 1000) : null, lC != null ? Long.valueOf(a.j(lC.longValue())) : null, iE, iCoerceAtLeast, fallbackMs);
    }

    public final long b(@NotNull String videoPath, long fallbackMs, int fps) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Long lH = h(videoPath);
        Long lD = d(videoPath);
        int iF = f(videoPath);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(fps, 1);
        return i(lH, lD != null ? Long.valueOf(((lD.longValue() + (1000000 / iCoerceAtLeast)) + 999) / 1000) : null, lD != null ? Long.valueOf(a.j(lD.longValue())) : null, iF, iCoerceAtLeast, fallbackMs);
    }

    public final Long c(Context context, Uri uri) {
        Object objM4889constructorimpl;
        Long lValueOf;
        try {
            Result.Companion companion = Result.INSTANCE;
            MediaExtractor mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(context.getApplicationContext(), uri, (Map<String, String>) null);
                mb7 mb7Var = mb7.a;
                int iB = mb7Var.B(mediaExtractor);
                if (iB < 0) {
                    try {
                        mediaExtractor.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                    lValueOf = null;
                } else {
                    long jQ = mb7Var.q(mediaExtractor, iB);
                    lValueOf = jQ > 0 ? Long.valueOf(jQ) : null;
                    try {
                        mediaExtractor.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion3 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                objM4889constructorimpl = Result.m4889constructorimpl(lValueOf);
            } finally {
            }
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th3));
        }
        return (Long) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final Long d(String videoPath) {
        Object objM4889constructorimpl;
        Long lValueOf;
        try {
            Result.Companion companion = Result.INSTANCE;
            MediaExtractor mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(videoPath);
                mb7 mb7Var = mb7.a;
                int iB = mb7Var.B(mediaExtractor);
                if (iB < 0) {
                    try {
                        mediaExtractor.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                    lValueOf = null;
                } else {
                    long jQ = mb7Var.q(mediaExtractor, iB);
                    lValueOf = jQ > 0 ? Long.valueOf(jQ) : null;
                    try {
                        mediaExtractor.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion3 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                objM4889constructorimpl = Result.m4889constructorimpl(lValueOf);
            } finally {
            }
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th3));
        }
        return (Long) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final int e(Context context, Uri uri) {
        Object objM4889constructorimpl;
        int iR;
        try {
            Result.Companion companion = Result.INSTANCE;
            MediaExtractor mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(context.getApplicationContext(), uri, (Map<String, String>) null);
                mb7 mb7Var = mb7.a;
                int iB = mb7Var.B(mediaExtractor);
                if (iB < 0) {
                    try {
                        mediaExtractor.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                    iR = 0;
                } else {
                    iR = mb7Var.r(mediaExtractor, iB);
                    try {
                        mediaExtractor.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion3 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf(iR));
            } finally {
            }
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = 0;
        }
        return ((Number) objM4889constructorimpl).intValue();
    }

    public final int f(String videoPath) {
        Object objM4889constructorimpl;
        int iR;
        try {
            Result.Companion companion = Result.INSTANCE;
            MediaExtractor mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(videoPath);
                mb7 mb7Var = mb7.a;
                int iB = mb7Var.B(mediaExtractor);
                if (iB < 0) {
                    try {
                        mediaExtractor.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                    iR = 0;
                } else {
                    iR = mb7Var.r(mediaExtractor, iB);
                    try {
                        mediaExtractor.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion3 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf(iR));
            } finally {
            }
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = 0;
        }
        return ((Number) objM4889constructorimpl).intValue();
    }

    public final Long g(Context context, Uri uri) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(context.getApplicationContext(), uri);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                Long longOrNull = strExtractMetadata != null ? StringsKt.toLongOrNull(strExtractMetadata) : null;
                AutoCloseableKt.closeFinally(mediaMetadataRetriever, null);
                objM4889constructorimpl = Result.m4889constructorimpl(longOrNull);
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Long) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final Long h(String videoPath) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(videoPath);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                Long longOrNull = strExtractMetadata != null ? StringsKt.toLongOrNull(strExtractMetadata) : null;
                AutoCloseableKt.closeFinally(mediaMetadataRetriever, null);
                objM4889constructorimpl = Result.m4889constructorimpl(longOrNull);
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Long) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final long i(Long metadataMs, Long cfrTimelineEndMs, Long ptsOnlyMs, int sampleCount, int fps, long fallbackMs) {
        Integer numValueOf = metadataMs != null ? Integer.valueOf((int) ((metadataMs.longValue() * fps) / 1000)) : null;
        if (metadataMs != null && numValueOf != null && sampleCount > numValueOf.intValue() && numValueOf.intValue() > 0) {
            return (((numValueOf.intValue() * 1000000) / fps) + 999) / 1000;
        }
        if (cfrTimelineEndMs == null) {
            cfrTimelineEndMs = ptsOnlyMs;
        }
        return (metadataMs == null || cfrTimelineEndMs == null) ? metadataMs != null ? metadataMs.longValue() : cfrTimelineEndMs != null ? RangesKt.coerceAtLeast(cfrTimelineEndMs.longValue(), RangesKt.coerceAtLeast(fallbackMs, 0L)) : RangesKt.coerceAtLeast(fallbackMs, 0L) : Math.max(metadataMs.longValue(), cfrTimelineEndMs.longValue());
    }

    public final long j(long lastSampleUs) {
        return (lastSampleUs + 1000) / 1000;
    }
}
