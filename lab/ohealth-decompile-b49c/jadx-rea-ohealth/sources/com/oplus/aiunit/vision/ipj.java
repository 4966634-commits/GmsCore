package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.snore.SnoreOsaSummarize;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaSummarize;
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

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u000e\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\f0\u000bj\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\f`\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/ipj;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/snore/DBSnoreOsaSummarize;", "Lcom/heytap/databaseengine/model/snore/SnoreOsaSummarize;", "<init>", "()V", "", "ssoid", "", "startTime", "endTime", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "n", "(Ljava/lang/String;JJ)Ljava/util/HashMap;", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/zoj;", "d", "Lcom/oplus/aiunit/vision/zoj;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnoreOsaSummarizeStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnoreOsaSummarizeStore.kt\ncom/heytap/databaseengineservice/store/business/snore/SnoreOsaSummarizeStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n1869#2,2:169\n1869#2,2:171\n*S KotlinDebug\n*F\n+ 1 SnoreOsaSummarizeStore.kt\ncom/heytap/databaseengineservice/store/business/snore/SnoreOsaSummarizeStore\n*L\n96#1:169,2\n142#1:171,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ipj extends e8k<DBSnoreOsaSummarize, SnoreOsaSummarize> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final zoj dao;

    public ipj() {
        zoj zojVarL0 = this.c.L0();
        Intrinsics.checkNotNullExpressionValue(zojVarL0, "snoreOsaSummarizeDao(...)");
        this.dao = zojVarL0;
    }

    private final HashMap<String, List<DBSnoreOsaSummarize>> n(String ssoid, long startTime, long endTime) {
        List<DBSnoreOsaSummarize> listF = this.dao.f(ssoid, startTime, endTime);
        HashMap<String, List<DBSnoreOsaSummarize>> map = new HashMap<>();
        if (listF != null) {
            for (DBSnoreOsaSummarize dBSnoreOsaSummarize : listF) {
                List<DBSnoreOsaSummarize> list = map.get(dBSnoreOsaSummarize.getDataClient() + "_" + dBSnoreOsaSummarize.getDataCreatedTimestamp());
                if (list == null) {
                    String str = dBSnoreOsaSummarize.getDataClient() + "_" + dBSnoreOsaSummarize.getDataCreatedTimestamp();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dBSnoreOsaSummarize);
                    map.put(str, arrayList);
                } else {
                    list.add(dBSnoreOsaSummarize);
                }
            }
        }
        return map;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<SnoreOsaSummarize> list) {
        List<SnoreOsaSummarize> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("SnoreOsaSummarizeStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("SnoreOsaSummarizeStore", "saveSportHealthData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        long dataCreatedTimestamp = list.get(0).getDataCreatedTimestamp();
        long dataCreatedTimestamp2 = list.get(0).getDataCreatedTimestamp();
        long jCoerceAtMost = dataCreatedTimestamp;
        long jCoerceAtLeast = dataCreatedTimestamp2;
        for (SnoreOsaSummarize snoreOsaSummarize : list) {
            jCoerceAtMost = RangesKt.coerceAtMost(snoreOsaSummarize.getDataCreatedTimestamp(), jCoerceAtMost);
            jCoerceAtLeast = RangesKt.coerceAtLeast(snoreOsaSummarize.getDataCreatedTimestamp(), jCoerceAtLeast);
        }
        HashMap<String, List<DBSnoreOsaSummarize>> mapN = n(list.get(0).getSsoid(), jCoerceAtMost, jCoerceAtLeast);
        for (SnoreOsaSummarize snoreOsaSummarize2 : list) {
            if (mapN.get(snoreOsaSummarize2.getDataClient() + "_" + snoreOsaSummarize2.getDataCreatedTimestamp()) != null) {
                wm4.c("SnoreOsaSummarizeStore", "saveSportHealthData data is invalid!");
            } else {
                arrayList.add(new DBSnoreOsaSummarize(snoreOsaSummarize2.getSsoid(), snoreOsaSummarize2.getDataClient(), snoreOsaSummarize2.getDataCreatedTimestamp(), snoreOsaSummarize2.getRecordStartTimestamp(), snoreOsaSummarize2.getRecordEndTimestamp(), snoreOsaSummarize2.getResultCode(), snoreOsaSummarize2.getAi(), snoreOsaSummarize2.getRei(), snoreOsaSummarize2.getSnoreNum(), snoreOsaSummarize2.getValidSignalLen(), snoreOsaSummarize2.getSnoreFreq(), snoreOsaSummarize2.getTotalSignalLen(), snoreOsaSummarize2.getMeanRespRate(), nk8.g(snoreOsaSummarize2.getSnoreFeats()), snoreOsaSummarize2.getSilencedRatio(), snoreOsaSummarize2.getSilencedTime(), snoreOsaSummarize2.getAudioStates(), 0, 0L, 1, 0));
            }
        }
        return !this.dao.a(arrayList).isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<SnoreOsaSummarize> g(@Nullable List<DBSnoreOsaSummarize> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        List<DBSnoreOsaSummarize> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("SnoreOsaSummarizeStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Iterator it = dbList.iterator(); it.hasNext(); it = it) {
            DBSnoreOsaSummarize dBSnoreOsaSummarize = (DBSnoreOsaSummarize) it.next();
            arrayList.add(new SnoreOsaSummarize(dBSnoreOsaSummarize.getSsoid(), dBSnoreOsaSummarize.getDataClient(), dBSnoreOsaSummarize.getDataCreatedTimestamp(), dBSnoreOsaSummarize.getRecordStartTimestamp(), dBSnoreOsaSummarize.getRecordEndTimestamp(), dBSnoreOsaSummarize.getResultCode(), dBSnoreOsaSummarize.getAi(), dBSnoreOsaSummarize.getRei(), dBSnoreOsaSummarize.getSnoreNum(), dBSnoreOsaSummarize.getValidSignalLen(), dBSnoreOsaSummarize.getSnoreFreq(), dBSnoreOsaSummarize.getTotalSignalLen(), dBSnoreOsaSummarize.getMeanRespRate(), nk8.d(dBSnoreOsaSummarize.getSnoreFeats(), Float.class), dBSnoreOsaSummarize.getSilencedRatio(), dBSnoreOsaSummarize.getSilencedTime(), dBSnoreOsaSummarize.getAudioStates()));
        }
        wm4.c("SnoreOsaSummarizeStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBSnoreOsaSummarize> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        wm4.c("SnoreOsaSummarizeStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SnoreOsaSummarizeStore", sb.toString());
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        if (count > 0) {
            zoj zojVar = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return zojVar.c(ssoid, startTime, endTime, 1, sortOrder, count);
        }
        zoj zojVar2 = this.dao;
        Intrinsics.checkNotNull(ssoid);
        return zojVar2.l(ssoid, startTime, endTime, 1, sortOrder);
    }
}
