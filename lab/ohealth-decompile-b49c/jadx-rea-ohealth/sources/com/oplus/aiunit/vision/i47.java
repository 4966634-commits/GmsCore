package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.exerciseload.ModifySource;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/i47;", "Lcom/oplus/aiunit/vision/tck;", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "dbList", "", "needUpdate", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Z)V", "Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseIntensity;", "dbExerciseIntensity", "update", "b", "(Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseIntensity;Z)V", "Lcom/oplus/aiunit/vision/p37;", "c", "Lcom/oplus/aiunit/vision/p37;", "dao", "", "d", "Ljava/util/List;", "changedExerciseList", "e", "Z", "sendBroadcast", "f", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class i47 extends tck {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public p37 dao;

    /* renamed from: d, reason: from kotlin metadata */
    public List<DBExerciseIntensity> changedExerciseList;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean sendBroadcast;

    public i47() {
        p37 p37VarH = this.b.H();
        Intrinsics.checkNotNullExpressionValue(p37VarH, "exerciseIntensityDao(...)");
        this.dao = p37VarH;
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(@NotNull List<? extends SportHealthData> dbList, boolean needUpdate) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        this.sendBroadcast = false;
        this.changedExerciseList = new ArrayList();
        for (SportHealthData sportHealthData : dbList) {
            Intrinsics.checkNotNull(sportHealthData, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity");
            b((DBExerciseIntensity) sportHealthData, needUpdate);
        }
        List<DBExerciseIntensity> list = this.changedExerciseList;
        List<DBExerciseIntensity> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("changedExerciseList");
            list = null;
        }
        if (!list.isEmpty()) {
            p37 p37Var = this.dao;
            List<DBExerciseIntensity> list3 = this.changedExerciseList;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("changedExerciseList");
                list3 = null;
            }
            p37Var.a(list3);
            vw9 vw9VarB = uck.b(1078);
            List<DBExerciseIntensity> list4 = this.changedExerciseList;
            if (list4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("changedExerciseList");
            } else {
                list2 = list4;
            }
            vw9VarB.a(new ArrayList(list2), true);
        }
        if (this.sendBroadcast) {
            wm4.c("ExerciseIntensityStatProcess", "send exercise intensity broadcast");
            z12.e(this.a, 26);
        }
    }

    public final synchronized void b(DBExerciseIntensity dbExerciseIntensity, boolean update) {
        try {
            String ssoid = dbExerciseIntensity.getSsoid();
            wm4.c("ExerciseIntensityStatProcess", "insertOrUpdate() data: " + dbExerciseIntensity);
            DBExerciseIntensity dBExerciseIntensityI = this.dao.i(ssoid, dbExerciseIntensity.getStartTimestamp(), dbExerciseIntensity.getDataClient());
            if (update || dBExerciseIntensityI == null || (!dBExerciseIntensityI.sameValue(dbExerciseIntensity) && dBExerciseIntensityI.getUpdateTimestamp() < dbExerciseIntensity.getUpdateTimestamp())) {
                if (dbExerciseIntensity.getSyncStatus() == 0) {
                    Integer modifySource = dbExerciseIntensity.getModifySource();
                    int value = ModifySource.SOURCE_APP.getValue();
                    if (modifySource == null || modifySource.intValue() != value) {
                        this.sendBroadcast = true;
                    }
                }
                List<DBExerciseIntensity> list = this.changedExerciseList;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("changedExerciseList");
                    list = null;
                }
                list.add(dbExerciseIntensity);
                return;
            }
            wm4.c("ExerciseIntensityStatProcess", "same value or insert data is oldest, don't need save");
        } catch (Throwable th) {
            throw th;
        }
    }
}
