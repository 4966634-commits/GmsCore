package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010*\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010%R\u0018\u0010-\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/sk8;", "", "<init>", "()V", "Landroid/graphics/Path;", "contourPath", "", "Lcom/oplus/aiunit/vision/kb6;", "guideLines", "", "guideStrokeWidthPx", "", "b", "(Landroid/graphics/Path;Ljava/util/List;F)Z", "line", "halfStroke", "c", "(Lcom/oplus/aiunit/vision/kb6;F)Z", "out", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/kb6;FLandroid/graphics/Path;)V", "", "message", "d", "(Ljava/lang/String;)V", "Landroid/graphics/Path;", "lineCorridorPath", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "pathBounds", "lineBounds", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "regionClip", "Landroid/graphics/Region;", "e", "Landroid/graphics/Region;", "clipRegion", "f", "corridorRegion", "g", "intersectionRegion", CmcdData.STREAMING_FORMAT_HLS, "Ljava/lang/String;", "lastOverlapResultLogKey", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGuideLineContourOverlapChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuideLineContourOverlapChecker.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/domain/GuideLineContourOverlapChecker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n1878#2,3:114\n*S KotlinDebug\n*F\n+ 1 GuideLineContourOverlapChecker.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/domain/GuideLineContourOverlapChecker\n*L\n40#1:114,3\n*E\n"})
/* loaded from: classes2.dex */
public final class sk8 {
    public static final int j = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Path lineCorridorPath = new Path();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final RectF pathBounds = new RectF();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final RectF lineBounds = new RectF();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Rect regionClip = new Rect();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Region clipRegion = new Region();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Region corridorRegion = new Region();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Region intersectionRegion = new Region();

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public String lastOverlapResultLogKey;

    public final void a(DisplayGuideLine line, float halfStroke, Path out) {
        out.reset();
        float endX = line.getEndX() - line.getStartX();
        float endY = line.getEndY() - line.getStartY();
        float fHypot = (float) Math.hypot(endX, endY);
        if (fHypot <= 0.0f) {
            return;
        }
        float f = ((-endY) / fHypot) * halfStroke;
        float f2 = (endX / fHypot) * halfStroke;
        out.moveTo(line.getStartX() + f, line.getStartY() + f2);
        out.lineTo(line.getEndX() + f, line.getEndY() + f2);
        out.lineTo(line.getEndX() - f, line.getEndY() - f2);
        out.lineTo(line.getStartX() - f, line.getStartY() - f2);
        out.close();
    }

    public final boolean b(@NotNull Path contourPath, @NotNull List<DisplayGuideLine> guideLines, float guideStrokeWidthPx) {
        Intrinsics.checkNotNullParameter(contourPath, "contourPath");
        Intrinsics.checkNotNullParameter(guideLines, "guideLines");
        if (!contourPath.isEmpty() && !guideLines.isEmpty() && guideStrokeWidthPx > 0.0f) {
            contourPath.computeBounds(this.pathBounds, true);
            float f = guideStrokeWidthPx / 2.0f;
            int i = 0;
            for (Object obj : CollectionsKt.take(guideLines, 2)) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                DisplayGuideLine displayGuideLine = (DisplayGuideLine) obj;
                if (c(displayGuideLine, f)) {
                    a(displayGuideLine, f, this.lineCorridorPath);
                    if (this.lineCorridorPath.isEmpty()) {
                        continue;
                    } else {
                        this.lineBounds.roundOut(this.regionClip);
                        if (this.regionClip.isEmpty()) {
                            continue;
                        } else {
                            this.clipRegion.set(this.regionClip);
                            if (this.corridorRegion.setPath(this.lineCorridorPath, this.clipRegion) && !this.corridorRegion.isEmpty() && this.intersectionRegion.setPath(contourPath, this.corridorRegion) && !this.intersectionRegion.isEmpty()) {
                                d("overlapResult overlapped=true reason=GUIDE_LINE index=" + i + " line=(" + displayGuideLine.getStartX() + Consistents.CONTACT_DOS + displayGuideLine.getStartY() + ")-(" + displayGuideLine.getEndX() + Consistents.CONTACT_DOS + displayGuideLine.getEndY() + ") strokePx=" + guideStrokeWidthPx);
                                return true;
                            }
                        }
                    }
                }
                i = i2;
            }
        }
        return false;
    }

    public final boolean c(DisplayGuideLine line, float halfStroke) {
        this.lineBounds.set(Math.min(line.getStartX(), line.getEndX()) - halfStroke, Math.min(line.getStartY(), line.getEndY()) - halfStroke, Math.max(line.getStartX(), line.getEndX()) + halfStroke, Math.max(line.getStartY(), line.getEndY()) + halfStroke);
        return RectF.intersects(this.lineBounds, this.pathBounds);
    }

    public final void d(String message) {
        if (Intrinsics.areEqual(message, this.lastOverlapResultLogKey)) {
            return;
        }
        this.lastOverlapResultLogKey = message;
        yr6.a.b("GuideLineContourOverlapChecker", message);
    }
}
