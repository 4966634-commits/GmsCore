package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.detector.layout.LayoutPreClassifyDetector;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.ym1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/client/LayoutPreClassifyClient;", "Lcom/oplus/aiunit/vision/client/VisionClient;", "Lcom/oplus/aiunit/vision/ym1;", "Lcom/oplus/aiunit/vision/j78;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "getLayoutType", "(Landroid/graphics/Bitmap;)Ljava/lang/Integer;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class LayoutPreClassifyClient extends VisionClient<ym1, j78> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutPreClassifyClient(@NotNull Context context) {
        super(context, new LayoutPreClassifyDetector(context), "LayoutPreClassifyClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final Integer getLayoutType(@NotNull Bitmap bitmap) throws JSONException {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        j78 j78VarProcessInner = processInner(bitmap, true);
        String jsonResult = j78VarProcessInner != null ? j78VarProcessInner.getJsonResult() : null;
        o1.a(getTAG(), "getLayoutType = " + jsonResult);
        if (jsonResult != null) {
            try {
                int i = new JSONObject(jsonResult).getInt("result");
                o1.a(getTAG(), "getLayoutType result= " + i);
                return Integer.valueOf(i);
            } catch (Exception e) {
                o1.c(this.getTAG(), "getLayoutType error = " + e.getMessage());
            }
        }
        return null;
    }
}
