package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.pool.WidgetLocaleColumn;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0080\b\u0018\u0000  2\u00020\u0001:\u0001\u0018B=\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b \u0010\u001fR\u0011\u0010\"\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001c\u0010!¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/p5h;", "", "", "Lcom/oplus/aiunit/vision/egl;", "languages", "", "", "textsByPackKey", "Lcom/heytap/facekit/converter/context/pool/WidgetLocaleColumn;", "widgetColumnByPackKey", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V", "packKey", "e", "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "Ljava/util/Map;", "getTextsByPackKey", "()Ljava/util/Map;", "d", "()Z", "hasRootNameRow", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.p5h, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class RootNameLocaleTable {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final RootNameLocaleTable e = new RootNameLocaleTable(CollectionsKt.emptyList(), MapsKt.emptyMap(), MapsKt.emptyMap());

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<StrBinLanguageSpec> languages;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> textsByPackKey;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, WidgetLocaleColumn> widgetColumnByPackKey;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u0012*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/p5h$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/nvo;", "manifest", "Lcom/oplus/aiunit/vision/p5h;", "b", "(Lcom/oplus/aiunit/vision/nvo;)Lcom/oplus/aiunit/vision/p5h;", "", "Lcom/oplus/aiunit/vision/cra;", "entries", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Lcom/oplus/aiunit/vision/p5h;", "Lcom/oplus/aiunit/vision/lza;", "d", "(Lcom/oplus/aiunit/vision/nvo;)Lcom/oplus/aiunit/vision/lza;", "Lkotlinx/serialization/json/JsonObject;", "", "key", "e", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;", "EMPTY", "Lcom/oplus/aiunit/vision/p5h;", "c", "()Lcom/oplus/aiunit/vision/p5h;", "METHOD_FROM_LANGUAGE", "Ljava/lang/String;", "METHOD_FROM_MANIFEST", "SITE", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRootNameLocaleTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootNameLocaleTable.kt\ncom/heytap/facekit/packageBin/font/RootNameLocaleTable$Companion\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n483#2,7:144\n1#3:151\n*S KotlinDebug\n*F\n+ 1 RootNameLocaleTable.kt\ncom/heytap/facekit/packageBin/font/RootNameLocaleTable$Companion\n*L\n75#1:144,7\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.p5h$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RootNameLocaleTable a(@NotNull List<LanguageWatchFaceNameEntry> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            if (entries.isEmpty()) {
                return c();
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (LanguageWatchFaceNameEntry languageWatchFaceNameEntry : entries) {
                String strD = languageWatchFaceNameEntry.d();
                if (linkedHashSet.add(strD)) {
                    arrayList.add(new StrBinLanguageSpec(strD, languageWatchFaceNameEntry.getIndex()));
                    String string = StringsKt.trim((CharSequence) languageWatchFaceNameEntry.getText()).toString();
                    if (string.length() > 0) {
                        linkedHashMap.put(strD, string);
                    }
                } else {
                    td7.h(td7.a, "RootNameLocaleTable", "fromLanguageEntries", "duplicate packKey=" + strD + " at Language[" + languageWatchFaceNameEntry.getIndex() + "]; keep first", null, null, 24, null);
                }
            }
            return new RootNameLocaleTable(arrayList, linkedHashMap, dra.a.a(entries));
        }

        @NotNull
        public final RootNameLocaleTable b(@NotNull WatchFaceManifest manifest) {
            Map mapEmptyMap;
            Intrinsics.checkNotNullParameter(manifest, "manifest");
            List listListOf = CollectionsKt.listOf((Object[]) new StrBinLanguageSpec[]{new StrBinLanguageSpec("cn0", 0), new StrBinLanguageSpec("cn1", 1), new StrBinLanguageSpec("cn2", 2), new StrBinLanguageSpec("en", 3)});
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("cn0", WidgetLocaleColumn.ZH_CN), TuplesKt.to("cn1", WidgetLocaleColumn.ZH_TW), TuplesKt.to("cn2", WidgetLocaleColumn.ZH_HK), TuplesKt.to("en", WidgetLocaleColumn.EN));
            LocalizedText localizedTextD = d(manifest);
            if (localizedTextD == null) {
                mapEmptyMap = MapsKt.emptyMap();
            } else {
                LinkedHashMap linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(TuplesKt.to("cn0", localizedTextD.getCn()), TuplesKt.to("cn1", localizedTextD.getTw()), TuplesKt.to("cn2", localizedTextD.getHk()), TuplesKt.to("en", localizedTextD.getEn()));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMapLinkedMapOf.entrySet()) {
                    if (!StringsKt.isBlank((String) entry.getValue())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                mapEmptyMap = linkedHashMap;
            }
            td7.b(td7.a, "RootNameLocaleTable", "fromManifestFallback", "manifest fallback languages=4 hasRootName=" + (!mapEmptyMap.isEmpty()), null, 8, null);
            return new RootNameLocaleTable(listListOf, mapEmptyMap, mapMapOf);
        }

        @NotNull
        public final RootNameLocaleTable c() {
            return RootNameLocaleTable.e;
        }

        public final LocalizedText d(WatchFaceManifest manifest) {
            String string = StringsKt.trim((CharSequence) manifest.getName()).toString();
            if (string.length() == 0) {
                return null;
            }
            if (!StringsKt.startsWith$default(string, "@", false, 2, (Object) null)) {
                return new LocalizedText(string, string, string, string);
            }
            Object obj = manifest.getStrings().get((Object) StringsKt.removePrefix(string, (CharSequence) "@"));
            JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
            if (jsonObject == null) {
                return new LocalizedText(string, string, string, string);
            }
            String strE = e(jsonObject, "zh_CN");
            if (strE == null) {
                strE = "";
            }
            if (strE.length() != 0) {
                string = strE;
            }
            String strE2 = e(jsonObject, "en");
            if (strE2 == null) {
                strE2 = "";
            }
            if (strE2.length() == 0) {
                strE2 = string;
            }
            String strE3 = e(jsonObject, "zh_HK");
            if (strE3 == null) {
                strE3 = "";
            }
            if (strE3.length() == 0) {
                strE3 = string;
            }
            String strE4 = e(jsonObject, "zh_TW");
            String str = strE4 != null ? strE4 : "";
            if (str.length() == 0) {
                str = string;
            }
            return new LocalizedText(string, strE2, strE3, str);
        }

        public final String e(JsonObject jsonObject, String str) {
            Object obj = jsonObject.get((Object) str);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive == null) {
                return null;
            }
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RootNameLocaleTable(@NotNull List<StrBinLanguageSpec> languages, @NotNull Map<String, String> textsByPackKey, @NotNull Map<String, ? extends WidgetLocaleColumn> widgetColumnByPackKey) {
        Intrinsics.checkNotNullParameter(languages, "languages");
        Intrinsics.checkNotNullParameter(textsByPackKey, "textsByPackKey");
        Intrinsics.checkNotNullParameter(widgetColumnByPackKey, "widgetColumnByPackKey");
        this.languages = languages;
        this.textsByPackKey = textsByPackKey;
        this.widgetColumnByPackKey = widgetColumnByPackKey;
    }

    public final boolean b() {
        return !this.textsByPackKey.isEmpty();
    }

    @NotNull
    public final List<StrBinLanguageSpec> c() {
        return this.languages;
    }

    @NotNull
    public final Map<String, WidgetLocaleColumn> d() {
        return this.widgetColumnByPackKey;
    }

    @NotNull
    public final String e(@NotNull String packKey) {
        Intrinsics.checkNotNullParameter(packKey, "packKey");
        String str = this.textsByPackKey.get(packKey);
        return str == null ? "" : str;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RootNameLocaleTable)) {
            return false;
        }
        RootNameLocaleTable rootNameLocaleTable = (RootNameLocaleTable) other;
        return Intrinsics.areEqual(this.languages, rootNameLocaleTable.languages) && Intrinsics.areEqual(this.textsByPackKey, rootNameLocaleTable.textsByPackKey) && Intrinsics.areEqual(this.widgetColumnByPackKey, rootNameLocaleTable.widgetColumnByPackKey);
    }

    public int hashCode() {
        return (((this.languages.hashCode() * 31) + this.textsByPackKey.hashCode()) * 31) + this.widgetColumnByPackKey.hashCode();
    }

    @NotNull
    public String toString() {
        return "RootNameLocaleTable(languages=" + this.languages + ", textsByPackKey=" + this.textsByPackKey + ", widgetColumnByPackKey=" + this.widgetColumnByPackKey + ")";
    }
}
