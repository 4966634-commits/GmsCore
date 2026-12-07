package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzhtr implements zzhtn {
    private final zzbla zza;

    public zzhtr(zzbla messageClientSender) {
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        this.zza = messageClientSender;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(String str, zzaja zzajaVar, Continuation continuation) {
        zzhtp zzhtpVar;
        if (continuation instanceof zzhtp) {
            zzhtpVar = (zzhtp) continuation;
            int i = zzhtpVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhtpVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhtpVar = new zzhtp(this, continuation);
            }
        }
        zzhtp zzhtpVar2 = zzhtpVar;
        Object objZzd = zzhtpVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhtpVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzd);
            zzaix zzaixVarZza = zzajb.zza();
            zzaixVarZza.zza(zzajaVar);
            byte[] bArrZzah = ((zzajb) zzaixVarZza.zzR()).zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            zzbla zzblaVar = this.zza;
            String strZza = zzakz.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzhtpVar2.zzd = zzajaVar;
            zzhtpVar2.zzc = 1;
            objZzd = zzbla.zzd(zzblaVar, str, strZza, bArrZzah, null, zzhtpVar2, 8, null);
            if (objZzd == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzajaVar = zzhtpVar2.zzd;
            ResultKt.throwOnFailure(objZzd);
        }
        byte[] bArr = (byte[]) objZzd;
        if (bArr == null) {
            return SuccessOrFailure.FAILURE;
        }
        try {
            Intrinsics.checkNotNullExpressionValue(zzaje.zza(bArr), "parseFrom(...)");
            String str2 = zzhts.zza;
            if (Log.isLoggable(str2, 4)) {
                String strName = zzajaVar.name();
                StringBuilder sb = new StringBuilder(String.valueOf(strName).length() + 32);
                sb.append("Set TetherConfig: ");
                sb.append(strName);
                sb.append(" to the watch.");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            return SuccessOrFailure.SUCCESS;
        } catch (zzjkj e) {
            String str3 = zzhts.zza;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Failed parsing TetherConfig response", 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str3, it2.next(), e);
                }
            }
            return SuccessOrFailure.FAILURE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0077 -> B:12:0x0033). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.wear_companion.zzhtn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str, ConnectionType connectionType, Continuation continuation) {
        zzhtq zzhtqVar;
        int i;
        zzaja zzajaVar;
        String str2;
        int i2;
        zzaja zzajaVar2;
        if (continuation instanceof zzhtq) {
            zzhtqVar = (zzhtq) continuation;
            int i3 = zzhtqVar.zze;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzhtqVar.zze = i3 - Integer.MIN_VALUE;
            } else {
                zzhtqVar = new zzhtq(this, continuation);
            }
        }
        Object obj = zzhtqVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zzhtqVar.zze;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            int i5 = zzhto.zza[connectionType.ordinal()];
            i = 3;
            if (i5 == 1) {
                zzajaVar = zzaja.TETHERED;
            } else if (i5 == 2) {
                zzajaVar = zzaja.STANDALONE;
            } else {
                if (i5 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                zzajaVar = zzaja.RESTRICTED;
            }
            zzaja zzajaVar3 = zzajaVar;
            str2 = str;
            i2 = 0;
            zzajaVar2 = zzajaVar3;
            if (i2 < i) {
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = zzhtqVar.zzb;
            int i6 = zzhtqVar.zza;
            zzajaVar2 = zzhtqVar.zzg;
            String str3 = zzhtqVar.zzf;
            ResultKt.throwOnFailure(obj);
            zzhtq zzhtqVar2 = zzhtqVar;
            int i7 = i6;
            str2 = str3;
            zzaja zzajaVar4 = zzajaVar2;
            zzhtq zzhtqVar3 = zzhtqVar2;
            if (!((SuccessOrFailure) obj).isSuccess()) {
                return SuccessOrFailure.SUCCESS;
            }
            i2++;
            i = i7;
            zzhtqVar = zzhtqVar3;
            zzajaVar2 = zzajaVar4;
            if (i2 < i) {
                return SuccessOrFailure.FAILURE;
            }
            zzhtqVar.zzf = str2;
            zzhtqVar.zzg = zzajaVar2;
            zzhtqVar.zza = i;
            zzhtqVar.zzb = i2;
            zzhtqVar.zze = 1;
            Object objZzc = zzc(str2, zzajaVar2, zzhtqVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzhtqVar2 = zzhtqVar;
            i7 = i;
            obj = objZzc;
            zzaja zzajaVar42 = zzajaVar2;
            zzhtq zzhtqVar32 = zzhtqVar2;
            if (!((SuccessOrFailure) obj).isSuccess()) {
            }
        }
    }
}
