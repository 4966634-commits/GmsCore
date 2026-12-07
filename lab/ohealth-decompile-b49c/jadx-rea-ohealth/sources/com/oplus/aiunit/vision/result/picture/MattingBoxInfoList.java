package com.oplus.aiunit.vision.result.picture;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.oplus.aiunit.vision.result.picture.ContourPointList;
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

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB=\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0019\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\u0019\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\tHÆ\u0003JG\u0010\u0013\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/MattingBoxInfoList;", "", "cropCoorList", "Ljava/util/ArrayList;", "Lcom/oplus/aiunit/vision/result/picture/MattingBoxInfo;", "Lkotlin/collections/ArrayList;", "contourPointList", "Lcom/oplus/aiunit/vision/result/picture/ContourPointList;", "firstShape", "Lcom/oplus/aiunit/vision/result/picture/ImageShape;", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Lcom/oplus/aiunit/vision/result/picture/ImageShape;)V", "getContourPointList", "()Ljava/util/ArrayList;", "getCropCoorList", "getFirstShape", "()Lcom/oplus/aiunit/vision/result/picture/ImageShape;", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class MattingBoxInfoList {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public final ArrayList<MattingBoxInfo> a;

    @NotNull
    public final ArrayList<ContourPointList> b;

    @NotNull
    public final ImageShape c;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/MattingBoxInfoList$Companion;", "", "()V", "fromJsonObject", "Lcom/oplus/aiunit/vision/result/picture/MattingBoxInfoList;", "jsonObj", "Lorg/json/JSONObject;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMattingResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MattingResult.kt\ncom/oplus/aiunit/vision/result/picture/MattingBoxInfoList$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n1#2:190\n*E\n"})
    public static final class Companion {
        public Companion() {
        }

        @JvmStatic
        @Nullable
        public final MattingBoxInfoList fromJsonObject(@Nullable JSONObject jsonObj) {
            ArrayList arrayList;
            ArrayList arrayList2;
            JSONArray jSONArrayOptJSONArray;
            ImageShape imageShapeFromJsonObject;
            if (jsonObj == null) {
                return null;
            }
            try {
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                jSONArrayOptJSONArray = jsonObj.optJSONArray("cropCoorList");
            } catch (JSONException unused) {
            }
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                MattingBoxInfo mattingBoxInfoFromJsonObject = MattingBoxInfo.INSTANCE.fromJsonObject(jSONArrayOptJSONArray.optJSONObject(i));
                if (mattingBoxInfoFromJsonObject != null) {
                    arrayList.add(mattingBoxInfoFromJsonObject);
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jsonObj.optJSONArray("contourList");
            if (jSONArrayOptJSONArray2 == null) {
                return null;
            }
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                ContourPointList.Companion companion = ContourPointList.INSTANCE;
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i2);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(...)");
                ContourPointList contourPointListFromJsonObject = companion.fromJsonObject(jSONObjectOptJSONObject);
                if (contourPointListFromJsonObject != null) {
                    arrayList2.add(contourPointListFromJsonObject);
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jsonObj.optJSONObject("firstShape");
            if (jSONObjectOptJSONObject2 != null && (imageShapeFromJsonObject = ImageShape.INSTANCE.fromJsonObject(jSONObjectOptJSONObject2)) != null) {
                return new MattingBoxInfoList(arrayList, arrayList2, imageShapeFromJsonObject);
            }
            return null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public MattingBoxInfoList(@NotNull ArrayList<MattingBoxInfo> cropCoorList, @NotNull ArrayList<ContourPointList> contourPointList, @NotNull ImageShape firstShape) {
        Intrinsics.checkNotNullParameter(cropCoorList, "cropCoorList");
        Intrinsics.checkNotNullParameter(contourPointList, "contourPointList");
        Intrinsics.checkNotNullParameter(firstShape, "firstShape");
        this.a = cropCoorList;
        this.b = contourPointList;
        this.c = firstShape;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MattingBoxInfoList copy$default(MattingBoxInfoList mattingBoxInfoList, ArrayList arrayList, ArrayList arrayList2, ImageShape imageShape, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = mattingBoxInfoList.a;
        }
        if ((i & 2) != 0) {
            arrayList2 = mattingBoxInfoList.b;
        }
        if ((i & 4) != 0) {
            imageShape = mattingBoxInfoList.c;
        }
        return mattingBoxInfoList.copy(arrayList, arrayList2, imageShape);
    }

    @JvmStatic
    @Nullable
    public static final MattingBoxInfoList fromJsonObject(@Nullable JSONObject jSONObject) {
        return INSTANCE.fromJsonObject(jSONObject);
    }

    @NotNull
    public final ArrayList<MattingBoxInfo> component1() {
        return this.a;
    }

    @NotNull
    public final ArrayList<ContourPointList> component2() {
        return this.b;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final ImageShape getC() {
        return this.c;
    }

    @NotNull
    public final MattingBoxInfoList copy(@NotNull ArrayList<MattingBoxInfo> cropCoorList, @NotNull ArrayList<ContourPointList> contourPointList, @NotNull ImageShape firstShape) {
        Intrinsics.checkNotNullParameter(cropCoorList, "cropCoorList");
        Intrinsics.checkNotNullParameter(contourPointList, "contourPointList");
        Intrinsics.checkNotNullParameter(firstShape, "firstShape");
        return new MattingBoxInfoList(cropCoorList, contourPointList, firstShape);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MattingBoxInfoList)) {
            return false;
        }
        MattingBoxInfoList mattingBoxInfoList = (MattingBoxInfoList) other;
        return Intrinsics.areEqual(this.a, mattingBoxInfoList.a) && Intrinsics.areEqual(this.b, mattingBoxInfoList.b) && Intrinsics.areEqual(this.c, mattingBoxInfoList.c);
    }

    @NotNull
    public final ArrayList<ContourPointList> getContourPointList() {
        return this.b;
    }

    @NotNull
    public final ArrayList<MattingBoxInfo> getCropCoorList() {
        return this.a;
    }

    @NotNull
    public final ImageShape getFirstShape() {
        return this.c;
    }

    public int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "MattingBoxInfoList(cropCoorList=" + this.a + ", contourPointList=" + this.b + ", firstShape=" + this.c + ')';
    }
}
