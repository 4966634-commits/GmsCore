package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.tiles.model.TilesModel;
import com.google.android.libraries.wear.companion.watch.Watch;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhuq extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhus zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhuq(zzhus zzhusVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhusVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhuq(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhuq) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzhus zzhusVar = this.zzb;
            String str = this.zzc;
            Watch watchByPeerId = zzhusVar.zzc.getWatchByPeerId(str);
            TilesModel tilesModel = watchByPeerId != null ? watchByPeerId.getTilesModel() : null;
            if (tilesModel == null) {
                String[] strArr = zzhut.zza;
                if (Log.isLoggable(strArr[0], 5)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 88);
                    sb.append("Could not retrieve a TilesModel for watch ");
                    sb.append(str);
                    sb.append(", unable to refresh tiles after watch transfer");
                    for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                        String str3 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                        sb2.append(str3);
                        sb2.append(" ");
                        sb2.append(str2);
                        Log.w(strArr[0], sb2.toString());
                    }
                }
            } else {
                String[] strArr2 = zzhut.zza;
                if (Log.isLoggable(strArr2[0], 4)) {
                    for (String str4 : StringsKt.chunked("Refreshing tiles on TilesModel", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str5 = strArr2[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                        sb3.append(str5);
                        sb3.append(" ");
                        sb3.append(str4);
                        Log.i(strArr2[0], sb3.toString());
                    }
                }
                this.zza = 1;
                if (((zzhwf) tilesModel).zza(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
