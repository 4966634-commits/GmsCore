package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.dzd;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u0019\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b \u0010!J9\u0010$\u001a\u0004\u0018\u00010\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u00132\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000e¢\u0006\u0004\b$\u0010%J)\u0010&\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b&\u0010!JI\u0010/\u001a\u00020.2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00132\u0006\u0010,\u001a\u00020+2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b/\u00100J\u0013\u00102\u001a\u000201*\u00020\u0013H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b4\u00105J?\u00108\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b8\u00109¨\u0006:"}, d2 = {"Lcom/oplus/aiunit/vision/ugo;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "sibling", "selected", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "", "designW", "designH", "", "outsideAlpha", "Lcom/oplus/aiunit/vision/ugo$a;", "b", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/azm;IIF)Lcom/oplus/aiunit/vision/ugo$a;", "Landroid/graphics/Bitmap;", "slotBitmap", "Lcom/oplus/aiunit/vision/dzd$e;", "slotLayout", "screenW", "screenH", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/dzd$e;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIF)Landroid/graphics/Bitmap;", "item", "Lcom/oplus/aiunit/vision/dzd$c;", "spec", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/dzd$c;)Landroid/graphics/Bitmap;", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;II)Landroid/graphics/Bitmap;", "shade", "ringAlpha", "c", "(Landroid/graphics/Bitmap;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIF)Landroid/graphics/Bitmap;", "j", "Landroid/graphics/Canvas;", "canvas", "image", "mask", "Landroid/graphics/Matrix;", "matrix", "overlay", "", "d", "(Landroid/graphics/Canvas;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Matrix;IILandroid/graphics/Bitmap;)V", "", "f", "(Landroid/graphics/Bitmap;)Z", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "x", "y", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/graphics/Bitmap;IILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;II)I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoEditSiblingAlphaBaker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditSiblingAlphaBaker.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/preview/VideoEditSiblingAlphaBaker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,314:1\n1#2:315\n470#3:316\n*S KotlinDebug\n*F\n+ 1 VideoEditSiblingAlphaBaker.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/preview/VideoEditSiblingAlphaBaker\n*L\n208#1:316\n*E\n"})
/* loaded from: classes2.dex */
public final class ugo {

    @NotNull
    public static final ugo a = new ugo();

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/ugo$a;", "", "Landroid/graphics/Bitmap;", "bitmap", "", "layerZ", "<init>", "(Landroid/graphics/Bitmap;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ugo$a, reason: from toString */
    public static final /* data */ class BakedSlot {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bitmap bitmap;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int layerZ;

        public BakedSlot(@NotNull Bitmap bitmap, int i) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.bitmap = bitmap;
            this.layerZ = i;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        /* renamed from: b, reason: from getter */
        public final int getLayerZ() {
            return this.layerZ;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BakedSlot)) {
                return false;
            }
            BakedSlot bakedSlot = (BakedSlot) other;
            return Intrinsics.areEqual(this.bitmap, bakedSlot.bitmap) && this.layerZ == bakedSlot.layerZ;
        }

        public int hashCode() {
            return (this.bitmap.hashCode() * 31) + Integer.hashCode(this.layerZ);
        }

