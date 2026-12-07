package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.sporthealth.blib.data.NetResult;
import com.oplus.aiunit.vision.v2l;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JP\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062)\u0010\u0010\u001a%\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t¢\u0006\u0004\b\u0011\u0010\u0012J<\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132#\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/sqi;", "", "<init>", "()V", "", "sportMode", "", "startTime", "endTime", "Lkotlin/Function1;", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "Lkotlin/ParameterName;", "name", "data", "", "callback", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IJJLkotlin/jvm/functions/Function1;)V", "", "sportRecordId", "Lcom/heytap/databaseengine/model/OneTimeSport;", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lcom/heytap/sporthealth/blib/data/NetResult;", "Lcom/oplus/aiunit/vision/v2l$a;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/v2l;", "Lcom/oplus/aiunit/vision/v2l;", "mDataSource", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkiMergeRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkiMergeRepository.kt\ncom/heytap/sports/record/merge/vm/SkiMergeRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n1#2:120\n*E\n"})
/* loaded from: classes7.dex */
public final class sqi {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final v2l mDataSource;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/oplus/aiunit/vision/sqi$b", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends yv0<CommonBackBean> {
        public final /* synthetic */ Function1<List<? extends TrackMetadataStat>, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super List<? extends TrackMetadataStat>, Unit> function1) {
            this.i = function1;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            super.onError(e);
            f2b.o("SkiMergeRepository", "queryHistoryRecords onError");
            this.i.invoke(null);
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            if (result == null || result.getObj() == null) {
                f2b.o("SkiMergeRepository", "queryHistoryRecords result == null || result.obj == null");
                this.i.invoke(null);
                return;
            }
            f2b.o("SkiMergeRepository", "queryHistoryRecords errorCode:" + result.getErrorCode());
            if (result.getErrorCode() == 0) {
                Object obj = result.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                List list = (List) obj;
                if (!list.isEmpty()) {
                    Function1<List<? extends TrackMetadataStat>, Unit> function1 = this.i;
                    int size = list.size();
                    ArrayList arrayList = new ArrayList(size);
                    for (int i = 0; i < size; i++) {
                        Object obj2 = list.get(i);
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.heytap.databaseengine.model.TrackMetadataStat");
                        arrayList.add((TrackMetadataStat) obj2);
                    }
                    function1.invoke(arrayList);
                    return;
                }
            }
            f2b.o("SkiMergeRepository", "queryHistoryRecords list empty");
            this.i.invoke(null);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/oplus/aiunit/vision/sqi$c", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends yv0<CommonBackBean> {
        public final /* synthetic */ Function1<OneTimeSport, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super OneTimeSport, Unit> function1) {
            this.i = function1;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            super.onError(e);
            f2b.o("SkiMergeRepository", "queryOneTimeSport onError");
            this.i.invoke(null);
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            if (result == null || result.getObj() == null) {
                f2b.o("SkiMergeRepository", "queryOneTimeSport result == null || result.obj == null");
                this.i.invoke(null);
                return;
            }
            f2b.o("SkiMergeRepository", "queryOneTimeSport errorCode:" + result.getErrorCode());
            if (result.getErrorCode() != 0) {
                this.i.invoke(null);
                return;
            }
            Object obj = result.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            OneTimeSport oneTimeSport = (OneTimeSport) ((List) obj).get(0);
            Function1<OneTimeSport, Unit> function1 = this.i;
            f2b.c("SkiMergeRepository", "oneTimeSport:" + (oneTimeSport != null ? oneTimeSport.toString() : null));
            function1.invoke(oneTimeSport);
        }
    }

    public sqi() {
        Object objB = k3h.b(v2l.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        this.mDataSource = (v2l) objB;
    }

    public final void a(int sportMode, long startTime, long endTime, @NotNull Function1<? super List<? extends TrackMetadataStat>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        f2b.c("SkiMergeRepository", "queryHistoryRecords:sportMode ->" + sportMode);
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1041);
        dataReadOption.setReadSportMode(sportMode);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setGroupUnitType(0);
        dataReadOption.setSortOrder(1);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(mqh.d()).subscribe(new b(callback));
    }

    public final void b(@Nullable String sportRecordId, @NotNull Function1<? super OneTimeSport, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1004);
        dataReadOption.setDataId(sportRecordId);
        f2b.c("SkiMergeRepository", "sportRecordId:" + sportRecordId);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(mqh.d()).subscribe(new c(callback));
    }

    @Nullable
    public final Object c(@NotNull Continuation<? super NetResult<v2l.NetConfig>> continuation) {
        v2l v2lVar = this.mDataSource;
        rf0 rf0Var = rf0.a;
        return v2lVar.a(MapsKt.mapOf(TuplesKt.to("switchType", "11")), continuation);
    }
}
