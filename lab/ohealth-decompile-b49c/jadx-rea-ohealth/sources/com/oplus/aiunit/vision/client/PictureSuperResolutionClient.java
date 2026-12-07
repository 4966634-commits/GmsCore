package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.detector.picture.PictureSuperResolutionDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/client/PictureSuperResolutionClient;", "Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/i78;", "Lcom/oplus/aiunit/vision/j78;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "bitmap", "process", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class PictureSuperResolutionClient extends k1<i78, j78> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PictureSuperResolutionClient(@NotNull Context context) {
        super(context, new PictureSuperResolutionDetector(context), "PictureSuperResolutionClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final Bitmap process(@NotNull final Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (Bitmap) runAction(new k1.a<Bitmap>() { // from class: com.oplus.aiunit.vision.client.PictureSuperResolutionClient.process.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public Bitmap failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (Bitmap) k1.a.C0535a.a(this, errorCode, str);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public Bitmap run() {
                i78 i78VarCreateInputSlot = PictureSuperResolutionClient.this.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                j78 j78VarCreateOutputSlot = PictureSuperResolutionClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                i78VarCreateInputSlot.setTargetBitmap(bitmap);
                PictureSuperResolutionClient.this.getDetector().process(i78VarCreateInputSlot, j78VarCreateOutputSlot);
                return j78VarCreateOutputSlot.getOutputBitmap();
            }
        });
    }
}
