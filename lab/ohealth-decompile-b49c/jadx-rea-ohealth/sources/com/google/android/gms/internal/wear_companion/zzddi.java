package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzddi extends SuspendLambda implements Function1 {
    int zza;
    final /* synthetic */ zzddj zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ String zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzddi(zzddj zzddjVar, String str, boolean z, String str2, Continuation continuation) {
        super(1, continuation);
        this.zzb = zzddjVar;
        this.zzc = str;
        this.zzd = z;
        this.zze = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzddi(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzddi) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x030f, code lost:
    
        if (r1.zze(r14, r13) == r0) goto L108;
     */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02f9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        String str;
        zzdco zzdcoVar;
        String str2;
        zzdco zzdcoVar2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                zzddj zzddjVar = this.zzb;
                str = this.zze;
                zzdcoVar = zzddjVar.zzb;
                this.zza = 2;
                if (zzdcoVar.zze(str, this) != coroutine_suspended) {
                    zzddj zzddjVar2 = this.zzb;
                    str2 = this.zzc;
                    zzddjVar2.zzv(str2);
                    zzdcoVar2 = zzddjVar2.zzb;
                    this.zza = 4;
                    if (zzdcoVar2.zzf(str2, this) != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i != 2 && i != 3) {
                ResultKt.throwOnFailure(obj);
                if (i == 4) {
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            zzddj zzddjVar22 = this.zzb;
            str2 = this.zzc;
            zzddjVar22.zzv(str2);
            zzdcoVar2 = zzddjVar22.zzb;
            this.zza = 4;
            if (zzdcoVar2.zzf(str2, this) != coroutine_suspended) {
                String str3 = this.zze;
                if (str3 != null && !StringsKt.isBlank(str3)) {
                    zzdco zzdcoVar3 = this.zzb.zzb;
                    this.zza = 5;
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        ResultKt.throwOnFailure(obj);
        zzddj zzddjVar3 = this.zzb;
        String str4 = this.zzc;
        List listZzt = zzddj.zzt(zzddjVar3, str4);
        String str5 = this.zze;
        if (!(listZzt instanceof Collection) || !listZzt.isEmpty()) {
            Iterator it = listZzt.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((WatchProfileInfo) it.next()).getIccid(), str5)) {
                    boolean z = this.zzd;
                    String strZzd = zzdgx.zzd();
                    if (Log.isLoggable(strZzd, 4)) {
                        StringBuilder sb = new StringBuilder(String.valueOf(str5).length() + 30 + String.valueOf(z).length());
                        sb.append("Updating profile [");
                        sb.append(str5);
                        sb.append("] status to ");
                        sb.append(z);
                        Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - strZzd.length()).iterator();
                        while (it2.hasNext()) {
                            Log.i(strZzd, it2.next());
                        }
                    }
                    if (z) {
                        String strZzd2 = zzdgx.zzd();
                        if (zzbne.zza() ? Log.isLoggable(strZzd2, 3) : Log.isLoggable(strZzd2, 4)) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 48);
                            sb2.append("Enabling profile [");
                            sb2.append(str5);
                            sb2.append("], disable all other profiles.");
                            Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - strZzd2.length()).iterator();
                            while (it3.hasNext()) {
                                Log.d(strZzd2, it3.next());
                            }
                        }
                        List<WatchProfileInfo> listZzt2 = zzddj.zzt(zzddjVar3, str4);
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzt2, 10));
                        for (WatchProfileInfo watchProfileInfo : listZzt2) {
                            arrayList.add(zzddj.zzu(zzddjVar3, watchProfileInfo, Intrinsics.areEqual(watchProfileInfo.getIccid(), str5)));
                        }
                    } else {
                        String strZzd3 = zzdgx.zzd();
                        if (zzbne.zza() ? Log.isLoggable(strZzd3, 3) : Log.isLoggable(strZzd3, 4)) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 51);
                            sb3.append("Disabling profile [");
                            sb3.append(str5);
                            sb3.append("], keep other profiles the same.");
                            Iterator<String> it4 = StringsKt.chunked(sb3.toString(), 4064 - strZzd3.length()).iterator();
                            while (it4.hasNext()) {
                                Log.d(strZzd3, it4.next());
                            }
                        }
                        List<WatchProfileInfo> listZzt3 = zzddj.zzt(zzddjVar3, str4);
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzt3, 10));
                        for (WatchProfileInfo watchProfileInfo2 : listZzt3) {
                            arrayList.add(zzddj.zzu(zzddjVar3, watchProfileInfo2, Intrinsics.areEqual(watchProfileInfo2.getIccid(), str5) ? z : watchProfileInfo2.getEnabled()));
                        }
                    }
                    List list = (List) zzddjVar3.zzj().get(str4);
                    if (list != null) {
                        list.clear();
                    }
                    Map mapZzj = zzddjVar3.zzj();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(arrayList);
                    mapZzj.put(str4, arrayList2);
                    zzddjVar3.zzv(str4);
                    if (z) {
                        String strZzd4 = zzdgx.zzd();
                        if (zzbne.zza() ? Log.isLoggable(strZzd4, 3) : Log.isLoggable(strZzd4, 4)) {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(str5).length() + 79);
                            sb4.append("Updating profile cache DB: set profile [");
                            sb4.append(str5);
                            sb4.append("] to enabled and all others to disabled");
                            Iterator<String> it5 = StringsKt.chunked(sb4.toString(), 4064 - strZzd4.length()).iterator();
                            while (it5.hasNext()) {
                                Log.d(strZzd4, it5.next());
                            }
                        }
                        zzdco zzdcoVar4 = zzddjVar3.zzb;
                        this.zza = 1;
                        if (zzdcoVar4.zzf(str4, this) != coroutine_suspended) {
                            zzddj zzddjVar4 = this.zzb;
                            str = this.zze;
                            zzdcoVar = zzddjVar4.zzb;
                            this.zza = 2;
                            if (zzdcoVar.zze(str, this) != coroutine_suspended) {
                            }
                        }
                    } else {
                        String strZzd5 = zzdgx.zzd();
                        if (zzbne.zza() ? Log.isLoggable(strZzd5, 3) : Log.isLoggable(strZzd5, 4)) {
                            StringBuilder sb5 = new StringBuilder(String.valueOf(str5).length() + 53);
                            sb5.append("Updating profile cache DB: set profile [");
                            sb5.append(str5);
                            sb5.append("] to disabled");
                            Iterator<String> it6 = StringsKt.chunked(sb5.toString(), 4064 - strZzd5.length()).iterator();
                            while (it6.hasNext()) {
                                Log.d(strZzd5, it6.next());
                            }
                        }
                        zzdco zzdcoVar5 = zzddjVar3.zzb;
                        this.zza = 3;
                        if (zzdcoVar5.zzf(str5, this) != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
            }
        }
        String strZzd6 = zzdgx.zzd();
        if (Log.isLoggable(strZzd6, 5)) {
            Iterator<String> it7 = StringsKt.chunked("Unable to update profile status, profile not found: ".concat(String.valueOf(str5)), 4064 - strZzd6.length()).iterator();
            while (it7.hasNext()) {
                Log.w(strZzd6, it7.next());
            }
        }
        zzddj zzddjVar222 = this.zzb;
        str2 = this.zzc;
        zzddjVar222.zzv(str2);
        zzdcoVar2 = zzddjVar222.zzb;
        this.zza = 4;
        if (zzdcoVar2.zzf(str2, this) != coroutine_suspended) {
        }
        return coroutine_suspended;
    }
}
