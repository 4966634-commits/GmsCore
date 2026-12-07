package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.ThirdSportImportRecord;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.thirdsportimport.DBThirdSportImportRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0016\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/nan;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/thirdsportimport/DBThirdSportImportRecord;", "Lcom/heytap/databaseengine/model/ThirdSportImportRecord;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/gan;", "kotlin.jvm.PlatformType", "n", "()Lcom/oplus/aiunit/vision/gan;", "thirdSportImportRecordDao", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class nan extends e8k<DBThirdSportImportRecord, ThirdSportImportRecord> {
    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<ThirdSportImportRecord> list) {
        List<DBThirdSportImportRecord> listA;
        List<ThirdSportImportRecord> list2 = list;
        if (list2 == null || list2.isEmpty() || (listA = i25.a.a(list)) == null) {
            return 0;
        }
        wm4.c("ThirdSportImportRecordStore", "save data size:" + listA.size());
        try {
            return n().a(listA).isEmpty() ? 101001 : 0;
        } catch (Exception e) {
            wm4.b("ThirdSportImportRecordStore", "save ThirdSportImportRecord error: " + e.getMessage());
            return 101001;
        }
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<ThirdSportImportRecord> g(@NotNull List<DBThirdSportImportRecord> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        List<ThirdSportImportRecord> listT = i25.a.T(dbList);
        return listT == null ? CollectionsKt.emptyList() : listT;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<DBThirdSportImportRecord> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        String ssoid = option.getSsoid();
        if (ssoid == null) {
            ssoid = "";
        }
        String str = ssoid;
        if (TextUtils.isEmpty(str)) {
            return CollectionsKt.emptyList();
        }
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        return (startTime <= 0 || endTime <= 0) ? n().d(str) : n().f(str, startTime, endTime);
    }

    public final gan n() {
        return this.c.Z0();
    }
}
