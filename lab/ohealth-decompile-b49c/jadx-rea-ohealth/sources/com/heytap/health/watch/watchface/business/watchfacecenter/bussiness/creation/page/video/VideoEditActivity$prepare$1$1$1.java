package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video;

import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.videosdk.IPalyListener;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoEditActivity$prepare$1$1$1;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.ControlBarView;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J(\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¨\u0006\u000f"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoEditActivity$prepare$1$1$1", "Lcom/heytap/health/videosdk/IPalyListener;", "onPalyComplete", "", "onPalyProgress", "time", "", "onPlayError", "code", "", "onVideoConfig", "witdh", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "duration", "fps", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VideoEditActivity$prepare$1$1$1 implements IPalyListener {
    public final /* synthetic */ VideoEditActivity a;

    public VideoEditActivity$prepare$1$1$1(VideoEditActivity videoEditActivity) {
        this.a = videoEditActivity;
    }

    public static final void d(VideoEditActivity videoEditActivity) {
        ControlBarView controlBarView = videoEditActivity.mControllerView;
        if (controlBarView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControllerView");
            controlBarView = null;
        }
        controlBarView.u();
    }

    public static final void e(VideoEditActivity videoEditActivity, double d) {
        ControlBarView controlBarView = videoEditActivity.mControllerView;
        if (controlBarView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControllerView");
            controlBarView = null;
        }
        controlBarView.v((long) d);
    }

    public static final void f(VideoEditActivity videoEditActivity, double d) {
        ControlBarView controlBarView = videoEditActivity.mControllerView;
        if (controlBarView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControllerView");
            controlBarView = null;
        }
        controlBarView.s(d * 1000, videoEditActivity.mPlayManager);
    }

    @Override // com.heytap.health.videosdk.IPalyListener
    public void onPalyComplete() {
        f2b.o("VideoEditActivity", "onPalyComplete");
        final VideoEditActivity videoEditActivity = this.a;
        videoEditActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.hfo
            @Override // java.lang.Runnable
            public final void run() {
                VideoEditActivity$prepare$1$1$1.d(videoEditActivity);
            }
        });
    }

    @Override // com.heytap.health.videosdk.IPalyListener
    public void onPalyProgress(final double time) {
        f2b.o("VideoEditActivity", "onPalyProgress: " + time);
        final VideoEditActivity videoEditActivity = this.a;
        videoEditActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ifo
            @Override // java.lang.Runnable
            public final void run() {
                VideoEditActivity$prepare$1$1$1.e(videoEditActivity, time);
            }
        });
    }

    @Override // com.heytap.health.videosdk.IPalyListener
    public void onPlayError(int code) {
        f2b.o("VideoEditActivity", "onPlayError: " + code);
    }

    @Override // com.heytap.health.videosdk.IPalyListener
    public void onVideoConfig(int witdh, int height, final double duration, double fps) {
        int measuredWidth;
        int measuredHeight;
        float f = witdh / height;
        SurfaceView surfaceView = this.a.mSurfaceView;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSurfaceView");
            surfaceView = null;
        }
        int measuredWidth2 = surfaceView.getMeasuredWidth();
        SurfaceView surfaceView2 = this.a.mSurfaceView;
        if (surfaceView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSurfaceView");
            surfaceView2 = null;
        }
        f2b.o("VideoEditActivity", "onConfig: video width:" + witdh + ",height" + height + " ratio:" + f + "\nview width:" + measuredWidth2 + ",height" + surfaceView2.getMeasuredHeight());
        final VideoEditActivity videoEditActivity = this.a;
        videoEditActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.gfo
            @Override // java.lang.Runnable
            public final void run() {
                VideoEditActivity$prepare$1$1$1.f(videoEditActivity, duration);
            }
        });
        if (height > witdh) {
            SurfaceView surfaceView3 = this.a.mSurfaceView;
            if (surfaceView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSurfaceView");
                surfaceView3 = null;
            }
            measuredHeight = surfaceView3.getMeasuredHeight();
            measuredWidth = (int) (measuredHeight * f);
        } else {
            SurfaceView surfaceView4 = this.a.mSurfaceView;
            if (surfaceView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSurfaceView");
                surfaceView4 = null;
            }
            measuredWidth = surfaceView4.getMeasuredWidth();
            measuredHeight = (int) (measuredWidth / f);
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.a), Dispatchers.getMain(), null, new VideoEditActivity$prepare$1$1$1$onVideoConfig$2(this.a, measuredWidth, measuredHeight, null), 2, null);
        this.a.Ia();
    }
}
