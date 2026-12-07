package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.provider.CalendarContract;
import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzccp {
    private final zzcbr zza;
    private final zzcbk zzb;

    public zzccp(zzcbr calendarSyncProcessor, zzcbk contentResolverManager) {
        Intrinsics.checkNotNullParameter(calendarSyncProcessor, "calendarSyncProcessor");
        Intrinsics.checkNotNullParameter(contentResolverManager, "contentResolverManager");
        this.zza = calendarSyncProcessor;
        this.zzb = contentResolverManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Continuation continuation) {
        zzcco zzccoVar;
        if (continuation instanceof zzcco) {
            zzccoVar = (zzcco) continuation;
            int i = zzccoVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzccoVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzccoVar = new zzcco(this, continuation);
            }
        }
        zzcco zzccoVar2 = zzccoVar;
        Object objZzb = zzccoVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzccoVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            zzcbk zzcbkVar = this.zzb;
            Uri CONTENT_URI = CalendarContract.Calendars.CONTENT_URI;
            Intrinsics.checkNotNullExpressionValue(CONTENT_URI, "CONTENT_URI");
            zzcbr zzcbrVar = this.zza;
            String[] strArr = zzccq.zza;
            zzccoVar2.zzc = 1;
            objZzb = zzcbk.zzb(zzcbkVar, CONTENT_URI, zzcbrVar, strArr, "sync_events=1", null, "account_name ASC, calendar_displayName ASC", zzccoVar2, 16, null);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzb);
        }
        return ((Result) objZzb).getZza();
    }
}
