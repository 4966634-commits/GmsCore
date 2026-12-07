package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.consent.PrivacyConsentApi;
import com.google.android.libraries.wear.companion.watch.ConnectionState;
import com.google.android.libraries.wear.companion.watch.Watch;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
final class zzcwh extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzcwm zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzbpe zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcwh(zzcwm zzcwmVar, String str, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzcwmVar;
        this.zzd = str;
        this.zze = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcwh(this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcwh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x011d, code lost:
    
        if (r1.zzt(r2, r8, r7) == r0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010c A[PHI: r8
  0x010c: PHI (r8v22 java.lang.Object) = (r8v12 java.lang.Object), (r8v0 java.lang.Object) binds: [B:33:0x010a, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Watch watch;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzcwm zzcwmVar = this.zzc;
            String str = this.zzd;
            Watch watchByPeerId = zzcwmVar.zze.getWatchByPeerId(str);
            if (watchByPeerId != null) {
                this.zza = watchByPeerId;
                this.zzb = 1;
                obj = zzcwmVar.zzs(watchByPeerId, this);
                if (obj != coroutine_suspended) {
                    watch = watchByPeerId;
                }
                return coroutine_suspended;
            }
            String str2 = zzcwn.zza;
            if (Log.isLoggable(str2, 5)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 17);
                sb.append("[");
                sb.append(str);
                sb.append("] No watch found");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str2, it.next());
                }
            }
            this.zze.zzb(Result.m4794boximpl(Result.INSTANCE.createFailure(PrivacyConsentApi.PrivacyConsentsError.INVALID_PARAMETERS)));
            return Unit.INSTANCE;
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            if (i == 2) {
                boolean zza = ((ConnectionState) obj).getZza();
                zzcwm zzcwmVar2 = this.zzc;
                String str3 = this.zzd;
                this.zzb = 3;
            }
            zzbpe zzbpeVar = this.zze;
            Unit unit = Unit.INSTANCE;
            zzbpeVar.zzb(Result.m4794boximpl(unit));
            return unit;
        }
        watch = (Watch) this.zza;
        ResultKt.throwOnFailure(obj);
        if (!((Boolean) obj).booleanValue()) {
            Flow<ConnectionState> flow = watch.isConnected().toFlow();
            this.zza = null;
            this.zzb = 2;
            obj = FlowKt.first(flow, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        String str4 = this.zzd;
        String str5 = zzcwn.zza;
        if (Log.isLoggable(str5, 5)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 64);
            sb2.append("[");
            sb2.append(str4);
            sb2.append("] Privacy settings are restricted. Consent updates not allowed.");
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str5.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str5, it2.next());
            }
        }
        this.zze.zzb(Result.m4794boximpl(Result.INSTANCE.createFailure(PrivacyConsentApi.PrivacyConsentsError.SUPERVISION_DISALLOWED)));
        return Unit.INSTANCE;
    }
}
