package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepIndex;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/w5j;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/SleepIndex;", "sleepIndexList", "", "b", "(Ljava/util/List;)Ljava/util/List;", "", "value", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Integer;)I", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class w5j {
    public final int a(@Nullable Integer value) {
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    @NotNull
    public final List<SleepIndex> b(@NotNull List<? extends SleepIndex> sleepIndexList) {
        Intrinsics.checkNotNullParameter(sleepIndexList, "sleepIndexList");
        HashMap map = new HashMap();
        for (SleepIndex sleepIndex : sleepIndexList) {
            f2b.c("sleepIndexProcess", "sleepIndex:" + sleepIndex);
            if (map.containsKey(Long.valueOf(sleepIndex.getDataTimestamp()))) {
                Object obj = map.get(Long.valueOf(sleepIndex.getDataTimestamp()));
                Intrinsics.checkNotNull(obj);
                if (a(sleepIndex.getAvgSleepSpo2()) > a(((SleepIndex) obj).getAvgSleepSpo2())) {
                    map.put(Long.valueOf(sleepIndex.getDataTimestamp()), sleepIndex);
                }
            } else {
                map.put(Long.valueOf(sleepIndex.getDataTimestamp()), sleepIndex);
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(map.values());
        return arrayList;
    }
}
