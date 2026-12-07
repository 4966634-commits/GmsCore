package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothSocket;
import java.io.IOException;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;

/* loaded from: classes3.dex */
final class zzfsw extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ Channel zzb;
    final /* synthetic */ zzftd zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfsw(Channel channel, zzftd zzftdVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = channel;
        this.zzc = zzftdVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfsw zzfswVar = new zzfsw(this.zzb, this.zzc, continuation);
        zzfswVar.zzd = obj;
        return zzfswVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfsw) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0029 -> B:11:0x002c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws IOException {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            coroutineScope = (CoroutineScope) this.zzd;
            ResultKt.throwOnFailure(obj);
            zzfsh zzfshVar = (zzfsh) obj;
            String address = zzfshVar.zza().getRemoteDevice().getAddress();
            zzftd zzftdVar = this.zzc;
            zzbmy zzbmyVar = zzftdVar.zzj;
            String strZzb = zzfshVar.zzb();
            StringBuilder sb = new StringBuilder(String.valueOf(address).length() + 6 + String.valueOf(strZzb).length());
            sb.append("CONN ");
            sb.append(address);
            sb.append(":");
            sb.append(strZzb);
            zzbmz.zza(zzbmyVar, sb.toString());
            BluetoothSocket bluetoothSocketZza = zzfshVar.zza();
            zzbmh zzbmhVar = zzftdVar.zzc;
            zzfsd zzfsdVar = zzftdVar.zzf;
            Channel channel = zzftdVar.zzd;
            Channel channel2 = zzftdVar.zze;
            Map map = zzftdVar.zzk;
            Object zzfweVar = map.get(address);
            if (zzfweVar == null) {
                zzfweVar = new zzfwe(new zzbnn(zzftd.zzw), new zzbnn(zzftd.zzw));
                map.put(address, zzfweVar);
            }
            zzfva zzfvaVar = new zzfva(bluetoothSocketZza, zzbmhVar, zzfsdVar, channel, channel2, (zzfwe) zzfweVar);
            zzftdVar.zzm.put(address, zzfvaVar);
            zzfvaVar.zza(coroutineScope);
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                Channel channel3 = this.zzb;
                this.zzd = coroutineScope;
                this.zza = 1;
                obj = channel3.receive(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzfsh zzfshVar2 = (zzfsh) obj;
                String address2 = zzfshVar2.zza().getRemoteDevice().getAddress();
                zzftd zzftdVar2 = this.zzc;
                zzbmy zzbmyVar2 = zzftdVar2.zzj;
                String strZzb2 = zzfshVar2.zzb();
                StringBuilder sb2 = new StringBuilder(String.valueOf(address2).length() + 6 + String.valueOf(strZzb2).length());
                sb2.append("CONN ");
                sb2.append(address2);
                sb2.append(":");
                sb2.append(strZzb2);
                zzbmz.zza(zzbmyVar2, sb2.toString());
                BluetoothSocket bluetoothSocketZza2 = zzfshVar2.zza();
                zzbmh zzbmhVar2 = zzftdVar2.zzc;
                zzfsd zzfsdVar2 = zzftdVar2.zzf;
                Channel channel4 = zzftdVar2.zzd;
                Channel channel22 = zzftdVar2.zze;
                Map map2 = zzftdVar2.zzk;
                Object zzfweVar2 = map2.get(address2);
                if (zzfweVar2 == null) {
                }
                zzfva zzfvaVar2 = new zzfva(bluetoothSocketZza2, zzbmhVar2, zzfsdVar2, channel4, channel22, (zzfwe) zzfweVar2);
                zzftdVar2.zzm.put(address2, zzfvaVar2);
                zzfvaVar2.zza(coroutineScope);
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                    return Unit.INSTANCE;
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.zzd;
            if (CoroutineScopeKt.isActive(coroutineScope)) {
            }
        }
    }
}
