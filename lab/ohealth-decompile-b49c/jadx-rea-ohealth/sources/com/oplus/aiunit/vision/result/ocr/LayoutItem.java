package com.oplus.aiunit.vision.result.ocr;

import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.o1;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u000b\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001e¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/result/ocr/LayoutItem;", "", "<init>", "()V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "", "toString", "()Ljava/lang/String;", "", "boxType", "I", "getBoxType", "()I", "setBoxType", "(I)V", "", "conf", UserInfo.SEX_FEMALE, "getConf", "()F", "setConf", "(F)V", "", "bbox", "Ljava/util/List;", "getBbox", "()Ljava/util/List;", "setBbox", "(Ljava/util/List;)V", "fillBbox", "getFillBbox", "setFillBbox", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class LayoutItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public int a;
    public float b;

    @NotNull
    public List<Float> c = new ArrayList();

    @NotNull
    public List<Float> d = new ArrayList();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/result/ocr/LayoutItem$Companion;", "", "()V", "TAG", "", "fromJson", "Lcom/oplus/aiunit/vision/result/ocr/LayoutItem;", "jsonString", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @Nullable
        public final LayoutItem fromJson(@Nullable String jsonString) {
            if (jsonString == null) {
                return null;
            }
            try {
                LayoutItem layoutItem = new LayoutItem();
                JSONObject jSONObject = new JSONObject(jsonString);
                layoutItem.setBoxType(jSONObject.getInt("boxType"));
                layoutItem.setConf(BigDecimal.valueOf(jSONObject.getDouble("conf")).floatValue());
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("bbox");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        layoutItem.getBbox().add(Float.valueOf(BigDecimal.valueOf(jSONArrayOptJSONArray.getDouble(i)).floatValue()));
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("fillBbox");
                if (jSONArrayOptJSONArray2 != null) {
                    int length2 = jSONArrayOptJSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        layoutItem.getFillBbox().add(Float.valueOf(BigDecimal.valueOf(jSONArrayOptJSONArray2.getDouble(i2)).floatValue()));
                    }
                }
                return layoutItem;
            } catch (Exception e) {
                o1.c("LayoutItem", "fromJson err. " + jsonString + ' ' + e.getMessage());
                return null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    public final List<Float> getBbox() {
        return this.c;
    }

    /* renamed from: getBoxType, reason: from getter */
    public final int getA() {
        return this.a;
    }

    /* renamed from: getConf, reason: from getter */
    public final float getB() {
        return this.b;
    }

    @NotNull
    public final List<Float> getFillBbox() {
        return this.d;
    }

    public final void setBbox(@NotNull List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.c = list;
    }

    public final void setBoxType(int i) {
        this.a = i;
    }

    public final void setConf(float f) {
        this.b = f;
    }

    public final void setFillBbox(@NotNull List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.d = list;
    }

    @NotNull
    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("boxType", this.a);
        jSONObject.put("conf", Float.valueOf(this.b));
        JSONArray jSONArray = new JSONArray();
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            jSONArray.put(this.c.get(i));
        }
        jSONObject.put("bbox", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        int size2 = this.d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jSONArray2.put(this.d.get(i2));
        }
        jSONObject.put("fillBbox", jSONArray2);
        return jSONObject;
    }

    @NotNull
    public String toString() throws JSONException {
        try {
            String string = toJson().toString(0);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (JSONException unused) {
            return "";
        }
    }
}
