package com.heytap.sports.cast.manager;

import android.content.Context;
import android.content.IntentFilter;
import android.hardware.display.DisplayManager;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.manager.SportCastScreenPowerObserver;
import com.oplus.aiunit.vision.SportCastScreenPowerSnapshot;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.orf;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000O\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0004*\u0001-\b\u0001\u0018\u0000 \u00182\u00020\u0001:\u0001\u001bB[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR&\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010(\u001a\n %*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010.¨\u00060"}, d2 = {"Lcom/heytap/sports/cast/manager/SportCastScreenPowerObserver;", "", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "dispatch", "Lcom/heytap/sports/cast/manager/SportCastScreenPowerState;", "onStateChanged", "", "onScreenBroadcast", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", CmcdData.STREAM_TYPE_LIVE, "()V", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/x2k;", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "state", "source", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/sports/cast/manager/SportCastScreenPowerState;Ljava/lang/String;)V", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlinx/coroutines/CoroutineScope;", "b", "Lkotlin/jvm/functions/Function1;", "c", "d", "Landroid/hardware/display/DisplayManager;", "e", "Landroid/hardware/display/DisplayManager;", "displayManager", "kotlin.jvm.PlatformType", "f", "Landroid/content/Context;", "applicationContext", "", "g", "Z", "started", "com/heytap/sports/cast/manager/SportCastScreenPowerObserver$screenReceiver$1", "Lcom/heytap/sports/cast/manager/SportCastScreenPowerObserver$screenReceiver$1;", "screenReceiver", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastScreenPowerObserver {
    public static final int j = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<Function0<Unit>, Unit> dispatch;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<SportCastScreenPowerState, Unit> onStateChanged;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> onScreenBroadcast;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final DisplayManager displayManager;

    /* renamed from: f, reason: from kotlin metadata */
    public final Context applicationContext;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean started;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final SportCastScreenPowerObserver$screenReceiver$1 screenReceiver;

    /* JADX WARN: Multi-variable type inference failed */
    public SportCastScreenPowerObserver(@NotNull Context context, @NotNull CoroutineScope scope, @NotNull Function1<? super Function0<Unit>, Unit> dispatch, @NotNull Function1<? super SportCastScreenPowerState, Unit> onStateChanged, @NotNull Function1<? super String, Unit> onScreenBroadcast) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(dispatch, "dispatch");
        Intrinsics.checkNotNullParameter(onStateChanged, "onStateChanged");
        Intrinsics.checkNotNullParameter(onScreenBroadcast, "onScreenBroadcast");
        this.scope = scope;
        this.dispatch = dispatch;
        this.onStateChanged = onStateChanged;
        this.onScreenBroadcast = onScreenBroadcast;
        Object systemService = context.getSystemService("display");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        this.displayManager = (DisplayManager) systemService;
        this.applicationContext = context.getApplicationContext();
        this.screenReceiver = new SportCastScreenPowerObserver$screenReceiver$1(this);
    }

    public static final Unit j(SportCastScreenPowerObserver sportCastScreenPowerObserver, SportCastScreenPowerState sportCastScreenPowerState) {
        sportCastScreenPowerObserver.onStateChanged.invoke(sportCastScreenPowerState);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object h(@NotNull Continuation<? super SportCastScreenPowerSnapshot> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new SportCastScreenPowerObserver$currentStateSnapshot$2(this, null), continuation);
    }

    public final void i(final SportCastScreenPowerState state, String source) {
        f2b.o("SportCastScreenPowerObserver", "[ScreenPower] state: source=" + source + ", mapped=" + state);
        this.dispatch.invoke(new Function0() { // from class: com.oplus.aiunit.vision.v2k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastScreenPowerObserver.j(this.i, state);
            }
        });
    }

    public final void k() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        orf.a(this.applicationContext, this.screenReceiver, intentFilter, 2);
    }

    public final void l() {
        if (this.started) {
            return;
        }
        this.started = true;
        k();
        f2b.o("SportCastScreenPowerObserver", "[ScreenPower] observer started");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new SportCastScreenPowerObserver$start$1(this, null), 3, null);
    }

    public final void m() {
        if (this.started) {
            this.started = false;
            this.applicationContext.unregisterReceiver(this.screenReceiver);
            f2b.o("SportCastScreenPowerObserver", "[ScreenPower] observer stopped");
        }
    }
}