        @NotNull
        public String toString() {
            return "BakedSlot(bitmap=" + this.bitmap + ", layerZ=" + this.layerZ + ")";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0131  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap a(@NotNull Bitmap slotBitmap, @NotNull dzd.RectLayout slotLayout, @NotNull TemplateImageItem selected, int screenW, int screenH, float outsideAlpha) {
        String str;
        int i;
        int i2;
        int i3;
        Bitmap bitmap;
        TemplateImageItem templateImageItem;
        boolean z;
        int i4 = screenW;
        int i5 = screenH;
        Intrinsics.checkNotNullParameter(slotBitmap, "slotBitmap");
        Intrinsics.checkNotNullParameter(slotLayout, "slotLayout");
        Intrinsics.checkNotNullParameter(selected, "selected");
        if (i4 <= 0 || i5 <= 0 || slotBitmap.isRecycled() || slotBitmap.getWidth() <= 0 || slotBitmap.getHeight() <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect rect = new Rect(slotLayout.getLeftPx(), slotLayout.getTopPx(), slotLayout.getLeftPx() + slotLayout.getWidthPx(), slotLayout.getTopPx() + slotLayout.getHeightPx());
        canvas.drawBitmap(slotBitmap, (Rect) null, rect, new Paint(3));
        ugo ugoVar = this;
        TemplateImageItem templateImageItemE = ugoVar.e(selected);
        Bitmap bitmapK = i1n.a.k(templateImageItemE);
        int[] iArr = new int[i4 * i5];
        bitmapCreateBitmap.getPixels(iArr, 0, i4, 0, 0, screenW, i5);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(rect.left, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(rect.top, 0);
        int iCoerceAtMost = RangesKt.coerceAtMost(rect.right, i4);
        int iCoerceAtMost2 = RangesKt.coerceAtMost(rect.bottom, i5);
        while (iCoerceAtLeast2 < iCoerceAtMost2) {
            int i6 = iCoerceAtLeast;
            while (i6 < iCoerceAtMost) {
                int i7 = (iCoerceAtLeast2 * i4) + i6;
                int i8 = iArr[i7];
                if (bitmapK != null) {
                    int i9 = i4;
                    int i10 = i5;
                    i = iCoerceAtLeast2;
                    i2 = iCoerceAtMost;
                    ugo ugoVar2 = ugoVar;
                    Bitmap bitmap2 = bitmapK;
                    i3 = i8;
                    TemplateImageItem templateImageItem2 = templateImageItemE;
                    bitmap = bitmap2;
                    templateImageItem = templateImageItem2;
                    if (ugoVar2.i(bitmap2, i6, i, templateImageItem2, i9, i10) > 127) {
                        z = true;
                    }
                    iArr[i7] = tgo.a.a(i3, z, outsideAlpha);
                    i6++;
                    ugoVar = this;
                    iCoerceAtLeast2 = i;
                    iCoerceAtMost = i2;
                    templateImageItemE = templateImageItem;
                    bitmapK = bitmap;
                    i4 = screenW;
                    i5 = screenH;
                } else {
                    i = iCoerceAtLeast2;
                    i2 = iCoerceAtMost;
                    i3 = i8;
                    bitmap = bitmapK;
                    templateImageItem = templateImageItemE;
                }
                z = false;
                iArr[i7] = tgo.a.a(i3, z, outsideAlpha);
                i6++;
                ugoVar = this;
                iCoerceAtLeast2 = i;
                iCoerceAtMost = i2;
                templateImageItemE = templateImageItem;
                bitmapK = bitmap;
                i4 = screenW;
                i5 = screenH;
            }
            iCoerceAtLeast2++;
            ugoVar = this;
            i4 = screenW;
            bitmapK = bitmapK;
            i5 = screenH;
        }
        Bitmap bitmap3 = bitmapK;
        bitmapCreateBitmap.setPixels(iArr, 0, screenW, 0, 0, screenW, screenH);
        String widgetId = templateImageItemE.getWidgetId();
        int widthPx = slotLayout.getWidthPx();
        int heightPx = slotLayout.getHeightPx();
        if (bitmap3 != null) {
            str = bitmap3.getWidth() + "x" + bitmap3.getHeight();
            if (str == null) {
                str = AbstractJsonLexerKt.NULL;
            }
        }
        hnp.a("VideoEditSiblingAlphaBaker", "bake selected=" + widgetId + " canvas=" + screenW + "x" + screenH + " layout=" + widthPx + "x" + heightPx + " bgMask=" + str);
        return bitmapCreateBitmap;
    }

    @Nullable
    public final BakedSlot b(@NotNull Context context, @NotNull TemplateImageItem sibling, @NotNull TemplateImageItem selected, @NotNull TemplatePreviewFrame frame, int designW, int designH, float outsideAlpha) {
        dzd.RectLayout rectLayout;
        int layerZ;
        Bitmap bitmapG;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sibling, "sibling");
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(frame, "frame");
        dzd dzdVarC = k1n.c(k1n.a, sibling, frame, designW, designH, context, false, OverlayScene.EDIT, selected.getDofEnabled(), 32, null);
        if (dzdVarC == null) {
            return null;
        }
        if (dzdVarC instanceof dzd.MaskedSlotVideo) {
            dzd.MaskedSlotVideo maskedSlotVideo = (dzd.MaskedSlotVideo) dzdVarC;
            rectLayout = maskedSlotVideo.getLayout();
            layerZ = maskedSlotVideo.getLayerZ();
            bitmapG = h(sibling, maskedSlotVideo);
            if (bitmapG == null) {
                return null;
            }
        } else {
            if (!(dzdVarC instanceof dzd.Image)) {
                return null;
            }
            rectLayout = new dzd.RectLayout(0, 0, designW, designH);
            layerZ = ((dzd.Image) dzdVarC).getLayerZ();
            bitmapG = g(sibling, designW, designH);
            if (bitmapG == null) {
                return null;
            }
        }
        Bitmap bitmap = bitmapG;
        int i = layerZ;
        try {
            Bitmap bitmapA = a(bitmap, rectLayout, selected, designW, designH, outsideAlpha);
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            if (bitmapA == null) {
                return null;
            }
            return new BakedSlot(bitmapA, i);
        } finally {
        }
    }

    @Nullable
    public final Bitmap c(@Nullable Bitmap shade, @NotNull TemplateImageItem selected, int screenW, int screenH, float ringAlpha) {
        int i;
        TemplateImageItem templateImageItem;
        Bitmap bitmap;
        boolean z;
        int i2 = screenW;
        int i3 = screenH;
        Intrinsics.checkNotNullParameter(selected, "selected");
        if (i2 <= 0 || i3 <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Bitmap bitmap2 = (shade == null || shade.isRecycled() || shade.getWidth() <= 0 || shade.getHeight() <= 0) ? null : shade;
        if (bitmap2 != null) {
            new Canvas(bitmapCreateBitmap).drawBitmap(bitmap2, (Rect) null, new Rect(0, 0, i2, i3), new Paint(3));
        }
        TemplateImageItem templateImageItemE = e(selected);
        Bitmap bitmapK = i1n.a.k(templateImageItemE);
        int[] iArr = new int[i2 * i3];
        bitmapCreateBitmap.getPixels(iArr, 0, i2, 0, 0, screenW, i3);
        int i4 = 0;
        while (i4 < i3) {
            int i5 = 0;
            while (i5 < i2) {
                int i6 = (i4 * i2) + i5;
                if (bitmapK != null) {
                    templateImageItem = templateImageItemE;
                    bitmap = bitmapK;
                    i = i4;
                    if (i(bitmap, i5, i, templateImageItem, i2, i3) > 127) {
                        z = true;
                    }
                    iArr[i6] = tgo.a.b(iArr[i6], z, ringAlpha);
                    i5++;
                    i3 = screenH;
                    bitmapK = bitmap;
                    i4 = i;
                    templateImageItemE = templateImageItem;
                    i2 = screenW;
                } else {
                    i = i4;
                    templateImageItem = templateImageItemE;
                    bitmap = bitmapK;
                }
                z = false;
                iArr[i6] = tgo.a.b(iArr[i6], z, ringAlpha);
                i5++;
                i3 = screenH;
                bitmapK = bitmap;
                i4 = i;
                templateImageItemE = templateImageItem;
                i2 = screenW;
            }
            i4++;
            i2 = screenW;
            i3 = screenH;
        }
        bitmapCreateBitmap.setPixels(iArr, 0, screenW, 0, 0, screenW, screenH);
        return bitmapCreateBitmap;
    }

    public final void d(Canvas canvas, Bitmap image, Bitmap mask, Matrix matrix, int designW, int designH, Bitmap overlay) {
        Paint paint = new Paint(3);
        Paint paint2 = new Paint(3);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        Matrix matrix2 = new Matrix();
        float f = designW;
        float f2 = designH;
        matrix2.setRectToRect(new RectF(0.0f, 0.0f, mask.getWidth(), mask.getHeight()), new RectF(0.0f, 0.0f, f, f2), Matrix.ScaleToFit.FILL);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, f, f2, null);
        try {
            canvas.drawBitmap(image, matrix, paint);
            if (overlay != null) {
                canvas.drawBitmap(overlay, matrix, paint);
            }
            canvas.drawBitmap(mask, matrix2, paint2);
            canvas.restoreToCount(iSaveLayer);
        } catch (Throwable th) {
            canvas.restoreToCount(iSaveLayer);
            throw th;
        }
    }

    public final TemplateImageItem e(TemplateImageItem selected) {
        String bgMaskPath;
        if (i1n.a.k(selected) == null && (bgMaskPath = selected.getBgMaskPath()) != null) {
            if (StringsKt.isBlank(bgMaskPath)) {
                bgMaskPath = null;
            }
            if (bgMaskPath != null && new File(bgMaskPath).isFile()) {
                return TemplateImageItem.validBitmap$default(selected, null, 1, null);
            }
        }
        return selected;
    }

    public final boolean f(Bitmap bitmap) {
        return !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x011f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012b  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap g(@NotNull TemplateImageItem sibling, int designW, int designH) {
        Bitmap bitmap;
        Bitmap bitmap2;
        ugo ugoVar;
        int i;
        int i2;
        Bitmap bitmap3;
        Intrinsics.checkNotNullParameter(sibling, "sibling");
        if (designW <= 0 || designH <= 0) {
            return null;
        }
        if (sibling.getContentScale() == 0.0f) {
            hnp.b("VideoEditSiblingAlphaBaker", "rasterizeImageSlot contentScale=0 widgetId=" + sibling.getWidgetId());
            return null;
        }
        TemplateImageItem templateImageItemValidBitmap$default = TemplateImageItem.validBitmap$default(sibling, null, 1, null);
        i1n i1nVar = i1n.a;
        Bitmap bitmapK = i1nVar.k(templateImageItemValidBitmap$default);
        if (bitmapK == null) {
            hnp.b("VideoEditSiblingAlphaBaker", "rasterizeImageSlot bgMask missing widgetId=" + sibling.getWidgetId());
            return null;
        }
        Bitmap bitmapJ = j(templateImageItemValidBitmap$default, designW, designH);
        if (bitmapJ == null) {
            Bitmap origin = templateImageItemValidBitmap$default.getOrigin();
            bitmap = (origin == null || !a.f(origin)) ? null : origin;
        } else {
            bitmap = bitmapJ;
        }
        if (bitmap == null) {
            hnp.b("VideoEditSiblingAlphaBaker", "rasterizeImageSlot origin missing widgetId=" + sibling.getWidgetId());
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(templateImageItemValidBitmap$default.getContentScale(), templateImageItemValidBitmap$default.getContentScale());
        matrix.postTranslate(templateImageItemValidBitmap$default.getContentTranslateX(), templateImageItemValidBitmap$default.getContentTranslateY());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(designW, designH, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        try {
            if (templateImageItemValidBitmap$default.getDofEnabled()) {
                ugoVar = this;
                bitmap2 = null;
            } else {
                Bitmap borderDofBitmap = templateImageItemValidBitmap$default.getBorderDofBitmap();
                if (borderDofBitmap == null) {
                    borderDofBitmap = templateImageItemValidBitmap$default.getDofBitmap();
                    if (borderDofBitmap != null && a.f(borderDofBitmap)) {
                        bitmap2 = borderDofBitmap;
                        ugoVar = this;
                    }
                    ugoVar = this;
                    bitmap2 = null;
                } else {
                    if (!a.f(borderDofBitmap)) {
                        borderDofBitmap = null;
                    }
                    if (borderDofBitmap == null) {
                        borderDofBitmap = templateImageItemValidBitmap$default.getDofBitmap();
                        if (borderDofBitmap != null) {
                        }
                        ugoVar = this;
                        bitmap2 = null;
                    }
                    bitmap2 = borderDofBitmap;
                    ugoVar = this;
                }
            }
            ugoVar.d(canvas, bitmap, bitmapK, matrix, designW, designH, bitmap2);
            if (templateImageItemValidBitmap$default.getDofEnabled()) {
                Bitmap borderDofBitmap2 = templateImageItemValidBitmap$default.getBorderDofBitmap();
                if (borderDofBitmap2 == null) {
                    borderDofBitmap2 = templateImageItemValidBitmap$default.getDofBitmap();
                    if (borderDofBitmap2 == null && a.f(borderDofBitmap2)) {
                        bitmap3 = borderDofBitmap2;
                        Bitmap bitmapL = i1nVar.l(templateImageItemValidBitmap$default);
                        if (bitmap3 == null) {
                            i = designW;
                            i2 = designH;
                        }
                    } else {
                        bitmap3 = null;
                        Bitmap bitmapL2 = i1nVar.l(templateImageItemValidBitmap$default);
                        if (bitmap3 == null && bitmapL2 != null) {
                            i = designW;
                            i2 = designH;
                            d(canvas, bitmap3, bitmapL2, matrix, i, i2, null);
                        }
                    }
                } else {
                    if (!a.f(borderDofBitmap2)) {
                        borderDofBitmap2 = null;
                    }
                    if (borderDofBitmap2 == null) {
                        borderDofBitmap2 = templateImageItemValidBitmap$default.getDofBitmap();
                        if (borderDofBitmap2 == null) {
                        }
                        bitmap3 = null;
                        Bitmap bitmapL22 = i1nVar.l(templateImageItemValidBitmap$default);
                        if (bitmap3 == null) {
                        }
                    }
                    bitmap3 = borderDofBitmap2;
                    Bitmap bitmapL222 = i1nVar.l(templateImageItemValidBitmap$default);
                    if (bitmap3 == null) {
                    }
                }
            } else {
                i = designW;
                i2 = designH;
            }
            if (bitmapJ != null) {
                bitmap = bitmapJ.isRecycled() ? null : bitmapJ;
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
            hnp.a("VideoEditSiblingAlphaBaker", "rasterizeImageSlot widgetId=" + templateImageItemValidBitmap$default.getWidgetId() + " scale=" + templateImageItemValidBitmap$default.getContentScale() + " tx=" + templateImageItemValidBitmap$default.getContentTranslateX() + " ty=" + templateImageItemValidBitmap$default.getContentTranslateY() + " dof=" + templateImageItemValidBitmap$default.getDofEnabled() + " canvas=" + i + "x" + i2);
            return bitmapCreateBitmap;
        } finally {
        }
    }

    @Nullable
    public final Bitmap h(@NotNull TemplateImageItem item, @NotNull dzd.MaskedSlotVideo spec) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(spec, "spec");
        return yho.a.j(item, spec);
    }

    public final int i(Bitmap mask, int x, int y, TemplateImageItem selected, int screenW, int screenH) {
        Integer numValueOf = Integer.valueOf(selected.getWidthPx());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            screenW = numValueOf.intValue();
        }
        Integer numValueOf2 = Integer.valueOf(selected.getHeightPx());
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        if (num != null) {
            screenH = num.intValue();
        }
        int positionX = selected.getPositionX();
        int positionY = selected.getPositionY();
        if (x < positionX || y < positionY || x >= positionX + screenW || y >= positionY + screenH) {
            return 0;
        }
        return (mask.getPixel(RangesKt.coerceIn(MathKt.roundToInt(((x - positionX) * mask.getWidth()) / screenW), 0, mask.getWidth() - 1), RangesKt.coerceIn(MathKt.roundToInt(((y - positionY) * mask.getHeight()) / screenH), 0, mask.getHeight() - 1)) >>> 24) & 255;
    }

    public final Bitmap j(TemplateImageItem item, int designW, int designH) {
        String bgColor;
        if (item.getCutoutEnabled() && (bgColor = item.getBgColor()) != null) {
            if (StringsKt.isBlank(bgColor)) {
                bgColor = null;
            }
            if (bgColor != null) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(designW, designH, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.eraseColor(Color.parseColor(bgColor));
                return bitmapCreateBitmap;
            }
        }
        return null;
    }
}
