package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Collection;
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

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlinx/serialization/json/JsonObject;", "json", "", "key", "", "b", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/util/List;", "stored", "Lkotlinx/serialization/json/JsonArray;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Lkotlinx/serialization/json/JsonArray;", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthStaticFrameJson.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthStaticFrameJson.kt\ncom/heytap/facekit/manifest/element/HealthStaticFrameJsonKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,31:1\n1549#2:32\n1620#2,3:33\n1726#2,3:36\n1549#2:39\n1620#2,3:40\n*S KotlinDebug\n*F\n+ 1 HealthStaticFrameJson.kt\ncom/heytap/facekit/manifest/element/HealthStaticFrameJsonKt\n*L\n18#1:32\n18#1:33,3\n26#1:36,3\n29#1:39\n29#1:40,3\n*E\n"})
/* loaded from: classes8.dex */
public final class i09 {
    @Nullable
    public static final JsonArray a(@NotNull List<String> stored) {
        Intrinsics.checkNotNullParameter(stored, "stored");
        if (stored.isEmpty()) {
            return null;
        }
        List<String> list = stored;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).length() != 0) {
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(JsonElementKt.JsonPrimitive((String) it2.next()));
                    }
                    return new JsonArray(arrayList);
                }
            }
        }
        return null;
    }

    @NotNull
    public static final List<String> b(@NotNull JsonObject json, @NotNull String key) {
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
            String content = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
            if (content == null) {
                content = "";
            }
            arrayList.add(content);
        }
        return arrayList;
    }
}
