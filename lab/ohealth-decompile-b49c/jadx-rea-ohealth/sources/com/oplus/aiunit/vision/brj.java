package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.option.DataReadOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0005R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/brj;", "", "", "ssoid", "<init>", "(Ljava/lang/String;)V", "", "startTime", "endTime", "Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/heytap/databaseengine/model/snore/OsaResultBean;", "b", "(JJ)Lcom/oplus/aiunit/vision/ocd;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getSsoid", "()Ljava/lang/String;", "c", "TAG", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class brj {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String ssoid;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<OsaResultBean> apply(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c(brj.this.TAG, "querySnoreOsaResult:" + it.getErrorCode());
            ArrayList arrayList = new ArrayList();
            if (it.getErrorCode() == 0 && it.getObj() != null) {
                Object obj = it.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.snore.OsaResultBean>");
                arrayList.addAll((List) obj);
            }
            f2b.o(brj.this.TAG, "querySnoreOsaResult result:" + arrayList.size());
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<OsaResultBean> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c(brj.this.TAG, "querySnoreOsaResult error:" + it);
            return new ArrayList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public brj() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    public final ocd<List<OsaResultBean>> b(long startTime, long endTime) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(this.ssoid);
        dataReadOption.setDataTable(AnalyticsListener.EVENT_VIDEO_CODEC_ERROR);
        dataReadOption.setDataReadType("osa_incomplete_result");
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        ocd<List<OsaResultBean>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new a()).n0(new b());
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ssoid = str;
    }

    public brj(@NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        this.ssoid = ssoid;
        this.TAG = "SnoreWeekRepository";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ brj(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            str = bm.a().getSsoid();
            Intrinsics.checkNotNullExpressionValue(str, "getSsoid(...)");
        }
        this(str);
    }
}
