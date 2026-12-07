package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.detector.picture.ImplicitWaterMaskDetector;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.result.picture.ImplicitWaterMaskItem;
import com.oplus.aiunit.vision.slot.picture.ImplicitWaterMaskInputSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/client/ImplicitWaterMaskClient;", "Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/slot/picture/ImplicitWaterMaskInputSlot;", "Lcom/oplus/aiunit/vision/j78;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/oplus/aiunit/vision/result/picture/ImplicitWaterMaskItem;", "item", "process", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/result/picture/ImplicitWaterMaskItem;)Landroid/graphics/Bitmap;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ImplicitWaterMaskClient extends k1<ImplicitWaterMaskInputSlot, j78> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImplicitWaterMaskClient(@NotNull Context context) {
        super(context, new ImplicitWaterMaskDetector(context), "MattingClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final Bitmap process(@NotNull final Bitmap bitmap, @NotNull final ImplicitWaterMaskItem item) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(item, "item");
        return (Bitmap) runAction(new k1.a<Bitmap>() { // from class: com.oplus.aiunit.vision.client.ImplicitWaterMaskClient.process.1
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
                if (!ImplicitWaterMaskClient.this.checkSupported()) {
                    Log.d(ImplicitWaterMaskClient.this.getTAG(), "water mask not support");
                    return bitmap;
                }
                ImplicitWaterMaskInputSlot implicitWaterMaskInputSlot = (ImplicitWaterMaskInputSlot) ImplicitWaterMaskClient.this.getDetector().createInputSlot();
                j78 j78VarCreateOutputSlot = ImplicitWaterMaskClient.this.getDetector().createOutputSlot();
                implicitWaterMaskInputSlot.setTargetBitmap(bitmap);
                implicitWaterMaskInputSlot.setJsonSource(item.toString());
                ImplicitWaterMaskClient.this.getDetector().process(implicitWaterMaskInputSlot, j78VarCreateOutputSlot);
                Log.d(ImplicitWaterMaskClient.this.getTAG(), "colorSpace to outside is " + j78VarCreateOutputSlot.getOutputBitmap().getColorSpace());
                return j78VarCreateOutputSlot.getOutputBitmap();
            }
        });
    }
}
