package com.heytap.health.watchface.business.creation.category.template.editor.image.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.internal.view.SupportMenu;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.accessory.file.model.Constant;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.editor.image.widget.OverlaySafetyDetectView;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateGuideLine;
import com.oplus.aiunit.vision.CachedContourResult;
import com.oplus.aiunit.vision.DisplayGuideLine;
import com.oplus.aiunit.vision.yr6;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 \u008a\u00012\u00020\u0001:\u0003!\u008b\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"JE\u0010)\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u00192\b\u0010$\u001a\u0004\u0018\u00010\u00192\b\u0010%\u001a\u0004\u0018\u00010\u00192\b\u0010&\u001a\u0004\u0018\u00010\u00192\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u0019¢\u0006\u0004\b)\u0010*J+\u0010-\u001a\u00020\f2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00152\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u0019¢\u0006\u0004\b-\u0010.J;\u00103\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\u00192\b\b\u0002\u0010(\u001a\u00020\u0019¢\u0006\u0004\b3\u00104J'\u00106\u001a\u00020\f2\b\u00105\u001a\u0004\u0018\u00010\u00122\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u0019¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0019¢\u0006\u0004\b8\u00109J%\u0010=\u001a\u00020\f2\u0006\u0010:\u001a\u00020\u00192\u0006\u0010;\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\u0019¢\u0006\u0004\b=\u0010>J/\u0010B\u001a\u00020\f2\u0006\u0010?\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010@\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\u0006H\u0014¢\u0006\u0004\bB\u0010CJ\u001f\u0010F\u001a\u00020\f2\u0006\u0010D\u001a\u00020\u00012\u0006\u0010E\u001a\u00020\u0006H\u0014¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\f2\u0006\u0010I\u001a\u00020HH\u0014¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\fH\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\fH\u0002¢\u0006\u0004\bN\u0010MR\u0014\u0010P\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010Q\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010OR\u0014\u0010T\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010SR\u0014\u0010U\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010OR\u0014\u0010W\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010VR\u0014\u0010X\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010VR\u0014\u0010Y\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010VR\u0014\u0010[\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010VR\u0014\u0010]\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010VR\u0014\u0010_\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010VR\u0016\u0010'\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010(\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010aR\u0016\u0010d\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010aR\u0016\u0010f\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010aR\u0016\u0010g\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010aR\u0016\u0010j\u001a\u00020h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010iR\u0016\u0010k\u001a\u00020h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010iR\u0016\u0010m\u001a\u00020h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010iR\u0016\u0010o\u001a\u00020h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010iR\u0016\u0010q\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010aR\u0016\u0010s\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010aR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020+0t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00160t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010vR\u0018\u0010{\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010zR\u0014\u0010\u007f\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0016\u0010\u0081\u0001\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010~R\u0016\u0010\u0083\u0001\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010~R\u0016\u0010\u0085\u0001\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010~R\u0016\u0010\u0087\u0001\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010~R\u0016\u0010\u0089\u0001\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010~¨\u0006\u008c\u0001"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/widget/OverlaySafetyDetectView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/widget/OverlaySafetyDetectView$b;", "listener", "", "setOnSafetyDetectListener", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/widget/OverlaySafetyDetectView$b;)V", "Landroid/graphics/Path;", "f", "()Landroid/graphics/Path;", "Landroid/graphics/RectF;", CmcdData.STREAMING_FORMAT_HLS, "()Landroid/graphics/RectF;", "", "Lcom/oplus/aiunit/vision/kb6;", "g", "()Ljava/util/List;", "", "x", "y", "", "c", "(FF)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/qk2;", "result", "b", "(Lcom/oplus/aiunit/vision/qk2;)V", "startX", "startY", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "viewportWidth", "viewportHeight", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;FF)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateGuideLine;", "lines", "n", "(Ljava/util/List;FF)V", "Landroid/graphics/Rect;", "faceRect", "imageWidth", "imageHeight", "k", "(Landroid/graphics/Rect;IIFF)V", "rect", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/graphics/RectF;FF)V", "o", "(FF)V", "scale", "translateX", "translateY", "j", "(FFF)V", "w", "oldw", "oldh", "onSizeChanged", "(IIII)V", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "d", "()V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/graphics/Path;", Constant.SOURCE_PATH, "displayPath", "Landroid/graphics/Matrix;", "Landroid/graphics/Matrix;", "drawMatrix", "callbackContourPath", "Landroid/graphics/RectF;", "sourceFaceRect", "displayFaceRect", "sourceTimeRect", TtmlNode.TAG_P, "displayTimeRect", "q", "sourceDisplayAreaRect", "r", "displayAreaRect", CmcdData.STREAMING_FORMAT_SS, UserInfo.SEX_FEMALE, "t", "u", "contourScale", "v", "contourTranslateX", "contourTranslateY", "", "Z", "hasSourceFace", "hasSourceTime", "z", "hasSourceDisplayArea", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "hasSourceGuideLines", "B", "overlayViewportWidth", "C", "overlayViewportHeight", "", "D", "Ljava/util/List;", "sourceGuideLines", ExifInterface.LONGITUDE_EAST, "displayGuideLines", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/widget/OverlaySafetyDetectView$b;", "safetyDetectListener", "Landroid/graphics/Paint;", "G", "Landroid/graphics/Paint;", "pathPaint", "H", "faceRectPaint", "I", "timeRectPaint", "L", "displayAreaFillPaint", "M", "nineGridPaint", "Q", "guideLinePaint", "R", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverlaySafetyDetectView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlaySafetyDetectView.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/widget/OverlaySafetyDetectView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,381:1\n1869#2,2:382\n1869#2,2:385\n1#3:384\n*S KotlinDebug\n*F\n+ 1 OverlaySafetyDetectView.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/widget/OverlaySafetyDetectView\n*L\n270#1:382,2\n357#1:385,2\n*E\n"})
/* loaded from: classes2.dex */
public final class OverlaySafetyDetectView extends View {
    public static final int W = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public boolean hasSourceGuideLines;

