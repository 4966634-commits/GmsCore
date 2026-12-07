package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.facekit.converter.type.AttributeTable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 -2\u00020\u0001:\u0002./B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00118\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u00060"}, d2 = {"Lcom/oplus/aiunit/vision/ky4;", "Lcom/oplus/aiunit/vision/xx4;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "json", "", "layer", "", "k", "(Lkotlinx/serialization/json/JsonObject;I)V", "Lkotlinx/serialization/json/JsonArray;", "array", "", "Lcom/oplus/aiunit/vision/ky4$b;", "y", "(Lkotlinx/serialization/json/JsonArray;)Ljava/util/List;", "Lcom/heytap/facekit/converter/type/AttributeTable;", "n", "Lcom/heytap/facekit/converter/type/AttributeTable;", "t", "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "o", "Ljava/util/List;", "w", "()Ljava/util/List;", "B", "(Ljava/util/List;)V", "src", TtmlNode.TAG_P, "I", "v", "()I", "z", "(I)V", "interval", "", "q", "Z", "x", "()Z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Z)V", "isLoop", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataLinkageSequenceFrameElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataLinkageSequenceFrameElement.kt\ncom/heytap/facekit/manifest/element/data/DataLinkageSequenceFrameElement\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1603#2,9:91\n1855#2:100\n1603#2,9:101\n1855#2:110\n1856#2:112\n1612#2:113\n1856#2:115\n1612#2:116\n1#3:111\n1#3:114\n*S KotlinDebug\n*F\n+ 1 DataLinkageSequenceFrameElement.kt\ncom/heytap/facekit/manifest/element/data/DataLinkageSequenceFrameElement\n*L\n80#1:91,9\n80#1:100\n84#1:101,9\n84#1:110\n84#1:112\n84#1:113\n80#1:115\n80#1:116\n84#1:111\n80#1:114\n*E\n"})
/* loaded from: classes8.dex */
public final class ky4 extends xx4 {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.PIC;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public List<SequenceFrameState> src = CollectionsKt.emptyList();

    /* renamed from: p, reason: from kotlin metadata */
    public int interval;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean isLoop;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/ky4$b;", "", "", "dataValue", "", "frames", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ky4$b, reason: from toString */
    public static final /* data */ class SequenceFrameState {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String dataValue;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> frames;

        public SequenceFrameState(@NotNull String dataValue, @NotNull List<String> frames) {
            Intrinsics.checkNotNullParameter(dataValue, "dataValue");
            Intrinsics.checkNotNullParameter(frames, "frames");
            this.dataValue = dataValue;
            this.frames = frames;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDataValue() {
            return this.dataValue;
        }

        @NotNull
        public final List<String> b() {
            return this.frames;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SequenceFrameState)) {
                return false;
            }
            SequenceFrameState sequenceFrameState = (SequenceFrameState) other;
            return Intrinsics.areEqual(this.dataValue, sequenceFrameState.dataValue) && Intrinsics.areEqual(this.frames, sequenceFrameState.frames);
        }

        public int hashCode() {
            return (this.dataValue.hashCode() * 31) + this.frames.hashCode();
        }

        @NotNull
        public String toString() {
            return "SequenceFrameState(dataValue=" + this.dataValue + ", frames=" + this.frames + ")";
        }
    }

    public final void A(boolean z) {
        this.isLoop = z;
    }

    public final void B(@NotNull List<SequenceFrameState> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.src = list;
    }

    @Override // com.oplus.aiunit.vision.xx4, com.oplus.aiunit.vision.ysh
    public void k(@NotNull JsonObject json, int layer) {
        Intrinsics.checkNotNullParameter(json, "json");
        super.k(json, layer);
        Object obj = json.get("src");
        this.src = y(obj instanceof JsonArray ? (JsonArray) obj : null);
        this.interval = eb1.g(json, "interval", 0, 2, null);
        this.isLoop = eb1.c(json, "isLoop", false, 2, null);
    }

    @Override // com.oplus.aiunit.vision.xx4
    @NotNull
    /* renamed from: t, reason: from getter */
    public AttributeTable getAttributeTable() {
        return this.attributeTable;
    }

    /* renamed from: v, reason: from getter */
    public final int getInterval() {
        return this.interval;
    }

    @NotNull
    public final List<SequenceFrameState> w() {
        return this.src;
    }

    /* renamed from: x, reason: from getter */
    public final boolean getIsLoop() {
        return this.isLoop;
    }

    public final List<SequenceFrameState> y(JsonArray array) {
        List listEmptyList;
        if (array == null || array.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : array) {
            SequenceFrameState sequenceFrameState = null;
            JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject != null) {
                String strI = eb1.i(jsonObject, "dataValue", "");
                Object obj = jsonObject.get((Object) "frames");
                JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
                if (jsonArray != null) {
                    listEmptyList = new ArrayList();
                    for (JsonElement jsonElement2 : jsonArray) {
                        JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                        String content = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
                        if (content != null) {
                            listEmptyList.add(content);
                        }
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                sequenceFrameState = new SequenceFrameState(strI, listEmptyList);
            }
            if (sequenceFrameState != null) {
                arrayList.add(sequenceFrameState);
            }
        }
        return arrayList;
    }

    public final void z(int i) {
        this.interval = i;
    }
}
