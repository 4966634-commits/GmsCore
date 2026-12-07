package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00112\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u00112\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u0011H\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/bei;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/bei$a;", "entry", "", "j", "(Lcom/oplus/aiunit/vision/bei$a;)V", "", "shareId", "c", "(J)Lcom/oplus/aiunit/vision/bei$a;", "", "deleteDirs", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Z)Ljava/util/List;", "e", "(Lcom/oplus/aiunit/vision/bei$a;)Z", "", "path", "b", "(Ljava/lang/String;)V", "f", "(J)Ljava/lang/String;", "Landroid/content/SharedPreferences;", "prefs", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/SharedPreferences;J)Ljava/lang/String;", "g", "()Landroid/content/SharedPreferences;", "d", "(Landroid/content/SharedPreferences;)Ljava/util/List;", "ids", "k", "(Ljava/util/List;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareLocalResourceStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareLocalResourceStore.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/result/ShareLocalResourceStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,219:1\n1#2:220\n774#3:221\n865#3,2:222\n1869#3,2:224\n774#3:226\n865#3,2:227\n1869#3,2:229\n774#3:231\n865#3,2:232\n1869#3,2:234\n774#3:236\n865#3,2:237\n1869#3,2:239\n*S KotlinDebug\n*F\n+ 1 ShareLocalResourceStore.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/result/ShareLocalResourceStore\n*L\n121#1:221\n121#1:222,2\n122#1:224,2\n134#1:226\n134#1:227,2\n143#1:229,2\n158#1:231\n158#1:232,2\n166#1:234,2\n214#1:236\n214#1:237,2\n215#1:239,2\n*E\n"})
/* loaded from: classes2.dex */
public final class bei {

    @NotNull
    public static final bei a = new bei();

    public final synchronized void a(boolean deleteDirs) {
        bei beiVar;
        String strH;
        try {
            SharedPreferences sharedPreferencesG = g();
            if (sharedPreferencesG == null) {
                return;
            }
            List<Long> listD = d(sharedPreferencesG);
            Iterator<T> it = listD.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                if (deleteDirs && (strH = (beiVar = a).h(sharedPreferencesG, jLongValue)) != null) {
                    beiVar.b(strH);
                }
                sharedPreferencesG.edit().remove(a.f(jLongValue)).apply();
            }
            sharedPreferencesG.edit().remove("share_ids").apply();
            hnp.d("ShareLocalResourceStore", "clearAll count=" + listD.size());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b(String path) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            File file = new File(path);
            if (file.isDirectory()) {
                ep7.a.h(file);
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("ShareLocalResourceStore", "delete dir failed path=" + path + ": " + thM4892exceptionOrNullimpl.getMessage());
        }
    }

    @Nullable
    public final Entry c(long shareId) {
        SharedPreferences sharedPreferencesG;
        String string;
        if (shareId > 0 && (sharedPreferencesG = g()) != null && (string = sharedPreferencesG.getString(f(shareId), null)) != null) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                String strOptString = jSONObject.optString("overrideRootDir");
                String str = "";
                if (strOptString == null) {
                    strOptString = "";
                }
                if (StringsKt.isBlank(strOptString)) {
                    return null;
                }
                String strOptString2 = jSONObject.optString("accountKey");
                Intrinsics.checkNotNull(strOptString2);
                String str2 = !StringsKt.isBlank(strOptString2) ? strOptString2 : null;
                s9i s9iVar = s9i.a;
                String strB = s9iVar.b();
                if (s9iVar.c(strB) && str2 != null && !Intrinsics.areEqual(str2, strB)) {
                    return null;
                }
                String strOptString3 = jSONObject.optString("packageName");
                if (strOptString3 != null) {
                    str = strOptString3;
                }
                String strOptString4 = jSONObject.optString("templateId");
                Intrinsics.checkNotNull(strOptString4);
                if (StringsKt.isBlank(strOptString4)) {
                    strOptString4 = null;
                }
                String strOptString5 = jSONObject.optString("configFileName");
                if (StringsKt.isBlank(strOptString5)) {
                    strOptString5 = "template.json";
                }
                Intrinsics.checkNotNullExpressionValue(strOptString5, "ifBlank(...)");
                return new Entry(shareId, strOptString, str, strOptString4, strOptString5, jSONObject.optLong("savedAt", 0L), jSONObject.optBoolean("perShareDir", false), str2);
            } catch (Exception e) {
                hnp.g("ShareLocalResourceStore", "get parse failed shareId=" + shareId + ": " + e.getMessage());
            }
        }
        return null;
    }

    public final List<Long> d(SharedPreferences prefs) {
        Object objM4889constructorimpl;
        String string = prefs.getString("share_ids", null);
        if (string == null) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONArray jSONArray = new JSONArray(string);
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Long lValueOf = Long.valueOf(jSONArray.optLong(i));
                if (lValueOf.longValue() <= 0) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    listCreateListBuilder.add(Long.valueOf(lValueOf.longValue()));
                }
            }
            objM4889constructorimpl = Result.m4889constructorimpl(CollectionsKt.build(listCreateListBuilder));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = listEmptyList;
        }
        return (List) objM4889constructorimpl;
    }

    public final boolean e(@Nullable Entry entry) {
        if (entry == null || !entry.getPerShareDir()) {
            return false;
        }
        String overrideRootDir = entry.getOverrideRootDir();
        if (StringsKt.isBlank(overrideRootDir)) {
            overrideRootDir = null;
        }
        if (overrideRootDir == null) {
            return false;
        }
        return new File(overrideRootDir).isDirectory();
    }

    public final String f(long shareId) {
        return String.valueOf(shareId);
    }

    public final SharedPreferences g() {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(jf8.a().getSharedPreferences("wf_share_local_resource", 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        return (SharedPreferences) objM4889constructorimpl;
    }

    public final String h(SharedPreferences prefs, long shareId) {
        Object objM4889constructorimpl;
        String string = prefs.getString(f(shareId), null);
        if (string == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(new JSONObject(string).optString("overrideRootDir"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        String str = (String) objM4889constructorimpl;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    @NotNull
    public final synchronized List<Long> i(boolean deleteDirs) {
        bei beiVar;
        String strH;
        Object objM4889constructorimpl;
        s9i s9iVar = s9i.a;
        String strB = s9iVar.b();
        if (!s9iVar.c(strB)) {
            return CollectionsKt.emptyList();
        }
        SharedPreferences sharedPreferencesG = g();
        if (sharedPreferencesG == null) {
            return CollectionsKt.emptyList();
        }
        List<Long> listD = d(sharedPreferencesG);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD) {
            Object obj2 = null;
            String string = sharedPreferencesG.getString(a.f(((Number) obj).longValue()), null);
            if (string != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    String strOptString = new JSONObject(string).optString("accountKey");
                    Intrinsics.checkNotNull(strOptString);
                    if (StringsKt.isBlank(strOptString)) {
                        strOptString = null;
                    }
                    objM4889constructorimpl = Result.m4889constructorimpl(strOptString);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                if (!Result.m4895isFailureimpl(objM4889constructorimpl)) {
                    obj2 = objM4889constructorimpl;
                }
                String str = (String) obj2;
                if (str == null || !Intrinsics.areEqual(str, strB)) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (deleteDirs && (strH = (beiVar = a).h(sharedPreferencesG, jLongValue)) != null) {
                beiVar.b(strH);
            }
            sharedPreferencesG.edit().remove(a.f(jLongValue)).apply();
        }
        k(CollectionsKt.minus((Iterable) listD, (Iterable) CollectionsKt.toSet(arrayList)));
        hnp.d("ShareLocalResourceStore", "removeOtherAccounts count=" + arrayList.size());
        return arrayList;
    }

    public final synchronized void j(@NotNull Entry entry) {
        try {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (entry.getShareId() > 0 && !StringsKt.isBlank(entry.getOverrideRootDir())) {
                String accountKey = entry.getAccountKey();
                if (accountKey == null) {
                    accountKey = s9i.a.b();
                }
                if (!s9i.a.c(accountKey)) {
                    hnp.g("ShareLocalResourceStore", "save skipped: account unavailable shareId=" + entry.getShareId());
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("overrideRootDir", entry.getOverrideRootDir());
                jSONObject.put("packageName", entry.getPackageName());
                String templateId = entry.getTemplateId();
                if (templateId == null) {
                    templateId = "";
                }
                jSONObject.put("templateId", templateId);
                jSONObject.put("configFileName", entry.getConfigFileName());
                jSONObject.put("savedAt", entry.getSavedAt());
                jSONObject.put("perShareDir", entry.getPerShareDir());
                jSONObject.put("accountKey", accountKey);
                SharedPreferences sharedPreferencesG = g();
                if (sharedPreferencesG == null) {
                    return;
                }
                sharedPreferencesG.edit().putString(f(entry.getShareId()), jSONObject.toString()).apply();
                k(CollectionsKt.plus((Collection<? extends Long>) d(sharedPreferencesG), Long.valueOf(entry.getShareId())));
                hnp.d("ShareLocalResourceStore", "save shareId=" + entry.getShareId() + " root=" + entry.getOverrideRootDir());
                return;
            }
            hnp.g("ShareLocalResourceStore", "save skipped: invalid entry shareId=" + entry.getShareId());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void k(List<Long> ids) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        ArrayList arrayList = new ArrayList();
        for (Object obj : ids) {
            if (((Number) obj).longValue() > 0) {
                arrayList.add(obj);
            }
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        JSONArray jSONArray = new JSONArray();
        Iterator it = listDistinct.iterator();
        while (it.hasNext()) {
            jSONArray.put(((Number) it.next()).longValue());
        }
        SharedPreferences sharedPreferencesG = g();
        if (sharedPreferencesG == null || (editorEdit = sharedPreferencesG.edit()) == null || (editorPutString = editorEdit.putString("share_ids", jSONArray.toString())) == null) {
            return;
        }
        editorPutString.apply();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001e\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b!\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b \u0010#R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u0017\u0010\u0010¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/bei$a;", "", "", "shareId", "", "overrideRootDir", "packageName", "templateId", "configFileName", "savedAt", "", "perShareDir", "accountKey", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "g", "()J", "b", "Ljava/lang/String;", "c", "d", CmcdData.STREAMING_FORMAT_HLS, "e", "f", "Z", "()Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.bei$a, reason: from toString */
    public static final /* data */ class Entry {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long shareId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String overrideRootDir;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String packageName;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final String templateId;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String configFileName;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final long savedAt;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean perShareDir;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final String accountKey;

        public Entry(long j, @NotNull String overrideRootDir, @NotNull String packageName, @Nullable String str, @NotNull String configFileName, long j2, boolean z, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(overrideRootDir, "overrideRootDir");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(configFileName, "configFileName");
            this.shareId = j;
            this.overrideRootDir = overrideRootDir;
            this.packageName = packageName;
            this.templateId = str;
            this.configFileName = configFileName;
            this.savedAt = j2;
            this.perShareDir = z;
            this.accountKey = str2;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final String getAccountKey() {
            return this.accountKey;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getConfigFileName() {
            return this.configFileName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getOverrideRootDir() {
            return this.overrideRootDir;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getPerShareDir() {
            return this.perShareDir;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return this.shareId == entry.shareId && Intrinsics.areEqual(this.overrideRootDir, entry.overrideRootDir) && Intrinsics.areEqual(this.packageName, entry.packageName) && Intrinsics.areEqual(this.templateId, entry.templateId) && Intrinsics.areEqual(this.configFileName, entry.configFileName) && this.savedAt == entry.savedAt && this.perShareDir == entry.perShareDir && Intrinsics.areEqual(this.accountKey, entry.accountKey);
        }

        /* renamed from: f, reason: from getter */
        public final long getSavedAt() {
            return this.savedAt;
        }

        /* renamed from: g, reason: from getter */
        public final long getShareId() {
            return this.shareId;
        }

        @Nullable
        /* renamed from: h, reason: from getter */
        public final String getTemplateId() {
            return this.templateId;
        }

        public int hashCode() {
            int iHashCode = ((((Long.hashCode(this.shareId) * 31) + this.overrideRootDir.hashCode()) * 31) + this.packageName.hashCode()) * 31;
            String str = this.templateId;
            int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.configFileName.hashCode()) * 31) + Long.hashCode(this.savedAt)) * 31) + Boolean.hashCode(this.perShareDir)) * 31;
            String str2 = this.accountKey;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Entry(shareId=" + this.shareId + ", overrideRootDir=" + this.overrideRootDir + ", packageName=" + this.packageName + ", templateId=" + this.templateId + ", configFileName=" + this.configFileName + ", savedAt=" + this.savedAt + ", perShareDir=" + this.perShareDir + ", accountKey=" + this.accountKey + ")";
        }

        public /* synthetic */ Entry(long j, String str, String str2, String str3, String str4, long j2, boolean z, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, str, str2, str3, str4, (i & 32) != 0 ? System.currentTimeMillis() : j2, (i & 64) != 0 ? false : z, (i & 128) != 0 ? null : str5);
        }
    }
}
