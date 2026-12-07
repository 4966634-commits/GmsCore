package com.heytap.wearable.watch.clock;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.wearable.watch.clock.WorldClockRepository;
import com.heytap.wearable.watch.clock.model.WorldClockCityData;
import com.oplus.aiunit.vision.hnh;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u000eJ\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0003J\u001b\u0010\u0015\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0015\u0010\u000bJ\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\"R \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR#\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u001f8\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b%\u0010\"¨\u0006'"}, d2 = {"Lcom/heytap/wearable/watch/clock/WorldClockRepository;", "", "<init>", "()V", "", "Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;", "d", "()Ljava/util/List;", "cities", "", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;)V", "city", "b", "(Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;)Ljava/util/List;", "c", "", "cityId", "j", "(I)Ljava/util/List;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_HLS, "old", "new", "", "g", "(Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;)Z", "Landroidx/lifecycle/MutableLiveData;", "", "Landroidx/lifecycle/MutableLiveData;", "_watchSpUpdatedEvent", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/LiveData;", "f", "()Landroidx/lifecycle/LiveData;", "watchSpUpdatedEvent", "_watchCityListUpdatedEvent", "e", "watchCityListUpdatedEvent", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWorldClockRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorldClockRepository.kt\ncom/heytap/wearable/watch/clock/WorldClockRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n2746#2,3:120\n2746#2,3:123\n2746#2,3:126\n1878#2,3:129\n1878#2,3:132\n1878#2,3:135\n1573#2:138\n1604#2,4:139\n*S KotlinDebug\n*F\n+ 1 WorldClockRepository.kt\ncom/heytap/wearable/watch/clock/WorldClockRepository\n*L\n37#1:120,3\n46#1:123,3\n51#1:126,3\n61#1:129,3\n73#1:132,3\n86#1:135,3\n97#1:138\n97#1:139,4\n*E\n"})
/* loaded from: classes7.dex */
public final class WorldClockRepository {

    @NotNull
    public static final WorldClockRepository a = new WorldClockRepository();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final MutableLiveData<Long> _watchSpUpdatedEvent;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final LiveData<Long> watchSpUpdatedEvent;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final MutableLiveData<List<WorldClockCityData>> _watchCityListUpdatedEvent;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final LiveData<List<WorldClockCityData>> watchCityListUpdatedEvent;

    static {
        MutableLiveData<Long> mutableLiveData = new MutableLiveData<>();
        _watchSpUpdatedEvent = mutableLiveData;
        watchSpUpdatedEvent = mutableLiveData;
        MutableLiveData<List<WorldClockCityData>> mutableLiveData2 = new MutableLiveData<>();
        _watchCityListUpdatedEvent = mutableLiveData2;
        watchCityListUpdatedEvent = mutableLiveData2;
    }

    public static final boolean k(int i, WorldClockCityData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCityId() == i;
    }

    @NotNull
    public final List<WorldClockCityData> b(@NotNull WorldClockCityData city) {
        Intrinsics.checkNotNullParameter(city, "city");
        List<WorldClockCityData> mutableList = CollectionsKt.toMutableList((Collection) d());
        List<WorldClockCityData> list = mutableList;
        if ((list instanceof Collection) && list.isEmpty()) {
            mutableList.add(WorldClockCityData.copy$default(city, 0, null, null, 0, mutableList.size(), 15, null));
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (a.g((WorldClockCityData) it.next(), city)) {
                    break;
                }
            }
            mutableList.add(WorldClockCityData.copy$default(city, 0, null, null, 0, mutableList.size(), 15, null));
        }
        l(mutableList);
        return mutableList;
    }

    @NotNull
    public final List<WorldClockCityData> c(@NotNull WorldClockCityData city) {
        Intrinsics.checkNotNullParameter(city, "city");
        List<WorldClockCityData> mutableList = CollectionsKt.toMutableList((Collection) d());
        if (city.getCityId() > 0) {
            List<WorldClockCityData> list = mutableList;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((WorldClockCityData) it.next()).getCityId() == city.getCityId()) {
                    }
                }
            }
            mutableList.add(WorldClockCityData.copy$default(city, 0, null, null, 0, mutableList.size(), 15, null));
            l(mutableList);
            return mutableList;
        }
        if (city.getCityId() <= 0) {
            List<WorldClockCityData> list2 = mutableList;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                mutableList.add(WorldClockCityData.copy$default(city, 0, null, null, 0, mutableList.size(), 15, null));
            } else {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(((WorldClockCityData) it2.next()).getTimezoneId(), city.getTimezoneId())) {
                        break;
                    }
                }
                mutableList.add(WorldClockCityData.copy$default(city, 0, null, null, 0, mutableList.size(), 15, null));
            }
        }
        l(mutableList);
        return mutableList;
    }

    @NotNull
    public final List<WorldClockCityData> d() {
        String strU = hnh.m("third_world_clock").u("city_list", "");
        if (strU == null || strU.length() == 0) {
            return CollectionsKt.emptyList();
        }
        try {
            List<WorldClockCityData> list = (List) GsonUtil.b(strU, new TypeToken<List<? extends WorldClockCityData>>() { // from class: com.heytap.wearable.watch.clock.WorldClockRepository$getCityList$type$1
            }.getType());
            return list == null ? CollectionsKt.emptyList() : list;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }

    @NotNull
    public final LiveData<List<WorldClockCityData>> e() {
        return watchCityListUpdatedEvent;
    }

    @NotNull
    public final LiveData<Long> f() {
        return watchSpUpdatedEvent;
    }

    public final boolean g(WorldClockCityData old, WorldClockCityData worldClockCityData) {
        return (old.getCityId() <= 0 || worldClockCityData.getCityId() <= 0) ? Intrinsics.areEqual(old.getTimezoneId(), worldClockCityData.getTimezoneId()) : old.getCityId() == worldClockCityData.getCityId();
    }

    public final void h(@NotNull List<WorldClockCityData> cities) {
        Intrinsics.checkNotNullParameter(cities, "cities");
        _watchCityListUpdatedEvent.postValue(cities);
    }

    public final void i() {
        _watchSpUpdatedEvent.postValue(Long.valueOf(System.currentTimeMillis()));
    }

    @NotNull
    public final List<WorldClockCityData> j(final int cityId) {
        List<WorldClockCityData> mutableList = CollectionsKt.toMutableList((Collection) d());
        if (cityId > 0) {
            CollectionsKt.removeAll((List) mutableList, new Function1() { // from class: com.oplus.aiunit.vision.bwp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(WorldClockRepository.k(cityId, (WorldClockCityData) obj));
                }
            });
        }
        int i = 0;
        for (Object obj : mutableList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            mutableList.set(i, WorldClockCityData.copy$default(mutableList.get(i), 0, null, null, 0, i, 15, null));
            i = i2;
        }
        l(mutableList);
        return mutableList;
    }

    public final void l(@NotNull List<WorldClockCityData> cities) {
        Intrinsics.checkNotNullParameter(cities, "cities");
        hnh.m("third_world_clock").B("city_list", GsonUtil.e(cities));
    }
}
