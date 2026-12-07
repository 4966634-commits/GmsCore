package com.oplus.aiunit.vision;

import android.os.Binder;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.gymstrengthtraining.GymStrengthTrainingExtra;
import com.heytap.databaseengine.model.gymstrengthtraining.TrainingActionBean;
import com.heytap.databaseengine.model.gymstrengthtraining.TrainingActionData;
import com.heytap.databaseengine.model.gymstrengthtraining.TrainingActionGroup;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class yk8 {
    public final void a(TrainingActionBean trainingActionBean, SportMetaData sportMetaData) {
        for (TrainingActionData trainingActionData : sportMetaData.getGymStrengthTrainingExtra().getTrainingActionDataList()) {
            if (trainingActionData.getTrainingActionName().equals(trainingActionBean.getTrainingActionName())) {
                b(trainingActionData, trainingActionBean);
                return;
            }
        }
        sportMetaData.getGymStrengthTrainingExtra().getTrainingActionDataList().add(i(trainingActionBean));
    }

    public final void b(TrainingActionData trainingActionData, TrainingActionBean trainingActionBean) {
        List<TrainingActionGroup> actionGroupList = trainingActionData.getActionGroupList();
        if (trainingActionBean.getActionRound().startsWith("d")) {
            trainingActionData.getActionGroupList().get(actionGroupList.size() - 1).getActionBeanList().add(trainingActionBean);
            return;
        }
        TrainingActionGroup trainingActionGroup = new TrainingActionGroup();
        trainingActionGroup.setTrainingActionName(trainingActionBean.getTrainingActionName());
        trainingActionGroup.setActionBeanList(Collections.singletonList(trainingActionBean));
        trainingActionData.getActionGroupList().add(trainingActionGroup);
    }

    public final boolean c(GymStrengthTrainingExtra gymStrengthTrainingExtra) {
        for (TrainingActionData trainingActionData : gymStrengthTrainingExtra.getTrainingActionDataList()) {
            if (trainingActionData.getActionGroupList().size() >= 100 || e(trainingActionData)) {
                return true;
            }
        }
        return false;
    }

    public final boolean d(int i, SportMetaData sportMetaData) {
        if (290 != i) {
            return false;
        }
        GymStrengthTrainingExtra gymStrengthTrainingExtra = sportMetaData.getGymStrengthTrainingExtra();
        if (gymStrengthTrainingExtra == null || gymStrengthTrainingExtra.getTrainingCapacity() < 0 || gymStrengthTrainingExtra.getTrainingActionDataList().size() >= 100) {
            return true;
        }
        return c(gymStrengthTrainingExtra);
    }

    public final boolean e(TrainingActionData trainingActionData) {
        Iterator<TrainingActionGroup> it = trainingActionData.getActionGroupList().iterator();
        while (it.hasNext()) {
            if (it.next().getActionBeanList().size() >= 100) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<OneTimeSport> f(DataSet dataSet) {
        char c;
        try {
            long startTimeStamp = dataSet.getDataPoints().get(0).getStartTimeStamp();
            did didVarD = did.d();
            qm qmVar = qm.a;
            OneTimeSport oneTimeSportC = didVarD.c(qmVar.b(), startTimeStamp);
            HashMap map = new HashMap();
            StringBuilder sb = new StringBuilder("2,time,heartRate");
            if (oneTimeSportC == null) {
                oneTimeSportC = new OneTimeSport();
                oneTimeSportC.setSsoid(qmVar.b());
                oneTimeSportC.setDeviceType("Phone");
                oneTimeSportC.setSource(z3e.INSTANCE.a(q42.common.c(), Binder.getCallingUid()));
                oneTimeSportC.setDisplay(1);
                oneTimeSportC.setSyncStatus(0);
                oneTimeSportC.setVersion(100);
            } else {
                String data = oneTimeSportC.getData();
                if (!TextUtils.isEmpty(data)) {
                    map = nk8.f(data, String.class, String.class);
                    JSONObject jSONObject = new JSONObject(data);
                    if (jSONObject.has(RecordCombinedLineChart.KEY_HEART_RATE)) {
                        sb = new StringBuilder(jSONObject.getString(RecordCombinedLineChart.KEY_HEART_RATE));
                    }
                }
            }
            boolean z = false;
            for (DataPoint dataPoint : dataSet.getDataPoints()) {
                wm4.c("GymStrengthTrainingSaveImpl", "dataType:" + dataPoint.getDataType().getName());
                String name = dataPoint.getDataType().getName();
                int iHashCode = name.hashCode();
                if (iHashCode != -1810812132) {
                    if (iHashCode != 133400753) {
                        c = (iHashCode == 1979931843 && name.equals(DataType.NAME_DATA_TYPE_TRAINING_ACTION)) ? (char) 1 : (char) 65535;
                    } else if (name.equals(DataType.NAME_DATA_TYPE_HEART_RATE)) {
                        c = 2;
                    }
                } else if (name.equals(DataType.NAME_DATA_TYPE_GYM_STRENGTH_TRAINING)) {
                    c = 0;
                }
                if (c == 0) {
                    k(oneTimeSportC, dataPoint);
                } else if (c == 1) {
                    j(oneTimeSportC, dataPoint);
                } else if (c == 2) {
                    l(sb, dataPoint);
                    z = true;
                }
            }
            if (z) {
                map.put(RecordCombinedLineChart.KEY_HEART_RATE, sb.toString());
            }
            if (!map.isEmpty()) {
                oneTimeSportC.setData(nk8.g(map));
            }
            if (dataSet.getNeedSplit() == 1) {
                did.d().a(oneTimeSportC);
                return new ArrayList();
            }
            did.d().b(oneTimeSportC.getSsoid(), oneTimeSportC.getStartTimestamp());
            return Collections.singletonList(oneTimeSportC);
        } catch (Exception e) {
            wm4.b("GymStrengthTrainingSaveImpl", "convertToDB Exception e = " + e.getMessage());
            return null;
        }
    }

    @NonNull
    public final GymStrengthTrainingExtra g(TrainingActionBean trainingActionBean) {
        GymStrengthTrainingExtra gymStrengthTrainingExtra = new GymStrengthTrainingExtra();
        gymStrengthTrainingExtra.setTrainingActionDataList(Collections.singletonList(i(trainingActionBean)));
        return gymStrengthTrainingExtra;
    }

    @NonNull
    public final TrainingActionBean h(DataPoint dataPoint) {
        TrainingActionBean trainingActionBean = new TrainingActionBean();
        for (Element element : dataPoint.getDataType().getElements()) {
            if (Element.ELEMENT_NAME_TRAINING_ACTION.equals(element.getName())) {
                trainingActionBean.setTrainingActionName(dataPoint.getValue(element).toString());
            }
            if (Element.ELEMENT_NAME_ACTION_ROUNDS.equals(element.getName())) {
                trainingActionBean.setActionRound(dataPoint.getValue(element).toString());
            }
            if (Element.ELEMENT_NAME_ACTION_COUNTERWEIGHT_1.equals(element.getName())) {
                trainingActionBean.setCountWeight1(Integer.valueOf(cgl.y(dataPoint.getValue(element).toString())));
            }
            if (Element.ELEMENT_NAME_ACTION_COUNTERWEIGHT_2.equals(element.getName())) {
                trainingActionBean.setCountWeight2(Integer.valueOf(cgl.y(dataPoint.getValue(element).toString())));
            }
            if ("times".equals(element.getName())) {
                trainingActionBean.setTimes(Integer.valueOf(cgl.y(dataPoint.getValue(element).toString())));
            }
            if (Element.ELEMENT_NAME_ACTION_COMPLETION_STATUS.equals(element.getName())) {
                trainingActionBean.setActionCompletionStatus(cgl.y(dataPoint.getValue(element).toString()) == 1);
            }
        }
        return trainingActionBean;
    }

    @NonNull
    public final TrainingActionData i(TrainingActionBean trainingActionBean) {
        TrainingActionData trainingActionData = new TrainingActionData();
        trainingActionData.setTrainingActionName(trainingActionBean.getTrainingActionName());
        TrainingActionGroup trainingActionGroup = new TrainingActionGroup();
        trainingActionGroup.setTrainingActionName(trainingActionBean.getTrainingActionName());
        trainingActionGroup.setActionBeanList(Collections.singletonList(trainingActionBean));
        trainingActionData.setActionGroupList(Collections.singletonList(trainingActionGroup));
        return trainingActionData;
    }

    public final void j(OneTimeSport oneTimeSport, DataPoint dataPoint) {
        wm4.c("GymStrengthTrainingSaveImpl", "process action data start");
        TrainingActionBean trainingActionBeanH = h(dataPoint);
        SportMetaData sportMetaData = (SportMetaData) nk8.a(oneTimeSport.getMetaData(), SportMetaData.class);
        if (sportMetaData == null) {
            sportMetaData = new SportMetaData();
            sportMetaData.setGymStrengthTrainingExtra(g(trainingActionBeanH));
        } else if (sportMetaData.getGymStrengthTrainingExtra() == null) {
            sportMetaData.setGymStrengthTrainingExtra(g(trainingActionBeanH));
        } else if (sportMetaData.getGymStrengthTrainingExtra().getTrainingActionDataList().size() == 0) {
            sportMetaData.getGymStrengthTrainingExtra().getTrainingActionDataList().add(i(trainingActionBeanH));
        } else {
            a(trainingActionBeanH, sportMetaData);
        }
        oneTimeSport.setMetaData(nk8.g(sportMetaData));
    }

    public final void k(OneTimeSport oneTimeSport, DataPoint dataPoint) {
        wm4.c("GymStrengthTrainingSaveImpl", "process base data start");
        SportMetaData sportMetaData = (SportMetaData) nk8.a(oneTimeSport.getMetaData(), SportMetaData.class);
        if (sportMetaData == null) {
            sportMetaData = new SportMetaData();
        }
        GymStrengthTrainingExtra gymStrengthTrainingExtra = sportMetaData.getGymStrengthTrainingExtra();
        if (gymStrengthTrainingExtra == null) {
            gymStrengthTrainingExtra = new GymStrengthTrainingExtra();
        }
        for (Element element : dataPoint.getDataType().getElements()) {
            if (Element.ELEMENT_NAME_TRAINING_TITLE.equals(element.getName())) {
                if (TextUtils.isEmpty(dataPoint.getValue(element).toString().trim())) {
                    gymStrengthTrainingExtra.setTrainingTitle("训记·力量训练");
                    sportMetaData.setSportName("训记·力量训练");
                } else {
                    gymStrengthTrainingExtra.setTrainingTitle(dataPoint.getValue(element).toString());
                    sportMetaData.setSportName(dataPoint.getValue(element).toString());
                }
            }
            if (Element.ELEMENT_NAME_TRAINING_CAPACITY.equals(element.getName())) {
                gymStrengthTrainingExtra.setTrainingCapacity(cgl.y(dataPoint.getValue(element).toString()) * 1000);
            }
            if ("duration".equals(element.getName())) {
                sportMetaData.setTotalTime(cgl.y(dataPoint.getValue(element).toString()) * 1000);
            }
            if ("calorie".equals(element.getName())) {
                sportMetaData.setTotalCalories(cgl.y(dataPoint.getValue(element).toString()));
            }
            if ("max_heart_rate".equals(element.getName())) {
                sportMetaData.setMaxHeartRate(cgl.y(dataPoint.getValue(element).toString()));
            }
            if ("avg_heart_rate".equals(element.getName())) {
                sportMetaData.setAvgHeartRate(cgl.y(dataPoint.getValue(element).toString()));
            }
            if ("start_timestamp".equals(element.getName())) {
                oneTimeSport.setStartTimestamp(dataPoint.getStartTimeStamp());
            }
            if ("end_timestamp".equals(element.getName())) {
                oneTimeSport.setEndTimestamp(cgl.y(dataPoint.getValue(element).toString()) * 1000);
            }
            if ("sport_mode".equals(element.getName())) {
                int iY = cgl.y(dataPoint.getValue(element).toString());
                oneTimeSport.setSportMode(iY);
                sportMetaData.setSportMode(iY);
                sportMetaData.setSportType(iY);
            }
            if ("data_client".equals(element.getName())) {
                oneTimeSport.setDeviceUniqueId(dataPoint.getValue(element).toString());
            }
            if ("device_category".equals(element.getName())) {
                oneTimeSport.setDeviceType(dataPoint.getValue(element).toString());
            }
        }
        sportMetaData.setGymStrengthTrainingExtra(gymStrengthTrainingExtra);
        oneTimeSport.setMetaData(nk8.g(sportMetaData));
    }

    public final void l(StringBuilder sb, DataPoint dataPoint) {
        wm4.c("GymStrengthTrainingSaveImpl", "process hr data start");
        for (Element element : dataPoint.getDataType().getElements()) {
            if ("heart_rate".equals(element.getName())) {
                sb.append(Consistents.CONTACT_DOS);
                sb.append(dataPoint.getTimeStamp());
                sb.append(Consistents.CONTACT_DOS);
                sb.append(dataPoint.getValue(element));
            }
        }
    }

    public int m(List<OneTimeSport> list, x1i x1iVar) {
        OneTimeSport oneTimeSport = list.get(0);
        if (d(oneTimeSport.getSportMode(), (SportMetaData) nk8.a(oneTimeSport.getMetaData(), SportMetaData.class))) {
            return 101007;
        }
        if (!x1iVar.a(list)) {
            return 101001;
        }
        n(list);
        o();
        return 0;
    }

    public final void n(List<OneTimeSport> list) {
        z4d.h().p(new ArrayList(list), 1004);
    }

    public final void o() {
        wm4.c("GymStrengthTrainingSaveImpl", "syncAfterInsertSuccess enter!");
        DataSyncOption dataSyncOption = new DataSyncOption();
        dataSyncOption.setSyncDataType(2);
        dataSyncOption.setSyncAction(0);
        dataSyncOption.setSyncScope(1);
        o2m.i().a(dataSyncOption);
    }
}
