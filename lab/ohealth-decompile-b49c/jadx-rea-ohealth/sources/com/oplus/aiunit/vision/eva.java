package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewComposer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/eva;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Landroid/graphics/Bitmap;", "landing", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class eva {

    @NotNull
    public static final eva a = new eva();

    @Nullable
    public final Bitmap a(@NotNull TemplateImageItem item, @Nullable Bitmap landing, int width, int height) {
        Bitmap bitmapL;
        Intrinsics.checkNotNullParameter(item, "item");
        i1n i1nVar = i1n.a;
        if (!i1nVar.c(i1nVar.k(item)) || (bitmapL = com.heytap.health.watchface.business.creation.category.template.preview.a.a.l(item, width, height)) == null) {
            return landing;
        }
        if (landing == null || landing.isRecycled()) {
            hnp.d("LinkageFrameSplitBgMask", "mergeBgMaskIntoLandingLayer slot=" + item.getWidgetId() + " landing=empty useBgMaskOnly");
            return bitmapL;
        }
        Bitmap bitmapL2 = TemplatePreviewComposer.a.l(bitmapL, landing, width, height);
        if (bitmapL2 == null) {
            if (!bitmapL.isRecycled()) {
                bitmapL.recycle();
            }
            hnp.g("LinkageFrameSplitBgMask", "mergeBgMaskIntoLandingLayer merge failed slot=" + item.getWidgetId());
            return landing;
        }
        if (bitmapL2 != bitmapL && !bitmapL.isRecycled()) {
            bitmapL.recycle();
        }
        hnp.d("LinkageFrameSplitBgMask", "mergeBgMaskIntoLandingLayer slot=" + item.getWidgetId() + " landing=" + landing.getWidth() + "x" + landing.getHeight() + " merged=" + bitmapL2.getWidth() + "x" + bitmapL2.getHeight());
        return bitmapL2;
    }
}
