package com.alibaba.android.arouter.routes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.heytap.health.watch.colorconnect.client.MessageReceiveClient;
import com.heytap.health.watch.colorconnect.client.TransportReceiveClient;
import com.heytap.health.watch.provider.WatchFaceBridgeService;
import com.heytap.health.watch.watchface.business.flexible.FlexibleHomeActivity;
import com.heytap.health.watch.watchface.business.main.business.WatchFaceOverViewActivity;
import com.heytap.health.watch.watchface.business.mine.DownloadInfoActivity;
import com.heytap.health.watch.watchface.business.mine.sharecode.ShareCodeListActivity;
import com.heytap.health.watch.watchface.business.mine.sharecode.WatchFaceShareActivity;
import com.heytap.health.watch.watchface.business.mine.sharecode.detail.ShareDetailActivity;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.RedeemActivity;
import com.heytap.health.watch.watchface.business.mine.sharecode.result.ShareResultRouteActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home.AlbumHomeActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.edit.OutfitEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoCustomActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.edit.EditWatchFace2Activity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.WatchFaceMyCenterActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.style.StyleChangeActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoFormatPreviewActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.WatchFaceHomeActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.page.WatchFaceStoreDetailActivity;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity;
import com.heytap.health.watchface.business.creation.category.template.TemplateSelectActivity;
import com.heytap.health.watchface.business.creation.category.template.download.TemplateDownloadActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¨\u0006\n"}, d2 = {"com/alibaba/android/arouter/routes/ARouter$$Group$$watch_face", "Lcom/alibaba/android/arouter/facade/template/IRouteGroup;", "<init>", "()V", "loadInto", "", "atlas", "", "", "Lcom/alibaba/android/arouter/facade/model/RouteMeta;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ARouter$$Group$$watch_face implements IRouteGroup {
    public static final int $stable = 0;

    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(@Nullable Map<String, RouteMeta> atlas) {
        if (atlas == null) {
            return;
        }
        RouteType routeType = RouteType.PROVIDER;
        RouteMeta routeMetaBuild = RouteMeta.build(routeType, MessageReceiveClient.class, "/watch_face/messagereceiveclient", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild, "build(...)");
        atlas.put("/watch_face/MessageReceiveClient", routeMetaBuild);
        RouteMeta routeMetaBuild2 = RouteMeta.build(routeType, TransportReceiveClient.class, "/watch_face/transportreceiveclient", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild2, "build(...)");
        atlas.put("/watch_face/TransportReceiveClient", routeMetaBuild2);
        RouteType routeType2 = RouteType.ACTIVITY;
        RouteMeta routeMetaBuild3 = RouteMeta.build(routeType2, OutfitEditActivity.class, "/watch_face/edit/outfiteditactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild3, "build(...)");
        atlas.put("/watch_face/edit/OutfitEditActivity", routeMetaBuild3);
        RouteMeta routeMetaBuild4 = RouteMeta.build(routeType, WatchFaceBridgeService.class, "/watch_face/getcurrentpreview", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild4, "build(...)");
        atlas.put("/watch_face/getCurrentPreview", routeMetaBuild4);
        RouteMeta routeMetaBuild5 = RouteMeta.build(routeType2, AlbumHomeActivity.class, "/watch_face/main/albumhomeactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild5, "build(...)");
        atlas.put("/watch_face/main/AlbumHomeActivity", routeMetaBuild5);
        RouteMeta routeMetaBuild6 = RouteMeta.build(routeType2, DownloadInfoActivity.class, "/watch_face/main/downloadinfoactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild6, "build(...)");
        atlas.put("/watch_face/main/DownloadInfoActivity", routeMetaBuild6);
        RouteMeta routeMetaBuild7 = RouteMeta.build(routeType2, FlexibleHomeActivity.class, "/watch_face/main/flexiblehomeactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild7, "build(...)");
        atlas.put("/watch_face/main/FlexibleHomeActivity", routeMetaBuild7);
        RouteMeta routeMetaBuild8 = RouteMeta.build(routeType2, PhotoFormatPreviewActivity.class, "/watch_face/main/photoformatpreviewactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild8, "build(...)");
        atlas.put("/watch_face/main/PhotoFormatPreviewActivity", routeMetaBuild8);
        RouteMeta routeMetaBuild9 = RouteMeta.build(routeType2, RedeemActivity.class, "/watch_face/main/redeemactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild9, "build(...)");
        atlas.put("/watch_face/main/RedeemActivity", routeMetaBuild9);
        RouteMeta routeMetaBuild10 = RouteMeta.build(routeType2, ShareCodeListActivity.class, "/watch_face/main/sharecodelistactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild10, "build(...)");
        atlas.put("/watch_face/main/ShareCodeListActivity", routeMetaBuild10);
        RouteMeta routeMetaBuild11 = RouteMeta.build(routeType2, ShareDetailActivity.class, "/watch_face/main/sharedetailactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild11, "build(...)");
        atlas.put("/watch_face/main/ShareDetailActivity", routeMetaBuild11);
        RouteMeta routeMetaBuild12 = RouteMeta.build(routeType2, ShareResultRouteActivity.class, "/watch_face/main/shareresultrouteactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild12, "build(...)");
        atlas.put("/watch_face/main/ShareResultRouteActivity", routeMetaBuild12);
        RouteMeta routeMetaBuild13 = RouteMeta.build(routeType2, StyleChangeActivity.class, "/watch_face/main/stylechangeactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild13, "build(...)");
        atlas.put("/watch_face/main/StyleChangeActivity", routeMetaBuild13);
        RouteMeta routeMetaBuild14 = RouteMeta.build(routeType2, TemplateEditActivity.class, "/watch_face/main/templateeditactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild14, "build(...)");
        atlas.put("/watch_face/main/TemplateEditActivity", routeMetaBuild14);
        RouteMeta routeMetaBuild15 = RouteMeta.build(routeType2, TemplateDownloadActivity.class, "/watch_face/main/templateresourcedownloadactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild15, "build(...)");
        atlas.put("/watch_face/main/TemplateResourceDownloadActivity", routeMetaBuild15);
        RouteMeta routeMetaBuild16 = RouteMeta.build(routeType2, TemplateSelectActivity.class, "/watch_face/main/templateselectactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild16, "build(...)");
        atlas.put("/watch_face/main/TemplateSelectActivity", routeMetaBuild16);
        RouteMeta routeMetaBuild17 = RouteMeta.build(routeType2, VideoCustomActivity.class, "/watch_face/main/videocustomactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild17, "build(...)");
        atlas.put("/watch_face/main/VideoCustomActivity", routeMetaBuild17);
        RouteMeta routeMetaBuild18 = RouteMeta.build(routeType2, WatchFaceHomeActivity.class, "/watch_face/main/watchfacehomeactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild18, "build(...)");
        atlas.put("/watch_face/main/WatchFaceHomeActivity", routeMetaBuild18);
        RouteMeta routeMetaBuild19 = RouteMeta.build(routeType2, WatchFaceMyCenterActivity.class, "/watch_face/main/watchfacemycenteractivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild19, "build(...)");
        atlas.put("/watch_face/main/WatchFaceMyCenterActivity", routeMetaBuild19);
        RouteMeta routeMetaBuild20 = RouteMeta.build(routeType2, WatchFaceOverViewActivity.class, "/watch_face/main/watchfaceoverviewactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild20, "build(...)");
        atlas.put("/watch_face/main/WatchFaceOverViewActivity", routeMetaBuild20);
        RouteMeta routeMetaBuild21 = RouteMeta.build(routeType2, WatchFaceShareActivity.class, "/watch_face/main/watchfaceshareactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild21, "build(...)");
        atlas.put("/watch_face/main/WatchFaceShareActivity", routeMetaBuild21);
        RouteMeta routeMetaBuild22 = RouteMeta.build(routeType2, WatchFaceStoreDetailActivity.class, "/watch_face/main/watchfacestoredetailactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild22, "build(...)");
        atlas.put("/watch_face/main/WatchFaceStoreDetailActivity", routeMetaBuild22);
        RouteMeta routeMetaBuild23 = RouteMeta.build(routeType2, EditWatchFace2Activity.class, "/watch_face/v1/main/edit/watchfaceeditwatchpanelactivity", "watch_face", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild23, "build(...)");
        atlas.put("/watch_face/v1/main/edit/WatchFaceEditWatchPanelActivity", routeMetaBuild23);
    }
}
