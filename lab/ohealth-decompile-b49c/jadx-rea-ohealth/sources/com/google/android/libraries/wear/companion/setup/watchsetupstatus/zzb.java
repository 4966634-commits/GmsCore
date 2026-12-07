package com.google.android.libraries.wear.companion.setup.watchsetupstatus;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes4.dex */
public interface zzb {
    Object zza(String str, Continuation continuation);

    Flow zzb(String str);

    Flow zzc(String str);

    Object zzd(String str, WatchSetupStatus watchSetupStatus, Continuation continuation);

    Object zze(List list, Continuation continuation);
}
