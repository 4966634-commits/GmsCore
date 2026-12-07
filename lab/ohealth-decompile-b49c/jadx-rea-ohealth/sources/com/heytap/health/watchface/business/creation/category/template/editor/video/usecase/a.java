package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watchface.business.creation.category.template.editor.video.model.VideoCoverStrokeMeta;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.MaskOpaqueBounds;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.qho;
import com.oplus.aiunit.vision.rj5;
import com.oplus.aiunit.vision.y9b;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010JO\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J'\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010#JW\u0010*\u001a\u00020)2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/content/Context;Lcom/oplus/aiunit/vision/nsh;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "", "editDirPath", "", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/content/Context;Ljava/lang/String;)F", "", "viewW", "viewH", "contentW", "contentH", "subjectW", "subjectH", "limitW", "limitH", "d", "(IIIIFFFF)F", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/VideoCoverStrokeMeta;", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/VideoCoverStrokeMeta;", "g", "(Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/VideoCoverStrokeMeta;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/a$a;", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/content/Context;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/a$a;", "maskCx", "maskCy", "subjectCx", "subjectCy", "baselineZoom", "Lcom/oplus/aiunit/vision/i9n;", "e", "(IIIIFFFFF)Lcom/oplus/aiunit/vision/i9n;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoopSubjectCenterLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoopSubjectCenterLayout.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/CoopSubjectCenterLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,236:1\n1#2:237\n*E\n"})
/* loaded from: classes2.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0082\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b \u0010\u0012¨\u0006#"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/a$a;", "", "Lcom/oplus/aiunit/vision/i9n;", "window", "", "baselineZoom", "contentScale", "contentTranslateX", "contentTranslateY", "", "viewW", "viewH", "<init>", "(Lcom/oplus/aiunit/vision/i9n;FFFFII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/i9n;", "g", "()Lcom/oplus/aiunit/vision/i9n;", "b", UserInfo.SEX_FEMALE, "()F", "c", "d", "e", "f", "I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.a$a, reason: collision with other inner class name and from toString */
    public static final /* data */ class FittedWindow {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TextureWindowState window;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float baselineZoom;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float contentScale;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float contentTranslateX;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final float contentTranslateY;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int viewW;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final int viewH;

        public FittedWindow(@NotNull TextureWindowState window, float f, float f2, float f3, float f4, int i, int i2) {
            Intrinsics.checkNotNullParameter(window, "window");
            this.window = window;
            this.baselineZoom = f;
            this.contentScale = f2;
            this.contentTranslateX = f3;
            this.contentTranslateY = f4;
            this.viewW = i;
            this.viewH = i2;
        }

        /* renamed from: a, reason: from getter */
        public final float getBaselineZoom() {
            return this.baselineZoom;
        }

        /* renamed from: b, reason: from getter */
        public final float getContentScale() {
            return this.contentScale;
        }

        /* renamed from: c, reason: from getter */
        public final float getContentTranslateX() {
            return this.contentTranslateX;
        }

        /* renamed from: d, reason: from getter */
        public final float getContentTranslateY() {
            return this.contentTranslateY;
        }

        /* renamed from: e, reason: from getter */
        public final int getViewH() {
            return this.viewH;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FittedWindow)) {
                return false;
            }
            FittedWindow fittedWindow = (FittedWindow) other;
            return Intrinsics.areEqual(this.window, fittedWindow.window) && Float.compare(this.baselineZoom, fittedWindow.baselineZoom) == 0 && Float.compare(this.contentScale, fittedWindow.contentScale) == 0 && Float.compare(this.contentTranslateX, fittedWindow.contentTranslateX) == 0 && Float.compare(this.contentTranslateY, fittedWindow.contentTranslateY) == 0 && this.viewW == fittedWindow.viewW && this.viewH == fittedWindow.viewH;
        }

        /* renamed from: f, reason: from getter */
        public final int getViewW() {
            return this.viewW;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final TextureWindowState getWindow() {
            return this.window;
        }

        public int hashCode() {
            return (((((((((((this.window.hashCode() * 31) + Float.hashCode(this.baselineZoom)) * 31) + Float.hashCode(this.contentScale)) * 31) + Float.hashCode(this.contentTranslateX)) * 31) + Float.hashCode(this.contentTranslateY)) * 31) + Integer.hashCode(this.viewW)) * 31) + Integer.hashCode(this.viewH);
        }

        @NotNull
        public String toString() {
            return "FittedWindow(window=" + this.window + ", baselineZoom=" + this.baselineZoom + ", contentScale=" + this.contentScale + ", contentTranslateX=" + this.contentTranslateX + ", contentTranslateY=" + this.contentTranslateY + ", viewW=" + this.viewW + ", viewH=" + this.viewH + ")";
        }
    }

    @NotNull
    public final TemplateImageItem a(@NotNull TemplateImageItem item, @NotNull Context context, @NotNull nsh fileStore) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        FittedWindow fittedWindowC = c(item, context, osh.c(fileStore));
        TextureWindowState window = fittedWindowC.getWindow();
        yr6.a.d("CoopSubjectCenterLayout", "apply widgetId=" + item.getWidgetId() + " baselineZoom=" + fittedWindowC.getBaselineZoom() + " tw=" + window.getVisibleWidth() + "x" + window.getVisibleHeight() + " pan=" + window.getPanX() + Consistents.CONTACT_DOS + window.getPanY());
        return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, fittedWindowC.getContentScale(), fittedWindowC.getContentTranslateX(), fittedWindowC.getContentTranslateY(), fittedWindowC.getViewW(), fittedWindowC.getViewH(), null, null, null, false, null, null, 0L, null, null, null, null, null, null, window.getVisibleWidth(), window.getVisibleHeight(), window.getPanX(), window.getPanY(), null, false, false, null, null, null, null, null, null, -1, -31457529, 3, null);
    }

    public final float b(@NotNull TemplateImageItem item, @NotNull Context context, @NotNull String editDirPath) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editDirPath, "editDirPath");
        return c(item, context, editDirPath).getBaselineZoom();
    }

    public final FittedWindow c(TemplateImageItem item, Context context, String editDirPath) {
        if (!item.isCoop()) {
            throw new IllegalStateException("CoopSubjectCenterLayout requires coop");
        }
        VideoCoverStrokeMeta videoCoverStrokeMetaG = g(editDirPath);
        if (videoCoverStrokeMetaG == null) {
            throw new IllegalStateException("coop cover_stroke_meta missing widgetId=" + item.getWidgetId());
        }
        int coverWidth = videoCoverStrokeMetaG.getCoverWidth();
        int coverHeight = videoCoverStrokeMetaG.getCoverHeight();
        int bboxRight = videoCoverStrokeMetaG.getBboxRight() - videoCoverStrokeMetaG.getBboxLeft();
        int bboxBottom = videoCoverStrokeMetaG.getBboxBottom() - videoCoverStrokeMetaG.getBboxTop();
        if (coverWidth <= 0 || coverHeight <= 0 || bboxRight <= 0 || bboxBottom <= 0) {
            throw new IllegalStateException("coop subject bbox invalid widgetId=" + item.getWidgetId() + " cover=" + coverWidth + "x" + coverHeight + " bbox=" + bboxRight + " x " + bboxBottom);
        }
        float f = coverWidth;
        float bboxLeft = ((videoCoverStrokeMetaG.getBboxLeft() + videoCoverStrokeMetaG.getBboxRight()) / 2.0f) / f;
        float f2 = coverHeight;
        float bboxTop = ((videoCoverStrokeMetaG.getBboxTop() + videoCoverStrokeMetaG.getBboxBottom()) / 2.0f) / f2;
        float f3 = bboxRight / f;
        float f4 = bboxBottom / f2;
        Bitmap bgMask = item.getBgMask();
        if (bgMask != null) {
            if (bgMask.isRecycled() || bgMask.getWidth() <= 0 || bgMask.getHeight() <= 0) {
                bgMask = null;
            }
            if (bgMask != null) {
                MaskOpaqueBounds maskOpaqueBoundsA = y9b.a.a(bgMask);
                if (maskOpaqueBoundsA == null) {
                    throw new IllegalStateException("coop bgMask empty widgetId=" + item.getWidgetId());
                }
                float fCenterX = maskOpaqueBoundsA.getRect().centerX() / maskOpaqueBoundsA.getWidth();
                float fCenterY = maskOpaqueBoundsA.getRect().centerY() / maskOpaqueBoundsA.getHeight();
                float fWidth = maskOpaqueBoundsA.getRect().width() / maskOpaqueBoundsA.getWidth();
                float fHeight = maskOpaqueBoundsA.getRect().height() / maskOpaqueBoundsA.getHeight();
                int iCoerceAtLeast = RangesKt.coerceAtLeast(item.getWidthPx(), 1);
                int iCoerceAtLeast2 = RangesKt.coerceAtLeast(item.getHeightPx(), 1);
                erm ermVar = erm.a;
                Pair<Integer, Integer> pairK = ermVar.k(context, item, null, false);
                if (pairK != null) {
                    float fD = d(iCoerceAtLeast, iCoerceAtLeast2, pairK.getFirst().intValue(), pairK.getSecond().intValue(), f3, f4, fWidth, fHeight);
                    TextureWindowState textureWindowStateE = e(iCoerceAtLeast, iCoerceAtLeast2, pairK.getFirst().intValue(), pairK.getSecond().intValue(), fCenterX, fCenterY, bboxLeft, bboxTop, fD);
                    Triple<Float, Float, Float> tripleM = ermVar.m(iCoerceAtLeast, iCoerceAtLeast2, pairK.getFirst().intValue(), pairK.getSecond().intValue(), textureWindowStateE, iCoerceAtLeast, iCoerceAtLeast2, null);
                    return new FittedWindow(textureWindowStateE, fD, tripleM.component1().floatValue(), tripleM.component2().floatValue(), tripleM.component3().floatValue(), iCoerceAtLeast, iCoerceAtLeast2);
                }
                throw new IllegalStateException("coop content size missing widgetId=" + item.getWidgetId());
            }
        }
        throw new IllegalStateException("coop bgMask missing widgetId=" + item.getWidgetId());
    }

    public final float d(int viewW, int viewH, int contentW, int contentH, float subjectW, float subjectH, float limitW, float limitH) {
        float f = viewW;
        float f2 = contentW;
        float f3 = viewH;
        float f4 = contentH;
        float fMax = Math.max(f / f2, f3 / f4);
        float fMin = Math.min((limitW * f) / (subjectW * f2), (limitH * f3) / (subjectH * f4));
        if (fMax > 0.0f && Math.abs(fMin) <= Float.MAX_VALUE && fMin > 0.0f) {
            return fMin / fMax;
        }
        throw new IllegalStateException("coop fit_center scale invalid base=" + fMax + " fit=" + fMin);
    }

    public final TextureWindowState e(int viewW, int viewH, int contentW, int contentH, float maskCx, float maskCy, float subjectCx, float subjectCy, float baselineZoom) {
        float f = viewW;
        float f2 = contentW;
        float f3 = viewH;
        float f4 = contentH;
        float fMax = baselineZoom * Math.max(f / f2, f3 / f4);
        float f5 = f / (f2 * fMax);
        float f6 = f3 / (f4 * fMax);
        return rj5.a.a(new TextureWindowState(f5, f6, (subjectCx - 0.5f) - ((maskCx - 0.5f) * f5), (subjectCy - 0.5f) - ((maskCy - 0.5f) * f6)), null, false);
    }

    @Nullable
    public final VideoCoverStrokeMeta f(@NotNull TemplateImageItem item, @NotNull nsh fileStore) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        if (item.isCoop()) {
            return g(osh.c(fileStore));
        }
        return null;
    }

    @Nullable
    public final VideoCoverStrokeMeta g(@NotNull String editDirPath) {
        String absolutePath;
        d dVarB;
        Intrinsics.checkNotNullParameter(editDirPath, "editDirPath");
        d.Companion companion = d.INSTANCE;
        d dVarB2 = companion.b(editDirPath);
        VideoCoverStrokeMeta videoCoverStrokeMetaE = dVarB2 != null ? qho.a.e(dVarB2.h()) : null;
        if (videoCoverStrokeMetaE != null) {
            return videoCoverStrokeMetaE;
        }
        File parentFile = new File(editDirPath).getParentFile();
        if (parentFile == null || (absolutePath = parentFile.getAbsolutePath()) == null || (dVarB = companion.b(absolutePath)) == null) {
            return null;
        }
        return qho.a.e(dVarB.h());
    }
}
