package com.google.android.libraries.wear.companion.init.configuration;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.dumpable.Dumpable;
import com.google.android.libraries.wear.companion.notification.handler.NotificationHandler;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0017\u0018\u00002\u00020\u0001BY\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/NotificationConfiguration;", "", "notificationHandler", "Lcom/google/android/libraries/wear/companion/notification/handler/NotificationHandler;", "optimizeNotificationImages", "", "autoflushPackages", "", "", "badgeAppIconsWithUserProfile", "filterWatchActionsForOffloading", "sendSilentNotificationsAsNonUrgent", "dumpProvider", "Lcom/google/android/libraries/wear/companion/dumpable/Dumpable;", "<init>", "(Lcom/google/android/libraries/wear/companion/notification/handler/NotificationHandler;ZLjava/util/Set;ZZZLcom/google/android/libraries/wear/companion/dumpable/Dumpable;)V", "getNotificationHandler", "()Lcom/google/android/libraries/wear/companion/notification/handler/NotificationHandler;", "getOptimizeNotificationImages", "()Z", "getAutoflushPackages", "()Ljava/util/Set;", "getBadgeAppIconsWithUserProfile", "getFilterWatchActionsForOffloading", "getSendSilentNotificationsAsNonUrgent", "getDumpProvider", "()Lcom/google/android/libraries/wear/companion/dumpable/Dumpable;", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public class NotificationConfiguration {
    private final NotificationHandler zza;
    private final boolean zzb;
    private final Set zzc;
    private final boolean zzd;
    private final boolean zze;
    private final boolean zzf;
    private final Dumpable zzg;

    @JvmOverloads
    public NotificationConfiguration() {
        this(null, false, null, false, false, false, null, 127, null);
    }

    public final Set<String> getAutoflushPackages() {
        return this.zzc;
    }

    /* renamed from: getBadgeAppIconsWithUserProfile, reason: from getter */
    public final boolean getZzd() {
        return this.zzd;
    }

    /* renamed from: getDumpProvider, reason: from getter */
    public final Dumpable getZzg() {
        return this.zzg;
    }

    /* renamed from: getFilterWatchActionsForOffloading, reason: from getter */
    public final boolean getZze() {
        return this.zze;
    }

    /* renamed from: getNotificationHandler, reason: from getter */
    public final NotificationHandler getZza() {
        return this.zza;
    }

    /* renamed from: getOptimizeNotificationImages, reason: from getter */
    public final boolean getZzb() {
        return this.zzb;
    }

    /* renamed from: getSendSilentNotificationsAsNonUrgent, reason: from getter */
    public final boolean getZzf() {
        return this.zzf;
    }

    @JvmOverloads
    public NotificationConfiguration(NotificationHandler notificationHandler) {
        this(notificationHandler, false, null, false, false, false, null, 126, null);
    }

    @JvmOverloads
    public NotificationConfiguration(NotificationHandler notificationHandler, boolean z) {
        this(notificationHandler, z, null, false, false, false, null, 124, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NotificationConfiguration(NotificationHandler notificationHandler, boolean z, Set<String> autoflushPackages) {
        this(notificationHandler, z, autoflushPackages, false, false, false, null, 120, null);
        Intrinsics.checkNotNullParameter(autoflushPackages, "autoflushPackages");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NotificationConfiguration(NotificationHandler notificationHandler, boolean z, Set<String> autoflushPackages, boolean z2) {
        this(notificationHandler, z, autoflushPackages, z2, false, false, null, 112, null);
        Intrinsics.checkNotNullParameter(autoflushPackages, "autoflushPackages");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NotificationConfiguration(NotificationHandler notificationHandler, boolean z, Set<String> autoflushPackages, boolean z2, boolean z3) {
        this(notificationHandler, z, autoflushPackages, z2, z3, false, null, 96, null);
        Intrinsics.checkNotNullParameter(autoflushPackages, "autoflushPackages");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NotificationConfiguration(NotificationHandler notificationHandler, boolean z, Set<String> autoflushPackages, boolean z2, boolean z3, boolean z4) {
        this(notificationHandler, z, autoflushPackages, z2, z3, z4, null, 64, null);
        Intrinsics.checkNotNullParameter(autoflushPackages, "autoflushPackages");
    }

    @JvmOverloads
    public NotificationConfiguration(NotificationHandler notificationHandler, boolean z, Set<String> autoflushPackages, boolean z2, boolean z3, boolean z4, Dumpable dumpable) {
        Intrinsics.checkNotNullParameter(autoflushPackages, "autoflushPackages");
        this.zza = notificationHandler;
        this.zzb = z;
        this.zzc = autoflushPackages;
        this.zzd = z2;
        this.zze = z3;
        this.zzf = z4;
        this.zzg = dumpable;
    }

    public /* synthetic */ NotificationConfiguration(NotificationHandler notificationHandler, boolean z, Set set, boolean z2, boolean z3, boolean z4, Dumpable dumpable, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(1 == (i & 1) ? null : notificationHandler, z & ((i & 2) == 0), (i & 4) != 0 ? SetsKt.emptySet() : set, (!((i & 8) == 0)) | z2, (!((i & 16) == 0)) | z3, ((i & 32) == 0) & z4, (i & 64) != 0 ? null : dumpable);
    }
}
