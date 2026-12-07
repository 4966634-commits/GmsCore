package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.AppMuteStates;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationMuteState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzgbu implements FlowCollector {
    final /* synthetic */ FlowCollector zza;

    public zzgbu(FlowCollector flowCollector) {
        this.zza = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x011b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzgbt zzgbtVar;
        AppMuteStates appMuteStates;
        if (continuation instanceof zzgbt) {
            zzgbtVar = (zzgbt) continuation;
            int i = zzgbtVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgbtVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzgbtVar = new zzgbt(this, continuation);
            }
        }
        Object obj2 = zzgbtVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgbtVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            zzgcw zzgcwVar = (zzgcw) obj;
            zzgbc zzgbcVar = zzgbc.zza;
            Collection collectionZza = zzgcwVar.zza();
            if ((collectionZza instanceof Collection) && collectionZza.isEmpty()) {
                appMuteStates = new AppMuteStates(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
                zzgbtVar.zzb = 1;
                if (flowCollector.emit(appMuteStates, zzgbtVar) == coroutine_suspended) {
                }
            } else {
                Iterator it = collectionZza.iterator();
                while (it.hasNext()) {
                    if (((NotificationMuteState) it.next()) instanceof zzgaw) {
                        List listZzb = zzgcwVar.zzb(NotificationFilteringModel.Filter.ALL);
                        ArrayList arrayList = new ArrayList();
                        Iterator it2 = listZzb.iterator();
                        while (it2.hasNext()) {
                            Object objInvoke = zzgbcVar.invoke(it2.next());
                            if (objInvoke != null) {
                                arrayList.add(objInvoke);
                            }
                        }
                        List listZzb2 = zzgcwVar.zzb(NotificationFilteringModel.Filter.RECENTLY_NOTIFIED);
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it3 = listZzb2.iterator();
                        while (it3.hasNext()) {
                            Object objInvoke2 = zzgbcVar.invoke(it3.next());
                            if (objInvoke2 != null) {
                                arrayList2.add(objInvoke2);
                            }
                        }
                        List listZzb3 = zzgcwVar.zzb(NotificationFilteringModel.Filter.FREQUENTLY_NOTIFIED);
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it4 = listZzb3.iterator();
                        while (it4.hasNext()) {
                            Object objInvoke3 = zzgbcVar.invoke(it4.next());
                            if (objInvoke3 != null) {
                                arrayList3.add(objInvoke3);
                            }
                        }
                        List listZzb4 = zzgcwVar.zzb(NotificationFilteringModel.Filter.RECENTLY_INSTALLED);
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it5 = listZzb4.iterator();
                        while (it5.hasNext()) {
                            Object objInvoke4 = zzgbcVar.invoke(it5.next());
                            if (objInvoke4 != null) {
                                arrayList4.add(objInvoke4);
                            }
                        }
                        appMuteStates = new AppMuteStates(arrayList, arrayList2, arrayList3, arrayList4);
                        zzgbtVar.zzb = 1;
                        if (flowCollector.emit(appMuteStates, zzgbtVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                appMuteStates = new AppMuteStates(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
                zzgbtVar.zzb = 1;
                if (flowCollector.emit(appMuteStates, zzgbtVar) == coroutine_suspended) {
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
        }
        return Unit.INSTANCE;
    }
}
