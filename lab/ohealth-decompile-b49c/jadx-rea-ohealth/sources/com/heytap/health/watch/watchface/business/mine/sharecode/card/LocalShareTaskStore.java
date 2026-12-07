package com.heytap.health.watch.watchface.business.mine.sharecode.card;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.s9i;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0004\b\u0016\u0010\u0011J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u0011J-\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\b\b\u0002\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0002¢\u0006\u0004\b \u0010!R\u001c\u0010%\u001a\n #*\u0004\u0018\u00010\"0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010$R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010'R\u001c\u0010+\u001a\n #*\u0004\u0018\u00010)0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010*¨\u0006,"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTaskStore;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTask;", "task", "", "g", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTask;)V", "", "shareId", "c", "(J)Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTask;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "Lkotlin/Function1;", "block", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(JLkotlin/jvm/functions/Function1;)V", "b", "", "owner", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Ljava/util/List;", "f", "list", "now", "d", "(Ljava/util/List;J)Ljava/util/List;", "j", "(Ljava/util/List;)V", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "prefs", "Lcom/google/gson/Gson;", "Lcom/google/gson/Gson;", "gson", "Ljava/lang/reflect/Type;", "Ljava/lang/reflect/Type;", "type", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocalShareTaskStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalShareTaskStore.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTaskStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n360#2,7:141\n295#2,2:148\n774#2:150\n865#2,2:151\n774#2:153\n865#2,2:154\n827#2:156\n855#2,2:157\n774#2:159\n865#2,2:160\n827#2:162\n855#2,2:163\n774#2:165\n865#2,2:166\n827#2:168\n855#2,2:169\n774#2:171\n865#2,2:172\n827#2:174\n855#2,2:175\n774#2:177\n865#2,2:178\n774#2:180\n865#2,2:181\n774#2:183\n865#2,2:184\n774#2:187\n865#2,2:188\n774#2:190\n865#2,2:191\n1068#2:193\n1#3:186\n*S KotlinDebug\n*F\n+ 1 LocalShareTaskStore.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTaskStore\n*L\n28#1:141,7\n34#1:148,2\n43#1:150\n43#1:151,2\n47#1:153\n47#1:154,2\n61#1:156\n61#1:157,2\n68#1:159\n68#1:160,2\n70#1:162\n70#1:163,2\n78#1:165\n78#1:166,2\n80#1:168\n80#1:169,2\n89#1:171\n89#1:172,2\n91#1:174\n91#1:175,2\n101#1:177\n101#1:178,2\n103#1:180\n103#1:181,2\n109#1:183\n109#1:184,2\n116#1:187\n116#1:188,2\n120#1:190\n120#1:191,2\n124#1:193\n*E\n"})
/* loaded from: classes2.dex */
public final class LocalShareTaskStore {
    public static final int e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final SharedPreferences prefs;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Gson gson;

