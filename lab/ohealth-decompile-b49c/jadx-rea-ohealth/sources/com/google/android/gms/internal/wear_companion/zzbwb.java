package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.accounts.TransferredAccount;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes3.dex */
final class zzbwb extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzm = 0;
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
    final /* synthetic */ zzbwc zzl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbwb(zzbwc zzbwcVar, Continuation continuation) {
        super(2, continuation);
        this.zzl = zzbwcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbwb(this.zzl, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbwb) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0125 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01c0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0186 -> B:7:0x003f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZzd;
        Ref.ObjectRef objectRef;
        String str;
        long j;
        zzdbp zzdbpVar;
        double d;
        zzbwc zzbwcVar;
        int i;
        Ref.ObjectRef objectRef2;
        int i2;
        T tCreateFailure;
        Ref.LongRef longRef;
        String str2;
        int i3;
        String str3;
        zzdbp zzdbpVar2;
        zzbwc zzbwcVar2;
        Ref.LongRef longRef2;
        Ref.ObjectRef objectRef3;
        int i4;
        double d2;
        int i5;
        char c;
        Object objZzd2;
        T t;
        Object objM4798errorOrNullimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = this.zzk;
        int i7 = 2;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            zzbwc zzbwcVar3 = this.zzl;
            zzbwcVar3.zzd = true;
            zzbwcVar3.zzc.zzg(zzbvz.zza);
            String name = ((TransferredAccount) CollectionsKt.first(zzbwcVar3.zza.zzl())).getAccount().name;
            Intrinsics.checkNotNullExpressionValue(name, "name");
            long j2 = zzbwd.zza;
            zzdbp zzdbpVar3 = zzbwcVar3.zzc;
            Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
            zzbux zzbuxVarZzc = zzbwcVar3.zza.zzaq().zzc();
            this.zza = name;
            this.zzb = zzdbpVar3;
            this.zzc = zzbwcVar3;
            this.zzd = objectRef4;
            this.zze = objectRef4;
            this.zzg = 3;
            this.zzi = j2;
            this.zzj = 2.0d;
            this.zzk = 1;
            objZzd = zzbuxVarZzc.zzd(name, this);
            if (objZzd != coroutine_suspended) {
                objectRef = objectRef4;
                str = name;
                j = j2;
                zzdbpVar = zzdbpVar3;
                d = 2.0d;
                zzbwcVar = zzbwcVar3;
                i = 3;
                objectRef2 = objectRef;
            }
            return coroutine_suspended;
        }
        if (i6 != 1) {
            if (i6 == 2) {
                i5 = this.zzh;
                d2 = this.zzj;
                i4 = this.zzg;
                Ref.LongRef longRef3 = (Ref.LongRef) this.zze;
                Ref.ObjectRef objectRef5 = (Ref.ObjectRef) this.zzd;
                zzbwc zzbwcVar4 = (zzbwc) this.zzc;
                zzdbp zzdbpVar4 = (zzdbp) this.zzb;
                String str4 = (String) this.zza;
                ResultKt.throwOnFailure(obj);
                longRef2 = longRef3;
                objectRef3 = objectRef5;
                str3 = str4;
                zzdbpVar2 = zzdbpVar4;
                zzbwcVar2 = zzbwcVar4;
                longRef2.element = Duration.m6243timesUwyO8pc(longRef2.element, d2);
                zzbux zzbuxVarZzc2 = zzbwcVar2.zza.zzaq().zzc();
                this.zza = str3;
                this.zzb = zzdbpVar2;
                this.zzc = zzbwcVar2;
                this.zzd = objectRef3;
                this.zze = longRef2;
                this.zzf = objectRef3;
                this.zzg = i4;
                this.zzj = d2;
                this.zzh = i5;
                c = 3;
                this.zzk = 3;
                objZzd2 = zzbuxVarZzc2.zzd(str3, this);
                if (objZzd2 != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            i5 = this.zzh;
            d2 = this.zzj;
            i4 = this.zzg;
            objectRef3 = (Ref.ObjectRef) this.zzf;
            longRef2 = (Ref.LongRef) this.zze;
            Ref.ObjectRef objectRef6 = (Ref.ObjectRef) this.zzd;
            zzbwc zzbwcVar5 = (zzbwc) this.zzc;
            zzdbp zzdbpVar5 = (zzdbp) this.zzb;
            str3 = (String) this.zza;
            ResultKt.throwOnFailure(obj);
            objectRef2 = objectRef6;
            zzdbp zzdbpVar6 = zzdbpVar5;
            zzbwcVar = zzbwcVar5;
            c = 3;
            objZzd2 = obj;
            double d3 = d2;
            i = i4;
            d = d3;
            Boolean bool = (Boolean) objZzd2;
            T tCreateFailure2 = bool;
            if (bool == null) {
                tCreateFailure2 = Result.INSTANCE.createFailure(new IllegalStateException("fetchHasAvailableBackups returned null"));
            }
            objectRef3.element = tCreateFailure2;
            i3 = i5 + 1;
            longRef = longRef2;
            str2 = str3;
            i7 = 2;
            zzdbpVar = zzdbpVar6;
            if (Result.m4802isFailureimpl(objectRef2.element) || i3 > i) {
                t = objectRef2.element;
                zzbwc zzbwcVar6 = this.zzl;
                objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(t);
                if (objM4798errorOrNullimpl != null) {
                    zzbwcVar6.zzc.zzf((IllegalStateException) objM4798errorOrNullimpl, zzbvx.zza);
                }
                if (Result.m4803isSuccessimpl(t)) {
                    final boolean zBooleanValue = ((Boolean) t).booleanValue();
                    zzbwcVar6.zzc.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbvy
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Object invoke() {
                            boolean z = zBooleanValue;
                            StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 44);
                            sb.append("fetchHasAvailableBackups completed, result: ");
                            sb.append(z);
                            return sb.toString();
                        }
                    });
                }
                return Unit.INSTANCE;
            }
            zzdbpVar.zze(new zzbwa(objectRef2, longRef));
            long j3 = longRef.element;
            this.zza = str2;
            this.zzb = zzdbpVar;
            this.zzc = zzbwcVar;
            this.zzd = objectRef2;
            this.zze = longRef;
            this.zzf = null;
            this.zzg = i;
            this.zzj = d;
            this.zzh = i3;
            this.zzk = i7;
            if (DelayKt.m6353delayVtjQ1oo(j3, this) != coroutine_suspended) {
                i4 = i;
                d2 = d;
                longRef2 = longRef;
                i5 = i3;
                objectRef3 = objectRef2;
                zzbwcVar2 = zzbwcVar;
                zzdbpVar2 = zzdbpVar;
                str3 = str2;
                longRef2.element = Duration.m6243timesUwyO8pc(longRef2.element, d2);
                zzbux zzbuxVarZzc22 = zzbwcVar2.zza.zzaq().zzc();
                this.zza = str3;
                this.zzb = zzdbpVar2;
                this.zzc = zzbwcVar2;
                this.zzd = objectRef3;
                this.zze = longRef2;
                this.zzf = objectRef3;
                this.zzg = i4;
                this.zzj = d2;
                this.zzh = i5;
                c = 3;
                this.zzk = 3;
                objZzd2 = zzbuxVarZzc22.zzd(str3, this);
                if (objZzd2 != coroutine_suspended) {
                    zzdbpVar6 = zzdbpVar2;
                    zzbwcVar = zzbwcVar2;
                    objectRef2 = objectRef3;
                    double d32 = d2;
                    i = i4;
                    d = d32;
                    Boolean bool2 = (Boolean) objZzd2;
                    T tCreateFailure22 = bool2;
                    if (bool2 == null) {
                    }
                    objectRef3.element = tCreateFailure22;
                    i3 = i5 + 1;
                    longRef = longRef2;
                    str2 = str3;
                    i7 = 2;
                    zzdbpVar = zzdbpVar6;
                    if (Result.m4802isFailureimpl(objectRef2.element)) {
                    }
                    t = objectRef2.element;
                    zzbwc zzbwcVar62 = this.zzl;
                    objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(t);
                    if (objM4798errorOrNullimpl != null) {
                    }
                    if (Result.m4803isSuccessimpl(t)) {
                    }
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }
        double d4 = this.zzj;
        long j4 = this.zzi;
        int i8 = this.zzg;
        Ref.ObjectRef objectRef7 = (Ref.ObjectRef) this.zze;
        Ref.ObjectRef objectRef8 = (Ref.ObjectRef) this.zzd;
        zzbwc zzbwcVar7 = (zzbwc) this.zzc;
        zzdbp zzdbpVar7 = (zzdbp) this.zzb;
        String str5 = (String) this.zza;
        ResultKt.throwOnFailure(obj);
        str = str5;
        zzdbpVar = zzdbpVar7;
        zzbwcVar = zzbwcVar7;
        objectRef2 = objectRef8;
        objectRef = objectRef7;
        j = j4;
        d = d4;
        i = i8;
        objZzd = obj;
        Boolean bool3 = (Boolean) objZzd;
        if (bool3 == null) {
            i2 = 1;
            tCreateFailure = Result.INSTANCE.createFailure(new IllegalStateException("fetchHasAvailableBackups returned null"));
        } else {
            i2 = 1;
            tCreateFailure = bool3;
        }
        objectRef.element = tCreateFailure;
        longRef = new Ref.LongRef();
        longRef.element = j;
        str2 = str;
        i3 = i2;
        if (Result.m4802isFailureimpl(objectRef2.element)) {
        }
        t = objectRef2.element;
        zzbwc zzbwcVar622 = this.zzl;
        objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(t);
        if (objM4798errorOrNullimpl != null) {
        }
        if (Result.m4803isSuccessimpl(t)) {
        }
        return Unit.INSTANCE;
    }
}
