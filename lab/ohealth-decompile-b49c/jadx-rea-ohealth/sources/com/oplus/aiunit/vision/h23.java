package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.cervicalspine.CervicalSpineAction;
import com.heytap.databaseengine.model.cervicalspine.DetectType;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpineAction;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00162\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/h23;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/cervicalspine/DBCervicalSpineAction;", "Lcom/heytap/databaseengine/model/cervicalspine/CervicalSpineAction;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/y13;", "d", "Lcom/oplus/aiunit/vision/y13;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCervicalSpineActionStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CervicalSpineActionStore.kt\ncom/heytap/databaseengineservice/store/business/cervicalspine/CervicalSpineActionStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1869#2,2:107\n*S KotlinDebug\n*F\n+ 1 CervicalSpineActionStore.kt\ncom/heytap/databaseengineservice/store/business/cervicalspine/CervicalSpineActionStore\n*L\n90#1:107,2\n*E\n"})
/* loaded from: classes8.dex */
public final class h23 extends e8k<DBCervicalSpineAction, CervicalSpineAction> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final y13 dao;

    public h23() {
        y13 y13VarY = this.c.y();
        Intrinsics.checkNotNullExpressionValue(y13VarY, "cervicalSpineActionDao(...)");
        this.dao = y13VarY;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<CervicalSpineAction> list) {
        List<CervicalSpineAction> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("CervicalSpineActionStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("CervicalSpineActionStore", "saveSportHealthData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        for (CervicalSpineAction cervicalSpineAction : list) {
            String ssoid = cervicalSpineAction.getSsoid();
            String str = "";
            if (ssoid == null) {
                ssoid = "";
            }
            String dataClient = cervicalSpineAction.getDataClient();
            if (dataClient != null) {
                str = dataClient;
            }
            arrayList.add(new DBCervicalSpineAction(ssoid, str, cervicalSpineAction.getClientModel(), cervicalSpineAction.getStartTimestamp(), nk8.g(cervicalSpineAction.getDetectTypeList()), 0, 0L));
        }
        List<Long> listA = this.dao.a(arrayList);
        Intrinsics.checkNotNull(listA);
        return !listA.isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<CervicalSpineAction> g(@NotNull List<DBCervicalSpineAction> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        if (dbList.isEmpty()) {
            wm4.d("CervicalSpineActionStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBCervicalSpineAction dBCervicalSpineAction : dbList) {
            if (dBCervicalSpineAction != null) {
                String ssoid = dBCervicalSpineAction.getSsoid();
                String dataClient = dBCervicalSpineAction.getDataClient();
                String clientModel = dBCervicalSpineAction.getClientModel();
                long startTimestamp = dBCervicalSpineAction.getStartTimestamp();
                List listD = nk8.d(dBCervicalSpineAction.getDetectTypeList(), DetectType.class);
                Intrinsics.checkNotNullExpressionValue(listD, "fromJsonToList(...)");
                arrayList.add(new CervicalSpineAction(ssoid, dataClient, clientModel, startTimestamp, listD));
            }
        }
        wm4.c("CervicalSpineActionStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBCervicalSpineAction> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        int count = option.getCount();
        int sortOrder = option.getSortOrder();
        wm4.c("CervicalSpineActionStore", "readSportHealthData: type is " + option.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("CervicalSpineActionStore", sb.toString());
        return count > 0 ? this.dao.h(ssoid, startTime, endTime, count, sortOrder) : this.dao.i(ssoid, startTime, endTime, sortOrder);
    }
}
