package com.alibaba.android.arouter.routes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.heytap.health.device_settings.iwatch.IWatchCallActivity;
import com.heytap.health.settings.me.minev2.devicejob.DeviceSettingServiceImpl;
import com.heytap.health.settings.me.personalinfo.HeightWeightActivity;
import com.heytap.health.settings.me.router.SettingRouterServiceImpl;
import com.heytap.health.settings.me.router.UnitsServiceImpl;
import com.heytap.health.settings.me.router.UserInfoServiceImpl;
import com.heytap.health.settings.me.setting.AgreementActivity;
import com.heytap.health.settings.me.setting.LocalPrivacyStatementActivity;
import com.heytap.health.settings.me.setting.NetWorkOfficeWebViewActivity;
import com.heytap.health.settings.me.setting.PrivacyDataSettingActivity;
import com.heytap.health.settings.me.setting.PrivacyStatementActivity;
import com.heytap.health.settings.me.setting.UnitsActivity;
import com.heytap.health.settings.me.settings2.ContactusActivity;
import com.heytap.health.settings.me.settings2.SettingActivity;
import com.heytap.health.settings.me.sportpermission.SportPermissionActivity;
import com.heytap.health.settings.watch.aboutwatch.AboutWatchActivity;
import com.heytap.health.settings.watch.calendar.CalendarSyncActivity;
import com.heytap.health.settings.watch.moresettings.MoreSettingsActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.SHSServiceImpl;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAndRemindSettingActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.FallDownSettingActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.PhysicalMentalHealthGoalSettingActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingMainUI;
import com.heytap.health.settings.watch.tile.TileSettingActivity;
import com.heytap.health.settings.watch.warranty.WatchWarrantyCardServiceImpl;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¨\u0006\n"}, d2 = {"com/alibaba/android/arouter/routes/ARouter$$Group$$settings", "Lcom/alibaba/android/arouter/facade/template/IRouteGroup;", "<init>", "()V", "loadInto", "", "atlas", "", "", "Lcom/alibaba/android/arouter/facade/model/RouteMeta;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ARouter$$Group$$settings implements IRouteGroup {
    public static final int $stable = 0;

    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(@Nullable Map<String, RouteMeta> atlas) {
        if (atlas == null) {
            return;
        }
        RouteType routeType = RouteType.ACTIVITY;
        RouteMeta routeMetaBuild = RouteMeta.build(routeType, AgreementActivity.class, "/settings/agreementactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild, "build(...)");
        atlas.put("/settings/AgreementActivity", routeMetaBuild);
        RouteMeta routeMetaBuild2 = RouteMeta.build(routeType, LocalPrivacyStatementActivity.class, "/settings/localprivacystatementactivity", "settings", MapsKt.mutableMapOf(TuplesKt.to("country_code_extra", 8), TuplesKt.to("statement_type_extra", 3)), -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild2, "build(...)");
        atlas.put("/settings/LocalPrivacyStatementActivity", routeMetaBuild2);
        RouteMeta routeMetaBuild3 = RouteMeta.build(routeType, NetWorkOfficeWebViewActivity.class, "/settings/networkofficewebviewactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild3, "build(...)");
        atlas.put("/settings/NetWorkOfficeWebViewActivity", routeMetaBuild3);
        RouteMeta routeMetaBuild4 = RouteMeta.build(routeType, PrivacyDataSettingActivity.class, "/settings/privacydatasettingactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild4, "build(...)");
        atlas.put("/settings/PrivacyDataSettingActivity", routeMetaBuild4);
        RouteMeta routeMetaBuild5 = RouteMeta.build(routeType, PrivacyStatementActivity.class, "/settings/privacystatementactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild5, "build(...)");
        atlas.put("/settings/PrivacyStatementActivity", routeMetaBuild5);
        RouteMeta routeMetaBuild6 = RouteMeta.build(routeType, SettingActivity.class, "/settings/settingactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild6, "build(...)");
        atlas.put("/settings/SettingActivity", routeMetaBuild6);
        RouteType routeType2 = RouteType.PROVIDER;
        RouteMeta routeMetaBuild7 = RouteMeta.build(routeType2, SettingRouterServiceImpl.class, "/settings/settingrountersevicesimpl", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild7, "build(...)");
        atlas.put("/settings/SettingRounterSevicesImpl", routeMetaBuild7);
        RouteMeta routeMetaBuild8 = RouteMeta.build(routeType, SportPermissionActivity.class, "/settings/sportpermissionactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild8, "build(...)");
        atlas.put("/settings/SportPermissionActivity", routeMetaBuild8);
        RouteMeta routeMetaBuild9 = RouteMeta.build(routeType2, UnitsServiceImpl.class, "/settings/unitsserviceimpl", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild9, "build(...)");
        atlas.put("/settings/UnitsServiceImpl", routeMetaBuild9);
        RouteMeta routeMetaBuild10 = RouteMeta.build(routeType2, UserInfoServiceImpl.class, "/settings/userinfoserviceimpl", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild10, "build(...)");
        atlas.put("/settings/UserInfoServiceImpl", routeMetaBuild10);
        RouteMeta routeMetaBuild11 = RouteMeta.build(routeType, ContactusActivity.class, "/settings/contact", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild11, "build(...)");
        atlas.put("/settings/contact", routeMetaBuild11);
        RouteMeta routeMetaBuild12 = RouteMeta.build(routeType, AboutWatchActivity.class, "/settings/device/aboutwatchactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild12, "build(...)");
        atlas.put("/settings/device/AboutWatchActivity", routeMetaBuild12);
        RouteMeta routeMetaBuild13 = RouteMeta.build(routeType, CalendarSyncActivity.class, "/settings/device/calendarsyncactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild13, "build(...)");
        atlas.put("/settings/device/CalendarSyncActivity", routeMetaBuild13);
        RouteMeta routeMetaBuild14 = RouteMeta.build(routeType2, DeviceSettingServiceImpl.class, "/settings/device/devicesettingserviceimpl", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild14, "build(...)");
        atlas.put("/settings/device/DeviceSettingServiceImpl", routeMetaBuild14);
        RouteMeta routeMetaBuild15 = RouteMeta.build(routeType, IWatchCallActivity.class, "/settings/device/iwatchcallactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild15, "build(...)");
        atlas.put("/settings/device/IWatchCallActivity", routeMetaBuild15);
        RouteMeta routeMetaBuild16 = RouteMeta.build(routeType2, SHSServiceImpl.class, "/settings/device/shsettingmanager", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild16, "build(...)");
        atlas.put("/settings/device/SHSettingManager", routeMetaBuild16);
        RouteMeta routeMetaBuild17 = RouteMeta.build(routeType, HeightWeightActivity.class, "/settings/me/heightweightactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild17, "build(...)");
        atlas.put("/settings/me/HeightWeightActivity", routeMetaBuild17);
        RouteMeta routeMetaBuild18 = RouteMeta.build(routeType, UnitsActivity.class, "/settings/me/unitsactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild18, "build(...)");
        atlas.put("/settings/me/UnitsActivity", routeMetaBuild18);
        RouteMeta routeMetaBuild19 = RouteMeta.build(routeType, FallDownSettingActivity.class, "/settings/sporthealth/falldownsettingactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild19, "build(...)");
        atlas.put("/settings/sporthealth/FallDownSettingActivity", routeMetaBuild19);
        RouteMeta routeMetaBuild20 = RouteMeta.build(routeType, PhysicalMentalHealthGoalSettingActivity.class, "/settings/sporthealth/physicalmentalhealthgoalsettingactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild20, "build(...)");
        atlas.put("/settings/sporthealth/PhysicalMentalHealthGoalSettingActivity", routeMetaBuild20);
        RouteMeta routeMetaBuild21 = RouteMeta.build(routeType, SHSettingMainUI.class, "/settings/sporthealth/shsettingmainactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild21, "build(...)");
        atlas.put("/settings/sporthealth/SHSettingMainActivity", routeMetaBuild21);
        RouteMeta routeMetaBuild22 = RouteMeta.build(routeType, MoreSettingsActivity.class, "/settings/watch/moresettingsactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild22, "build(...)");
        atlas.put("/settings/watch/MoreSettingsActivity", routeMetaBuild22);
        RouteMeta routeMetaBuild23 = RouteMeta.build(routeType, SleepAndRemindSettingActivity.class, "/settings/watch/sleepandremindsettingactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild23, "build(...)");
        atlas.put("/settings/watch/SleepAndRemindSettingActivity", routeMetaBuild23);
        RouteMeta routeMetaBuild24 = RouteMeta.build(routeType, TileSettingActivity.class, "/settings/watch/tilesettingactivity", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild24, "build(...)");
        atlas.put("/settings/watch/TileSettingActivity", routeMetaBuild24);
        RouteMeta routeMetaBuild25 = RouteMeta.build(routeType2, WatchWarrantyCardServiceImpl.class, "/settings/watch/watchwarrantycardserviceimpl", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild25, "build(...)");
        atlas.put("/settings/watch/WatchWarrantyCardServiceImpl", routeMetaBuild25);
    }
}
