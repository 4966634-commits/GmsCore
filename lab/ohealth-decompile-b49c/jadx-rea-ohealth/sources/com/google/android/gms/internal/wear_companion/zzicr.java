package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.common.base.Optional;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.brotli.dec.b;

/* loaded from: classes3.dex */
final class zzicr extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzidf zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzicr(zzidf zzidfVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzidfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzicr zzicrVar = new zzicr(this.zzd, continuation);
        zzicrVar.zzc = obj;
        return zzicrVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzicr) create((zzasa) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        zzasa zzasaVar;
        zzasa zzasaVar2;
        byte[] bArr;
        zzbaf zzbafVarZzb;
        Optional optionalAbsent;
        Optional optionalAbsent2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzasa zzasaVar3 = (zzasa) this.zzc;
            zzidf zzidfVar = this.zzd;
            String[] strArr = zzidfVar.zzj;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("Received metadata", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[0], sb.toString());
                }
            }
            if (zzasaVar3.zze()) {
                if (zzasaVar3.zza()) {
                    byte[] bArrZzah = zzasaVar3.zzb().zzah();
                    Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
                    this.zzc = zzasaVar3;
                    this.zzb = 1;
                    if (zzidfVar.zzy(bArrZzah, this) != coroutine_suspended) {
                        zzasaVar = zzasaVar3;
                        zzbafVarZzb = zzasaVar.zzb();
                    }
                } else if (zzasaVar3.zzc()) {
                    byte[] bArrZzs = zzasaVar3.zzd().zzs();
                    Intrinsics.checkNotNull(bArrZzs);
                    this.zzc = zzasaVar3;
                    this.zza = bArrZzs;
                    this.zzb = 2;
                    if (zzidfVar.zzy(bArrZzs, this) != coroutine_suspended) {
                        zzasaVar2 = zzasaVar3;
                        bArr = bArrZzs;
                        Intrinsics.checkNotNull(bArr);
                        zzbafVarZzb = zzbaf.zzc(new b(new ByteArrayInputStream(bArr), 524288));
                        Intrinsics.checkNotNullExpressionValue(zzbafVarZzb, "parseFrom(...)");
                        zzasaVar = zzasaVar2;
                    }
                } else {
                    this.zzc = zzasaVar3;
                    this.zzb = 3;
                    Object objZzz = zzidfVar.zzz(this);
                    if (objZzz != coroutine_suspended) {
                        zzasaVar = zzasaVar3;
                        obj = objZzz;
                        zzbafVarZzb = (zzbaf) obj;
                    }
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        if (i == 1) {
            zzasaVar = (zzasa) this.zzc;
            ResultKt.throwOnFailure(obj);
            zzbafVarZzb = zzasaVar.zzb();
        } else if (i != 2) {
            zzasaVar = (zzasa) this.zzc;
            ResultKt.throwOnFailure(obj);
            zzbafVarZzb = (zzbaf) obj;
        } else {
            bArr = (byte[]) this.zza;
            zzasaVar2 = (zzasa) this.zzc;
            ResultKt.throwOnFailure(obj);
            Intrinsics.checkNotNull(bArr);
            zzbafVarZzb = zzbaf.zzc(new b(new ByteArrayInputStream(bArr), 524288));
            Intrinsics.checkNotNullExpressionValue(zzbafVarZzb, "parseFrom(...)");
            zzasaVar = zzasaVar2;
        }
        if (zzbafVarZzb != null) {
            zzidf zzidfVar2 = this.zzd;
            zzbpg zzbpgVar = zzidfVar2.zzm;
            List listZza = zzidfVar2.zzc.zza(zzbafVarZzb);
            zzidk zzidkVar = zzidfVar2.zzd;
            zzayf zzayfVarZzg = zzasaVar.zzg();
            Intrinsics.checkNotNullExpressionValue(zzayfVarZzg, "getComplicationStates(...)");
            List listZza2 = zzidkVar.zza(zzayfVarZzg);
            Integer numBoxInt = zzasaVar.zzh() ? Boxing.boxInt(zzasaVar.zzi()) : null;
            if (zzasaVar.zzj()) {
                optionalAbsent = zzioz.zza(zzasaVar.zzk());
            } else {
                optionalAbsent = Optional.absent();
                Intrinsics.checkNotNullExpressionValue(optionalAbsent, "absent(...)");
            }
            Optional optional = optionalAbsent;
            if (zzasaVar.zzl()) {
                optionalAbsent2 = zzioz.zza(zzasaVar.zzm().zza());
            } else {
                optionalAbsent2 = Optional.absent();
                Intrinsics.checkNotNull(optionalAbsent2);
            }
            zzbpgVar.zzb(new zzibe(listZza, listZza2, numBoxInt, optional, optionalAbsent2));
        }
        return Unit.INSTANCE;
    }
}
