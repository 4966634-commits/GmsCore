package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcdm {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zza(a aVar, Continuation continuation) {
        zzcdl zzcdlVar;
        if (continuation instanceof zzcdl) {
            zzcdlVar = (zzcdl) continuation;
            int i = zzcdlVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcdlVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzcdlVar = new zzcdl(continuation);
            }
        }
        Object objAwait = zzcdlVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcdlVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            SharedSetting SETTING_DISABLED_CALENDARS = com.google.android.clockwork.api.common.settings.zzc.zza;
            Intrinsics.checkNotNullExpressionValue(SETTING_DISABLED_CALENDARS, "SETTING_DISABLED_CALENDARS");
            SingleValueStream singleValueStreamZzb = aVar.zzb(SETTING_DISABLED_CALENDARS);
            zzcdlVar.zzb = 1;
            objAwait = singleValueStreamZzb.await(zzcdlVar);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
        }
        SettingResult settingResult = (SettingResult) objAwait;
        if (settingResult.getIsError()) {
            return Result.INSTANCE.createFailure(Unit.INSTANCE);
        }
        if (settingResult.isAbsent()) {
            return CollectionsKt.emptyList();
        }
        Object value = settingResult.getValue();
        Intrinsics.checkNotNull(value);
        List listZza = ((com.google.android.clockwork.api.common.settings.zzr) value).zza();
        Intrinsics.checkNotNullExpressionValue(listZza, "getCalendarIdList(...)");
        return CollectionsKt.toList(listZza);
    }
}
