package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/jom;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/oplus/aiunit/vision/itm;", "selectedFrame", "Landroid/graphics/Bitmap;", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/itm;)Landroid/graphics/Bitmap;", OutlinedTextFieldKt.BorderId, "", "screenW", "screenH", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", DataCollection.CONTENT, "w", CmcdData.STREAMING_FORMAT_HLS, "b", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateBorderPreviewHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateBorderPreviewHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateBorderPreviewHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1#2:36\n*E\n"})
/* loaded from: classes2.dex */
public final class jom {

    @NotNull
    public static final jom a = new jom();

    @Nullable
    public final Bitmap a(@Nullable Bitmap border, int screenW, int screenH) {
        return com.heytap.health.watchface.business.creation.category.template.preview.a.a.a(border, screenW, screenH);
    }

    @Nullable
    public final Bitmap b(@Nullable Bitmap content, @Nullable Bitmap border, int w, int h) {
        Bitmap bitmapH;
        Bitmap bitmapA = a(border, w, h);
        return (bitmapA == null || (bitmapH = com.heytap.health.watchface.business.creation.category.template.preview.a.a.h(content, bitmapA, w, h)) == null) ? content : bitmapH;
    }

    @Nullable
    public final Bitmap c(@NotNull TemplateImageItem item, @Nullable TemplateFrameItem selectedFrame) {
        Bitmap bitmapG;
        Intrinsics.checkNotNullParameter(item, "item");
        Bitmap border = item.getBorder();
        if (border == null || border.isRecycled()) {
            border = null;
        }
        if (border != null) {
            return border;
        }
        if (selectedFrame == null || (bitmapG = selectedFrame.g()) == null || bitmapG.isRecycled()) {
            return null;
        }
        return bitmapG;
    }
}
