package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ+\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/h1n;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "screenW", "screenH", "", "preferOrigin", "Landroid/graphics/Bitmap;", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIZ)Landroid/graphics/Bitmap;", DataCollection.CONTENT, "d", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "", "path", "c", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateSlotBottomLayerResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateSlotBottomLayerResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotBottomLayerResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
/* loaded from: classes2.dex */
public final class h1n {

    @NotNull
    public static final h1n a = new h1n();

    public final Bitmap c(String path) {
        if (path == null || StringsKt.isBlank(path)) {
            return null;
        }
        if (m3n.a.a(path)) {
            String name = new File(path).getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.startsWith$default(name, "save_fg_", false, 2, (Object) null)) {
                return null;
            }
        }
        if (StringsKt.startsWith$default(path, "file://", false, 2, (Object) null) && (path = Uri.parse(path).getPath()) == null) {
            path = "";
        }
        File file = new File(path);
        if (file.exists()) {
            return BitmapFactory.decodeFile(file.getAbsolutePath());
        }
        return null;
    }

    public final Bitmap d(Bitmap content, int screenW, int screenH) {
        if (content == null || content.isRecycled()) {
            return null;
        }
        return (content.getWidth() == screenW && content.getHeight() == screenH) ? content : com.heytap.health.watchface.business.creation.category.template.preview.a.a.d(content, screenW, screenH);
    }

    public final Bitmap e(TemplateImageItem item, int screenW, int screenH, boolean preferOrigin) {
        Bitmap origin;
        if (preferOrigin && (origin = item.getOrigin()) != null) {
            if (origin.isRecycled()) {
                origin = null;
            }
            if (origin != null) {
                return origin;
            }
        }
        Bitmap bitmapC = c(stm.a.j(item));
        if (bitmapC != null) {
            return bitmapC;
        }
        Bitmap bitmapC2 = c(m3n.a.j(item));
        if (bitmapC2 != null) {
            return bitmapC2;
        }
        Bitmap origin2 = item.getOrigin();
        if (origin2 != null) {
            Bitmap bitmap = origin2.isRecycled() ? null : origin2;
            if (bitmap != null) {
                return bitmap;
            }
        }
        return com.heytap.health.watchface.business.creation.category.template.preview.g.m(com.heytap.health.watchface.business.creation.category.template.preview.g.a, item, false, screenW, screenH, false, 16, null);
    }
}
