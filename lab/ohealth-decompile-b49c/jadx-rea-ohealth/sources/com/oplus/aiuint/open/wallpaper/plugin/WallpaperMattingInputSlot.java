package com.oplus.aiuint.open.wallpaper.plugin;

import android.graphics.Bitmap;
import android.util.Log;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.ym1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public final class WallpaperMattingInputSlot extends ym1 {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String TAG = "WallpaperMattingInputSlot";

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WallpaperMattingInputSlot(@NotNull l1 aiContext) {
        super(aiContext);
        Intrinsics.checkNotNullParameter(aiContext, "aiContext");
    }

    private final void putActionEvent(String str) {
        putParam(WallpaperMattingConstant.PARAM_ACTION_NAME, str);
    }

    private final void putParam(String str, String str2) {
        Log.d(TAG, "[putParam] AI SDK, paramName: " + str + " param: " + str2);
        setCustomParam(str, str2);
    }

    public final void init() {
        putActionEvent(WallpaperMattingConstant.ACTION_INIT);
    }

    public final void matting(@NotNull Bitmap bitmap, @NotNull WallPaperMattingEntry entry) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(entry, "entry");
        putActionEvent(WallpaperMattingConstant.ACTION_MATTING);
        setValue(bitmap, false);
        String json = new Gson().toJson(entry);
        o1.a(TAG, "[matting] AI SDK, jsonSource.length: " + json.length());
        setJsonSource(json);
    }
}
