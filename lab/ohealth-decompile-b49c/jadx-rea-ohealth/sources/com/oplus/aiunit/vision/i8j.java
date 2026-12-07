package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.sleepdaystat.SleepPiece;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00162\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/i8j;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/sleepdaystat/DBSleepPiece;", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepPiece;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/d8j;", "d", "Lcom/oplus/aiunit/vision/d8j;", "sleepPieceDao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class i8j extends e8k<SleepPiece, com.heytap.databaseengine.model.sleepdaystat.SleepPiece> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final d8j sleepPieceDao;

    public i8j() {
        d8j d8jVarD0 = this.c.D0();
        Intrinsics.checkNotNullExpressionValue(d8jVarD0, "sleepPieceDao(...)");
        this.sleepPieceDao = d8jVarD0;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@NotNull List<com.heytap.databaseengine.model.sleepdaystat.SleepPiece> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            wm4.d("SleepPieceStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("SleepPieceStore", "saveSportHealthData size is " + list.size());
        ArrayList arrayList = new ArrayList();
        for (com.heytap.databaseengine.model.sleepdaystat.SleepPiece sleepPiece : list) {
            String ssoid = sleepPiece.getSsoid();
            String str = "";
            if (ssoid == null) {
                ssoid = "";
            }
            String deviceUniqueId = sleepPiece.getDeviceUniqueId();
            if (deviceUniqueId != null) {
                str = deviceUniqueId;
            }
            arrayList.add(new SleepPiece(ssoid, str, sleepPiece.getStartTimestamp(), sleepPiece.getEndTimestamp(), sleepPiece.getSleepType(), sleepPiece.getStageSleepEnd()));
        }
        return !this.sleepPieceDao.a(arrayList).isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<com.heytap.databaseengine.model.sleepdaystat.SleepPiece> g(@NotNull List<SleepPiece> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        if (dbList.isEmpty()) {
            wm4.d("SleepPieceStore", "convertList dbList is null or empty!");
            return null;
        }
        wm4.b("SleepPieceStore", "convertList: " + dbList.size());
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (SleepPiece sleepPiece : dbList) {
            if (sleepPiece != null) {
                copyOnWriteArrayList.add(new com.heytap.databaseengine.model.sleepdaystat.SleepPiece(sleepPiece.getSsoid(), sleepPiece.getDeviceUniqueId(), sleepPiece.getStartTimestamp(), sleepPiece.getEndTimestamp(), sleepPiece.getSleepType(), sleepPiece.getStageSleepEnd()));
            }
        }
        return copyOnWriteArrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<SleepPiece> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        wm4.c("SleepPieceStore", "readSportHealthData: type is " + option.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SleepPieceStore", sb.toString());
        d8j d8jVar = this.sleepPieceDao;
        Intrinsics.checkNotNull(ssoid);
        return d8jVar.k(ssoid, startTime, endTime);
    }
}
