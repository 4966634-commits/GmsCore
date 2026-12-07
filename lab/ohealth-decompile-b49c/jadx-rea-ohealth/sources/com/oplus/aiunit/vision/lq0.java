package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.atrialfibril.AtrialFibrilDetail;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.atrialfibril.DBAtrialFibrilDetail;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/lq0;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/atrialfibril/DBAtrialFibrilDetail;", "Lcom/heytap/databaseengine/model/atrialfibril/AtrialFibrilDetail;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/bq0;", "d", "Lcom/oplus/aiunit/vision/bq0;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAtrialFibrilDetailStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtrialFibrilDetailStore.kt\ncom/heytap/databaseengineservice/store/business/AtrialFibrilDetailStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n1869#2,2:81\n*S KotlinDebug\n*F\n+ 1 AtrialFibrilDetailStore.kt\ncom/heytap/databaseengineservice/store/business/AtrialFibrilDetailStore\n*L\n64#1:81,2\n*E\n"})
/* loaded from: classes8.dex */
public final class lq0 extends e8k<DBAtrialFibrilDetail, AtrialFibrilDetail> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final bq0 dao;

    public lq0() {
        this.b = new kq0();
        bq0 bq0VarL = this.c.l();
        Intrinsics.checkNotNullExpressionValue(bq0VarL, "atrialFibrilDetailDao(...)");
        this.dao = bq0VarL;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<? extends AtrialFibrilDetail> list) {
        List<? extends AtrialFibrilDetail> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("AtrialFibrilDetailStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("AtrialFibrilDetailStore", "saveSportHealthData size is: " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<AtrialFibrilDetail> g(@Nullable List<DBAtrialFibrilDetail> dbList, @Nullable DataReadOption option) {
        List<DBAtrialFibrilDetail> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("AtrialFibrilDetailStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBAtrialFibrilDetail dBAtrialFibrilDetail : dbList) {
            AtrialFibrilDetail atrialFibrilDetail = new AtrialFibrilDetail();
            atrialFibrilDetail.setSsoid(dBAtrialFibrilDetail.getSsoid());
            atrialFibrilDetail.setDeviceUniqueId(dBAtrialFibrilDetail.getDeviceUniqueId());
            atrialFibrilDetail.setDataCreatedTimestamp(dBAtrialFibrilDetail.getDataCreatedTimestamp());
            atrialFibrilDetail.setAtrialFibrilStatus(dBAtrialFibrilDetail.getAtrialFibrilStatus());
            atrialFibrilDetail.setReliability(dBAtrialFibrilDetail.getReliability());
            atrialFibrilDetail.setWarnFlag(dBAtrialFibrilDetail.getWarnFlag());
            atrialFibrilDetail.setMetadata(dBAtrialFibrilDetail.getMetadata());
            arrayList.add(atrialFibrilDetail);
        }
        wm4.c("AtrialFibrilDetailStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBAtrialFibrilDetail> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        int count = option.getCount();
        int sortOrder = option.getSortOrder();
        wm4.c("AtrialFibrilDetailStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("AtrialFibrilDetailStore", sb.toString());
        return count > 0 ? this.dao.m(ssoid, startTime, endTime, 1, sortOrder, count) : this.dao.l(ssoid, startTime, endTime, 1, sortOrder);
    }
}
