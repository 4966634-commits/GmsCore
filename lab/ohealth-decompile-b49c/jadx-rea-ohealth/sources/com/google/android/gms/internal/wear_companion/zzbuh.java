package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzbuh extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    int zzb;
    final /* synthetic */ zzbui zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbuh(zzbui zzbuiVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzbuiVar;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbuh(this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbuh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0038 -> B:11:0x003b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        final int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            i = this.zza;
            ResultKt.throwOnFailure(obj);
            zzbuh zzbuhVar = this;
            byte[] bArr = (byte[]) obj;
            if (bArr == null) {
                zzbui zzbuiVar = zzbuhVar.zzc;
                zzbuiVar.zzf = true;
                zzbui.zze(zzbuiVar, bArr);
                return Unit.INSTANCE;
            }
            zzbuhVar.zzc.zze.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbuf
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i2 = i;
                    int length = String.valueOf(i2).length();
                    String str = i2 == 1 ? "time" : "times";
                    StringBuilder sb = new StringBuilder(length + 19 + str.length());
                    sb.append("response null for ");
                    sb.append(i2);
                    sb.append(" ");
                    sb.append(str);
                    return sb.toString();
                }
            });
            i++;
            this = zzbuhVar;
            if (i < 4) {
                this.zzc.zze.zzg(zzbug.zza);
                return Unit.INSTANCE;
            }
            zzbui zzbuiVar2 = this.zzc;
            String str = this.zzd;
            zzbla zzblaVar = zzbuiVar2.zzc;
            String strZza = zzamv.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            this.zza = i;
            this.zzb = 1;
            zzbuhVar = this;
            obj = zzbla.zzd(zzblaVar, str, strZza, null, null, zzbuhVar, 12, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            byte[] bArr2 = (byte[]) obj;
            if (bArr2 == null) {
            }
        } else {
            ResultKt.throwOnFailure(obj);
            i = 1;
            if (i < 4) {
            }
        }
    }
}
