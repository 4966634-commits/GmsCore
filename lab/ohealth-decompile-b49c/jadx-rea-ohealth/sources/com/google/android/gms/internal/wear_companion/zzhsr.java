package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes3.dex */
public final class zzhsr implements com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb {
    public static final /* synthetic */ int zza = 0;
    private static final zzhsk zzb = new zzhsk(null);
    private static final zzdbp zzd = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[WatchSetupStatusModel]");
    private final zzhrv zzc;

    public zzhsr(zzhrv watchSetupStatusEntityDao) {
        Intrinsics.checkNotNullParameter(watchSetupStatusEntityDao, "watchSetupStatusEntityDao");
        this.zzc = watchSetupStatusEntityDao;
    }

    @Override // com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb
    public final Object zza(String str, Continuation continuation) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return this.zzc.zzd(lowerCase, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb
    public final Flow zzb(String address) {
        Intrinsics.checkNotNullParameter(address, "address");
        String lowerCase = address.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return this.zzc.zze(lowerCase);
    }

    @Override // com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb
    public final Flow zzc(String address) {
        Intrinsics.checkNotNullParameter(address, "address");
        String lowerCase = address.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new zzhsp(this.zzc.zzf(lowerCase));
    }

    @Override // com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb
    public final Object zzd(String str, final WatchSetupStatus watchSetupStatus, Continuation continuation) {
        final String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        zzd.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhsm
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i = zzhsr.zza;
                WatchSetupStatus watchSetupStatus2 = watchSetupStatus;
                int length = String.valueOf(watchSetupStatus2).length();
                String str2 = lowerCase;
                StringBuilder sb = new StringBuilder(length + 31 + String.valueOf(str2).length());
                sb.append("Saving SetupStatus: ");
                sb.append(watchSetupStatus2);
                sb.append(" for node: ");
                sb.append(str2);
                return sb.toString();
            }
        });
        Object objZza = this.zzc.zza(new zzhrt(lowerCase, watchSetupStatus), continuation);
        return objZza == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZza : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(List list, Continuation continuation) {
        zzhsq zzhsqVar;
        final List list2;
        if (continuation instanceof zzhsq) {
            zzhsqVar = (zzhsq) continuation;
            int i = zzhsqVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhsqVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhsqVar = new zzhsq(this, continuation);
            }
        }
        Object obj = zzhsqVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhsqVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            List list3 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                arrayList.add(lowerCase);
            }
            zzhrv zzhrvVar = this.zzc;
            zzhsqVar.zza = arrayList;
            zzhsqVar.zzd = 1;
            Object objZzg = zzhrvVar.zzg(arrayList, zzhsqVar);
            if (objZzg == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objZzg;
            list2 = arrayList;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) zzhsqVar.zza;
            ResultKt.throwOnFailure(obj);
        }
        final int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 0) {
            zzd.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhsl
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i3 = zzhsr.zza;
                    int i4 = iIntValue;
                    int length = String.valueOf(i4).length();
                    List list4 = list2;
                    StringBuilder sb = new StringBuilder(length + 28 + String.valueOf(list4).length());
                    sb.append("Removed ");
                    sb.append(i4);
                    sb.append(" SetupStatus not in ");
                    sb.append(list4);
                    return sb.toString();
                }
            });
        }
        return Unit.INSTANCE;
    }
}
