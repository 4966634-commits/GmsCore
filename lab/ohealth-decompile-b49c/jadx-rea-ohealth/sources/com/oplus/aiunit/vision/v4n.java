package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watchface.business.creation.category.template.util.WatchFaceNameLangItem;
import com.heytap.health.watchface.business.creation.category.template.util.WatchFaceNameLangJson;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\tJ!\u0010\u000e\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0015\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0017\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00192\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\u001c\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010#\u001a\u0004\u0018\u00010\u00042\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b#\u0010$R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010&R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010)¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/v4n;", "", "<init>", "()V", "", "templateOutDir", "pkgName", "Ljava/io/File;", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "templateId", "k", "name", "packageResDir", "g", "(Ljava/lang/String;Ljava/io/File;)Ljava/lang/String;", "rootDirPath", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "fallbackName", "appLang", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;)Z", "f", "b", "(Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/heytap/health/watchface/business/creation/category/template/util/WatchFaceNameLangItem;", "items", "preferredName", "d", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "cache", "", "Ljava/util/Map;", "langToJsonName", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateWatchFaceNameHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateWatchFaceNameHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/util/TemplateWatchFaceNameHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,206:1\n1#2:207\n295#3,2:208\n*S KotlinDebug\n*F\n+ 1 TemplateWatchFaceNameHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/util/TemplateWatchFaceNameHelper\n*L\n201#1:208,2\n*E\n"})
/* loaded from: classes2.dex */
public final class v4n {

    @NotNull
    public static final v4n a = new v4n();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, String> cache = new ConcurrentHashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, String> langToJsonName = MapsKt.mapOf(TuplesKt.to("en_US", "en"), TuplesKt.to("en_GB", "en-GB"), TuplesKt.to("zh_CN", "zh-Hans"), TuplesKt.to("zh_HK", "zh-Hant-HK"), TuplesKt.to("zh_TW", "zh-Hant-TW"), TuplesKt.to("ar_EG", "ar"), TuplesKt.to("cs_CZ", "cs"), TuplesKt.to("da_DK", "da"), TuplesKt.to("de_DE", "de"), TuplesKt.to("el_GR", "el"), TuplesKt.to("es_US", "es"), TuplesKt.to("fi_FI", "fi"), TuplesKt.to("fr_FR", "fr"), TuplesKt.to("hi_IN", "hi"), TuplesKt.to("hu_HU", "hu"), TuplesKt.to("in_ID", "id"), TuplesKt.to("it_IT", "it"), TuplesKt.to("iw_IL", "he"), TuplesKt.to("ja_JP", "ja"), TuplesKt.to("ms_MY", "ms"), TuplesKt.to("nb_NO", "nb"), TuplesKt.to("nl_NL", "nl"), TuplesKt.to("pl_PL", "pl"), TuplesKt.to("pt_PT", "pt"), TuplesKt.to("ro_RO", "ro"), TuplesKt.to("ru_RU", "ru"), TuplesKt.to("sk_SK", "sk"), TuplesKt.to("sv_SE", "sv"), TuplesKt.to("th_TH", "th"), TuplesKt.to("tr_TR", "tr"), TuplesKt.to("uk_UA", "uk"), TuplesKt.to("vi_VN", "vi"), TuplesKt.to("en_AU", "en-AU"), TuplesKt.to("en_NZ", "en-NZ"), TuplesKt.to("es_MX", "es-MX"), TuplesKt.to("es_ES", "es"), TuplesKt.to("pt_BR", "pt-BR"), TuplesKt.to("ne_NP", "ne"), TuplesKt.to("my_MM", "my"), TuplesKt.to("bn_BD", "bn"), TuplesKt.to("hr_HR", "hr"), TuplesKt.to("fil_PH", "fil"), TuplesKt.to("en", "en"), TuplesKt.to("zh", "zh-Hans"), TuplesKt.to("ar", "ar"), TuplesKt.to("cs", "cs"), TuplesKt.to("da", "da"), TuplesKt.to("de", "de"), TuplesKt.to("el", "el"), TuplesKt.to("es", "es"), TuplesKt.to("fi", "fi"), TuplesKt.to("fr", "fr"), TuplesKt.to("hi", "hi"), TuplesKt.to("hu", "hu"), TuplesKt.to("in", "id"), TuplesKt.to("id", "id"), TuplesKt.to("it", "it"), TuplesKt.to("iw", "he"), TuplesKt.to("he", "he"), TuplesKt.to("ja", "ja"), TuplesKt.to("ms", "ms"), TuplesKt.to("nb", "nb"), TuplesKt.to("nl", "nl"), TuplesKt.to("pl", "pl"), TuplesKt.to("pt", "pt"), TuplesKt.to("ro", "ro"), TuplesKt.to("ru", "ru"), TuplesKt.to("sk", "sk"), TuplesKt.to("sv", "sv"), TuplesKt.to("th", "th"), TuplesKt.to("tr", "tr"), TuplesKt.to("uk", "uk"), TuplesKt.to("vi", "vi"), TuplesKt.to("ne", "ne"), TuplesKt.to("my", "my"), TuplesKt.to("bn", "bn"), TuplesKt.to("hr", "hr"), TuplesKt.to("fil", "fil"));
    public static final int d = 8;

