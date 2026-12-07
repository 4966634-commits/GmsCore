package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.atrialfibril.AtrialFibrilWarn;
import com.heytap.databaseengine.option.DataReadOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/zq0;", "", "<init>", "()V", "", "ssoid", "", "startTime", "endTime", "Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/heytap/databaseengine/model/atrialfibril/AtrialFibrilWarn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;JJ)Lcom/oplus/aiunit/vision/ocd;", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class zq0 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public final /* synthetic */ long i;

        public b(long j) {
            this.i = j;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<AtrialFibrilWarn> apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            ArrayList arrayList = new ArrayList();
            if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.atrialfibril.AtrialFibrilWarn>");
                arrayList.addAll((List) obj);
            }
            f2b.o("AtrialFibrilWarnRepository", "fetchAtrialFibrilWarn, errorCode is ：" + commonBackBean.getErrorCode() + "/" + arrayList.size() + "/" + wv8.a.x(this.i, "yyyy/MM/dd HH:mm:ss"));
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public static final c<T, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<AtrialFibrilWarn> apply(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.o("AtrialFibrilWarnRepository", "fetchAtrialFibrilWarn error:" + throwable.getMessage());
            return new ArrayList();
        }
    }

    @NotNull
    public final ocd<List<AtrialFibrilWarn>> a(@NotNull String ssoid, long startTime, long endTime) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        wv8 wv8Var = wv8.a;
        f2b.o("AtrialFibrilWarnRepository", "fetchAtrialFibrilWarn startTime:" + wv8Var.x(startTime, "yyyy/MM/dd HH:mm:ss") + " ,endTime:" + wv8Var.x(endTime, "yyyy/MM/dd HH:mm:ss"));
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(ssoid);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setSortOrder(1);
        dataReadOption.setDataTable(1034);
        ocd<List<AtrialFibrilWarn>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new b(startTime)).n0(c.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }
}
