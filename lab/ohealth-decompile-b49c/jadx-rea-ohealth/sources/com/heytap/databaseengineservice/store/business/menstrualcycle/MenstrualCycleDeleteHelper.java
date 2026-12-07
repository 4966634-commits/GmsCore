package com.heytap.databaseengineservice.store.business.menstrualcycle;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.store.business.menstrualcycle.MenstrualCycleDeleteHelper;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.account.UserDataDeleteRecordRsp;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.jj5;
import com.oplus.aiunit.vision.n2m;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.qm;
import com.oplus.aiunit.vision.wm4;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u0010J\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u0014J\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u0016J!\u0010!\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\bJ\u0019\u0010$\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010*R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010.\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/heytap/databaseengineservice/store/business/menstrualcycle/MenstrualCycleDeleteHelper;", "", "<init>", "()V", "", "ssoid", "", "j", "(Ljava/lang/String;)J", "timestamp", "", "q", "(Ljava/lang/String;J)V", "updateTimestamp", "", "r", "(Ljava/lang/String;J)Z", "ovulaDateAlgorTime", CmcdData.STREAMING_FORMAT_SS, "k", "(Ljava/lang/String;)Z", "c", "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_MANIFEST, "", "f", "(Ljava/lang/String;)I", "watermark", "n", "g", "e", "startTime", "deviceUniqueId", CmcdData.STREAM_TYPE_LIVE, "(JLjava/lang/String;)Z", TtmlNode.TAG_P, "o", "(Ljava/lang/String;)Ljava/lang/Long;", "d", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/concurrent/ConcurrentHashMap;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "watermarkCache", "pendingPurgeWatermark", "Lcom/oplus/aiunit/vision/jj5;", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/jj5;", "deleteService", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualCycleDeleteHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualCycleDeleteHelper.kt\ncom/heytap/databaseengineservice/store/business/menstrualcycle/MenstrualCycleDeleteHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,261:1\n203#1,9:263\n203#1,9:272\n1#2:262\n*S KotlinDebug\n*F\n+ 1 MenstrualCycleDeleteHelper.kt\ncom/heytap/databaseengineservice/store/business/menstrualcycle/MenstrualCycleDeleteHelper\n*L\n170#1:263,9\n187#1:272,9\n*E\n"})
/* loaded from: classes8.dex */
public final class MenstrualCycleDeleteHelper {

    @NotNull
    public static final MenstrualCycleDeleteHelper a = new MenstrualCycleDeleteHelper();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, Long> watermarkCache = new ConcurrentHashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, Long> pendingPurgeWatermark = new ConcurrentHashMap<>();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Lazy deleteService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xvb
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualCycleDeleteHelper.h();
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMenstrualCycleDeleteHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualCycleDeleteHelper.kt\ncom/heytap/databaseengineservice/store/business/menstrualcycle/MenstrualCycleDeleteHelper$runMenstrualDeleteTransaction$1\n+ 2 MenstrualCycleDeleteHelper.kt\ncom/heytap/databaseengineservice/store/business/menstrualcycle/MenstrualCycleDeleteHelper\n*L\n1#1,261:1\n188#2,8:262\n*E\n"})
    public static final class a implements Runnable {
        public final /* synthetic */ AppDatabase i;
        public final /* synthetic */ String j;