    /* renamed from: c, reason: from kotlin metadata */
    public final Type type;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 LocalShareTaskStore.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTaskStore\n*L\n1#1,328:1\n124#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((LocalShareTask) t2).getCreateTimemillis()), Long.valueOf(((LocalShareTask) t).getCreateTimemillis()));
        }
    }

    public LocalShareTaskStore(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences("wf_local_share_tasks", 0);
        this.gson = new Gson();
        this.type = new TypeToken<List<LocalShareTask>>() { // from class: com.heytap.health.watch.watchface.business.mine.sharecode.card.LocalShareTaskStore$type$1
        }.getType();
    }

    public static /* synthetic */ List e(LocalShareTaskStore localShareTaskStore, List list, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return localShareTaskStore.d(list, j);
    }

    @NotNull
    public final synchronized List<LocalShareTask> a() {
        try {
            try {
                s9i s9iVar = s9i.a;
                String strB = s9iVar.b();
                if (!s9iVar.c(strB)) {
                    return CollectionsKt.emptyList();
                }
                List<LocalShareTask> listF = f();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listF) {
                    String accountKey = ((LocalShareTask) obj).getAccountKey();
                    if (accountKey == null) {
                        accountKey = "";
                    }
                    if (Intrinsics.areEqual(accountKey, strB)) {
                        arrayList.add(obj);
                    }
                }
                List<LocalShareTask> listE = e(this, arrayList, 0L, 2, null);
                if (!Intrinsics.areEqual(listE, arrayList)) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listF) {
                        String accountKey2 = ((LocalShareTask) obj2).getAccountKey();
                        if (accountKey2 == null) {
                            accountKey2 = "";
                        }
                        if (!Intrinsics.areEqual(accountKey2, strB)) {
                            arrayList2.add(obj2);
                        }
                    }
                    j(CollectionsKt.plus((Collection) arrayList2, (Iterable) listE));
                }
                return listE;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @NotNull
    public final synchronized List<LocalShareTask> b() throws Throwable {
        LocalShareTaskStore localShareTaskStore;
        try {
            try {
                s9i s9iVar = s9i.a;
                String strB = s9iVar.b();
                if (!s9iVar.c(strB)) {
                    return CollectionsKt.emptyList();
                }
                List<LocalShareTask> listF = f();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listF) {
                    String accountKey = ((LocalShareTask) obj).getAccountKey();
                    if (accountKey == null) {
                        accountKey = "";
                    }
                    if (!Intrinsics.areEqual(accountKey, strB)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    localShareTaskStore = this;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listF) {
                        String accountKey2 = ((LocalShareTask) obj2).getAccountKey();
                        if (accountKey2 == null) {
                            accountKey2 = "";
                        }
                        if (Intrinsics.areEqual(accountKey2, strB)) {
                            arrayList2.add(obj2);
                        }
                    }
                    localShareTaskStore = this;
                    localShareTaskStore.j(e(localShareTaskStore, arrayList2, 0L, 2, null));
                }
                return arrayList;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Nullable
    public final synchronized LocalShareTask c(long shareId) {
        Object next;
        try {
            Iterator<T> it = a().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((LocalShareTask) next).getShareId() == shareId) {
                    break;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (LocalShareTask) next;
    }

    public final List<LocalShareTask> d(List<LocalShareTask> list, long now) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            LocalShareTask localShareTask = (LocalShareTask) obj;
            Long lValueOf = Long.valueOf(localShareTask.getCreatedAt());
            if (lValueOf.longValue() <= 0) {
                lValueOf = null;
            }
            long jLongValue = lValueOf != null ? lValueOf.longValue() : localShareTask.getCreateTimemillis();
            if (jLongValue <= 0 || now - jLongValue < 2592000000L) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.take(CollectionsKt.sortedWith(arrayList, new b()), 50);
    }

    public final List<LocalShareTask> f() {
        Object objM4889constructorimpl;
        String string = this.prefs.getString("tasks", null);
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
            if (((LocalShareTask) obj).getShareId() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final synchronized void g(@NotNull LocalShareTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        s9i s9iVar = s9i.a;
        String strB = s9iVar.b();
        if (!s9iVar.c(strB)) {
            hnp.g("LocalShareTaskStore", "save skipped: account unavailable shareId=" + task.getShareId());
            return;
        }
        List mutableList = CollectionsKt.toMutableList((Collection) h(strB));
        LocalShareTask localShareTaskCopy$default = LocalShareTask.copy$default(task, 0L, null, 0, null, null, null, null, 0, 0L, 0L, null, null, null, 0L, 0L, 0L, false, strB, 131071, null);
        Iterator it = mutableList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((LocalShareTask) it.next()).getShareId() == localShareTaskCopy$default.getShareId()) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            mutableList.set(i, localShareTaskCopy$default);
        } else {
            mutableList.add(localShareTaskCopy$default);
        }
        j(e(this, mutableList, 0L, 2, null));
    }

    public final List<LocalShareTask> h(String owner) {
        List<LocalShareTask> listF = f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            String accountKey = ((LocalShareTask) obj).getAccountKey();
            if (accountKey == null) {
                accountKey = "";
            }
            if (Intrinsics.areEqual(accountKey, owner)) {
                arrayList.add(obj);
            }
        }
        return e(this, arrayList, 0L, 2, null);
    }

    public final synchronized void i(long shareId, @NotNull Function1<? super LocalShareTask, LocalShareTask> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LocalShareTask localShareTaskC = c(shareId);
        if (localShareTaskC == null) {
            return;
        }
        g(block.invoke(localShareTaskC));
    }

    public final void j(List<LocalShareTask> list) {
        this.prefs.edit().putString("tasks", this.gson.toJson(list)).apply();
    }
}
