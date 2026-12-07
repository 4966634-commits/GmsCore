package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/kob;", "", "<init>", "()V", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "items", "current", "", "u", "v", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;FF)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;FF)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaEditSlotTap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaEditSlotTap.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/util/MediaEditSlotTap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n295#2,2:44\n1#3:46\n*S KotlinDebug\n*F\n+ 1 MediaEditSlotTap.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/util/MediaEditSlotTap\n*L\n21#1:44,2\n*E\n"})
/* loaded from: classes2.dex */
public final class kob {

    @NotNull
    public static final kob a = new kob();

    @Nullable
    public final TemplateImageItem a(@NotNull List<TemplateImageItem> items, @NotNull TemplateImageItem current, float u, float v) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(current, "current");
        Object obj = null;
        if (items.size() <= 1 || b(current, u, v)) {
            return null;
        }
        Iterator<T> it = items.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            TemplateImageItem templateImageItem = (TemplateImageItem) next;
            if (!Intrinsics.areEqual(templateImageItem.getWidgetId(), current.getWidgetId()) && a.b(templateImageItem, u, v)) {
                obj = next;
                break;
            }
        }
        return (TemplateImageItem) obj;
    }

    public final boolean b(@NotNull TemplateImageItem item, float u, float v) {
        String bgMaskPath;
        Intrinsics.checkNotNullParameter(item, "item");
        Bitmap bgMask = item.getBgMask();
        Bitmap bitmapDecodeFile = null;
        if (bgMask == null || bgMask.isRecycled() || bgMask.getWidth() <= 0 || bgMask.getHeight() <= 0) {
            bgMask = null;
        }
        if (bgMask == null && (bgMaskPath = item.getBgMaskPath()) != null) {
            if (StringsKt.isBlank(bgMaskPath)) {
                bgMaskPath = null;
            }
            if (bgMaskPath != null) {
                bitmapDecodeFile = BitmapFactory.decodeFile(bgMaskPath);
            }
        }
        if (bgMask == null) {
            if (bitmapDecodeFile == null) {
                return false;
            }
            bgMask = bitmapDecodeFile;
        }
        try {
            if (bgMask.getWidth() > 0 && bgMask.getHeight() > 0) {
                return Color.alpha(bgMask.getPixel(RangesKt.coerceIn((int) (u * ((float) (bgMask.getWidth() - 1))), 0, bgMask.getWidth() - 1), RangesKt.coerceIn((int) (v * ((float) (bgMask.getHeight() - 1))), 0, bgMask.getHeight() - 1))) > 16;
            }
            if (bitmapDecodeFile != null && !bitmapDecodeFile.isRecycled()) {
                bitmapDecodeFile.recycle();
            }
            return false;
        } finally {
            if (bitmapDecodeFile != null && !bitmapDecodeFile.isRecycled()) {
                bitmapDecodeFile.recycle();
            }
        }
    }
}
