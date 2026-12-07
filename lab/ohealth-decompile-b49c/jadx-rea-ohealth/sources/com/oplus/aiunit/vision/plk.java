package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.gymstrengthtraining.StrengthTrainingAction;
import com.heytap.health.device.sportrecord.bean.SportRecordV2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public class plk {
    public static List<StrengthTrainingAction> a(SportRecordV2 sportRecordV2, String str, long j, int i, String str2) {
        if (sportRecordV2 == null || sportRecordV2.getStrengthCourseData() == null) {
            return Collections.EMPTY_LIST;
        }
        SportRecordV2.StrengthCourseData strengthCourseData = sportRecordV2.getStrengthCourseData();
        int[] exerciseType = strengthCourseData.getExerciseType();
        if (!c(exerciseType)) {
            return Collections.EMPTY_LIST;
        }
        int length = exerciseType.length;
        strengthCourseData.getSeqId();
        int[] countType = strengthCourseData.getCountType();
        int[] countValue = strengthCourseData.getCountValue();
        int[] weightType = strengthCourseData.getWeightType();
        int[] weight = strengthCourseData.getWeight();
        int[] duration = strengthCourseData.getDuration();
        int[] restDuration = strengthCourseData.getRestDuration();
        int[] groupId = strengthCourseData.getGroupId();
        int[] innerSerial = strengthCourseData.getInnerSerial();
        ArrayList arrayList = new ArrayList(length);
        int i2 = 0;
        while (i2 < length) {
            StrengthTrainingAction strengthTrainingAction = new StrengthTrainingAction();
            strengthTrainingAction.setSsoid(str);
            strengthTrainingAction.setDataClient(str2);
            int i3 = i2;
            strengthTrainingAction.setWorkoutStartTime(j);
            int[] iArr = exerciseType;
            strengthTrainingAction.setWorkoutType(i);
            strengthTrainingAction.setActionIndex(b(groupId, i3, 1));
            strengthTrainingAction.setActionId(iArr[i3]);
            strengthTrainingAction.setSetIndex(b(innerSerial, i3, 1));
            strengthTrainingAction.setValueUnitType(b(countType, i3, 0));
            strengthTrainingAction.setValue(b(countValue, i3, 0));
            strengthTrainingAction.setWeightType(b(weightType, i3, 0));
            strengthTrainingAction.setWeightValue(b(weight, i3, 0));
            strengthTrainingAction.setDuration(b(duration, i3, 0));
            strengthTrainingAction.setRestDuration(b(restDuration, i3, 0));
            strengthTrainingAction.setDisplay(1);
            arrayList.add(strengthTrainingAction);
            i2 = i3 + 1;
            countType = countType;
            countValue = countValue;
            exerciseType = iArr;
            length = length;
        }
        return arrayList;
    }

    public static int b(int[] iArr, int i, int i2) {
        return (iArr == null || i < 0 || i >= iArr.length) ? i2 : iArr[i];
    }

    public static boolean c(int[] iArr) {
        return iArr != null && iArr.length > 0;
    }
}
