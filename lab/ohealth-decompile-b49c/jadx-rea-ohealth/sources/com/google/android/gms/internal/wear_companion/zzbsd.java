package com.google.android.gms.internal.wear_companion;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelIterator;

/* loaded from: classes3.dex */
final class zzbsd extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbse zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbsd(zzbse zzbseVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzbseVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbsd(this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbsd) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0183, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r8, r9, r12) != r0) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0188  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0185 -> B:10:0x003b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ChannelIterator it;
        ChannelIterator channelIterator;
        byte[] bArr;
        com.google.android.libraries.wear.companion.accounts.internal.zzs zzsVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            it = this.zzd.zza().iterator();
        } else {
            if (i == 1) {
                it = (ChannelIterator) this.zza;
                ResultKt.throwOnFailure(obj);
                if (((Boolean) obj).booleanValue()) {
                    String str = zzbsf.zza;
                    if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                        Iterator<String> it2 = StringsKt.chunked("stopped writes to SmartSetup", 4064 - str.length()).iterator();
                        while (it2.hasNext()) {
                            Log.d(str, it2.next());
                        }
                    }
                    return Unit.INSTANCE;
                }
                byte[] bArr2 = (byte[]) it.next();
                String str2 = zzbsf.zza;
                if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                    int length = bArr2.length;
                    StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 17);
                    sb.append("current payload: ");
                    sb.append(length);
                    Iterator<String> it3 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                    while (it3.hasNext()) {
                        Log.d(str2, it3.next());
                    }
                }
                zzbse zzbseVar = this.zzd;
                com.google.android.libraries.wear.companion.accounts.internal.zzt zztVar = zzbseVar.zzg;
                ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = zzbseVar.zzq;
                if (autoCloseOutputStream == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("outputStream");
                    autoCloseOutputStream = null;
                }
                this.zza = it;
                this.zzb = bArr2;
                this.zzc = 2;
                Object objZza = zztVar.zza(bArr2, autoCloseOutputStream, this);
                if (objZza != coroutine_suspended) {
                    ChannelIterator channelIterator2 = it;
                    bArr = bArr2;
                    obj = objZza;
                    channelIterator = channelIterator2;
                    zzsVar = (com.google.android.libraries.wear.companion.accounts.internal.zzs) obj;
                    if (zzsVar instanceof com.google.android.libraries.wear.companion.accounts.internal.zzr) {
                    }
                    it = channelIterator;
                }
                return coroutine_suspended;
            }
            if (i != 2) {
                it = (ChannelIterator) this.zza;
                ResultKt.throwOnFailure(obj);
            } else {
                bArr = (byte[]) this.zzb;
                channelIterator = (ChannelIterator) this.zza;
                ResultKt.throwOnFailure(obj);
                zzsVar = (com.google.android.libraries.wear.companion.accounts.internal.zzs) obj;
                if (zzsVar instanceof com.google.android.libraries.wear.companion.accounts.internal.zzr) {
                    String str3 = zzbsf.zza;
                    if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                        int length2 = bArr.length;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(length2).length() + 22);
                        sb2.append("successfully written: ");
                        sb2.append(length2);
                        Iterator<String> it4 = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
                        while (it4.hasNext()) {
                            Log.d(str3, it4.next());
                        }
                    }
                } else if (zzsVar instanceof com.google.android.libraries.wear.companion.accounts.internal.zzq) {
                    String str4 = zzbsf.zza;
                    if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                        int length3 = bArr.length;
                        StringBuilder sb3 = new StringBuilder(String.valueOf(length3).length() + 29);
                        sb3.append("error while writing message: ");
                        sb3.append(length3);
                        Iterator<String> it5 = StringsKt.chunked(sb3.toString(), 4064 - str4.length()).iterator();
                        while (it5.hasNext()) {
                            Log.d(str4, it5.next());
                        }
                    }
                    zzbse zzbseVar2 = this.zzd;
                    CoroutineDispatcher coroutineDispatcher = zzbseVar2.zzh;
                    zzbsc zzbscVar = new zzbsc(zzbseVar2, zzsVar, null);
                    this.zza = channelIterator;
                    this.zzb = null;
                    this.zzc = 3;
                }
                it = channelIterator;
            }
        }
        this.zza = it;
        this.zzb = null;
        this.zzc = 1;
        obj = it.hasNext(this);
        if (obj != coroutine_suspended) {
            if (((Boolean) obj).booleanValue()) {
            }
        }
        return coroutine_suspended;
    }
}
