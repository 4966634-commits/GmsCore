package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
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

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/j09;", "", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "json", "", "key", "", "b", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/util/List;", "stored", "c", "(Ljava/util/List;)Ljava/util/List;", "segmentExplicit", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthStaticFrameLists.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthStaticFrameLists.kt\ncom/heytap/facekit/api/common/HealthStaticFrameLists\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1549#2:55\n1620#2,2:56\n1622#2:59\n1747#2,3:60\n1549#2:63\n1620#2,3:64\n1549#2:67\n1620#2,3:68\n1549#2:71\n1620#2,3:72\n1#3:58\n*S KotlinDebug\n*F\n+ 1 HealthStaticFrameLists.kt\ncom/heytap/facekit/api/common/HealthStaticFrameLists\n*L\n25#1:55\n25#1:56,2\n25#1:59\n35#1:60,3\n40#1:63\n40#1:64,3\n48#1:67\n48#1:68,3\n52#1:71\n52#1:72,3\n*E\n"})
/* loaded from: classes8.dex */
public final class j09 {

    @NotNull
    public static final j09 a = new j09();

    @NotNull
    public final List<String> a(@NotNull List<String> segmentExplicit) {
        Intrinsics.checkNotNullParameter(segmentExplicit, "segmentExplicit");
        List<String> list = segmentExplicit;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            if (str == null) {
                str = "";
            }
            arrayList.add(str);
        }
        return arrayList;
    }

    @NotNull
    public final List<String> b(@NotNull JsonObject json, @NotNull String key) {
        String content;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = json.get((Object) key);
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray, 10));
        for (JsonElement jsonElement : jsonArray) {
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || content.length() <= 0) {
                content = null;
            }
            arrayList.add(content);
        }
        return arrayList;
    }

    @NotNull
    public final List<String> c(@NotNull List<String> stored) {
        Intrinsics.checkNotNullParameter(stored, "stored");
        List<String> list = stored;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            if (str.length() <= 0) {
                str = null;
            }
            arrayList.add(str);
        }
        return arrayList;
    }
}
