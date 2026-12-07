package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/lwl;", "", "<init>", "()V", "Lcom/heytap/databaseengine/model/sunshine/SunshineStat;", "stat", "", "b", "(Lcom/heytap/databaseengine/model/sunshine/SunshineStat;)Z", "", "stats", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)I", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSunshineStatistics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineStatistics.kt\ncom/heytap/health/sunshine/util/SunshineStatistics\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,16:1\n774#2:17\n865#2,2:18\n2746#2,3:20\n1563#2:23\n1634#2,3:24\n*S KotlinDebug\n*F\n+ 1 SunshineStatistics.kt\ncom/heytap/health/sunshine/util/SunshineStatistics\n*L\n11#1:17\n11#1:18,2\n12#1:20,3\n13#1:23\n13#1:24,3\n*E\n"})
/* loaded from: classes11.dex */
public final class lwl {

    @NotNull
    public static final lwl a = new lwl();

    public final int a(@NotNull List<SunshineStat> stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        ArrayList arrayList = new ArrayList();
        for (Object obj : stats) {
            if (b((SunshineStat) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty() || arrayList.isEmpty()) {
            return Integer.MIN_VALUE;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((SunshineStat) it.next()).getTotalDuration() > 0) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Integer.valueOf(((SunshineStat) it2.next()).getTotalDuration()));
                }
                return (int) Math.ceil(CollectionsKt.averageOfInt(arrayList2));
            }
        }
        return Integer.MIN_VALUE;
    }

    public final boolean b(@NotNull SunshineStat stat) {
        Intrinsics.checkNotNullParameter(stat, "stat");
        if (stat.getSsoid().length() > 0) {
            return stat.getTotalDuration() > 0 || stat.getVitaminDIngestion() <= 0;
        }
        return false;
    }
}
