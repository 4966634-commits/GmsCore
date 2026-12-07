package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.homev4.cards.timeline.NodeType;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.ToIntFunction;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u000b\u0010\bJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0002¢\u0006\u0004\b\r\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/yz4;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/vjm;", "tags", "d", "(Ljava/util/List;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/hhn;", "nodes", "g", "list", "c", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimelineUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineUtils.kt\ncom/heytap/health/homev4/cards/timeline/DataProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,122:1\n3301#2,10:123\n*S KotlinDebug\n*F\n+ 1 TimelineUtils.kt\ncom/heytap/health/homev4/cards/timeline/DataProcessor\n*L\n29#1:123,10\n*E\n"})
/* loaded from: classes10.dex */
public final class yz4 {

    @NotNull
    public static final yz4 a = new yz4();

    public static final int e(vjm vjmVar) {
        Intrinsics.checkNotNull(vjmVar, "null cannot be cast to non-null type com.heytap.health.homev4.cards.timeline.SportTag");
        return ((pvk) vjmVar).getCom.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement.LEVEL java.lang.String();
    }

    public static final int f(Function1 function1, Object obj) {
        return ((Number) function1.invoke(obj)).intValue();
    }

    public final List<hhn> c(List<? extends hhn> list) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (hhn hhnVar : CollectionsKt.asReversed(list)) {
            if (hhnVar.getType() == NodeType.MEDAL || !linkedHashSet.contains(hhnVar.getType())) {
                arrayList.add(hhnVar);
                linkedHashSet.add(hhnVar.getType());
                if (hhnVar.getType() == NodeType.DAILY_ACTIVITY) {
                    linkedHashSet.add(NodeType.STEP);
                    linkedHashSet.add(NodeType.CONSUMPTION);
                    linkedHashSet.add(NodeType.WORKOUT);
                    linkedHashSet.add(NodeType.MOVE_ABOUT);
                }
            }
        }
        return CollectionsKt.asReversedMutable(arrayList);
    }

    @NotNull
    public final List<vjm> d(@NotNull List<? extends vjm> tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        ArrayList arrayList = new ArrayList(tags.size());
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : tags) {
            if (((vjm) obj) instanceof pvk) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        Pair pair = new Pair(arrayList2, arrayList3);
        List list = (List) pair.component1();
        List<vjm> list2 = (List) pair.component2();
        final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.wz4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Integer.valueOf(yz4.e((vjm) obj2));
            }
        };
        Comparator comparatorComparingInt = Comparator.comparingInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.xz4
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj2) {
                return yz4.f(function1, obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(comparatorComparingInt, "comparingInt(...)");
        vjm vjmVar = (vjm) CollectionsKt.maxWithOrNull(list, comparatorComparingInt);
        if (vjmVar == null) {
            return list2;
        }
        arrayList.addAll(list2);
        arrayList.add(vjmVar);
        return arrayList;
    }

    @NotNull
    public final List<hhn> g(@NotNull List<? extends hhn> nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < nodes.size()) {
            hhn hhnVar = nodes.get(i);
            if (hhnVar.getEndTime() == 0) {
                arrayList.add(hhnVar);
            } else {
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i2 = i + 1;
                    if (i2 >= nodes.size()) {
                        break;
                    }
                    hhn hhnVar2 = nodes.get(i2);
                    if (hhnVar2.getStartTime() > hhnVar.getEndTime() || hhnVar2.getEndTime() > 0) {
                        break;
                    }
                    arrayList2.add(hhnVar2);
                    i = i2;
                }
                hhnVar.l().addAll(c(arrayList2));
                arrayList.add(hhnVar);
            }
            i++;
        }
        return arrayList;
    }
}
