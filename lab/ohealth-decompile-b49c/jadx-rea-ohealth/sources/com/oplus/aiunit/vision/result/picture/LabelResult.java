package com.oplus.aiunit.vision.result.picture;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B/\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\b\u0010\u0011\u001a\u00020\u0007H\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/LabelResult;", "", "id", "", "score", "", "label", "", "enLabel", "(IFLjava/lang/String;Ljava/lang/String;)V", "getEnLabel", "()Ljava/lang/String;", "getId", "()I", "getLabel", "getScore", "()F", "toString", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class LabelResult {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public final int a;
    public final float b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/LabelResult$Companion;", "", "()V", "fromJsonObject", "Lcom/oplus/aiunit/vision/result/picture/LabelResult;", "jsonObj", "Lorg/json/JSONObject;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @JvmStatic
        @Nullable
        public final LabelResult fromJsonObject(@Nullable JSONObject jsonObj) throws JSONException {
            if (jsonObj == null) {
                return null;
            }
            try {
                int i = jsonObj.getInt("id");
                float f = (float) jsonObj.getDouble("score");
                String string = jsonObj.getString("label");
                String strOptString = jsonObj.optString("enLabel");
                Intrinsics.checkNotNull(string);
                Intrinsics.checkNotNull(strOptString);
                return new LabelResult(i, f, string, strOptString);
            } catch (JSONException unused) {
                return null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public LabelResult() {
        this(0, 0.0f, null, null, 15, null);
    }

    @JvmStatic
    @Nullable
    public static final LabelResult fromJsonObject(@Nullable JSONObject jSONObject) {
        return INSTANCE.fromJsonObject(jSONObject);
    }

    @NotNull
    /* renamed from: getEnLabel, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* renamed from: getId, reason: from getter */
    public final int getA() {
        return this.a;
    }

    @NotNull
    /* renamed from: getLabel, reason: from getter */
    public final String getC() {
        return this.c;
    }

    /* renamed from: getScore, reason: from getter */
    public final float getB() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "LabelResult[id:" + this.a + ", score:" + this.b + ", label:" + this.c + ", enLabel:" + this.d + AbstractJsonLexerKt.END_LIST;
    }

    public LabelResult(int i, float f, @NotNull String label, @NotNull String enLabel) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(enLabel, "enLabel");
        this.a = i;
        this.b = f;
        this.c = label;
        this.d = enLabel;
    }

    public /* synthetic */ LabelResult(int i, float f, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? 0.0f : f, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2);
    }
}
