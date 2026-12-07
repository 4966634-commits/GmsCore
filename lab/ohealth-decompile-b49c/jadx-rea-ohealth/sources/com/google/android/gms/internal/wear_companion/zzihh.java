package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import java.util.List;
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
final class zzihh extends SuspendLambda implements Function2 {
    final /* synthetic */ FavoriteWatchFace zza;
    final /* synthetic */ zziic zzb;
    final /* synthetic */ int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzihh(FavoriteWatchFace favoriteWatchFace, zziic zziicVar, int i, Continuation continuation) {
        super(2, continuation);
        this.zza = favoriteWatchFace;
        this.zzb = zziicVar;
        this.zzc = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzihh(this.zza, this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzihh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        FavoriteWatchFace favoriteWatchFace = this.zza;
        zziic zziicVar = this.zzb;
        int favoriteId = favoriteWatchFace.getFavoriteId();
        String[] strArr = zziicVar.zzs;
        boolean zIsLoggable = Log.isLoggable(strArr[0], 4);
        int i = this.zzc;
        if (zIsLoggable) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(favoriteId).length() + 31 + String.valueOf(i).length());
            sb.append("f:");
            sb.append(favoriteId);
            sb.append(" Moving favorite to position ");
            sb.append(i);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        if (!zziicVar.zzG.containsKey(Integer.valueOf(favoriteId))) {
            String[] strArr2 = zziicVar.zzs;
            if (Log.isLoggable(strArr2[0], 5)) {
                for (String str3 : StringsKt.chunked(zzifi.zza((byte) 33, favoriteId, "f:", " Tried to move invalid favorite"), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb3.append(str4);
                    sb3.append(" ");
                    sb3.append(str3);
                    Log.w(strArr2[0], sb3.toString());
                }
            }
        } else if (i < zziicVar.zzE.size()) {
            zziicVar.zzE.remove(Boxing.boxInt(favoriteId));
            zziicVar.zzE.add(i, Boxing.boxInt(favoriteId));
            zziicVar.zzl.zzm(zziicVar.zzf, zziicVar.zzE);
            String[] strArr3 = zziicVar.zzs;
            if (Log.isLoggable(strArr3[0], 4)) {
                int length2 = (4063 - strArr3[1].length()) - strArr3[0].length();
                List list = zziicVar.zzE;
                StringBuilder sb4 = new StringBuilder(String.valueOf(favoriteId).length() + 43 + String.valueOf(list).length() + 1);
                sb4.append("f:");
                sb4.append(favoriteId);
                sb4.append(" Favorites list order after re-ordering: ");
                sb4.append(list);
                sb4.append(".");
                for (String str5 : StringsKt.chunked(sb4.toString(), length2)) {
                    String str6 = strArr3[1];
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb5.append(str6);
                    sb5.append(" ");
                    sb5.append(str5);
                    Log.i(strArr3[0], sb5.toString());
                }
            }
        } else {
            String[] strArr4 = zziicVar.zzs;
            if (Log.isLoggable(strArr4[0], 5)) {
                int length3 = (4063 - strArr4[1].length()) - strArr4[0].length();
                StringBuilder sb6 = new StringBuilder(String.valueOf(favoriteId).length() + 47 + String.valueOf(i).length());
                sb6.append("f:");
                sb6.append(favoriteId);
                sb6.append(" Tried to move favorite to invalid position: ");
                sb6.append(i);
                for (String str7 : StringsKt.chunked(sb6.toString(), length3)) {
                    String str8 = strArr4[1];
                    StringBuilder sb7 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                    sb7.append(str8);
                    sb7.append(" ");
                    sb7.append(str7);
                    Log.w(strArr4[0], sb7.toString());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
