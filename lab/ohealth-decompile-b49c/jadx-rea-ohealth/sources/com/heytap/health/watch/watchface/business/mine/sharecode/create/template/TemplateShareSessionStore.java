package com.heytap.health.watch.watchface.business.mine.sharecode.create.template;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.watch.watchface.business.mine.sharecode.create.template.TemplateShareSessionStore;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.s9i;
import java.lang.reflect.Type;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001*B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010 \u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u0016¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\"2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\u00112\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\"H\u0002¢\u0006\u0004\b&\u0010'R\u001c\u0010,\u001a\n )*\u0004\u0018\u00010(0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010.R\u001c\u00102\u001a\n )*\u0004\u0018\u000100008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00101¨\u00063"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareSessionStore;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "accountKey", "templateId", "packageName", "deviceMac", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareSession;", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareSession;", "session", "", "g", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareSession;)V", "c", "()V", "", "oldShareId", "newShareId", "shareCode", "", "shareStatus", "now", CmcdData.STREAMING_FORMAT_HLS, "(JJLjava/lang/String;IJ)V", "shareId", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(JIJ)V", "", "b", "(Ljava/lang/String;)Ljava/util/List;", "list", "j", "(Ljava/util/List;)V", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/SharedPreferences;", "prefs", "Lcom/google/gson/Gson;", "Lcom/google/gson/Gson;", "gson", "Ljava/lang/reflect/Type;", "Ljava/lang/reflect/Type;", "type", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateShareSessionStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateShareSessionStore.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareSessionStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n295#2,2:211\n827#2:213\n855#2,2:214\n827#2:216\n855#2,2:217\n827#2:219\n855#2,2:220\n827#2:222\n855#2,2:223\n1563#2:225\n1634#2,3:226\n1563#2:229\n1634#2,3:230\n774#2:233\n865#2,2:234\n774#2:236\n865#2,2:237\n774#2:239\n865#2:240\n866#2:242\n1068#2:243\n1#3:241\n*S KotlinDebug\n*F\n+ 1 TemplateShareSessionStore.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareSessionStore\n*L\n62#1:211,2\n76#1:213\n76#1:214,2\n91#1:216\n91#1:217,2\n103#1:219\n103#1:220,2\n114#1:222\n114#1:223,2\n143#1:225\n143#1:226,3\n169#1:229\n169#1:230,3\n187#1:233\n187#1:234,2\n188#1:236\n188#1:237,2\n193#1:239\n193#1:240\n193#1:242\n194#1:243\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateShareSessionStore {
    public static final int e = 8;

    @NotNull
    public static final Object f = new Object();

    /* renamed from: a, reason: from kotlin metadata */
    public final SharedPreferences prefs;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Gson gson;

    /* renamed from: c, reason: from kotlin metadata */
    public final Type type;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 TemplateShareSessionStore.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareSessionStore\n*L\n1#1,328:1\n194#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((TemplateShareSession) t2).getUpdatedAt()), Long.valueOf(((TemplateShareSession) t).getUpdatedAt()));
        }
    }

    public TemplateShareSessionStore(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences("wf_template_share_session", 0);
        this.gson = new Gson();
        this.type = new TypeToken<List<TemplateShareSession>>() { // from class: com.heytap.health.watch.watchface.business.mine.sharecode.create.template.TemplateShareSessionStore$type$1
        }.getType();
    }

    public static final CharSequence f(byte b2) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b2 & 255)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final List<TemplateShareSession> b(String accountKey) {
        Object objM4889constructorimpl;
        String string = this.prefs.getString("sessions", null);
        if (string == null) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl((List) this.gson.fromJson(string, this.type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = (List) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List listFilterNotNull = CollectionsKt.filterNotNull(listEmptyList);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            String packageName = ((TemplateShareSession) obj).getPackageName();
            if (!(packageName == null || StringsKt.isBlank(packageName))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            String accountKey2 = ((TemplateShareSession) obj2).getAccountKey();
            if (accountKey2 == null) {
                accountKey2 = "";
            }
            if (Intrinsics.areEqual(accountKey2, accountKey)) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public final synchronized void c() {
        synchronized (f) {
            s9i s9iVar = s9i.a;
            String strB = s9iVar.b();
            if (s9iVar.c(strB)) {
                j(b(strB));
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Nullable
    public final synchronized TemplateShareSession d(@Nullable String templateId, @NotNull String packageName, @Nullable String deviceMac) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        synchronized (f) {
            try {
                s9i s9iVar = s9i.a;
                String strB = s9iVar.b();
                Object obj = null;
                if (!s9iVar.c(strB)) {
                    return null;
                }
                String strE = e(strB, templateId, packageName, deviceMac);
                Iterator<T> it = b(strB).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    TemplateShareSession templateShareSession = (TemplateShareSession) next;
                    if (Intrinsics.areEqual(e(templateShareSession.getAccountKey(), templateShareSession.getTemplateId(), templateShareSession.getPackageName(), templateShareSession.getDeviceMac()), strE)) {
                        obj = next;
                        break;
                    }
                }
                return (TemplateShareSession) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    public final String e(@Nullable String accountKey, @Nullable String templateId, @NotNull String packageName, @Nullable String deviceMac) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (accountKey == null) {
            accountKey = "";
        }
        if (templateId == null) {
            templateId = packageName;
        }
        if (deviceMac == null) {
            deviceMac = "";
        }
        String str = accountKey + "|" + templateId + "|" + packageName + "|" + deviceMac;
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.oplus.aiunit.vision.y0n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateShareSessionStore.f(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    public final synchronized void g(@NotNull TemplateShareSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        synchronized (f) {
            s9i s9iVar = s9i.a;
            String strB = s9iVar.b();
            if (!s9iVar.c(strB)) {
                hnp.g("TemplateShareSessionStore", "save skipped: account unavailable shareId=" + session.getShareId());
                return;
            }
            TemplateShareSession templateShareSessionCopy$default = TemplateShareSession.copy$default(session, null, null, null, 0L, null, 0, null, 0L, 0L, strB, 511, null);
            List<TemplateShareSession> listB = b(strB);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listB) {
                TemplateShareSession templateShareSession = (TemplateShareSession) obj;
                if (!Intrinsics.areEqual(e(templateShareSession.getAccountKey(), templateShareSession.getTemplateId(), templateShareSession.getPackageName(), templateShareSession.getDeviceMac()), e(strB, templateShareSessionCopy$default.getTemplateId(), templateShareSessionCopy$default.getPackageName(), templateShareSessionCopy$default.getDeviceMac()))) {
                    arrayList.add(obj);
                }
            }
            List<TemplateShareSession> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
            mutableList.add(templateShareSessionCopy$default);
            j(mutableList);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final synchronized void h(long oldShareId, long newShareId, @Nullable String shareCode, int shareStatus, long now) {
        if (oldShareId <= 0 || newShareId <= 0) {
            return;
        }
        synchronized (f) {
            try {
                s9i s9iVar = s9i.a;
                String strB = s9iVar.b();
                if (s9iVar.c(strB)) {
                    List<TemplateShareSession> listB = b(strB);
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
                    boolean z = false;
                    for (TemplateShareSession templateShareSessionCopy$default : listB) {
                        if (templateShareSessionCopy$default.getShareId() == oldShareId) {
                            templateShareSessionCopy$default = TemplateShareSession.copy$default(templateShareSessionCopy$default, null, null, null, newShareId, shareCode == null ? templateShareSessionCopy$default.getShareCode() : shareCode, shareStatus, null, now, now, null, 583, null);
                            z = true;
                        }
                        arrayList.add(templateShareSessionCopy$default);
                    }
                    if (z) {
                        j(arrayList);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void i(long shareId, int shareStatus, long now) {
        if (shareId <= 0) {
            return;
        }
        synchronized (f) {
            try {
                s9i s9iVar = s9i.a;
                String strB = s9iVar.b();
                if (s9iVar.c(strB)) {
                    List<TemplateShareSession> listB = b(strB);
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
                    boolean z = false;
                    for (TemplateShareSession templateShareSessionCopy$default : listB) {
                        if (templateShareSessionCopy$default.getShareId() == shareId && templateShareSessionCopy$default.getShareStatus() != shareStatus) {
                            templateShareSessionCopy$default = TemplateShareSession.copy$default(templateShareSessionCopy$default, null, null, null, 0L, null, shareStatus, null, 0L, now, null, 735, null);
                            z = true;
                        }
                        arrayList.add(templateShareSessionCopy$default);
                    }
                    if (z) {
                        j(arrayList);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(List<TemplateShareSession> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            TemplateShareSession templateShareSession = (TemplateShareSession) obj;
            Long lValueOf = Long.valueOf(templateShareSession.getUpdatedAt());
            if (lValueOf.longValue() <= 0) {
                lValueOf = null;
            }
            if (jCurrentTimeMillis - (lValueOf != null ? lValueOf.longValue() : templateShareSession.getSharedAt()) < 2592000000L) {
                arrayList.add(obj);
            }
        }
        this.prefs.edit().putString("sessions", this.gson.toJson(CollectionsKt.take(CollectionsKt.sortedWith(arrayList, new b()), 20))).apply();
    }
}
