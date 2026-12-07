package com.google.android.gms.internal.wear_companion;

import java.net.ConnectException;
import java.net.InetAddress;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzftz extends SuspendLambda implements Function2 {
    final /* synthetic */ zzfua zza;
    final /* synthetic */ InetAddress zzb;
    final /* synthetic */ Exception zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzftz(zzfua zzfuaVar, InetAddress inetAddress, Exception exc, Continuation continuation) {
        super(2, continuation);
        this.zza = zzfuaVar;
        this.zzb = inetAddress;
        this.zzc = exc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzftz(this.zza, this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzftz) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzixs value;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzixj builder = zzixt.zza();
        Intrinsics.checkNotNullParameter(builder, "builder");
        zzfua zzfuaVar = this.zza;
        switch (zzfty.zza[zzfuaVar.zzd.zzb().zza().ordinal()]) {
            case 1:
                value = zzixs.DISCONNECTED;
                break;
            case 2:
                value = zzixs.CELLULAR;
                break;
            case 3:
                value = zzixs.WIFI;
                break;
            case 4:
                value = zzixs.BLUETOOTH;
                break;
            case 5:
                value = zzixs.ETHERNET;
                break;
            case 6:
                value = zzixs.VPN;
                break;
            case 7:
                value = zzixs.WIFI_AWARE;
                break;
            case 8:
                value = zzixs.LOWPAN;
                break;
            default:
                value = zzixs.NETWORK_TYPE_OTHER;
                break;
        }
        Exception exc = this.zzc;
        InetAddress inetAddress = this.zzb;
        Intrinsics.checkNotNullParameter(value, "value");
        builder.zzb(value);
        builder.zzc(zzfua.zzd(zzfuaVar));
        zzixm value2 = zzfuaVar.zzf(inetAddress);
        Intrinsics.checkNotNullParameter(value2, "value");
        builder.zze(value2);
        builder.zza(exc == null);
        if (exc != null) {
            if (exc instanceof ConnectException) {
                zzizt.zza(zzixp.NETWORK_UNREACHABLE, builder);
            } else {
                zzizt.zza(zzixp.NETWORK_FAILURE_OTHER, builder);
            }
        }
        zzjjo zzjjoVarZzR = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzbpj zzbpjVar = zzfuaVar.zzc;
        zzcom zzcomVar = zzcom.zzn;
        zzizp zzizpVarZza = zzizp.zza.zza(zziys.zzc());
        zzizpVarZza.zze((zzixt) zzjjoVarZzR);
        Unit unit = Unit.INSTANCE;
        zzbpj.zzb(zzbpjVar, zzcomVar, zzizpVarZza.zza(), 0L, 4, null);
        return Unit.INSTANCE;
    }
}
