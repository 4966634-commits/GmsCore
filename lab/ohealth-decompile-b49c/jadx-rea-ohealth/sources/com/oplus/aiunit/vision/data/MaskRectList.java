package com.oplus.aiunit.vision.data;

import android.graphics.RectF;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.oplus.aiunit.vision.o1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/data/MaskRectList;", "", "rectList", "", "Landroid/graphics/RectF;", "(Ljava/util/List;)V", "getRectList", "()Ljava/util/List;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toJson", "", "toString", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaskRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaskRect.kt\ncom/oplus/aiunit/vision/data/MaskRectList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1855#2,2:42\n*S KotlinDebug\n*F\n+ 1 MaskRect.kt\ncom/oplus/aiunit/vision/data/MaskRectList\n*L\n24#1:42,2\n*E\n"})
/* loaded from: classes11.dex */
public final /* data */ class MaskRectList {

    @NotNull
    public final List<RectF> a;

    /* JADX WARN: Multi-variable type inference failed */
    public MaskRectList(@NotNull List<? extends RectF> rectList) {
        Intrinsics.checkNotNullParameter(rectList, "rectList");
        this.a = rectList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MaskRectList copy$default(MaskRectList maskRectList, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = maskRectList.a;
        }
        return maskRectList.copy(list);
    }

    @NotNull
    public final List<RectF> component1() {
        return this.a;
    }

    @NotNull
    public final MaskRectList copy(@NotNull List<? extends RectF> rectList) {
        Intrinsics.checkNotNullParameter(rectList, "rectList");
        return new MaskRectList(rectList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MaskRectList) && Intrinsics.areEqual(this.a, ((MaskRectList) other).a);
    }

    @NotNull
    public final List<RectF> getRectList() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Nullable
    public final String toJson() throws JSONException {
        if (this.a.isEmpty()) {
            o1.a("MaskRectList", "toJson rectList is empty");
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (RectF rectF : this.a) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray2 = new JSONArray();
                jSONArray2.put(Float.valueOf(rectF.left));
                jSONArray2.put(Float.valueOf(rectF.top));
                jSONArray2.put(Float.valueOf(rectF.right));
                jSONArray2.put(Float.valueOf(rectF.bottom));
                jSONObject2.put("rect", jSONArray2);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("maskrects", jSONArray);
        } catch (Exception e) {
            o1.c("MaskRectList", "toJson error=" + e.getMessage());
        }
        return jSONObject.toString(0);
    }

    @NotNull
    public String toString() {
        return "MaskRectList(rectList=" + this.a + ')';
    }
}