        public a(AppDatabase appDatabase, String str) {
            this.i = appDatabase;
            this.j = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AppDatabase appDatabase = this.i;
            Intrinsics.checkNotNull(appDatabase);
            wm4.c("MenstrualCycleDeleteHelper", "deleteAllLocalData cycle:" + appDatabase.f0().j(this.j) + ", symptom:" + appDatabase.g0().j(this.j) + ", ovulation:" + appDatabase.j0().j(this.j));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMenstrualCycleDeleteHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualCycleDeleteHelper.kt\ncom/heytap/databaseengineservice/store/business/menstrualcycle/MenstrualCycleDeleteHelper$runMenstrualDeleteTransaction$1\n+ 2 MenstrualCycleDeleteHelper.kt\ncom/heytap/databaseengineservice/store/business/menstrualcycle/MenstrualCycleDeleteHelper\n*L\n1#1,261:1\n171#2,9:262\n*E\n"})
    public static final class b implements Runnable {
        public final /* synthetic */ AppDatabase i;
        public final /* synthetic */ String j;
        public final /* synthetic */ long k;

        public b(AppDatabase appDatabase, String str, long j) {
            this.i = appDatabase;
            this.j = str;
            this.k = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AppDatabase appDatabase = this.i;
            Intrinsics.checkNotNull(appDatabase);
            int iK = appDatabase.f0().k(this.j, this.k);
            int iK2 = appDatabase.g0().k(this.j, this.k);
            int iK3 = appDatabase.j0().k(this.j, this.k);
            wm4.c("MenstrualCycleDeleteHelper", "purgeStaleLocalData watermark:" + this.k + ", cycle:" + iK + ", symptom:" + iK2 + ", ovulation:" + iK3);
        }
    }

    @JvmStatic
    public static final void c(@NotNull String ssoid) {
        ConcurrentHashMap<String, Long> concurrentHashMap;
        Long lRemove;
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        if (ssoid.length() == 0 || (lRemove = (concurrentHashMap = pendingPurgeWatermark).remove(ssoid)) == null) {
            return;
        }
        long jLongValue = lRemove.longValue();
        if (n(ssoid, jLongValue)) {
            return;
        }
        wm4.b("MenstrualCycleDeleteHelper", "applyPendingPurge failed, re-queue watermark:" + jLongValue);
        concurrentHashMap.putIfAbsent(ssoid, lRemove);
    }

    @JvmStatic
    public static final void e(@NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        n2m.b("MENSTRUAL_CYCLE", CollectionsKt.emptyList(), ssoid);
        n2m.b("MENSTRUAL_CYCLE_SYMPTOM", CollectionsKt.emptyList(), ssoid);
        n2m.b("OVULATION", CollectionsKt.emptyList(), ssoid);
    }

    @JvmStatic
    public static final int f(@NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        if (ssoid.length() == 0) {
            return ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE;
        }
        try {
            if (!Intrinsics.areEqual(qm.a.a(), ssoid) && !nl0.f()) {
                Object objRunBlocking$default = BuildersKt__BuildersKt.runBlocking$default(null, new MenstrualCycleDeleteHelper$deleteAllByScene$deleteResponse$1(null), 1, null);
                Intrinsics.checkNotNull(objRunBlocking$default);
                DBBaseResponse dBBaseResponse = (DBBaseResponse) objRunBlocking$default;
                if (!dBBaseResponse.isSuccess()) {
                    wm4.d("MenstrualCycleDeleteHelper", "deleteAllByScene cloud failed, code:" + dBBaseResponse.getErrorCode());
                    return dBBaseResponse.getErrorCode();
                }
            }
            long jP = a.p(ssoid);
            if (!g(ssoid)) {
                wm4.b("MenstrualCycleDeleteHelper", "deleteAllByScene local delete failed, watermark not saved");
                return 101003;
            }
            pendingPurgeWatermark.remove(ssoid);
            q(ssoid, jP);
            e(ssoid);
            wm4.c("MenstrualCycleDeleteHelper", "deleteAllByScene success, watermark:" + jP);
            return 0;
        } catch (Exception e) {
            wm4.b("MenstrualCycleDeleteHelper", "deleteAllByScene error:" + e.getMessage());
            return 101003;
        }
    }

    @JvmStatic
    public static final boolean g(@NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        if (ssoid.length() == 0) {
            return true;
        }
        try {
            AppDatabase appDatabaseM = AppDatabase.M(q42.a.b().c());
            appDatabaseM.runInTransaction(new a(appDatabaseM, ssoid));
            return true;
        } catch (Exception e) {
            wm4.b("MenstrualCycleDeleteHelper", "deleteAllLocalData failed, ssoid:" + ssoid + ", error:" + e.getMessage());
            return false;
        }
    }

    public static final jj5 h() {
        return (jj5) q42.a.j().T(jj5.class);
    }

    @JvmStatic
    public static final long j(@NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        if (ssoid.length() == 0) {
            return 0L;
        }
        ConcurrentHashMap<String, Long> concurrentHashMap = watermarkCache;
        Long l = concurrentHashMap.get(ssoid);
        if (l != null) {
            return l.longValue();
        }
        q42 q42Var = q42.a;
        long jR = q42Var.i().R(q42Var.i().c(), a.d(ssoid), 0L);
        concurrentHashMap.put(ssoid, Long.valueOf(jR));
        return jR;
    }

    @JvmStatic
    public static final boolean k(@NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        return ssoid.length() > 0 && pendingPurgeWatermark.containsKey(ssoid);
    }

    @JvmStatic
    public static final boolean l(long startTime, @Nullable String deviceUniqueId) {
        return startTime == 0 && TextUtils.isEmpty(deviceUniqueId);
    }

    @JvmStatic
    public static final void m(@NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        if (ssoid.length() == 0) {
            return;
        }
        c(ssoid);
        long j = j(ssoid);
        Long lO = a.o(ssoid);
        if (lO == null) {
            wm4.d("MenstrualCycleDeleteHelper", "mergeWatermarkFromCloud query failed, keep local:" + j);
            return;
        }
        long jMax = Math.max(j, lO.longValue());
        if (jMax <= j) {
            wm4.a("MenstrualCycleDeleteHelper", "mergeWatermarkFromCloud no change, watermark:" + j);
            return;
        }
        wm4.c("MenstrualCycleDeleteHelper", "mergeWatermarkFromCloud upgrade " + j + " -> " + jMax + ", defer purge");
        q(ssoid, jMax);
        e(ssoid);
        pendingPurgeWatermark.put(ssoid, Long.valueOf(jMax));
    }

    @JvmStatic
    public static final boolean n(@NotNull String ssoid, long watermark) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        if (ssoid.length() == 0 || watermark <= 0) {
            return true;
        }
        try {
            AppDatabase appDatabaseM = AppDatabase.M(q42.a.b().c());
            appDatabaseM.runInTransaction(new b(appDatabaseM, ssoid, watermark));
            return true;
        } catch (Exception e) {
            wm4.b("MenstrualCycleDeleteHelper", "purgeStaleLocalData failed, ssoid:" + ssoid + ", error:" + e.getMessage());
            return false;
        }
    }

