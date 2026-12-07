package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes3.dex */
final class zzerc extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    Object zze;
    Object zzf;
    int zzg;
    int zzh;
    long zzi;
    double zzj;
    int zzk;
    final /* synthetic */ zzerj zzl;
    final /* synthetic */ String zzm;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzerc(zzerj zzerjVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzl = zzerjVar;
        this.zzm = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzerc(this.zzl, this.zzm, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzerc) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x013e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x013e -> B:28:0x013f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzerj zzerjVar;
        String str;
        long j;
        String str2;
        Ref.ObjectRef objectRef;
        int i;
        double d;
        Ref.ObjectRef objectRef2;
        T zza;
        Ref.LongRef longRef;
        int i2;
        Ref.ObjectRef objectRef3;
        Ref.LongRef longRef2;
        int i3;
        int i4;
        Object objZzu;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.zzk;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            zzerjVar = this.zzl;
            str = this.zzm;
            j = zzerj.zzk;
            str2 = zzerk.zza;
            objectRef = new Ref.ObjectRef();
            this.zza = zzerjVar;
            this.zzb = str;
            this.zzc = str2;
            this.zzd = objectRef;
            this.zze = objectRef;
            i = Integer.MAX_VALUE;
            this.zzg = Integer.MAX_VALUE;
            this.zzi = j;
            d = 1.0d;
            this.zzj = 1.0d;
            this.zzk = 1;
            Object objZzu2 = zzerjVar.zzu(str, this);
            if (objZzu2 != coroutine_suspended) {
                objectRef2 = objectRef;
                zza = objZzu2;
            }
            return coroutine_suspended;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                i4 = this.zzh;
                d = this.zzj;
                i3 = this.zzg;
                longRef2 = (Ref.LongRef) this.zze;
                objectRef3 = (Ref.ObjectRef) this.zzd;
                String str3 = (String) this.zzc;
                String str4 = (String) this.zzb;
                zzerj zzerjVar2 = (zzerj) this.zza;
                ResultKt.throwOnFailure(obj);
                zzerjVar = zzerjVar2;
                str = str4;
                str2 = str3;
                longRef2.element = Duration.m6243timesUwyO8pc(longRef2.element, d);
                this.zza = zzerjVar;
                this.zzb = str;
                this.zzc = str2;
                this.zzd = objectRef3;
                this.zze = objectRef3;
                this.zzf = longRef2;
                this.zzg = i3;
                this.zzj = d;
                this.zzh = i4;
                this.zzk = 3;
                objZzu = zzerjVar.zzu(str, this);
                if (objZzu != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            i4 = this.zzh;
            d = this.zzj;
            i3 = this.zzg;
            longRef2 = (Ref.LongRef) this.zzf;
            objectRef3 = (Ref.ObjectRef) this.zze;
            objectRef2 = (Ref.ObjectRef) this.zzd;
            str2 = (String) this.zzc;
            str = (String) this.zzb;
            zzerjVar = (zzerj) this.zza;
            ResultKt.throwOnFailure(obj);
            T zza2 = ((Result) obj).getZza();
            objectRef3.element = zza2;
            int i6 = i3;
            i2 = i4 + 1;
            i = i6;
            longRef = longRef2;
            if (Result.m4802isFailureimpl(objectRef2.element) || i2 > i) {
                return Result.m4794boximpl(objectRef2.element);
            }
            zzeqr zzeqrVar = new zzeqr(objectRef2, longRef);
            if (Log.isLoggable(str2, 5)) {
                Iterator<String> it = StringsKt.chunked((CharSequence) zzeqrVar.invoke(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str2, it.next());
                }
            }
            long j2 = longRef.element;
            this.zza = zzerjVar;
            this.zzb = str;
            this.zzc = str2;
            this.zzd = objectRef2;
            this.zze = longRef;
            this.zzf = null;
            this.zzg = i;
            this.zzj = d;
            this.zzh = i2;
            this.zzk = 2;
            if (DelayKt.m6353delayVtjQ1oo(j2, this) != coroutine_suspended) {
                int i7 = i2;
                i3 = i;
                i4 = i7;
                longRef2 = longRef;
                objectRef3 = objectRef2;
                longRef2.element = Duration.m6243timesUwyO8pc(longRef2.element, d);
                this.zza = zzerjVar;
                this.zzb = str;
                this.zzc = str2;
                this.zzd = objectRef3;
                this.zze = objectRef3;
                this.zzf = longRef2;
                this.zzg = i3;
                this.zzj = d;
                this.zzh = i4;
                this.zzk = 3;
                objZzu = zzerjVar.zzu(str, this);
                if (objZzu != coroutine_suspended) {
                    objectRef2 = objectRef3;
                    zza2 = objZzu;
                    objectRef3.element = zza2;
                    int i62 = i3;
                    i2 = i4 + 1;
                    i = i62;
                    longRef = longRef2;
                    if (Result.m4802isFailureimpl(objectRef2.element)) {
                    }
                    return Result.m4794boximpl(objectRef2.element);
                }
            }
            return coroutine_suspended;
        }
        d = this.zzj;
        j = this.zzi;
        i = this.zzg;
        objectRef = (Ref.ObjectRef) this.zze;
        objectRef2 = (Ref.ObjectRef) this.zzd;
        str2 = (String) this.zzc;
        str = (String) this.zzb;
        zzerjVar = (zzerj) this.zza;
        ResultKt.throwOnFailure(obj);
        zza = ((Result) obj).getZza();
        objectRef.element = zza;
        longRef = new Ref.LongRef();
        longRef.element = j;
        i2 = 1;
        if (Result.m4802isFailureimpl(objectRef2.element)) {
        }
        return Result.m4794boximpl(objectRef2.element);
    }
}
