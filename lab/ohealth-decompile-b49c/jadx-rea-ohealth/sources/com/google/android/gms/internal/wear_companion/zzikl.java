package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzikl implements zzdsr {
    public static final zzikh zza = new zzikh(null);
    private static final String zze;
    private final WatchApi zzb;
    private final zzijd zzc;
    private final CoroutineDispatcher zzd;
    private final zzdrl zzf;

    static {
        String strZzb = zzbne.zzb("PhotoSyncStartListener");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzikl(zzdrl featureFlags, WatchApi watchApi, zzijd photoSyncManager, CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(photoSyncManager, "photoSyncManager");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.zzf = featureFlags;
        this.zzb = watchApi;
        this.zzc = photoSyncManager;
        this.zzd = mainDispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b3, code lost:
    
        r12 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00f6 -> B:38:0x00fa). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(List list, Continuation continuation) {
        zzikj zzikjVar;
        List arrayList;
        Iterator it;
        List list2;
        String peerId;
        Watch watch;
        if (continuation instanceof zzikj) {
            zzikjVar = (zzikj) continuation;
            int i = zzikjVar.zzf;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzikjVar.zzf = i - Integer.MIN_VALUE;
            } else {
                zzikjVar = new zzikj(this, continuation);
            }
        }
        Object objZzb = zzikjVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzikjVar.zzf;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            String str = zze;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(list).length() + 48);
                sb.append("Getting watches needed for photo sync, watches=");
                sb.append(list);
                sb.append(".");
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str, it2.next());
                }
            }
            arrayList = new ArrayList();
            it = list.iterator();
            if (!it.hasNext()) {
            }
        } else if (i2 == 1) {
            String str2 = zzikjVar.zzg;
            watch = (Watch) zzikjVar.zzc;
            Iterator it3 = (Iterator) zzikjVar.zzb;
            list2 = (List) zzikjVar.zza;
            ResultKt.throwOnFailure(objZzb);
            peerId = str2;
            it = it3;
            if (objZzb != WatchSetupStatus.FINISHED) {
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Watch watch2 = (Watch) zzikjVar.zzc;
            Iterator it4 = (Iterator) zzikjVar.zzb;
            List list3 = (List) zzikjVar.zza;
            ResultKt.throwOnFailure(objZzb);
            if (!((Boolean) objZzb).booleanValue()) {
                list3.add(watch2);
            }
            it = it4;
            arrayList = list3;
            if (!it.hasNext()) {
                watch = (Watch) it.next();
                peerId = watch.getPeerId();
                Flow<WatchSetupStatus> flow = watch.getSetupStatus().toFlow();
                zzikjVar.zza = arrayList;
                zzikjVar.zzb = it;
                zzikjVar.zzc = watch;
                zzikjVar.zzg = peerId;
                zzikjVar.zzf = 1;
                Object objFirst = FlowKt.first(flow, zzikjVar);
                if (objFirst != coroutine_suspended) {
                    list2 = arrayList;
                    objZzb = objFirst;
                    if (objZzb != WatchSetupStatus.FINISHED) {
                        zzijd zzijdVar = this.zzc;
                        zzikjVar.zza = list2;
                        zzikjVar.zzb = it;
                        zzikjVar.zzc = watch;
                        zzikjVar.zzg = null;
                        zzikjVar.zzf = 2;
                        objZzb = zzijdVar.zzb(peerId, zzikjVar);
                        if (objZzb != coroutine_suspended) {
                            Watch watch3 = watch;
                            it4 = it;
                            watch2 = watch3;
                            list3 = list2;
                            if (!((Boolean) objZzb).booleanValue()) {
                            }
                            it = it4;
                            arrayList = list3;
                            if (!it.hasNext()) {
                                return arrayList;
                            }
                        }
                    } else {
                        String str3 = zze;
                        if (Log.isLoggable(str3, 6)) {
                            Iterator<String> it5 = StringsKt.chunked(zzijf.zza((byte) 44, peerId, "WatchSetupStatus for peerId=", " is not FINISHED"), 4064 - str3.length()).iterator();
                            while (it5.hasNext()) {
                                Log.e(str3, it5.next());
                            }
                            arrayList = list2;
                        } else {
                            arrayList = list2;
                        }
                        if (!it.hasNext()) {
                        }
                    }
                }
                return coroutine_suspended;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzg(zzikl zziklVar, Result result) {
        Object zza2 = result.getZza();
        if (Result.m4803isSuccessimpl(zza2)) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zziklVar.zzd), null, null, new zzikk(zziklVar, (List) zza2, null), 3, null);
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza2);
        if (objM4798errorOrNullimpl != null) {
            String str = zze;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Failed retrieving paired watches.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        this.zzb.getPairedWatches().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zziki
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzikl.zzg(this.zza, (Result) obj);
            }
        });
    }
}
