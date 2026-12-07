package com.heytap.facekit.packageBin.font;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import com.oplus.aiunit.vision.LanguageWatchFaceNameEntry;
import com.oplus.aiunit.vision.td7;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u0004\u0018\u00010\u0004*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/heytap/facekit/packageBin/font/LanguageWatchFaceNameLoader;", "", "<init>", "()V", "", "packageResourceRoot", "", "Lcom/oplus/aiunit/vision/cra;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/util/List;", "Lkotlinx/serialization/json/JsonObject;", "key", "b", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;", "Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/json/Json;", "json", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLanguageWatchFaceNameConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageWatchFaceNameConfig.kt\ncom/heytap/facekit/packageBin/font/LanguageWatchFaceNameLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1569#2,11:124\n1864#2,2:135\n1866#2:138\n1580#2:139\n1#3:137\n*S KotlinDebug\n*F\n+ 1 LanguageWatchFaceNameConfig.kt\ncom/heytap/facekit/packageBin/font/LanguageWatchFaceNameLoader\n*L\n92#1:124,11\n92#1:135,2\n92#1:138\n92#1:139\n92#1:137\n*E\n"})
/* loaded from: classes8.dex */
public final class LanguageWatchFaceNameLoader {

    @NotNull
    public static final LanguageWatchFaceNameLoader a = new LanguageWatchFaceNameLoader();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Json json = JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.heytap.facekit.packageBin.font.LanguageWatchFaceNameLoader$json$1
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
    public final List<LanguageWatchFaceNameEntry> a(@NotNull String packageResourceRoot) {
        Object objM4889constructorimpl;
        JsonArray jsonArray;
        LanguageWatchFaceNameEntry languageWatchFaceNameEntry;
        Intrinsics.checkNotNullParameter(packageResourceRoot, "packageResourceRoot");
        if (StringsKt.isBlank(packageResourceRoot)) {
            td7.h(td7.a, "LanguageWatchFaceNameLoader", "load", "packageResourceRoot blank; skip language_watchface_name", null, null, 24, null);
            return CollectionsKt.emptyList();
        }
        String str = StringsKt.trimEnd(packageResourceRoot, '/', AbstractJsonLexerKt.STRING_ESC) + "/language_watchface_name.json";
        if (!PlatformFileIO_androidKt.f(str)) {
            td7.b(td7.a, "LanguageWatchFaceNameLoader", "load", "file missing path=" + str + "; pack will fallback to manifest four-locale StrBin", null, 8, null);
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Object obj = JsonElementKt.getJsonObject(json.parseToJsonElement(PlatformFileIO_androidKt.i(str))).get((Object) "Language");
            jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (jsonArray == null) {
            td7.h(td7.a, "LanguageWatchFaceNameLoader", "load", "Language array missing path=" + str, null, null, 24, null);
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (JsonElement jsonElement : jsonArray) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            JsonElement jsonElement2 = jsonElement;
            JsonObject jsonObject = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
            if (jsonObject == null) {
                languageWatchFaceNameEntry = null;
            } else {
                String strB = b(jsonObject, "item");
                if (strB == null) {
                    strB = "";
                }
                String strB2 = b(jsonObject, "name");
                if (strB2 == null) {
                    strB2 = "";
                }
                String strB3 = b(jsonObject, "output");
                if (strB3 == null) {
                    strB3 = "";
                }
                if (!StringsKt.isBlank(strB) && !StringsKt.isBlank(strB2) && !StringsKt.isBlank(strB3)) {
                    String str2 = "";
                    String str3 = strB;
                    String strB4 = b(jsonObject, "text");
                    if (strB4 != null) {
                        str2 = strB4;
                    }
                    languageWatchFaceNameEntry = new LanguageWatchFaceNameEntry(i, str3, strB2, strB3, str2);
                }
                td7.h(td7.a, "LanguageWatchFaceNameLoader", "load", "skip Language[" + i + "] missing item/name/output path=" + str, null, null, 24, null);
                languageWatchFaceNameEntry = null;
            }
            if (languageWatchFaceNameEntry != null) {
                arrayList.add(languageWatchFaceNameEntry);
            }
            i = i2;
        }
        objM4889constructorimpl = Result.m4889constructorimpl(arrayList);
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            td7.h(td7.a, "LanguageWatchFaceNameLoader", "load", "parse failed path=" + str, thM4892exceptionOrNullimpl, null, 16, null);
            objM4889constructorimpl = CollectionsKt.emptyList();
        }
        return (List) objM4889constructorimpl;
    }

    public final String b(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        return JsonElementKt.getContentOrNull(jsonPrimitive);
    }
}
