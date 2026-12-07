package com.heytap.sports.cast.floatwindow;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/b;", "", "<init>", "()V", "", "dy", "beforeTransY", "budget", "", "wmAtBottom", "useBottomTranslation", "Lcom/heytap/sports/cast/floatwindow/b$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FFFZZ)Lcom/heytap/sports/cast/floatwindow/b$a;", "", "clampMode", "c", "(Ljava/lang/String;)Z", "", "b", "(F)I", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final b a = new b();

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/b$a;", "", "", "translationY", "", "layoutYDelta", "<init>", "(FI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "b", "()F", "I", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.floatwindow.b$a, reason: from toString */
    public static final /* data */ class Result {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final float translationY;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int layoutYDelta;

        public Result(float f, int i) {
            this.translationY = f;
            this.layoutYDelta = i;
        }

        /* renamed from: a, reason: from getter */
        public final int getLayoutYDelta() {
            return this.layoutYDelta;
        }

        /* renamed from: b, reason: from getter */
        public final float getTranslationY() {
            return this.translationY;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Float.compare(this.translationY, result.translationY) == 0 && this.layoutYDelta == result.layoutYDelta;
        }

        public int hashCode() {
            return (Float.hashCode(this.translationY) * 31) + Integer.hashCode(this.layoutYDelta);
        }

        @NotNull
        public String toString() {
            return "Result(translationY=" + this.translationY + ", layoutYDelta=" + this.layoutYDelta + ")";
        }
    }

    @NotNull
    public final Result a(float dy, float beforeTransY, float budget, boolean wmAtBottom, boolean useBottomTranslation) {
        if (!useBottomTranslation) {
            return new Result(0.0f, b(beforeTransY) + ((int) dy));
        }
        if (dy > 0.0f) {
            return wmAtBottom ? new Result(RangesKt.coerceIn(beforeTransY + dy, 0.0f, budget), 0) : beforeTransY > 0.0f ? new Result(0.0f, b(beforeTransY) + ((int) dy)) : new Result(0.0f, (int) dy);
        }
        if (dy >= 0.0f) {
            return new Result(beforeTransY, 0);
        }
        if (beforeTransY <= 0.0f) {
            return new Result(0.0f, (int) dy);
        }
        if (!wmAtBottom) {
            return new Result(0.0f, b(beforeTransY) + ((int) dy));
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(beforeTransY + dy, 0.0f);
        return new Result(fCoerceAtLeast, (int) (dy + (beforeTransY - fCoerceAtLeast)));
    }

    public final int b(float f) {
        return (int) Math.rint(f);
    }

    public final boolean c(@NotNull String clampMode) {
        Intrinsics.checkNotNullParameter(clampMode, "clampMode");
        return !Intrinsics.areEqual(clampMode, MimeTypes.BASE_TYPE_VIDEO);
    }
}
