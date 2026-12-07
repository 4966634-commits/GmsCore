package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.BatteryManager;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.Sleep;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.sleep.audio.service.AudioRecordService2;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/xx0;", "", "<init>", "()V", "", "b", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class xx0 {

    @NotNull
    public static final xx0 a = new xx0();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public static final a<T, R> i = new a<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            ArrayList arrayList = new ArrayList();
            if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.Sleep>");
                arrayList.addAll((List) obj);
            }
            f2b.o("AutomaticRecord", "querySleep errorCode is:" + commonBackBean.getErrorCode() + " ,size:" + arrayList.size());
            boolean z = false;
            if (!arrayList.isEmpty()) {
                Sleep sleep = (Sleep) arrayList.get(arrayList.size() - 1);
                f2b.o("AutomaticRecord", "processOutSleep lastData:" + sleep.getStartTimestamp() + ", type:" + sleep.getSleepType());
                if (sleep.getSleepType() == 5) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public static final b<T> i = new b<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.booleanValue()) {
                AudioRecordService2.INSTANCE.a();
            }
        }
    }

    public final int a() {
        Object systemService = jf8.a().getSystemService("batterymanager");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
        return ((BatteryManager) systemService).getIntProperty(4);
    }

    @SuppressLint({"CheckResult"})
    public final void b() {
        f2b.o("AutomaticRecord", "processOutSleep");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int hour = LocalDateTime.ofInstant(Instant.ofEpochMilli(jCurrentTimeMillis), ZoneId.systemDefault()).getHour();
        if (5 > hour || hour >= 22) {
            return;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        wv8 wv8Var = wv8.a;
        dataReadOption.setStartTime(wv8Var.o(jCurrentTimeMillis));
        dataReadOption.setEndTime(wv8Var.n(jCurrentTimeMillis));
        dataReadOption.setSortOrder(1);
        dataReadOption.setDataTable(1010);
        dataReadOption.setCount(1);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).h0(oc0.b()).e0(a.i).d(b.i);
    }
}
