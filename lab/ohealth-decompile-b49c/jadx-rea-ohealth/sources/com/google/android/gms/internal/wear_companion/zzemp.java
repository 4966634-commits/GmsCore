package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
final class zzemp extends SuspendLambda implements Function2 {
    final /* synthetic */ zzemq zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzaau zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzemp(zzemq zzemqVar, String str, zzaau zzaauVar, Continuation continuation) {
        super(2, continuation);
        this.zza = zzemqVar;
        this.zzb = str;
        this.zzc = zzaauVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzemp(this.zza, this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzemp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            MessageClient messageClient = this.zza.zzd;
            String str = this.zzb;
            String strZza = zzaav.zzd.zza();
            zzaau zzaauVar = this.zzc;
            messageClient.sendMessage(str, strZza, zzaauVar.zzah());
            String str2 = zzemq.zzg;
            if (Log.isLoggable(str2, 4)) {
                int iZze = zzaauVar.zze();
                String string$ar$edu$560350c7_0 = AbstractJsonLexerKt.NULL;
                StringBuilder sb = new StringBuilder(String.valueOf(iZze != 0 ? zzabn.toString$ar$edu$560350c7_0(iZze) : AbstractJsonLexerKt.NULL).length() + 17);
                sb.append("Transfer update: ");
                if (iZze != 0) {
                    string$ar$edu$560350c7_0 = zzabn.toString$ar$edu$560350c7_0(iZze);
                }
                sb.append((Object) string$ar$edu$560350c7_0);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
        } catch (CancellationException e) {
            String str3 = zzemq.zzg;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Sending route transfer update cancelled.", 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str3, it2.next(), e);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
