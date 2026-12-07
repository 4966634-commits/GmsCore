package com.heytap.device.data.sporthealth;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.gymstrengthtraining.StrengthTrainingAction;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.oplus.aiunit.vision.ActionPrRecord;
import com.oplus.aiunit.vision.ActionPrSnapshotBundle;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/device/data/sporthealth/ActionPrSnapshotRepository;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/wr;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActionPrSnapshotRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionPrSnapshotRepository.kt\ncom/heytap/device/data/sporthealth/ActionPrSnapshotRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,126:1\n808#2,11:127\n1869#2:138\n1870#2:146\n1563#2:147\n1634#2,3:148\n382#3,7:139\n*S KotlinDebug\n*F\n+ 1 ActionPrSnapshotRepository.kt\ncom/heytap/device/data/sporthealth/ActionPrSnapshotRepository\n*L\n51#1:127,11\n54#1:138\n54#1:146\n60#1:147\n60#1:148,3\n57#1:139,7\n*E\n"})
/* loaded from: classes8.dex */
public final class ActionPrSnapshotRepository {

    @NotNull
    public static final ActionPrSnapshotRepository a = new ActionPrSnapshotRepository();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/heytap/device/data/sporthealth/ActionPrSnapshotRepository$a;", "", "<init>", "()V", "Lcom/heytap/databaseengine/model/gymstrengthtraining/StrengthTrainingAction;", Constants.EXTRA_INTENT_ACTION, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengine/model/gymstrengthtraining/StrengthTrainingAction;)V", "", "actionId", "Lcom/oplus/aiunit/vision/tr;", "b", "(I)Lcom/oplus/aiunit/vision/tr;", "c", "(Lcom/heytap/databaseengine/model/gymstrengthtraining/StrengthTrainingAction;)I", "I", "bestReps", "bestWeightKgX100", "bestDurationSec", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public int bestReps;

        /* renamed from: b, reason: from kotlin metadata */
        public int bestWeightKgX100;

        /* renamed from: c, reason: from kotlin metadata */
        public int bestDurationSec;

        public final void a(@NotNull StrengthTrainingAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (action.getValue() > this.bestReps) {
                this.bestReps = action.getValue();
            }
            int iC = c(action);
            if (iC > this.bestWeightKgX100) {
                this.bestWeightKgX100 = iC;
            }
            if (action.getDuration() > this.bestDurationSec) {
                this.bestDurationSec = action.getDuration();
            }
        }

        @NotNull
        public final ActionPrRecord b(int actionId) {
            return new ActionPrRecord(actionId, true, this.bestReps, this.bestWeightKgX100, this.bestDurationSec);
        }

        public final int c(StrengthTrainingAction action) {
            double weightValue;
            int weightType = action.getWeightType();
            if (weightType == 3) {
                weightValue = action.getWeightValue();
            } else {
                if (weightType != 4) {
                    return 0;
                }
                weightValue = action.getWeightValue() * 0.45359237d;
            }
            return (int) weightValue;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull Continuation<? super ActionPrSnapshotBundle> continuation) {
        ActionPrSnapshotRepository$loadSnapshot$1 actionPrSnapshotRepository$loadSnapshot$1;
        ActionPrRecord actionPrRecord;
        if (continuation instanceof ActionPrSnapshotRepository$loadSnapshot$1) {
            actionPrSnapshotRepository$loadSnapshot$1 = (ActionPrSnapshotRepository$loadSnapshot$1) continuation;
            int i = actionPrSnapshotRepository$loadSnapshot$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                actionPrSnapshotRepository$loadSnapshot$1.label = i - Integer.MIN_VALUE;
            } else {
                actionPrSnapshotRepository$loadSnapshot$1 = new ActionPrSnapshotRepository$loadSnapshot$1(this, continuation);
            }
        }
        Object objC = actionPrSnapshotRepository$loadSnapshot$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = actionPrSnapshotRepository$loadSnapshot$1.label;
        long j = 0;
        List<StrengthTrainingAction> listEmptyList = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            String ssoid = bm.a().getSsoid();
            if (ssoid == null || ssoid.length() == 0) {
                f2b.o("ActionPrSnapshotRepo", "loadSnapshot: ssoid is null");
                return null;
            }
            DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
            dataReadOptionV2.setSsoid(ssoid);
            dataReadOptionV2.setDataTable(1086);
            dataReadOptionV2.setStartTime(0L);
            dataReadOptionV2.setEndTime(System.currentTimeMillis());
            dataReadOptionV2.setReadCondition(MapsKt.hashMapOf(TuplesKt.to("strength_action_query_mode", "pr_snapshot_candidates")));
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            actionPrSnapshotRepository$loadSnapshot$1.L$0 = SpillingKt.nullOutSpilledVariable(ssoid);
            actionPrSnapshotRepository$loadSnapshot$1.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
            actionPrSnapshotRepository$loadSnapshot$1.label = 1;
            objC = qeh.c(sportHealthData, actionPrSnapshotRepository$loadSnapshot$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        if (commonBackBean.getErrorCode() != 0) {
            f2b.g("ActionPrSnapshotRepo", "loadSnapshot error: " + commonBackBean.getErrorCode());
            return null;
        }
        Object obj = commonBackBean.getObj();
        List list = obj instanceof List ? (List) obj : null;
        if (list != null) {
            listEmptyList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof StrengthTrainingAction) {
                    listEmptyList.add(obj2);
                }
            }
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (StrengthTrainingAction strengthTrainingAction : listEmptyList) {
            int actionId = strengthTrainingAction.getActionId();
            if (2 <= actionId && actionId < 67) {
                long jMax = Math.max(j, strengthTrainingAction.getWorkoutStartTime());
                Integer numBoxInt = Boxing.boxInt(strengthTrainingAction.getActionId());
                Object aVar = linkedHashMap.get(numBoxInt);
                if (aVar == null) {
                    aVar = new a();
                    linkedHashMap.put(numBoxInt, aVar);
                }
                ((a) aVar).a(strengthTrainingAction);
                j = jMax;
            }
        }
        IntRange intRange = new IntRange(2, 66);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            a aVar2 = (a) linkedHashMap.get(Boxing.boxInt(iNextInt));
            if (aVar2 == null || (actionPrRecord = aVar2.b(iNextInt)) == null) {
                actionPrRecord = new ActionPrRecord(iNextInt, false, 0, 0, 0, 30, null);
            }
            arrayList.add(actionPrRecord);
        }
        return new ActionPrSnapshotBundle(j, arrayList);
    }
}
