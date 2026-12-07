package com.oplus.aiunit.vision.result.picture;

import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.o1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u000e\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0012R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0012R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/ImplicitWaterMaskItem;", "", "", "input_text", "x", "y", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getInput_text", "setInput_text", "(Ljava/lang/String;)V", "getX", "setX", "getY", "setY", "getWidth", "setWidth", "getHeight", "setHeight", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ImplicitWaterMaskItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public String a;

    @NotNull
    public String b;

    @NotNull
    public String c;

    @NotNull
    public String d;

    @NotNull
    public String e;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/ImplicitWaterMaskItem$Companion;", "", "()V", "TAG", "", "fromJson", "Lcom/oplus/aiunit/vision/result/picture/ImplicitWaterMaskItem;", "jsonString", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @Nullable
        public final ImplicitWaterMaskItem fromJson(@Nullable String jsonString) throws JSONException {
            if (jsonString == null) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(jsonString);
                String string = jSONObject.getString("input_text");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = jSONObject.getString("x");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = jSONObject.getString("y");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = jSONObject.getString("width");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String string5 = jSONObject.getString(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return new ImplicitWaterMaskItem(string, string2, string3, string4, string5);
            } catch (Exception e) {
                o1.c("ImplicitWaterMaskItem", "fromJson err. " + jsonString + ' ' + e.getMessage());
                return null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ImplicitWaterMaskItem(@NotNull String input_text, @NotNull String x, @NotNull String y, @NotNull String width, @NotNull String height) {
        Intrinsics.checkNotNullParameter(input_text, "input_text");
        Intrinsics.checkNotNullParameter(x, "x");
        Intrinsics.checkNotNullParameter(y, "y");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        this.a = input_text;
        this.b = x;
        this.c = y;
        this.d = width;
        this.e = height;
    }

    @NotNull
    /* renamed from: getHeight, reason: from getter */
    public final String getE() {
        return this.e;
    }

    @NotNull
    /* renamed from: getInput_text, reason: from getter */
    public final String getA() {
        return this.a;
    }

    @NotNull
    /* renamed from: getWidth, reason: from getter */
    public final String getD() {
        return this.d;
    }

    @NotNull
    /* renamed from: getX, reason: from getter */
    public final String getB() {
        return this.b;
    }

    @NotNull
    /* renamed from: getY, reason: from getter */
    public final String getC() {
        return this.c;
    }

    public final void setHeight(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    public final void setInput_text(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    public final void setWidth(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
    }

    public final void setX(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    public final void setY(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c = str;
    }

    @NotNull
    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("input_text", this.a);
        jSONObject.put("x", this.b);
        jSONObject.put("y", this.c);
        jSONObject.put("width", this.d);
        jSONObject.put(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, this.e);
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
