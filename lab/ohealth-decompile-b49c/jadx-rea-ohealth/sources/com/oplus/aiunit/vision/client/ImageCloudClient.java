package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.data.ImageCloudResult;
import com.oplus.aiunit.vision.detector.picture.ImageCloudDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.ym1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/client/ImageCloudClient;", "Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/ym1;", "Lcom/oplus/aiunit/vision/j78;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "orgImg", "", "uri", "Lcom/oplus/aiunit/vision/data/ImageCloudResult;", "getAlgorithmBitmapWithResult", "(Landroid/graphics/Bitmap;Ljava/lang/String;)Lcom/oplus/aiunit/vision/data/ImageCloudResult;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ImageCloudClient extends k1<ym1, j78> {

    @NotNull
    public static final String SUFFIX_CLARITY_IMAGE = "/imageClarity/infer";

    @NotNull
    public static final String SUFFIX_DE_HAND_WRITING = "/deHandWriting/infer";

    @NotNull
    public static final String SUFFIX_DE_MOIRE = "/demoire/infer";

    @NotNull
    public static final String SUFFIX_DE_SHADOW = "/deshadow/infer";

    @NotNull
    public static final String SUFFIX_OPTIMIZE_IMAGE = "/optimizeImage/infer";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageCloudClient(@NotNull Context context) {
        super(context, new ImageCloudDetector(context), "ImageCloudClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final ImageCloudResult getAlgorithmBitmapWithResult(@NotNull final Bitmap orgImg, @NotNull final String uri) {
        Intrinsics.checkNotNullParameter(orgImg, "orgImg");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return (ImageCloudResult) runAction(new k1.a<ImageCloudResult>() { // from class: com.oplus.aiunit.vision.client.ImageCloudClient.getAlgorithmBitmapWithResult.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public ImageCloudResult failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (ImageCloudResult) k1.a.C0535a.a(this, errorCode, str);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @NotNull
            public ImageCloudResult run() throws JSONException {
                i78 i78VarCreateInputSlot = ImageCloudClient.this.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                ym1 ym1Var = (ym1) i78VarCreateInputSlot;
                j78 j78VarCreateOutputSlot = ImageCloudClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                ym1Var.setValue(orgImg, false);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uri", uri);
                ym1Var.setJsonSource(jSONObject.toString());
                ImageCloudClient.this.getDetector().process(ym1Var, j78VarCreateOutputSlot);
                String jsonResult = j78VarCreateOutputSlot.getJsonResult();
                ParamPackage paramPackage = j78VarCreateOutputSlot.getFramePackage().getParamPackage();
                IBitmap iBitmap = paramPackage != null ? (IBitmap) paramPackage.getParamCallback("result") : null;
                Bitmap bitmap = iBitmap != null ? iBitmap.getBitmap() : null;
                o1.a(ImageCloudClient.this.getTAG(), "getAlgorithmBitmapWithResult, bitmap = " + bitmap + ",resultJson = " + jsonResult);
                return new ImageCloudResult(jsonResult, bitmap);
            }
        });
    }
}
