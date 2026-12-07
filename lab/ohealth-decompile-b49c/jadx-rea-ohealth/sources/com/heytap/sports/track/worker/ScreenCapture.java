package com.heytap.sports.track.worker;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.projection.MediaProjectionManager;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.sports.track.worker.ScreenCapture;
import com.heytap.sports.track.worker.ScreenCaptureService;
import com.heytap.sports.track.worker.a;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\"\u0010-\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0017\u00102\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b\u0019\u0010/\u001a\u0004\b0\u00101R(\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0014038\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00100;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b6\u0010?\u001a\u0004\b4\u0010@R\u0017\u0010E\u001a\u00020B8\u0006¢\u0006\f\n\u0004\b\b\u0010C\u001a\u0004\b<\u0010D¨\u0006F"}, d2 = {"Lcom/heytap/sports/track/worker/ScreenCapture;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroidx/appcompat/app/AppCompatActivity;)Lcom/heytap/sports/track/worker/ScreenCapture;", "", "saveName", "filePath", "", "sound", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/heytap/sports/track/worker/a;", "d", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;Ljava/lang/String;Z)Lkotlinx/coroutines/flow/StateFlow;", "keep", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroidx/appcompat/app/AppCompatActivity;Z)V", "Landroid/content/Intent;", "intent", "e", "(Landroidx/appcompat/app/AppCompatActivity;Landroid/content/Intent;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "Ljava/lang/String;", "getSaveName", "()Ljava/lang/String;", "setSaveName", "(Ljava/lang/String;)V", "c", "getFilePath", "setFilePath", "Z", "getSoundInclude", "()Z", "setSoundInclude", "(Z)V", "soundInclude", "Landroid/media/projection/MediaProjectionManager;", "Landroid/media/projection/MediaProjectionManager;", "getMediaProjectionManager", "()Landroid/media/projection/MediaProjectionManager;", "mediaProjectionManager", "Landroidx/activity/result/ActivityResultLauncher;", "f", "Landroidx/activity/result/ActivityResultLauncher;", CmcdData.STREAMING_FORMAT_HLS, "()Landroidx/activity/result/ActivityResultLauncher;", CmcdData.STREAM_TYPE_LIVE, "(Landroidx/activity/result/ActivityResultLauncher;)V", "recordRequest", "Lkotlinx/coroutines/flow/MutableStateFlow;", "g", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_captureFlow", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "captureFlow", "Landroid/content/BroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "()Landroid/content/BroadcastReceiver;", "captureReceiver", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ScreenCapture {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String saveName;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public String filePath;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean soundInclude;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final MediaProjectionManager mediaProjectionManager;

    /* renamed from: f, reason: from kotlin metadata */
    public ActivityResultLauncher<Unit> recordRequest;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<a> _captureFlow;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<a> captureFlow;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final BroadcastReceiver captureReceiver;

    public ScreenCapture(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.saveName = "";
        this.soundInclude = true;
        Object systemService = context.getSystemService("media_projection");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
        this.mediaProjectionManager = (MediaProjectionManager) systemService;
        MutableStateFlow<a> MutableStateFlow = StateFlowKt.MutableStateFlow(a.C0497a.a);
        this._captureFlow = MutableStateFlow;
        this.captureFlow = MutableStateFlow;
        this.captureReceiver = new BroadcastReceiver() { // from class: com.heytap.sports.track.worker.ScreenCapture$captureReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                f2b.o("track_diy", "=====captureReceiver === " + intent.getAction() + " ==========");
                String action = intent.getAction();
                ScreenCaptureService.Companion companion = ScreenCaptureService.INSTANCE;
                if (Intrinsics.areEqual(action, companion.b())) {
                    this.a._captureFlow.setValue(a.b.a);
                    return;
                }
                String stringExtra = intent.getStringExtra(companion.d());
                if (TextUtils.isEmpty(stringExtra)) {
                    this.a._captureFlow.setValue(a.C0497a.a);
                    return;
                }
                MutableStateFlow mutableStateFlow = this.a._captureFlow;
                Intrinsics.checkNotNull(stringExtra);
                mutableStateFlow.setValue(new a.Succeed(stringExtra));
            }
        };
    }

    public static final void j(final ScreenCapture screenCapture, final AppCompatActivity appCompatActivity, final Intent intent) {
        if (intent != null) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ush
                @Override // java.lang.Runnable
                public final void run() {
                    ScreenCapture.k(this.i, appCompatActivity, intent);
                }
            }, 1000L);
        }
    }

    public static final void k(ScreenCapture screenCapture, AppCompatActivity appCompatActivity, Intent intent) {
        screenCapture.e(appCompatActivity, intent);
    }

    @NotNull
    public final StateFlow<a> d(@NotNull AppCompatActivity activity, @NotNull String saveName, @Nullable String filePath, boolean sound) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(saveName, "saveName");
        this.saveName = saveName;
        this.filePath = filePath;
        this.soundInclude = sound;
        h().launch(Unit.INSTANCE);
        return this._captureFlow;
    }

    public final void e(AppCompatActivity activity, Intent intent) {
        ScreenCaptureService.INSTANCE.a(activity, intent, this.saveName, this.filePath, this.soundInclude);
    }

    @NotNull
    public final StateFlow<a> f() {
        return this.captureFlow;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final BroadcastReceiver getCaptureReceiver() {
        return this.captureReceiver;
    }

    @NotNull
    public final ActivityResultLauncher<Unit> h() {
        ActivityResultLauncher<Unit> activityResultLauncher = this.recordRequest;
        if (activityResultLauncher != null) {
            return activityResultLauncher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recordRequest");
        return null;
    }

    @NotNull
    public final ScreenCapture i(@NotNull final AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        l(activity.registerForActivityResult(new ScreenCaptureContract(this.mediaProjectionManager), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.tsh
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ScreenCapture.j(this.a, activity, (Intent) obj);
            }
        }));
        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(activity);
        BroadcastReceiver broadcastReceiver = this.captureReceiver;
        ScreenCaptureService.Companion companion = ScreenCaptureService.INSTANCE;
        IntentFilter intentFilter = new IntentFilter(companion.b());
        intentFilter.addAction(companion.c());
        Unit unit = Unit.INSTANCE;
        localBroadcastManager.registerReceiver(broadcastReceiver, intentFilter);
        activity.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.heytap.sports.track.worker.ScreenCapture$prepare$3
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    LocalBroadcastManager.getInstance(activity).unregisterReceiver(this.getCaptureReceiver());
                    activity.getLifecycle().removeObserver(this);
                }
            }
        });
        return this;
    }

    public final void l(@NotNull ActivityResultLauncher<Unit> activityResultLauncher) {
        Intrinsics.checkNotNullParameter(activityResultLauncher, "<set-?>");
        this.recordRequest = activityResultLauncher;
    }

    public final void m(@NotNull AppCompatActivity activity, boolean keep) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ScreenCaptureService.INSTANCE.g(activity, keep);
    }
}
