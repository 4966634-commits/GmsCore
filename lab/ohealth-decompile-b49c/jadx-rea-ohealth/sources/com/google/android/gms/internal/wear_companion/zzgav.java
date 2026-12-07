package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationPermissionStateType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzgav extends zzgao {
    private final CoroutineDispatcher zzb;

    public zzgav(CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.zzb = dispatcher;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgao
    public final /* synthetic */ Object zzi(zzgab appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        return new zzgat(appKey.zza(), appKey.zzb() == AppType.PHONE_WORK_PROFILE);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgao
    /* renamed from: zzn, reason: merged with bridge method [inline-methods] */
    public final zzgau zzj(zzgct zzgctVar, zzgau zzgauVar) {
        Intrinsics.checkNotNullParameter(zzgctVar, "new");
        if (zzgauVar != null) {
            zzgauVar.zzb().add(zzgctVar.zza().getType());
            zzgauVar.zzc().add(zzgctVar.zza().getDefaultNotificationPermission());
            return zzgauVar;
        }
        return new zzgau(zzgctVar.zza().getName(), SetsKt.mutableSetOf(zzgctVar.zza().getType()), SetsKt.mutableSetOf(zzgctVar.zza().getDefaultNotificationPermission()), zzgcp.zza.zza(zzgctVar.zza(), this.zzb));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f0  */
    @Override // com.google.android.gms.internal.wear_companion.zzgao
    /* renamed from: zzo, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzgas zzk(zzgat key, zzgau muteData) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Iterator it;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(muteData, "muteData");
        Set setZzb = muteData.zzb();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setZzb, 10));
        Iterator it2 = setZzb.iterator();
        while (it2.hasNext()) {
            arrayList.add(new zzgab(key.zza(), (AppType) it2.next()));
        }
        if (arrayList.isEmpty()) {
            z = true;
        } else {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                if (!zza().contains((zzgab) it3.next())) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        if (arrayList.isEmpty()) {
            z2 = false;
        } else {
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                if (zza().contains((zzgab) it4.next())) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        }
        String strZza = muteData.zza();
        RecyclableDrawable recyclableDrawableZzd = muteData.zzd();
        Set setZzc = muteData.zzc();
        Intrinsics.checkNotNullParameter(setZzc, "<this>");
        boolean z5 = setZzc instanceof Collection;
        if (!z5 || !setZzc.isEmpty()) {
            Iterator it5 = setZzc.iterator();
            while (it5.hasNext()) {
                if (((NotificationPermissionStateType) it5.next()) == NotificationPermissionStateType.FIXED_GRANTED) {
                    break;
                }
            }
            if (z5 || !setZzc.isEmpty()) {
                it = setZzc.iterator();
                while (it.hasNext()) {
                    if (((NotificationPermissionStateType) it.next()) != NotificationPermissionStateType.FIXED_DENIED) {
                        z3 = true;
                        break;
                    }
                }
                z3 = false;
            } else {
                z3 = false;
            }
        } else if (z5) {
            it = setZzc.iterator();
            while (it.hasNext()) {
            }
            z3 = false;
        }
        if (!z) {
            Set setZzc2 = muteData.zzc();
            Intrinsics.checkNotNullParameter(setZzc2, "<this>");
            if ((setZzc2 instanceof Collection) && setZzc2.isEmpty()) {
                z4 = true;
            } else {
                Iterator it6 = setZzc2.iterator();
                while (it6.hasNext()) {
                    if (zzgcp.zza.zzd((NotificationPermissionStateType) it6.next())) {
                        z4 = false;
                        break;
                    }
                }
                z4 = true;
            }
        }
        return new zzgas(strZza, z3, z4, key.zza(), muteData.zzb(), z == z2, recyclableDrawableZzd);
    }
}
