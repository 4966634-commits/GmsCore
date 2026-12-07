package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.notification.impl.module.NotificationConfigBean;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001d\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0011J\u0015\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001f¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/qyc;", "", "<init>", "()V", "", CmcdData.STREAM_TYPE_LIVE, "", "connectId", "", "status", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Z)V", "d", "()Z", "b", "packageName", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Z", "f", "g", "e", CmcdData.STREAMING_FORMAT_HLS, "", "k", "()Ljava/util/List;", "Lcom/heytap/health/watch/notification/impl/module/NotificationConfigBean;", "Lkotlin/Lazy;", "c", "()Lcom/heytap/health/watch/notification/impl/module/NotificationConfigBean;", "mConfig", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "mNodeParentCache", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class qyc {

    @NotNull
    public static final qyc a = new qyc();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mConfig = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pyc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return qyc.j();
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, Boolean> mNodeParentCache = new ConcurrentHashMap<>();

    public static final NotificationConfigBean j() {
        return (NotificationConfigBean) nk8.a(owc.a.a("notification_local_data.json"), NotificationConfigBean.class);
    }

    public final void b() {
        mNodeParentCache.clear();
    }

    public final NotificationConfigBean c() {
        Object value = mConfig.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (NotificationConfigBean) value;
    }

    public final boolean d() {
        Boolean bool = mNodeParentCache.get(lo4.managerApi.getCurrActiveMac());
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean e(@NotNull String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        List<String> dial = c().getDial();
        return dial != null && dial.contains(packageName);
    }

    public final boolean f(@NotNull String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        List<String> ignore = c().getIgnore();
        return ignore != null && ignore.contains(packageName);
    }

    public final boolean g(@NotNull String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        List<String> mms = c().getMms();
        return mms != null && mms.contains(packageName);
    }

    public final boolean h(@NotNull String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        List<String> social = c().getSocial();
        return social != null && social.contains(packageName);
    }

    public final boolean i(@NotNull String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        List<String> whiteList = c().getWhiteList();
        return whiteList != null && whiteList.contains(packageName);
    }

    @Nullable
    public final List<String> k() {
        return c().getMms();
    }

    public final void l() {
        String currActiveMac = lo4.managerApi.getCurrActiveMac();
        m(currActiveMac, lo4.businessApi.f(currActiveMac));
    }

    public final void m(@NotNull String connectId, boolean status) {
        Intrinsics.checkNotNullParameter(connectId, "connectId");
        ConcurrentHashMap<String, Boolean> concurrentHashMap = mNodeParentCache;
        if (Intrinsics.areEqual(concurrentHashMap.get(connectId), Boolean.FALSE) && status) {
            com.heytap.health.watch.notification.impl.whitelist.a.a.t();
        }
        concurrentHashMap.put(connectId, Boolean.valueOf(status));
    }
}