    /* renamed from: B, reason: from kotlin metadata */
    public float overlayViewportWidth;

    /* renamed from: C, reason: from kotlin metadata */
    public float overlayViewportHeight;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final List<TemplateGuideLine> sourceGuideLines;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final List<DisplayGuideLine> displayGuideLines;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public b safetyDetectListener;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final Paint pathPaint;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final Paint faceRectPaint;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final Paint timeRectPaint;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final Paint displayAreaFillPaint;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final Paint nineGridPaint;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final Paint guideLinePaint;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Path sourcePath;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Path displayPath;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Matrix drawMatrix;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Path callbackContourPath;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final RectF sourceFaceRect;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final RectF displayFaceRect;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final RectF sourceTimeRect;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final RectF displayTimeRect;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final RectF sourceDisplayAreaRect;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final RectF displayAreaRect;

    /* renamed from: s, reason: from kotlin metadata */
    public float viewportWidth;

    /* renamed from: t, reason: from kotlin metadata */
    public float viewportHeight;

    /* renamed from: u, reason: from kotlin metadata */
    public float contourScale;

    /* renamed from: v, reason: from kotlin metadata */
    public float contourTranslateX;

    /* renamed from: w, reason: from kotlin metadata */
    public float contourTranslateY;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean hasSourceFace;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean hasSourceTime;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean hasSourceDisplayArea;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/widget/OverlaySafetyDetectView$b;", "", "Landroid/graphics/Path;", "contourPath", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Path;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(@NotNull Path contourPath);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OverlaySafetyDetectView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void e(OverlaySafetyDetectView overlaySafetyDetectView) {
        overlaySafetyDetectView.i();
    }

    public final void b(@Nullable CachedContourResult result) {
        if (result != null && !result.getContourPath().isEmpty()) {
            this.sourcePath.set(result.getContourPath());
            o(result.getImageWidth(), result.getImageHeight());
            i();
        } else {
            this.sourcePath.reset();
            this.displayPath.reset();
            d();
            invalidate();
        }
    }

    @Nullable
    public final String c(float x, float y) {
        return null;
    }

    public final void d() {
        b bVar = this.safetyDetectListener;
        if (bVar == null) {
            return;
        }
        this.callbackContourPath.set(this.displayPath);
        bVar.a(this.callbackContourPath);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final Path getDisplayPath() {
        return this.displayPath;
    }

    @NotNull
    public final List<DisplayGuideLine> g() {
        return this.hasSourceGuideLines ? CollectionsKt.toList(this.displayGuideLines) : CollectionsKt.emptyList();
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final RectF getDisplayTimeRect() {
        return this.displayTimeRect;
    }

    public final void i() {
        this.displayPath.reset();
        this.displayFaceRect.setEmpty();
        this.displayTimeRect.setEmpty();
        this.displayAreaRect.setEmpty();
        this.displayGuideLines.clear();
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            d();
            invalidate();
            return;
        }
        this.drawMatrix.reset();
        Matrix matrix = this.drawMatrix;
        float f = this.contourScale;
        matrix.postScale(f, f);
        this.drawMatrix.postTranslate(this.contourTranslateX, this.contourTranslateY);
        if (!this.sourcePath.isEmpty()) {
            this.sourcePath.transform(this.drawMatrix, this.displayPath);
        }
        if (this.hasSourceFace) {
            this.drawMatrix.mapRect(this.displayFaceRect, this.sourceFaceRect);
        }
        if (this.hasSourceTime) {
            Float fValueOf = Float.valueOf(this.overlayViewportWidth);
            if (fValueOf.floatValue() <= 0.0f) {
                fValueOf = null;
            }
            float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 390.0f;
            Float fValueOf2 = Float.valueOf(this.overlayViewportHeight);
            if (fValueOf2.floatValue() <= 0.0f) {
                fValueOf2 = null;
            }
            float f2 = width / fFloatValue;
            float fFloatValue2 = height / (fValueOf2 != null ? fValueOf2.floatValue() : 450.0f);
            RectF rectF = this.displayTimeRect;
            RectF rectF2 = this.sourceTimeRect;
            rectF.set(rectF2.left * f2, rectF2.top * fFloatValue2, rectF2.right * f2, rectF2.bottom * fFloatValue2);
        }
        if (this.hasSourceDisplayArea) {
            Float fValueOf3 = Float.valueOf(this.overlayViewportWidth);
            if (fValueOf3.floatValue() <= 0.0f) {
                fValueOf3 = null;
            }
            float fFloatValue3 = fValueOf3 != null ? fValueOf3.floatValue() : 390.0f;
            Float fValueOf4 = Float.valueOf(this.overlayViewportHeight);
            if (fValueOf4.floatValue() <= 0.0f) {
                fValueOf4 = null;
            }
            float fFloatValue4 = fValueOf4 != null ? fValueOf4.floatValue() : 450.0f;
            float f3 = width / fFloatValue3;
            float f4 = height / fFloatValue4;
            RectF rectF3 = this.displayAreaRect;
            RectF rectF4 = this.sourceDisplayAreaRect;
            rectF3.set(rectF4.left * f3, rectF4.top * f4, rectF4.right * f3, rectF4.bottom * f4);
            yr6.a.b("OverlaySafetyDetectView", "rebuildDisplayPath displayArea viewW=" + width + " viewH=" + height + " overlayViewportW=" + fFloatValue3 + " overlayViewportH=" + fFloatValue4 + " mapped=" + this.displayAreaRect);
        }
        if (this.hasSourceGuideLines) {
            Float fValueOf5 = Float.valueOf(this.overlayViewportWidth);
            if (fValueOf5.floatValue() <= 0.0f) {
                fValueOf5 = null;
            }
            float fFloatValue5 = fValueOf5 != null ? fValueOf5.floatValue() : 390.0f;
            Float fValueOf6 = Float.valueOf(this.overlayViewportHeight);
            Float f5 = fValueOf6.floatValue() > 0.0f ? fValueOf6 : null;
            float f6 = width / fFloatValue5;
            float fFloatValue6 = height / (f5 != null ? f5.floatValue() : 450.0f);
            for (TemplateGuideLine templateGuideLine : this.sourceGuideLines) {
                this.displayGuideLines.add(new DisplayGuideLine(templateGuideLine.getStartX() * f6, templateGuideLine.getStartY() * fFloatValue6, templateGuideLine.getEndX() * f6, templateGuideLine.getEndY() * fFloatValue6));
            }
        }
        d();
        invalidate();
    }

    public final void j(float scale, float translateX, float translateY) {
        if (Math.abs(scale) > Float.MAX_VALUE || Math.abs(translateX) > Float.MAX_VALUE || Math.abs(translateY) > Float.MAX_VALUE) {
            return;
        }
        this.contourScale = scale;
        this.contourTranslateX = translateX;
        this.contourTranslateY = translateY;
        i();
    }

    public final void k(@Nullable Rect faceRect, int imageWidth, int imageHeight, float viewportWidth, float viewportHeight) {
        this.hasSourceFace = faceRect != null;
        if (faceRect != null) {
            this.sourceFaceRect.set(faceRect);
            if (imageWidth > 0 && imageHeight > 0) {
                o(imageWidth, imageHeight);
            }
        } else {
            this.sourceFaceRect.setEmpty();
            this.displayFaceRect.setEmpty();
        }
        if (viewportWidth > 0.0f && viewportHeight > 0.0f) {
            this.overlayViewportWidth = viewportWidth;
            this.overlayViewportHeight = viewportHeight;
        }
        i();
    }

    public final void l(@Nullable Float startX, @Nullable Float startY, @Nullable Float width, @Nullable Float height, float viewportWidth, float viewportHeight) {
        float fFloatValue = width != null ? width.floatValue() : 0.0f;
        float fFloatValue2 = height != null ? height.floatValue() : 0.0f;
        boolean z = startX != null && startY != null && fFloatValue > 0.0f && fFloatValue2 > 0.0f && viewportWidth > 0.0f && viewportHeight > 0.0f;
        this.hasSourceTime = z;
        if (z) {
            RectF rectF = this.sourceTimeRect;
            Intrinsics.checkNotNull(startX);
            float fFloatValue3 = startX.floatValue();
            Intrinsics.checkNotNull(startY);
            rectF.set(fFloatValue3, startY.floatValue(), startX.floatValue() + fFloatValue, startY.floatValue() + fFloatValue2);
            this.overlayViewportWidth = viewportWidth;
            this.overlayViewportHeight = viewportHeight;
        } else {
            this.sourceTimeRect.setEmpty();
            this.displayTimeRect.setEmpty();
        }
        i();
    }

    public final void m(@Nullable RectF rect, float viewportWidth, float viewportHeight) {
        this.hasSourceDisplayArea = rect != null && viewportWidth > 0.0f && viewportHeight > 0.0f && rect.width() > 0.0f && rect.height() > 0.0f;
        yr6 yr6Var = yr6.a;
        Float fValueOf = rect != null ? Float.valueOf(rect.width()) : null;
        Float fValueOf2 = rect != null ? Float.valueOf(rect.height()) : null;
        yr6Var.d("OverlaySafetyDetectView", "setDisplayAreaRect rect=" + rect + " rectW=" + fValueOf + " rectH=" + fValueOf2 + " viewportW=" + viewportWidth + " viewportH=" + viewportHeight + " hasSourceDisplayArea=" + this.hasSourceDisplayArea);
        if (this.hasSourceDisplayArea) {
            RectF rectF = this.sourceDisplayAreaRect;
            if (rect == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            rectF.set(rect);
            this.overlayViewportWidth = viewportWidth;
            this.overlayViewportHeight = viewportHeight;
        } else {
            this.sourceDisplayAreaRect.setEmpty();
            this.displayAreaRect.setEmpty();
        }
        i();
    }

    public final void n(@NotNull List<TemplateGuideLine> lines, float viewportWidth, float viewportHeight) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        this.sourceGuideLines.clear();
        this.sourceGuideLines.addAll(CollectionsKt.take(lines, 2));
        boolean z = !this.sourceGuideLines.isEmpty() && viewportWidth > 0.0f && viewportHeight > 0.0f;
        this.hasSourceGuideLines = z;
        if (z) {
            this.overlayViewportWidth = viewportWidth;
            this.overlayViewportHeight = viewportHeight;
        } else {
            this.displayGuideLines.clear();
        }
        i();
    }

    public final void o(float width, float height) {
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        this.viewportWidth = width;
        this.viewportHeight = height;
        i();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        i();
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NotNull View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (visibility == 0) {
            post(new Runnable() { // from class: com.oplus.aiunit.vision.bzd
                @Override // java.lang.Runnable
                public final void run() {
                    OverlaySafetyDetectView.e(this.i);
                }
            });
        }
    }

    public final void setOnSafetyDetectListener(@Nullable b listener) {
        this.safetyDetectListener = listener;
        d();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OverlaySafetyDetectView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ OverlaySafetyDetectView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OverlaySafetyDetectView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.sourcePath = new Path();
        this.displayPath = new Path();
        this.drawMatrix = new Matrix();
        this.callbackContourPath = new Path();
        this.sourceFaceRect = new RectF();
        this.displayFaceRect = new RectF();
        this.sourceTimeRect = new RectF();
        this.displayTimeRect = new RectF();
        this.sourceDisplayAreaRect = new RectF();
        this.displayAreaRect = new RectF();
        this.contourScale = 1.0f;
        this.sourceGuideLines = new ArrayList();
        this.displayGuideLines = new ArrayList();
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(SupportMenu.CATEGORY_MASK);
        paint.setStrokeWidth(getResources().getDisplayMetrics().density * 3.0f);
        this.pathPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(-16776961);
        paint2.setStrokeWidth(getResources().getDisplayMetrics().density * 2.0f);
        this.faceRectPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setColor(-16711936);
        paint3.setStrokeWidth(getResources().getDisplayMetrics().density * 2.0f);
        this.timeRectPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(Color.argb(64, 0, 180, 255));
        this.displayAreaFillPaint = paint4;
        Paint paint5 = new Paint(1);
        paint5.setStyle(style);
        paint5.setColor(Color.argb(Opcodes.IF_ICMPNE, 255, 255, 255));
        paint5.setStrokeWidth(getResources().getDisplayMetrics().density * 1.0f);
        this.nineGridPaint = paint5;
        Paint paint6 = new Paint(1);
        paint6.setStyle(style);
        paint6.setColor(-256);
        paint6.setStrokeWidth(getResources().getDisplayMetrics().density * 2.0f);
        this.guideLinePaint = paint6;
        setWillNotDraw(false);
        setClickable(false);
        setFocusable(false);
    }
}
