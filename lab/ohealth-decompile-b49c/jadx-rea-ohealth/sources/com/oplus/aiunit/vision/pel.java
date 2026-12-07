package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder;
import com.oplus.aiunit.vision.dzd;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aS\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/gyd;", HttpHeaders.CTX, "Lcom/oplus/aiunit/vision/x1n;", "sticker", "", "cacheFileName", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "", "layerZ", "", "includeInExport", "Lkotlin/Function1;", "", "", "onRegistered", "b", "(Lcom/oplus/aiunit/vision/gyd;Lcom/oplus/aiunit/vision/x1n;Ljava/lang/String;Lcom/heytap/health/video/api/DepthOverlayExportTrack;IZLkotlin/jvm/functions/Function1;)V", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class pel {
    public static final void b(OverlayBindContext overlayBindContext, TemplateStickerLayer templateStickerLayer, String str, DepthOverlayExportTrack depthOverlayExportTrack, int i, boolean z, Function1<? super Long, Unit> function1) throws Throwable {
        Bitmap bitmap = templateStickerLayer.getBitmap();
        if (bitmap.isRecycled()) {
            return;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(overlayBindContext.getHostWidth(), 1);
        dzd.RectLayout rectLayoutX = d4n.a.x(bitmap.getWidth(), bitmap.getHeight(), iCoerceAtLeast, RangesKt.coerceAtLeast(overlayBindContext.getHostHeight(), 1));
        File file = new File(overlayBindContext.getContext().getCacheDir(), str);
        in1.K(bitmap, file.getAbsolutePath());
        Uri uriFromFile = Uri.fromFile(file);
        TemplatePackExportOverlayBinder.a callbacks = overlayBindContext.getCallbacks();
        Intrinsics.checkNotNull(uriFromFile);
        function1.invoke(Long.valueOf(callbacks.f(new dzd.Image(uriFromFile, i, 0.0f, z, depthOverlayExportTrack, rectLayoutX, 4, null), iCoerceAtLeast)));
    }
}
