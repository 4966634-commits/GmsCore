package com.heytap.sports.cast.manager;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.orf;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000-\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0004*\u0001\u0014\b\u0001\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/heytap/sports/cast/manager/SportCastActionDispatcher;", "", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Lcom/heytap/sports/cast/manager/g;", "", "callback", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Intent;", "intent", "b", "(Landroid/content/Intent;)V", "c", "()V", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "Lkotlin/jvm/functions/Function1;", "com/heytap/sports/cast/manager/SportCastActionDispatcher$receiver$1", "Lcom/heytap/sports/cast/manager/SportCastActionDispatcher$receiver$1;", "receiver", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastActionDispatcher {
    public static final int e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<g, Unit> callback;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final SportCastActionDispatcher$receiver$1 receiver;

    /* JADX WARN: Multi-variable type inference failed */
    public SportCastActionDispatcher(@NotNull Context context, @NotNull Function1<? super g, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.context = context;
        this.callback = callback;
        this.receiver = new SportCastActionDispatcher$receiver$1(this);
    }

    public final void b(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.receiver.onReceive(this.context, intent);
    }

    public final void c() {
        Context context = this.context;
        SportCastActionDispatcher$receiver$1 sportCastActionDispatcher$receiver$1 = this.receiver;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.heytap.sports.ACTION_SWITCH_TO_FLOAT");
        intentFilter.addAction("com.heytap.sports.ACTION_SWITCH_TO_NOTIFICATION");
        intentFilter.addAction("com.heytap.sports.ACTION_SWITCH_TO_REALTIME");
        intentFilter.addAction("com.heytap.sports.ACTION_PAUSE_RESUME");
        intentFilter.addAction("com.heytap.sports.ACTION_STOP");
        intentFilter.addAction("com.heytap.sports.ACTION_CANCEL_END_CONFIRMATION");
        intentFilter.addAction("com.heytap.sports.ACTION_END_WITHOUT_SAVE");
        intentFilter.addAction("com.heytap.sports.ACTION_PRE_END_CALIBRATION");
        intentFilter.addAction("com.heytap.sports.ACTION_STOP_WITH_CALIBRATION");
        intentFilter.addAction("com.heytap.sports.ACTION_STOP_LOCAL_DISPLAY");
        intentFilter.addAction("com.heytap.sports.ACTION_SPORT_RES_INVALID");
        intentFilter.addAction("com.heytap.sports.ACTION_RECORD_READY_CLICKED");
        intentFilter.addAction("com.heytap.sports.ACTION_NOTIFICATION_DISMISSED");
        intentFilter.addAction("com.heytap.sports.ACTION_CAST_CONSENT_VIEW");
        intentFilter.addAction("com.heytap.sports.ACTION_CAST_CONSENT_CLOSE");
        intentFilter.addAction("com.heytap.sports.ACTION_CAST_CONSENT_DISMISSED");
        intentFilter.addAction("com.heytap.health.action_data_refresh");
        Unit unit = Unit.INSTANCE;
        orf.a(context, sportCastActionDispatcher$receiver$1, intentFilter, 4);
    }

    public final void d() {
        try {
            this.context.unregisterReceiver(this.receiver);
        } catch (Exception e2) {
            f2b.g("SportCastActionDispatcher", "unregisterReceiver: " + e2.getMessage());
        }
    }
}
