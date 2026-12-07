package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.Icon;
import android.media.session.MediaSession;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.annotation.DrawableRes;
import androidx.core.app.NotificationCompat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzekh {
    public static final zzekg zza = new zzekg(null);
    private static final zzekh zzc = new zzekh(MapsKt.emptyMap());
    private static final String zzd;
    private final Map zzb;

    static {
        String strZzb = zzbne.zzb("MediaNotificationSet");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    public zzekh(Map activeMediaNotificationTokenHashes) {
        Intrinsics.checkNotNullParameter(activeMediaNotificationTokenHashes, "activeMediaNotificationTokenHashes");
        this.zzb = activeMediaNotificationTokenHashes;
    }

    private final MediaSession.Token zzf(StatusBarNotification statusBarNotification) {
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                return (MediaSession.Token) statusBarNotification.getNotification().extras.getParcelable(NotificationCompat.EXTRA_MEDIA_SESSION, MediaSession.Token.class);
            }
            Parcelable parcelable = statusBarNotification.getNotification().extras.getParcelable(NotificationCompat.EXTRA_MEDIA_SESSION);
            if (parcelable instanceof MediaSession.Token) {
                return (MediaSession.Token) parcelable;
            }
            return null;
        } catch (BadParcelableException e) {
            String str = zzd;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("BadParcelableException while extracting session token for ".concat(String.valueOf(statusBarNotification.getPackageName())), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), e);
                }
            }
            return null;
        } catch (ClassNotFoundException e2) {
            String str2 = zzd;
            if (Log.isLoggable(str2, 5)) {
                Iterator<String> it2 = StringsKt.chunked("ClassNotFoundException while extracting session token for ".concat(String.valueOf(statusBarNotification.getPackageName())), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str2, it2.next(), e2);
                }
            }
            return null;
        } catch (IllegalArgumentException e3) {
            String str3 = zzd;
            if (Log.isLoggable(str3, 5)) {
                Iterator<String> it3 = StringsKt.chunked("IllegalArgumentException while extracting session token for ".concat(String.valueOf(statusBarNotification.getPackageName())), 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str3, it3.next(), e3);
                }
            }
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzekh) && Intrinsics.areEqual(this.zzb, ((zzekh) obj).zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final String toString() {
        Map map = this.zzb;
        StringBuilder sb = new StringBuilder(String.valueOf(map).length() + 57);
        sb.append("MediaNotificationSet(activeMediaNotificationTokenHashes=");
        sb.append(map);
        sb.append(")");
        return sb.toString();
    }

    public final zzekh zza(StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        MediaSession.Token tokenZzf = zzf(sbn);
        if (tokenZzf == null) {
            return zzb(sbn);
        }
        Map map = this.zzb;
        zzekf zzekfVarZza = zzeki.zza(sbn);
        zzeld zzeldVarZza = zzeld.zza.zza(tokenZzf);
        Icon smallIcon = sbn.getNotification().getSmallIcon();
        Integer numValueOf = null;
        if (smallIcon != null) {
            if (smallIcon.getType() != 2) {
                smallIcon = null;
            }
            if (smallIcon != null) {
                numValueOf = Integer.valueOf(smallIcon.getResId());
            }
        }
        return new zzekh(MapsKt.plus(map, TuplesKt.to(zzekfVarZza, new zzekm(zzeldVarZza, numValueOf))));
    }

    public final zzekh zzb(StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        Map map = this.zzb;
        zzekf zzekfVarZza = zzeki.zza(sbn);
        return !map.containsKey(zzekfVarZza) ? this : new zzekh(MapsKt.minus((Map<? extends zzekf, ? extends V>) map, zzekfVarZza));
    }

    public final boolean zzc(String packageName, zzeld sessionTokenHash) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(sessionTokenHash, "sessionTokenHash");
        Map map = this.zzb;
        if (map.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (Intrinsics.areEqual(((zzekf) entry.getKey()).zza(), packageName) && Intrinsics.areEqual(((zzekm) entry.getValue()).zza(), sessionTokenHash)) {
                return true;
            }
        }
        return false;
    }

    @DrawableRes
    public final Integer zzd(String packageName, zzeld sessionTokenHash) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(sessionTokenHash, "sessionTokenHash");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : this.zzb.entrySet()) {
            if (Intrinsics.areEqual(((zzekf) entry.getKey()).zza(), packageName) && Intrinsics.areEqual(((zzekm) entry.getValue()).zza(), sessionTokenHash)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        zzekm zzekmVar = (zzekm) CollectionsKt.firstOrNull(linkedHashMap.values());
        if (zzekmVar != null) {
            return zzekmVar.zzb();
        }
        return null;
    }
}
