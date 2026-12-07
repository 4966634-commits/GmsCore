package com.oplus.aiunit.vision.slot.picture;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.result.picture.ContourPointList;
import com.oplus.aiunit.vision.result.picture.ImageShape;
import com.oplus.aiunit.vision.result.picture.MattingBoxInfo;
import com.oplus.aiunit.vision.result.picture.MattingBoxInfoList;
import com.oplus.aiunit.vision.result.picture.MattingResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/MattingOutputSlot;", "Lcom/oplus/aiunit/vision/j78;", "Lcom/oplus/aiunit/vision/l1;", "aiContext", "<init>", "(Lcom/oplus/aiunit/vision/l1;)V", "", "Lcom/oplus/aiunit/vision/result/picture/MattingResult;", "getResult", "()Ljava/util/List;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class MattingOutputSlot extends j78 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MattingOutputSlot(@NotNull l1 aiContext) {
        super(aiContext);
        Intrinsics.checkNotNullParameter(aiContext, "aiContext");
    }

    @Nullable
    public final List<MattingResult> getResult() {
        MattingBoxInfoList mattingBoxInfoListFromJsonObject;
        ArrayList<MattingBoxInfo> cropCoorList;
        ArrayList<ContourPointList> contourPointList;
        String jsonResult = getJsonResult();
        o1.a("MattingOutputSlot", "json str = " + getJsonResult());
        if (jsonResult == null || jsonResult.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            mattingBoxInfoListFromJsonObject = MattingBoxInfoList.INSTANCE.fromJsonObject(new JSONObject(jsonResult));
            cropCoorList = mattingBoxInfoListFromJsonObject != null ? mattingBoxInfoListFromJsonObject.getCropCoorList() : null;
        } catch (Throwable th) {
            o1.c("MattingOutputSlot", "getResult failed. " + th.getMessage());
        }
        if (mattingBoxInfoListFromJsonObject != null && (contourPointList = mattingBoxInfoListFromJsonObject.getContourPointList()) != null) {
            ImageShape firstShape = mattingBoxInfoListFromJsonObject.getFirstShape();
            if (cropCoorList != null) {
                int size = cropCoorList.size();
                for (int i = 0; i < size; i++) {
                    if (contourPointList.size() > 0) {
                        Bitmap bitmap = getBitmap("matting_list[" + i + AbstractJsonLexerKt.END_LIST);
                        MattingBoxInfo mattingBoxInfo = cropCoorList.get(i);
                        Intrinsics.checkNotNullExpressionValue(mattingBoxInfo, "get(...)");
                        arrayList.add(new MattingResult(bitmap, mattingBoxInfo, contourPointList.get(i), firstShape));
                    } else {
                        Bitmap bitmap2 = getBitmap("matting_list[" + i + AbstractJsonLexerKt.END_LIST);
                        MattingBoxInfo mattingBoxInfo2 = cropCoorList.get(i);
                        Intrinsics.checkNotNullExpressionValue(mattingBoxInfo2, "get(...)");
                        arrayList.add(new MattingResult(bitmap2, mattingBoxInfo2, null, firstShape));
                    }
                }
                return arrayList;
            }
        }
        return null;
    }
}
