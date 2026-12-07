package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.gymstrengthtraining.StrengthTrainingAction;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.gymstrengthtraining.DBStrengthTrainingAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/shl;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/gymstrengthtraining/DBStrengthTrainingAction;", "Lcom/heytap/databaseengine/model/gymstrengthtraining/StrengthTrainingAction;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/chl;", "d", "Lcom/oplus/aiunit/vision/chl;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStrengthTrainingActionStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StrengthTrainingActionStore.kt\ncom/heytap/databaseengineservice/store/business/gymstrengthtraining/StrengthTrainingActionStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,162:1\n1869#2,2:163\n1761#2,3:165\n1563#2:168\n1634#2,3:169\n1869#2,2:172\n*S KotlinDebug\n*F\n+ 1 StrengthTrainingActionStore.kt\ncom/heytap/databaseengineservice/store/business/gymstrengthtraining/StrengthTrainingActionStore\n*L\n33#1:163,2\n61#1:165,3\n84#1:168\n84#1:169,3\n138#1:172,2\n*E\n"})
/* loaded from: classes8.dex */
public final class shl extends e8k<DBStrengthTrainingAction, StrengthTrainingAction> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final chl dao;

    public shl() {
        chl chlVarT0 = this.c.T0();
        Intrinsics.checkNotNullExpressionValue(chlVarT0, "strengthTrainingActionDao(...)");
        this.dao = chlVarT0;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<StrengthTrainingAction> list) {
        List<StrengthTrainingAction> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("StrengthTrainingActionStore", "save data list is null or empty!");
            return 0;
        }
        long jC = this.dao.c(list.get(0).getSsoid());
        ArrayList arrayList = new ArrayList();
        for (StrengthTrainingAction strengthTrainingAction : list) {
            arrayList.add(new DBStrengthTrainingAction(strengthTrainingAction.getSsoid(), strengthTrainingAction.getDataClient(), strengthTrainingAction.getWorkoutStartTime(), strengthTrainingAction.getWorkoutType(), strengthTrainingAction.getActionIndex(), strengthTrainingAction.getActionId(), strengthTrainingAction.getSetIndex(), strengthTrainingAction.getValueUnitType(), strengthTrainingAction.getValue(), strengthTrainingAction.getWeightType(), strengthTrainingAction.getWeightValue(), strengthTrainingAction.getDuration(), strengthTrainingAction.getRestDuration(), strengthTrainingAction.getDisplay(), 0, 0, jC));
        }
        j02.a.o(this.dao, arrayList);
        if (this.dao.a(arrayList).isEmpty()) {
            return 101001;
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((DBStrengthTrainingAction) it.next()).getBreakthroughType() != 0) {
                    z12.e(this.a, 29);
                    break;
                }
            }
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<StrengthTrainingAction> g(@Nullable List<DBStrengthTrainingAction> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        List<DBStrengthTrainingAction> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("StrengthTrainingActionStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBStrengthTrainingAction dBStrengthTrainingAction : dbList) {
            arrayList.add(new StrengthTrainingAction(dBStrengthTrainingAction.getSsoid(), dBStrengthTrainingAction.getDataClient(), dBStrengthTrainingAction.getWorkoutStartTime(), dBStrengthTrainingAction.getWorkoutType(), dBStrengthTrainingAction.getActionIndex(), dBStrengthTrainingAction.getActionId(), dBStrengthTrainingAction.getSetIndex(), dBStrengthTrainingAction.getValueUnitType(), dBStrengthTrainingAction.getValue(), dBStrengthTrainingAction.getWeightType(), dBStrengthTrainingAction.getWeightValue(), dBStrengthTrainingAction.getDuration(), dBStrengthTrainingAction.getRestDuration(), dBStrengthTrainingAction.getDisplay(), dBStrengthTrainingAction.getBreakthroughType()));
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBStrengthTrainingAction> k(@NotNull DataReadOption option) {
        Integer intOrNull;
        Map<String, String> readCondition;
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        String str = null;
        DataReadOptionV2 dataReadOptionV2 = option instanceof DataReadOptionV2 ? (DataReadOptionV2) option : null;
        if (dataReadOptionV2 != null && (readCondition = dataReadOptionV2.getReadCondition()) != null) {
            str = readCondition.get("strength_action_query_mode");
        }
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1389637067) {
                if (iHashCode != -164911706) {
                    if (iHashCode == 2043518702 && str.equals("pr_snapshot_candidates")) {
                        chl chlVar = this.dao;
                        Intrinsics.checkNotNull(ssoid);
                        return chlVar.n(ssoid, startTime, endTime, 1, 2);
                    }
                } else if (str.equals("single_workout")) {
                    String str2 = dataReadOptionV2.getReadCondition().get(DBStrengthTrainingAction.WORKOUT_TYPE);
                    if (str2 != null && (intOrNull = StringsKt.toIntOrNull(str2)) != null) {
                        int iIntValue = intOrNull.intValue();
                        chl chlVar2 = this.dao;
                        Intrinsics.checkNotNull(ssoid);
                        return chlVar2.l(ssoid, startTime, endTime, iIntValue);
                    }
                    return CollectionsKt.emptyList();
                }
            } else if (str.equals("completed_set_counts")) {
                chl chlVar3 = this.dao;
                Intrinsics.checkNotNull(ssoid);
                List<CompletedActionSetCountRow> listM = chlVar3.m(ssoid, startTime, endTime, 1, 2);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM, 10));
                for (CompletedActionSetCountRow completedActionSetCountRow : listM) {
                    arrayList.add(new DBStrengthTrainingAction(ssoid, "", 0L, 0, 0, completedActionSetCountRow.getActionId(), 0, 0, completedActionSetCountRow.getSetCount(), 0, AudioStats.AUDIO_AMPLITUDE_NONE, 0, 0, 1, 0, 0, 0L));
                }
                return arrayList;
            }
        }
        if (count > 0) {
            chl chlVar4 = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return chlVar4.i(ssoid, startTime, endTime, sortOrder, count);
        }
        chl chlVar5 = this.dao;
        Intrinsics.checkNotNull(ssoid);
        return chlVar5.f(ssoid, startTime, endTime, sortOrder);
    }
}
