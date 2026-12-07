package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.base.text.GsonUtil;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/databaseengine/model/TrackMetadataStat;", "", "b", "(Lcom/heytap/databaseengine/model/TrackMetadataStat;)Z", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class o1l {
    public static final boolean b(TrackMetadataStat trackMetadataStat) {
        Integer fatMode;
        RunExtra runExtra = (RunExtra) GsonUtil.a(trackMetadataStat.getRunExtra(), RunExtra.class);
        return (runExtra == null || (fatMode = runExtra.getFatMode()) == null || fatMode.intValue() != 1) ? false : true;
    }
}