    public static final String e(List<WatchFaceNameLangItem> list, String str) {
        Object next;
        String text;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((WatchFaceNameLangItem) next).getName(), str)) {
                break;
            }
        }
        WatchFaceNameLangItem watchFaceNameLangItem = (WatchFaceNameLangItem) next;
        if (watchFaceNameLangItem == null || (text = watchFaceNameLangItem.getText()) == null || StringsKt.isBlank(text)) {
            return null;
        }
        return text;
    }

    public final boolean a(@Nullable File packageResDir) {
        return packageResDir != null && new File(packageResDir, "language_watchface_name.json").isFile();
    }

    @Nullable
    public final String b(@NotNull String appLang) {
        String str;
        Intrinsics.checkNotNullParameter(appLang, "appLang");
        String strReplace$default = StringsKt.replace$default(StringsKt.trim((CharSequence) appLang).toString(), Soundex.SILENT_MARKER, '_', false, 4, (Object) null);
        Map<String, String> map = langToJsonName;
        String str2 = map.get(strReplace$default);
        if (str2 != null) {
            return str2;
        }
        String strSubstringBefore = StringsKt.substringBefore(strReplace$default, '_', strReplace$default);
        if (Intrinsics.areEqual(strSubstringBefore, strReplace$default) || (str = map.get(strSubstringBefore)) == null) {
            return null;
        }
        return str;
    }

    @Nullable
    public final File c(@Nullable String templateOutDir, @Nullable String pkgName) {
        if (templateOutDir == null || StringsKt.isBlank(templateOutDir) || pkgName == null || StringsKt.isBlank(pkgName)) {
            return null;
        }
        return new File(templateOutDir, pkgName);
    }

    public final String d(List<WatchFaceNameLangItem> items, String preferredName) {
        String strE;
        List<WatchFaceNameLangItem> list = items;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (preferredName == null || (strE = e(items, preferredName)) == null) ? e(items, "en") : strE;
    }

    public final boolean f(@Nullable File packageResDir) {
        if (packageResDir == null) {
            return false;
        }
        File file = new File(packageResDir, "language_watchface_name.json");
        if (!file.exists()) {
            return true;
        }
        boolean zDelete = file.delete();
        if (!zDelete && file.exists()) {
            hnp.g("TemplateWatchFaceNameHelper", "removeNameJsonIfPresent failed path=" + file.getAbsolutePath());
        }
        return zDelete;
    }

    @NotNull
    public final String g(@Nullable String name, @Nullable File packageResDir) {
        String string = jf8.a().getString(com.heytap.health.watch.watchface.R$string.watch_face_template_wf_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strA = bra.a();
        Intrinsics.checkNotNullExpressionValue(strA, "getLangAndCountry(...)");
        return h(name, packageResDir, string, strA);
    }

    @NotNull
    public final String h(@Nullable String name, @Nullable File packageResDir, @NotNull String fallbackName, @NotNull String appLang) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(fallbackName, "fallbackName");
        Intrinsics.checkNotNullParameter(appLang, "appLang");
        if (name != null && name.length() != 0 && packageResDir != null) {
            String str = name + "|" + appLang + "|" + packageResDir.getAbsolutePath();
            String str2 = cache.get(str);
            if (str2 != null) {
                return str2;
            }
            File file = new File(packageResDir, "language_watchface_name.json");
            if (file.exists() && file.isFile()) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    WatchFaceNameLangJson watchFaceNameLangJson = (WatchFaceNameLangJson) GsonUtil.a(FilesKt.readText$default(file, null, 1, null), WatchFaceNameLangJson.class);
                    String strD = d(watchFaceNameLangJson != null ? watchFaceNameLangJson.getLanguage() : null, b(appLang));
                    if (strD == null) {
                        strD = fallbackName;
                    }
                    objM4889constructorimpl = Result.m4889constructorimpl(strD);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                    hnp.a("TemplateWatchFaceNameHelper", "resolve parse fail pkg=" + name + " err=" + thM4892exceptionOrNullimpl.getMessage());
                    objM4889constructorimpl = fallbackName;
                }
                String str3 = (String) objM4889constructorimpl;
                if (!Intrinsics.areEqual(str3, fallbackName)) {
                    cache.put(str, str3);
                }
                return str3;
            }
        }
        return fallbackName;
    }

    @NotNull
    public final String i(@Nullable String pkgName, @Nullable String rootDirPath) {
        String string = jf8.a().getString(com.heytap.health.watch.watchface.R$string.watch_face_template_wf_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strA = bra.a();
        Intrinsics.checkNotNullExpressionValue(strA, "getLangAndCountry(...)");
        return j(pkgName, rootDirPath, string, strA);
    }

    @NotNull
    public final String j(@Nullable String pkgName, @Nullable String rootDirPath, @NotNull String fallbackName, @NotNull String appLang) {
        Intrinsics.checkNotNullParameter(fallbackName, "fallbackName");
        Intrinsics.checkNotNullParameter(appLang, "appLang");
        return h(pkgName, c(rootDirPath, pkgName), fallbackName, appLang);
    }

    @Nullable
    public final File k(@Nullable String templateOutDir, @Nullable String templateId) {
        if (templateOutDir == null || StringsKt.isBlank(templateOutDir) || templateId == null || StringsKt.isBlank(templateId)) {
            return null;
        }
        return new File(templateOutDir, templateId);
    }
}
