package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.mine.sharecode.image.ShareImageRenderState;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ!\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/qdi;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/udi;", "model", "Landroid/graphics/Bitmap;", "b", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/udi;)Landroid/graphics/Bitmap;", "c", "", "resId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;I)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class qdi {

    @NotNull
    public static final qdi a = new qdi();

    public final Bitmap a(Context context, int resId) {
        return BitmapFactory.decodeResource(context.getResources(), resId);
    }

    @NotNull
    public final Bitmap b(@NotNull Context context, @NotNull ShareImageModel model) {
        String previewUrl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Bitmap bitmapC = c(context, model);
        ShareImageModel shareImageModelB = (bitmapC != null || (previewUrl = model.getPreviewUrl()) == null || StringsKt.isBlank(previewUrl)) ? model : model.b((28671 & 1) != 0 ? model.template : null, (28671 & 2) != 0 ? model.previewUrl : null, (28671 & 4) != 0 ? model.previewPlaceholderRes : 0, (28671 & 8) != 0 ? model.shareCode : null, (28671 & 16) != 0 ? model.expireTimeMillis : null, (28671 & 32) != 0 ? model.deviceFrameType : null, (28671 & 64) != 0 ? model.deviceDisplayName : null, (28671 & 128) != 0 ? model.deviceInfo : null, (28671 & 256) != 0 ? model.renderState : ShareImageRenderState.PREVIEW_FAILED, (28671 & 512) != 0 ? model.wfType : 0, (28671 & 1024) != 0 ? model.wfName : null, (28671 & 2048) != 0 ? model.creatorName : null, (28671 & 4096) != 0 ? model.previewBitmapPath : null, (28671 & 8192) != 0 ? model.blurBitmapPath : null, (28671 & 16384) != 0 ? model.templateId : null);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new xdi(applicationContext).a(shareImageModelB, bitmapC);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Bitmap c(@NotNull Context context, @NotNull ShareImageModel model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            String previewUrl = model.getPreviewUrl();
            if (previewUrl != null && !StringsKt.isBlank(previewUrl)) {
                return (Bitmap) com.bumptech.glide.a.t(context.getApplicationContext()).e().Q0(model.getPreviewUrl()).c0(720, 720).W0().get();
            }
            return a(context, model.getPreviewPlaceholderRes());
        } catch (Exception e) {
            hnp.b("ShareImageGenerator", "loadPreviewBitmap failed: " + model.getPreviewUrl() + Consistents.SPLIT_DOS + e.getMessage());
            return a(context, model.getPreviewPlaceholderRes());
        }
    }
}
