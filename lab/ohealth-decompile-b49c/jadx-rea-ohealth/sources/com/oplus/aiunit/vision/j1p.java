package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.model.PlayerPresentationShape;
import com.heytap.health.watch.watchface.business.view.a;
import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/j1p;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "presentationWidthPx", "Lcom/oplus/aiunit/vision/hpe;", "c", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;F)Lcom/oplus/aiunit/vision/hpe;", "Lcom/heytap/health/watch/watchface/business/view/a$a;", "metrics", "d", "(Lcom/heytap/health/watch/watchface/business/view/a$a;F)Lcom/oplus/aiunit/vision/hpe;", "", "widthPx", "heightPx", "spec", "Landroid/graphics/Path;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IILcom/oplus/aiunit/vision/hpe;)Landroid/graphics/Path;", "cornerRadiusPx", "b", "(IIF)Landroid/graphics/Path;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class j1p {

    @NotNull
    public static final j1p a = new j1p();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlayerPresentationShape.values().length];
            try {
                iArr[PlayerPresentationShape.CIRCLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerPresentationShape.RECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayerPresentationShape.CORNER_PATH_RECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final Path a(int widthPx, int heightPx, @NotNull PlayerPresentationShapeSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(widthPx, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(heightPx, 1);
        int i = a.$EnumSwitchMapping$0[spec.getShape().ordinal()];
        if (i == 1) {
            Path path = new Path();
            path.addOval(0.0f, 0.0f, iCoerceAtLeast, iCoerceAtLeast2, Path.Direction.CW);
            return path;
        }
        if (i != 2) {
            if (i == 3) {
                return b(iCoerceAtLeast, iCoerceAtLeast2, RangesKt.coerceAtLeast(spec.getCornerRadiusPx(), 0.0f));
            }
            throw new NoWhenBranchMatchedException();
        }
        Path path2 = new Path();
        path2.addRect(0.0f, 0.0f, iCoerceAtLeast, iCoerceAtLeast2, Path.Direction.CW);
        return path2;
    }

    public final Path b(int widthPx, int heightPx, float cornerRadiusPx) {
        Path path = new Path();
        path.addRect(0.0f, 0.0f, widthPx, heightPx, Path.Direction.CW);
        if (cornerRadiusPx <= 0.0f) {
            return path;
        }
        Path path2 = new Path();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setPathEffect(new CornerPathEffect(cornerRadiusPx));
        paint.getFillPath(path, path2);
        return path2;
    }

    @NotNull
    public final PlayerPresentationShapeSpec c(@NotNull Context context, @Nullable Proto.DeviceInfo deviceInfo, float presentationWidthPx) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (deviceInfo == null || deviceInfo.getScreenType() == Proto.ScreenType.SCREEN_TYPE_OVAL) {
            return new PlayerPresentationShapeSpec(PlayerPresentationShape.CIRCLE, 0.0f, 2, null);
        }
        return new PlayerPresentationShapeSpec(PlayerPresentationShape.CORNER_PATH_RECT, RangesKt.coerceAtLeast(l1p.k(context, RangesKt.coerceAtLeast(presentationWidthPx, 1.0f), RangesKt.coerceAtLeast(deviceInfo.getScreenWidth(), 1), deviceInfo.getScreenRadius()), 0.0f));
    }

    @NotNull
    public final PlayerPresentationShapeSpec d(@NotNull a.C0424a metrics, float presentationWidthPx) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        if (metrics.f) {
            return new PlayerPresentationShapeSpec(PlayerPresentationShape.CIRCLE, 0.0f, 2, null);
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(presentationWidthPx, 1.0f);
        int i = metrics.c;
        return new PlayerPresentationShapeSpec(PlayerPresentationShape.CORNER_PATH_RECT, RangesKt.coerceAtLeast(i > 0 ? metrics.e * (fCoerceAtLeast / i) : metrics.e, 0.0f));
    }
}
