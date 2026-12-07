package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.newsleep.HeartRateWarningBehavior;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ+\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/la9;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/newsleep/DBHeartRateWarningBehavior;", "Lcom/heytap/databaseengine/model/newsleep/HeartRateWarningBehavior;", "<init>", "()V", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/ga9;", "d", "Lcom/oplus/aiunit/vision/ga9;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartRateWarningBehaviorStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartRateWarningBehaviorStore.kt\ncom/heytap/databaseengineservice/store/business/newsleep/HeartRateWarningBehaviorStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n1869#2,2:74\n*S KotlinDebug\n*F\n+ 1 HeartRateWarningBehaviorStore.kt\ncom/heytap/databaseengineservice/store/business/newsleep/HeartRateWarningBehaviorStore\n*L\n60#1:74,2\n*E\n"})
/* loaded from: classes8.dex */
public final class la9 extends e8k<HeartRateWarningBehavior, com.heytap.databaseengine.model.newsleep.HeartRateWarningBehavior> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ga9 dao;

    public la9() {
        ga9 ga9VarA0 = this.c.a0();
        Intrinsics.checkNotNullExpressionValue(ga9VarA0, "heartRateWarningBehaviorDao(...)");
        this.dao = ga9VarA0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<com.heytap.databaseengine.model.newsleep.HeartRateWarningBehavior> g(@NotNull List<HeartRateWarningBehavior> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        ArrayList arrayList = new ArrayList();
        for (HeartRateWarningBehavior heartRateWarningBehavior : dbList) {
            arrayList.add(new com.heytap.databaseengine.model.newsleep.HeartRateWarningBehavior(heartRateWarningBehavior.getSsoid(), heartRateWarningBehavior.getDataClient(), heartRateWarningBehavior.getDate(), heartRateWarningBehavior.getBehavior()));
        }
        wm4.c("HeartRateWarningBehaviorStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<HeartRateWarningBehavior> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        wm4.c("HeartRateWarningBehaviorStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("HeartRateWarningBehaviorStore", sb.toString());
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        if (count > 0) {
            ga9 ga9Var = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return ga9Var.g(ssoid, i, i2, sortOrder, count);
        }
        ga9 ga9Var2 = this.dao;
        Intrinsics.checkNotNull(ssoid);
        return ga9Var2.e(ssoid, i, i2, sortOrder);
    }
}
