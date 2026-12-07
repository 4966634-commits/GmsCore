package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.videosdk.IPaly;
import com.heytap.health.videosdk.IPalyListener;
import com.heytap.health.videosdk.PlayManager;
import com.heytap.health.videosdk.PlayerState;
import com.heytap.health.videosdk.Step;
import com.heytap.health.videosdk.config.OutConfig;
import com.heytap.health.videosdk.utils.FFMpegUtils;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.FramePreviewAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoCustomActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.bean.VideoSettingBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.VideoControllerView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.VideoPositionView;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.VideoBean;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u0000 O2\u00020\u00012\u00020\u0002:\u0001\u001cB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R \u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010>R\u0016\u0010B\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010DR\u0018\u0010G\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010HR\u0016\u0010K\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010AR\u0016\u0010N\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006P"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoControllerView;", "Landroid/widget/FrameLayout;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoPositionView$a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoCustomActivity;", "activity", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/bean/VideoSettingBean;", "videoBean", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "", "q", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoCustomActivity;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/bean/VideoSettingBean;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Landroid/view/ViewGroup;)V", "", "playOnce", CmcdData.STREAMING_FORMAT_SS, "(Z)V", "", "time", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)V", "o", "()V", "Landroid/view/Surface;", "surface", "Lcom/heytap/health/videosdk/PlayManager;", "r", "(Landroid/view/Surface;)Lcom/heytap/health/videosdk/PlayManager;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/view/ViewGroup;", "mContainer", "Landroid/widget/ImageView;", "j", "Landroid/widget/ImageView;", "mActionIv", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoPositionView;", "k", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoPositionView;", "mPositionView", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerView", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/FramePreviewAdapter;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/FramePreviewAdapter;", "mAdapter", "n", "Lcom/heytap/health/videosdk/PlayManager;", "mPlayManager", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/oplus/aiunit/vision/ido;", "Landroidx/lifecycle/MutableLiveData;", "mVideoList", TtmlNode.TAG_P, "Z", "mPlayOnce", "", "Ljava/lang/String;", "mVideoPath", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoCustomActivity;", "mActivity", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "mDeviceInfo", "t", "mInit", "u", "J", "mDuration", "v", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VideoControllerView extends FrameLayout implements VideoPositionView.a {
    public static final int w = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public ViewGroup mContainer;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public ImageView mActionIv;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public VideoPositionView mPositionView;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public RecyclerView mRecyclerView;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public FramePreviewAdapter mAdapter;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public PlayManager mPlayManager;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<VideoBean>> mVideoList;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean mPlayOnce;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public String mVideoPath;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public VideoCustomActivity mActivity;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public Proto.DeviceInfo mDeviceInfo;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean mInit;

    /* renamed from: u, reason: from kotlin metadata */
    public long mDuration;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoControllerView$b", "Landroid/view/SurfaceHolder$Callback;", "Landroid/view/SurfaceHolder;", "holder", "", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "", "format", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "surfaceChanged", "(Landroid/view/SurfaceHolder;III)V", "surfaceDestroyed", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements SurfaceHolder.Callback {
        public b() {
        }

        public static final void c(final VideoControllerView videoControllerView, SurfaceHolder surfaceHolder) {
            if (videoControllerView.mPlayManager == null) {
                Surface surface = surfaceHolder.getSurface();
                Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
                videoControllerView.mPlayManager = videoControllerView.r(surface);
            } else {
                PlayManager playManager = videoControllerView.mPlayManager;
                if (playManager != null) {
                    Surface surface2 = surfaceHolder.getSurface();
                    Intrinsics.checkNotNullExpressionValue(surface2, "getSurface(...)");
                    playManager.surfaceReCreate(surface2);
                }
            }
            videoControllerView.mActionIv.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.vdo
                @Override // java.lang.Runnable
                public final void run() {
                    VideoControllerView.b.d(videoControllerView);
                }
            }, 350L);
        }

        public static final void d(VideoControllerView videoControllerView) {
            PlayManager playManager = videoControllerView.mPlayManager;
            if (playManager != null) {
                playManager.start();
            }
            videoControllerView.mActionIv.setImageDrawable(ContextCompat.getDrawable(videoControllerView.getContext(), R$drawable.watch_face_video_action_pause));
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
            Intrinsics.checkNotNullParameter(holder, "holder");
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(final SurfaceHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            f2b.o("VideoControllerView", "surfaceCreated: " + holder.getSurface());
            final VideoControllerView videoControllerView = VideoControllerView.this;
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.udo
                @Override // java.lang.Runnable
                public final void run() {
                    VideoControllerView.b.c(videoControllerView, holder);
                }
            });
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            f2b.o("VideoControllerView", "surfaceDestroyed");
            PlayManager playManager = VideoControllerView.this.mPlayManager;
            if (playManager != null) {
                playManager.surfaceDestroy();
            }
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoControllerView$c", "Lcom/heytap/health/videosdk/IPalyListener;", "", "onPalyComplete", "()V", "", "time", "onPalyProgress", "(D)V", "", "code", "onPlayError", "(I)V", "witdh", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "duration", "fps", "onVideoConfig", "(IIDD)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements IPalyListener {

        @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J?\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoControllerView$c$a", "Lcom/heytap/health/videosdk/utils/FFMpegUtils$VideoFrameArrivedInterface;", "", "duration", "", "onStart", "(D)[D", "Ljava/nio/ByteBuffer;", TypedValues.AttributesType.S_FRAME, "timestamps", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "rotate", "index", "", "onProgress", "(Ljava/nio/ByteBuffer;DIIII)Z", "", "onEnd", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements FFMpegUtils.VideoFrameArrivedInterface {
            public final /* synthetic */ VideoControllerView a;

            public a(VideoControllerView videoControllerView) {
                this.a = videoControllerView;
            }

            public static final void b(VideoControllerView videoControllerView, int i, int i2, int i3, ByteBuffer byteBuffer, int i4) {
                List list = (List) videoControllerView.mVideoList.getValue();
                if (list != null) {
                    VideoBean videoBean = (VideoBean) list.get(i);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                    bitmapCreateBitmap.copyPixelsFromBuffer(byteBuffer);
                    if (i4 != 0) {
                        Matrix matrix = new Matrix();
                        matrix.postRotate(i4);
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, true);
                        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                    }
                    videoBean.c(bitmapCreateBitmap);
                    videoControllerView.mVideoList.postValue(list);
                }
            }

            @Override // com.heytap.health.videosdk.utils.FFMpegUtils.VideoFrameArrivedInterface
            public void onEnd() {
                f2b.o("VideoControllerView", "initGetVideoFrames onEnd");
            }

            @Override // com.heytap.health.videosdk.utils.FFMpegUtils.VideoFrameArrivedInterface
            public boolean onProgress(final ByteBuffer frame, double timestamps, final int width, final int height, final int rotate, final int index) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                f2b.o("VideoControllerView", "initGetVideoFrames onProgress: " + timestamps + ", width: " + width + ", height: " + height + ", rotate: " + rotate + ", index: " + index);
                final VideoControllerView videoControllerView = this.a;
                ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.zdo
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoControllerView.c.a.b(videoControllerView, index, width, height, frame, rotate);
                    }
                });
                return this.a.mPlayManager == null;
            }

            @Override // com.heytap.health.videosdk.utils.FFMpegUtils.VideoFrameArrivedInterface
            public double[] onStart(double duration) {
                boolean z;
                int iE = oth.e(this.a.getContext()) - oth.a(this.a.getContext(), 96.0f);
                int iA = oth.a(this.a.getContext(), 30.0f);
                double d = (iE * 1.0d) / iA;
                f2b.o("VideoControllerView", "width: " + iE + ", bitmapWidth: " + iA + ", size: " + d);
                double d2 = (double) 5;
                double d3 = d2 / d;
                int i = 0;
                if (1000 * duration < 5100.0d) {
                    d3 = duration / d;
                    z = true;
                } else {
                    d *= duration / d2;
                    z = false;
                }
                int iRoundToInt = MathKt.roundToInt(d);
                if (z) {
                    d3 = duration / iRoundToInt;
                }
                double d4 = d3;
                f2b.o("VideoControllerView", "onStart duration:" + duration + " size:" + iRoundToInt + " pts:" + d4);
                double[] dArr = new double[iRoundToInt];
                for (int i2 = 0; i2 < iRoundToInt; i2++) {
                    dArr[i2] = i2 * d4;
                }
                ArrayList arrayList = new ArrayList();
                int i3 = iRoundToInt - 1;
                while (i < i3) {
                    double d5 = d4;
                    arrayList.add(new VideoBean((long) (i * d5), iA, null, 4, null));
                    i++;
                    d4 = d5;
                }
                double d6 = d4;
                if (z) {
                    iA = iE - (iA * i3);
                }
                arrayList.add(new VideoBean((long) (d6 * i3), iA, null, 4, null));
                this.a.mVideoList.postValue(arrayList);
                return dArr;
            }
        }

        public c() {
        }

        public static final void d(VideoControllerView videoControllerView) {
            PlayManager playManager = videoControllerView.mPlayManager;
            if (playManager != null) {
                if (videoControllerView.mPlayOnce) {
                    videoControllerView.mActionIv.setImageDrawable(ContextCompat.getDrawable(videoControllerView.getContext(), R$drawable.watch_face_video_action_play));
                } else {
                    playManager.seekTo(0L, Step.PlayStep.INSTANCE);
                    videoControllerView.mActionIv.setImageDrawable(ContextCompat.getDrawable(videoControllerView.getContext(), R$drawable.watch_face_video_action_pause));
                }
            }
        }

        public static final void e(VideoControllerView videoControllerView, double d) {
            videoControllerView.mPositionView.e((long) d);
        }

        public static final void f(VideoControllerView videoControllerView) {
            FFMpegUtils fFMpegUtils = FFMpegUtils.INSTANCE;
            String str = videoControllerView.mVideoPath;
            Intrinsics.checkNotNull(str);
            fFMpegUtils.getVideoFrames(str, oth.a(videoControllerView.getContext(), 30.0f), 0, true, new a(videoControllerView));
        }

        @Override // com.heytap.health.videosdk.IPalyListener
        public void onPalyComplete() {
            f2b.o("VideoControllerView", "onPlayComplete");
            final VideoControllerView videoControllerView = VideoControllerView.this;
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.wdo
                @Override // java.lang.Runnable
                public final void run() {
                    VideoControllerView.c.d(videoControllerView);
                }
            });
        }

        @Override // com.heytap.health.videosdk.IPalyListener
        public void onPalyProgress(final double time) {
            f2b.o("VideoControllerView", "onPalyProgress: " + time);
            final VideoControllerView videoControllerView = VideoControllerView.this;
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ydo
                @Override // java.lang.Runnable
                public final void run() {
                    VideoControllerView.c.e(videoControllerView, time);
                }
            });
        }

        @Override // com.heytap.health.videosdk.IPalyListener
        public void onPlayError(int code) {
            f2b.o("VideoControllerView", "onPlayError: " + code);
        }

        @Override // com.heytap.health.videosdk.IPalyListener
        public void onVideoConfig(int witdh, int height, double duration, double fps) {
            VideoControllerView.this.mDuration = (long) (duration * 1000);
            VideoControllerView.this.mPositionView.setDuration(VideoControllerView.this.mDuration);
            final VideoControllerView videoControllerView = VideoControllerView.this;
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.xdo
                @Override // java.lang.Runnable
                public final void run() {
                    VideoControllerView.c.f(videoControllerView);
                }
            });
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public d(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoControllerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void d(VideoControllerView videoControllerView, Context context, View view) {
        PlayManager playManager = videoControllerView.mPlayManager;
        if (playManager != null) {
            if (Intrinsics.areEqual(playManager.getPlayerState(), PlayerState.Playing.INSTANCE)) {
                playManager.pause();
                videoControllerView.mActionIv.setImageDrawable(ContextCompat.getDrawable(context, R$drawable.watch_face_video_action_play));
            } else if (videoControllerView.mDuration - playManager.getCurrTimestamp() > 200) {
                playManager.start();
                videoControllerView.mActionIv.setImageDrawable(ContextCompat.getDrawable(context, R$drawable.watch_face_video_action_pause));
            } else {
                playManager.seekTo(0L, Step.PlayStep.INSTANCE);
                videoControllerView.mActionIv.setImageDrawable(ContextCompat.getDrawable(context, R$drawable.watch_face_video_action_pause));
            }
        }
    }

    public static final Unit p(VideoControllerView videoControllerView, List list) {
        f2b.o("VideoControllerView", "videoList callback: " + list);
        FramePreviewAdapter framePreviewAdapter = videoControllerView.mAdapter;
        if (framePreviewAdapter != null) {
            Intrinsics.checkNotNull(list);
            framePreviewAdapter.u(list);
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.VideoPositionView.a
    public void a(long time) {
        PlayManager playManager = this.mPlayManager;
        if (playManager != null) {
            IPaly.DefaultImpls.seekTo$default(playManager, time, null, 2, null);
        }
    }

    public final void o() {
        this.mInit = true;
        this.mRecyclerView.setVisibility(0);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        FramePreviewAdapter framePreviewAdapter = new FramePreviewAdapter();
        this.mAdapter = framePreviewAdapter;
        this.mRecyclerView.setAdapter(framePreviewAdapter);
        SurfaceView surfaceView = new SurfaceView(getContext());
        ViewGroup viewGroup = this.mContainer;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        ViewGroup viewGroup2 = this.mContainer;
        if (viewGroup2 != null) {
            viewGroup2.addView(surfaceView);
        }
        surfaceView.getHolder().addCallback(new b());
        MutableLiveData<List<VideoBean>> mutableLiveData = this.mVideoList;
        VideoCustomActivity videoCustomActivity = this.mActivity;
        Intrinsics.checkNotNull(videoCustomActivity);
        mutableLiveData.observe(videoCustomActivity, new d(new Function1() { // from class: com.oplus.aiunit.vision.tdo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoControllerView.p(this.i, (List) obj);
            }
        }));
    }

    public final void q(@NotNull VideoCustomActivity activity, @NotNull VideoSettingBean videoBean, @NotNull Proto.DeviceInfo deviceInfo, @NotNull ViewGroup container) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoBean, "videoBean");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(container, "container");
        this.mActivity = activity;
        this.mVideoPath = videoBean.getVideoPath();
        this.mPlayOnce = videoBean.getPlayType() == 0;
        this.mDeviceInfo = deviceInfo;
        this.mContainer = container;
        if (this.mInit) {
            return;
        }
        o();
    }

    public final PlayManager r(Surface surface) {
        PlayManager playManager = new PlayManager();
        playManager.init(new c());
        String str = this.mVideoPath;
        Intrinsics.checkNotNull(str);
        Proto.DeviceInfo deviceInfo = this.mDeviceInfo;
        int screenWidth = deviceInfo != null ? deviceInfo.getScreenWidth() : 0;
        Proto.DeviceInfo deviceInfo2 = this.mDeviceInfo;
        playManager.prepare(str, surface, new OutConfig(960, 540, screenWidth, deviceInfo2 != null ? deviceInfo2.getScreenHeight() : 0, 24.0d));
        return playManager;
    }

    public final void s(boolean playOnce) {
        this.mPlayOnce = playOnce;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoControllerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ VideoControllerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoControllerView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mVideoList = new MutableLiveData<>();
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.watch_face_layout_video_controller, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.iv_action);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mActionIv = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.frameRv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mRecyclerView = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.positionView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mPositionView = (VideoPositionView) viewFindViewById3;
        this.mActionIv.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sdo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoControllerView.d(this.i, context, view);
            }
        });
        this.mPositionView.setListener(this);
    }
}
