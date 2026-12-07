package com.oplus.aiuint.open.wallpaper;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiuint.open.wallpaper.plugin.WallPaperMattingResult;
import com.oplus.aiuint.open.wallpaper.plugin.WallpaperMattingInputSlot;
import com.oplus.aiuint.open.wallpaper.plugin.WallpaperMattingOutputSlot;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.o1;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes11.dex */
public final class WallPaperMattingClient extends k1<WallpaperMattingInputSlot, WallpaperMattingOutputSlot> {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String TAG = "WallPaperMattingClient";

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WallPaperMattingClient(@NotNull Context context) {
        super(context, new WallpaperMattingDetector(context), TAG);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ WallPaperMattingResult matting$default(WallPaperMattingClient wallPaperMattingClient, boolean z, Bitmap bitmap, float f, int[] iArr, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            f = 0.0f;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            iArr = new int[0];
        }
        return wallPaperMattingClient.matting(z, bitmap, f2, iArr, (i & 16) != 0 ? false : z2);
    }

    @JvmOverloads
    @NotNull
    public final String init() {
        String str = (String) runAction(new k1.a<String>() { // from class: com.oplus.aiuint.open.wallpaper.WallPaperMattingClient.init.1
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public String failure(@NotNull ErrorCode errorCode, @NotNull String str2) {
                return (String) k1.a.C0535a.a(this, errorCode, str2);
            }

            @Override // com.oplus.aiunit.vision.k1.a
            @NotNull
            public String run() {
                FrameDetector detector = WallPaperMattingClient.this.getDetector();
                Intrinsics.checkNotNull(detector, "null cannot be cast to non-null type com.oplus.aiuint.open.wallpaper.WallpaperMattingDetector");
                return ((WallpaperMattingDetector) detector).init();
            }
        });
        return str == null ? "1000" : str;
    }

    @JvmOverloads
    @NotNull
    public final WallPaperMattingResult matting(boolean z, @NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return matting$default(this, z, bitmap, 0.0f, null, false, 28, null);
    }

    @JvmOverloads
    @NotNull
    public final WallPaperMattingResult matting(boolean z, @NotNull Bitmap bitmap, float f) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return matting$default(this, z, bitmap, f, null, false, 24, null);
    }

    @JvmOverloads
    @NotNull
    public final WallPaperMattingResult matting(boolean z, @NotNull Bitmap bitmap, float f, @NotNull int[] labelArray) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(labelArray, "labelArray");
        return matting$default(this, z, bitmap, f, labelArray, false, 16, null);
    }

    @JvmOverloads
    @NotNull
    public final WallPaperMattingResult matting(final boolean z, @NotNull final Bitmap bitmap, final float f, @NotNull final int[] labelArray, final boolean z2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(labelArray, "labelArray");
        o1.a(getTAG(), "[matting] AI SDK, labelList: " + ArraysKt.joinToString$default(labelArray, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        WallPaperMattingResult wallPaperMattingResult = (WallPaperMattingResult) runAction(new k1.a<WallPaperMattingResult>() { // from class: com.oplus.aiuint.open.wallpaper.WallPaperMattingClient.matting.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public WallPaperMattingResult failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (WallPaperMattingResult) k1.a.C0535a.a(this, errorCode, str);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public WallPaperMattingResult run() {
                FrameDetector detector = WallPaperMattingClient.this.getDetector();
                Intrinsics.checkNotNull(detector, "null cannot be cast to non-null type com.oplus.aiuint.open.wallpaper.WallpaperMattingDetector");
                return ((WallpaperMattingDetector) detector).matting(z, bitmap, f, labelArray, z2);
            }
        });
        return wallPaperMattingResult == null ? new WallPaperMattingResult(false, null, null, 0, null, 0.0f, -1, "未知错误", 0, 319, null) : wallPaperMattingResult;
    }
}
