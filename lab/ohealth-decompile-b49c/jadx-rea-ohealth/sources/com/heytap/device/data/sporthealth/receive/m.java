package com.heytap.device.data.sporthealth.receive;

import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.menstrual.data.CycleSetting;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleSetting;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.u1;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/m;", "Lcom/heytap/device/data/sporthealth/receive/o;", "<init>", "()V", "", Constants.EXTRA_INTENT_ACTION, "", "d", "(Ljava/lang/String;)V", "", "Lcom/heytap/device/data/sporthealth/receive/o$a;", "U9", "()Ljava/util/List;", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Lcom/heytap/health/menstrual/inter/MenstrualService;", "j", "Lkotlin/Lazy;", "b", "()Lcom/heytap/health/menstrual/inter/MenstrualService;", "menstrualService", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class m implements o {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "MenstrualCycleMsgProcessor";

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy menstrualService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ywb
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return com.heytap.device.data.sporthealth.receive.m.c();
        }
    });

    public static final MenstrualService c() {
        Object objNavigation = u1.c().a("/menstrual/MenstrualService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.menstrual.inter.MenstrualService");
        return (MenstrualService) objNavigation;
    }

    private final void d(String action) {
        f2b.o(this.TAG, "notifyUserByBroadcast:" + action);
        Intent intent = new Intent(action);
        Context contextA = jf8.a();
        intent.setPackage(contextA.getPackageName());
        contextA.sendBroadcast(intent);
    }

    @Override // com.heytap.device.data.sporthealth.receive.o
    @NotNull
    public List<o.a> U9() {
        o.a aVarA = o.a.a(5, 248);
        Intrinsics.checkNotNullExpressionValue(aVarA, "create(...)");
        return CollectionsKt.mutableListOf(aVarA);
    }

    public final MenstrualService b() {
        return (MenstrualService) this.menstrualService.getValue();
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            Result.Companion companion = Result.INSTANCE;
            MenstrualCycle$CycleSetting from = MenstrualCycle$CycleSetting.parseFrom(event.getData());
            CycleSetting cycleSettingU1 = b().U1();
            f2b.o(this.TAG, "on message received menstrual cycle setting data = " + o1e.c(from));
            if (from != null && from.getModifiedTime() * 1000 > cycleSettingU1.getModifiedTime()) {
                f2b.o(this.TAG, "device cycle setting modifiedTime is large than local");
                b().s2(new CycleSetting(from.getUserPeriodDur(), from.getUserCycleDur(), from.getUserLastPeriod() * 1000, from.getModifiedTime() * 1000, from.getModifiedTime() * 1000));
                d("action_menstrual_symptom_changed");
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.o(this.TAG, "Parse Menstrual Cycle Setting data prepare state msg error = " + thM4892exceptionOrNullimpl.getMessage());
        }
    }
}
