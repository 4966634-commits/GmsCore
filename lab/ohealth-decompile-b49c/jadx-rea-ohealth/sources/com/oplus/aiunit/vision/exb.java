package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.menstrualcycle.MenstrualCycle;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycle;
import com.heytap.databaseengineservice.store.business.menstrualcycle.MenstrualCycleDeleteHelper;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 !2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/exb;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBMenstrualCycle;", "Lcom/heytap/databaseengine/model/menstrualcycle/MenstrualCycle;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/heytap/databaseengine/option/DataDeleteOption;", "b", "(Lcom/heytap/databaseengine/option/DataDeleteOption;)I", "", "userId", "dataClient", "", "startTime", "", "n", "(Ljava/lang/String;Ljava/lang/String;J)Z", "Lcom/oplus/aiunit/vision/gvb;", "d", "Lcom/oplus/aiunit/vision/gvb;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualCycleStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualCycleStore.kt\ncom/heytap/databaseengineservice/store/business/menstrualcycle/MenstrualCycleStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,140:1\n774#2:141\n865#2,2:142\n1869#2,2:144\n*S KotlinDebug\n*F\n+ 1 MenstrualCycleStore.kt\ncom/heytap/databaseengineservice/store/business/menstrualcycle/MenstrualCycleStore\n*L\n47#1:141\n47#1:142,2\n93#1:144,2\n*E\n"})
/* loaded from: classes8.dex */
public final class exb extends e8k<DBMenstrualCycle, MenstrualCycle> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final gvb dao;

    public exb() {
        this.b = new xwb();
        gvb gvbVarF0 = this.c.f0();
        Intrinsics.checkNotNullExpressionValue(gvbVarF0, "menstrualCycleDao(...)");
        this.dao = gvbVarF0;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(@NotNull DataDeleteOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        wm4.c("MenstrualCycleStore", "delete option:" + option);
        if (MenstrualCycleDeleteHelper.l(option.getStartTime(), option.getDeviceUniqueId())) {
            String ssoid = option.getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
            int iF = MenstrualCycleDeleteHelper.f(ssoid);
            if (iF == 0) {
                z12.e(this.a, 20);
                z12.e(this.a, 21);
            }
            return iF;
        }
        String ssoid2 = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid2, "getSsoid(...)");
        String deviceUniqueId = option.getDeviceUniqueId();
        Intrinsics.checkNotNullExpressionValue(deviceUniqueId, "getDeviceUniqueId(...)");
        if (!n(ssoid2, deviceUniqueId, option.getStartTime())) {
            return 101003;
        }
        z12.e(this.a, 20);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<MenstrualCycle> list) {
        List<MenstrualCycle> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("MenstrualCycleStore", "save data list is null or empty!");
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            MenstrualCycle menstrualCycle = (MenstrualCycle) obj;
            if (MenstrualCycleDeleteHelper.r(menstrualCycle.getSsoid(), menstrualCycle.getUpdateTimestamp())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            wm4.d("MenstrualCycleStore", "save data filtered by delete watermark, origin size:" + list.size());
            return 0;
        }
        wm4.c("MenstrualCycleStore", "saveSportHealthData size is: " + arrayList.size());
        if (!this.b.a(arrayList)) {
            return 101001;
        }
        z12.e(this.a, 20);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<MenstrualCycle> g(@Nullable List<DBMenstrualCycle> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        List<DBMenstrualCycle> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("MenstrualCycleStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBMenstrualCycle dBMenstrualCycle : dbList) {
            arrayList.add(new MenstrualCycle(dBMenstrualCycle.getSsoid(), dBMenstrualCycle.getStartTimestamp(), dBMenstrualCycle.getEndTimestamp(), dBMenstrualCycle.getStopType(), dBMenstrualCycle.getDataClient(), dBMenstrualCycle.getClientModel(), dBMenstrualCycle.getUpdateTimestamp(), dBMenstrualCycle.getDisplay(), dBMenstrualCycle.getSyncStatus()));
        }
        wm4.c("MenstrualCycleStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBMenstrualCycle> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        int count = option.getCount();
        int sortOrder = option.getSortOrder();
        wm4.c("MenstrualCycleStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("MenstrualCycleStore", sb.toString());
        return count > 0 ? this.dao.o(ssoid, startTime, endTime, 1, sortOrder, count) : this.dao.q(ssoid, startTime, endTime, 1, sortOrder);
    }

    public final boolean n(String userId, String dataClient, long startTime) {
        DBMenstrualCycle dBMenstrualCycleL = this.dao.l(userId, startTime, dataClient, 1);
        if (dBMenstrualCycleL == null) {
            return true;
        }
        wm4.c("MenstrualCycleStore", "delete data startTime:" + dBMenstrualCycleL.getStartTimestamp());
        dBMenstrualCycleL.setDisplay(2);
        dBMenstrualCycleL.setSyncStatus(0);
        dBMenstrualCycleL.setUpdateTimestamp(System.currentTimeMillis());
        return this.dao.n(dBMenstrualCycleL) > 0;
    }
}
