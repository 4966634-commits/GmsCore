package com.heytap.sports.record.watchjump;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.sport.IWatchSportAutoJumpService;
import com.heytap.sports.record.watchjump.WatchSportAutoJumpServiceImpl;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.k48;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Route(path = "/sports/WatchSportAutoJumpService")
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\b2\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/heytap/sports/record/watchjump/WatchSportAutoJumpServiceImpl;", "Lcom/heytap/health/sport/IWatchSportAutoJumpService;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/content/Intent;", "intent", "", "b1", "(Landroid/app/Activity;Landroid/content/Intent;)V", "", "startTimestamp", "endTimestamp", "k3", "(JJ)V", "Ljava/lang/Class;", "Lcom/heytap/health/base/base/BaseActivity;", "launcherAct", "u3", "(Ljava/lang/Class;)V", "Landroid/content/Context;", "context", "init", "(Landroid/content/Context;)V", "", "D0", "(Landroid/content/Intent;)Z", CityBean.FLAG, "H0", "(Z)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class WatchSportAutoJumpServiceImpl implements IWatchSportAutoJumpService {

    @Nullable
    public static Class<? extends BaseActivity> j;
    public static boolean k;

    @NotNull
    public static final k48.b l = new k48.b() { // from class: com.oplus.aiunit.vision.m3p
        @Override // com.oplus.aiunit.vision.k48.b
        public final void a(int i) {
            WatchSportAutoJumpServiceImpl.B3(i);
        }
    };

    public static final void B3(int i) {
        if (i == 0) {
            WatchSportAutoJumpHelper.a.k(false);
            return;
        }
        if (i != 1) {
            return;
        }
        Activity activityN = bt.j().n();
        f2b.o("WatchSportAutoJumpSvc", "back→foreground, tryJump " + (activityN != null ? activityN.getClass() : null));
        if (j != null) {
            if (Intrinsics.areEqual(activityN != null ? activityN.getClass() : null, j)) {
                return;
            }
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.n3p
                @Override // java.lang.Runnable
                public final void run() {
                    WatchSportAutoJumpServiceImpl.e4();
                }
            }, 500L);
        }
    }

    public static final void e4() {
        WatchSportAutoJumpHelper.a.v();
    }

    @Override // com.heytap.health.sport.IWatchSportAutoJumpService
    public boolean D0(@Nullable Intent intent) {
        return WatchSportAutoJumpHelper.a.j(intent);
    }

    @Override // com.heytap.health.sport.IWatchSportAutoJumpService
    public void H0(boolean flag) {
        WatchSportAutoJumpHelper.a.k(flag);
    }

    @Override // com.heytap.health.sport.IWatchSportAutoJumpService
    public void b1(@NotNull Activity activity, @Nullable Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WatchSportAutoJumpHelper.a.u(activity, intent);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    @Override // com.heytap.health.sport.IWatchSportAutoJumpService
    public void k3(long startTimestamp, long endTimestamp) {
        WatchSportAutoJumpHelper.a.o(startTimestamp, endTimestamp);
    }

    @Override // com.heytap.health.sport.IWatchSportAutoJumpService
    public void u3(@NotNull Class<? extends BaseActivity> launcherAct) {
        Intrinsics.checkNotNullParameter(launcherAct, "launcherAct");
        j = launcherAct;
        if (k) {
            return;
        }
        k48.k().f(l);
        k = true;
    }
}
