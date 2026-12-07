package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.tips.def.COUIDefaultTopTipsView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$menu;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoSelectActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoSelectAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.base.BaseVideoActivity;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.VideoItem;
import com.oplus.aiunit.vision.nde;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.rj8;
import com.oplus.aiunit.vision.zde;
import com.platform.account.webview.constant.Constants;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 22\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\r\u0010\u0003J/\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectActivity;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/base/BaseVideoActivity;", "<init>", "()V", "", "initView", "Da", "ya", "xa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "onPrepareOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Landroidx/recyclerview/widget/COUIRecyclerView;", "j", "Landroidx/recyclerview/widget/COUIRecyclerView;", "mVideoSelectRv", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectViewModel;", "k", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectViewModel;", "mViewModel", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectAdapter;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectAdapter;", "mAdapter", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/activity/result/ActivityResultLauncher;", "mVideoEditLauncher", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VideoSelectActivity extends BaseVideoActivity {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int o = 8;

    /* renamed from: j, reason: from kotlin metadata */
    public COUIRecyclerView mVideoSelectRv;

    /* renamed from: k, reason: from kotlin metadata */
    public VideoSelectViewModel mViewModel;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public VideoSelectAdapter mAdapter;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> mVideoEditLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.sio
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            VideoSelectActivity.Ca(this.a, (ActivityResult) obj);
        }
    });

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Landroid/content/Intent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Landroid/content/Intent;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoSelectActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@NotNull Context context, @NotNull Proto.DeviceInfo deviceInfo) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
            Intent intent = new Intent(context, (Class<?>) VideoSelectActivity.class);
            intent.putExtra("bundle_device_info", deviceInfo.toByteArray());
            return intent;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectActivity$b", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements zde.f {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            VideoSelectViewModel videoSelectViewModel = VideoSelectActivity.this.mViewModel;
            if (videoSelectViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                videoSelectViewModel = null;
            }
            videoSelectViewModel.r();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
            VideoSelectActivity.this.finish();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectActivity$c", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectAdapter$a;", "Lcom/oplus/aiunit/vision/sho;", "videoItem", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/sho;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements VideoSelectAdapter.a {
        public c() {
        }

        @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoSelectAdapter.a
        public void a(VideoItem videoItem) {
            VideoSelectViewModel videoSelectViewModel = VideoSelectActivity.this.mViewModel;
            if (videoSelectViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                videoSelectViewModel = null;
            }
            videoSelectViewModel.s(videoItem);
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoSelectActivity$onOptionsItemSelected$1", f = "VideoSelectActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoSelectActivity$onOptionsItemSelected$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoSelectActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VideoSelectViewModel videoSelectViewModel = VideoSelectActivity.this.mViewModel;
            if (videoSelectViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                videoSelectViewModel = null;
            }
            VideoItem mSelectedVideoItem = videoSelectViewModel.getMSelectedVideoItem();
            if (mSelectedVideoItem == null) {
                return Unit.INSTANCE;
            }
            ActivityResultLauncher activityResultLauncher = VideoSelectActivity.this.mVideoEditLauncher;
            VideoEditActivity.Companion companion = VideoEditActivity.INSTANCE;
            VideoSelectActivity videoSelectActivity = VideoSelectActivity.this;
            Uri uriC = mSelectedVideoItem.c();
            Proto.DeviceInfo mDeviceInfo = VideoSelectActivity.this.getMDeviceInfo();
            Intrinsics.checkNotNull(mDeviceInfo);
            activityResultLauncher.launch(companion.a(videoSelectActivity, uriC, mDeviceInfo));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit Aa(VideoSelectActivity videoSelectActivity, VideoItem videoItem) {
        VideoSelectAdapter videoSelectAdapter = videoSelectActivity.mAdapter;
        if (videoSelectAdapter != null) {
            videoSelectAdapter.x(videoItem);
        }
        videoSelectActivity.invalidateOptionsMenu();
        return Unit.INSTANCE;
    }

    public static final void Ba(VideoSelectActivity videoSelectActivity, View view) {
        videoSelectActivity.requestPermissions(rj8.d, 100);
    }

    public static final void Ca(VideoSelectActivity videoSelectActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getResultCode() == -1) {
            videoSelectActivity.setResult(-1);
            videoSelectActivity.finish();
        }
    }

    private final void Da() {
        View viewFindViewById = findViewById(R$id.lib_base_partial_container);
        if (rj8.b("android.permission.READ_MEDIA_IMAGES") == 100 || rj8.b("android.permission.READ_MEDIA_VIDEO") == 100) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    private final void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.watch.watchface.R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        if (cOUIToolbar != null) {
            cOUIToolbar.setIsTitleCenterStyle(false);
            cOUIToolbar.setTitle(getString(R$string.watch_face_video_select));
            initToolbar(this, cOUIToolbar, true);
        }
        View viewFindViewById = findViewById(com.heytap.health.watch.watchface.R$id.rv_video_select);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) viewFindViewById;
        this.mVideoSelectRv = cOUIRecyclerView;
        if (cOUIRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoSelectRv");
            cOUIRecyclerView = null;
        }
        cOUIRecyclerView.setLayoutManager(new GridLayoutManager(this, 4));
        COUIRecyclerView cOUIRecyclerView2 = this.mVideoSelectRv;
        if (cOUIRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoSelectRv");
            cOUIRecyclerView2 = null;
        }
        cOUIRecyclerView2.setItemAnimator(null);
        COUIRecyclerView cOUIRecyclerView3 = this.mVideoSelectRv;
        if (cOUIRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoSelectRv");
            cOUIRecyclerView3 = null;
        }
        cOUIRecyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoSelectActivity.initView.2
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                int iA = oth.a(VideoSelectActivity.this, 4.0f);
                RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                if (layoutManager instanceof GridLayoutManager) {
                    int spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
                    outRect.set(0, 0, 0, 0);
                    if (childAdapterPosition / spanCount > 0) {
                        outRect.top = iA;
                    }
                    if (childAdapterPosition % spanCount != spanCount - 1) {
                        outRect.right = iA;
                    }
                }
            }
        });
        this.mAdapter = new VideoSelectAdapter(new c());
        COUIRecyclerView cOUIRecyclerView4 = this.mVideoSelectRv;
        if (cOUIRecyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoSelectRv");
            cOUIRecyclerView4 = null;
        }
        cOUIRecyclerView4.setAdapter(this.mAdapter);
        findViewById(R$id.lib_base_action).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.vio
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoSelectActivity.Ba(this.i, view);
            }
        });
        ((TextView) findViewById(R$id.lib_base_info)).setText(com.heytap.health.base.R$string.lib_base_partial_media_content_photos_and_videos);
        COUIDefaultTopTipsView cOUIDefaultTopTipsView = (COUIDefaultTopTipsView) findViewById(com.heytap.health.watch.watchface.R$id.tipView);
        cOUIDefaultTopTipsView.setStartIcon(AppCompatResources.getDrawable(this, R$drawable.watch_face_ic_warning));
        cOUIDefaultTopTipsView.setTipsText(getString(R$string.watch_face_video_select_duration_tip));
        cOUIDefaultTopTipsView.setTipsTextColor(getColor(R$color.watch_face_base_8C000000));
        cOUIDefaultTopTipsView.setPositiveButton(null);
        cOUIDefaultTopTipsView.setNegativeButton(null);
        cOUIDefaultTopTipsView.setCloseDrawable(null);
    }

    private final void xa() {
        nde.a(this, new b());
    }

    private final void ya() {
        VideoSelectViewModel videoSelectViewModel = (VideoSelectViewModel) new ViewModelProvider(this).get(VideoSelectViewModel.class);
        this.mViewModel = videoSelectViewModel;
        VideoSelectViewModel videoSelectViewModel2 = null;
        if (videoSelectViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            videoSelectViewModel = null;
        }
        videoSelectViewModel.p().observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.tio
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoSelectActivity.za(this.i, (List) obj);
            }
        }));
        VideoSelectViewModel videoSelectViewModel3 = this.mViewModel;
        if (videoSelectViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            videoSelectViewModel2 = videoSelectViewModel3;
        }
        videoSelectViewModel2.o().observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.uio
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoSelectActivity.Aa(this.i, (VideoItem) obj);
            }
        }));
    }

    public static final Unit za(VideoSelectActivity videoSelectActivity, List list) {
        VideoSelectAdapter videoSelectAdapter = videoSelectActivity.mAdapter;
        if (videoSelectAdapter != null) {
            videoSelectAdapter.y(list);
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.base.BaseVideoActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.base.BaseVideoActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.watch_face_activity_video_select);
        initView();
        ya();
        xa();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.watch_face_menu_video_select, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != com.heytap.health.watch.watchface.R$id.menu_done) {
            return super.onOptionsItemSelected(item);
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new AnonymousClass1(null), 3, null);
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(@Nullable Menu menu) {
        MenuItem menuItemFindItem;
        if (menu != null && (menuItemFindItem = menu.findItem(com.heytap.health.watch.watchface.R$id.menu_done)) != null) {
            VideoSelectViewModel videoSelectViewModel = this.mViewModel;
            if (videoSelectViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                videoSelectViewModel = null;
            }
            boolean z = videoSelectViewModel.getMSelectedVideoItem() != null;
            menuItemFindItem.setEnabled(z);
            menuItemFindItem.setChecked(z);
            Drawable icon = menuItemFindItem.getIcon();
            if (icon != null) {
                icon.setAlpha(z ? 255 : 128);
            }
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 100) {
            Da();
            VideoSelectViewModel videoSelectViewModel = this.mViewModel;
            if (videoSelectViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                videoSelectViewModel = null;
            }
            videoSelectViewModel.r();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Da();
    }
}
