package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.Group;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.common.MimeTypes;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.view.processbuttonview.ProgressView;
import com.heytap.health.videosdk.utils.FFMpegUtils;
import com.heytap.health.videosdk.utils.LogProxy;
import com.heytap.health.watch.watchface.R$array;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.WatchFaceCustomSettingBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.WatchFaceCustomSettingItemBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoCustomActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoSelectActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.bean.VideoSettingBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.VideoControllerView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.WatchFaceView2;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.WatchFaceHomeActivity;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.peo;
import com.oplus.aiunit.vision.qeo;
import com.oplus.aiunit.vision.teo;
import com.support.dialog.R$style;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/watch_face/main/VideoCustomActivity")
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0006J\u0019\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\"\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J+\u0010$\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\fH\u0014¢\u0006\u0004\b&\u0010\u0006J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0014¢\u0006\u0004\b+\u0010\u0006J'\u0010/\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u001cH\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010\u0006J\u0017\u00104\u001a\u00020\u00072\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J/\u0010;\u001a\u00020\f2\u0006\u00106\u001a\u00020\u00152\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\fH\u0002¢\u0006\u0004\b=\u0010\u0006R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020G0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020K0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010I¨\u0006N"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoCustomActivity;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/base/custom/BaseWatchFaceCustomActivity;", "Lcom/oplus/aiunit/vision/qeo;", "Lcom/oplus/aiunit/vision/peo;", "Lcom/heytap/health/videosdk/utils/LogProxy;", "<init>", "()V", "Landroid/view/View;", "oa", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "", "ta", "(Landroid/os/Bundle;)V", "G6", "Landroid/graphics/Bitmap;", "bitmap", "C4", "(Landroid/graphics/Bitmap;)V", "M", "", "isSuccess", "changed", "i0", "(ZZ)V", "db", "()Lcom/oplus/aiunit/vision/peo;", "", "index", "", "position", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/base/custom/WatchFaceCustomSettingItemBean;", "bean", "y8", "(Ljava/lang/String;ILcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/base/custom/WatchFaceCustomSettingItemBean;)Z", "s9", "(Ljava/lang/String;ILcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/base/custom/WatchFaceCustomSettingItemBean;)V", "Ra", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/base/custom/WatchFaceCustomSettingBean;", "settingBean", "Da", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/base/custom/WatchFaceCustomSettingBean;)Landroid/view/View;", "onDestroy", "priority", "tag", NotificationCompat.CATEGORY_MESSAGE, "println", "(ILjava/lang/String;Ljava/lang/String;)V", "eb", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/bean/VideoSettingBean;", "videoBean", "hb", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/bean/VideoSettingBean;)Landroid/view/View;", "isOnce", "Landroid/widget/TextView;", "onceTv", "repeatTv", "tipTv", "ob", "(ZLandroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V", "mb", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/WatchFaceView2;", "t", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/WatchFaceView2;", "mWatchFaceView2", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoControllerView;", "u", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoControllerView;", "mControllerView", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "v", "Landroidx/activity/result/ActivityResultLauncher;", "mVideoSelectLauncher", "Landroidx/activity/result/PickVisualMediaRequest;", "w", "mMediaPickLauncher", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VideoCustomActivity extends BaseWatchFaceCustomActivity<qeo, peo> implements qeo, LogProxy {

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public WatchFaceView2 mWatchFaceView2;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public VideoControllerView mControllerView;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> mVideoSelectLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.heo
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            VideoCustomActivity.gb(this.a, (ActivityResult) obj);
        }
    });

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<PickVisualMediaRequest> mMediaPickLauncher = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.ieo
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            VideoCustomActivity.fb(this.a, (Uri) obj);
        }
    });

    public static final void fb(VideoCustomActivity videoCustomActivity, Uri uri) {
        if (uri != null) {
            ActivityResultLauncher<Intent> activityResultLauncher = videoCustomActivity.mVideoSelectLauncher;
            VideoEditActivity.Companion aVar = VideoEditActivity.INSTANCE;
            Proto.DeviceInfo deviceInfoS = ((peo) videoCustomActivity.k).s();
            Intrinsics.checkNotNullExpressionValue(deviceInfoS, "getDeviceInfo(...)");
            activityResultLauncher.launch(aVar.a(videoCustomActivity, uri, deviceInfoS));
        }
    }

    public static final void gb(VideoCustomActivity videoCustomActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getResultCode() == -1) {
            ((peo) videoCustomActivity.k).v();
            videoCustomActivity.Fa();
        }
    }

    public static final void ib(VideoCustomActivity videoCustomActivity, View view) {
        if (((peo) videoCustomActivity.k).u()) {
            iin.e(videoCustomActivity.getString(R$string.watch_face_transferring_tip));
            return;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            videoCustomActivity.mb();
            return;
        }
        ActivityResultLauncher<Intent> activityResultLauncher = videoCustomActivity.mVideoSelectLauncher;
        VideoSelectActivity.Companion aVar = VideoSelectActivity.INSTANCE;
        Proto.DeviceInfo deviceInfoS = ((peo) videoCustomActivity.k).s();
        Intrinsics.checkNotNullExpressionValue(deviceInfoS, "getDeviceInfo(...)");
        activityResultLauncher.launch(aVar.a(videoCustomActivity, deviceInfoS));
    }

    public static final void jb(VideoCustomActivity videoCustomActivity, View view) {
        if (((peo) videoCustomActivity.k).u()) {
            iin.e(videoCustomActivity.getString(R$string.watch_face_transferring_tip));
        } else {
            ((peo) videoCustomActivity.k).w();
        }
    }

    public static final void kb(VideoCustomActivity videoCustomActivity, TextView textView, TextView textView2, TextView textView3, View view) {
        if (((peo) videoCustomActivity.k).u()) {
            iin.e(videoCustomActivity.getString(R$string.watch_face_transferring_tip));
            return;
        }
        ((peo) videoCustomActivity.k).z(0);
        Intrinsics.checkNotNull(textView);
        Intrinsics.checkNotNull(textView2);
        Intrinsics.checkNotNull(textView3);
        videoCustomActivity.ob(true, textView, textView2, textView3);
    }

    public static final void lb(VideoCustomActivity videoCustomActivity, TextView textView, TextView textView2, TextView textView3, View view) {
        if (((peo) videoCustomActivity.k).u()) {
            iin.e(videoCustomActivity.getString(R$string.watch_face_transferring_tip));
            return;
        }
        ((peo) videoCustomActivity.k).z(1);
        Intrinsics.checkNotNull(textView);
        Intrinsics.checkNotNull(textView2);
        Intrinsics.checkNotNull(textView3);
        videoCustomActivity.ob(false, textView, textView2, textView3);
    }

    public static final void nb(VideoCustomActivity videoCustomActivity, DialogInterface dialogInterface, int i) {
        if (i == 0) {
            videoCustomActivity.mMediaPickLauncher.launch(PickVisualMediaRequestKt.PickVisualMediaRequest$default(new ActivityResultContracts.PickVisualMedia.SingleMimeType(MimeTypes.VIDEO_MP4), 0, false, null, 14, null));
        } else if (i == 1) {
            videoCustomActivity.mMediaPickLauncher.launch(PickVisualMediaRequestKt.PickVisualMediaRequest$default(new ActivityResultContracts.PickVisualMedia.SingleMimeType("image/gif"), 0, false, null, 14, null));
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public static final void pb(VideoCustomActivity videoCustomActivity, Bitmap bitmap) {
        WatchFaceView2 watchFaceView2 = videoCustomActivity.mWatchFaceView2;
        if (watchFaceView2 != null) {
            watchFaceView2.setWatchFaceImage(bitmap);
        }
    }

    @Override // com.oplus.aiunit.vision.qeo
    public void C4(@Nullable Bitmap bitmap) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new VideoCustomActivity$updateHeaderBackground$1(bitmap, this, null), 3, null);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity
    @NotNull
    public View Da(@NotNull WatchFaceCustomSettingBean settingBean) {
        Intrinsics.checkNotNullParameter(settingBean, "settingBean");
        if (Intrinsics.areEqual(settingBean.getIndex(), MimeTypes.BASE_TYPE_VIDEO)) {
            return hb((VideoSettingBean) settingBean);
        }
        View viewDa = super.Da(settingBean);
        Intrinsics.checkNotNull(viewDa);
        return viewDa;
    }

    @Override // com.oplus.aiunit.vision.qeo
    public void G6() {
        Fa();
    }

    @Override // com.oplus.aiunit.vision.qeo
    public void M(@Nullable final Bitmap bitmap) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.oeo
            @Override // java.lang.Runnable
            public final void run() {
                VideoCustomActivity.pb(this.i, bitmap);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity
    public void Ra() {
        ((peo) this.k).y();
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    @NotNull
    /* renamed from: db, reason: merged with bridge method [inline-methods] */
    public peo sa() {
        return new teo();
    }

    public final void eb() {
        WatchFaceView2 watchFaceView2 = this.mWatchFaceView2;
        if (watchFaceView2 != null) {
            ViewGroup.LayoutParams layoutParams = watchFaceView2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = oth.g();
            watchFaceView2.setLayoutParams(marginLayoutParams);
            watchFaceView2.setWatchFaceInfo(((peo) this.k).s());
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final View hb(VideoSettingBean videoBean) {
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.watch_face_layout_video_setting, (ViewGroup) this.m, false);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_delete);
        Group group = (Group) viewInflate.findViewById(R$id.group_empty);
        Group group2 = (Group) viewInflate.findViewById(R$id.group_container);
        textView.setText(videoBean.getTitle());
        if (TextUtils.isEmpty(videoBean.getVideoPath())) {
            WatchFaceView2 watchFaceView2 = this.mWatchFaceView2;
            if (watchFaceView2 != null) {
                watchFaceView2.c();
            }
            group.setVisibility(0);
            group2.setVisibility(8);
            textView2.setVisibility(8);
            ((LinearLayout) viewInflate.findViewById(R$id.ly_add_video)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jeo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoCustomActivity.ib(this.i, view);
                }
            });
        } else {
            WatchFaceView2 watchFaceView22 = this.mWatchFaceView2;
            if (watchFaceView22 != null) {
                watchFaceView22.f();
            }
            group.setVisibility(8);
            group2.setVisibility(0);
            textView2.setVisibility(0);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.keo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoCustomActivity.jb(this.i, view);
                }
            });
            VideoControllerView videoControllerView = (VideoControllerView) viewInflate.findViewById(R$id.ly_video_container);
            this.mControllerView = videoControllerView;
            if (videoControllerView != null) {
                Proto.DeviceInfo deviceInfoS = ((peo) this.k).s();
                Intrinsics.checkNotNullExpressionValue(deviceInfoS, "getDeviceInfo(...)");
                WatchFaceView2 watchFaceView23 = this.mWatchFaceView2;
                Intrinsics.checkNotNull(watchFaceView23);
                videoControllerView.q(this, videoBean, deviceInfoS, watchFaceView23.getVideoContainer());
            }
            final TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_once);
            final TextView textView4 = (TextView) viewInflate.findViewById(R$id.tv_repeat);
            final TextView textView5 = (TextView) viewInflate.findViewById(R$id.tv_tip_repeat);
            boolean z = videoBean.getPlayType() == 0;
            Intrinsics.checkNotNull(textView3);
            Intrinsics.checkNotNull(textView4);
            Intrinsics.checkNotNull(textView5);
            ob(z, textView3, textView4, textView5);
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.leo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoCustomActivity.kb(this.i, textView3, textView4, textView5, view);
                }
            });
            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.meo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoCustomActivity.lb(this.i, textView3, textView4, textView5, view);
                }
            });
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // com.oplus.aiunit.vision.qeo
    public void i0(boolean isSuccess, boolean changed) {
        if (!isSuccess) {
            Q4(0, getString(R$string.watch_face_set_it_as_cur_watch_face), 0.0f);
        } else {
            WatchFaceHomeActivity.Pa(this, true, ((peo) this.k).getMDeviceMac());
            finish();
        }
    }

    public final void mb() {
        new COUIAlertDialogBuilder(this, R$style.COUIAlertDialog_Bottom).f0(80).setItems(R$array.watch_face_video_select_items, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.neo
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                VideoCustomActivity.nb(this.i, dialogInterface, i);
            }
        }).setCancelable(true).create().show();
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    @NotNull
    public View oa() {
        View viewInflate = View.inflate(this, R$layout.watch_face_activity_video_custom, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public final void ob(boolean isOnce, TextView onceTv, TextView repeatTv, TextView tipTv) {
        VideoControllerView videoControllerView = this.mControllerView;
        if (videoControllerView != null) {
            videoControllerView.s(isOnce);
        }
        if (isOnce) {
            onceTv.setBackground(getDrawable(R$drawable.watch_face_video_item_selected_background));
            onceTv.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            repeatTv.setBackground(getDrawable(R$drawable.watch_face_video_item_unselected_background));
            repeatTv.setTextColor(-1);
            tipTv.setVisibility(8);
            return;
        }
        repeatTv.setBackground(getDrawable(R$drawable.watch_face_video_item_selected_background));
        repeatTv.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        onceTv.setBackground(getDrawable(R$drawable.watch_face_video_item_unselected_background));
        onceTv.setTextColor(-1);
        tipTv.setVisibility(0);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ((peo) this.k).x();
        FFMpegUtils.INSTANCE.removeLogProxy(this);
        super.onDestroy();
    }

    @Override // com.heytap.health.videosdk.utils.LogProxy
    public void println(int priority, @NotNull String tag, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (priority == 3) {
            String TAG = this.l;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            hnp.a(TAG, "videosdk-" + msg);
            return;
        }
        if (priority == 4) {
            String TAG2 = this.l;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            hnp.d(TAG2, "videosdk-" + msg);
            return;
        }
        if (priority == 5) {
            String TAG3 = this.l;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            hnp.g(TAG3, "videosdk-" + msg);
            return;
        }
        if (priority != 6) {
            return;
        }
        String TAG4 = this.l;
        Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
        hnp.b(TAG4, "videosdk-" + msg);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomSettingAdapter.a
    public void s9(@Nullable String index, int position, @Nullable WatchFaceCustomSettingItemBean bean) {
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(@Nullable Bundle savedInstanceState) {
        ProgressView progressView;
        FFMpegUtils fFMpegUtils = FFMpegUtils.INSTANCE;
        fFMpegUtils.addLogProxy(this);
        if (ml0.n()) {
            fFMpegUtils.setNativeLogLevel(3);
        } else {
            fFMpegUtils.setNativeLogLevel(6);
        }
        super.ta(savedInstanceState);
        this.mWatchFaceView2 = (WatchFaceView2) findViewById(R$id.wfv_watch_2);
        eb();
        if (!((peo) this.k).u() || (progressView = this.r) == null) {
            return;
        }
        progressView.setState(1);
        progressView.f(getString(R$string.watch_face_online_dial_syncing), 0.0f);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomSettingAdapter.a
    public boolean y8(@Nullable String index, int position, @Nullable WatchFaceCustomSettingItemBean bean) {
        return true;
    }
}
