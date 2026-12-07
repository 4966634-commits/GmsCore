package com.oplus.aiunit.vision.slot.ocr;

import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.result.ocr.LayoutItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/slot/ocr/OcrLayoutOutputSlot;", "Lcom/oplus/aiunit/vision/j78;", "Lcom/oplus/aiunit/vision/l1;", "aiContext", "<init>", "(Lcom/oplus/aiunit/vision/l1;)V", "", "Lcom/oplus/aiunit/vision/result/ocr/LayoutItem;", "getResult", "()Ljava/util/List;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOcrLayoutOutputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrLayoutOutputSlot.kt\ncom/oplus/aiunit/vision/slot/ocr/OcrLayoutOutputSlot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
/* loaded from: classes11.dex */
public final class OcrLayoutOutputSlot extends j78 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OcrLayoutOutputSlot(@NotNull l1 aiContext) {
        super(aiContext);
        Intrinsics.checkNotNullParameter(aiContext, "aiContext");
    }

    @Nullable
    public final List<LayoutItem> getResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(jsonResult).optJSONArray("reuslt");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    LayoutItem layoutItemFromJson = LayoutItem.INSTANCE.fromJson(jSONArrayOptJSONArray.getString(i));
                    if (layoutItemFromJson != null) {
                        arrayList.add(layoutItemFromJson);
                    }
                }
                return arrayList;
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
