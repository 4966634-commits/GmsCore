package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.wsport.data.SleepSettingBean;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\u0004\b\f\u0010\tJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0004\b\u0012\u0010\tJ)\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00132\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010%\u001a\u00020 8\u0006X\u0086D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/taj;", "", "<init>", "()V", "", "Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;", "oldRestList", "Lcom/oplus/aiunit/vision/nsc;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;)Ljava/util/List;", "", "restList", "d", "sleepRest", "c", "(Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;)Ljava/util/List;", "g", "(Ljava/util/List;)Lcom/oplus/aiunit/vision/nsc;", CmcdData.OBJECT_TYPE_MANIFEST, "", "maxCountPerDay", "k", "(Ljava/util/List;I)Ljava/util/List;", "newRest", "maxCount", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;I)Ljava/util/List;", "timeNow", "", "findNextWeek", "e", "(ILjava/util/List;Z)I", "", "b", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepRestRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepRestRepository.kt\ncom/heytap/device/sleep/SleepRestRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,316:1\n774#2:317\n865#2,2:318\n2423#2,14:320\n774#2:334\n865#2,2:335\n1056#2:337\n1869#2,2:338\n1869#2,2:340\n1869#2,2:342\n1869#2,2:344\n1491#2:346\n1516#2,3:347\n1519#2,3:357\n1252#2,2:369\n1563#2:371\n1634#2,3:372\n1255#2:375\n1869#2:376\n1870#2:379\n1491#2:380\n1516#2,3:381\n1519#2,3:391\n1869#2,2:394\n382#3,7:350\n504#3,7:360\n463#3:367\n413#3:368\n382#3,7:384\n216#4,2:377\n*S KotlinDebug\n*F\n+ 1 SleepRestRepository.kt\ncom/heytap/device/sleep/SleepRestRepository\n*L\n22#1:317\n22#1:318,2\n22#1:320,14\n29#1:334\n29#1:335,2\n29#1:337\n60#1:338,2\n74#1:340,2\n86#1:342,2\n175#1:344,2\n197#1:346\n197#1:347,3\n197#1:357,3\n199#1:369,2\n202#1:371\n202#1:372,3\n199#1:375\n208#1:376\n208#1:379\n237#1:380\n237#1:381,3\n237#1:391,3\n240#1:394,2\n197#1:350,7\n198#1:360,7\n199#1:367\n199#1:368\n237#1:384,7\n210#1:377,2\n*E\n"})
/* loaded from: classes8.dex */
public final class taj {

    @NotNull
    public static final taj a = new taj();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String TAG = "SleepRestRepository";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SleepRestRepository.kt\ncom/heytap/device/sleep/SleepRestRepository\n*L\n1#1,328:1\n200#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((NewSleepRest) t2).c()), Integer.valueOf(((NewSleepRest) t).c()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n+ 2 SleepRestRepository.kt\ncom/heytap/device/sleep/SleepRestRepository\n*L\n1#1,328:1\n200#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        public final /* synthetic */ Comparator i;

        public b(Comparator comparator) {
            this.i = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.i.compare(t, t2);
            return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Integer.valueOf(((NewSleepRest) t).getBedTime()), Integer.valueOf(((NewSleepRest) t2).getBedTime()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SleepRestRepository.kt\ncom/heytap/device/sleep/SleepRestRepository\n*L\n1#1,328:1\n29#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((NewSleepRest) t).getWakeUpTime()), Integer.valueOf(((NewSleepRest) t2).getWakeUpTime()));
        }
    }

    public static /* synthetic */ int f(taj tajVar, int i, List list, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return tajVar.e(i, list, z);
    }

    public static final boolean i(SleepSettingBean.SleepRest sleepRest, SleepSettingBean.SleepRest it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCreateTime() == sleepRest.getCreateTime();
    }

