package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzepz implements FlowCollector {
    final /* synthetic */ zzeqi zza;

    public zzepz(zzeqi zzeqiVar) {
        this.zza = zzeqiVar;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Object emit(SettingResult settingResult, Continuation continuation) {
        if (!settingResult.getIsError()) {
            Object objZzs = this.zza.zzs((com.google.android.clockwork.api.common.settings.zzaq) settingResult.getValue(), continuation);
            return objZzs == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzs : Unit.INSTANCE;
        }
        String str = zzeqi.zzi;
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked("Muted apps fetch error", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
        return Unit.INSTANCE;
    }
}
