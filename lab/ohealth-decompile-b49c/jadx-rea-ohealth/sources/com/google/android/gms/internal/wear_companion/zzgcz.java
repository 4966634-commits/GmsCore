package com.google.android.gms.internal.wear_companion;

import androidx.annotation.WorkerThread;
import com.google.android.libraries.wear.companion.settings.notifications.App;
import java.util.List;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes3.dex */
public interface zzgcz {
    @WorkerThread
    App zza(String str);

    @WorkerThread
    List zzb();

    Flow zzc();
}