    public static final boolean j(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @NotNull
    public final List<NewSleepRest> c(@NotNull SleepSettingBean.SleepRest sleepRest) {
        Intrinsics.checkNotNullParameter(sleepRest, "sleepRest");
        List<Integer> dayOfWeekList = sleepRest.getDayOfWeekList();
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(dayOfWeekList);
        for (Integer num : dayOfWeekList) {
            Integer numValueOf = sleepRest.getWakeUpTime() <= sleepRest.getBedTime() ? Integer.valueOf(num.intValue() - 1) : num;
            int bedTime = sleepRest.getBedTime();
            int wakeUpTime = sleepRest.getWakeUpTime();
            Intrinsics.checkNotNull(numValueOf);
            int iIntValue = numValueOf.intValue();
            Intrinsics.checkNotNull(num);
            arrayList.add(new NewSleepRest(bedTime, wakeUpTime, iIntValue, num.intValue(), sleepRest.getCreateTime(), sleepRest.getExcludeHoliday()));
        }
        return arrayList;
    }

    @NotNull
    public final List<NewSleepRest> d(@NotNull List<? extends SleepSettingBean.SleepRest> restList) {
        Intrinsics.checkNotNullParameter(restList, "restList");
        if (restList.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = restList.iterator();
        while (it.hasNext()) {
            arrayList.addAll(a.c((SleepSettingBean.SleepRest) it.next()));
        }
        return arrayList;
    }

    public final int e(int timeNow, List<NewSleepRest> restList, boolean findNextWeek) {
        int size = restList.size();
        int i = -1;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int iA = restList.get(i3).a(timeNow, findNextWeek);
            if (iA > 0 && (i2 == 0 || iA < i2)) {
                i = i3;
                i2 = iA;
            }
        }
        return i;
    }

    @Nullable
    public final NewSleepRest g(@NotNull List<NewSleepRest> restList) {
        Intrinsics.checkNotNullParameter(restList, "restList");
        if (restList.isEmpty()) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        int i3 = calendar.get(7) - 1;
        int i4 = ((i3 != 0 ? i3 : 7) << 16) | (i << 8) | i2;
        int iF = f(this, i4, restList, false, 4, null);
        if (iF < 0) {
            iF = e(i4, restList, true);
        }
        if (iF >= 0) {
            return restList.get(iF);
        }
        return null;
    }

    @NotNull
    public final List<Integer> h(@NotNull List<? extends SleepSettingBean.SleepRest> restList, @NotNull final SleepSettingBean.SleepRest newRest, int maxCount) {
        Intrinsics.checkNotNullParameter(restList, "restList");
        Intrinsics.checkNotNullParameter(newRest, "newRest");
        List<? extends SleepSettingBean.SleepRest> mutableList = CollectionsKt.toMutableList((Collection) restList);
        final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.raj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(taj.i(newRest, (SleepSettingBean.SleepRest) obj));
            }
        };
        mutableList.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.saj
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return taj.j(function1, obj);
            }
        });
        List<NewSleepRest> listD = d(mutableList);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listD) {
            Integer numValueOf = Integer.valueOf(((NewSleepRest) obj).getWakeUpTimeDayOfWeek());
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        List<NewSleepRest> listC = c(newRest);
        ArrayList arrayList2 = new ArrayList();
        for (NewSleepRest newSleepRest : listC) {
            List list = (List) linkedHashMap.get(Integer.valueOf(newSleepRest.getWakeUpTimeDayOfWeek()));
            if (list != null && list.size() >= maxCount) {
                arrayList2.add(Integer.valueOf(newSleepRest.getWakeUpTimeDayOfWeek()));
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final List<SleepSettingBean.SleepRest> k(@NotNull List<? extends SleepSettingBean.SleepRest> restList, int maxCountPerDay) {
        Intrinsics.checkNotNullParameter(restList, "restList");
        List<NewSleepRest> listD = d(restList);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listD) {
            Integer numValueOf = Integer.valueOf(((NewSleepRest) obj).getWakeUpTimeDayOfWeek());
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((List) entry.getValue()).size() > maxCountPerDay) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap2.size()));
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Object key = entry2.getKey();
            List listTake = CollectionsKt.take(CollectionsKt.sortedWith((List) entry2.getValue(), new b(new a())), maxCountPerDay);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
            Iterator it = listTake.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((NewSleepRest) it.next()).getCreateTime()));
            }
            linkedHashMap3.put(key, arrayList2);
        }
        if (linkedHashMap3.isEmpty()) {
            return restList;
        }
        ArrayList arrayList3 = new ArrayList();
        for (SleepSettingBean.SleepRest sleepRest : restList) {
            int userDefinedDate = sleepRest.getUserDefinedDate();
            for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
                int iIntValue = ((Number) entry3.getKey()).intValue();
                List list = (List) entry3.getValue();
                if (sleepRest.getDayOfWeekList().contains(Integer.valueOf(iIntValue)) && !list.contains(Long.valueOf(sleepRest.getCreateTime()))) {
                    userDefinedDate &= ~(1 << (iIntValue - 1));
                }
            }
            if (userDefinedDate != 0) {
                SleepSettingBean.SleepRest sleepRest2 = new SleepSettingBean.SleepRest();
                sleepRest2.update(sleepRest);
                sleepRest2.setUserDefinedDate(userDefinedDate);
                arrayList3.add(sleepRest2);
            }
        }
        f2b.o(TAG, "Limit rest count per day, max=" + maxCountPerDay + " before=" + restList + " after=" + arrayList3);
        return arrayList3;
    }

    @NotNull
    public final List<NewSleepRest> l(@NotNull List<SleepSettingBean.SleepRest> oldRestList) {
        Object next;
        Intrinsics.checkNotNullParameter(oldRestList, "oldRestList");
        List<NewSleepRest> listC = new k2h().c(d(oldRestList));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (((NewSleepRest) obj).getBedTimeDayOfWeek() == 0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        NewSleepRest newSleepRest = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iM = ((NewSleepRest) next).m();
                do {
                    Object next2 = it.next();
                    int iM2 = ((NewSleepRest) next2).m();
                    if (iM > iM2) {
                        next = next2;
                        iM = iM2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        NewSleepRest newSleepRest2 = (NewSleepRest) next;
        if (newSleepRest2 == null) {
            return listC;
        }
        listC.remove(newSleepRest2);
        List<NewSleepRest> list = listC;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((NewSleepRest) obj2).getWakeUpTimeDayOfWeek() == 7) {
                arrayList2.add(obj2);
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.sortedWith(CollectionsKt.toList(arrayList2), new c()));
        listC.removeAll(mutableList);
        Iterator it2 = mutableList.iterator();
        while (it2.hasNext()) {
            NewSleepRest newSleepRest3 = (NewSleepRest) it2.next();
            if (newSleepRest != null) {
                it2.remove();
            } else if (newSleepRest3.getWakeUpTime() >= newSleepRest2.getBedTime()) {
                it2.remove();
                newSleepRest = new NewSleepRest(newSleepRest3.getBedTime(), newSleepRest2.getWakeUpTime(), newSleepRest3.getBedTimeDayOfWeek(), newSleepRest2.getWakeUpTimeDayOfWeek(), 0L, 0, 48, null);
            }
        }
        listC.addAll(mutableList);
        if (newSleepRest != null) {
            listC.add(newSleepRest);
        } else {
            listC.add(newSleepRest2);
        }
        for (NewSleepRest newSleepRest4 : list) {
            if (newSleepRest4.getBedTimeDayOfWeek() == 0) {
                newSleepRest4.s(7);
            }
        }
        return listC;
    }

    @NotNull
    public final List<NewSleepRest> m(@NotNull List<NewSleepRest> restList) {
        Intrinsics.checkNotNullParameter(restList, "restList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (NewSleepRest newSleepRest : restList) {
            int wakeUpTimeDayOfWeek = newSleepRest.getWakeUpTimeDayOfWeek();
            NewSleepRest newSleepRest2 = (NewSleepRest) linkedHashMap.get(Integer.valueOf(wakeUpTimeDayOfWeek));
            if (newSleepRest2 == null) {
                linkedHashMap.put(Integer.valueOf(wakeUpTimeDayOfWeek), newSleepRest);
            } else if (newSleepRest2.c() < newSleepRest.c()) {
                linkedHashMap.put(Integer.valueOf(wakeUpTimeDayOfWeek), newSleepRest);
            } else if (newSleepRest2.c() == newSleepRest.c() && newSleepRest.getBedTime() < newSleepRest2.getBedTime()) {
                linkedHashMap.put(Integer.valueOf(wakeUpTimeDayOfWeek), newSleepRest);
            }
        }
        return CollectionsKt.toList(linkedHashMap.values());
    }
}
