package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzfxm implements zzdsr {
    public static final zzfxk zza = new zzfxk(null);
    private static final String zze;
    private final zzbmi zzb;
    private final zzbji zzc;
    private final zzfxg zzd;

    static {
        String strZzb = zzbne.zzb("RemoteEventStartup");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzfxm(zzbmi mainCoroutineDispatcher, zzbji dataClientWriter, zzfxg remoteEventMessageListener) {
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(remoteEventMessageListener, "remoteEventMessageListener");
        this.zzb = mainCoroutineDispatcher;
        this.zzc = dataClientWriter;
        this.zzd = remoteEventMessageListener;
    }

    private final List zzc(zzfxu zzfxuVar) {
        List listEmptyList = (List) zzfxj.zza.zza().get(zzfxuVar);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<String> list = listEmptyList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String value : list) {
            zzaet builder = zzaeu.zza();
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(value, "value");
            builder.zza(value);
            zzjjo zzjjoVarZzR = builder.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            arrayList.add((zzaeu) zzjjoVarZzR);
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        String str = zze;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Registering remote events startup listener", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzfxu[] zzfxuVarArrValues = zzfxu.values();
        ArrayList<zzfxu> arrayList = new ArrayList();
        for (zzfxu zzfxuVar : zzfxuVarArrValues) {
            if (zzfxuVar != zzfxu.zzb) {
                arrayList.add(zzfxuVar);
            }
        }
        ArrayList values = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (zzfxu zzfxuVar2 : arrayList) {
            zzaey builder = zzaez.zza();
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.zza(zzfxuVar2.zza());
            String value = zzfxi.zza.zza(zzfxuVar2);
            Intrinsics.checkNotNullParameter(value, "value");
            builder.zzb(value);
            zzafj builder2 = zzafk.zzb();
            Intrinsics.checkNotNullParameter(builder2, "builder");
            List listZza = builder2.zza();
            Intrinsics.checkNotNullExpressionValue(listZza, "getRequiredPermissionsList(...)");
            zzjnj zzjnjVar = new zzjnj(listZza);
            List values2 = zzc(zzfxuVar2);
            Intrinsics.checkNotNullParameter(zzjnjVar, "<this>");
            Intrinsics.checkNotNullParameter(values2, "values");
            builder2.zzb(values2);
            zzjjo zzjjoVarZzR = builder2.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zzafk value2 = (zzafk) zzjjoVarZzR;
            Intrinsics.checkNotNullParameter(value2, "value");
            builder.zzc(value2);
            zzjjo zzjjoVarZzR2 = builder.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR2, "build(...)");
            values.add((zzaez) zzjjoVarZzR2);
        }
        zzafu builder3 = zzafv.zzb();
        Intrinsics.checkNotNullParameter(builder3, "builder");
        List listZza2 = builder3.zza();
        Intrinsics.checkNotNullExpressionValue(listZza2, "getEventsList(...)");
        Intrinsics.checkNotNullParameter(new zzjnj(listZza2), "<this>");
        Intrinsics.checkNotNullParameter(values, "values");
        builder3.zzb(values);
        zzjjo zzjjoVarZzR3 = builder3.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR3, "build(...)");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzfxl(this, (zzafv) zzjjoVarZzR3, null), 3, null);
        this.zzd.zzc();
    }
}
