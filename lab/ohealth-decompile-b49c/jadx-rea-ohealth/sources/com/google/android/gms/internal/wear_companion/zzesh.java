package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.wearable.DataMap;
import com.google.android.libraries.wear.common.result.Result;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzesh extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzesi zzb;
    final /* synthetic */ Uri zzc;
    final /* synthetic */ DataMap zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzesh(zzesi zzesiVar, Uri uri, DataMap dataMap, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzesiVar;
        this.zzc = uri;
        this.zzd = dataMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzesh(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzesh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZza = ((Result) obj).getZza();
        } else {
            zzblv zzblvVar = this.zzb.zzb;
            this.zza = 1;
            objZza = zzblvVar.zza(this);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Uri uri = this.zzc;
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str = zzesj.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Failed to get local node id. Unable to filter out local events.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), exc);
                }
            }
        } else if (Intrinsics.areEqual(uri.getHost(), (String) objZza)) {
            String str2 = zzesj.zza;
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                String host = uri.getHost();
                StringBuilder sb = new StringBuilder(String.valueOf(host).length() + 42);
                sb.append("Data event is for local node. Ignoring. (");
                sb.append(host);
                sb.append(")");
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str2, it2.next());
                }
            }
            return Unit.INSTANCE;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return Unit.INSTANCE;
        }
        DataMap dataMap = this.zzd;
        zzacj zzacjVarZzb = zzack.zzb();
        zzacjVarZzb.zzb(dataMap);
        List listZzc = zzacjVarZzb.zza().zzc();
        Intrinsics.checkNotNullExpressionValue(listZzc, "getDismissalsList(...)");
        List list = listZzc;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList.add(((zzaci) it3.next()).zzb());
        }
        zzesi zzesiVar = this.zzb;
        List listZzd = zzesi.zzd(zzesiVar, lastPathSegment);
        String str3 = zzesj.zza;
        if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
            int size = arrayList.size();
            StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 35);
            sb2.append("Received ");
            sb2.append(size);
            sb2.append(" dismissal ids from watch.");
            Iterator<String> it4 = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
            while (it4.hasNext()) {
                Log.d(str3, it4.next());
            }
        }
        ArrayList<zzesf> arrayList2 = new ArrayList();
        for (Object obj2 : listZzd) {
            if (arrayList.contains(((zzesf) obj2).zza())) {
                arrayList2.add(obj2);
            }
        }
        for (zzesf zzesfVar : arrayList2) {
            String str4 = zzesj.zza;
            if (Log.isLoggable(str4, 3)) {
                String strZza = zzesfVar.zza();
                StringBuilder sb3 = new StringBuilder(strZza.length() + 54);
                sb3.append("Cancelling notification from watch with dismissal id ");
                sb3.append(strZza);
                sb3.append(".");
                Iterator<String> it5 = StringsKt.chunked(sb3.toString(), 4064 - str4.length()).iterator();
                while (it5.hasNext()) {
                    Log.d(str4, it5.next());
                }
            }
            zzciw.zza.zzc(zzesiVar.zza, zzezs.zzk, zzesfVar.zzb(), null, null);
            zzesiVar.zzc.zzc(zzesfVar.zzb());
        }
        return Unit.INSTANCE;
    }
}
