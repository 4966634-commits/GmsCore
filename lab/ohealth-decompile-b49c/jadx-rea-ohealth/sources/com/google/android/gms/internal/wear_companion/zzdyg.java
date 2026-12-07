package com.google.android.gms.internal.wear_companion;

import android.media.session.PlaybackState;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdyg {
    public static final zzdyg zza = new zzdyg();
    private static final List zzb = CollectionsKt.listOf("com.android.server.telecom");

    private zzdyg() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzekp zzb(zzekp zzekpVar, List list) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            zzekp zzekpVar2 = (zzekp) obj2;
            PlaybackState playbackStateZzd = zzekpVar2.zzd();
            if (!Intrinsics.areEqual(zzekpVar2.zza(), "com.google.android.googlequicksearchbox") || !Intrinsics.areEqual(zzekpVar2.zzb(), "AssistantMediaPlayer: AMP-auto-session-identifier")) {
                if (!Intrinsics.areEqual(zzekpVar2.zza(), "pro.vitalii.andropods") && !zzb.contains(zzekpVar2.zza()) && playbackStateZzd != null && ((playbackStateZzd.getState() != 1 && playbackStateZzd.getState() != 7) || (playbackStateZzd.getActions() & 4) != 0 || (playbackStateZzd.getActions() & 512) != 0)) {
                    if (playbackStateZzd.getState() != 0 || Intrinsics.areEqual(zzekpVar2.zza(), "com.google.android.youtube")) {
                        arrayList.add(obj2);
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            obj = null;
            Integer numValueOf = null;
            if (!it.hasNext()) {
                break;
            }
            zzekp zzekpVar3 = (zzekp) it.next();
            PlaybackState playbackStateZzd2 = zzekpVar3.zzd();
            if (playbackStateZzd2 != null) {
                numValueOf = Integer.valueOf(playbackStateZzd2.getState());
            }
            arrayList2.add(new zzdxq(zzekpVar3, numValueOf));
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList2, zza.zzc(zzekpVar));
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it2 = listSortedWith.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((zzdxq) it2.next()).zza());
        }
        zzekp zzekpVar4 = (zzekp) CollectionsKt.lastOrNull((List) arrayList3);
        if (zzekpVar4 == null) {
            return null;
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next = it3.next();
            zzekp zzekpVar5 = (zzekp) next;
            if (Intrinsics.areEqual(zzekpVar5.zza(), zzekpVar4.zza()) && zzekpVar5.zze().getPlaybackType() == 2) {
                obj = next;
                break;
            }
        }
        zzekp zzekpVar6 = (zzekp) obj;
        if (zzekpVar6 != null) {
            zzekpVar4 = zzekpVar6;
        }
        return (zzekpVar == null || !zzekpVar.zzn(zzekpVar4)) ? zzekpVar4 : zzekpVar;
    }

    private final Comparator zzc(final zzekp zzekpVar) {
        return ComparisonsKt.compareBy(zzdxs.zza, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdxr
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                zzdxq it = (zzdxq) obj;
                zzdyg zzdygVar = zzdyg.zza;
                Intrinsics.checkNotNullParameter(it, "it");
                zzekp zzekpVar2 = zzekpVar;
                if (zzekpVar2 != null) {
                    return Boolean.valueOf(zzekpVar2.zzn(it.zza()));
                }
                return null;
            }
        });
    }
}
