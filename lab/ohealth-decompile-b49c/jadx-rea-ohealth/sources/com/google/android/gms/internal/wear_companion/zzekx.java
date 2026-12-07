package com.google.android.gms.internal.wear_companion;

import android.media.session.MediaSessionManager;
import android.util.Log;
import androidx.annotation.MainThread;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzekx implements MediaSessionManager.OnActiveSessionsChangedListener {
    private final zzekq zza;

    public zzekx(zzekq sessionListener) {
        Intrinsics.checkNotNullParameter(sessionListener, "sessionListener");
        this.zza = sessionListener;
    }

    @Override // android.media.session.MediaSessionManager.OnActiveSessionsChangedListener
    @MainThread
    public final void onActiveSessionsChanged(List list) {
        if (list != null) {
            this.zza.zza(zzekw.zza(zzeky.zza, list));
            return;
        }
        String str = zzekz.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("onActiveSessionsChanged. Received null controller list. Defaulting to empty list.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zza.zza(CollectionsKt.emptyList());
    }
}
