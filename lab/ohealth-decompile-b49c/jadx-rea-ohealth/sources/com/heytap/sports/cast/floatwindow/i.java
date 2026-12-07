package com.heytap.sports.cast.floatwindow;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0017\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/i;", "", "<init>", "()V", "", "anchorScreenY", "anchorLayoutY", "anchorVisualScreenY", "accumulatedDy", "minScreenY", "maxScreenY", "maxWmScreenTop", "maxTranslationYInsideWindow", "Lcom/heytap/sports/cast/floatwindow/i$a;", "b", "(IIIIIIII)Lcom/heytap/sports/cast/floatwindow/i$a;", "targetScreenY", "e", "(IIIII)Lcom/heytap/sports/cast/floatwindow/i$a;", "wmHeightPx", "dataHeightPx", "d", "(II)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(III)I", "c", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class i {

    @NotNull
    public static final i a = new i();

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/i$a;", "", "", "layoutY", "", "translationY", "intendedScreenY", "<init>", "(IFI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", UserInfo.SEX_FEMALE, "c", "()F", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.floatwindow.i$a, reason: from toString */
    public static final /* data */ class Result {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int layoutY;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float translationY;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int intendedScreenY;

        public Result(int i, float f, int i2) {
            this.layoutY = i;
            this.translationY = f;
            this.intendedScreenY = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getIntendedScreenY() {
            return this.intendedScreenY;
        }

        /* renamed from: b, reason: from getter */
        public final int getLayoutY() {
            return this.layoutY;
        }

        /* renamed from: c, reason: from getter */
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
            return this.layoutY == result.layoutY && Float.compare(this.translationY, result.translationY) == 0 && this.intendedScreenY == result.intendedScreenY;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.layoutY) * 31) + Float.hashCode(this.translationY)) * 31) + Integer.hashCode(this.intendedScreenY);
        }

        @NotNull
        public String toString() {
            return "Result(layoutY=" + this.layoutY + ", translationY=" + this.translationY + ", intendedScreenY=" + this.intendedScreenY + ")";
        }
    }

    public final int a(int maxScreenY, int maxWmScreenTop, int maxTranslationYInsideWindow) {
        return Math.min(maxScreenY, maxWmScreenTop + RangesKt.coerceAtLeast(maxTranslationYInsideWindow, 0));
    }

    @NotNull
    public final Result b(int anchorScreenY, int anchorLayoutY, int anchorVisualScreenY, int accumulatedDy, int minScreenY, int maxScreenY, int maxWmScreenTop, int maxTranslationYInsideWindow) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(maxTranslationYInsideWindow, 0);
        int iCoerceIn = RangesKt.coerceIn(anchorVisualScreenY + accumulatedDy, minScreenY, RangesKt.coerceAtLeast(a(maxScreenY, maxWmScreenTop, iCoerceAtLeast), minScreenY));
        return new Result(anchorLayoutY + (RangesKt.coerceAtMost(iCoerceIn, RangesKt.coerceAtLeast(maxWmScreenTop, minScreenY)) - anchorScreenY), RangesKt.coerceIn(iCoerceIn - r4, 0.0f, iCoerceAtLeast), iCoerceIn);
    }

    public final int c(int maxScreenY, int maxWmScreenTop, int maxTranslationYInsideWindow) {
        return Math.min(RangesKt.coerceAtLeast(maxScreenY - maxWmScreenTop, 0), RangesKt.coerceAtLeast(maxTranslationYInsideWindow, 0));
    }

    public final int d(int wmHeightPx, int dataHeightPx) {
        return RangesKt.coerceAtLeast(wmHeightPx - dataHeightPx, 0);
    }

    @NotNull
    public final Result e(int targetScreenY, int minScreenY, int maxScreenY, int maxWmScreenTop, int maxTranslationYInsideWindow) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(maxTranslationYInsideWindow, 0);
        int iCoerceIn = RangesKt.coerceIn(targetScreenY, minScreenY, RangesKt.coerceAtLeast(a(maxScreenY, maxWmScreenTop, iCoerceAtLeast), minScreenY));
        return new Result(RangesKt.coerceAtMost(iCoerceIn, RangesKt.coerceAtLeast(maxWmScreenTop, minScreenY)), RangesKt.coerceIn(iCoerceIn - r2, 0.0f, iCoerceAtLeast), iCoerceIn);
    }
}
