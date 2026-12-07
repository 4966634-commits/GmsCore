package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.atrialfibril.AtrialFibrilWarn;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.atrialfibril.DBAtrialFibrilWarn;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/ar0;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/atrialfibril/DBAtrialFibrilWarn;", "Lcom/heytap/databaseengine/model/atrialfibril/AtrialFibrilWarn;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/pq0;", "d", "Lcom/oplus/aiunit/vision/pq0;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAtrialFibrilWarnStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtrialFibrilWarnStore.kt\ncom/heytap/databaseengineservice/store/business/AtrialFibrilWarnStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n1869#2,2:81\n*S KotlinDebug\n*F\n+ 1 AtrialFibrilWarnStore.kt\ncom/heytap/databaseengineservice/store/business/AtrialFibrilWarnStore\n*L\n64#1:81,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ar0 extends e8k<DBAtrialFibrilWarn, AtrialFibrilWarn> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final pq0 dao;

    public ar0() {
        this.b = new yq0();
        pq0 pq0VarM = this.c.m();
        Intrinsics.checkNotNullExpressionValue(pq0VarM, "atrialFibrilWarnDao(...)");
        this.dao = pq0VarM;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<? extends AtrialFibrilWarn> list) {
        List<? extends AtrialFibrilWarn> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("AtrialFibrilWarnStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("AtrialFibrilWarnStore", "saveSportHealthData size is: " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<AtrialFibrilWarn> g(@Nullable List<DBAtrialFibrilWarn> dbList, @Nullable DataReadOption option) {
        List<DBAtrialFibrilWarn> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("AtrialFibrilWarnStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBAtrialFibrilWarn dBAtrialFibrilWarn : dbList) {
            AtrialFibrilWarn atrialFibrilWarn = new AtrialFibrilWarn();
            atrialFibrilWarn.setSsoid(dBAtrialFibrilWarn.getSsoid());
            atrialFibrilWarn.setDeviceUniqueId(dBAtrialFibrilWarn.getDeviceUniqueId());
            atrialFibrilWarn.setDataCreatedTimestamp(dBAtrialFibrilWarn.getDataCreatedTimestamp());
            atrialFibrilWarn.setAtrialFibrilStatus(dBAtrialFibrilWarn.getAtrialFibrilStatus());
            atrialFibrilWarn.setReliability(dBAtrialFibrilWarn.getReliability());
            atrialFibrilWarn.setWarnFlag(dBAtrialFibrilWarn.getWarnFlag());
            atrialFibrilWarn.setMetadata(dBAtrialFibrilWarn.getMetadata());
            arrayList.add(atrialFibrilWarn);
        }
        wm4.c("AtrialFibrilWarnStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<DBAtrialFibrilWarn> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        int count = option.getCount();
        int sortOrder = option.getSortOrder();
        wm4.c("AtrialFibrilWarnStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("AtrialFibrilWarnStore", sb.toString());
        if (count > 0) {
            List<DBAtrialFibrilWarn> listD = this.dao.d(2, ssoid, startTime, endTime, sortOrder, count);
            Intrinsics.checkNotNullExpressionValue(listD, "queryRangeDataWithLimit(...)");
            return listD;
        }
        List<DBAtrialFibrilWarn> listG = this.dao.g(2, ssoid, startTime, endTime, sortOrder);
        Intrinsics.checkNotNullExpressionValue(listG, "queryRangeData(...)");
        return listG;
    }
}
