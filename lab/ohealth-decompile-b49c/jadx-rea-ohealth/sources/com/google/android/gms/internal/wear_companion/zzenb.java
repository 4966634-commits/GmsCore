package com.google.android.gms.internal.wear_companion;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
import android.media.MediaRouter2$RouteCallback;
import android.media.MediaRouter2$TransferCallback;
import android.media.RouteListingPreference;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.ig5;
import com.oplus.aiunit.vision.rbr;
import com.oplus.aiunit.vision.rcr;
import com.oplus.aiunit.vision.uf5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public abstract class zzenb {
    private static final zzemt zza = new zzemt(null);
    private static final Set zzc = SetsKt.setOf((Object[]) new String[]{"android.media.route.feature.REMOTE_VIDEO_PLAYBACK", "android.media.route.feature.REMOTE_AUDIO_PLAYBACK", "android.media.route.feature.REMOTE_GROUP_PLAYBACK"});

    @RequiresApi(35)
    private final Flow zzb = FlowKt.distinctUntilChanged(FlowKt.conflate(FlowKt.callbackFlow(new zzemw(this, null))));

    public static final /* synthetic */ void zzq(zzenb zzenbVar, MediaRouter2$TransferCallback mediaRouter2$TransferCallback, MediaRouter2$ControllerCallback mediaRouter2$ControllerCallback) {
        if (mediaRouter2$TransferCallback != null) {
            zzenbVar.zzg(mediaRouter2$TransferCallback);
        }
        if (mediaRouter2$ControllerCallback != null) {
            zzenbVar.zzi(mediaRouter2$ControllerCallback);
        }
    }

    @RequiresApi(35)
    private final List zzr() {
        List listZzd = zzd();
        List listZzk = zzk();
        List listPlus = CollectionsKt.plus((Collection) listZzd, (Iterable) listZzk);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listPlus, 10)), 16));
        for (Object obj : listPlus) {
            linkedHashMap.put(ig5.a(obj).getId(), obj);
        }
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        List list = listZzd;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ig5.a(it.next()).getId());
        }
        setCreateSetBuilder.addAll(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listZzk) {
            MediaRoute2Info mediaRoute2InfoA = ig5.a(obj2);
            if (mediaRoute2InfoA.isSystemRoute() && !setCreateSetBuilder.contains(mediaRoute2InfoA.getId())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(ig5.a(it2.next()).getId());
        }
        setCreateSetBuilder.addAll(arrayList3);
        Iterator it3 = zzs().iterator();
        while (it3.hasNext()) {
            MediaRoute2Info mediaRoute2InfoA2 = ig5.a(linkedHashMap.get(rcr.a(it3.next()).getRouteId()));
            if (mediaRoute2InfoA2 != null) {
                setCreateSetBuilder.add(mediaRoute2InfoA2.getId());
            }
        }
        Set setBuild = SetsKt.build(setCreateSetBuilder);
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = setBuild.iterator();
        while (it4.hasNext()) {
            MediaRoute2Info mediaRoute2InfoA3 = ig5.a(linkedHashMap.get((String) it4.next()));
            if (mediaRoute2InfoA3 != null) {
                arrayList4.add(mediaRoute2InfoA3);
            }
        }
        return arrayList4;
    }

    @RequiresApi(35)
    private final List zzs() {
        List items;
        List listSortedWith;
        RouteListingPreference routeListingPreferenceZzl = zzl();
        return (routeListingPreferenceZzl == null || (items = routeListingPreferenceZzl.getItems()) == null || (listSortedWith = CollectionsKt.sortedWith(items, new zzemx())) == null) ? CollectionsKt.emptyList() : listSortedWith;
    }

    public final Flow zza() {
        return this.zzb;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.google.android.gms.internal.wear_companion.zzemy] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.google.android.gms.internal.wear_companion.zzemz] */
    @RequiresApi(35)
    public final Object zzb(MediaRoute2Info mediaRoute2Info, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new zzemy(cancellableContinuationImpl, this, objectRef2, objectRef, mediaRoute2Info);
        objectRef.element = new zzemz(cancellableContinuationImpl, this, objectRef2, objectRef, mediaRoute2Info);
        zzf(rbr.a(objectRef2.element));
        zzh(uf5.a(objectRef.element));
        zze(mediaRoute2Info);
        cancellableContinuationImpl.invokeOnCancellation(new zzena(this, objectRef2, objectRef));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @RequiresApi(35)
    public final List zzc() {
        List listZzr;
        List listZzd = zzd();
        if (zzs().isEmpty()) {
            Set set = CollectionsKt.toSet(listZzd);
            Set set2 = CollectionsKt.toSet(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listZzd, (Iterable) zzj()), (Iterable) zzk()));
            ArrayList arrayList = new ArrayList();
            for (Object obj : set2) {
                MediaRoute2Info mediaRoute2InfoA = ig5.a(obj);
                if (mediaRoute2InfoA.isSystemRoute()) {
                    Set set3 = set;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set3, 10));
                    Iterator it = set3.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(ig5.a(it.next()).getId());
                    }
                    if (!arrayList2.contains(mediaRoute2InfoA.getId())) {
                        arrayList.add(obj);
                    }
                }
            }
            Set set4 = CollectionsKt.toSet(arrayList);
            listZzr = CollectionsKt.toList(SetsKt.plus(SetsKt.plus(set, (Iterable) set4), (Iterable) SetsKt.minus(set2, (Iterable) set4)));
        } else {
            listZzr = zzr();
        }
        List list = listZzd;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                List features = ig5.a(it2.next()).getFeatures();
                Intrinsics.checkNotNullExpressionValue(features, "getFeatures(...)");
                List<String> list2 = features;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (String str : list2) {
                        Set set5 = zzc;
                        if (set5.contains(str)) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : listZzr) {
                                MediaRoute2Info mediaRoute2InfoA2 = ig5.a(obj2);
                                if (!listZzd.contains(mediaRoute2InfoA2)) {
                                    List features2 = mediaRoute2InfoA2.getFeatures();
                                    Intrinsics.checkNotNullExpressionValue(features2, "getFeatures(...)");
                                    List list3 = features2;
                                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                        Iterator it3 = list3.iterator();
                                        while (it3.hasNext()) {
                                            if (set5.contains((String) it3.next())) {
                                                break;
                                            }
                                        }
                                    }
                                }
                                arrayList3.add(obj2);
                            }
                            return arrayList3;
                        }
                    }
                }
            }
        }
        return listZzr;
    }

    public abstract List zzd();

    public abstract void zze(MediaRoute2Info mediaRoute2Info);

    public abstract void zzf(MediaRouter2$TransferCallback mediaRouter2$TransferCallback);

    public abstract void zzg(MediaRouter2$TransferCallback mediaRouter2$TransferCallback);

    public abstract void zzh(MediaRouter2$ControllerCallback mediaRouter2$ControllerCallback);

    public abstract void zzi(MediaRouter2$ControllerCallback mediaRouter2$ControllerCallback);

    public abstract List zzj();

    public abstract List zzk();

    public abstract RouteListingPreference zzl();

    public abstract MediaRouter2.ScanToken zzm(MediaRouter2.ScanRequest scanRequest);

    public abstract void zzn(MediaRouter2.ScanToken scanToken);

    public abstract void zzo(MediaRouter2$RouteCallback mediaRouter2$RouteCallback);

    public abstract void zzp(MediaRouter2$RouteCallback mediaRouter2$RouteCallback);
}
