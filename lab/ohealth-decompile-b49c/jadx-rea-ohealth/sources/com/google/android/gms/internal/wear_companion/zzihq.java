package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.heytap.accessory.constant.FastPairConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzihq extends SuspendLambda implements Function2 {
    final /* synthetic */ FavoriteWatchFace zza;
    final /* synthetic */ zziic zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzihq(FavoriteWatchFace favoriteWatchFace, zziic zziicVar, Continuation continuation) {
        super(2, continuation);
        this.zza = favoriteWatchFace;
        this.zzb = zziicVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzihq(this.zza, this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzihq) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        FavoriteWatchFace favoriteWatchFace = this.zza;
        zziic zziicVar = this.zzb;
        int favoriteId = favoriteWatchFace.getFavoriteId();
        String[] strArr = zziicVar.zzs;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked(zzifi.zza((byte) 20, favoriteId, "f:", " Removing favorite"), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        if (zziicVar.zzG.containsKey(Integer.valueOf(favoriteId))) {
            zziicVar.zzc().remove(Boxing.boxInt(favoriteId));
            zziicVar.zzl.zzl(zziicVar.zzf, favoriteId);
            String[] strArr2 = zziicVar.zzs;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str3 : StringsKt.chunked(zzifi.zza((byte) 19, favoriteId, "f:", " Removed favorite"), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.i(strArr2[0], sb2.toString());
                }
            }
        } else {
            String[] strArr3 = zziicVar.zzs;
            if (Log.isLoggable(strArr3[0], 5)) {
                for (String str5 : StringsKt.chunked(zzifi.zza(FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_SEEKER, favoriteId, "f:", " Tried to remove invalid favorite"), (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str6 = strArr3[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb3.append(str6);
                    sb3.append(" ");
                    sb3.append(str5);
                    Log.w(strArr3[0], sb3.toString());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
