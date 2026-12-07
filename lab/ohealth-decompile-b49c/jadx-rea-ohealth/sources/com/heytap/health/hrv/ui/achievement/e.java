package com.heytap.health.hrv.ui.achievement;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/hrv/ui/achievement/e;", "", "Lcom/heytap/health/hrv/ui/achievement/e$a;", "listener", "", "getScreenShot", "(Lcom/heytap/health/hrv/ui/achievement/e$a;)V", "Landroid/view/View;", "view", "Landroid/graphics/Bitmap;", "e0", "(Landroid/view/View;)Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIScreenShot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IScreenShot.kt\ncom/heytap/health/hrv/ui/achievement/IScreenShot\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,24:1\n84#2,6:25\n*S KotlinDebug\n*F\n+ 1 IScreenShot.kt\ncom/heytap/health/hrv/ui/achievement/IScreenShot\n*L\n19#1:25,6\n*E\n"})
/* loaded from: classes10.dex */
public interface e {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/hrv/ui/achievement/e$a;", "", "Landroid/graphics/Bitmap;", "bitmap", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;)V", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(@NotNull Bitmap bitmap);
    }

    @NotNull
    default Bitmap e0(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    void getScreenShot(@NotNull a listener);
}
