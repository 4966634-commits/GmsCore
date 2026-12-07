package com.oplus.aiunit.vision.result.picture;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.oplus.aiunit.vision.result.picture.ContourPoint;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001f\u0012\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J#\u0010\n\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/ContourPointList;", "", "contourPointList", "Ljava/util/ArrayList;", "Lcom/oplus/aiunit/vision/result/picture/ContourPoint;", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;)V", "getContourPointList", "()Ljava/util/ArrayList;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toJsonObject", "Lorg/json/JSONObject;", "toString", "", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class ContourPointList {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public final ArrayList<ContourPoint> a;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/ContourPointList$Companion;", "", "()V", "fromJsonObject", "Lcom/oplus/aiunit/vision/result/picture/ContourPointList;", "jsonObj", "Lorg/json/JSONObject;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMattingResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MattingResult.kt\ncom/oplus/aiunit/vision/result/picture/ContourPointList$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n1#2:190\n*E\n"})
    public static final class Companion {
        public Companion() {
        }

        @JvmStatic
        @Nullable
        public final ContourPointList fromJsonObject(@NotNull JSONObject jsonObj) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
            try {
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray = jsonObj.optJSONArray("contourPointList");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        ContourPoint.Companion companion = ContourPoint.INSTANCE;
                        JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                        ContourPoint contourPointFromJsonObject = companion.fromJsonObject(jSONObject);
                        if (contourPointFromJsonObject != null) {
                            arrayList.add(contourPointFromJsonObject);
                        }
                    }
                }
                return new ContourPointList(arrayList);
            } catch (JSONException unused) {
                return null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ContourPointList() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContourPointList copy$default(ContourPointList contourPointList, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = contourPointList.a;
        }
        return contourPointList.copy(arrayList);
    }

    @JvmStatic
    @Nullable
    public static final ContourPointList fromJsonObject(@NotNull JSONObject jSONObject) {
        return INSTANCE.fromJsonObject(jSONObject);
    }

    @NotNull
    public final ArrayList<ContourPoint> component1() {
        return this.a;
    }

    @NotNull
    public final ContourPointList copy(@NotNull ArrayList<ContourPoint> contourPointList) {
        Intrinsics.checkNotNullParameter(contourPointList, "contourPointList");
        return new ContourPointList(contourPointList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ContourPointList) && Intrinsics.areEqual(this.a, ((ContourPointList) other).a);
    }

    @NotNull
    public final ArrayList<ContourPoint> getContourPointList() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public final JSONObject toJsonObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                jSONArray.put(this.a.get(i).toJsonObject());
            }
            jSONObject.put("contourPointList", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @NotNull
    public String toString() {
        return "ContourPointList(contourPointList=" + this.a + ')';
    }

    public ContourPointList(@NotNull ArrayList<ContourPoint> contourPointList) {
        Intrinsics.checkNotNullParameter(contourPointList, "contourPointList");
        this.a = contourPointList;
    }

    public /* synthetic */ ContourPointList(ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : arrayList);
    }
}
