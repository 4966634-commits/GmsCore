package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.util.Log;
import androidx.annotation.MainThread;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzeky implements zzekr {
    public static final zzekw zza = new zzekw(null);
    private final Context zzb;
    private final ComponentName zzc;
    private final MediaSessionManager zzd;
    private final Map zze;

    public zzeky(Context context, ComponentName notificationListenerComponent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationListenerComponent, "notificationListenerComponent");
        this.zzb = context;
        this.zzc = notificationListenerComponent;
        this.zzd = (MediaSessionManager) context.getSystemService(MediaSessionManager.class);
        this.zze = new LinkedHashMap();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekr
    public final List zza() {
        try {
            zzekw zzekwVar = zza;
            List<MediaController> activeSessions = this.zzd.getActiveSessions(this.zzc);
            Intrinsics.checkNotNullExpressionValue(activeSessions, "getActiveSessions(...)");
            return zzekw.zza(zzekwVar, activeSessions);
        } catch (SecurityException e) {
            String str = zzekz.zza;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Missing permission to control media.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), e);
                }
            }
            return CollectionsKt.emptyList();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekr
    @MainThread
    public final void zzb(zzekq sessionListener) {
        Intrinsics.checkNotNullParameter(sessionListener, "sessionListener");
        zzc(sessionListener);
        zzekx zzekxVar = new zzekx(sessionListener);
        try {
            this.zzd.addOnActiveSessionsChangedListener(zzekxVar, this.zzc);
            this.zze.put(sessionListener, zzekxVar);
        } catch (SecurityException e) {
            String str = zzekz.zza;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Registration failed - not an approved notification listener yet.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), e);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekr
    @MainThread
    public final void zzc(zzekq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        zzekx zzekxVar = (zzekx) this.zze.remove(listener);
        if (zzekxVar != null) {
            try {
                this.zzd.removeOnActiveSessionsChangedListener(zzekxVar);
            } catch (SecurityException e) {
                String str = zzekz.zza;
                if (Log.isLoggable(str, 6)) {
                    Iterator<String> it = StringsKt.chunked("Unregistration failed - not an approved notification listener yet.", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str, it.next(), e);
                    }
                }
            }
        }
    }
}
