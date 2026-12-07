package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/a4a;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/a4a;)Z", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEditorImageTimeColors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorImageTimeColors.kt\ncom/heytap/facekit/api/editor/imagetime/EditorImageTimeColorsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1747#2,3:42\n*S KotlinDebug\n*F\n+ 1 EditorImageTimeColors.kt\ncom/heytap/facekit/api/editor/imagetime/EditorImageTimeColorsKt\n*L\n22#1:42,3\n*E\n"})
/* loaded from: classes8.dex */
public final class zs6 {
    public static final boolean a(@NotNull a4a a4aVar) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(a4aVar, "<this>");
        JsonArray group = a4aVar.getGroup();
        if (group != null && group.isEmpty()) {
            return false;
        }
        for (JsonElement jsonElement : group) {
            JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject == null) {
                zAreEqual = false;
            } else {
                Object obj = jsonObject.get((Object) "attribute");
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                zAreEqual = Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, "TIME");
            }
            if (zAreEqual) {
                return true;
            }
        }
        return false;
    }
}
