package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateMultiStandaloneExport;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001a\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0013J!\u0010$\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010%J3\u0010)\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b)\u0010*J!\u0010+\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b+\u0010!J\u0019\u0010,\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u0018H\u0002¢\u0006\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/oplus/aiunit/vision/r78;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Ljava/io/File;", "packRootFile", "", "slotRel", "", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/io/File;Ljava/lang/String;)Ljava/util/List;", "Landroid/graphics/Bitmap;", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Landroid/graphics/Bitmap;", "portraitDir", "Lcom/oplus/aiunit/vision/wk7;", "k", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/io/File;)Lcom/oplus/aiunit/vision/wk7;", "portraitBitmap", CmcdData.STREAM_TYPE_LIVE, "(Landroid/graphics/Bitmap;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/io/File;)Lcom/oplus/aiunit/vision/wk7;", "source", "", "stripHeight", "c", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/Integer;", "mask", "alphaThreshold", "d", "(Landroid/graphics/Bitmap;I)Ljava/lang/Integer;", CmcdData.OBJECT_TYPE_MANIFEST, "contextLabel", "b", "(Landroid/graphics/Bitmap;Ljava/lang/String;)Landroid/graphics/Bitmap;", "bitmap", "targetFile", "stripWidth", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/Bitmap;Ljava/io/File;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/oplus/aiunit/vision/wk7;", "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFrameSplitDepthOffFgStripGenerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameSplitDepthOffFgStripGenerator.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/video/FrameSplitDepthOffFgStripGenerator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,245:1\n1#2:246\n12476#3,2:247\n*S KotlinDebug\n*F\n+ 1 FrameSplitDepthOffFgStripGenerator.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/video/FrameSplitDepthOffFgStripGenerator\n*L\n218#1:247,2\n*E\n"})
/* loaded from: classes2.dex */
public final class r78 {

    @NotNull
    public static final r78 a = new r78();

    public final Bitmap a(int width, int height) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(RangesKt.coerceAtLeast(width, 1), RangesKt.coerceAtLeast(height, 1), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.eraseColor(0);
        return bitmapCreateBitmap;
    }

    public final Bitmap b(Bitmap mask, String contextLabel) {
        if (mask == null) {
            hnp.g("FrameSplitDepthOffFg", contextLabel + " fgMask missing, fallback 1x1");
        } else {
            if (TemplateMultiStandaloneExport.a.n()) {
                hnp.d("FrameSplitDepthOffFg", contextLabel + " skip transparent fg crop size=" + mask.getWidth() + "x" + mask.getHeight());
                return a(mask.getWidth(), mask.getHeight());
            }
            Integer numD = d(mask, 128);
            if (numD != null && numD.intValue() > 0) {
                return a(mask.getWidth(), numD.intValue());
            }
            hnp.g("FrameSplitDepthOffFg", contextLabel + " strip height unresolved, fallback 1x1");
        }
        return a(1, 1);
    }

