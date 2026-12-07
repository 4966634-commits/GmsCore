package com.oplus.aiuint.open.wallpaper;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiuint.open.wallpaper.plugin.WallPaperMattingEntry;
import com.oplus.aiuint.open.wallpaper.plugin.WallPaperMattingResult;
import com.oplus.aiuint.open.wallpaper.plugin.WallpaperMattingConstant;
import com.oplus.aiuint.open.wallpaper.plugin.WallpaperMattingInputSlot;
import com.oplus.aiuint.open.wallpaper.plugin.WallpaperMattingOutputSlot;
import com.oplus.aiunit.core.base.FrameDetector;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes11.dex */
public final class WallpaperMattingDetector extends FrameDetector<WallpaperMattingInputSlot, WallpaperMattingOutputSlot> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WallpaperMattingDetector(@NotNull Context context) {
        super(context, WallpaperMattingConstant.DETECT_NAME);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ WallPaperMattingResult matting$default(WallpaperMattingDetector wallpaperMattingDetector, boolean z, Bitmap bitmap, float f, int[] iArr, boolean z2, int i, Object obj) {
        if ((i & 16) != 0) {
            z2 = false;
        }
        return wallpaperMattingDetector.matting(z, bitmap, f, iArr, z2);
    }

    @Override // com.oplus.aiunit.vision.m1
    public /* bridge */ /* synthetic */ int getProtocol() {
        return super.getProtocol();
    }

    @NotNull
    public final String init() {
        WallpaperMattingInputSlot wallpaperMattingInputSlotCreateInputSlot = createInputSlot();
        WallpaperMattingOutputSlot wallpaperMattingOutputSlotCreateOutputSlot = createOutputSlot();
        wallpaperMattingInputSlotCreateInputSlot.init();
        process(wallpaperMattingInputSlotCreateInputSlot, wallpaperMattingOutputSlotCreateOutputSlot);
        return wallpaperMattingOutputSlotCreateOutputSlot.getVersionName();
    }

    @Nullable
    public final WallPaperMattingResult matting(boolean z, @NotNull Bitmap bitmap, float f, @NotNull int[] labelArray, boolean z2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(labelArray, "labelArray");
        WallpaperMattingInputSlot wallpaperMattingInputSlotCreateInputSlot = createInputSlot();
        WallpaperMattingOutputSlot wallpaperMattingOutputSlotCreateOutputSlot = createOutputSlot();
        wallpaperMattingInputSlotCreateInputSlot.matting(bitmap, new WallPaperMattingEntry(z, f, labelArray, z2));
        process(wallpaperMattingInputSlotCreateInputSlot, wallpaperMattingOutputSlotCreateOutputSlot);
        return wallpaperMattingOutputSlotCreateOutputSlot.getMattingResult();
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public WallpaperMattingInputSlot createInputSlot() {
        return new WallpaperMattingInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public WallpaperMattingOutputSlot createOutputSlot() {
        return new WallpaperMattingOutputSlot(this);
    }
}
