package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.util.Log;
import androidx.camera.video.AudioStats;
import com.google.android.libraries.wear.companion.watchfaces.WatchFaceFlavor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zziho extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    final /* synthetic */ zziic zza;
    final /* synthetic */ ComponentName zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziho(zziic zziicVar, ComponentName componentName, String str, Continuation continuation) {
        super(2, continuation);
        this.zza = zziicVar;
        this.zzb = componentName;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zziho(this.zza, this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zziho) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zziic zziicVar = this.zza;
        Map map = zziicVar.zzB;
        ComponentName componentName = this.zzb;
        zzifg zzifgVar = (zzifg) map.get(componentName);
        if (zzifgVar == null) {
            String[] strArr = zziicVar.zzs;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Ignoring removed flavor", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
            return Unit.INSTANCE;
        }
        List<WatchFaceFlavor> flavors = zzifgVar.getFlavors();
        final String str3 = this.zzc;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : flavors) {
            if (!Intrinsics.areEqual(((WatchFaceFlavor) obj2).getId(), str3)) {
                arrayList.add(obj2);
            }
        }
        zziicVar.zzB.put(componentName, zzifg.zze(zzifgVar, null, null, null, null, null, false, false, null, null, AudioStats.AUDIO_AMPLITUDE_NONE, 0, arrayList, 2047, null));
        Set set = (Set) zziicVar.zzd().get(componentName);
        if (set != null) {
            final Function1 function1 = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzihn
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj3) {
                    return new Boolean(Intrinsics.areEqual(((zzhys) obj3).zza(), str3));
                }
            };
            Boxing.boxBoolean(set.removeIf(new Predicate() { // from class: com.google.android.gms.internal.wear_companion.zzihm
                @Override // java.util.function.Predicate
                public final /* synthetic */ boolean test(Object obj3) {
                    return ((Boolean) function1.invoke(obj3)).booleanValue();
                }
            }));
        }
        zziicVar.zzaq();
        return Unit.INSTANCE;
    }
}
