package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Parcelable;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.base.share.SportShareDataBean;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.sports.record.list.helper.DataHelper;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes7.dex */
public class gpk {
    @NotNull
    public static String a(Context context, OneTimeSport oneTimeSport, String str) {
        String first;
        f2b.c("SportShareHelper", "deviceType = " + oneTimeSport.getDeviceType() + ",OneTimeSport is " + oneTimeSport.toString());
        if (bfk.i(oneTimeSport.getSportMode())) {
            first = context.getString(com.heytap.health.base.R$string.lib_base_share_card_title_cycling);
        } else if (bfk.m(oneTimeSport.getSportMode())) {
            first = context.getString(com.heytap.health.sport.R$string.sports_walk);
        } else if (bfk.h(oneTimeSport.getSportMode())) {
            first = oneTimeSport.getSportMode() == 36 ? context.getString(com.heytap.sports.R$string.sports_record_mountain_climbing) : oneTimeSport.getSportMode() == 37 ? context.getString(com.heytap.health.sport.R$string.sports_record_cross_country) : oneTimeSport.getSportMode() == 506 ? context.getString(com.heytap.health.sport.R$string.sports_record_mode_506) : context.getString(com.heytap.health.sport.R$string.fit_his_record_titles_outdoor_sports);
        } else if (bfk.g(oneTimeSport.getSportMode())) {
            first = context.getString(com.heytap.sports.R$string.fit_his_record_titles_leisure_sports);
        } else if (oneTimeSport.getSportMode() == 127) {
            first = context.getString(com.heytap.health.sport.R$string.sports_record_stamina_testing1);
        } else if (bfk.d(oneTimeSport.getSportMode())) {
            first = context.getString(com.heytap.health.base.R$string.lib_base_fitness);
        } else if (bfk.l(oneTimeSport.getSportMode())) {
            first = context.getString(com.heytap.health.sport.R$string.fit_title_pool_swim);
        } else if (bfk.a(oneTimeSport.getSportMode())) {
            first = context.getString(com.heytap.health.sport.R$string.fit_his_record_titles_ball_game);
        } else if (bfk.k(oneTimeSport.getSportMode())) {
            first = context.getString(com.heytap.health.operations.R$string.fit_his_record_title_snow_sports);
        } else if (bfk.n(oneTimeSport.getSportMode())) {
            first = context.getString(com.heytap.health.operations.R$string.fit_his_record_title_water_sports);
        } else if (bfk.c(oneTimeSport.getSportMode())) {
            first = context.getString(com.heytap.health.operations.R$string.fit_his_record_title_dance);
        } else if (bfk.o(oneTimeSport.getSportMode())) {
            first = context.getString(com.heytap.health.base.R$string.lib_base_yoga);
        } else if (bfk.b(oneTimeSport.getSportMode())) {
            first = context.getString(com.heytap.health.operations.R$string.fit_his_record_title_exclusive_custom_sports);
        } else if (bfk.f(oneTimeSport.getSportMode())) {
            first = context.getString(com.heytap.health.sport.R$string.settings_gaming_assistant);
        } else {
            SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(oneTimeSport.getMetaData(), SportMetaData.class);
            TrackMetadataStat trackMetadataStat = new TrackMetadataStat();
            trackMetadataStat.setSportMode(oneTimeSport.getSportMode());
            trackMetadataStat.setDeviceCategory(oneTimeSport.getDeviceType());
            if (sportMetaData != null) {
                trackMetadataStat.setSportName(sportMetaData.getSportName());
                trackMetadataStat.setRunExtra(sportMetaData.getRunExtra());
            }
            first = DataHelper.a.g(context, trackMetadataStat).getFirst();
        }
        return String.format("%s • %s", str, first);
    }

    public static int b(OneTimeSport oneTimeSport) {
        int sportMode = oneTimeSport.getSportMode();
        return (sportMode == 1 || sportMode == 2 || sportMode == 3 || sportMode == 13 || sportMode == 15 || sportMode == 17 || sportMode == 21 || sportMode == 909 || sportMode == 40 || sportMode == 41) ? 1 : 0;
    }

    public static SportShareDataBean c(Parcelable parcelable, String str, String str2, String str3, boolean z, boolean z2, Context context) {
        SportShareDataBean sportShareDataBean = new SportShareDataBean();
        sportShareDataBean.setAvatar(str);
        sportShareDataBean.setUserName(str2);
        sportShareDataBean.setHasRoute(z);
        sportShareDataBean.setHasLongImage(z2);
        if (parcelable instanceof OneTimeSport) {
            OneTimeSport oneTimeSport = (OneTimeSport) parcelable;
            sportShareDataBean.setSportMode(oneTimeSport.getSportMode());
            sportShareDataBean.setDeviceType(oneTimeSport.getDeviceType());
            sportShareDataBean.setEndTime(oneTimeSport.getStartTimestamp());
            sportShareDataBean.setImageShareType(b(oneTimeSport));
            sportShareDataBean.setCardTitle(a(context, oneTimeSport, str3));
            sportShareDataBean.setRouteSport(d(oneTimeSport.getSportMode()));
            sportShareDataBean.setImageResourceType(efk.c(oneTimeSport.getSportMode()));
        }
        return sportShareDataBean;
    }

    public static boolean d(int i) {
        return bfk.e.contains(Integer.valueOf(i)) || bfk.a.contains(Integer.valueOf(i)) || bfk.j.contains(Integer.valueOf(i)) || bfk.l.contains(Integer.valueOf(i)) || 1 == i || 41 == i;
    }
}
