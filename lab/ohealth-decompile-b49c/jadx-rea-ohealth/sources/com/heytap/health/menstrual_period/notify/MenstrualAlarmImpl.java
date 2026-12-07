package com.heytap.health.menstrual_period.notify;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.menstrual.inter.MenstrualAlarmService;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.heytap.health.menstrual_period.notify.MenstrualAlarmImpl;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wz;
import com.oplus.aiunit.vision.yz;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/menstrual/MenstrualAlarmService")
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0013\u0010#\u001a\u00020\u000b*\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/heytap/health/menstrual_period/notify/MenstrualAlarmImpl;", "Lcom/heytap/health/menstrual/inter/MenstrualAlarmService;", "<init>", "()V", "Landroid/content/Context;", "context", "", "init", "(Landroid/content/Context;)V", ExifInterface.GPS_DIRECTION_TRUE, "x3", "", "time", "", "dataLog", "s4", "(JLjava/lang/String;)V", "r4", "q4", "p4", "Landroid/app/PendingIntent;", zzfjs.zzaD, "o4", "(Landroid/app/PendingIntent;J)V", "", "type", "almId", "Landroid/os/Bundle;", "bundle", "j4", "(IILandroid/os/Bundle;)Landroid/app/PendingIntent;", "", "almIdList", "i4", "(Ljava/util/List;)V", "n4", "(J)J", "Lcom/heytap/health/menstrual/inter/MenstrualService;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "l4", "()Lcom/heytap/health/menstrual/inter/MenstrualService;", "menstrualService", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualAlarmImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualAlarmImpl.kt\ncom/heytap/health/menstrual_period/notify/MenstrualAlarmImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,226:1\n1869#2,2:227\n*S KotlinDebug\n*F\n+ 1 MenstrualAlarmImpl.kt\ncom/heytap/health/menstrual_period/notify/MenstrualAlarmImpl\n*L\n213#1:227,2\n*E\n"})
/* loaded from: classes10.dex */
public final class MenstrualAlarmImpl implements MenstrualAlarmService {
    public static final int k = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy menstrualService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.utb
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualAlarmImpl.m4();
        }
    });

    public static /* synthetic */ PendingIntent k4(MenstrualAlarmImpl menstrualAlarmImpl, int i, int i2, Bundle bundle, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            bundle = null;
        }
        return menstrualAlarmImpl.j4(i, i2, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MenstrualService l4() {
        return (MenstrualService) this.menstrualService.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MenstrualService m4() {
        Object objNavigation = u1.c().a("/menstrual/MenstrualService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.menstrual.inter.MenstrualService");
        return (MenstrualService) objNavigation;
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualAlarmService
    public void T() {
        f2b.o("MenstrualAlarm", "createAlarm");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), null, null, new MenstrualAlarmImpl$createAlarm$1(this, null), 3, null);
    }

    public final void i4(List<Integer> almIdList) {
        Object systemService = jf8.a().getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        Iterator<T> it = almIdList.iterator();
        while (it.hasNext()) {
            MenstrualAlarmImpl menstrualAlarmImpl = this;
            alarmManager.cancel(k4(menstrualAlarmImpl, 0, ((Number) it.next()).intValue(), null, 4, null));
            this = menstrualAlarmImpl;
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    public final PendingIntent j4(int type, int almId, Bundle bundle) {
        int i = Build.VERSION.SDK_INT >= 31 ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE;
        Context contextA = jf8.a();
        Intent intent = new Intent(contextA, (Class<?>) MenstrualAlarmReceiver.class);
        intent.setAction("com.heytap.health.menstrual_period.alarm_receiver");
        intent.putExtra("show_type", type);
        intent.putExtra("key_set_time", LocalDateTime.now().toString());
        intent.setPackage(contextA.getPackageName());
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(contextA, almId, intent, i);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public final long n4(long j) {
        return RangesKt.random(new LongRange(j, 600000 + j), Random.INSTANCE);
    }

    public final void o4(PendingIntent operation, long time) {
        try {
            Object systemService = jf8.a().getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
            yz.a((AlarmManager) systemService, 0, time, operation);
        } catch (Exception e) {
            f2b.h("MenstrualAlarm", "createAlarm error.", e);
            operation.cancel();
        }
    }

    public final void p4(long time, String dataLog) {
        f2b.o("MenstrualAlarm", "setDelayAlarm time=" + z45.u(time));
        wz.m(dataLog);
        o4(k4(this, 20013, 101012, null, 4, null), time);
    }

    public final void q4(long time, String dataLog) {
        f2b.o("MenstrualAlarm", "setEndAlarm time=" + z45.u(time));
        wz.o(dataLog);
        o4(k4(this, 20012, 101011, null, 4, null), time);
    }

    public final void r4(long time, String dataLog) {
        f2b.o("MenstrualAlarm", "setFirstDayAlarm time=" + z45.u(time));
        wz.q(dataLog);
        o4(k4(this, 20011, 101010, null, 4, null), time);
    }

    public final void s4(long time, String dataLog) {
        f2b.o("MenstrualAlarm", "setPredictAlarm time=" + z45.u(time));
        wz.s(dataLog);
        o4(k4(this, 20010, 101014, null, 4, null), time);
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualAlarmService
    public void x3() {
        i4(CollectionsKt.listOf((Object[]) new Integer[]{101010, 101011, 101013, 101012}));
    }
}
