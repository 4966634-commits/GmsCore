package com.google.android.gms.internal.wear_companion;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.ig5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@RequiresApi(35)
/* loaded from: classes3.dex */
final class zzehm implements zzehd {
    private final zzenb zza;
    private final Flow zzb = FlowKt.distinctUntilChanged(FlowKt.conflate(FlowKt.callbackFlow(new zzehl(this, null))));

    public zzehm(zzenb zzenbVar) {
        this.zza = zzenbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List zze(MediaRouter2.RoutingController routingController) {
        List selectedRoutes = routingController.getSelectedRoutes();
        Intrinsics.checkNotNullExpressionValue(selectedRoutes, "getSelectedRoutes(...)");
        List list = selectedRoutes;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2InfoA = ig5.a(it.next());
            Intrinsics.checkNotNull(mediaRoute2InfoA);
            arrayList.add(zzf(mediaRoute2InfoA));
        }
        return arrayList;
    }

    private final zzeih zzf(MediaRoute2Info mediaRoute2Info) {
        return new zzeih(mediaRoute2Info.getId(), mediaRoute2Info.getName().toString(), Integer.valueOf(mediaRoute2Info.getType()));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzehd
    public final Flow zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzehd
    public final List zzb() {
        List listZzd = this.zza.zzd();
        if (listZzd == null) {
            return CollectionsKt.emptyList();
        }
        List list = listZzd;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(zzf(ig5.a(it.next())));
        }
        return arrayList;
    }
}
