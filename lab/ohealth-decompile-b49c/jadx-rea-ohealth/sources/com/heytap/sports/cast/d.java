package com.heytap.sports.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sports.cast.FatMaxTrackWeights;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001c\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0012J%\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010 \u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b%\u0010$¨\u0006&"}, d2 = {"Lcom/heytap/sports/cast/d;", "", "<init>", "()V", "", "trackWidthPx", "Lcom/heytap/sports/cast/a;", "weights", "k", "(FLcom/heytap/sports/cast/a;)F", "", "elapsedMs", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)F", "b", "(Lcom/heytap/sports/cast/a;)F", "inAmount", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(F)F", "g", "bloom", "f", CmcdData.STREAMING_FORMAT_HLS, TtmlNode.START, TtmlNode.END, "springU", "j", "(Lcom/heytap/sports/cast/a;Lcom/heytap/sports/cast/a;F)Lcom/heytap/sports/cast/a;", "cursorX", "centerLeft", "centerRight", "softPx", "c", "(FFFF)F", "contain", "d", "(FF)F", "e", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatMaxType1MorphTimeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatMaxType1MorphTimeline.kt\ncom/heytap/sports/cast/FatMaxType1MorphTimeline\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
/* loaded from: classes7.dex */
public final class d {

    @NotNull
    public static final d a = new d();

    public final float a(long elapsedMs) {
        return RangesKt.coerceIn(elapsedMs / 567, 0.0f, 1.0f);
    }

    public final float b(@NotNull FatMaxTrackWeights weights) {
        Intrinsics.checkNotNullParameter(weights, "weights");
        FatMaxTrackWeights.Companion companion = FatMaxTrackWeights.INSTANCE;
        Float fValueOf = Float.valueOf(companion.b().getCenter() - companion.c().getCenter());
        if (fValueOf.floatValue() <= 0.0f) {
            fValueOf = null;
        }
        return (weights.getCenter() - companion.c().getCenter()) / (fValueOf != null ? fValueOf.floatValue() : 1.0f);
    }

    public final float c(float cursorX, float centerLeft, float centerRight, float softPx) {
        if (centerRight <= centerLeft) {
            return 0.0f;
        }
        return RangesKt.coerceIn(Math.min(cursorX - centerLeft, centerRight - cursorX) / RangesKt.coerceAtLeast(softPx, 0.01f), 0.0f, 1.0f);
    }

    public final float d(float bloom, float contain) {
        return RangesKt.coerceIn(bloom, 0.0f, 1.0f) * RangesKt.coerceIn(contain, 0.0f, 1.0f);
    }

    public final float e(float bloom, float contain) {
        return 1.0f - d(bloom, contain);
    }

    public final float f(float bloom) {
        return (RangesKt.coerceIn(bloom, 0.0f, 1.0f) * 0.162f) + 0.5f;
    }

    public final float g(float inAmount) {
        return (RangesKt.coerceIn(inAmount, 0.0f, 1.0f) * (-0.3f)) + 1.0f;
    }

    public final float h(float bloom) {
        return (1.0f - RangesKt.coerceIn(bloom, 0.0f, 1.0f)) * 1.0f;
    }

    public final float i(float inAmount) {
        return (RangesKt.coerceIn(inAmount, 0.0f, 1.0f) * 4.0f) + 2.0f;
    }

    @NotNull
    public final FatMaxTrackWeights j(@NotNull FatMaxTrackWeights start, @NotNull FatMaxTrackWeights end, float springU) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        return FatMaxTrackWeights.INSTANCE.e(start, end, springU);
    }

    public final float k(float trackWidthPx, @NotNull FatMaxTrackWeights weights) {
        Intrinsics.checkNotNullParameter(weights, "weights");
        Float fValueOf = Float.valueOf(weights.f());
        if (fValueOf.floatValue() <= 0.0f) {
            fValueOf = null;
        }
        if (fValueOf == null) {
            return 0.0f;
        }
        return (trackWidthPx * weights.getOut()) / fValueOf.floatValue();
    }
}
