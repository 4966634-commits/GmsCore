package com.alibaba.android.arouter.routes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.heytap.sports.export.SportRecordServiceImpl;
import com.heytap.sports.export.StepServiceImpl;
import com.heytap.sports.fatmax.FatMaxInstructionActivity;
import com.heytap.sports.fatmax.FatMaxTrendActivity;
import com.heytap.sports.map.ui.DialogServiceImpl;
import com.heytap.sports.move.moving.MovingActivity;
import com.heytap.sports.move.treadmill.ui.treadmill.TreadmillRunningActivity;
import com.heytap.sports.netresources.NetResourcesDownloadService;
import com.heytap.sports.record.details.RecordDetailShareActivity;
import com.heytap.sports.record.details.RecordDetailsActivity;
import com.heytap.sports.record.details.RecordDetailsInstructionActivity;
import com.heytap.sports.record.details.running.RunningAdvancedActivity;
import com.heytap.sports.record.details.running.RunningPostureActivity;
import com.heytap.sports.record.details.running.RunningPostureVideoActivity;
import com.heytap.sports.record.helper.SportRecordItemHelper;
import com.heytap.sports.record.list.SportRecordListActivity;
import com.heytap.sports.record.stat.SportRecordsStatisticsActivity;
import com.heytap.sports.record.watchjump.WatchSportAutoJumpServiceImpl;
import com.heytap.sports.service.PhoneSportControlServiceImpl;
import com.heytap.sports.service.PhoneSportDataServiceImpl;
import com.heytap.sports.service.SportNotifyServiceImpl;
import com.heytap.sports.service.SportRecordQueryServiceImpl;
import com.heytap.sports.service.StartVo2MaxServiceImpl;
import com.heytap.sports.share.ui.SportShareActivity;
import com.heytap.sports.stat.SportHighOrderActivity;
import com.heytap.sports.tabEdit.SportsTabEditActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¨\u0006\n"}, d2 = {"com/alibaba/android/arouter/routes/ARouter$$Group$$sports", "Lcom/alibaba/android/arouter/facade/template/IRouteGroup;", "<init>", "()V", "loadInto", "", "atlas", "", "", "Lcom/alibaba/android/arouter/facade/model/RouteMeta;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ARouter$$Group$$sports implements IRouteGroup {
    public static final int $stable = 0;

    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(@Nullable Map<String, RouteMeta> atlas) {
        if (atlas == null) {
            return;
        }
        RouteType routeType = RouteType.ACTIVITY;
        RouteMeta routeMetaBuild = RouteMeta.build(routeType, FatMaxInstructionActivity.class, "/sports/fatmaxinstructionactivity", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild, "build(...)");
        atlas.put("/sports/FatMaxInstructionActivity", routeMetaBuild);
        RouteMeta routeMetaBuild2 = RouteMeta.build(routeType, FatMaxTrendActivity.class, "/sports/fatmaxtrendactivity", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild2, "build(...)");
        atlas.put("/sports/FatMaxTrendActivity", routeMetaBuild2);
        RouteType routeType2 = RouteType.PROVIDER;
        RouteMeta routeMetaBuild3 = RouteMeta.build(routeType2, DialogServiceImpl.class, "/sports/idialogservice", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild3, "build(...)");
        atlas.put("/sports/IDialogService", routeMetaBuild3);
        RouteMeta routeMetaBuild4 = RouteMeta.build(routeType2, SportRecordItemHelper.class, "/sports/isportrecorditemhelper", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild4, "build(...)");
        atlas.put("/sports/ISportRecordItemHelper", routeMetaBuild4);
        RouteMeta routeMetaBuild5 = RouteMeta.build(routeType, MovingActivity.class, "/sports/movingactivity", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild5, "build(...)");
        atlas.put("/sports/MovingActivity", routeMetaBuild5);
        RouteMeta routeMetaBuild6 = RouteMeta.build(routeType2, SportNotifyServiceImpl.class, "/sports/notifyservicehelper", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild6, "build(...)");
        atlas.put("/sports/NotifyServiceHelper", routeMetaBuild6);
        RouteMeta routeMetaBuild7 = RouteMeta.build(routeType2, PhoneSportControlServiceImpl.class, "/sports/phonesportcontrolservice", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild7, "build(...)");
        atlas.put("/sports/PhoneSportControlService", routeMetaBuild7);
        RouteMeta routeMetaBuild8 = RouteMeta.build(routeType2, PhoneSportDataServiceImpl.class, "/sports/phonesportdataservice", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild8, "build(...)");
        atlas.put("/sports/PhoneSportDataService", routeMetaBuild8);
        RouteMeta routeMetaBuild9 = RouteMeta.build(routeType, RecordDetailsInstructionActivity.class, "/sports/recorddetailinstructionactivity", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild9, "build(...)");
        atlas.put("/sports/RecordDetailInstructionActivity", routeMetaBuild9);
        RouteMeta routeMetaBuild10 = RouteMeta.build(routeType, RecordDetailShareActivity.class, "/sports/recorddetailshareactivity", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild10, "build(...)");
        atlas.put("/sports/RecordDetailShareActivity", routeMetaBuild10);
        RouteMeta routeMetaBuild11 = RouteMeta.build(routeType, RecordDetailsActivity.class, "/sports/recorddetailsactivity", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild11, "build(...)");
        atlas.put("/sports/RecordDetailsActivity", routeMetaBuild11);
        RouteMeta routeMetaBuild12 = RouteMeta.build(routeType, SportRecordListActivity.class, "/sports/recordlistpage", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild12, "build(...)");
        atlas.put("/sports/RecordListPage", routeMetaBuild12);
        RouteMeta routeMetaBuild13 = RouteMeta.build(routeType, SportRecordsStatisticsActivity.class, "/sports/recordstatisticslistpage", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild13, "build(...)");
        atlas.put("/sports/RecordStatisticsListPage", routeMetaBuild13);
        RouteMeta routeMetaBuild14 = RouteMeta.build(routeType, RunningAdvancedActivity.class, "/sports/runningadvancedactivity", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild14, "build(...)");
        atlas.put("/sports/RunningAdvancedActivity", routeMetaBuild14);
        RouteMeta routeMetaBuild15 = RouteMeta.build(routeType, RunningPostureActivity.class, "/sports/runningpostureactivity", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild15, "build(...)");
        atlas.put("/sports/RunningPostureActivity", routeMetaBuild15);
        RouteMeta routeMetaBuild16 = RouteMeta.build(routeType, RunningPostureVideoActivity.class, "/sports/runningposturevideoactivity", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild16, "build(...)");
        atlas.put("/sports/RunningPostureVideoActivity", routeMetaBuild16);
        RouteMeta routeMetaBuild17 = RouteMeta.build(routeType, SportHighOrderActivity.class, "/sports/sporthighorderactivity", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild17, "build(...)");
        atlas.put("/sports/SportHighOrderActivity", routeMetaBuild17);
        RouteMeta routeMetaBuild18 = RouteMeta.build(routeType2, SportRecordQueryServiceImpl.class, "/sports/sportrecordqueryservice", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild18, "build(...)");
        atlas.put("/sports/SportRecordQueryService", routeMetaBuild18);
        RouteMeta routeMetaBuild19 = RouteMeta.build(routeType2, SportRecordServiceImpl.class, "/sports/sportrecordservice", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild19, "build(...)");
        atlas.put("/sports/SportRecordService", routeMetaBuild19);
        RouteMeta routeMetaBuild20 = RouteMeta.build(routeType, SportShareActivity.class, "/sports/sportshareactivity", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild20, "build(...)");
        atlas.put("/sports/SportShareActivity", routeMetaBuild20);
        RouteMeta routeMetaBuild21 = RouteMeta.build(routeType, SportsTabEditActivity.class, "/sports/sportstabeditactivity", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild21, "build(...)");
        atlas.put("/sports/SportsTabEditActivity", routeMetaBuild21);
        RouteMeta routeMetaBuild22 = RouteMeta.build(routeType, TreadmillRunningActivity.class, "/sports/treadmillrunningactivity", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild22, "build(...)");
        atlas.put("/sports/TreadmillRunningActivity", routeMetaBuild22);
        RouteMeta routeMetaBuild23 = RouteMeta.build(routeType2, WatchSportAutoJumpServiceImpl.class, "/sports/watchsportautojumpservice", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild23, "build(...)");
        atlas.put("/sports/WatchSportAutoJumpService", routeMetaBuild23);
        RouteMeta routeMetaBuild24 = RouteMeta.build(routeType2, NetResourcesDownloadService.class, "/sports/net/resources/download/service", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild24, "build(...)");
        atlas.put("/sports/net/resources/download/service", routeMetaBuild24);
        RouteMeta routeMetaBuild25 = RouteMeta.build(routeType2, StepServiceImpl.class, "/sports/step", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild25, "build(...)");
        atlas.put("/sports/step", routeMetaBuild25);
        RouteMeta routeMetaBuild26 = RouteMeta.build(routeType2, StartVo2MaxServiceImpl.class, "/sports/vo2max", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild26, "build(...)");
        atlas.put("/sports/vo2Max", routeMetaBuild26);
    }
}
