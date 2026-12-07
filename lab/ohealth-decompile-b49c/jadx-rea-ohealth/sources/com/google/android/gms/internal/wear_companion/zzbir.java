package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataClient;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataEventBuffer;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class zzbir {
    private final DataClient.OnDataChangedListener zza = new DataClient.OnDataChangedListener() { // from class: com.google.android.gms.internal.wear_companion.zzbiq
        @Override // com.google.android.gms.wearable.DataClient.OnDataChangedListener, com.google.android.gms.wearable.DataApi.DataListener
        public final /* synthetic */ void onDataChanged(DataEventBuffer dataEventBuffer) {
            Intrinsics.checkNotNullParameter(dataEventBuffer, "dataEventBuffer");
            Iterator<DataEvent> it = dataEventBuffer.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                zzbir zzbirVar = this.zza;
                DataEvent next = it.next();
                Intrinsics.checkNotNull(next);
                zzbirVar.zzb(next);
            }
        }
    };

    public final DataClient.OnDataChangedListener zzR() {
        return this.zza;
    }

    public abstract void zzb(DataEvent dataEvent);
}
