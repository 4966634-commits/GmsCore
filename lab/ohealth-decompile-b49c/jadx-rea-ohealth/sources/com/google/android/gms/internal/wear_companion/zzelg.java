package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.wearable.MessageClient;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
final class zzelg extends SuspendLambda implements Function2 {
    final /* synthetic */ zzelh zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ int zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzelg(zzelh zzelhVar, String str, String str2, int i, Continuation continuation) {
        super(2, continuation);
        this.zza = zzelhVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzelg(this.zza, this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzelg) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            MessageClient messageClient = this.zza.zzd;
            String str = this.zzb;
            String strZza = zzaav.zzh.zza();
            String str2 = this.zzc;
            int i = this.zzd;
            zzabj zzabjVarZza = zzabk.zza();
            zzabjVarZza.zzb(i);
            zzabjVarZza.zza(str2);
            zzjjo zzjjoVarZzR = zzabjVarZza.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            messageClient.sendMessage(str, strZza, ((zzabk) zzjjoVarZzR).zzah());
            String str3 = zzelh.zzg;
            if (Log.isLoggable(str3, 4)) {
                String string$ar$edu$29203834_0 = AbstractJsonLexerKt.NULL;
                StringBuilder sb = new StringBuilder(String.valueOf(i != 0 ? zzabe.toString$ar$edu$29203834_0(i) : AbstractJsonLexerKt.NULL).length() + 26);
                sb.append("Availability status sent: ");
                if (i != 0) {
                    string$ar$edu$29203834_0 = zzabe.toString$ar$edu$29203834_0(i);
                }
                sb.append((Object) string$ar$edu$29203834_0);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str3, it.next());
                }
            }
        } catch (ApiException e) {
            String str4 = zzelh.zzg;
            if (Log.isLoggable(str4, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Sending route transfer update cancelled.", 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str4, it2.next(), e);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