    @JvmStatic
    public static final void q(@NotNull String ssoid, long timestamp) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        if (ssoid.length() == 0) {
            return;
        }
        watermarkCache.put(ssoid, Long.valueOf(timestamp));
        q42 q42Var = q42.a;
        q42Var.i().K(q42Var.i().c(), a.d(ssoid), timestamp);
    }

    @JvmStatic
    public static final boolean r(@NotNull String ssoid, long updateTimestamp) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        return updateTimestamp > j(ssoid);
    }

    @JvmStatic
    public static final boolean s(@NotNull String ssoid, long ovulaDateAlgorTime) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        return ovulaDateAlgorTime > j(ssoid);
    }

    public final String d(String ssoid) {
        return q42.a.i().i() + ssoid;
    }

    public final jj5 i() {
        return (jj5) deleteService.getValue();
    }

    public final Long o(String ssoid) {
        if (ssoid.length() == 0) {
            return null;
        }
        try {
            Object objRunBlocking$default = BuildersKt__BuildersKt.runBlocking$default(null, new MenstrualCycleDeleteHelper$queryCloudDeleteTime$response$1(null), 1, null);
            Intrinsics.checkNotNull(objRunBlocking$default);
            DBBaseResponse dBBaseResponse = (DBBaseResponse) objRunBlocking$default;
            if (dBBaseResponse.isSuccess()) {
                UserDataDeleteRecordRsp userDataDeleteRecordRsp = (UserDataDeleteRecordRsp) dBBaseResponse.getBody();
                if (userDataDeleteRecordRsp != null) {
                    Long lValueOf = Long.valueOf(userDataDeleteRecordRsp.getDataTimestamp());
                    if (lValueOf.longValue() > 0) {
                        return lValueOf;
                    }
                }
                return null;
            }
            wm4.d("MenstrualCycleDeleteHelper", "queryCloudDeleteTime failed, code:" + dBBaseResponse.getErrorCode());
            return null;
        } catch (Exception e) {
            wm4.d("MenstrualCycleDeleteHelper", "queryCloudDeleteTime error:" + e.getMessage());
            return null;
        }
    }

    public final long p(String ssoid) {
        Long lO = o(ssoid);
        long j = j(ssoid);
        return (lO == null || lO.longValue() <= 0) ? j > 0 ? j : System.currentTimeMillis() : Math.max(j, lO.longValue());
    }
}
