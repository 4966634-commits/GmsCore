package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageOptions;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzblh implements zzbla {
    public static final zzble zza = new zzble(null);
    private static final String zzc;
    private final MessageClient zzb;

    static {
        String strZzb = zzbne.zzb("MessageClientSender");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzblh(MessageClient messageClient) {
        Intrinsics.checkNotNullParameter(messageClient, "messageClient");
        this.zzb = messageClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @SuppressLint({"RestrictedApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zze(zzblh zzblhVar, String str, String str2, byte[] bArr, MessageOptions messageOptions, Continuation continuation) {
        zzblg zzblgVar;
        Object objZzc;
        if (continuation instanceof zzblg) {
            zzblgVar = (zzblg) continuation;
            int i = zzblgVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzblgVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzblgVar = new zzblg(zzblhVar, continuation);
            }
        }
        Object obj = zzblgVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzblgVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str3 = zzc;
            if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 23 + String.valueOf(str2).length());
                sb.append("Sending request to ");
                sb.append(str);
                sb.append(" at ");
                sb.append(str2);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str3, it.next());
                }
            }
            nkm<byte[]> nkmVarSendRequest = messageOptions == null ? zzblhVar.zzb.sendRequest(str, str2, bArr) : zzblhVar.zzb.sendRequest(str, str2, bArr, messageOptions);
            Intrinsics.checkNotNull(nkmVarSendRequest);
            zzblgVar.zzd = str;
            zzblgVar.zze = str2;
            zzblgVar.zzc = 1;
            objZzc = zzbiy.zzc(nkmVarSendRequest, zzblgVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = zzblgVar.zze;
            str = zzblgVar.zzd;
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str4 = zzc;
            if (Log.isLoggable(str4, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Error while sending request", 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str4, it2.next(), exc);
                }
            }
            return null;
        }
        byte[] bArr2 = (byte[]) objZzc;
        String str5 = zzc;
        if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 33 + String.valueOf(str2).length());
            sb2.append("Got response successfully to ");
            sb2.append(str);
            sb2.append(" at ");
            sb2.append(str2);
            Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - str5.length()).iterator();
            while (it3.hasNext()) {
                Log.d(str5, it3.next());
            }
        }
        return bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzg(zzbpe zzbpeVar, String str, String str2, nkm task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.p()) {
            String str3 = zzc;
            if (Log.isLoggable(str3, zzbne.zza() ? 3 : 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 33 + String.valueOf(str2).length());
                sb.append("Message sent successfully to ");
                sb.append(str);
                sb.append(" at ");
                sb.append(str2);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str3, it.next());
                }
            }
            zzbpeVar.zzb(SuccessOrFailure.SUCCESS);
            return;
        }
        if (task.n()) {
            String str4 = zzc;
            if (Log.isLoggable(str4, 5)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 15 + String.valueOf(str2).length() + 10);
                sb2.append("Message to ");
                sb2.append(str);
                sb2.append(" at ");
                sb2.append(str2);
                sb2.append(" cancelled");
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str4, it2.next());
                }
            }
            zzbpeVar.zzb(SuccessOrFailure.FAILURE);
            return;
        }
        String str5 = zzc;
        Exception excK = task.k();
        Intrinsics.checkNotNull(excK);
        if (Log.isLoggable(str5, 6)) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 35 + String.valueOf(str2).length());
            sb3.append("Error while sending message to ");
            sb3.append(str);
            sb3.append(" at ");
            sb3.append(str2);
            Iterator<String> it3 = StringsKt.chunked(sb3.toString(), 4064 - str5.length()).iterator();
            while (it3.hasNext()) {
                Log.e(str5, it3.next(), excK);
            }
        }
        zzbpeVar.zzb(SuccessOrFailure.FAILURE);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbla
    public final SingleValueStream zza(final String node, final String path, byte[] payload, MessageOptions messageOptions) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(payload, "payload");
        final zzbpe zzbpeVar = new zzbpe(null);
        String str = zzc;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(node).length() + 23 + String.valueOf(path).length());
            sb.append("Sending message to ");
            sb.append(node);
            sb.append(" at ");
            sb.append(path);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        (messageOptions == null ? this.zzb.sendMessage(node, path, payload) : this.zzb.sendMessage(node, path, payload, messageOptions)).b(new lfd() { // from class: com.google.android.gms.internal.wear_companion.zzblf
            @Override // com.oplus.aiunit.vision.lfd
            public final /* synthetic */ void onComplete(nkm nkmVar) {
                zzblh.zzg(zzbpeVar, node, path, nkmVar);
            }
        });
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbla
    @SuppressLint({"RestrictedApi"})
    public final Object zzc(String str, String str2, byte[] bArr, MessageOptions messageOptions, Continuation continuation) {
        return zze(this, str, str2, bArr, messageOptions, continuation);
    }
}
