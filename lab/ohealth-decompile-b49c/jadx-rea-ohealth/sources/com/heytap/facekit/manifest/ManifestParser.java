package com.heytap.facekit.manifest;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.WatchFaceEditColors;
import com.oplus.aiunit.vision.WatchFaceManifest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/heytap/facekit/manifest/ManifestParser;", "", "<init>", "()V", "", "jsonText", "Lcom/oplus/aiunit/vision/nvo;", "b", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/nvo;", "Lcom/oplus/aiunit/vision/kto;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/kto;", "Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/json/Json;", "json", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nManifestParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManifestParser.kt\ncom/heytap/facekit/manifest/ManifestParser\n+ 2 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n123#2:100\n123#2:102\n1#3:101\n*S KotlinDebug\n*F\n+ 1 ManifestParser.kt\ncom/heytap/facekit/manifest/ManifestParser\n*L\n51#1:100\n86#1:102\n*E\n"})
/* loaded from: classes8.dex */
public final class ManifestParser {

    @NotNull
    public static final ManifestParser a = new ManifestParser();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Json json = JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.heytap.facekit.manifest.ManifestParser$json$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
            invoke2(jsonBuilder);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setIgnoreUnknownKeys(true);
            Json.setLenient(true);
        }
    }, 1, null);

    @NotNull
    public final WatchFaceEditColors a(@NotNull String jsonText) {
        Intrinsics.checkNotNullParameter(jsonText, "jsonText");
        Json json2 = json;
        json2.getSerializersModule();
        return (WatchFaceEditColors) json2.decodeFromString(WatchFaceEditColors.INSTANCE.serializer(), jsonText);
    }

    @NotNull
    public final WatchFaceManifest b(@NotNull String jsonText) {
        Intrinsics.checkNotNullParameter(jsonText, "jsonText");
        Json json2 = json;
        json2.getSerializersModule();
        return (WatchFaceManifest) json2.decodeFromString(WatchFaceManifest.INSTANCE.serializer(), jsonText);
    }
}
