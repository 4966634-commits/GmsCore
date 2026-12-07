package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.snore.SnoreOsaModel;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaModel;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u000e\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\f0\u000bj\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\f`\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/xoj;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/snore/DBSnoreOsaModel;", "Lcom/heytap/databaseengine/model/snore/SnoreOsaModel;", "<init>", "()V", "", "ssoid", "", "startTime", "endTime", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "n", "(Ljava/lang/String;JJ)Ljava/util/HashMap;", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/ooj;", "d", "Lcom/oplus/aiunit/vision/ooj;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnoreOsaModelStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnoreOsaModelStore.kt\ncom/heytap/databaseengineservice/store/business/snore/SnoreOsaModelStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,152:1\n1869#2,2:153\n1869#2,2:155\n*S KotlinDebug\n*F\n+ 1 SnoreOsaModelStore.kt\ncom/heytap/databaseengineservice/store/business/snore/SnoreOsaModelStore\n*L\n88#1:153,2\n134#1:155,2\n*E\n"})
/* loaded from: classes8.dex */
public final class xoj extends e8k<DBSnoreOsaModel, SnoreOsaModel> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ooj dao;

    public xoj() {
        ooj oojVarK0 = this.c.K0();
        Intrinsics.checkNotNullExpressionValue(oojVarK0, "snoreOsaModelDao(...)");
        this.dao = oojVarK0;
    }

    private final HashMap<String, List<DBSnoreOsaModel>> n(String ssoid, long startTime, long endTime) {
        List<DBSnoreOsaModel> listF = this.dao.f(ssoid, startTime, endTime);
        HashMap<String, List<DBSnoreOsaModel>> map = new HashMap<>();
        if (listF != null) {
            for (DBSnoreOsaModel dBSnoreOsaModel : listF) {
                List<DBSnoreOsaModel> list = map.get(dBSnoreOsaModel.getDataClient() + "_" + dBSnoreOsaModel.getDataCreatedTimestamp());
                if (list == null) {
                    String str = dBSnoreOsaModel.getDataClient() + "_" + dBSnoreOsaModel.getDataCreatedTimestamp();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dBSnoreOsaModel);
                    map.put(str, arrayList);
                } else {
                    list.add(dBSnoreOsaModel);
                }
            }
        }
        return map;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<SnoreOsaModel> list) {
        List<SnoreOsaModel> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("SnoreOsaModelStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("SnoreOsaModelStore", "saveSportHealthData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        long dataCreatedTimestamp = list.get(0).getDataCreatedTimestamp();
        long dataCreatedTimestamp2 = list.get(0).getDataCreatedTimestamp();
        long jCoerceAtMost = dataCreatedTimestamp;
        long jCoerceAtLeast = dataCreatedTimestamp2;
        for (SnoreOsaModel snoreOsaModel : list) {
            jCoerceAtMost = RangesKt.coerceAtMost(snoreOsaModel.getDataCreatedTimestamp(), jCoerceAtMost);
            jCoerceAtLeast = RangesKt.coerceAtLeast(snoreOsaModel.getDataCreatedTimestamp(), jCoerceAtLeast);
        }
        HashMap<String, List<DBSnoreOsaModel>> mapN = n(list.get(0).getSsoid(), jCoerceAtMost, jCoerceAtLeast);
        for (SnoreOsaModel snoreOsaModel2 : list) {
            if (mapN.get(snoreOsaModel2.getDataClient() + "_" + snoreOsaModel2.getDataCreatedTimestamp()) != null) {
                wm4.c("SnoreOsaModelStore", "saveSportHealthData data is invalid!");
            } else {
                arrayList.add(new DBSnoreOsaModel(snoreOsaModel2.getSsoid(), snoreOsaModel2.getDataClient(), snoreOsaModel2.getDataCreatedTimestamp(), snoreOsaModel2.getRecordStartTimestamp(), snoreOsaModel2.getRecordEndTimestamp(), snoreOsaModel2.getTotalSignalLen(), snoreOsaModel2.getCurFrameSnoreNum(), snoreOsaModel2.getLastFrameSnoreNum(), nk8.g(snoreOsaModel2.getFeatures()), 0, 0L, 1, 0));
            }
        }
        return !this.dao.a(arrayList).isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<SnoreOsaModel> g(@Nullable List<DBSnoreOsaModel> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        List<DBSnoreOsaModel> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("SnoreOsaModelStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Iterator it = dbList.iterator(); it.hasNext(); it = it) {
            DBSnoreOsaModel dBSnoreOsaModel = (DBSnoreOsaModel) it.next();
            arrayList.add(new SnoreOsaModel(dBSnoreOsaModel.getSsoid(), dBSnoreOsaModel.getDataClient(), dBSnoreOsaModel.getDataCreatedTimestamp(), dBSnoreOsaModel.getRecordStartTimestamp(), dBSnoreOsaModel.getRecordEndTimestamp(), dBSnoreOsaModel.getTotalSignalLen(), dBSnoreOsaModel.getCurFrameSnoreNum(), dBSnoreOsaModel.getLastFrameSnoreNum(), nk8.d(dBSnoreOsaModel.getFeatures(), Float.class)));
        }
        wm4.c("SnoreOsaModelStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBSnoreOsaModel> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        wm4.c("SnoreOsaModelStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SnoreOsaModelStore", sb.toString());
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        if (count > 0) {
            ooj oojVar = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return oojVar.c(ssoid, startTime, endTime, 1, sortOrder, count);
        }
        ooj oojVar2 = this.dao;
        Intrinsics.checkNotNull(ssoid);
        return oojVar2.l(ssoid, startTime, endTime, 1, sortOrder);
    }
}
