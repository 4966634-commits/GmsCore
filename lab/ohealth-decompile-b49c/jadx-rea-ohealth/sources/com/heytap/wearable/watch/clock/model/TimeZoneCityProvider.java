package com.heytap.wearable.watch.clock.model;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.icu.text.Transliterator;
import android.os.Looper;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.reflect.TypeToken;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.base.switchManager.SwitchBean;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.network.core.BaseResponse;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.o75;
import com.oplus.aiunit.vision.pm7;
import com.oplus.aiunit.vision.syl;
import com.platform.account.webview.constant.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\"\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\tJ)\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\tJ\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\tJ%\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b'\u0010&J!\u0010*\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\"2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u0004\u0018\u00010\f2\u0006\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020(2\u0006\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020$H\u0003¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b5\u0010\u001bJ'\u00109\u001a\u00020\f2\u0006\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\f2\u0006\u00108\u001a\u00020\fH\u0002¢\u0006\u0004\b9\u0010:J)\u0010=\u001a\u0004\u0018\u00010\u00072\u0006\u0010<\u001a\u00020;2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u00108\u001a\u00020\fH\u0002¢\u0006\u0004\b=\u0010>J'\u0010A\u001a\u00020\f2\u0006\u00107\u001a\u00020\f2\u0006\u0010?\u001a\u00020\f2\u0006\u0010@\u001a\u00020\fH\u0002¢\u0006\u0004\bA\u0010:J\u0017\u0010B\u001a\u00020(2\u0006\u0010@\u001a\u00020\fH\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u00102\u0006\u0010@\u001a\u00020\fH\u0002¢\u0006\u0004\bD\u0010ER\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020\f0F8\u0006¢\u0006\f\n\u0004\b\u001a\u0010G\u001a\u0004\bH\u0010I¨\u0006K"}, d2 = {"Lcom/heytap/wearable/watch/clock/model/TimeZoneCityProvider;", "", "<init>", "()V", "Ljava/util/Locale;", CityBean.LOCALE, "", "Lcom/heytap/wearable/watch/clock/model/TimeZoneCityItem;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/Locale;)Ljava/util/List;", "t", "allCities", "", "keyword", "x", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "", "cityId", CmcdData.STREAM_TYPE_LIVE, "(ILjava/util/Locale;)Lcom/heytap/wearable/watch/clock/model/TimeZoneCityItem;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "k", "cities", "", "w", "(Ljava/util/Locale;Ljava/util/List;)V", "b", "(Ljava/util/Locale;)Ljava/lang/String;", "offsetMillis", CmcdData.STREAMING_FORMAT_HLS, "(I)Ljava/lang/String;", "name", "n", "(Ljava/lang/String;Ljava/util/Locale;)Ljava/lang/String;", "Landroid/content/Context;", "context", "Ljava/io/File;", "e", "(Landroid/content/Context;)Ljava/io/File;", "f", "", "allowNetworkUpdate", "g", "(Landroid/content/Context;Z)Ljava/io/File;", CmcdData.STREAMING_FORMAT_SS, "()Ljava/lang/String;", DBTableConstants.BreathRateTable.CONFIG, "q", "(Ljava/lang/String;)Ljava/lang/String;", Constants.KEY_WEB_URL, "targetFile", "d", "(Ljava/lang/String;Ljava/io/File;)Z", "o", "dbFirstLetter", "cityName", "dbLocale", TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/database/sqlite/SQLiteDatabase;", "db", "r", "(Landroid/database/sqlite/SQLiteDatabase;ILjava/lang/String;)Lcom/heytap/wearable/watch/clock/model/TimeZoneCityItem;", "countryName", "timezoneId", "c", "y", "(Ljava/lang/String;)Z", "v", "(Ljava/lang/String;)I", "", "Ljava/util/Set;", "getLANGUAGES", "()Ljava/util/Set;", "LANGUAGES", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeZoneCityProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeZoneCityProvider.kt\ncom/heytap/wearable/watch/clock/model/TimeZoneCityProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,426:1\n774#2:427\n865#2,2:428\n1#3:430\n*S KotlinDebug\n*F\n+ 1 TimeZoneCityProvider.kt\ncom/heytap/wearable/watch/clock/model/TimeZoneCityProvider\n*L\n177#1:427\n177#1:428,2\n*E\n"})
/* loaded from: classes7.dex */
public final class TimeZoneCityProvider {

    @NotNull
    public static final TimeZoneCityProvider a = new TimeZoneCityProvider();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> LANGUAGES = SetsKt.setOf((Object[]) new String[]{"ar_EG", "as_IN", "bn_BD", "bo_CN", "fa_IR", "fr_FR", "gu_IN", "hi_IN", "in_ID", "kk_KZ", "km_KH", "kn_IN", "lo_LA", "ml_IN", "mr_IN", "ms_MY", "my_ZG", "my_MM", "ne_NP", "or_IN", "pa_IN", "ru_RU", "si_LK", "sw_KE", "ta_IN", "te_IN", "th_TH", "fil_PH", "ur_PK", "vi_VN", "ko_KR", "ja_JP", "cs_CZ", "ro_RO", "es_ES", "es_MX", "de_DE", "it_IT", "nb_NO", "sv_SE", "nl_NL", "el_GR", "hu_HU", "pl_PL", "pt_BR", "pt_PT", "tr_TR", "ug_CN", "uk_UA", "uz_UZ", "zh_HK", "iw_IL", "sr_RS_#Lat", "de_CH", "zh_CN", "zh_TW", "en_US"});

    public static /* synthetic */ List j(TimeZoneCityProvider timeZoneCityProvider, Locale locale, int i, Object obj) {
        if ((i & 1) != 0) {
            locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        }
        return timeZoneCityProvider.i(locale);
    }

    public static /* synthetic */ TimeZoneCityItem m(TimeZoneCityProvider timeZoneCityProvider, int i, Locale locale, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        }
        return timeZoneCityProvider.l(i, locale);
    }

    public static /* synthetic */ List u(TimeZoneCityProvider timeZoneCityProvider, Locale locale, int i, Object obj) {
        if ((i & 1) != 0) {
            locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        }
        return timeZoneCityProvider.t(locale);
    }

    public final List<TimeZoneCityItem> a(Locale locale) {
        File fileE;
        int i;
        String str;
        String string;
        String string2;
        Context contextA = jf8.a();
        if (contextA != null && (fileE = e(contextA)) != null) {
            String strO = o(locale);
            ArrayList arrayList = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(fileE.getAbsolutePath(), null, 1);
            try {
                Cursor cursorRawQuery = sQLiteDatabaseOpenDatabase.rawQuery("SELECT city_id, timezone_id, name, country, first_letter\nFROM all_cities\nWHERE locale = ?\n  AND flag2 = 0\n  AND (\n        city_id = 672\n        OR (country IS NOT NULL AND TRIM(country) != '')\n  )\nORDER BY\n    CASE\n        WHEN UPPER(TRIM(first_letter)) GLOB '[A-Z]' THEN 0\n        ELSE 1\n    END ASC,\n    UPPER(TRIM(first_letter)) ASC,\n    name COLLATE NOCASE ASC", new String[]{strO});
                try {
                    Cursor cursor = cursorRawQuery;
                    int columnIndex = cursor.getColumnIndex("city_id");
                    int columnIndex2 = cursor.getColumnIndex(CityBean.TIMEZONEID);
                    int columnIndex3 = cursor.getColumnIndex("name");
                    int columnIndex4 = cursor.getColumnIndex(AcOpenGetTokenExecutor.COUNTRY_KEY);
                    int columnIndex5 = cursor.getColumnIndex(CityBean.FLETTER);
                    while (cursor.moveToNext()) {
                        if (columnIndex >= 0 && columnIndex2 >= 0 && columnIndex3 >= 0) {
                            int i2 = cursor.getInt(columnIndex);
                            String string3 = cursor.getString(columnIndex2);
                            String str2 = "";
                            String str3 = string3 == null ? "" : string3;
                            String string4 = cursor.getString(columnIndex3);
                            if (string4 == null) {
                                string4 = "";
                            }
                            if (columnIndex4 < 0 || (string2 = cursor.getString(columnIndex4)) == null) {
                                i = columnIndex;
                                str = "";
                            } else {
                                i = columnIndex;
                                str = string2;
                            }
                            TimeZoneCityProvider timeZoneCityProvider = a;
                            String strC = timeZoneCityProvider.c(string4, str, str3);
                            if (StringsKt.isBlank(str3) || StringsKt.isBlank(string4) || !linkedHashSet.add(Integer.valueOf(i2))) {
                                columnIndex = i;
                            } else {
                                int iV = timeZoneCityProvider.v(str3);
                                if (columnIndex5 >= 0 && (string = cursor.getString(columnIndex5)) != null) {
                                    str2 = string;
                                }
                                arrayList.add(new TimeZoneCityItem(i2, str3, strC, timeZoneCityProvider.h(iV * 1000), iV, timeZoneCityProvider.p(str2, strC, strO)));
                                columnIndex = i;
                                cursor = cursor;
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursorRawQuery, null);
                    CloseableKt.closeFinally(sQLiteDatabaseOpenDatabase, null);
                    return arrayList;
                } finally {
                }
            } finally {
            }
        }
        return CollectionsKt.emptyList();
    }

    public final String b(Locale locale) {
        return "city_list_" + o(locale);
    }

    public final String c(String cityName, String countryName, String timezoneId) {
        String string = StringsKt.trim((CharSequence) cityName).toString();
        String string2 = StringsKt.trim((CharSequence) countryName).toString();
        if (!y(timezoneId) || string2.length() == 0) {
            return string;
        }
        if (!StringsKt.startsWith$default(string, string2 + " ", false, 2, (Object) null)) {
            return string + "(" + string2 + ")";
        }
        return string;
    }

    @SuppressLint({"CheckResult"})
    public final boolean d(String url, File targetFile) {
        File file = new File(targetFile.getParentFile(), "cities.tmp");
        try {
            pm7 pm7VarK = pm7.k();
            String parent = file.getParent();
            if (parent == null) {
                return false;
            }
            pm7VarK.i(url, parent, file.getName()).e();
            if (targetFile.exists()) {
                targetFile.delete();
            }
            if (!file.renameTo(targetFile)) {
                FilesKt.copyTo$default(file, targetFile, true, 0, 4, null);
                file.delete();
            }
            o75.c("TimeZoneCityProvider", "downloadDbFile: success");
            return true;
        } catch (Exception e) {
            o75.b("TimeZoneCityProvider", "download city db  error: " + e.getMessage());
            if (file.exists()) {
                file.delete();
            }
            return false;
        }
    }

    public final File e(Context context) {
        return g(context, true);
    }

    public final File f(Context context) {
        return g(context, false);
    }

    public final File g(Context context, boolean allowNetworkUpdate) {
        String str = "";
        File file = new File(context.getFilesDir(), "cities.db");
        boolean zAreEqual = Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper());
        if (allowNetworkUpdate && !zAreEqual) {
            try {
                String strS = s();
                if (strS != null && !StringsKt.isBlank(strS)) {
                    String strU = hnh.m("third_world_clock_city_db_meta").u("db_url", "");
                    if (strU != null) {
                        str = strU;
                    }
                    if (!file.exists() || !file.isFile() || !Intrinsics.areEqual(str, strS)) {
                        if (d(strS, file)) {
                            hnh.m("third_world_clock_city_db_meta").B("db_url", strS);
                        }
                    }
                }
            } catch (Exception e) {
                o75.b("TimeZoneCityProvider", "ensureDbFile error: " + e.getMessage());
                if (file.exists() && file.isFile()) {
                    return file;
                }
                return null;
            }
        }
        if (file.exists()) {
            if (file.isFile()) {
                return file;
            }
        }
        return null;
    }

    public final String h(int offsetMillis) {
        int i = offsetMillis / 60000;
        int i2 = i / 60;
        int iAbs = Math.abs(i % 60);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "GMT%+03d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(iAbs)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final List<TimeZoneCityItem> i(@NotNull Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        List<TimeZoneCityItem> listK = k(locale);
        if (!listK.isEmpty()) {
            o75.c("TimeZoneCityProvider", "getAllCities: from cache");
            return listK;
        }
        List<TimeZoneCityItem> listA = a(locale);
        if (!listA.isEmpty()) {
            w(locale, listA);
        }
        return listA;
    }

    public final List<TimeZoneCityItem> k(Locale locale) {
        String strU = hnh.m("third_world_clock_city_cache").u(b(locale), "");
        if (strU == null || StringsKt.isBlank(strU)) {
            return CollectionsKt.emptyList();
        }
        try {
            List<TimeZoneCityItem> list = (List) GsonUtil.b(strU, new TypeToken<List<? extends TimeZoneCityItem>>() { // from class: com.heytap.wearable.watch.clock.model.TimeZoneCityProvider$getCachedCities$type$1
            }.getType());
            return list == null ? CollectionsKt.emptyList() : list;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }

    @Nullable
    public final TimeZoneCityItem l(int cityId, @NotNull Locale locale) {
        Context contextA;
        File fileF;
        Intrinsics.checkNotNullParameter(locale, "locale");
        if (cityId <= 0 || (contextA = jf8.a()) == null || (fileF = f(contextA)) == null) {
            return null;
        }
        String strO = o(locale);
        List<String> listListOf = Intrinsics.areEqual(strO, "en_US") ? CollectionsKt.listOf("en_US") : CollectionsKt.listOf((Object[]) new String[]{strO, "en_US"});
        SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(fileF.getAbsolutePath(), null, 1);
        try {
            for (String str : listListOf) {
                TimeZoneCityProvider timeZoneCityProvider = a;
                Intrinsics.checkNotNull(sQLiteDatabaseOpenDatabase);
                TimeZoneCityItem timeZoneCityItemR = timeZoneCityProvider.r(sQLiteDatabaseOpenDatabase, cityId, str);
                if (timeZoneCityItemR != null) {
                    CloseableKt.closeFinally(sQLiteDatabaseOpenDatabase, null);
                    return timeZoneCityItemR;
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(sQLiteDatabaseOpenDatabase, null);
            return null;
        } finally {
        }
    }

    public final String n(String name, Locale locale) {
        if (name.length() == 0) {
            return "#";
        }
        if (!Intrinsics.areEqual(locale.getLanguage(), "zh")) {
            char cFirst = StringsKt.first(name);
            return Character.isLetter(cFirst) ? String.valueOf(Character.toUpperCase(cFirst)) : "#";
        }
        try {
            String strTransliterate = Transliterator.getInstance("Han-Latin/Names; Latin-ASCII; Any-Upper").transliterate(name);
            Intrinsics.checkNotNull(strTransliterate);
            Character chFirstOrNull = StringsKt.firstOrNull(strTransliterate);
            if (chFirstOrNull != null) {
                char cCharValue = chFirstOrNull.charValue();
                if (Character.isLetter(cCharValue)) {
                    return String.valueOf(Character.toUpperCase(cCharValue));
                }
            }
            return "#";
        } catch (Exception unused) {
            char cFirst2 = StringsKt.first(name);
            return Character.isLetter(cFirst2) ? String.valueOf(Character.toUpperCase(cFirst2)) : "#";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String o(Locale locale) {
        String string = locale.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Set<String> set = LANGUAGES;
        if (!set.contains(string)) {
            String country = locale.getCountry();
            Intrinsics.checkNotNull(country);
            if (country.length() > 0) {
                string = locale.getLanguage() + "_" + country;
                if (!set.contains(string)) {
                    string = "en_US";
                }
            }
        }
        o75.c("TimeZoneCityProvider", "mapLocaleForDb: locale=" + locale + ", dbLocale=" + string);
        return string;
    }

    public final String p(String dbFirstLetter, String cityName, String dbLocale) {
        String string = StringsKt.trim((CharSequence) dbFirstLetter).toString();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = string.toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (upperCase.length() == 1 && Character.isLetter(upperCase.charAt(0))) {
            return upperCase;
        }
        if (StringsKt.startsWith$default(dbLocale, "zh", false, 2, (Object) null)) {
            Locale CHINESE = Locale.CHINESE;
            Intrinsics.checkNotNullExpressionValue(CHINESE, "CHINESE");
            return n(cityName, CHINESE);
        }
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        return n(cityName, ENGLISH);
    }

    public final String q(String config) {
        String str;
        String string;
        if (StringsKt.isBlank(config)) {
            o75.b("TimeZoneCityProvider", "parseDbUrlFromConfig config=blank");
            return null;
        }
        if (StringsKt.startsWith(config, "http://", true) || StringsKt.startsWith(config, "https://", true)) {
            return config;
        }
        try {
            Map map = (Map) GsonUtil.b(config, new TypeToken<Map<String, ? extends String>>() { // from class: com.heytap.wearable.watch.clock.model.TimeZoneCityProvider$parseDbUrlFromConfig$mapType$1
            }.getType());
            if (map == null || (str = (String) map.get("db")) == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) {
                return null;
            }
            if (StringsKt.isBlank(string)) {
                return null;
            }
            return string;
        } catch (Exception e) {
            o75.b("TimeZoneCityProvider", "parseDbUrlFromConfig error: " + e.getMessage());
            return null;
        }
    }

    public final TimeZoneCityItem r(SQLiteDatabase db, int cityId, String dbLocale) {
        Cursor cursorRawQuery = db.rawQuery("SELECT city_id, timezone_id, name, country, first_letter\nFROM all_cities\nWHERE city_id = ?\n  AND locale = ?\n  AND flag2 = 0\n  AND (\n        city_id = 672\n        OR (country IS NOT NULL AND TRIM(country) != '')\n  )\nLIMIT 1", new String[]{String.valueOf(cityId), dbLocale});
        try {
            Cursor cursor = cursorRawQuery;
            if (!cursor.moveToFirst()) {
                CloseableKt.closeFinally(cursorRawQuery, null);
                return null;
            }
            String string = cursor.getString(cursor.getColumnIndexOrThrow(CityBean.TIMEZONEID));
            String str = "";
            String str2 = string == null ? "" : string;
            String string2 = cursor.getString(cursor.getColumnIndexOrThrow("name"));
            if (string2 == null) {
                string2 = "";
            }
            String string3 = cursor.getString(cursor.getColumnIndexOrThrow(AcOpenGetTokenExecutor.COUNTRY_KEY));
            if (string3 == null) {
                string3 = "";
            }
            if (!StringsKt.isBlank(str2) && !StringsKt.isBlank(string2)) {
                TimeZoneCityProvider timeZoneCityProvider = a;
                String strC = timeZoneCityProvider.c(string2, string3, str2);
                int iV = timeZoneCityProvider.v(str2);
                String string4 = cursor.getString(cursor.getColumnIndexOrThrow(CityBean.FLETTER));
                if (string4 != null) {
                    str = string4;
                }
                TimeZoneCityItem timeZoneCityItem = new TimeZoneCityItem(cityId, str2, strC, timeZoneCityProvider.h(iV * 1000), iV, timeZoneCityProvider.p(str, strC, dbLocale));
                CloseableKt.closeFinally(cursorRawQuery, null);
                return timeZoneCityItem;
            }
            CloseableKt.closeFinally(cursorRawQuery, null);
            return null;
        } finally {
        }
    }

    public final String s() {
        try {
            BaseResponse<SwitchBean> baseResponseA = ((syl) k3h.c(syl.class)).e(MapsKt.hashMapOf(TuplesKt.to("switchType", 119))).a();
            Intrinsics.checkNotNullExpressionValue(baseResponseA, "blockingFirst(...)");
            SwitchBean body = baseResponseA.getBody();
            String config = body != null ? body.getConfig() : null;
            if (config == null) {
                config = "";
            }
            return q(StringsKt.trim((CharSequence) config).toString());
        } catch (Exception e) {
            o75.b("TimeZoneCityProvider", "queryDbUrlFromSwitch error: " + e.getMessage());
            return null;
        }
    }

    @Nullable
    public final List<TimeZoneCityItem> t(@NotNull Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        List<TimeZoneCityItem> listA = a(locale);
        if (Intrinsics.areEqual(listA, k(locale))) {
            return null;
        }
        w(locale, listA);
        return listA;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008b, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int v(String timezoneId) {
        MatchResult matchResultMatchEntire;
        if (StringsKt.isBlank(timezoneId)) {
            return 0;
        }
        String string = StringsKt.trim((CharSequence) timezoneId).toString();
        if (!StringsKt.contains$default((CharSequence) string, (CharSequence) "/", false, 2, (Object) null) && (matchResultMatchEntire = new Regex("^GMT([+-])(\\d{1,2})(?::?(\\d{2}))?$", RegexOption.IGNORE_CASE).matchEntire(string)) != null) {
            int i = Intrinsics.areEqual(matchResultMatchEntire.getGroupValues().get(1), "-") ? -1 : 1;
            Integer intOrNull = StringsKt.toIntOrNull(matchResultMatchEntire.getGroupValues().get(2));
            if (intOrNull == null) {
                return 0;
            }
            int iIntValue = intOrNull.intValue();
            Integer intOrNull2 = StringsKt.toIntOrNull(matchResultMatchEntire.getGroupValues().get(3));
            return i * ((iIntValue * 3600) + ((intOrNull2 != null ? intOrNull2.intValue() : 0) * 60));
        }
        return TimeZone.getTimeZone(string).getOffset(System.currentTimeMillis()) / 1000;
    }

    public final void w(Locale locale, List<TimeZoneCityItem> cities) {
        hnh.m("third_world_clock_city_cache").B(b(locale), GsonUtil.e(cities));
        o75.c("TimeZoneCityProvider", "getAllCities: saveCachedCities()");
    }

    @NotNull
    public final List<TimeZoneCityItem> x(@NotNull List<TimeZoneCityItem> allCities, @NotNull String keyword) {
        Intrinsics.checkNotNullParameter(allCities, "allCities");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (StringsKt.isBlank(keyword)) {
            return allCities;
        }
        String lowerCase = keyword.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : allCities) {
            TimeZoneCityItem timeZoneCityItem = (TimeZoneCityItem) obj;
            String cityName = timeZoneCityItem.getCityName();
            Locale locale = Locale.ROOT;
            String lowerCase2 = cityName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (!StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) lowerCase, false, 2, (Object) null)) {
                String lowerCase3 = timeZoneCityItem.getTimezoneId().toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                if (!StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) lowerCase, false, 2, (Object) null)) {
                    String lowerCase4 = timeZoneCityItem.getGmtOffsetDisplay().toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase4, (CharSequence) lowerCase, false, 2, (Object) null)) {
                    }
                }
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public final boolean y(String timezoneId) {
        String string = StringsKt.trim((CharSequence) timezoneId).toString();
        return StringsKt.equals(string, "Asia/Hong_Kong", true) || StringsKt.equals(string, "Asia/Macau", true) || StringsKt.equals(string, "Asia/Taipei", true);
    }
}
