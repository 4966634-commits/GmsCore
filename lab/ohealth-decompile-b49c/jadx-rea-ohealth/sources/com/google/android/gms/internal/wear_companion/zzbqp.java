package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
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
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;

/* loaded from: classes3.dex */
final class zzbqp extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbqq zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbqp(zzbqq zzbqqVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzbqqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbqp(this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbqp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f9, code lost:
    
        if (r12 != r0) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01bf  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00f9 -> B:40:0x00fb). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ChannelIterator it;
        String str;
        ChannelIterator channelIterator;
        Object objHasNext;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Channel channel = this.zzd.zzo;
            if (channel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("writeToWatchChannel");
                channel = null;
            }
            it = channel.iterator();
            this.zza = it;
            this.zzb = null;
            this.zzc = 1;
            objHasNext = it.hasNext(this);
            if (objHasNext != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ChannelIterator channelIterator2 = (ChannelIterator) this.zza;
            ResultKt.throwOnFailure(obj);
            channelIterator = channelIterator2;
            if (((Boolean) obj).booleanValue()) {
            }
            str = zzbqq.zzB;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            }
            return Unit.INSTANCE;
        }
        zzbf zzbfVar = (zzbf) this.zzb;
        channelIterator = (ChannelIterator) this.zza;
        ResultKt.throwOnFailure(obj);
        if (!((Boolean) obj).booleanValue()) {
            String str2 = zzbqq.zzB;
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                int iZzau = zzbfVar.zzau();
                StringBuilder sb = new StringBuilder(String.valueOf(iZzau).length() + 29);
                sb.append("error while writing message: ");
                sb.append(iZzau);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str2, it2.next());
                }
            }
            str = zzbqq.zzB;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            }
            return Unit.INSTANCE;
        }
        String str3 = zzbqq.zzB;
        if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
            int iZzau2 = zzbfVar.zzau();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iZzau2).length() + 22);
            sb2.append("successfully written: ");
            sb2.append(iZzau2);
            Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
            while (it3.hasNext()) {
                Log.d(str3, it3.next());
            }
        }
        it = channelIterator;
        this.zza = it;
        this.zzb = null;
        this.zzc = 1;
        objHasNext = it.hasNext(this);
        if (objHasNext != coroutine_suspended) {
            channelIterator = it;
            obj = objHasNext;
            if (((Boolean) obj).booleanValue()) {
                zzbfVar = (zzbf) channelIterator.next();
                zzbqq zzbqqVar = this.zzd;
                if (zzbqqVar.zza()) {
                    String str4 = zzbqq.zzB;
                    if (Log.isLoggable(str4, 5)) {
                        Iterator<String> it4 = StringsKt.chunked("Processing write channel while closed, aborting", 4064 - str4.length()).iterator();
                        while (it4.hasNext()) {
                            Log.w(str4, it4.next());
                        }
                    }
                    return Unit.INSTANCE;
                }
                String str5 = zzbqq.zzB;
                if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                    int iZzau3 = zzbfVar.zzau();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(iZzau3).length() + 17);
                    sb3.append("current message: ");
                    sb3.append(iZzau3);
                    Iterator<String> it5 = StringsKt.chunked(sb3.toString(), 4064 - str5.length()).iterator();
                    while (it5.hasNext()) {
                        Log.d(str5, it5.next());
                    }
                }
                zzcoz zzcozVar = zzbqqVar.zzr;
                if (zzcozVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("protoWriter");
                    zzcozVar = null;
                }
                SingleValueStream singleValueStreamZza = zzcozVar.zza(zzbfVar);
                this.zza = channelIterator;
                this.zzb = zzbfVar;
                this.zzc = 2;
                obj = singleValueStreamZza.await(this);
            }
            str = zzbqq.zzB;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it6 = StringsKt.chunked("stopped message writes", 4064 - str.length()).iterator();
                while (it6.hasNext()) {
                    Log.d(str, it6.next());
                }
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
