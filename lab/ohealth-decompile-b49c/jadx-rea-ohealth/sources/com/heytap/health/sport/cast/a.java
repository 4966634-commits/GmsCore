package com.heytap.health.sport.cast;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.sport.services.SportCastReverseStartService;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.zzh;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\b\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\b\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001c¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\u0003R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/heytap/health/sport/cast/a;", "", "<init>", "()V", "Lcom/heytap/health/sport/cast/SportCastQueryMode;", "f", "()Lcom/heytap/health/sport/cast/SportCastQueryMode;", "e", "mode", "", "q", "(Lcom/heytap/health/sport/cast/SportCastQueryMode;)V", "", TtmlNode.TAG_P, "(I)V", "Landroid/content/Context;", "context", "d", "(Landroid/content/Context;)V", "n", "(Landroid/content/Context;I)V", "o", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "g", "()Z", "", "deviceMac", "Lkotlin/Function0;", "onDone", "Lio/reactivex/rxjava3/disposables/a;", "k", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lio/reactivex/rxjava3/disposables/a;", CmcdData.STREAMING_FORMAT_HLS, "Ljava/util/concurrent/atomic/AtomicBoolean;", "b", "Ljava/util/concurrent/atomic/AtomicBoolean;", "legacyAlwaysAllowMigrated", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean legacyAlwaysAllowMigrated = new AtomicBoolean(false);
    public static final int c = 8;

    public static final void j(int i, Boolean bool) {
        f2b.o("SportCastSwitchPreference", "persistQueryModeToDb mode=" + i + " success=" + bool);
    }

    public static final void l(AtomicBoolean atomicBoolean, Function0 function0, Integer num) {
        if (atomicBoolean.get()) {
            return;
        }
        SportCastQueryMode sportCastQueryModeA = SportCastQueryMode.INSTANCE.a(num != null ? num.intValue() : SportCastQueryMode.EACH_INQUIRY.getValue());
        if (legacyAlwaysAllowMigrated.compareAndSet(true, false) && sportCastQueryModeA == SportCastQueryMode.EACH_INQUIRY) {
            a aVar = a;
            SportCastQueryMode sportCastQueryMode = SportCastQueryMode.ALWAYS_ALLOW;
            aVar.q(sportCastQueryMode);
            aVar.i(sportCastQueryMode.getValue());
            f2b.o("SportCastSwitchPreference", "keep migrated ALWAYS_ALLOW over default DB value");
        } else {
            a.q(sportCastQueryModeA);
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void m(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    public final void d(@Nullable Context context) {
        SportCastQueryMode sportCastQueryMode = SportCastQueryMode.ALWAYS_ALLOW;
        int value = sportCastQueryMode.getValue();
        q(sportCastQueryMode);
        o(context, value);
        n(context, value);
    }

    @NotNull
    public final SportCastQueryMode e() {
        return zzh.a().b() ? SportCastQueryMode.ALWAYS_ALLOW : f();
    }

    @NotNull
    public final SportCastQueryMode f() {
        h();
        return SportCastQueryMode.INSTANCE.a(hnh.m("preference_sport").p("health_sport_cast_query_mode", SportCastQueryMode.EACH_INQUIRY.getValue()));
    }

    public final boolean g() {
        Object objNavigation = u1.c().a("/sport_cast/SportCastReverseStartService").navigation();
        SportCastReverseStartService sportCastReverseStartService = objNavigation instanceof SportCastReverseStartService ? (SportCastReverseStartService) objNavigation : null;
        return sportCastReverseStartService != null && sportCastReverseStartService.J();
    }

    public final void h() {
        hnh hnhVarM = hnh.m("preference_sport");
        if (hnhVarM.e("health_sport_cast_query_mode")) {
            return;
        }
        hnh hnhVarM2 = hnh.m("sport_cast_launch_consent");
        if (hnhVarM2.h("watch_linkage_always_allow", false)) {
            hnhVarM.z("health_sport_cast_query_mode", SportCastQueryMode.ALWAYS_ALLOW.getValue());
            hnhVarM2.D("watch_linkage_always_allow", false);
            legacyAlwaysAllowMigrated.set(true);
            f2b.o("SportCastSwitchPreference", "migrated legacy alwaysAllow -> queryMode=ALWAYS_ALLOW");
        }
    }

    public final void i(final int mode) {
        Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
        IDeviceSettingService iDeviceSettingService = objNavigation instanceof IDeviceSettingService ? (IDeviceSettingService) objNavigation : null;
        if (iDeviceSettingService == null) {
            f2b.v("SportCastSwitchPreference", "persistQueryModeToDb: IDeviceSettingService unavailable");
        } else {
            iDeviceSettingService.k(mode, new ci3() { // from class: com.oplus.aiunit.vision.l3k
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    com.heytap.health.sport.cast.a.j(mode, (Boolean) obj);
                }
            });
        }
    }

    @NotNull
    public final io.reactivex.rxjava3.disposables.a k(@Nullable String deviceMac, @Nullable final Function0<Unit> onDone) {
        if (deviceMac == null || deviceMac.length() == 0) {
            f2b.o("SportCastSwitchPreference", "refreshQueryModeFromDb: mac empty, keep mirror");
            if (onDone != null) {
                onDone.invoke();
            }
            io.reactivex.rxjava3.disposables.a aVarEmpty = io.reactivex.rxjava3.disposables.a.empty();
            Intrinsics.checkNotNullExpressionValue(aVarEmpty, "empty(...)");
            return aVarEmpty;
        }
        Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
        IDeviceSettingService iDeviceSettingService = objNavigation instanceof IDeviceSettingService ? (IDeviceSettingService) objNavigation : null;
        if (iDeviceSettingService == null) {
            f2b.v("SportCastSwitchPreference", "refreshQueryModeFromDb: IDeviceSettingService unavailable, keep mirror");
            if (onDone != null) {
                onDone.invoke();
            }
            io.reactivex.rxjava3.disposables.a aVarEmpty2 = io.reactivex.rxjava3.disposables.a.empty();
            Intrinsics.checkNotNullExpressionValue(aVarEmpty2, "empty(...)");
            return aVarEmpty2;
        }
        h();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        iDeviceSettingService.C(deviceMac, new ci3() { // from class: com.oplus.aiunit.vision.j3k
            @Override // com.oplus.aiunit.vision.ci3
            public final void onResult(Object obj) {
                com.heytap.health.sport.cast.a.l(atomicBoolean, onDone, (Integer) obj);
            }
        });
        io.reactivex.rxjava3.disposables.a aVarO = io.reactivex.rxjava3.disposables.a.O(new qr() { // from class: com.oplus.aiunit.vision.k3k
            @Override // com.oplus.aiunit.vision.qr
            public final void run() {
                com.heytap.health.sport.cast.a.m(atomicBoolean);
            }
        });
        Intrinsics.checkNotNullExpressionValue(aVarO, "fromAction(...)");
        return aVarO;
    }

    public final void n(@Nullable Context context, int mode) {
        Context applicationContext;
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        Intent intent = new Intent("com.heytap.health.action.sport_fluid_cloud_changed");
        intent.putExtra("mode", mode);
        intent.setPackage(applicationContext.getPackageName());
        applicationContext.sendBroadcast(intent);
    }

    public final void o(@Nullable Context context, int mode) {
        Context applicationContext;
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        Intent intent = new Intent("com.heytap.health.action.sport_cast_query_mode_persist");
        intent.putExtra("mode", mode);
        intent.setPackage(applicationContext.getPackageName());
        applicationContext.sendBroadcast(intent);
    }

    public final void p(int mode) {
        q(SportCastQueryMode.INSTANCE.a(mode));
    }

    public final void q(@NotNull SportCastQueryMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        hnh.m("preference_sport").z("health_sport_cast_query_mode", mode.getValue());
        f2b.o("SportCastSwitchPreference", "setQueryMode=" + mode.getValue());
    }
}
