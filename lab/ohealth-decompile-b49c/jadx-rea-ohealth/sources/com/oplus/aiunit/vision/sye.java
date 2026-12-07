package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class sye {
    public static final List<String> a;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.add("v2/c2s/medal/updateUserMedal");
        arrayList.add("v1/c2s/sport/steps/syncStepsDetail");
        arrayList.add("v1/c2s/sport/steps/queryStepsDetailVersion");
        arrayList.add("v1/c2s/sport/steps/queryStepsDetailData");
        arrayList.add("v2/c2s/sport/steps/pullStepsDetailData");
        arrayList.add("v1/c2s/sport/steps/syncStepsStat");
        arrayList.add("v1/c2s/sport/steps/queryStepsStatVersion");
        arrayList.add("v2/c2s/sport/steps/queryStepsStatData");
        arrayList.add("v1/c2s/sport/data/syncSportRecord");
        arrayList.add("v1/c2s/sport/data/querySportRecordVersion");
        arrayList.add("v2/c2s/sport/data/querySportRecordData");
        arrayList.add("v1/c2s/sport/data/syncSportStat");
        arrayList.add("v1/c2s/sport/data/querySportStatVersion");
        arrayList.add("v2/c2s/sport/data/querySportStatData");
        arrayList.add("v1/c2s/sport/data/deleteSportRecord");
        arrayList.add("v2/c2s/sport/goal/queryUserGoal");
        arrayList.add("v1/c2s/sport/goal/reportGoal");
    }

    public static List<String> a() {
        return new ArrayList(a);
    }
}
