package com.oplus.aiunit.vision.result.layout;

import android.graphics.RectF;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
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

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\rR*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/result/layout/LayoutAnalysisResult;", "", "", "jsonStr", "", "Lcom/oplus/aiunit/vision/result/layout/BoxItem;", "groupRects", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getJsonStr", "Ljava/util/List;", "getGroupRects", "()Ljava/util/List;", "setGroupRects", "(Ljava/util/List;)V", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class LayoutAnalysisResult {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public final String a;

    @Nullable
    public List<BoxItem> b;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/result/layout/LayoutAnalysisResult$Companion;", "", "()V", "fromJson", "Lcom/oplus/aiunit/vision/result/layout/LayoutAnalysisResult;", "jsonString", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @Nullable
        public final LayoutAnalysisResult fromJson(@NotNull String jsonString) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            try {
                JSONArray jSONArray = new JSONObject(jsonString).getJSONArray("result");
                int length = jSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                int i = 0;
                int i2 = 0;
                while (i2 < length) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                    int i3 = jSONObject.getInt("labelId");
                    JSONArray jSONArray2 = jSONObject.getJSONArray("rect");
                    RectF rectF = new RectF((float) jSONArray2.getDouble(i), (float) jSONArray2.getDouble(1), (float) jSONArray2.getDouble(2), (float) jSONArray2.getDouble(3));
                    double d = jSONObject.getDouble("area");
                    boolean z = jSONObject.getBoolean("filterIf");
                    JSONArray jSONArray3 = jSONObject.getJSONArray("subBoxIds");
                    int length2 = jSONArray3.length();
                    ArrayList arrayList2 = new ArrayList(length2);
                    while (i < length2) {
                        arrayList2.add(Integer.valueOf(jSONArray3.getInt(i)));
                        i++;
                    }
                    arrayList.add(new BoxItem(i3, rectF, d, z, arrayList2, jSONObject.getDouble("score"), jSONObject.getDouble(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT), jSONObject.getDouble("width")));
                    i2++;
                    i = 0;
                }
                try {
                    return new LayoutAnalysisResult(jsonString, arrayList, null);
                } catch (Exception unused) {
                    return null;
                }
            } catch (Exception unused2) {
                return null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ LayoutAnalysisResult(String str, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list);
    }

    @Nullable
    public final List<BoxItem> getGroupRects() {
        return this.b;
    }

    @NotNull
    /* renamed from: getJsonStr, reason: from getter */
    public final String getA() {
        return this.a;
    }

    public final void setGroupRects(@Nullable List<BoxItem> list) {
        this.b = list;
    }

    @NotNull
    public JSONObject toJson() {
        return new JSONObject(this.a);
    }

    @NotNull
    public String toString() {
        return this.a;
    }

    public LayoutAnalysisResult(String str, List<BoxItem> list) {
        this.a = str;
        this.b = list;
    }
}