    @NotNull
    public final Bitmap c(@NotNull Bitmap source, int stripHeight) {
        Intrinsics.checkNotNullParameter(source, "source");
        int iCoerceIn = RangesKt.coerceIn(stripHeight, 1, RangesKt.coerceAtLeast(source.getHeight(), 1));
        int iCoerceAtLeast = RangesKt.coerceAtLeast(source.getWidth(), 1);
        if (source.isRecycled() || iCoerceAtLeast <= 0 || iCoerceIn <= 0) {
            return a(1, 1);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(source, 0, 0, iCoerceAtLeast, iCoerceIn);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    @Nullable
    public final Integer d(@NotNull Bitmap mask, int alphaThreshold) {
        Intrinsics.checkNotNullParameter(mask, "mask");
        Bitmap bitmapI = i(mask);
        if (bitmapI == null) {
            return null;
        }
        boolean z = bitmapI != mask;
        try {
            return e(bitmapI, alphaThreshold);
        } finally {
            if (z && !bitmapI.isRecycled()) {
                bitmapI.recycle();
            }
        }
    }

    public final Integer e(Bitmap mask, int alphaThreshold) {
        int width = mask.getWidth();
        int height = mask.getHeight();
        if (width > 0 && height > 0) {
            int[] iArr = new int[width];
            int i = height - 1;
            while (-1 < i) {
                Bitmap bitmap = mask;
                bitmap.getPixels(iArr, 0, width, 0, i, width, 1);
                for (int i2 = 0; i2 < width; i2++) {
                    if (((iArr[i2] >>> 24) & 255) > alphaThreshold) {
                        return Integer.valueOf(i + 1);
                    }
                }
                i--;
                mask = bitmap;
            }
        }
        return null;
    }

    @Nullable
    public final Bitmap f(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return s1n.a.c(item);
    }

    @Nullable
    public final Integer g(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!com.heytap.health.watchface.business.creation.category.template.engine.apply.b.r(com.heytap.health.watchface.business.creation.category.template.engine.apply.b.a, item, false, 2, null)) {
            return null;
        }
        Bitmap bitmapM = g3n.a.m(item);
        if (bitmapM == null) {
            hnp.g("FrameSplitDepthOffFg", "shadeSplit portrait crop skipped: videoFgMask missing widgetId=" + item.getWidgetId());
            return null;
        }
        Integer numD = d(bitmapM, 128);
        if (numD == null || numD.intValue() <= 0) {
            hnp.g("FrameSplitDepthOffFg", "shadeSplit portrait crop unresolved widgetId=" + item.getWidgetId());
            return null;
        }
        hnp.d("FrameSplitDepthOffFg", "shadeSplit portraitCropH=" + numD + " from videoFgMask mask=" + bitmapM.getWidth() + "x" + bitmapM.getHeight() + " widgetId=" + item.getWidgetId());
        return numD;
    }

    public final FgStripWriteResult h(Bitmap bitmap, File targetFile, Integer stripWidth, Integer stripHeight) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        try {
            in1.K(bitmap, targetFile.getAbsolutePath());
            hnp.d("FrameSplitDepthOffFg", "saveStripBitmap path=" + targetFile.getAbsolutePath() + " size=" + width + "x" + height);
            return new FgStripWriteResult(targetFile, width, height, Integer.valueOf(stripHeight != null ? stripHeight.intValue() : height));
        } finally {
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
    }

    public final Bitmap i(Bitmap mask) {
        if (mask.isRecycled() || mask.getWidth() <= 0 || mask.getHeight() <= 0) {
            return null;
        }
        return mask.getConfig() == Bitmap.Config.HARDWARE ? mask.copy(Bitmap.Config.ARGB_8888, false) : mask;
    }

    @NotNull
    public final List<String> j(@NotNull TemplateImageItem item, @NotNull File packRootFile, @NotNull String slotRel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(packRootFile, "packRootFile");
        Intrinsics.checkNotNullParameter(slotRel, "slotRel");
        String path = FilesKt.relativeTo(m(item, new File(packRootFile, slotRel + "/portrait")).getFile(), packRootFile).getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return CollectionsKt.listOf(StringsKt.replace$default(path, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null));
    }

    @NotNull
    public final FgStripWriteResult k(@NotNull TemplateImageItem item, @NotNull File portraitDir) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(portraitDir, "portraitDir");
        portraitDir.mkdirs();
        File file = new File(portraitDir, "frame_000000.png");
        Bitmap bitmapF = f(item);
        Bitmap bitmapB = b(bitmapF, "staticDepthOff");
        return h(bitmapB, file, bitmapF != null ? Integer.valueOf(bitmapF.getWidth()) : null, Integer.valueOf(bitmapB.getHeight()));
    }

    @NotNull
    public final FgStripWriteResult l(@NotNull Bitmap portraitBitmap, @NotNull TemplateImageItem item, @NotNull File portraitDir) {
        Bitmap bitmapA;
        boolean z;
        Intrinsics.checkNotNullParameter(portraitBitmap, "portraitBitmap");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(portraitDir, "portraitDir");
        portraitDir.mkdirs();
        File file = new File(portraitDir, "frame_000000.png");
        if (!TemplateMultiStandaloneExport.a.n()) {
            Bitmap bitmapF = f(item);
            Integer numD = bitmapF != null ? a.d(bitmapF, 128) : null;
            if (numD == null || numD.intValue() <= 0) {
                hnp.g("FrameSplitDepthOffFg", "staticDepthOn strip height unresolved, fallback 1x1");
                bitmapA = a(1, 1);
            } else {
                bitmapA = c(portraitBitmap, numD.intValue());
            }
            z = bitmapA != portraitBitmap;
            try {
                return h(bitmapA, file, Integer.valueOf(portraitBitmap.getWidth()), numD);
            } finally {
                if (z && !bitmapA.isRecycled()) {
                    bitmapA.recycle();
                }
            }
        }
        Bitmap bitmapC = c(portraitBitmap, RangesKt.coerceAtLeast(portraitBitmap.getHeight(), 1));
        z = bitmapC != portraitBitmap;
        hnp.d("FrameSplitDepthOffFg", "staticDepthOn skip portrait crop size=" + portraitBitmap.getWidth() + "x" + portraitBitmap.getHeight() + " widgetId=" + item.getWidgetId());
        try {
            return h(bitmapC, file, Integer.valueOf(portraitBitmap.getWidth()), Integer.valueOf(portraitBitmap.getHeight()));
        } finally {
            if (z && !bitmapC.isRecycled()) {
                bitmapC.recycle();
            }
        }
    }

    public final FgStripWriteResult m(TemplateImageItem item, File portraitDir) {
        portraitDir.mkdirs();
        File file = new File(portraitDir, "frame_000000.png");
        Bitmap bitmapM = g3n.a.m(item);
        Bitmap bitmapB = b(bitmapM, "videoDepthOff");
        return h(bitmapB, file, bitmapM != null ? Integer.valueOf(bitmapM.getWidth()) : null, Integer.valueOf(bitmapB.getHeight()));
    }
}
