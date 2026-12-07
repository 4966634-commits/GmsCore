package com.oplus.aiunit.vision.slot.picture;

import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.result.picture.DupResult;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DupOutputSlot;", "Lcom/oplus/aiunit/vision/j78;", "Lcom/oplus/aiunit/vision/l1;", "aiContext", "<init>", "(Lcom/oplus/aiunit/vision/l1;)V", "Lcom/oplus/aiunit/vision/result/picture/DupResult;", "getResult", "()Lcom/oplus/aiunit/vision/result/picture/DupResult;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class DupOutputSlot extends j78 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DupOutputSlot(@NotNull l1 aiContext) {
        super(aiContext);
        Intrinsics.checkNotNullParameter(aiContext, "aiContext");
    }

    @Nullable
    public final DupResult getResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonResult);
            float fOptDouble = (float) jSONObject.optDouble("threshold");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("featureList");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONArray(i);
                        float[] fArr = new float[jSONArrayOptJSONArray2.length()];
                        int length2 = jSONArrayOptJSONArray2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            fArr[i2] = (float) jSONArrayOptJSONArray2.optDouble(i2);
                        }
                        arrayList.add(fArr);
                    }
                }
            } catch (Exception e) {
                o1.c("DupOutputSlot", "getResult parse featureList failed! " + e.getMessage());
            }
            try {
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("dupList");
                if (jSONArrayOptJSONArray3 != null) {
                    int length3 = jSONArrayOptJSONArray3.length();
                    for (int i3 = 0; i3 < length3; i3++) {
                        JSONArray jSONArrayOptJSONArray4 = jSONArrayOptJSONArray3.optJSONArray(i3);
                        ArrayList arrayList3 = new ArrayList();
                        int length4 = jSONArrayOptJSONArray4.length();
                        for (int i4 = 0; i4 < length4; i4++) {
                            arrayList3.add(jSONArrayOptJSONArray4.optString(i4));
                        }
                        arrayList2.add(arrayList3);
                    }
                }
            } catch (Exception e2) {
                o1.c("DupOutputSlot", "getResult parse dupList failed! " + e2.getMessage());
            }
            return new DupResult(fOptDouble, arrayList, arrayList2);
        } catch (Exception unused) {
            return null;
        }
    }
}
