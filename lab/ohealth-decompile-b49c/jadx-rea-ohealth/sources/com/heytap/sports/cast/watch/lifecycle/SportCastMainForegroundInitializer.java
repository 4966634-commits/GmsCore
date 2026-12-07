package com.heytap.sports.cast.watch.lifecycle;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.annotation.ProcessName;
import com.heytap.health.sport.cast.SportCastQueryMode;
import com.heytap.sports.cast.watch.lifecycle.SportCastMainForegroundInitializer;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.k48;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.y6a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/heytap/sports/cast/watch/lifecycle/SportCastMainForegroundInitializer;", "Lcom/oplus/aiunit/vision/y6a;", "<init>", "()V", "Landroid/content/Context;", "context", "", "registerQueryModePersistReceiver", "(Landroid/content/Context;)V", "registerTransportStartedReceiver", "", DownloadService.KEY_FOREGROUND, "syncMainAppForeground", "(Z)V", "", "configProcess", "()I", "configPriority", "init", "", "getTag", "()Ljava/lang/String;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastMainForegroundInitializer extends y6a {

    @NotNull
    private static final String PROCESS_START_ACTION = "com.heytap.health.apiprovider.PROC_STARTED";

    @NotNull
    private static final String PROCESS_START_NAME = "PROC_NAME";

    @NotNull
    private static final String TAG = "SportCastMainFgInit";
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0(SportCastMainForegroundInitializer sportCastMainForegroundInitializer, int i) {
        sportCastMainForegroundInitializer.syncMainAppForeground(i == 1);
    }

    private final void registerQueryModePersistReceiver(Context context) {
        orf.a(context, new BroadcastReceiver() { // from class: com.heytap.sports.cast.watch.lifecycle.SportCastMainForegroundInitializer.registerQueryModePersistReceiver.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context ctx, Intent intent) {
                if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "com.heytap.health.action.sport_cast_query_mode_persist")) {
                    int intExtra = intent.getIntExtra("mode", SportCastQueryMode.ALWAYS_ALLOW.getValue());
                    f2b.o(SportCastMainForegroundInitializer.TAG, "persist queryMode from consent dialog mode=" + intExtra);
                    com.heytap.health.sport.cast.a aVar = com.heytap.health.sport.cast.a.a;
                    aVar.p(intExtra);
                    aVar.i(intExtra);
                }
            }
        }, new IntentFilter("com.heytap.health.action.sport_cast_query_mode_persist"), 4);
    }

    private final void registerTransportStartedReceiver(Context context) {
        orf.a(context, new BroadcastReceiver() { // from class: com.heytap.sports.cast.watch.lifecycle.SportCastMainForegroundInitializer.registerTransportStartedReceiver.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context ctx, Intent intent) {
                String stringExtra;
                if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, SportCastMainForegroundInitializer.PROCESS_START_ACTION) && (stringExtra = intent.getStringExtra(SportCastMainForegroundInitializer.PROCESS_START_NAME)) != null && Intrinsics.areEqual(stringExtra, ProcessName.TRANSPORT.mPName)) {
                    boolean zL = k48.k().l();
                    f2b.o(SportCastMainForegroundInitializer.TAG, "transport PROC_STARTED, re-sync mainAppForeground=" + zL);
                    SportCastMainForegroundInitializer.this.syncMainAppForeground(zL);
                }
            }
        }, new IntentFilter(PROCESS_START_ACTION), 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncMainAppForeground(boolean foreground) {
        a.INSTANCE.e(foreground);
        f2b.o(TAG, "notify transport mainAppForeground=" + foreground + ", aidlDelivered=" + com.heytap.sports.cast.watch.ipc.a.a.w(foreground));
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configPriority() {
        return 30;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.y6a
    @NotNull
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        Application application = this.mApplication;
        if (application == null) {
            return;
        }
        syncMainAppForeground(k48.k().l());
        k48.k().f(new k48.b() { // from class: com.oplus.aiunit.vision.s1k
            @Override // com.oplus.aiunit.vision.k48.b
            public final void a(int i) {
                SportCastMainForegroundInitializer.init$lambda$0(this.a, i);
            }
        });
        registerTransportStartedReceiver(application);
        registerQueryModePersistReceiver(application);
        new SportCastForegroundConsentDialogHost(application).i();
        f2b.o(TAG, "registered ForeGroundUtil -> transport AIDL bridge");
    }
}
