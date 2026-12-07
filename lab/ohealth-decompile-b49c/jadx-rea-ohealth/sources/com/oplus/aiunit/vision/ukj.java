package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.snore.SnoreEnvNoise;
import com.heytap.databaseengine.option.DataReadOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/ukj;", "", "<init>", "()V", "", "ssoid", "", "startTime", "endTime", "Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/heytap/databaseengine/model/snore/SnoreEnvNoise;", "b", "(Ljava/lang/String;JJ)Lcom/oplus/aiunit/vision/ocd;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "TAG", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ukj {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "BreathRateRepository";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SnoreEnvNoise> apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            ArrayList arrayList = new ArrayList();
            if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.snore.SnoreEnvNoise>");
                arrayList.addAll((List) obj);
            }
            f2b.o(ukj.this.TAG, "querySnoreEnvNoiseData, result ：" + arrayList.size() + "/code:" + commonBackBean.getErrorCode());
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SnoreEnvNoise> apply(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.o(ukj.this.TAG, "querySnoreEnvNoiseData error:" + throwable.getMessage());
            return new ArrayList();
        }
    }

    @NotNull
    public final ocd<List<SnoreEnvNoise>> b(@NotNull String ssoid, long startTime, long endTime) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        f2b.o(this.TAG, "querySnoreEnvNoiseData begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setDataTable(zzfjm.zzC);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setSsoid(ssoid);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setSortOrder(0);
        f2b.c(this.TAG, "querySnoreEnvNoiseData ssoid:" + dataReadOption.getSsoid());
        ocd<List<SnoreEnvNoise>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new a()).n0(new b());
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }
}
