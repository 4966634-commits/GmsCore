package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.weight.WeightGoal;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.weight.DBWeightGoal;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001a2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\f\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\f\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0019\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/kip;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/weight/DBWeightGoal;", "Lcom/heytap/databaseengine/model/weight/WeightGoal;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataDeleteOption;", "option", "b", "(Lcom/heytap/databaseengine/option/DataDeleteOption;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/xhp;", "kotlin.jvm.PlatformType", "n", "()Lcom/oplus/aiunit/vision/xhp;", "weightGoalDao", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class kip extends e8k<DBWeightGoal, WeightGoal> {
    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(@NotNull DataDeleteOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        String ssoid = option.getSsoid();
        String str = ssoid == null ? "" : ssoid;
        if (TextUtils.isEmpty(str)) {
            return ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE;
        }
        String weightUserTagId = option.getWeightUserTagId();
        String str2 = weightUserTagId == null ? "" : weightUserTagId;
        try {
            long startTime = option.getStartTime();
            long endTime = option.getEndTime();
            List<DBWeightGoal> listD = (startTime <= 0 || endTime <= 0) ? TextUtils.isEmpty(str2) ? n().d(str) : n().h(str, str2) : TextUtils.isEmpty(str2) ? n().f(str, startTime, endTime) : n().g(str, str2, startTime, endTime);
            if (listD.isEmpty()) {
                return 0;
            }
            n().j(listD);
            return 0;
        } catch (Exception e) {
            wm4.b("WeightGoalStore", "delete WeightGoal error: " + e.getMessage());
            return 101003;
        }
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@NotNull List<WeightGoal> list) {
        List<DBWeightGoal> listB;
        Intrinsics.checkNotNullParameter(list, "list");
        if (l80.b(list) || (listB = i25.a.b(list)) == null) {
            return 0;
        }
        try {
            wm4.c("WeightGoalStore", "saveSunshineDetailData size is: " + list.size());
            long jC = n().c(list.get(0).getSsoid());
            Iterator<DBWeightGoal> it = listB.iterator();
            while (it.hasNext()) {
                it.next().setModifiedTimestamp(jC);
            }
            return n().a(listB).isEmpty() ? 101001 : 0;
        } catch (Exception e) {
            wm4.b("WeightGoalStore", "save WeightGoal error: " + e.getMessage());
            return 101001;
        }
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<WeightGoal> g(@NotNull List<DBWeightGoal> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        List<WeightGoal> listZ = i25.a.Z(dbList);
        return listZ == null ? CollectionsKt.emptyList() : listZ;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<DBWeightGoal> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        String ssoid = option.getSsoid();
        String str = ssoid == null ? "" : ssoid;
        if (TextUtils.isEmpty(str)) {
            wm4.d("WeightGoalStore", "readActual ssoid empty");
            return CollectionsKt.emptyList();
        }
        String weightUserTagId = option.getWeightUserTagId();
        String str2 = weightUserTagId == null ? "" : weightUserTagId;
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        return (startTime <= 0 || endTime <= 0) ? TextUtils.isEmpty(str2) ? n().d(str) : n().h(str, str2) : TextUtils.isEmpty(str2) ? n().f(str, startTime, endTime) : n().g(str, str2, startTime, endTime);
    }

    public final xhp n() {
        return this.c.l1();
    }
}
