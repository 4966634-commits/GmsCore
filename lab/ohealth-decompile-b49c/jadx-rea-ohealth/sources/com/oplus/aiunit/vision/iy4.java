package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.facekit.converter.type.AttributeTable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 *2\u00020\u0001:\u0002+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\u000b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R(\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010%\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010\u0017R\"\u0010)\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0013\u001a\u0004\b'\u0010\u0015\"\u0004\b(\u0010\u0017¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/iy4;", "Lcom/oplus/aiunit/vision/xx4;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "json", "", "layer", "", "k", "(Lkotlinx/serialization/json/JsonObject;I)V", "Lcom/heytap/facekit/converter/type/AttributeTable;", "n", "Lcom/heytap/facekit/converter/type/AttributeTable;", "t", "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "", "o", "Ljava/lang/String;", "y", "()Ljava/lang/String;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;)V", "src", "", "Lcom/oplus/aiunit/vision/iy4$b;", TtmlNode.TAG_P, "Ljava/util/List;", "x", "()Ljava/util/List;", "z", "(Ljava/util/List;)V", "segments", "q", "w", "setLinkageKey", "linkageKey", "r", "v", "setLinkageData", "linkageData", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataLinkageImageElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataLinkageImageElement.kt\ncom/heytap/facekit/manifest/element/data/DataLinkageImageElement\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n1549#2:89\n1620#2,3:90\n*S KotlinDebug\n*F\n+ 1 DataLinkageImageElement.kt\ncom/heytap/facekit/manifest/element/data/DataLinkageImageElement\n*L\n72#1:89\n72#1:90,3\n*E\n"})
/* loaded from: classes8.dex */
public final class iy4 extends xx4 {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.PIC;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public String src = "";

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public List<LinkageSegment> segments = CollectionsKt.emptyList();

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public String linkageKey = "";

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public String linkageData = "";

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/iy4$b;", "", "", "pic", "", "rangeFrom", "rangeTo", "<init>", "(Ljava/lang/String;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "I", "c", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.iy4$b, reason: from toString */
    public static final /* data */ class LinkageSegment {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pic;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int rangeFrom;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int rangeTo;

        public LinkageSegment(@NotNull String pic, int i, int i2) {
            Intrinsics.checkNotNullParameter(pic, "pic");
            this.pic = pic;
            this.rangeFrom = i;
            this.rangeTo = i2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPic() {
            return this.pic;
        }

        /* renamed from: b, reason: from getter */
        public final int getRangeFrom() {
            return this.rangeFrom;
        }

        /* renamed from: c, reason: from getter */
        public final int getRangeTo() {
            return this.rangeTo;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkageSegment)) {
                return false;
            }
            LinkageSegment linkageSegment = (LinkageSegment) other;
            return Intrinsics.areEqual(this.pic, linkageSegment.pic) && this.rangeFrom == linkageSegment.rangeFrom && this.rangeTo == linkageSegment.rangeTo;
        }

        public int hashCode() {
            return (((this.pic.hashCode() * 31) + Integer.hashCode(this.rangeFrom)) * 31) + Integer.hashCode(this.rangeTo);
        }

        @NotNull
        public String toString() {
            return "LinkageSegment(pic=" + this.pic + ", rangeFrom=" + this.rangeFrom + ", rangeTo=" + this.rangeTo + ")";
        }
    }

    public final void A(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.src = str;
    }

    @Override // com.oplus.aiunit.vision.xx4, com.oplus.aiunit.vision.ysh
    public void k(@NotNull JsonObject json, int layer) {
        String content;
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        JsonPrimitive jsonPrimitive3;
        Intrinsics.checkNotNullParameter(json, "json");
        super.k(json, layer);
        Object obj = (JsonElement) json.get("src");
        if (obj instanceof JsonArray) {
            this.src = "";
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                JsonObject jsonObject = JsonElementKt.getJsonObject((JsonElement) it.next());
                JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "pic");
                if (jsonElement == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (content = jsonPrimitive3.getContent()) == null) {
                    content = "";
                }
                JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) "rangeFrom");
                int i = 0;
                int i2 = (jsonElement2 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null) ? 0 : JsonElementKt.getInt(jsonPrimitive2);
                JsonElement jsonElement3 = (JsonElement) jsonObject.get((Object) "rangeTo");
                if (jsonElement3 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3)) != null) {
                    i = JsonElementKt.getInt(jsonPrimitive);
                }
                arrayList.add(new LinkageSegment(content, i2, i));
            }
            this.segments = arrayList;
        } else {
            this.src = eb1.i(json, "src", "");
            this.segments = CollectionsKt.emptyList();
        }
        this.linkageKey = eb1.i(json, "linkageKey", "");
        this.linkageData = eb1.i(json, "linkageData", "");
    }

    @Override // com.oplus.aiunit.vision.xx4
    @NotNull
    /* renamed from: t, reason: from getter */
    public AttributeTable getAttributeTable() {
        return this.attributeTable;
    }

    @NotNull
    /* renamed from: v, reason: from getter */
    public final String getLinkageData() {
        return this.linkageData;
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final String getLinkageKey() {
        return this.linkageKey;
    }

    @NotNull
    public final List<LinkageSegment> x() {
        return this.segments;
    }

    @NotNull
    /* renamed from: y, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    public final void z(@NotNull List<LinkageSegment> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.segments = list;
    }
}
