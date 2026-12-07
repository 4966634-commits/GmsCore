package com.google.android.gms.internal.wear_companion;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.google.android.libraries.wear.companion.notification.handler.NotificationBridgeBehavior;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeoy {
    private final StatusBarNotification zza;
    private final NotificationListenerService.RankingMap zzb;
    private final boolean zzc;
    private final NotificationBridgeBehavior zzd;
    private final boolean zze;
    private final long zzf;

    public zzeoy(StatusBarNotification sbn, NotificationListenerService.RankingMap rankingMap, boolean z, NotificationBridgeBehavior behavior, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        Intrinsics.checkNotNullParameter(rankingMap, "rankingMap");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        this.zza = sbn;
        this.zzb = rankingMap;
        this.zzc = z;
        this.zzd = behavior;
        this.zze = z2;
        this.zzf = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzeoy)) {
            return false;
        }
        zzeoy zzeoyVar = (zzeoy) obj;
        return Intrinsics.areEqual(this.zza, zzeoyVar.zza) && Intrinsics.areEqual(this.zzb, zzeoyVar.zzb) && this.zzc == zzeoyVar.zzc && this.zzd == zzeoyVar.zzd && this.zze == zzeoyVar.zze && this.zzf == zzeoyVar.zzf;
    }

    public final int hashCode() {
        return (((((((((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + Boolean.hashCode(this.zzc)) * 31) + this.zzd.hashCode()) * 31) + Boolean.hashCode(this.zze)) * 31) + Long.hashCode(this.zzf);
    }

    public final String toString() {
        StatusBarNotification statusBarNotification = this.zza;
        int length = String.valueOf(statusBarNotification).length();
        NotificationListenerService.RankingMap rankingMap = this.zzb;
        int length2 = String.valueOf(rankingMap).length();
        boolean z = this.zzc;
        int length3 = String.valueOf(z).length();
        NotificationBridgeBehavior notificationBridgeBehavior = this.zzd;
        int length4 = String.valueOf(notificationBridgeBehavior).length();
        boolean z2 = this.zze;
        int length5 = String.valueOf(z2).length();
        long j = this.zzf;
        StringBuilder sb = new StringBuilder(length + 37 + length2 + 18 + length3 + 11 + length4 + 15 + length5 + 11 + String.valueOf(j).length() + 1);
        sb.append("PendingNotification(sbn=");
        sb.append(statusBarNotification);
        sb.append(", rankingMap=");
        sb.append(rankingMap);
        sb.append(", receivedOnStart=");
        sb.append(z);
        sb.append(", behavior=");
        sb.append(notificationBridgeBehavior);
        sb.append(", wasSuspended=");
        sb.append(z2);
        sb.append(", revision=");
        sb.append(j);
        sb.append(")");
        return sb.toString();
    }

    public final StatusBarNotification zza() {
        return this.zza;
    }

    public final NotificationListenerService.RankingMap zzb() {
        return this.zzb;
    }

    public final boolean zzc() {
        return this.zzc;
    }

    public final NotificationBridgeBehavior zzd() {
        return this.zzd;
    }

    public final long zze() {
        return this.zzf;
    }
}
