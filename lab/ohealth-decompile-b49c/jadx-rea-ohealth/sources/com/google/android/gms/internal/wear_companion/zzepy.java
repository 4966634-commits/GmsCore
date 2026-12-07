package com.google.android.gms.internal.wear_companion;

import android.os.Process;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
final class zzepy extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzeqi zzb;
    final /* synthetic */ StatusBarNotification zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzepy(zzeqi zzeqiVar, StatusBarNotification statusBarNotification, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzeqiVar;
        this.zzc = statusBarNotification;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzepy(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzepy) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job job;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0 && (job = this.zzb.zzh) != null) {
            this.zza = 1;
            if (job.join(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        StatusBarNotification statusBarNotification = this.zzc;
        AppType appType = !Intrinsics.areEqual(statusBarNotification.getUser(), Process.myUserHandle()) ? AppType.PHONE_WORK_PROFILE : AppType.PHONE_PERSONAL;
        String packageName = statusBarNotification.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        zzgab zzgabVar = new zzgab(packageName, appType);
        Boolean boolBoxBoolean = Boxing.boxBoolean(this.zzb.zzd.contains(zzgabVar));
        boolean zBooleanValue = boolBoxBoolean.booleanValue();
        String str = zzeqi.zzi;
        if (Log.isLoggable(str, 3)) {
            StringBuilder sb = new StringBuilder(zzgabVar.toString().length() + 11 + String.valueOf(zBooleanValue).length());
            sb.append(zzgabVar);
            sb.append(" is muted: ");
            sb.append(zBooleanValue);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        return boolBoxBoolean;
    }
}
