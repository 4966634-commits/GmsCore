package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.manager.SettingResult;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzcws implements FlowCollector {
    final /* synthetic */ zzcwv zza;

    public zzcws(zzcwv zzcwvVar) {
        this.zza = zzcwvVar;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Object emit(SettingResult settingResult, Continuation continuation) {
        Object objZze = this.zza.zze(settingResult, continuation);
        return objZze == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZze : Unit.INSTANCE;
    }
}
