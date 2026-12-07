package com.heytap.sports.cast.floatwindow;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/a;", "", "<init>", "()V", "Lcom/heytap/sports/cast/floatwindow/a$a;", "videoBounds", "", "marginPx", "dataWidthPx", "windowOriginOffsetX", "windowBoundWidthPx", "Lkotlin/Pair;", "b", "(Lcom/heytap/sports/cast/floatwindow/a$a;IIII)Lkotlin/Pair;", "windowHeightPx", "dataOffsetY", "d", "(Lcom/heytap/sports/cast/floatwindow/a$a;III)Lkotlin/Pair;", "bounds", "screenW", "screenH", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/floatwindow/a$a;II)Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/a$a;", "", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "<init>", "(IIII)V", "", "e", "()Z", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "d", "c", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.floatwindow.a$a, reason: collision with other inner class name and from toString */
    public static final /* data */ class VideoBoundsPx {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int left;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int top;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int right;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int bottom;

        public VideoBoundsPx(int i, int i2, int i3, int i4) {
            this.left = i;
            this.top = i2;
            this.right = i3;
            this.bottom = i4;
        }

        /* renamed from: a, reason: from getter */
        public final int getBottom() {
            return this.bottom;
        }

        /* renamed from: b, reason: from getter */
        public final int getLeft() {
            return this.left;
        }

        /* renamed from: c, reason: from getter */
        public final int getRight() {
            return this.right;
        }

        /* renamed from: d, reason: from getter */
        public final int getTop() {
            return this.top;
        }

        public final boolean e() {
            return this.right > this.left && this.bottom > this.top;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoBoundsPx)) {
                return false;
            }
            VideoBoundsPx videoBoundsPx = (VideoBoundsPx) other;
            return this.left == videoBoundsPx.left && this.top == videoBoundsPx.top && this.right == videoBoundsPx.right && this.bottom == videoBoundsPx.bottom;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.left) * 31) + Integer.hashCode(this.top)) * 31) + Integer.hashCode(this.right)) * 31) + Integer.hashCode(this.bottom);
        }

        @NotNull
        public String toString() {
            return "VideoBoundsPx(left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ")";
        }
    }

    public static /* synthetic */ Pair c(a aVar, VideoBoundsPx videoBoundsPx, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            i3 = 0;
        }
        return aVar.b(videoBoundsPx, i, i2, i3, (i5 & 16) != 0 ? i2 : i4);
    }

    public final boolean a(@NotNull VideoBoundsPx bounds, int screenW, int screenH) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        if (bounds.e() && screenW > 0 && screenH > 0) {
            int right = bounds.getRight() - bounds.getLeft();
            int bottom = bounds.getBottom() - bounds.getTop();
            int iMax = Math.max(48, Math.min(screenW, screenH) / 10);
            int i3 = screenW + iMax;
            return right <= i3 && bottom <= (i = screenH + iMax) && bounds.getLeft() >= (i2 = -iMax) && bounds.getTop() >= i2 && bounds.getRight() <= i3 && bounds.getBottom() <= i;
        }
        return false;
    }

    @NotNull
    public final Pair<Integer, Integer> b(@NotNull VideoBoundsPx videoBounds, int marginPx, int dataWidthPx, int windowOriginOffsetX, int windowBoundWidthPx) {
        Intrinsics.checkNotNullParameter(videoBounds, "videoBounds");
        int left = videoBounds.getLeft() + marginPx + windowOriginOffsetX;
        return TuplesKt.to(Integer.valueOf(left), Integer.valueOf(RangesKt.coerceAtLeast((videoBounds.getRight() - marginPx) - (windowBoundWidthPx - windowOriginOffsetX), left)));
    }

    @NotNull
    public final Pair<Integer, Integer> d(@NotNull VideoBoundsPx videoBounds, int marginPx, int windowHeightPx, int dataOffsetY) {
        Intrinsics.checkNotNullParameter(videoBounds, "videoBounds");
        int iCoerceAtLeast = RangesKt.coerceAtLeast((videoBounds.getTop() + marginPx) - dataOffsetY, 0);
        return TuplesKt.to(Integer.valueOf(iCoerceAtLeast), Integer.valueOf(RangesKt.coerceAtLeast((videoBounds.getBottom() - marginPx) - windowHeightPx, iCoerceAtLeast)));
    }
}
