package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/o63;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/widget/ImageView;", "view", "Landroid/graphics/Bitmap;", "bitmap", "", "filePath", "cacheKey", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Landroid/widget/ImageView;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class o63 {

    @NotNull
    public static final o63 a = new o63();

    public final void a(@NotNull Context context, @NotNull ImageView view, @Nullable Bitmap bitmap, @Nullable String filePath, @NotNull String cacheKey) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        pm5 pm5Var = pm5.a;
        if (view.getTag(pm5Var.a()) != null) {
            return;
        }
        Uri uriFromFile = null;
        if (filePath != null && !StringsKt.isBlank(filePath)) {
            File file = new File(filePath);
            if (file.exists()) {
                uriFromFile = Uri.fromFile(file);
            }
        } else if (bitmap != null && !bitmap.isRecycled()) {
            File file2 = new File(context.getCacheDir(), "pack_ov_export_" + cacheKey + ".png");
            in1.K(bitmap, file2.getAbsolutePath());
            uriFromFile = Uri.fromFile(file2);
        }
        if (uriFromFile != null) {
            view.setTag(pm5Var.a(), uriFromFile);
            return;
        }
        hnp.g("ChromeOverlaySupport", "ensureExportImageUri skip cacheKey=" + cacheKey);
    }
}
