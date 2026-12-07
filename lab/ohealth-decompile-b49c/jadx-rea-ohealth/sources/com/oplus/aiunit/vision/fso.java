package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import com.oplus.materialsdk.uxcolor.color.MaterialStyle;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ1\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/fso;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "bitmap", "", "e", "(Landroid/content/Context;Landroid/graphics/Bitmap;)Ljava/lang/Integer;", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "isDark", "useIconColorBackground", "f", "(Landroid/content/Context;Landroid/graphics/Bitmap;ZZ)Ljava/lang/Integer;", "", StravaActivity.ERROR, "b", "(Ljava/lang/Throwable;)Z", "d", "(Landroid/graphics/Bitmap;ZZ)Ljava/lang/Integer;", "Z", "uxColorInitFailed", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWallpaperMonotoneCardBgResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WallpaperMonotoneCardBgResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/WallpaperMonotoneCardBgResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,118:1\n1#2:119\n*E\n"})
/* loaded from: classes2.dex */
public final class fso {

    /* renamed from: b, reason: from kotlin metadata */
    public static volatile boolean uxColorInitFailed;

    @NotNull
    public static final fso a = new fso();
    public static final int c = 8;

    @Nullable
    public final Integer a(@NotNull Context context, @NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return f(context, bitmap, false, true);
    }

    public final boolean b(Throwable error) {
        while (error != null) {
            if ((error instanceof ExceptionInInitializerError) || (error instanceof NoClassDefFoundError) || (error instanceof ClassNotFoundException)) {
                return true;
            }
            error = error.getCause();
        }
        return false;
    }

    @Nullable
    public final Integer c(@NotNull Context context, @NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return f(context, bitmap, true, false);
    }

    public final Integer d(Bitmap bitmap, boolean isDark, boolean useIconColorBackground) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(eso.a.a(bitmap, isDark, useIconColorBackground));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("WallpaperMonotoneCard", "WallpaperMaterialColor failed: " + thM4892exceptionOrNullimpl.getMessage());
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        Integer num = (Integer) objM4889constructorimpl;
        hnp.d("WallpaperMonotoneCard", "resolveMaterialArgb uxColor init failed, material isDark=" + isDark + " bg=" + useIconColorBackground + " argb=" + (num != null ? Integer.toHexString(num.intValue()) : null));
        return num;
    }

    @Nullable
    public final Integer e(@NotNull Context context, @NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return f(context, bitmap, true, true);
    }

    public final Integer f(Context context, Bitmap bitmap, boolean isDark, boolean useIconColorBackground) {
        Object objM4889constructorimpl;
        if (bitmap.isRecycled()) {
            return null;
        }
        if (uxColorInitFailed) {
            return d(bitmap, isDark, useIconColorBackground);
        }
        Context applicationContext = context.getApplicationContext();
        try {
            Result.Companion companion = Result.INSTANCE;
            ColorMasterData colorMasterDataB = kao.b(applicationContext, bitmap, Boolean.valueOf(isDark), MaterialStyle.CONTENT);
            hnp.a("WallpaperMonotoneCard", "resolveMaterialArgb isDark=" + isDark + " bg=" + useIconColorBackground + ": " + colorMasterDataB);
            objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf(useIconColorBackground ? colorMasterDataB.getIconColorBackground() : colorMasterDataB.getIconColorPrimary()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("WallpaperMonotoneCard", "resolveMaterialArgb failed: " + thM4892exceptionOrNullimpl.getMessage());
            fso fsoVar = a;
            if (!fsoVar.b(thM4892exceptionOrNullimpl)) {
                return null;
            }
            uxColorInitFailed = true;
            objM4889constructorimpl = fsoVar.d(bitmap, isDark, useIconColorBackground);
        }
        return (Integer) objM4889constructorimpl;
    }
}
