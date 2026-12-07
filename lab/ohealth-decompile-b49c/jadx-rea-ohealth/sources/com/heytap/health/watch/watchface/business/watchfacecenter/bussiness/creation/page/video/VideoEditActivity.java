package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.videosdk.PlayManager;
import com.heytap.health.videosdk.config.OutConfig;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.base.BaseVideoActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.ControlBarView;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.VideoBean;
import com.oplus.aiunit.vision.b4o;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.u51;
import com.support.dialog.R$style;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u007f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007*\u0001<\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R \u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006B"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoEditActivity;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/base/BaseVideoActivity;", "<init>", "()V", "", "initView", "Ga", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onPause", "onDestroy", "Landroid/view/Surface;", "surface", "Ka", "(Landroid/view/Surface;)V", "Ia", "Fa", "Landroid/view/SurfaceView;", "j", "Landroid/view/SurfaceView;", "mSurfaceView", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/ControlBarView;", "k", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/ControlBarView;", "mControllerView", "Landroid/net/Uri;", CmcdData.STREAM_TYPE_LIVE, "Landroid/net/Uri;", "mVideoUri", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "mPath", "Landroidx/appcompat/app/AlertDialog;", "n", "Landroidx/appcompat/app/AlertDialog;", "mCompileDialog", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/oplus/aiunit/vision/ido;", "o", "Landroidx/lifecycle/MutableLiveData;", "mVideoList", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", TtmlNode.TAG_P, "Lkotlinx/coroutines/flow/MutableSharedFlow;", "mSeekFlow", "Lcom/heytap/health/videosdk/config/OutConfig;", "q", "Lkotlin/Lazy;", "Ea", "()Lcom/heytap/health/videosdk/config/OutConfig;", "mOutConfig", "Lcom/heytap/health/videosdk/PlayManager;", "r", "Lcom/heytap/health/videosdk/PlayManager;", "mPlayManager", "com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoEditActivity$mCancelDoneClickListener$1", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoEditActivity$mCancelDoneClickListener$1;", "mCancelDoneClickListener", "t", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VideoEditActivity extends BaseVideoActivity {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int u = 8;

    /* renamed from: j, reason: from kotlin metadata */
    public SurfaceView mSurfaceView;

    /* renamed from: k, reason: from kotlin metadata */
    public ControlBarView mControllerView;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Uri mVideoUri;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public String mPath;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public AlertDialog mCompileDialog;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public PlayManager mPlayManager;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<VideoBean>> mVideoList = new MutableLiveData<>();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableSharedFlow<Double> mSeekFlow = SharedFlowKt.MutableSharedFlow(1, 0, BufferOverflow.DROP_OLDEST);

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy mOutConfig = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.afo
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VideoEditActivity.Ja(this.i);
        }
    });

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final VideoEditActivity$mCancelDoneClickListener$1 mCancelDoneClickListener = new ControlBarView.b() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoEditActivity$mCancelDoneClickListener$1
        @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.ControlBarView.b
        public void a() {
            this.a.finish();
        }

        @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.ControlBarView.b
        public void b() {
            u51 u51VarJ = onp.l().j(this.a.getMDeviceInfo());
            if (u51VarJ == null) {
                hnp.g("VideoEditActivity", "dataManager = null");
                return;
            }
            PlayManager playManager = this.a.mPlayManager;
            if (playManager != null) {
                playManager.pause();
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.a), Dispatchers.getIO(), null, new VideoEditActivity$mCancelDoneClickListener$1$onDoneClick$1(u51VarJ, this.a, null), 2, null);
        }
    };

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoEditActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Landroid/content/Intent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Landroid/net/Uri;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Landroid/content/Intent;", "", "TAG", "Ljava/lang/String;", "EXTRA_VIDEO_URI", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoEditActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@NotNull Context context, @NotNull Uri uri, @NotNull Proto.DeviceInfo deviceInfo) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
            Intent intent = new Intent(context, (Class<?>) VideoEditActivity.class);
            intent.putExtra("extra_video_uri", uri);
            intent.putExtra("bundle_device_info", deviceInfo.toByteArray());
            return intent;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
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

    private final void Ga() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new VideoEditActivity$initData$1(this, null), 2, null);
        this.mVideoList.observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.bfo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoEditActivity.Ha(this.i, (List) obj);
            }
        }));
    }

    public static final Unit Ha(VideoEditActivity videoEditActivity, List list) {
        f2b.o("VideoEditActivity", "videoList callback: " + list);
        ControlBarView controlBarView = videoEditActivity.mControllerView;
        if (controlBarView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControllerView");
            controlBarView = null;
        }
        Intrinsics.checkNotNull(list);
        controlBarView.x(list);
        return Unit.INSTANCE;
    }

    public static final OutConfig Ja(VideoEditActivity videoEditActivity) {
        Proto.DeviceInfo mDeviceInfo = videoEditActivity.getMDeviceInfo();
        int screenWidth = mDeviceInfo != null ? mDeviceInfo.getScreenWidth() : 0;
        Proto.DeviceInfo mDeviceInfo2 = videoEditActivity.getMDeviceInfo();
        return new OutConfig(960, 540, screenWidth, mDeviceInfo2 != null ? mDeviceInfo2.getScreenHeight() : 0, 24.0d);
    }

    private final void initView() {
        View viewFindViewById = findViewById(R$id.video_surface_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mSurfaceView = (SurfaceView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.controlBarView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mControllerView = (ControlBarView) viewFindViewById2;
        SurfaceView surfaceView = this.mSurfaceView;
        ControlBarView controlBarView = null;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSurfaceView");
            surfaceView = null;
        }
        surfaceView.getHolder().addCallback(new SurfaceHolder.Callback() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoEditActivity.initView.1
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                f2b.o("VideoEditActivity", "surfaceChanged");
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                f2b.o("VideoEditActivity", "surfaceCreated: " + holder.getSurface());
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(VideoEditActivity.this), Dispatchers.getIO(), null, new VideoEditActivity$initView$1$surfaceCreated$1(VideoEditActivity.this, holder, null), 2, null);
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                f2b.o("VideoEditActivity", "surfaceDestroyed");
                PlayManager playManager = VideoEditActivity.this.mPlayManager;
                if (playManager != null) {
                    playManager.surfaceDestroy();
                }
            }
        });
        ControlBarView controlBarView2 = this.mControllerView;
        if (controlBarView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControllerView");
        } else {
            controlBarView = controlBarView2;
        }
        controlBarView.setCancelDoneClickListener(this.mCancelDoneClickListener);
    }

    public final OutConfig Ea() {
        return (OutConfig) this.mOutConfig.getValue();
    }

    public final void Fa() {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this, R$style.COUIAlertDialog_Progress);
        cOUIAlertDialogBuilder.setTitle(getString(R$string.watch_face_video_saving));
        cOUIAlertDialogBuilder.setCancelable(false);
        this.mCompileDialog = cOUIAlertDialogBuilder.show();
    }

    public final void Ia() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new VideoEditActivity$initGetVideoFrames$1(this, null), 2, null);
    }

    public final void Ka(Surface surface) {
        if (this.mPlayManager == null) {
            PlayManager playManager = new PlayManager();
            this.mPlayManager = playManager;
            playManager.init(new VideoEditActivity$prepare$1$1$1(this));
            String str = this.mPath;
            Intrinsics.checkNotNull(str);
            playManager.prepare(str, surface, Ea());
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.base.BaseVideoActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.base.BaseVideoActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            window.getDecorView().setSystemUiVisibility(1280);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
            window.setNavigationBarColor(Color.parseColor("#FF0A0A0A"));
        }
        setContentView(R$layout.watch_face_activity_video_edit);
        Uri uri = (Uri) getIntent().getParcelableExtra("extra_video_uri");
        this.mVideoUri = uri;
        if (uri == null) {
            iin.e(getString(R$string.watch_face_video_save_fail));
            finish();
        } else {
            this.mPath = b4o.a.a(this, String.valueOf(uri));
            initView();
            Ga();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        PlayManager playManager = this.mPlayManager;
        if (playManager != null) {
            playManager.stop();
        }
        this.mPlayManager = null;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        PlayManager playManager = this.mPlayManager;
        if (playManager != null) {
            playManager.pause();
        }
        ControlBarView controlBarView = this.mControllerView;
        if (controlBarView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControllerView");
            controlBarView = null;
        }
        controlBarView.w();
    }
}
