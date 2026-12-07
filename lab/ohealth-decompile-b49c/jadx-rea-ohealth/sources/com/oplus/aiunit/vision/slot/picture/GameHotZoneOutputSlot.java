package com.oplus.aiunit.vision.slot.picture;

import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.result.picture.GameHotZoneItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/GameHotZoneOutputSlot;", "Lcom/oplus/aiunit/vision/j78;", "Lcom/oplus/aiunit/vision/l1;", "aiContext", "<init>", "(Lcom/oplus/aiunit/vision/l1;)V", "", "Lcom/oplus/aiunit/vision/result/picture/GameHotZoneItem;", "getResult", "()Ljava/util/List;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGameHotZoneOutputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GameHotZoneOutputSlot.kt\ncom/oplus/aiunit/vision/slot/picture/GameHotZoneOutputSlot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
/* loaded from: classes11.dex */
public final class GameHotZoneOutputSlot extends j78 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameHotZoneOutputSlot(@NotNull l1 aiContext) {
        super(aiContext);
        Intrinsics.checkNotNullParameter(aiContext, "aiContext");
    }

    @Nullable
    public final List<GameHotZoneItem> getResult() throws JSONException {
        String jsonResult = getJsonResult();
        if (jsonResult != null && jsonResult.length() != 0) {
            try {
                JSONArray jSONArray = new JSONObject(jsonResult).getJSONArray("result");
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    GameHotZoneItem gameHotZoneItemFromJsonObject = GameHotZoneItem.INSTANCE.fromJsonObject(jSONArray.optJSONObject(i));
                    if (gameHotZoneItemFromJsonObject != null) {
                        arrayList.add(gameHotZoneItemFromJsonObject);
                    }
                }
                return arrayList;
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
