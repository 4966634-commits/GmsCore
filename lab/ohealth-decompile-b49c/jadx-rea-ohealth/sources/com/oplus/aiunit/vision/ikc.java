package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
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

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00118\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/ikc;", "Lcom/oplus/aiunit/vision/xx4;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "json", "", "layer", "", "k", "(Lkotlinx/serialization/json/JsonObject;I)V", "Lkotlinx/serialization/json/JsonElement;", "value", "", "", "x", "(Lkotlinx/serialization/json/JsonElement;)Ljava/util/List;", "Lcom/heytap/facekit/converter/type/AttributeTable;", "n", "Lcom/heytap/facekit/converter/type/AttributeTable;", "t", "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "o", "Ljava/util/List;", "w", "()Ljava/util/List;", "z", "(Ljava/util/List;)V", "src", TtmlNode.TAG_P, "I", "v", "()I", "y", "(I)V", "spacing", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiImageElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiImageElement.kt\ncom/heytap/facekit/manifest/element/image/MultiImageElement\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1603#2,9:66\n1855#2:75\n1856#2:78\n1612#2:79\n1#3:76\n1#3:77\n*S KotlinDebug\n*F\n+ 1 MultiImageElement.kt\ncom/heytap/facekit/manifest/element/image/MultiImageElement\n*L\n53#1:66,9\n53#1:75\n53#1:78\n53#1:79\n53#1:77\n*E\n"})
/* loaded from: classes8.dex */
public final class ikc extends xx4 {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.PIC;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public List<String> src = CollectionsKt.emptyList();

    /* renamed from: p, reason: from kotlin metadata */
    public int spacing;

    @Override // com.oplus.aiunit.vision.xx4, com.oplus.aiunit.vision.ysh
    public void k(@NotNull JsonObject json, int layer) {
        Intrinsics.checkNotNullParameter(json, "json");
        super.k(json, layer);
        this.src = x((JsonElement) json.get("src"));
        this.spacing = eb1.g(json, "spacing", 0, 2, null);
    }

    @Override // com.oplus.aiunit.vision.xx4
    @NotNull
    /* renamed from: t, reason: from getter */
    public AttributeTable getAttributeTable() {
        return this.attributeTable;
    }

    /* renamed from: v, reason: from getter */
    public final int getSpacing() {
        return this.spacing;
    }

    @NotNull
    public final List<String> w() {
        return this.src;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<String> x(JsonElement value) {
        List<String> listListOf;
        String content;
        if (!(value instanceof JsonArray)) {
            if (!(value instanceof JsonPrimitive)) {
                return CollectionsKt.emptyList();
            }
            String content2 = ((JsonPrimitive) value).getContent();
            String str = StringsKt.isBlank(content2) ? null : content2;
            return (str == null || (listListOf = CollectionsKt.listOf(str)) == null) ? CollectionsKt.emptyList() : listListOf;
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : (Iterable) value) {
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || StringsKt.isBlank(content)) {
                content = null;
            }
            if (content != null) {
                arrayList.add(content);
            }
        }
        return arrayList;
    }

    public final void y(int i) {
        this.spacing = i;
    }

    public final void z(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.src = list;
    }
}
