package com.heytap.sporthealth.blib.weiget;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroid/content/res/Resources;", "res", "Landroid/graphics/drawable/Drawable;", ResourcesUtil.ResourceType.DRAWABLE, "b", "(Landroid/content/res/Resources;Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "Landroid/graphics/Bitmap;", "bitmap", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)Landroid/graphics/drawable/Drawable;", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPixelSpaceBitmapDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PixelSpaceBitmapDrawable.kt\ncom/heytap/sporthealth/blib/weiget/PixelSpaceBitmapDrawableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,33:1\n1#2:34\n*E\n"})
/* loaded from: classes10.dex */
public final class PixelSpaceBitmapDrawableKt {
    @Nullable
    public static final Drawable a(@NotNull Resources res, @Nullable Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(res, "res");
        if (bitmap != null) {
            return new PixelSpaceBitmapDrawable(res, bitmap);
        }
        return null;
    }

    @Nullable
    public static final Drawable b(@NotNull Resources res, @Nullable Drawable drawable) {
        Intrinsics.checkNotNullParameter(res, "res");
        if (drawable == null) {
            return null;
        }
        if ((drawable instanceof PixelSpaceBitmapDrawable) || !(drawable instanceof BitmapDrawable)) {
            return drawable;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        Bitmap bitmap = bitmapDrawable.getBitmap();
        return bitmap != null ? new PixelSpaceBitmapDrawable(res, bitmap) : bitmapDrawable;
    }
}
