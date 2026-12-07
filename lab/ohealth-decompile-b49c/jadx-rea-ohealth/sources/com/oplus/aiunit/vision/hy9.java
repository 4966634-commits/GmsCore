package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.commonnotification.CacheIcons;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR8\u0010\u0013\u001a&\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000b0\u000b \u0010*\u0012\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\u00110\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R8\u0010\u0015\u001a&\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000b0\u000b \u0010*\u0012\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\u00110\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/hy9;", "", "<init>", "()V", "Lcom/heytap/health/watch/commonnotification/CacheIcons;", "cacheIcons", "", "b", "(Lcom/heytap/health/watch/commonnotification/CacheIcons;)V", "", "isNotification", "", "packageName", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZLjava/lang/String;)Z", "", "kotlin.jvm.PlatformType", "", "Ljava/util/List;", "notificationApps", "c", "fluidApps", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class hy9 {

    @NotNull
    public static final hy9 a = new hy9();

    /* renamed from: b, reason: from kotlin metadata */
    public static final List<String> notificationApps = Collections.synchronizedList(new ArrayList());

    /* renamed from: c, reason: from kotlin metadata */
    public static final List<String> fluidApps = Collections.synchronizedList(new ArrayList());

    public final boolean a(boolean isNotification, @NotNull String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return isNotification ? notificationApps.contains(packageName) : fluidApps.contains(packageName);
    }

    public final void b(@NotNull CacheIcons cacheIcons) {
        Intrinsics.checkNotNullParameter(cacheIcons, "cacheIcons");
        f2b.o("NTF_CacheIcon", "onCacheIconsSync: " + cacheIcons);
        int syncType = cacheIcons.getSyncType();
        if (syncType == 0) {
            List<String> list = notificationApps;
            list.clear();
            List<String> notificationAppsList = cacheIcons.getNotificationAppsList();
            Intrinsics.checkNotNullExpressionValue(notificationAppsList, "getNotificationAppsList(...)");
            list.addAll(notificationAppsList);
            List<String> list2 = fluidApps;
            list2.clear();
            List<String> fluidAppsList = cacheIcons.getFluidAppsList();
            Intrinsics.checkNotNullExpressionValue(fluidAppsList, "getFluidAppsList(...)");
            list2.addAll(fluidAppsList);
            return;
        }
        if (syncType != 1) {
            return;
        }
        List<String> list3 = notificationApps;
        List<String> notificationAppsList2 = cacheIcons.getNotificationAppsList();
        Intrinsics.checkNotNullExpressionValue(notificationAppsList2, "getNotificationAppsList(...)");
        list3.removeAll(notificationAppsList2);
        List<String> notificationAppsList3 = cacheIcons.getNotificationAppsList();
        Intrinsics.checkNotNullExpressionValue(notificationAppsList3, "getNotificationAppsList(...)");
        list3.addAll(notificationAppsList3);
        List<String> list4 = fluidApps;
        List<String> fluidAppsList2 = cacheIcons.getFluidAppsList();
        Intrinsics.checkNotNullExpressionValue(fluidAppsList2, "getFluidAppsList(...)");
        list4.removeAll(fluidAppsList2);
        List<String> fluidAppsList3 = cacheIcons.getFluidAppsList();
        Intrinsics.checkNotNullExpressionValue(fluidAppsList3, "getFluidAppsList(...)");
        list4.addAll(fluidAppsList3);
    }
}
