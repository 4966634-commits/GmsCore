package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/iom;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/fpm;", "paths", "Landroid/graphics/Bitmap;", OutlinedTextFieldKt.BorderId, "", "deviceW", "deviceH", "", "dofEnabled", "shadeOnlyBackground", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/fpm;Landroid/graphics/Bitmap;IIZZ)Lcom/oplus/aiunit/vision/fpm;", "", "path", "targetW", "targetH", "c", "(Ljava/lang/String;Landroid/graphics/Bitmap;II)Z", "d", "(Lcom/oplus/aiunit/vision/fpm;ZZ)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateBorderExportHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateBorderExportHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateBorderExportHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,121:1\n295#2,2:122\n13472#3,2:124\n*S KotlinDebug\n*F\n+ 1 TemplateBorderExportHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateBorderExportHelper\n*L\n62#1:122,2\n113#1:124,2\n*E\n"})
/* loaded from: classes2.dex */
public final class iom {

    @NotNull
    public static final iom a = new iom();

    public static /* synthetic */ TemplateDepthExportPaths b(iom iomVar, TemplateDepthExportPaths templateDepthExportPaths, Bitmap bitmap, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 32) != 0) {
            z2 = false;
        }
        return iomVar.a(templateDepthExportPaths, bitmap, i, i2, z, z2);
    }

    @NotNull
    public final TemplateDepthExportPaths a(@NotNull TemplateDepthExportPaths paths, @Nullable Bitmap border, int deviceW, int deviceH, boolean dofEnabled, boolean shadeOnlyBackground) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        if (border == null || border.isRecycled() || deviceW <= 0 || deviceH <= 0) {
            hnp.a("TemplateBorderExportHelper", "mergeBorderIntoExportPaths skip border=null device=" + deviceW + "x" + deviceH);
            return paths;
        }
        String strD = d(paths, dofEnabled, shadeOnlyBackground);
        if (strD == null) {
            hnp.g("TemplateBorderExportHelper", "mergeBorderIntoExportPaths skip noTargetPath dof=" + dofEnabled);
            return paths;
        }
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(strD);
        int iCoerceAtLeast = bitmapDecodeFile != null ? RangesKt.coerceAtLeast(bitmapDecodeFile.getWidth(), 1) : deviceW;
        int iCoerceAtLeast2 = bitmapDecodeFile != null ? RangesKt.coerceAtLeast(bitmapDecodeFile.getHeight(), 1) : deviceH;
        if (bitmapDecodeFile != null) {
            bitmapDecodeFile.recycle();
        }
        hnp.d("TemplateBorderExportHelper", "mergeBorderIntoExportPaths target=" + strD + " mergeSize=" + iCoerceAtLeast + "x" + iCoerceAtLeast2 + " device=" + deviceW + "x" + deviceH + " merged=" + c(strD, border, iCoerceAtLeast, iCoerceAtLeast2) + " dof=" + dofEnabled);
        return paths;
    }

    public final boolean c(@NotNull String path, @NotNull Bitmap border, int targetW, int targetH) {
        Bitmap bitmapDecodeFile;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(border, "border");
        if (border.isRecycled() || targetW <= 0 || targetH <= 0) {
            return false;
        }
        File file = new File(path);
        if (!file.exists() || (bitmapDecodeFile = BitmapFactory.decodeFile(path)) == null) {
            return false;
        }
        com.heytap.health.watchface.business.creation.category.template.preview.a aVar = com.heytap.health.watchface.business.creation.category.template.preview.a.a;
        Bitmap bitmapA = aVar.a(border, targetW, targetH);
        if (bitmapA == null) {
            bitmapDecodeFile.recycle();
            return false;
        }
        Bitmap bitmapG = aVar.g(bitmapDecodeFile, bitmapA, targetW, targetH);
        if (bitmapG == null) {
            bitmapDecodeFile.recycle();
            if (bitmapA != border) {
                bitmapA.recycle();
            }
            return false;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmapG.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                bitmapDecodeFile.recycle();
                if (bitmapG != bitmapA) {
                    bitmapG.recycle();
                }
                if (bitmapA != border) {
                    bitmapA.recycle();
                }
                return true;
            } finally {
            }
        } catch (Throwable th) {
            bitmapDecodeFile.recycle();
            if (bitmapG != bitmapA) {
                bitmapG.recycle();
            }
            if (bitmapA != border) {
                bitmapA.recycle();
            }
            throw th;
        }
    }

    public final String d(TemplateDepthExportPaths paths, boolean dofEnabled, boolean shadeOnlyBackground) {
        Object next;
        List listListOf = (!shadeOnlyBackground && dofEnabled) ? CollectionsKt.listOf((Object[]) new String[]{paths.getBgPath(), paths.getFgPath()}) : CollectionsKt.listOf((Object[]) new String[]{paths.getFgPath(), paths.getBgPath()});
        Iterator it = listListOf.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str = (String) next;
            if (str != null && !StringsKt.isBlank(str) && new File(str).exists()) {
                break;
            }
        }
        return (String) next;
    }
}
