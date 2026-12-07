package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.menstrualcycle.Ovulation;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBOvulation;
import com.heytap.databaseengineservice.store.business.menstrualcycle.MenstrualCycleDeleteHelper;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 !2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/n0e;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBOvulation;", "Lcom/heytap/databaseengine/model/menstrualcycle/Ovulation;", "<init>", "()V", "", "userId", "dataClient", "", "startTime", "", "n", "(Ljava/lang/String;Ljava/lang/String;J)Z", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/heytap/databaseengine/option/DataDeleteOption;", "b", "(Lcom/heytap/databaseengine/option/DataDeleteOption;)I", "Lcom/oplus/aiunit/vision/a0e;", "d", "Lcom/oplus/aiunit/vision/a0e;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOvulationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OvulationStore.kt\ncom/heytap/databaseengineservice/store/business/menstrualcycle/OvulationStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,153:1\n774#2:154\n865#2,2:155\n1869#2,2:157\n295#2,2:159\n*S KotlinDebug\n*F\n+ 1 OvulationStore.kt\ncom/heytap/databaseengineservice/store/business/menstrualcycle/OvulationStore\n*L\n45#1:154\n45#1:155,2\n110#1:157,2\n143#1:159,2\n*E\n"})
/* loaded from: classes8.dex */
public final class n0e extends e8k<DBOvulation, Ovulation> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final a0e dao;

    public n0e() {
        a0e a0eVarJ0 = this.c.j0();
        Intrinsics.checkNotNullExpressionValue(a0eVarJ0, "ovulationDao(...)");
        this.dao = a0eVarJ0;
    }

    private final boolean n(String userId, String dataClient, long startTime) {
        Object next;
        int i = h55.i(startTime);
        List<DBOvulation> listG = this.dao.g(userId, i, i, 2, 0);
        if (listG != null) {
            Iterator<T> it = listG.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((DBOvulation) next).getDataClient(), dataClient)) {
                    break;
                }
            }
            DBOvulation dBOvulation = (DBOvulation) next;
            if (dBOvulation != null) {
                wm4.c("OvulationStore", "delete data ovulaDate:" + dBOvulation.getOvulaDate());
                dBOvulation.setDisplay(2);
                dBOvulation.setSyncStatus(0);
                return this.dao.d(dBOvulation) > 0;
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(@NotNull DataDeleteOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        wm4.c("OvulationStore", "delete ovulation data");
        String ssoid = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        String deviceUniqueId = option.getDeviceUniqueId();
        Intrinsics.checkNotNullExpressionValue(deviceUniqueId, "getDeviceUniqueId(...)");
        return n(ssoid, deviceUniqueId, option.getStartTime()) ? 0 : 101003;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<Ovulation> list) {
        List<Ovulation> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("OvulationStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("OvulationStore", "saveSportHealthData size is: " + list.size());
        ArrayList<Ovulation> arrayList = new ArrayList();
        for (Object obj : list) {
            Ovulation ovulation = (Ovulation) obj;
            if (MenstrualCycleDeleteHelper.s(ovulation.getSsoid(), ovulation.getOvulaDateAlgorTime())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            wm4.d("OvulationStore", "save data filtered by delete watermark, origin size:" + list.size());
            return 0;
        }
        ArrayList arrayList2 = new ArrayList();
        long jC = this.dao.c(((Ovulation) arrayList.get(0)).getSsoid());
        for (Ovulation ovulation2 : arrayList) {
            arrayList2.add(new DBOvulation(ovulation2.getSsoid(), ovulation2.getDataClient(), ovulation2.getClientModel(), ovulation2.getOvulaDate(), ovulation2.getOvulationPreType(), ovulation2.getOvulaDateAlgorTime(), ovulation2.getOvulaBeginDate(), ovulation2.getOvulaEndDate(), ovulation2.getDisplay(), ovulation2.getSyncStatus(), jC));
        }
        return !this.dao.a(arrayList2).isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<Ovulation> g(@Nullable List<DBOvulation> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        List<DBOvulation> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("OvulationStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBOvulation dBOvulation : dbList) {
            arrayList.add(new Ovulation(dBOvulation.getSsoid(), dBOvulation.getDataClient(), dBOvulation.getClientModel(), dBOvulation.getOvulaDate(), dBOvulation.getOvulationPreType(), dBOvulation.getOvulaDateAlgorTime(), dBOvulation.getOvulaBeginDate(), dBOvulation.getOvulaEndDate(), dBOvulation.getDisplay(), dBOvulation.getSyncStatus()));
        }
        wm4.c("OvulationStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBOvulation> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        int i = h55.i(option.getStartTime());
        int i2 = h55.i(option.getEndTime());
        String ssoid = option.getSsoid();
        int count = option.getCount();
        int sortOrder = option.getSortOrder();
        wm4.c("OvulationStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + i + Consistents.SPLIT_DOS + i2);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("OvulationStore", sb.toString());
        if (count > 0) {
            a0e a0eVar = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return a0eVar.e(ssoid, i, i2, 2, sortOrder, count);
        }
        a0e a0eVar2 = this.dao;
        Intrinsics.checkNotNull(ssoid);
        return a0eVar2.g(ssoid, i, i2, 2, sortOrder);
    }
}
