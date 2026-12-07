package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.OvulationTestRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.FatMaxTrackWeights;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ5\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/fg7;", "", "<init>", "()V", "Lcom/heytap/sports/cast/a;", "weights", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/a;)F", "c", "b", "d", "hr", "low", OvulationTestRecord.Result.HIGH, "", "optimal", "f", "(FFFZLcom/heytap/sports/cast/a;)F", CmcdData.STREAMING_FORMAT_SS, "width", "g", "(FFLcom/heytap/sports/cast/a;)F", "e", "(Z)F", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatMaxCursorPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatMaxCursorPath.kt\ncom/heytap/sports/cast/FatMaxCursorPath\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
/* loaded from: classes7.dex */
public final class fg7 {

    @NotNull
    public static final fg7 a = new fg7();

    public final float a(@NotNull FatMaxTrackWeights weights) {
        Intrinsics.checkNotNullParameter(weights, "weights");
        return (weights.getOut() * 0.5f) / weights.f();
    }

    public final float b(@NotNull FatMaxTrackWeights weights) {
        Intrinsics.checkNotNullParameter(weights, "weights");
        return ((weights.getOut() + weights.getGap()) + weights.getCenter()) / weights.f();
    }

    public final float c(@NotNull FatMaxTrackWeights weights) {
        Intrinsics.checkNotNullParameter(weights, "weights");
        return (weights.getOut() + weights.getGap()) / weights.f();
    }

    public final float d(@NotNull FatMaxTrackWeights weights) {
        Intrinsics.checkNotNullParameter(weights, "weights");
        return ((((weights.getOut() + weights.getGap()) + weights.getCenter()) + weights.getGap()) + (weights.getOut() * 0.5f)) / weights.f();
    }

    public final float e(boolean optimal) {
        return optimal ? 0.0f : 1.0f;
    }

    public final float f(float hr, float low, float high, boolean optimal, @NotNull FatMaxTrackWeights weights) {
        Intrinsics.checkNotNullParameter(weights, "weights");
        if (!optimal) {
            return hr < Math.min(low, high) ? a(weights) : d(weights);
        }
        float fMin = Math.min(low, high);
        Float fValueOf = Float.valueOf(Math.max(low, high) - fMin);
        if (fValueOf.floatValue() <= 0.0f) {
            fValueOf = null;
        }
        float fCoerceIn = RangesKt.coerceIn((hr - fMin) / (fValueOf != null ? fValueOf.floatValue() : 1.0f), 0.0f, 1.0f);
        float fC = c(weights);
        return fC + ((b(weights) - fC) * fCoerceIn);
    }

    public final float g(float s, float width, @NotNull FatMaxTrackWeights weights) {
        Intrinsics.checkNotNullParameter(weights, "weights");
        return width * RangesKt.coerceIn(s, 0.0f, 1.0f);
    }
}
