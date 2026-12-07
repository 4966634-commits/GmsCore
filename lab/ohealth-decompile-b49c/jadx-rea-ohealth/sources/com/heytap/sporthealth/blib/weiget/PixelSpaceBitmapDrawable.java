package com.heytap.sporthealth.blib.weiget;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/PixelSpaceBitmapDrawable;", "Landroid/graphics/drawable/BitmapDrawable;", "Landroid/content/res/Resources;", "res", "Landroid/graphics/Bitmap;", "source", "<init>", "(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V", "", "getIntrinsicWidth", "()I", "getIntrinsicHeight", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PixelSpaceBitmapDrawable extends BitmapDrawable {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Bitmap source;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelSpaceBitmapDrawable(@NotNull Resources res, @NotNull Bitmap source) {
        super(res, source);
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.source.getHeight();
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.source.getWidth();
    }
}
