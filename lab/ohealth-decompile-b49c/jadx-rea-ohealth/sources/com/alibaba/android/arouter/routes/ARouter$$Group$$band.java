package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.heytap.health.band.BandFaceServiceImpl;
import com.heytap.health.band.settings.alarmclock.AlarmClockActivity;
import com.heytap.health.band.settings.skill.BandSkillActivity;
import com.heytap.health.band.settings.update.DeviceUpdateActivity;
import com.heytap.health.band.watchface.main.BandWatchFaceOverViewActivity;
import java.util.Map;

/* loaded from: classes9.dex */
public class ARouter$$Group$$band implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/band/BandWatchFaceOverViewActivity", RouteMeta.build(routeType, BandWatchFaceOverViewActivity.class, "/band/bandwatchfaceoverviewactivity", "band", null, -1, Integer.MIN_VALUE));
        map.put("/band/DeviceUpdateActivity", RouteMeta.build(routeType, DeviceUpdateActivity.class, "/band/deviceupdateactivity", "band", null, -1, Integer.MIN_VALUE));
        map.put("/band/bandface/BandfaceServiceImpl", RouteMeta.build(RouteType.PROVIDER, BandFaceServiceImpl.class, "/band/bandface/bandfaceserviceimpl", "band", null, -1, Integer.MIN_VALUE));
        map.put("/band/settings/AlarmClockActivity", RouteMeta.build(routeType, AlarmClockActivity.class, "/band/settings/alarmclockactivity", "band", null, -1, Integer.MIN_VALUE));
        map.put("/band/settings/skill/BandSkillActivity", RouteMeta.build(routeType, BandSkillActivity.class, "/band/settings/skill/bandskillactivity", "band", null, -1, Integer.MIN_VALUE));
    }
}
