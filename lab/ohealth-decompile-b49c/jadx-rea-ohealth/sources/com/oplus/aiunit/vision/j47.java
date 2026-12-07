package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.exerciseload.ExerciseIntensity;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 !2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/j47;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseIntensity;", "Lcom/heytap/databaseengine/model/exerciseload/ExerciseIntensity;", "<init>", "()V", "", "userId", "dataClient", "", "dataCreatedTimestamp", "", "n", "(Ljava/lang/String;Ljava/lang/String;J)Z", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/heytap/databaseengine/option/DataDeleteOption;", "b", "(Lcom/heytap/databaseengine/option/DataDeleteOption;)I", "Lcom/oplus/aiunit/vision/p37;", "d", "Lcom/oplus/aiunit/vision/p37;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseIntensityStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseIntensityStore.kt\ncom/heytap/databaseengineservice/store/business/exerciseload/ExerciseIntensityStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,142:1\n1869#2,2:143\n*S KotlinDebug\n*F\n+ 1 ExerciseIntensityStore.kt\ncom/heytap/databaseengineservice/store/business/exerciseload/ExerciseIntensityStore\n*L\n97#1:143,2\n*E\n"})
/* loaded from: classes8.dex */
public final class j47 extends e8k<DBExerciseIntensity, ExerciseIntensity> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final p37 dao;

    public j47() {
        p37 p37VarH = this.c.H();
        Intrinsics.checkNotNullExpressionValue(p37VarH, "exerciseIntensityDao(...)");
        this.dao = p37VarH;
    }

    private final boolean n(String userId, String dataClient, long dataCreatedTimestamp) {
        DBExerciseIntensity dBExerciseIntensityL = this.dao.l(userId, dataCreatedTimestamp, dataClient, 1);
        if (dBExerciseIntensityL != null) {
            wm4.c("ExerciseIntensityStore", "delete data startTime:" + dBExerciseIntensityL.getStartTimestamp());
            dBExerciseIntensityL.setDisplay(2);
            dBExerciseIntensityL.setSyncStatus(0);
            dBExerciseIntensityL.setValue(Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE));
            uck.b(1079).a(CollectionsKt.mutableListOf(dBExerciseIntensityL), true);
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(@NotNull DataDeleteOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        wm4.c("ExerciseIntensityStore", "delete startTime:" + option.getStartTime());
        String ssoid = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        String deviceUniqueId = option.getDeviceUniqueId();
        Intrinsics.checkNotNullExpressionValue(deviceUniqueId, "getDeviceUniqueId(...)");
        return n(ssoid, deviceUniqueId, option.getStartTime()) ? 0 : 101003;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<ExerciseIntensity> list) {
        List<ExerciseIntensity> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("ExerciseIntensityStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("ExerciseIntensityStore", "saveSportHealthData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        long jC = this.dao.c(list.get(0).getSsoid());
        for (ExerciseIntensity exerciseIntensity : list) {
            arrayList.add(new DBExerciseIntensity(exerciseIntensity.getSsoid(), exerciseIntensity.getDataClient(), exerciseIntensity.getClientModel(), exerciseIntensity.getStartTimestamp(), exerciseIntensity.getSportMode(), exerciseIntensity.getDuration(), exerciseIntensity.getValue(), exerciseIntensity.getRawExerciseIntensity(), exerciseIntensity.getAlgoExerciseLoad(), exerciseIntensity.getAlgoResult(), exerciseIntensity.getFlashId(), exerciseIntensity.getModifySource(), exerciseIntensity.getUpdateTimestamp(), exerciseIntensity.getSyncToDevice(), exerciseIntensity.getDisplay(), exerciseIntensity.getSyncStatus(), jC));
        }
        uck.b(1079).a(new ArrayList(arrayList), false);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<ExerciseIntensity> g(@NotNull List<DBExerciseIntensity> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        ArrayList arrayList = new ArrayList();
        for (DBExerciseIntensity dBExerciseIntensity : dbList) {
            arrayList.add(new ExerciseIntensity(dBExerciseIntensity.getSsoid(), dBExerciseIntensity.getDataClient(), dBExerciseIntensity.getClientModel(), dBExerciseIntensity.getStartTimestamp(), dBExerciseIntensity.getSportMode(), dBExerciseIntensity.getDuration(), dBExerciseIntensity.getValue(), dBExerciseIntensity.getRawExerciseIntensity(), dBExerciseIntensity.getAlgoExerciseLoad(), dBExerciseIntensity.getAlgoResult(), dBExerciseIntensity.getFlashId(), dBExerciseIntensity.getModifySource(), dBExerciseIntensity.getUpdateTimestamp(), dBExerciseIntensity.getSyncToDevice(), dBExerciseIntensity.getDisplay(), dBExerciseIntensity.getSyncStatus()));
        }
        wm4.c("ExerciseIntensityStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<DBExerciseIntensity> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        String deviceUniqueId = option.getDeviceUniqueId();
        wm4.c("ExerciseIntensityStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime + ", who is " + ssoid);
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        if (count > 0) {
            p37 p37Var = this.dao;
            Intrinsics.checkNotNull(ssoid);
            Intrinsics.checkNotNull(deviceUniqueId);
            return p37Var.f(ssoid, startTime, endTime, sortOrder, count, deviceUniqueId);
        }
        p37 p37Var2 = this.dao;
        Intrinsics.checkNotNull(ssoid);
        Intrinsics.checkNotNull(deviceUniqueId);
        return p37Var2.h(ssoid, startTime, endTime, sortOrder, deviceUniqueId);
    }
}
