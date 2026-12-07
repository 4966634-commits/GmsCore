package com.oplus.aiuint.open.wallpaper.plugin;

import android.graphics.Bitmap;
import com.google.gson.Gson;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.o1;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes11.dex */
public final class WallpaperMattingOutputSlot extends j78 {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String TAG = "WallpaperMattingOutputSlot";

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public WallpaperMattingOutputSlot(@Nullable l1 l1Var) {
        super(l1Var);
    }

    private final Bitmap getBitmapResult() {
        Object objM4889constructorimpl;
        Bitmap bitmap;
        try {
            Result.Companion companion = Result.INSTANCE;
            IBitmap iBitmap = (IBitmap) getFramePackage().getParamPackage().getParamCallback(WallpaperMattingConstant.RESULT_MATTING_BITMAP_TAG);
            if (iBitmap == null || (bitmap = iBitmap.getBitmap()) == null) {
                bitmap = null;
            } else {
                Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
                o1.a(TAG, "[getBitmapResult] AI SDK, get bitmap success: [" + bitmap.getWidth() + Consistents.CONTACT_DOS + bitmap.getHeight() + "]");
            }
            objM4889constructorimpl = Result.m4889constructorimpl(bitmap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            o1.c(TAG, "[getBitmapResult] AI SDK, get bitmap error: " + thM4892exceptionOrNullimpl.getMessage());
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    @Nullable
    public final WallPaperMattingResult getMattingResult() {
        Object objM4889constructorimpl;
        String jsonResult = getJsonResult();
        if (jsonResult == null || jsonResult.length() == 0) {
            return null;
        }
        o1.a(TAG, "[getMattingResult] jsonResult: " + jsonResult);
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objFromJson = new Gson().fromJson(jsonResult, (Class<Object>) WallPaperMattingResult.class);
            ((WallPaperMattingResult) objFromJson).setResultBitmap(getBitmapResult());
            objM4889constructorimpl = Result.m4889constructorimpl((WallPaperMattingResult) objFromJson);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            o1.c(TAG, "[getMattingResult] : jsonResult: " + getJsonResult() + " error: " + thM4892exceptionOrNullimpl.getMessage());
        }
        return (WallPaperMattingResult) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    @NotNull
    public final String getVersionName() {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(getFramePackage().getParamStr("custom::face_feature_plugin_version_code"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        String str = (String) objM4889constructorimpl;
        return str == null ? "1000" : str;
    }
}
