package com.garmin.fit.plugins;

import com.garmin.fit.FitRuntimeException;
import com.oplus.aiunit.vision.d55;
import com.oplus.aiunit.vision.rh9;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class HrToRecordMesgBroadcastPlugin {

    public class HeartRateList extends ArrayList<Object> {
        private final long GAP_INCREMENT_MILLISECONDS = 250;
        private final float GAP_INCREMENT_SECONDS = 0.25f;
        private final long GAP_MAX_MILLISECONDS = 5000;
        private final long GAP_MAX_STEPS = 20;
        private Float anchorEventTimestamp = Float.valueOf(0.0f);
        private d55 anchorTimestamp = null;
        final /* synthetic */ HrToRecordMesgBroadcastPlugin this$0;

        public HeartRateList(HrToRecordMesgBroadcastPlugin hrToRecordMesgBroadcastPlugin) {
        }

        public void addHrMesssage(rh9 rh9Var) {
            throw new FitRuntimeException("FIT HrToRecordMesgBroadcastPlugin Error: HR mesg must not be null");
        }
    }
}
