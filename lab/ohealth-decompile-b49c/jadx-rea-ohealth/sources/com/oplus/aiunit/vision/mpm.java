package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageElement;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\f\u001a\u00020\b*\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroid/graphics/Bitmap;", TtmlNode.ATTR_TTS_ORIGIN, "strokeBitmap", "", "userDof", "cutout", "strokeEnabled", "dofBitmap", "Lcom/oplus/aiunit/vision/p6l;", "b", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZZZLandroid/graphics/Bitmap;)Lcom/oplus/aiunit/vision/p6l;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;)Lcom/oplus/aiunit/vision/p6l;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateDepthPreviewSessionImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateDepthPreviewSessionImpl.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateDepthPreviewSessionImplKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,886:1\n1#2:887\n*E\n"})
/* loaded from: classes2.dex */
public final class mpm {
    public static final StaticPreviewBindLayers b(Bitmap bitmap, Bitmap bitmap2, boolean z, boolean z2, boolean z3, Bitmap bitmap3) {
        if (!z3) {
            if ((!z && !z2) || bitmap3 == null) {
                bitmap3 = bitmap;
            }
            return new StaticPreviewBindLayers(bitmap, bitmap3, z, ImageElement.CONTENT_TYPE_NORMAL);
        }
        if (z) {
            if (bitmap2 == null) {
                bitmap2 = bitmap;
            }
            return new StaticPreviewBindLayers(bitmap, bitmap2, true, "stroke_fg");
        }
        Bitmap bitmapB = z1n.a.b(bitmap, bitmap2);
        if (bitmapB == null) {
            bitmapB = bitmap;
        }
        if (z2) {
            if (bitmap2 != null) {
                bitmap = bitmap2;
            } else if (bitmap3 != null) {
                bitmap = bitmap3;
            }
        }
        return new StaticPreviewBindLayers(bitmapB, bitmap, false, "stroke_flat_bg");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final StaticPreviewBindLayers c(TemplateImageItem templateImageItem, Bitmap bitmap) {
        Bitmap bitmap2;
        if (templateImageItem.getStrokeParams().getEnabled()) {
            Bitmap borderDofBitmap = templateImageItem.getBorderDofBitmap();
            if (borderDofBitmap == null) {
                borderDofBitmap = templateImageItem.getDofBitmap();
                if (borderDofBitmap != null && !borderDofBitmap.isRecycled()) {
                    bitmap2 = borderDofBitmap;
                }
            } else {
                if (borderDofBitmap.isRecycled()) {
                    borderDofBitmap = null;
                }
                if (borderDofBitmap == null) {
                }
                bitmap2 = borderDofBitmap;
            }
        } else {
            bitmap2 = null;
        }
        return b(bitmap, bitmap2, templateImageItem.getDofEnabled(), templateImageItem.getCutoutEnabled(), templateImageItem.getStrokeParams().getEnabled(), templateImageItem.getDofBitmap());
    }
}
