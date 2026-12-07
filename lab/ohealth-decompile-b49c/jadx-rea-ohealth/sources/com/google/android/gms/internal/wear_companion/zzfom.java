package com.google.android.gms.internal.wear_companion;

import android.app.PendingIntent;
import android.util.Log;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.qgd;
import com.oplus.aiunit.vision.tfd;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzfom extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zze = 0;
    /* synthetic */ boolean zza;
    final /* synthetic */ zzbpe zzb;
    final /* synthetic */ zzfon zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfom(zzbpe zzbpeVar, zzfon zzfonVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbpeVar;
        this.zzc = zzfonVar;
        this.zzd = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzc(zzbpe zzbpeVar, PendingIntent pendingIntent) {
        String str = zzfoo.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("task success while getting pay availability.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbpeVar.zzb(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzd(zzbpe zzbpeVar, Exception exc) {
        String str = zzfoo.zza;
        Intrinsics.checkNotNull(exc);
        if (Log.isLoggable(str, 6)) {
            Iterator<String> it = StringsKt.chunked("An error occurred while getting pay availability.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next(), exc);
            }
        }
        zzbpeVar.zzb(Boolean.FALSE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfom zzfomVar = new zzfom(this.zzb, this.zzc, this.zzd, continuation);
        zzfomVar.zza = ((Boolean) obj).booleanValue();
        return zzfomVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((zzfom) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (this.zza) {
            zzfon zzfonVar = this.zzc;
            nkm nkmVarZza = zzfonVar.zzb.zza(this.zzd);
            if (!nkmVarZza.p() || nkmVarZza.l() == null) {
                final zzbpe zzbpeVar = this.zzb;
                final Function1 function1 = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzfol
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Object invoke(Object obj2) {
                        return zzfom.zzc(zzbpeVar, (PendingIntent) obj2);
                    }
                };
                nkmVarZza.f(new qgd() { // from class: com.google.android.gms.internal.wear_companion.zzfoj
                    @Override // com.oplus.aiunit.vision.qgd
                    public final /* synthetic */ void onSuccess(Object obj2) {
                        function1.invoke(obj2);
                    }
                }).d(new tfd() { // from class: com.google.android.gms.internal.wear_companion.zzfok
                    @Override // com.oplus.aiunit.vision.tfd
                    public final /* synthetic */ void onFailure(Exception exc) {
                        zzfom.zzd(zzbpeVar, exc);
                    }
                });
            } else {
                String str = zzfoo.zza;
                if (Log.isLoggable(str, 4)) {
                    Iterator<String> it = StringsKt.chunked("task was already successful for pay availability.", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str, it.next());
                    }
                }
                this.zzb.zzb(Boxing.boxBoolean(true));
            }
        } else {
            String str2 = zzfoo.zza;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("No google accounts are synced to the watch.", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            this.zzb.zzb(Boxing.boxBoolean(false));
        }
        return Unit.INSTANCE;
    }
}
