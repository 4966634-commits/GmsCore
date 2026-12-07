package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.WatchFaceView;
import com.heytap.sporthealth.blib.Consistents;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J!\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/efi;", "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/view/WatchFaceView;", "watchFaceView", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Landroid/graphics/Bitmap;", "previewBitmap", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchface/view/WatchFaceView;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Landroid/graphics/Bitmap;)V", "Landroid/content/Context;", "context", "e", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Landroid/graphics/Bitmap;", "d", "c", "", "path", "b", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareWatchFrameBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareWatchFrameBinder.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareWatchFrameBinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
/* loaded from: classes2.dex */
public final class efi {

    @NotNull
    public static final efi a = new efi();

    public final void a(@NotNull WatchFaceView watchFaceView, @Nullable Proto.DeviceInfo deviceInfo, @Nullable Bitmap previewBitmap) {
        Bitmap bitmapE;
        Intrinsics.checkNotNullParameter(watchFaceView, "watchFaceView");
        if (deviceInfo != null) {
            efi efiVar = a;
            Context context = watchFaceView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            bitmapE = efiVar.e(context, deviceInfo);
        } else {
            bitmapE = null;
        }
        watchFaceView.g(deviceInfo, bitmapE, previewBitmap);
    }

    public final Bitmap b(String path) {
        try {
            return BitmapFactory.decodeFile(path);
        } catch (Exception e) {
            hnp.b("ShareWatchFrameBinder", "decodeBitmapSafely failed: " + path + Consistents.SPLIT_DOS + e.getMessage());
            return null;
        }
    }

    public final Bitmap c(Context context, Proto.DeviceInfo deviceInfo) {
        try {
            qkp qkpVarB = tkp.b(deviceInfo.getModel());
            Proto.ScreenType screenType = deviceInfo.getScreenType();
            Intrinsics.checkNotNullExpressionValue(screenType, "getScreenType(...)");
            return BitmapFactory.decodeResource(context.getResources(), qkpVarB.b4(screenType));
        } catch (Exception e) {
            hnp.b("ShareWatchFrameBinder", "loadDefaultSkuBitmap failed: " + e.getMessage());
            return null;
        }
    }

    public final Bitmap d(Context context, Proto.DeviceInfo deviceInfo) {
        File file = new File(new x0p(onp.l().j(deviceInfo)).b(), "id.png");
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            Bitmap bitmapB = b(absolutePath);
            if (bitmapB != null) {
                return bitmapB;
            }
        }
        return c(context, deviceInfo);
    }

    public final Bitmap e(Context context, Proto.DeviceInfo deviceInfo) {
        Bitmap bitmapD = d(context, deviceInfo);
        if (bitmapD == null) {
            return null;
        }
        return bitmapD;
    }
}
