package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.videosdk.utils.FFMpegUtils;
import java.io.File;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJc\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJu\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 ¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/ixa;", "", "<init>", "()V", "", "path", "Lcom/oplus/aiunit/vision/b5d;", "e", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/b5d;", "oLiveDecode", "outputVideoPath", "", "d", "(Lcom/oplus/aiunit/vision/b5d;Ljava/lang/String;)Z", "srcPath", "targetDirPath", "", "previewWidth", "previewHeight", "cropPreviewWidth", "cropPreviewHeight", "cropLeft", "cropTop", "", "cropPreviewScale", "Lkotlin/Pair;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;IIIIIIF)Lkotlin/Pair;", "isSupportLivePhotoInAlbumV2", "outPath", "b", "(Ljava/lang/String;Ljava/lang/String;ZIIIIIIFLjava/lang/String;)Lkotlin/Pair;", "Ljava/lang/Object;", "ffmpegLock", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLivePhotoUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LivePhotoUtil.kt\ncom/heytap/health/watch/watchface/business/flexible/util/LivePhotoUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1#2:220\n*E\n"})
/* loaded from: classes2.dex */
public final class ixa {

    @NotNull
    public static final ixa a = new ixa();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Object ffmpegLock = new Object();
    public static final int c = 8;

    @Nullable
    public final Pair<String, String> a(@NotNull String srcPath, @NotNull String targetDirPath, int previewWidth, int previewHeight, int cropPreviewWidth, int cropPreviewHeight, int cropLeft, int cropTop, float cropPreviewScale) throws Throwable {
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(targetDirPath, "targetDirPath");
        if (!new File(srcPath).exists()) {
            hnp.g("LivePhotoUtil", "crop " + srcPath + " not exist file.");
            return null;
        }
        Bitmap bitmapU = in1.U(in1.u(srcPath), previewWidth, previewHeight);
        Intrinsics.checkNotNullExpressionValue(bitmapU, "zoomImage(...)");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapU, cropLeft, cropTop, cropPreviewWidth, cropPreviewHeight, (Matrix) null, false);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Bitmap bitmapU2 = in1.U(bitmapCreateBitmap, (int) (cropPreviewWidth / cropPreviewScale), (int) (cropPreviewHeight / cropPreviewScale));
        Intrinsics.checkNotNullExpressionValue(bitmapU2, "zoomImage(...)");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String str = targetDirPath + "/" + StringsKt.replace$default(string, "-", "", false, 4, (Object) null) + ".png";
        in1.K(bitmapU2, str);
        return new Pair<>(str, "");
    }

    @Nullable
    public final Pair<String, String> b(@NotNull String srcPath, @NotNull String targetDirPath, boolean isSupportLivePhotoInAlbumV2, int previewWidth, int previewHeight, int cropPreviewWidth, int cropPreviewHeight, int cropLeft, int cropTop, float cropPreviewScale, @NotNull String outPath) throws Throwable {
        String str;
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(targetDirPath, "targetDirPath");
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        File file = new File(srcPath);
        if (!file.exists()) {
            hnp.g("LivePhotoUtil", "crop " + srcPath + " not exist file.");
            return null;
        }
        String strA = p6b.a(srcPath);
        Bitmap bitmapU = in1.U(in1.u(srcPath), previewWidth, previewHeight);
        Intrinsics.checkNotNullExpressionValue(bitmapU, "zoomImage(...)");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapU, cropLeft, cropTop, cropPreviewWidth, cropPreviewHeight, (Matrix) null, false);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Bitmap bitmapU2 = in1.U(bitmapCreateBitmap, (int) (cropPreviewWidth / cropPreviewScale), (int) (cropPreviewHeight / cropPreviewScale));
        Intrinsics.checkNotNullExpressionValue(bitmapU2, "zoomImage(...)");
        if (TextUtils.isEmpty(outPath)) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str = StringsKt.replace$default(string, "-", "", false, 4, (Object) null) + ".png";
        } else {
            str = outPath;
        }
        String str2 = targetDirPath + "/" + str;
        in1.L(bitmapU2, str2);
        b5d b5dVarE = e(srcPath);
        boolean zA = b5dVarE.a();
        hnp.a("LivePhotoUtil", "crop imgName " + file + " isLivePhoto " + zA);
        String str3 = "";
        if (zA && isSupportLivePhotoInAlbumV2) {
            hnp.a("LivePhotoUtil", "start export video from livephoto.");
            String str4 = targetDirPath + "/" + strA + "_video_origin.mp4";
            File file2 = new File(str4);
            if (file2.exists()) {
                file2.delete();
            }
            d(b5dVarE, str4);
            String str5 = targetDirPath + "/" + str + ".mp4";
            hnp.a("LivePhotoUtil", "start crop and zoom video.");
            File file3 = new File(str5);
            if (file3.exists()) {
                file3.delete();
            }
            hnp.a("LivePhotoUtil", "cropAndZoom previewWidth " + previewWidth + " previewHeight " + previewHeight + " cropPreviewWidth " + cropPreviewWidth + " cropPreviewHeight " + cropPreviewHeight + " cropLeft " + cropLeft + " cropTop " + cropTop + " cropPreviewScale " + (cropPreviewScale / 2));
            synchronized (ffmpegLock) {
                FFMpegUtils fFMpegUtils = FFMpegUtils.INSTANCE;
                String absolutePath = file2.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                String absolutePath2 = file3.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                fFMpegUtils.cropAndZoom(absolutePath, absolutePath2, previewWidth, previewHeight, cropPreviewWidth, cropPreviewHeight, cropLeft, cropTop, cropPreviewScale);
            }
            lp7.j(file2.getAbsolutePath());
            hnp.a("LivePhotoUtil", "finish crop and zoom video.");
            str3 = str5;
        }
        return new Pair<>(str2, str3);
    }

    public final boolean d(@NotNull b5d oLiveDecode, @NotNull String outputVideoPath) throws Throwable {
        Intrinsics.checkNotNullParameter(oLiveDecode, "oLiveDecode");
        Intrinsics.checkNotNullParameter(outputVideoPath, "outputVideoPath");
        if (oLiveDecode.c() == null) {
            hnp.g("LivePhotoUtil", "exportVideo oLivePhoto == null");
            return false;
        }
        lp7.p(oLiveDecode.b(), new File(outputVideoPath));
        return true;
    }

    @NotNull
    public final b5d e(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return b5d.INSTANCE.a(path);
    }
}
