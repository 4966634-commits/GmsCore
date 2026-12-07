package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.facekit.converter.type.AttributeTable;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 #2\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003R\u001a\u0010\u0011\u001a\u00020\f8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u00106\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u00108\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u00101\u001a\u0004\b7\u00103\"\u0004\b\u001a\u00105R$\u0010<\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00101\u001a\u0004\b:\u00103\"\u0004\b;\u00105R$\u0010?\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00101\u001a\u0004\b=\u00103\"\u0004\b>\u00105¨\u0006A"}, d2 = {"Lcom/oplus/aiunit/vision/a4a;", "Lcom/oplus/aiunit/vision/xx4;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "json", "", "layer", "", "k", "(Lkotlinx/serialization/json/JsonObject;I)V", "v", "Lcom/heytap/facekit/converter/type/AttributeTable;", "n", "Lcom/heytap/facekit/converter/type/AttributeTable;", "t", "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "o", "Lkotlinx/serialization/json/JsonObject;", "D", "()Lkotlinx/serialization/json/JsonObject;", "L", "(Lkotlinx/serialization/json/JsonObject;)V", "src", TtmlNode.TAG_P, "I", "C", "()I", "K", "(I)V", "spacing", "", "q", "Ljava/lang/String;", "w", "()Ljava/lang/String;", ExifInterface.LONGITUDE_EAST, "(Ljava/lang/String;)V", "align", "Lkotlinx/serialization/json/JsonArray;", "r", "Lkotlinx/serialization/json/JsonArray;", "B", "()Lkotlinx/serialization/json/JsonArray;", "J", "(Lkotlinx/serialization/json/JsonArray;)V", "group", CmcdData.STREAMING_FORMAT_SS, "Ljava/lang/Integer;", "z", "()Ljava/lang/Integer;", "H", "(Ljava/lang/Integer;)V", "aodX", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "aodY", "u", "y", "G", "aodW", "x", UserInfo.SEX_FEMALE, "aodH", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class a4a extends xx4 {

    /* renamed from: p, reason: from kotlin metadata */
    public int spacing;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public Integer aodX;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public Integer aodY;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public Integer aodW;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Integer aodH;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.NONE;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public JsonObject src = new JsonObject(MapsKt.emptyMap());

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public String align = "";

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public JsonArray group = new JsonArray(CollectionsKt.emptyList());

    @Nullable
    /* renamed from: A, reason: from getter */
    public final Integer getAodY() {
        return this.aodY;
    }

    @NotNull
    /* renamed from: B, reason: from getter */
    public final JsonArray getGroup() {
        return this.group;
    }

    /* renamed from: C, reason: from getter */
    public final int getSpacing() {
        return this.spacing;
    }

    @NotNull
    /* renamed from: D, reason: from getter */
    public final JsonObject getSrc() {
        return this.src;
    }

    public final void E(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.align = str;
    }

    public final void F(@Nullable Integer num) {
        this.aodH = num;
    }

    public final void G(@Nullable Integer num) {
        this.aodW = num;
    }

    public final void H(@Nullable Integer num) {
        this.aodX = num;
    }

    public final void I(@Nullable Integer num) {
        this.aodY = num;
    }

    public final void J(@NotNull JsonArray jsonArray) {
        Intrinsics.checkNotNullParameter(jsonArray, "<set-?>");
        this.group = jsonArray;
    }

    public final void K(int i) {
        this.spacing = i;
    }

    public final void L(@NotNull JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "<set-?>");
        this.src = jsonObject;
    }

    @Override // com.oplus.aiunit.vision.xx4, com.oplus.aiunit.vision.ysh
    public void k(@NotNull JsonObject json, int layer) {
        Intrinsics.checkNotNullParameter(json, "json");
        super.k(json, layer);
        Object obj = json.get("src");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject == null) {
            jsonObject = new JsonObject(MapsKt.emptyMap());
        }
        this.src = jsonObject;
        this.spacing = eb1.g(json, "spacing", 0, 2, null);
        this.align = eb1.i(json, "align", "");
        Object obj2 = json.get("group");
        JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (jsonArray == null) {
            jsonArray = new JsonArray(CollectionsKt.emptyList());
        }
        this.group = jsonArray;
        Object obj3 = json.get("aod_x");
        JsonPrimitive jsonPrimitive = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
        this.aodX = jsonPrimitive != null ? JsonElementKt.getIntOrNull(jsonPrimitive) : null;
        Object obj4 = json.get("aod_y");
        JsonPrimitive jsonPrimitive2 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
        this.aodY = jsonPrimitive2 != null ? JsonElementKt.getIntOrNull(jsonPrimitive2) : null;
        Object obj5 = json.get("aod_w");
        JsonPrimitive jsonPrimitive3 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
        this.aodW = jsonPrimitive3 != null ? JsonElementKt.getIntOrNull(jsonPrimitive3) : null;
        Object obj6 = json.get("aod_h");
        JsonPrimitive jsonPrimitive4 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
        this.aodH = jsonPrimitive4 != null ? JsonElementKt.getIntOrNull(jsonPrimitive4) : null;
    }

    @Override // com.oplus.aiunit.vision.xx4
    @NotNull
    /* renamed from: t, reason: from getter */
    public AttributeTable getAttributeTable() {
        return this.attributeTable;
    }

    public final void v() {
        this.aodX = null;
        this.aodY = null;
        this.aodW = null;
        this.aodH = null;
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final String getAlign() {
        return this.align;
    }

    @Nullable
    /* renamed from: x, reason: from getter */
    public final Integer getAodH() {
        return this.aodH;
    }

    @Nullable
    /* renamed from: y, reason: from getter */
    public final Integer getAodW() {
        return this.aodW;
    }

    @Nullable
    /* renamed from: z, reason: from getter */
    public final Integer getAodX() {
        return this.aodX;
    }
}
