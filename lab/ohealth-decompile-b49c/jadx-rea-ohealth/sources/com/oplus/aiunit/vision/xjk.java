package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.SportRecord;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.main.bean.SportRecordCardBean;
import com.heytap.health.sport.ISportRecordItemHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes10.dex */
public class xjk {
    public static /* synthetic */ Unit a(SportRecordCardBean sportRecordCardBean, String str, String str2) {
        sportRecordCardBean.setCourseValue(str);
        sportRecordCardBean.setValueUnit(str2);
        return null;
    }

    public static SportRecordCardBean b(Context context, SportRecord sportRecord) {
        final SportRecordCardBean sportRecordCardBean = new SportRecordCardBean();
        sportRecordCardBean.setCourseName(c(context, sportRecord));
        sportRecordCardBean.setCourseId(sportRecord.getClientDataId());
        sportRecordCardBean.setStartTime(sportRecord.getStartTime());
        sportRecordCardBean.setEndTime(sportRecord.getEndTime());
        ((ISportRecordItemHelper) u1.c().a("/sports/ISportRecordItemHelper").navigation()).b2(context, sportRecord, new Function2() { // from class: com.oplus.aiunit.vision.wjk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return xjk.a(sportRecordCardBean, (String) obj, (String) obj2);
            }
        });
        return sportRecordCardBean;
    }

    public static String c(Context context, @NonNull SportRecord sportRecord) {
        TrackMetadataStat trackMetadataStat = new TrackMetadataStat();
        SportMetaData sportMetaData = (SportMetaData) nk8.a(sportRecord.getMetaData(), SportMetaData.class);
        trackMetadataStat.setDeviceCategory(sportRecord.getDeviceType());
        if (sportMetaData != null) {
            trackMetadataStat.setSportName(sportMetaData.getSportName());
            trackMetadataStat.setRunExtra(sportMetaData.getRunExtra());
        }
        trackMetadataStat.setSportMode(sportRecord.getTrackType());
        return fuf.a.f(context, trackMetadataStat);
    }
}
