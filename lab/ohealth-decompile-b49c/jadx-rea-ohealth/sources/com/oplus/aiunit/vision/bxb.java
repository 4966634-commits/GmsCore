package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.menstrualcycle.Ovulation;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.menstrual.data.MenstrualCyclePredictiveBean;
import com.heytap.health.menstrual.data.MenstrualCyclePredictiveItemBean;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleData;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$PredictCycleData;
import com.oplus.aiunit.vision.bxb;
import com.oplus.aiunit.vision.kjc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/bxb;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class bxb {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final ExecutorService b;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/bxb$a;", "", "<init>", "()V", "", "f", "", "predictDays", "d", "(I)V", "Lcom/heytap/health/menstrual/inter/MenstrualService;", "c", "()Lcom/heytap/health/menstrual/inter/MenstrualService;", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$AlgoCycleData;", "algoCycleData", "", "e", "(Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$AlgoCycleData;)Z", "data", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$AlgoCycleData;)V", "", "TAG", "Ljava/lang/String;", "Ljava/util/concurrent/ExecutorService;", "executor", "Ljava/util/concurrent/ExecutorService;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMenstrualCyclePredictiveDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualCyclePredictiveDataHelper.kt\ncom/heytap/device/data/utils/MenstrualCyclePredictiveDataHelper$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,206:1\n1869#2,2:207\n*S KotlinDebug\n*F\n+ 1 MenstrualCyclePredictiveDataHelper.kt\ncom/heytap/device/data/utils/MenstrualCyclePredictiveDataHelper$Companion\n*L\n171#1:207,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.bxb$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void g(final kjc.a result) {
            Intrinsics.checkNotNullParameter(result, "result");
            bxb.b.execute(new Runnable() { // from class: com.oplus.aiunit.vision.axb
                @Override // java.lang.Runnable
                public final void run() {
                    bxb.Companion.h(result);
                }
            });
        }

        public static final void h(kjc.a aVar) {
            int iA = aVar.a();
            if (iA != 1) {
                if (iA == 2) {
                    f2b.o("MenstrualPredictHelper", " get menstrual cycle predictive data bt error");
                    return;
                } else {
                    if (iA != 3) {
                        return;
                    }
                    f2b.o("MenstrualPredictHelper", " get menstrual cycle predictive data time out");
                    return;
                }
            }
            MessageEvent messageEventC = aVar.c();
            if (messageEventC == null) {
                f2b.o("MenstrualPredictHelper", " get menstrual cycle predictive data is null");
                return;
            }
            try {
                MenstrualCycle$AlgoCycleData from = MenstrualCycle$AlgoCycleData.parseFrom(messageEventC.getData());
                if (from == null) {
                    f2b.g("MenstrualPredictHelper", "menstrual cycle predictive data from device is null");
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                f2b.o("MenstrualPredictHelper", "menstrual cycle predictive data from device is = " + o1e.c(from));
                Companion companion = bxb.INSTANCE;
                companion.i(from);
                companion.e(from);
            } catch (Exception e) {
                f2b.g("MenstrualPredictHelper", "parse data: ex " + e.getMessage());
                Unit unit2 = Unit.INSTANCE;
            }
        }

        public final MenstrualService c() {
            Object objNavigation = u1.c().a("/menstrual/MenstrualService").navigation();
            MenstrualService menstrualService = objNavigation instanceof MenstrualService ? (MenstrualService) objNavigation : null;
            if (menstrualService == null) {
                f2b.g("MenstrualPredictHelper", "getMenstrualService navigation returned null");
            }
            return menstrualService;
        }

        @JvmStatic
        public final void d(int predictDays) {
            f2b.o("MenstrualPredictHelper", "predictDays = " + predictDays);
            MenstrualService menstrualServiceC = c();
            if (menstrualServiceC == null) {
                f2b.g("MenstrualPredictHelper", "notifyPredictTime skip, menstrualService is null");
            } else {
                menstrualServiceC.G2(predictDays);
            }
        }

        @JvmStatic
        public final boolean e(MenstrualCycle$AlgoCycleData algoCycleData) {
            MenstrualService menstrualServiceC = c();
            if (menstrualServiceC == null) {
                f2b.g("MenstrualPredictHelper", "saveOvulationDay skip, menstrualService is null");
                return false;
            }
            if (algoCycleData.getOvulaDate() == 0) {
                f2b.o("MenstrualPredictHelper", "latest cycle has no ovulation, ovulaDate is 0");
                menstrualServiceC.U3(true);
                com.heytap.device.data.sporthealth.receive.x.f("action_menstrual_cycle_changed");
                return true;
            }
            menstrualServiceC.U3(false);
            ArrayList arrayList = new ArrayList();
            Ovulation ovulation = new Ovulation();
            String ssoid = bm.a().getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
            ovulation.setSsoid(ssoid);
            String strQ = jz0.n().q();
            Intrinsics.checkNotNullExpressionValue(strQ, "getConnectedMac(...)");
            ovulation.setDataClient(strQ);
            ovulation.setOvulaBeginDate(z45.s(z45.t(algoCycleData.getOvulaBeginDate() * 1000)));
            ovulation.setOvulaEndDate(z45.s(z45.t(algoCycleData.getOvulaEndDate() * 1000)));
            ovulation.setOvulaDate(z45.s(z45.t(algoCycleData.getOvulaDate() * 1000)));
            ovulation.setOvulationPreType(algoCycleData.getOvulationPreType());
            ovulation.setOvulaDateAlgorTime(algoCycleData.getModifiedTime() * 1000);
            ovulation.setDisplay(1);
            arrayList.add(ovulation);
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1082);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            if (u8mVar.a()) {
                com.heytap.device.data.sporthealth.receive.x.f("action_menstrual_cycle_changed");
            } else {
                f2b.o("MenstrualPredictHelper", "save OvulationDay data save fail, data size=" + arrayList.size());
            }
            return u8mVar.a();
        }

        @JvmStatic
        public final void f() {
            MessageEvent messageEvent = new MessageEvent(5, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_PERIOD_DATA_VALUE, null);
            f2b.o("MenstrualPredictHelper", "start sync menstrual cycle predictive data");
            jz0.n().B(messageEvent, new kjc() { // from class: com.oplus.aiunit.vision.zwb
                @Override // com.oplus.aiunit.vision.kjc
                public final void a(kjc.a aVar) {
                    bxb.Companion.g(aVar);
                }
            });
        }

        public final void i(MenstrualCycle$AlgoCycleData data) {
            MenstrualCyclePredictiveBean menstrualCyclePredictiveBean = new MenstrualCyclePredictiveBean(0L, 0, 0, null, 15, null);
            ArrayList arrayList = new ArrayList();
            int algorCycleDur = data.getAlgorCycleDur();
            menstrualCyclePredictiveBean.setAlgorCycleDays(data.getAlgorCycleDur());
            menstrualCyclePredictiveBean.setAlgorPeriodDays(data.getAlgorPeriodDur());
            menstrualCyclePredictiveBean.setModifiedTime(data.getModifiedTime() * 1000);
            List<MenstrualCycle$PredictCycleData> predictCycleListList = data.getPredictCycleListList();
            Intrinsics.checkNotNullExpressionValue(predictCycleListList, "getPredictCycleListList(...)");
            for (MenstrualCycle$PredictCycleData menstrualCycle$PredictCycleData : predictCycleListList) {
                MenstrualCyclePredictiveItemBean menstrualCyclePredictiveItemBean = new MenstrualCyclePredictiveItemBean(0L, 0L, 0L, 0L, 0L, 0L, 0L, 127, null);
                menstrualCyclePredictiveItemBean.setCycleStartDate(menstrualCycle$PredictCycleData.getCycleFirstDate() * 1000);
                LocalDate localDatePlusDays = z45.t(menstrualCycle$PredictCycleData.getCycleFirstDate() * 1000).plusDays(algorCycleDur);
                Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
                menstrualCyclePredictiveItemBean.setCycleEndDate(z45.x(localDatePlusDays));
                menstrualCyclePredictiveItemBean.setPeriodStartDate(menstrualCycle$PredictCycleData.getCycleFirstDate() * 1000);
                menstrualCyclePredictiveItemBean.setPeriodEndDate(menstrualCycle$PredictCycleData.getCycleEndDate() * 1000);
                menstrualCyclePredictiveItemBean.setOvulationStartDate(menstrualCycle$PredictCycleData.getOvulaBeginDate() * 1000);
                menstrualCyclePredictiveItemBean.setOvulationEndDate(menstrualCycle$PredictCycleData.getOvulaEndDate() * 1000);
                menstrualCyclePredictiveItemBean.setOvulationDay(menstrualCycle$PredictCycleData.getOvulaDate() * 1000);
                arrayList.add(menstrualCyclePredictiveItemBean);
            }
            menstrualCyclePredictiveBean.getCycleList().addAll(arrayList);
            MenstrualService menstrualServiceC = c();
            if (menstrualServiceC == null) {
                f2b.g("MenstrualPredictHelper", "updateMenstrualCyclePredictiveData skip, menstrualService is null");
            } else {
                menstrualServiceC.m1(menstrualCyclePredictiveBean);
            }
        }

        public Companion() {
        }
    }

    static {
        ExecutorService executorServiceE = iw8.e("Menstrual");
        Intrinsics.checkNotNullExpressionValue(executorServiceE, "newSingleThreadExecutor(...)");
        b = executorServiceE;
    }

    @JvmStatic
    public static final void b(int i) {
        INSTANCE.d(i);
    }

    @JvmStatic
    public static final void c() {
        INSTANCE.f();
    }
}
