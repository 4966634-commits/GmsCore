package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.newsleep.SleepAdvice;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.newsleep.DBSleepAdvice;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/nri;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/newsleep/DBSleepAdvice;", "Lcom/heytap/databaseengine/model/newsleep/SleepAdvice;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/dri;", "d", "Lcom/oplus/aiunit/vision/dri;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepAdviceStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepAdviceStore.kt\ncom/heytap/databaseengineservice/store/business/newsleep/SleepAdviceStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,114:1\n1869#2,2:115\n*S KotlinDebug\n*F\n+ 1 SleepAdviceStore.kt\ncom/heytap/databaseengineservice/store/business/newsleep/SleepAdviceStore\n*L\n97#1:115,2\n*E\n"})
/* loaded from: classes8.dex */
public final class nri extends e8k<DBSleepAdvice, SleepAdvice> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final dri dao;

    public nri() {
        dri driVarW0 = this.c.w0();
        Intrinsics.checkNotNullExpressionValue(driVarW0, "sleepAdviceDao(...)");
        this.dao = driVarW0;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<SleepAdvice> list) {
        List<SleepAdvice> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("SleepAdviceStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("SleepAdviceStore", "saveSportHealthData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        long dataTimestamp = list.get(0).getDataTimestamp();
        long dataTimestamp2 = list.get(0).getDataTimestamp();
        for (SleepAdvice sleepAdvice : list) {
            dataTimestamp = RangesKt.coerceAtMost(sleepAdvice.getDataTimestamp(), dataTimestamp);
            dataTimestamp2 = RangesKt.coerceAtLeast(sleepAdvice.getDataTimestamp(), dataTimestamp2);
        }
        long jC = this.dao.c(list.get(0).getSsoid());
        for (SleepAdvice sleepAdvice2 : list) {
            arrayList.add(new DBSleepAdvice(sleepAdvice2.getSsoid(), sleepAdvice2.getDataClient(), sleepAdvice2.getDataTimestamp(), sleepAdvice2.getBedtime(), sleepAdvice2.getOutBedtime(), sleepAdvice2.getDuration(), sleepAdvice2.getBurden(), 0, jC));
        }
        return !this.dao.a(arrayList).isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<SleepAdvice> g(@NotNull List<DBSleepAdvice> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        ArrayList arrayList = new ArrayList();
        for (DBSleepAdvice dBSleepAdvice : dbList) {
            arrayList.add(new SleepAdvice(dBSleepAdvice.getSsoid(), dBSleepAdvice.getDataClient(), dBSleepAdvice.getDataTimestamp(), dBSleepAdvice.getBedtime(), dBSleepAdvice.getOutBedtime(), dBSleepAdvice.getDuration(), dBSleepAdvice.getBurden(), dBSleepAdvice.getSyncStatus()));
        }
        wm4.c("SleepAdviceStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<DBSleepAdvice> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        wm4.c("SleepAdviceStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SleepAdviceStore", sb.toString());
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        if (count > 0) {
            dri driVar = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return driVar.k(ssoid, startTime, endTime, sortOrder, count);
        }
        dri driVar2 = this.dao;
        Intrinsics.checkNotNull(ssoid);
        return driVar2.j(ssoid, startTime, endTime, sortOrder);
    }
}
