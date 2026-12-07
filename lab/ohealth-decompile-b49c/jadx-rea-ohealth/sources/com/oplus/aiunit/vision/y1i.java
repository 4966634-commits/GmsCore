package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.AttributeTable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\u000b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/y1i;", "Lcom/oplus/aiunit/vision/h78;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "json", "", "layer", "", "k", "(Lkotlinx/serialization/json/JsonObject;I)V", "Lcom/heytap/facekit/converter/type/AttributeTable;", "r", "Lcom/heytap/facekit/converter/type/AttributeTable;", "t", "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "", "", CmcdData.STREAMING_FORMAT_SS, "Ljava/util/List;", "B", "()Ljava/util/List;", "C", "(Ljava/util/List;)V", "src", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSequenceFrameElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SequenceFrameElement.kt\ncom/heytap/facekit/manifest/element/image/SequenceFrameElement\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1603#2,9:38\n1855#2:47\n1856#2:50\n1612#2:51\n1#3:48\n1#3:49\n*S KotlinDebug\n*F\n+ 1 SequenceFrameElement.kt\ncom/heytap/facekit/manifest/element/image/SequenceFrameElement\n*L\n33#1:38,9\n33#1:47\n33#1:50\n33#1:51\n33#1:49\n*E\n"})
/* loaded from: classes8.dex */
public final class y1i extends h78 {

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.NONE;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public List<String> src = CollectionsKt.emptyList();

    @NotNull
    public final List<String> B() {
        return this.src;
    }

    public final void C(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.src = list;
    }

    @Override // com.oplus.aiunit.vision.h78, com.oplus.aiunit.vision.xx4, com.oplus.aiunit.vision.ysh
    public void k(@NotNull JsonObject json, int layer) {
        List<String> listEmptyList;
        String content;
        Intrinsics.checkNotNullParameter(json, "json");
        super.k(json, layer);
        Object obj = json.get("src");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray != null) {
            listEmptyList = new ArrayList<>();
            for (JsonElement jsonElement : jsonArray) {
                JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || StringsKt.isBlank(content)) {
                    content = null;
                }
                if (content != null) {
                    listEmptyList.add(content);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        this.src = listEmptyList;
    }

    @Override // com.oplus.aiunit.vision.xx4
    @NotNull
    /* renamed from: t, reason: from getter */
    public AttributeTable getAttributeTable() {
        return this.attributeTable;
    }
}
