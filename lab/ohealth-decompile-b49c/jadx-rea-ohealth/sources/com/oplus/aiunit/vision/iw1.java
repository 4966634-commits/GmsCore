package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.bloodsugar.BloodSugar;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugar;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 !2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/iw1;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugar;", "Lcom/heytap/databaseengine/model/bloodsugar/BloodSugar;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/heytap/databaseengine/option/DataDeleteOption;", "b", "(Lcom/heytap/databaseengine/option/DataDeleteOption;)I", "", "userId", "dataClient", "", "dataCreatedTimestamp", "", "n", "(Ljava/lang/String;Ljava/lang/String;J)Z", "Lcom/oplus/aiunit/vision/av1;", "d", "Lcom/oplus/aiunit/vision/av1;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodSugarStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodSugarStore.kt\ncom/heytap/databaseengineservice/store/business/bloodsugar/BloodSugarStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n1869#2,2:159\n*S KotlinDebug\n*F\n+ 1 BloodSugarStore.kt\ncom/heytap/databaseengineservice/store/business/bloodsugar/BloodSugarStore\n*L\n119#1:159,2\n*E\n"})
/* loaded from: classes8.dex */
public final class iw1 extends e8k<DBBloodSugar, BloodSugar> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final av1 dao;

    public iw1() {
        av1 av1VarR = this.c.r();
        Intrinsics.checkNotNullExpressionValue(av1VarR, "bloodSugarDao(...)");
        this.dao = av1VarR;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(@NotNull DataDeleteOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        wm4.c("BloodSugarStore", "delete startTime:" + option.getStartTime());
        String ssoid = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        String deviceUniqueId = option.getDeviceUniqueId();
        Intrinsics.checkNotNullExpressionValue(deviceUniqueId, "getDeviceUniqueId(...)");
        return n(ssoid, deviceUniqueId, option.getStartTime()) ? 0 : 101003;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<? extends BloodSugar> list) {
        List<? extends BloodSugar> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("BloodSugarStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("BloodSugarStore", "saveSportHealthData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        long jC = this.dao.c(list.get(0).getSsoid());
        for (BloodSugar bloodSugar : list) {
            if (cgl.d(bloodSugar.getValue())) {
                wm4.c("BloodSugarStore", "saveSportHealthData value is invalid!");
            } else {
                arrayList.add(new DBBloodSugar(bloodSugar.getSsoid(), bloodSugar.getDataClient(), bloodSugar.getClientModel(), bloodSugar.getType(), bloodSugar.getValue(), bloodSugar.getTrend(), bloodSugar.getDataCreatedTimestamp(), bloodSugar.getDisplay(), bloodSugar.getSyncStatus(), jC));
            }
        }
        return !this.dao.a(arrayList).isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<BloodSugar> g(@Nullable List<DBBloodSugar> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        List<DBBloodSugar> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("BloodSugarStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBBloodSugar dBBloodSugar : dbList) {
            arrayList.add(new BloodSugar(dBBloodSugar.getSsoid(), dBBloodSugar.getDataClient(), dBBloodSugar.getClientModel(), dBBloodSugar.getType(), dBBloodSugar.getValue(), dBBloodSugar.getTrend(), dBBloodSugar.getDataCreatedTimestamp(), dBBloodSugar.getDisplay(), dBBloodSugar.getSyncStatus()));
        }
        wm4.c("BloodSugarStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBBloodSugar> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        int count = option.getCount();
        int sortOrder = option.getSortOrder();
        List<String> deviceCategoryList = option instanceof DataReadOptionV2 ? ((DataReadOptionV2) option).getDeviceCategoryList() : null;
        wm4.c("BloodSugarStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime + ", clientModel:" + deviceCategoryList);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("BloodSugarStore", sb.toString());
        return deviceCategoryList != null ? count > 0 ? this.dao.n(ssoid, startTime, endTime, sortOrder, count, deviceCategoryList) : this.dao.m(ssoid, startTime, endTime, sortOrder, deviceCategoryList) : count > 0 ? this.dao.i(ssoid, startTime, endTime, sortOrder, count) : this.dao.f(ssoid, startTime, endTime, sortOrder);
    }

    public final boolean n(String userId, String dataClient, long dataCreatedTimestamp) {
        DBBloodSugar dBBloodSugarL = this.dao.l(userId, dataCreatedTimestamp, dataClient, 1);
        if (dBBloodSugarL == null) {
            return true;
        }
        wm4.c("BloodSugarStore", "delete data startTime:" + dBBloodSugarL.getStartTimestamp());
        dBBloodSugarL.setDisplay(2);
        dBBloodSugarL.setSyncStatus(0);
        boolean z = this.dao.o(dBBloodSugarL) > 0;
        vw9 vw9VarB = uck.b(1058);
        Intrinsics.checkNotNull(vw9VarB, "null cannot be cast to non-null type com.heytap.databaseengineservice.store.stat.StatBloodSugar");
        ((w4l) vw9VarB).a(CollectionsKt.mutableListOf(dBBloodSugarL), z);
        return z;
    }
}
