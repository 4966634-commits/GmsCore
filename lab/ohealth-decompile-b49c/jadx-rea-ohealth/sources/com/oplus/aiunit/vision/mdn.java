package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RegionIterator;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R\u0018\u0010)\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/mdn;", "", "<init>", "()V", "Landroid/graphics/RectF;", "timeRect", "Landroid/graphics/Path;", "contourPath", "", "Lcom/oplus/aiunit/vision/kb6;", "guideLines", "", "guideStrokeWidthPx", "", "b", "(Landroid/graphics/RectF;Landroid/graphics/Path;Ljava/util/List;F)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/RectF;Landroid/graphics/Path;)Z", "", "message", "", "d", "(Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/sk8;", "Lcom/oplus/aiunit/vision/sk8;", "guideLineContourOverlapChecker", "Landroid/graphics/RectF;", "pathBounds", "Landroid/graphics/Rect;", "c", "Landroid/graphics/Rect;", "regionClip", "regionIterRect", "Landroid/graphics/Region;", "e", "Landroid/graphics/Region;", "clipRegion", "f", "intersectionRegion", "g", "Ljava/lang/String;", "lastOverlapResultLogKey", CmcdData.STREAMING_FORMAT_HLS, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class mdn {
    public static final int i = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final sk8 guideLineContourOverlapChecker = new sk8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final RectF pathBounds = new RectF();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Rect regionClip = new Rect();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Rect regionIterRect = new Rect();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Region clipRegion = new Region();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Region intersectionRegion = new Region();

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public String lastOverlapResultLogKey;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean c(mdn mdnVar, RectF rectF, Path path, List list, float f, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i2 & 8) != 0) {
            f = 6.0f;
        }
        return mdnVar.b(rectF, path, list, f);
    }

    public final boolean a(RectF timeRect, Path contourPath) {
        if (timeRect.isEmpty()) {
            return false;
        }
        float fWidth = timeRect.width() * timeRect.height();
        if (fWidth <= 0.0f) {
            return false;
        }
        float f = 0.3f * fWidth;
        timeRect.roundOut(this.regionClip);
        this.clipRegion.set(this.regionClip);
        if (!RectF.intersects(timeRect, this.pathBounds) || this.regionClip.isEmpty() || !this.intersectionRegion.setPath(contourPath, this.clipRegion) || this.intersectionRegion.isEmpty()) {
            d("overlapResult overlapped=true reason=TIME_RECT_NO_INTERSECT timeRect=" + timeRect + " pathBounds=" + this.pathBounds + " clip=" + this.regionClip);
            return true;
        }
        RegionIterator regionIterator = new RegionIterator(this.intersectionRegion);
        int iWidth = 0;
        while (regionIterator.next(this.regionIterRect)) {
            iWidth += this.regionIterRect.width() * this.regionIterRect.height();
        }
        float f2 = iWidth;
        boolean z = f2 >= f;
        float f3 = f2 / fWidth;
        if (z) {
            String str = String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(f3)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            d("overlapResult overlapped=true reason=TIME_RECT timeRect=" + timeRect + " areaRatio=" + str + " intersectionArea=" + f2 + " minArea=" + f);
        }
        return z;
    }

    public final boolean b(@Nullable RectF timeRect, @NotNull Path contourPath, @NotNull List<DisplayGuideLine> guideLines, float guideStrokeWidthPx) {
        Intrinsics.checkNotNullParameter(contourPath, "contourPath");
        Intrinsics.checkNotNullParameter(guideLines, "guideLines");
        if (contourPath.isEmpty()) {
            d("overlapResult overlapped=false reason=NONE detail=emptyContour");
            return false;
        }
        contourPath.computeBounds(this.pathBounds, true);
        if (this.guideLineContourOverlapChecker.b(contourPath, guideLines, guideStrokeWidthPx)) {
            return true;
        }
        if (timeRect == null || timeRect.isEmpty()) {
            return false;
        }
        boolean zA = a(timeRect, contourPath);
        if (!zA) {
            d("overlapResult overlapped=false reason=NONE");
        }
        return zA;
    }

    public final void d(String message) {
        if (Intrinsics.areEqual(message, this.lastOverlapResultLogKey)) {
            return;
        }
        this.lastOverlapResultLogKey = message;
        yr6.a.b("TimeContourOverlapChecker", message);
    }
}
