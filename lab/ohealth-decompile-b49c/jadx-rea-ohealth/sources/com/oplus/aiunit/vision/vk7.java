package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/vk7;", "", "<init>", "()V", "", "name", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Z", "Ljava/io/File;", "source", "dest", "c", "(Ljava/io/File;Ljava/io/File;)Z", "Landroid/graphics/Bitmap;", "bitmap", "e", "(Landroid/graphics/Bitmap;Ljava/io/File;)Z", "j", "()Z", "Lkotlin/Function0;", "fallback", "g", "(Landroid/graphics/Bitmap;Ljava/io/File;Lkotlin/jvm/functions/Function0;)Z", "k", "file", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/io/File;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFgKitLodePngLander.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FgKitLodePngLander.kt\ncom/heytap/health/watchface/business/creation/category/template/install/FgKitLodePngLander\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n"})
/* loaded from: classes2.dex */
public final class vk7 {

    @NotNull
    public static final vk7 a = new vk7();

    public static final boolean d(Bitmap bitmap, File file) {
        return a.k(bitmap, file);
    }

    public static final boolean f(Bitmap bitmap, File file) {
        return a.k(bitmap, file);
    }

    public final boolean c(@NotNull File source, @NotNull final File dest) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        if (!source.isFile()) {
            hnp.g("FgKitLodePngLander", "copyOrEncode source missing: " + source.getAbsolutePath());
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(source.getAbsolutePath()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        Bitmap bitmap = (Bitmap) objM4889constructorimpl;
        if (bitmap == null) {
            hnp.b("FgKitLodePngLander", "FG_KIT_INVALID_SOURCE_NOT_IMAGE source=" + source.getAbsolutePath() + " dest=" + dest.getAbsolutePath());
            return false;
        }
        final Bitmap bitmapR = in1.R(bitmap);
        if (bitmapR == null) {
            bitmapR = bitmap;
        }
        try {
            if (!j()) {
                return k(bitmapR, dest);
            }
            boolean zG = g(bitmapR, dest, new Function0() { // from class: com.oplus.aiunit.vision.uk7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(vk7.d(bitmapR, dest));
                }
            });
            if (bitmapR != bitmap && !bitmapR.isRecycled()) {
                bitmapR.recycle();
            }
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            return zG;
        } finally {
            if (bitmapR != bitmap && !bitmapR.isRecycled()) {
                bitmapR.recycle();
            }
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
    }

    public final boolean e(@NotNull Bitmap bitmap, @NotNull final File dest) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(dest, "dest");
        final Bitmap bitmapR = in1.R(bitmap);
        if (bitmapR == null) {
            bitmapR = bitmap;
        }
        try {
            if (!j()) {
                return k(bitmapR, dest);
            }
            boolean zG = g(bitmapR, dest, new Function0() { // from class: com.oplus.aiunit.vision.tk7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(vk7.f(bitmapR, dest));
                }
            });
            if (bitmapR != bitmap && !bitmapR.isRecycled()) {
                bitmapR.recycle();
            }
            return zG;
        } finally {
            if (bitmapR != bitmap && !bitmapR.isRecycled()) {
                bitmapR.recycle();
            }
        }
    }

    public final boolean g(Bitmap bitmap, File dest, Function0<Boolean> fallback) throws Throwable {
        try {
            File parentFile = dest.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            p0b.a.a(bitmap, dest);
            if (!dest.isFile() || dest.length() <= 0) {
                hnp.b("FgKitLodePngLander", "FG_KIT_ENCODE_FAILED dest=" + dest.getAbsolutePath() + " reason=empty_output");
                return fallback.invoke().booleanValue();
            }
            if (i(dest)) {
                return true;
            }
            hnp.b("FgKitLodePngLander", "FG_KIT_INVALID_OUTPUT dest=" + dest.getAbsolutePath() + " source=" + bitmap.getWidth() + "x" + bitmap.getHeight());
            return fallback.invoke().booleanValue();
        } catch (Exception e) {
            hnp.b("FgKitLodePngLander", "FG_KIT_ENCODE_FAILED dest=" + dest.getAbsolutePath() + " error=" + e.getMessage());
            return fallback.invoke().booleanValue();
        }
    }

    public final boolean h(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return StringsKt.startsWith$default(name, "fg_kit_", false, 2, (Object) null) && StringsKt.endsWith(name, ".png", true);
    }

    public final boolean i(File file) {
        Object objM4889constructorimpl;
        if (file.isFile() && file.length() > 0) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(file.getAbsolutePath()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = null;
            }
            if (objM4889constructorimpl != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean j() {
        Proto.DeviceInfo deviceInfoB = rc8.a.b();
        String model = deviceInfoB != null ? deviceInfoB.getModel() : null;
        if (model == null) {
            model = "";
        }
        return tkp.b(model).r0();
    }

    public final boolean k(Bitmap bitmap, File dest) throws Throwable {
        File parentFile = dest.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        in1.K(bitmap, dest.getAbsolutePath());
        boolean zI = i(dest);
        if (!zI) {
            hnp.b("FgKitLodePngLander", "FG_KIT_INVALID_OUTPUT dest=" + dest.getAbsolutePath() + " after=pngFallback");
        }
        return zI;
    }
}
