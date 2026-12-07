package androidx.compose.ui.geometry;

import androidx.compose.ui.util.MathHelpersKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0019\u001a \u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a@\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020\u001c2\b\b\u0002\u0010!\u001a\u00020\u001c2\b\b\u0002\u0010\"\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\u001e\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u0012\u001a8\u0010\u0019\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a6\u0010\u0019\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u0012\u001a\u001e\u0010-\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0012\u001a\u001c\u00101\u001a\u00020\u0002*\u00020\u00022\u0006\u00102\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b3\u00104\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0015\u0010\t\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000b\"\u0015\u0010\f\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000b\"\u0015\u0010\r\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b\"\u0015\u0010\u000e\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000b\"\u0015\u0010\u000f\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000b\"\u0015\u0010\u0010\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000b\"\u0015\u0010\u0011\u001a\u00020\u0012*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u0015\u0010\u0015\u001a\u00020\u0012*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014\"\u0015\u0010\u0017\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00065"}, d2 = {"boundingRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/geometry/RoundRect;", "getBoundingRect", "(Landroidx/compose/ui/geometry/RoundRect;)Landroidx/compose/ui/geometry/Rect;", TtmlNode.CENTER, "Landroidx/compose/ui/geometry/Offset;", "getCenter", "(Landroidx/compose/ui/geometry/RoundRect;)J", "isCircle", "", "(Landroidx/compose/ui/geometry/RoundRect;)Z", "isEllipse", "isEmpty", "isFinite", "isRect", "isSimple", "maxDimension", "", "getMaxDimension", "(Landroidx/compose/ui/geometry/RoundRect;)F", "minDimension", "getMinDimension", "safeInnerRect", "getSafeInnerRect", "RoundRect", "rect", "cornerRadius", "Landroidx/compose/ui/geometry/CornerRadius;", "RoundRect-sniSvfs", "(Landroidx/compose/ui/geometry/Rect;J)Landroidx/compose/ui/geometry/RoundRect;", "topLeft", "topRight", "bottomRight", "bottomLeft", "RoundRect-ZAM2FJo", "(Landroidx/compose/ui/geometry/Rect;JJJJ)Landroidx/compose/ui/geometry/RoundRect;", "radiusX", "radiusY", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "RoundRect-gG7oq9Y", "(FFFFJ)Landroidx/compose/ui/geometry/RoundRect;", "lerp", TtmlNode.START, "stop", "fraction", "translate", TypedValues.CycleType.S_WAVE_OFFSET, "translate-Uv8p0NA", "(Landroidx/compose/ui/geometry/RoundRect;J)Landroidx/compose/ui/geometry/RoundRect;", "ui-geometry_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class RoundRectKt {
    @NotNull
    public static final RoundRect RoundRect(float f, float f2, float f3, float f4, float f5, float f6) {
        long jCornerRadius = CornerRadiusKt.CornerRadius(f5, f6);
        return new RoundRect(f, f2, f3, f4, jCornerRadius, jCornerRadius, jCornerRadius, jCornerRadius, null);
    }

    @NotNull
    /* renamed from: RoundRect-ZAM2FJo, reason: not valid java name */
    public static final RoundRect m1870RoundRectZAM2FJo(@NotNull Rect rect, long j, long j2, long j3, long j4) {
        return new RoundRect(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom(), j, j2, j3, j4, null);
    }

    @NotNull
    /* renamed from: RoundRect-gG7oq9Y, reason: not valid java name */
    public static final RoundRect m1872RoundRectgG7oq9Y(float f, float f2, float f3, float f4, long j) {
        return RoundRect(f, f2, f3, f4, CornerRadius.m1793getXimpl(j), CornerRadius.m1794getYimpl(j));
    }

    @NotNull
    /* renamed from: RoundRect-sniSvfs, reason: not valid java name */
    public static final RoundRect m1873RoundRectsniSvfs(@NotNull Rect rect, long j) {
        return RoundRect(rect, CornerRadius.m1793getXimpl(j), CornerRadius.m1794getYimpl(j));
    }

    @NotNull
    public static final Rect getBoundingRect(@NotNull RoundRect roundRect) {
        return new Rect(roundRect.getLeft(), roundRect.getTop(), roundRect.getRight(), roundRect.getBottom());
    }

    public static final long getCenter(@NotNull RoundRect roundRect) {
        return OffsetKt.Offset(roundRect.getLeft() + (roundRect.getWidth() / 2.0f), roundRect.getTop() + (roundRect.getHeight() / 2.0f));
    }

    public static final float getMaxDimension(@NotNull RoundRect roundRect) {
        return Math.max(Math.abs(roundRect.getWidth()), Math.abs(roundRect.getHeight()));
    }

    public static final float getMinDimension(@NotNull RoundRect roundRect) {
        return Math.min(Math.abs(roundRect.getWidth()), Math.abs(roundRect.getHeight()));
    }

    @NotNull
    public static final Rect getSafeInnerRect(@NotNull RoundRect roundRect) {
        return new Rect(roundRect.getLeft() + (Math.max(CornerRadius.m1793getXimpl(roundRect.m1866getBottomLeftCornerRadiuskKHJgLs()), CornerRadius.m1793getXimpl(roundRect.m1868getTopLeftCornerRadiuskKHJgLs())) * 0.29289323f), roundRect.getTop() + (Math.max(CornerRadius.m1794getYimpl(roundRect.m1868getTopLeftCornerRadiuskKHJgLs()), CornerRadius.m1794getYimpl(roundRect.m1869getTopRightCornerRadiuskKHJgLs())) * 0.29289323f), roundRect.getRight() - (Math.max(CornerRadius.m1793getXimpl(roundRect.m1869getTopRightCornerRadiuskKHJgLs()), CornerRadius.m1793getXimpl(roundRect.m1867getBottomRightCornerRadiuskKHJgLs())) * 0.29289323f), roundRect.getBottom() - (Math.max(CornerRadius.m1794getYimpl(roundRect.m1867getBottomRightCornerRadiuskKHJgLs()), CornerRadius.m1794getYimpl(roundRect.m1866getBottomLeftCornerRadiuskKHJgLs())) * 0.29289323f));
    }

    public static final boolean isCircle(@NotNull RoundRect roundRect) {
        return roundRect.getWidth() == roundRect.getHeight() && isEllipse(roundRect);
    }

    public static final boolean isEllipse(@NotNull RoundRect roundRect) {
        return CornerRadius.m1793getXimpl(roundRect.m1868getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1793getXimpl(roundRect.m1869getTopRightCornerRadiuskKHJgLs()) && CornerRadius.m1794getYimpl(roundRect.m1868getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1794getYimpl(roundRect.m1869getTopRightCornerRadiuskKHJgLs()) && CornerRadius.m1793getXimpl(roundRect.m1869getTopRightCornerRadiuskKHJgLs()) == CornerRadius.m1793getXimpl(roundRect.m1867getBottomRightCornerRadiuskKHJgLs()) && CornerRadius.m1794getYimpl(roundRect.m1869getTopRightCornerRadiuskKHJgLs()) == CornerRadius.m1794getYimpl(roundRect.m1867getBottomRightCornerRadiuskKHJgLs()) && CornerRadius.m1793getXimpl(roundRect.m1867getBottomRightCornerRadiuskKHJgLs()) == CornerRadius.m1793getXimpl(roundRect.m1866getBottomLeftCornerRadiuskKHJgLs()) && CornerRadius.m1794getYimpl(roundRect.m1867getBottomRightCornerRadiuskKHJgLs()) == CornerRadius.m1794getYimpl(roundRect.m1866getBottomLeftCornerRadiuskKHJgLs()) && ((double) roundRect.getWidth()) <= ((double) CornerRadius.m1793getXimpl(roundRect.m1868getTopLeftCornerRadiuskKHJgLs())) * 2.0d && ((double) roundRect.getHeight()) <= ((double) CornerRadius.m1794getYimpl(roundRect.m1868getTopLeftCornerRadiuskKHJgLs())) * 2.0d;
    }

    public static final boolean isEmpty(@NotNull RoundRect roundRect) {
        return roundRect.getLeft() >= roundRect.getRight() || roundRect.getTop() >= roundRect.getBottom();
    }

    public static final boolean isFinite(@NotNull RoundRect roundRect) {
        float left = roundRect.getLeft();
        if (Float.isInfinite(left) || Float.isNaN(left)) {
            return false;
        }
        float top = roundRect.getTop();
        if (Float.isInfinite(top) || Float.isNaN(top)) {
            return false;
        }
        float right = roundRect.getRight();
        if (Float.isInfinite(right) || Float.isNaN(right)) {
            return false;
        }
        float bottom = roundRect.getBottom();
        return (Float.isInfinite(bottom) || Float.isNaN(bottom)) ? false : true;
    }

    public static final boolean isRect(@NotNull RoundRect roundRect) {
        if (CornerRadius.m1793getXimpl(roundRect.m1868getTopLeftCornerRadiuskKHJgLs()) != 0.0f && CornerRadius.m1794getYimpl(roundRect.m1868getTopLeftCornerRadiuskKHJgLs()) != 0.0f) {
            return false;
        }
        if (CornerRadius.m1793getXimpl(roundRect.m1869getTopRightCornerRadiuskKHJgLs()) != 0.0f && CornerRadius.m1794getYimpl(roundRect.m1869getTopRightCornerRadiuskKHJgLs()) != 0.0f) {
            return false;
        }
        if (CornerRadius.m1793getXimpl(roundRect.m1866getBottomLeftCornerRadiuskKHJgLs()) == 0.0f || CornerRadius.m1794getYimpl(roundRect.m1866getBottomLeftCornerRadiuskKHJgLs()) == 0.0f) {
            return CornerRadius.m1793getXimpl(roundRect.m1867getBottomRightCornerRadiuskKHJgLs()) == 0.0f || CornerRadius.m1794getYimpl(roundRect.m1867getBottomRightCornerRadiuskKHJgLs()) == 0.0f;
        }
        return false;
    }

    public static final boolean isSimple(@NotNull RoundRect roundRect) {
        return CornerRadius.m1793getXimpl(roundRect.m1868getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1794getYimpl(roundRect.m1868getTopLeftCornerRadiuskKHJgLs()) && CornerRadius.m1793getXimpl(roundRect.m1868getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1793getXimpl(roundRect.m1869getTopRightCornerRadiuskKHJgLs()) && CornerRadius.m1793getXimpl(roundRect.m1868getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1794getYimpl(roundRect.m1869getTopRightCornerRadiuskKHJgLs()) && CornerRadius.m1793getXimpl(roundRect.m1868getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1793getXimpl(roundRect.m1867getBottomRightCornerRadiuskKHJgLs()) && CornerRadius.m1793getXimpl(roundRect.m1868getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1794getYimpl(roundRect.m1867getBottomRightCornerRadiuskKHJgLs()) && CornerRadius.m1793getXimpl(roundRect.m1868getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1793getXimpl(roundRect.m1866getBottomLeftCornerRadiuskKHJgLs()) && CornerRadius.m1793getXimpl(roundRect.m1868getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1794getYimpl(roundRect.m1866getBottomLeftCornerRadiuskKHJgLs());
    }

    @NotNull
    public static final RoundRect lerp(@NotNull RoundRect roundRect, @NotNull RoundRect roundRect2, float f) {
        return new RoundRect(MathHelpersKt.lerp(roundRect.getLeft(), roundRect2.getLeft(), f), MathHelpersKt.lerp(roundRect.getTop(), roundRect2.getTop(), f), MathHelpersKt.lerp(roundRect.getRight(), roundRect2.getRight(), f), MathHelpersKt.lerp(roundRect.getBottom(), roundRect2.getBottom(), f), CornerRadiusKt.m1804lerp3Ry4LBc(roundRect.m1868getTopLeftCornerRadiuskKHJgLs(), roundRect2.m1868getTopLeftCornerRadiuskKHJgLs(), f), CornerRadiusKt.m1804lerp3Ry4LBc(roundRect.m1869getTopRightCornerRadiuskKHJgLs(), roundRect2.m1869getTopRightCornerRadiuskKHJgLs(), f), CornerRadiusKt.m1804lerp3Ry4LBc(roundRect.m1867getBottomRightCornerRadiuskKHJgLs(), roundRect2.m1867getBottomRightCornerRadiuskKHJgLs(), f), CornerRadiusKt.m1804lerp3Ry4LBc(roundRect.m1866getBottomLeftCornerRadiuskKHJgLs(), roundRect2.m1866getBottomLeftCornerRadiuskKHJgLs(), f), null);
    }

    @NotNull
    /* renamed from: translate-Uv8p0NA, reason: not valid java name */
    public static final RoundRect m1874translateUv8p0NA(@NotNull RoundRect roundRect, long j) {
        return new RoundRect(roundRect.getLeft() + Offset.m1818getXimpl(j), roundRect.getTop() + Offset.m1819getYimpl(j), roundRect.getRight() + Offset.m1818getXimpl(j), roundRect.getBottom() + Offset.m1819getYimpl(j), roundRect.m1868getTopLeftCornerRadiuskKHJgLs(), roundRect.m1869getTopRightCornerRadiuskKHJgLs(), roundRect.m1867getBottomRightCornerRadiuskKHJgLs(), roundRect.m1866getBottomLeftCornerRadiuskKHJgLs(), null);
    }

    @NotNull
    public static final RoundRect RoundRect(@NotNull Rect rect, float f, float f2) {
        return RoundRect(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom(), f, f2);
    }
}
