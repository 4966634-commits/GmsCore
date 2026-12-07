package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStatus;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStatus;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/pme;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStatus;", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStatus;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/wke;", "d", "Lcom/oplus/aiunit/vision/wke;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhysicalMentalStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhysicalMentalStore.kt\ncom/heytap/databaseengineservice/store/business/physicalmental/PhysicalMentalStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n1869#2,2:116\n1869#2,2:118\n*S KotlinDebug\n*F\n+ 1 PhysicalMentalStore.kt\ncom/heytap/databaseengineservice/store/business/physicalmental/PhysicalMentalStore\n*L\n46#1:116,2\n97#1:118,2\n*E\n"})
/* loaded from: classes8.dex */
public final class pme extends e8k<DBPhysicalMentalStatus, PhysicalMentalStatus> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final wke dao;

    public pme() {
        wke wkeVarM0 = this.c.m0();
        Intrinsics.checkNotNullExpressionValue(wkeVarM0, "physicalMentalDao(...)");
        this.dao = wkeVarM0;
        this.b = new mle();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<PhysicalMentalStatus> list) {
        wm4.c("PhysicalMentalStore", "saveSportHealthData list size is " + (list != null ? Integer.valueOf(list.size()) : null));
        List<PhysicalMentalStatus> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return 0;
        }
        if (!this.b.a(list)) {
            return 101001;
        }
        ArrayList arrayList = new ArrayList();
        for (PhysicalMentalStatus physicalMentalStatus : list) {
            arrayList.add(new DBPhysicalMentalStatus(physicalMentalStatus.getSsoid(), physicalMentalStatus.getDataCreatedTimestamp(), physicalMentalStatus.getDataClient(), physicalMentalStatus.getClientModel(), physicalMentalStatus.getType(), physicalMentalStatus.getValue(), physicalMentalStatus.getStress(), physicalMentalStatus.getStressState(), physicalMentalStatus.getDisplay(), 0, 0L, 1536, null));
        }
        uck.b(1073).a(new ArrayList(arrayList), false);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<PhysicalMentalStatus> g(@NotNull List<DBPhysicalMentalStatus> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        ArrayList arrayList = new ArrayList();
        for (DBPhysicalMentalStatus dBPhysicalMentalStatus : dbList) {
            arrayList.add(new PhysicalMentalStatus(dBPhysicalMentalStatus.getSsoid(), dBPhysicalMentalStatus.getStartTimestamp(), dBPhysicalMentalStatus.getDataClient(), dBPhysicalMentalStatus.getClientModel(), dBPhysicalMentalStatus.getType(), dBPhysicalMentalStatus.getValue(), dBPhysicalMentalStatus.getStress(), dBPhysicalMentalStatus.getStressState(), dBPhysicalMentalStatus.getDisplay()));
        }
        wm4.c("PhysicalMentalStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<DBPhysicalMentalStatus> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        wm4.c("PhysicalMentalStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("PhysicalMentalStore", sb.toString());
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        if (count > 0) {
            wke wkeVar = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return wkeVar.k(ssoid, startTime, endTime, sortOrder, count);
        }
        wke wkeVar2 = this.dao;
        Intrinsics.checkNotNull(ssoid);
        return wkeVar2.j(ssoid, startTime, endTime, sortOrder);
    }
}
