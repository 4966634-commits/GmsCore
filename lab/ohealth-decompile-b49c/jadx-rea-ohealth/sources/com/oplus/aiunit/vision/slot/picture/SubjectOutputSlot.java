package com.oplus.aiunit.vision.slot.picture;

import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.result.classify.SubjectResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/SubjectOutputSlot;", "Lcom/oplus/aiunit/vision/j78;", "Lcom/oplus/aiunit/vision/l1;", "aiContext", "<init>", "(Lcom/oplus/aiunit/vision/l1;)V", "Lcom/oplus/aiunit/vision/result/classify/SubjectResult;", "getResult", "()Lcom/oplus/aiunit/vision/result/classify/SubjectResult;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SubjectOutputSlot extends j78 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubjectOutputSlot(@NotNull l1 aiContext) {
        super(aiContext);
        Intrinsics.checkNotNullParameter(aiContext, "aiContext");
    }

    @Nullable
    public final SubjectResult getResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonResult);
            return new SubjectResult(jSONObject.getInt("msuper_cls"), (float) jSONObject.getDouble("mconf"), (float) jSONObject.getDouble("mx1"), (float) jSONObject.getDouble("mx2"), (float) jSONObject.getDouble("my1"), (float) jSONObject.getDouble("my2"), jSONObject.getInt("mimg_width"), jSONObject.getInt("mimg_height"), jSONObject.optInt("mcls"), (float) jSONObject.optDouble("marea"), (float) jSONObject.optDouble("mcenterness"), jSONObject.optBoolean("mis_major"));
        } catch (Exception unused) {
            return null;
        }
    }
}
