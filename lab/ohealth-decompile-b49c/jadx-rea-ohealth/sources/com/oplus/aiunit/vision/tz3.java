package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.flexible.bean.TimeStyleDesc;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0012J;\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00142\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJI\u0010$\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0018\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0 2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%R&\u0010'\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010&R&\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010&¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/tz3;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ufl;", "storeHelper", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/ufl;)V", "", "timePos", "", "Lcom/oplus/aiunit/vision/sen;", "g", "(I)Ljava/util/List;", "e", "timeStyleIndex", "f", "(II)Lcom/oplus/aiunit/vision/sen;", "d", "", "map", "j", "(Ljava/util/Map;)Ljava/util/Map;", CmcdData.STREAMING_FORMAT_HLS, "", "templateResDirPath", "Lcom/heytap/health/watch/watchface/business/flexible/bean/TimeStyleDesc;", "timeStyleDesc", "b", "(Ljava/lang/String;Lcom/heytap/health/watch/watchface/business/flexible/bean/TimeStyleDesc;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "timeStyleMap", "type", "styleFileName", "c", "(Ljava/lang/String;Ljava/util/Map;IILjava/lang/String;)V", "Ljava/util/Map;", "aodTimeStyleMap", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConstraintResManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintResManager.kt\ncom/heytap/health/watch/watchface/business/flexible/manager/ConstraintResManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,134:1\n1869#2,2:135\n216#3,2:137\n216#3,2:139\n*S KotlinDebug\n*F\n+ 1 ConstraintResManager.kt\ncom/heytap/health/watch/watchface/business/flexible/manager/ConstraintResManager\n*L\n31#1:135,2\n55#1:137,2\n87#1:139,2\n*E\n"})
/* loaded from: classes2.dex */
public final class tz3 {

    @NotNull
    public static final tz3 a = new tz3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<Integer, List<TimeStyleBean>> aodTimeStyleMap = new LinkedHashMap();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Map<Integer, List<TimeStyleBean>> timeStyleMap = new LinkedHashMap();
    public static final int d = 8;

    public final void a(String templateResDirPath, TimeStyleDesc timeStyleDesc) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<Integer, List<TimeStyleBean>> map = timeStyleMap;
        linkedHashMap.put("up.png", new Pair(map, 0));
        linkedHashMap.put("down.png", new Pair(map, 1));
        Map<Integer, List<TimeStyleBean>> map2 = aodTimeStyleMap;
        linkedHashMap.put("aod_up.png", new Pair(map2, 0));
        linkedHashMap.put("aod_down.png", new Pair(map2, 1));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            a.c(templateResDirPath, (Map) ((Pair) entry.getValue()).getFirst(), timeStyleDesc.getTimeStyleIndex(), ((Number) ((Pair) entry.getValue()).getSecond()).intValue(), (String) entry.getKey());
        }
    }

    public final void b(String templateResDirPath, TimeStyleDesc timeStyleDesc) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("hand.png", new Pair(timeStyleMap, 2));
        linkedHashMap.put("aod_hand.png", new Pair(aodTimeStyleMap, 2));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            a.c(templateResDirPath, (Map) ((Pair) entry.getValue()).getFirst(), timeStyleDesc.getTimeStyleIndex(), ((Number) ((Pair) entry.getValue()).getSecond()).intValue(), (String) entry.getKey());
        }
    }

    public final void c(String templateResDirPath, Map<Integer, ? extends List<TimeStyleBean>> timeStyleMap2, int timeStyleIndex, int type, String styleFileName) {
        String str = templateResDirPath + "/" + timeStyleIndex + "/" + styleFileName;
        if (type != 2) {
            List<TimeStyleBean> list = timeStyleMap2.get(Integer.valueOf(type));
            Intrinsics.checkNotNull(list);
            list.add(new TimeStyleBean(str, 0));
        } else {
            List<TimeStyleBean> list2 = timeStyleMap2.get(0);
            Intrinsics.checkNotNull(list2);
            list2.add(new TimeStyleBean(str, 1));
            List<TimeStyleBean> list3 = timeStyleMap2.get(1);
            Intrinsics.checkNotNull(list3);
            list3.add(new TimeStyleBean(str, 1));
        }
    }

    @NotNull
    public final TimeStyleBean d(int timePos, int timeStyleIndex) {
        return e(timePos).get(timeStyleIndex);
    }

    @NotNull
    public final List<TimeStyleBean> e(int timePos) {
        List<TimeStyleBean> list = aodTimeStyleMap.get(Integer.valueOf(timePos));
        Intrinsics.checkNotNull(list);
        return list;
    }

    @NotNull
    public final TimeStyleBean f(int timePos, int timeStyleIndex) {
        return g(timePos).get(timeStyleIndex);
    }

    @NotNull
    public final List<TimeStyleBean> g(int timePos) {
        List<TimeStyleBean> list = timeStyleMap.get(Integer.valueOf(timePos));
        Intrinsics.checkNotNull(list);
        return list;
    }

    public final void h() {
        j(timeStyleMap);
        j(aodTimeStyleMap);
    }

    public final void i(@NotNull ufl storeHelper) {
        Intrinsics.checkNotNullParameter(storeHelper, "storeHelper");
        h();
        String strR = storeHelper.r();
        for (TimeStyleDesc timeStyleDesc : sz3.a.k(storeHelper)) {
            if (timeStyleDesc.getType() == 0) {
                tz3 tz3Var = a;
                Intrinsics.checkNotNull(strR);
                tz3Var.a(strR, timeStyleDesc);
            } else {
                tz3 tz3Var2 = a;
                Intrinsics.checkNotNull(strR);
                tz3Var2.b(strR, timeStyleDesc);
            }
        }
    }

    public final Map<Integer, List<TimeStyleBean>> j(Map<Integer, List<TimeStyleBean>> map) {
        map.put(0, new ArrayList());
        map.put(1, new ArrayList());
        return map;
    }
}
