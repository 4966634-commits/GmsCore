package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watch.Watch;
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
import kotlinx.coroutines.DelayKt;

/* loaded from: classes3.dex */
final class zzeri extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    Object zze;
    int zzf;
    int zzg;
    long zzh;
    double zzi;
    int zzj;
    /* synthetic */ Object zzk;
    final /* synthetic */ zzerj zzl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeri(zzerj zzerjVar, Continuation continuation) {
        super(2, continuation);
        this.zzl = zzerjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzeri zzeriVar = new zzeri(this.zzl, continuation);
        zzeriVar.zzk = obj;
        return zzeriVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeri) create((Watch) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0184  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0184 -> B:36:0x0185). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String peerId;
        zzerj zzerjVar;
        long j;
        String str;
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
        Object objZzt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.zzj;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            Watch watch = (Watch) this.zzk;
            if (watch == null) {
                String str2 = zzerk.zza;
                if (Log.isLoggable(str2, 4)) {
                    Iterator<String> it = StringsKt.chunked("No watch was chosen as main watch.", 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str2, it.next());
                    }
                }
                return Unit.INSTANCE;
            }
            peerId = watch.getPeerId();
            String str3 = zzerk.zza;
            if (Log.isLoggable(str3, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Configuring BridgeModeModel with data from: ".concat(String.valueOf(peerId)), 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str3, it2.next());
                }
            }
            zzerjVar = this.zzl;
            zzerjVar.zzg = peerId;
            zzerjVar.zze.clear();
            j = zzerj.zzk;
            str = zzerk.zza;
            objectRef = new Ref.ObjectRef();
            this.zzk = peerId;
            this.zza = zzerjVar;
            this.zzb = str;
            this.zzc = objectRef;
            this.zzd = objectRef;
            i = Integer.MAX_VALUE;
            this.zzf = Integer.MAX_VALUE;
            this.zzh = j;
            d = 1.0d;
            this.zzi = 1.0d;
            this.zzj = 1;
            Object objZzt2 = zzerjVar.zzt(peerId, this);
            if (objZzt2 != coroutine_suspended) {
                objectRef2 = objectRef;
                zza = objZzt2;
            }
            return coroutine_suspended;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                i4 = this.zzg;
                d = this.zzi;
                i3 = this.zzf;
                longRef2 = (Ref.LongRef) this.zzd;
                objectRef3 = (Ref.ObjectRef) this.zzc;
                String str4 = (String) this.zzb;
                zzerj zzerjVar2 = (zzerj) this.zza;
                String str5 = (String) this.zzk;
                ResultKt.throwOnFailure(obj);
                peerId = str5;
                zzerjVar = zzerjVar2;
                str = str4;
                longRef2.element = Duration.m6243timesUwyO8pc(longRef2.element, d);
                this.zzk = peerId;
                this.zza = zzerjVar;
                this.zzb = str;
                this.zzc = objectRef3;
                this.zzd = objectRef3;
                this.zze = longRef2;
                this.zzf = i3;
                this.zzi = d;
                this.zzg = i4;
                this.zzj = 3;
                objZzt = zzerjVar.zzt(peerId, this);
                if (objZzt != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            i4 = this.zzg;
            d = this.zzi;
            i3 = this.zzf;
            longRef2 = (Ref.LongRef) this.zze;
            objectRef3 = (Ref.ObjectRef) this.zzd;
            objectRef2 = (Ref.ObjectRef) this.zzc;
            str = (String) this.zzb;
            zzerjVar = (zzerj) this.zza;
            peerId = (String) this.zzk;
            ResultKt.throwOnFailure(obj);
            T zza2 = ((Result) obj).getZza();
            objectRef3.element = zza2;
            int i6 = i3;
            i2 = i4 + 1;
            i = i6;
            longRef = longRef2;
            if (Result.m4802isFailureimpl(objectRef2.element) && i2 <= i) {
                zzeqr zzeqrVar = new zzeqr(objectRef2, longRef);
                if (Log.isLoggable(str, 5)) {
                    Iterator<String> it3 = StringsKt.chunked((CharSequence) zzeqrVar.invoke(), 4064 - str.length()).iterator();
                    while (it3.hasNext()) {
                        Log.w(str, it3.next());
                    }
                }
                long j2 = longRef.element;
                this.zzk = peerId;
                this.zza = zzerjVar;
                this.zzb = str;
                this.zzc = objectRef2;
                this.zzd = longRef;
                this.zze = null;
                this.zzf = i;
                this.zzi = d;
                this.zzg = i2;
                this.zzj = 2;
                if (DelayKt.m6353delayVtjQ1oo(j2, this) != coroutine_suspended) {
                    int i7 = i2;
                    i3 = i;
                    i4 = i7;
                    longRef2 = longRef;
                    objectRef3 = objectRef2;
                    longRef2.element = Duration.m6243timesUwyO8pc(longRef2.element, d);
                    this.zzk = peerId;
                    this.zza = zzerjVar;
                    this.zzb = str;
                    this.zzc = objectRef3;
                    this.zzd = objectRef3;
                    this.zze = longRef2;
                    this.zzf = i3;
                    this.zzi = d;
                    this.zzg = i4;
                    this.zzj = 3;
                    objZzt = zzerjVar.zzt(peerId, this);
                    if (objZzt != coroutine_suspended) {
                        objectRef2 = objectRef3;
                        zza2 = objZzt;
                        objectRef3.element = zza2;
                        int i62 = i3;
                        i2 = i4 + 1;
                        i = i62;
                        longRef = longRef2;
                        if (Result.m4802isFailureimpl(objectRef2.element)) {
                            zzeqr zzeqrVar2 = new zzeqr(objectRef2, longRef);
                            if (Log.isLoggable(str, 5)) {
                            }
                            long j22 = longRef.element;
                            this.zzk = peerId;
                            this.zza = zzerjVar;
                            this.zzb = str;
                            this.zzc = objectRef2;
                            this.zzd = longRef;
                            this.zze = null;
                            this.zzf = i;
                            this.zzi = d;
                            this.zzg = i2;
                            this.zzj = 2;
                            if (DelayKt.m6353delayVtjQ1oo(j22, this) != coroutine_suspended) {
                            }
                        }
                    }
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        d = this.zzi;
        j = this.zzh;
        i = this.zzf;
        objectRef = (Ref.ObjectRef) this.zzd;
        objectRef2 = (Ref.ObjectRef) this.zzc;
        str = (String) this.zzb;
        zzerjVar = (zzerj) this.zza;
        peerId = (String) this.zzk;
        ResultKt.throwOnFailure(obj);
        zza = ((Result) obj).getZza();
        objectRef.element = zza;
        longRef = new Ref.LongRef();
        longRef.element = j;
        i2 = 1;
        if (Result.m4802isFailureimpl(objectRef2.element)) {
        }
        return Unit.INSTANCE;
    }
}
