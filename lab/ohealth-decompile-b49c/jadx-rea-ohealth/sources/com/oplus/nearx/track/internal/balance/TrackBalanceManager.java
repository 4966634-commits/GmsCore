package com.oplus.nearx.track.internal.balance;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.f11;
import com.oplus.aiunit.vision.nv9;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.internal.common.ntp.NtpHelper;
import com.oplus.nearx.track.internal.storage.sp.SharePreferenceHelper;
import com.oplus.nearx.track.internal.utils.Logger;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p60.a;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00172\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/oplus/nearx/track/internal/balance/TrackBalanceManager;", "", "", "appId", "Lcom/oplus/aiunit/vision/f11;", "balanceEventDao", "Lcom/oplus/aiunit/vision/nv9;", "remoteConfigManager", "<init>", "(JLcom/oplus/aiunit/vision/f11;Lcom/oplus/aiunit/vision/nv9;)V", "Lcom/oplus/nearx/track/internal/balance/BalanceEvent;", NotificationCompat.CATEGORY_EVENT, "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/nearx/track/internal/balance/BalanceEvent;)V", "currentTime", CmcdData.STREAM_TYPE_LIVE, "(J)V", "milliseconds", CmcdData.OBJECT_TYPE_MANIFEST, "(J)J", "", "list", "Ljava/util/concurrent/ConcurrentHashMap;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;)Ljava/util/concurrent/ConcurrentHashMap;", "g", "()V", "k", "()J", "Ljava/util/concurrent/Executor;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/concurrent/Executor;", "balanceDataExecutor", "b", "J", "lastUploadTime", "c", "j", "d", "Lcom/oplus/aiunit/vision/f11;", "e", "Lcom/oplus/aiunit/vision/nv9;", "f", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class TrackBalanceManager {

    /* renamed from: a, reason: from kotlin metadata */
    public final Executor balanceDataExecutor;

    /* renamed from: b, reason: from kotlin metadata */
    public long lastUploadTime;

    /* renamed from: c, reason: from kotlin metadata */
    public final long appId;

    /* renamed from: d, reason: from kotlin metadata */
    public final f11 balanceEventDao;

    /* renamed from: e, reason: from kotlin metadata */
    public final nv9 remoteConfigManager;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/lang/Thread;", "r", "Ljava/lang/Runnable;", "kotlin.jvm.PlatformType", "newThread"}, k = 3, mv = {1, 1, 16})
    public static final class b implements ThreadFactory {
        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        @NotNull
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "track_balance_task_" + TrackBalanceManager.this.getAppId());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    public static final class c implements Runnable {
        public final /* synthetic */ BalanceEvent j;

        public c(BalanceEvent balanceEvent) {
            this.j = balanceEvent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<Long> listC = this.j.c();
            if (listC != null && !listC.isEmpty()) {
                for (Map.Entry entry : TrackBalanceManager.this.h(this.j.c()).entrySet()) {
                    TrackBalanceManager.this.balanceEventDao.a(((Number) entry.getKey()).longValue(), ((Number) entry.getValue()).longValue(), this.j.getUploadType());
                }
                TrackBalanceManager.this.g();
            }
            List<Long> listB = this.j.b();
            if (listB != null) {
                Iterator<T> it = listB.iterator();
                while (it.hasNext()) {
                    TrackBalanceManager.this.balanceEventDao.b(TrackBalanceManager.this.m(((Number) it.next()).longValue()), 1L, this.j.getUploadType());
                }
            }
            this.j.e();
        }
    }

    public TrackBalanceManager(long j, @NotNull f11 balanceEventDao, @NotNull nv9 remoteConfigManager) {
        Intrinsics.checkParameterIsNotNull(balanceEventDao, "balanceEventDao");
        Intrinsics.checkParameterIsNotNull(remoteConfigManager, "remoteConfigManager");
        this.appId = j;
        this.balanceEventDao = balanceEventDao;
        this.remoteConfigManager = remoteConfigManager;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new b());
        Intrinsics.checkExpressionValueIsNotNull(executorServiceNewSingleThreadExecutor, "Executors.newSingleThrea…k_balance_task_$appId\") }");
        this.balanceDataExecutor = executorServiceNewSingleThreadExecutor;
    }

    public final void g() {
        NtpHelper.e.h(new Function2<Long, Integer, Unit>() { // from class: com.oplus.nearx.track.internal.balance.TrackBalanceManager$checkBalanceUpload$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Long l, Integer num) {
                invoke(l.longValue(), num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(long j, int i) {
                long jAbs = Math.abs(j - this.this$0.k());
                boolean z = jAbs > this.this$0.remoteConfigManager.l();
                Logger.b(upn.b(), "TrackBalanceContext", "appId=[" + this.this$0.getAppId() + "] checkBalanceUpload lastUploadTime=" + this.this$0.k() + ", interval =" + jAbs + ", isTimeToUpload=" + z, null, null, 12, null);
                if (z) {
                    new BalanceUploadTask(this.this$0.getAppId(), this.this$0.balanceEventDao, this.this$0.remoteConfigManager, new a(this.this$0.getAppId())).run();
                }
            }
        });
    }

    public final ConcurrentHashMap<Long, Long> h(final List<Long> list) {
        final ConcurrentHashMap<Long, Long> concurrentHashMap = new ConcurrentHashMap<>();
        NtpHelper.e.h(new Function2<Long, Integer, Unit>() { // from class: com.oplus.nearx.track.internal.balance.TrackBalanceManager$classifyMinute$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Long l, Integer num) {
                invoke(l.longValue(), num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(long j, int i) {
                List list2 = list;
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        long jLongValue = ((Number) it.next()).longValue();
                        if (j - jLongValue < 604800000) {
                            long jM = this.this$0.m(jLongValue);
                            if (concurrentHashMap.containsKey(Long.valueOf(jM))) {
                                Long l = (Long) concurrentHashMap.get(Long.valueOf(jM));
                                if (l != null) {
                                }
                            } else {
                                concurrentHashMap.putIfAbsent(Long.valueOf(jM), 1L);
                            }
                        }
                    }
                }
            }
        });
        return concurrentHashMap;
    }

    public final void i(@NotNull BalanceEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        this.balanceDataExecutor.execute(new c(event));
    }

    /* renamed from: j, reason: from getter */
    public final long getAppId() {
        return this.appId;
    }

    public final long k() {
        if (this.lastUploadTime <= 0) {
            this.lastUploadTime = SharePreferenceHelper.i(this.appId).getLong("balance_last_upload_time", 0L);
        }
        return this.lastUploadTime;
    }

    public final void l(long currentTime) {
        this.lastUploadTime = currentTime;
        SharePreferenceHelper.i(this.appId).b("balance_last_upload_time", this.lastUploadTime);
    }

    public final long m(long milliseconds) {
        return (milliseconds / 60000) * 60000;
    }
}
