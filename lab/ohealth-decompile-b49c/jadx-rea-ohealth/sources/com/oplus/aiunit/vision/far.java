package com.oplus.aiunit.vision;

import com.google.android.gms.internal.wear_companion.zzbpg;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes4.dex */
public final class far implements FlowCollector {
    public final /* synthetic */ zzbpg i;

    public far(zzbpg zzbpgVar) {
        this.i = zzbpgVar;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        this.i.zzb(SettingResult.INSTANCE.of(com.google.android.libraries.wear.protogen.manager.zze.zzb, obj));
        return Unit.INSTANCE;
    }
}
