package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.db.table.DBPhysicalFitness;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullPhysicalFitRspBean;
import com.heytap.databaseengineservice.sync.syncdata.physicalfitness.StaminaParam;
import com.oplus.aiunit.vision.qq9;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes8.dex */
public class w9m {
    public static final List<Integer> g = Arrays.asList(16, 15, 14, 13, 18, 17, 22, 127);
    public static final List<String> h = Arrays.asList("Watch", "WATCH2", "WATCH_GT");
    public final yje b;
    public final dhd c;
    public final o89 d;
    public final u6o e;
    public final String a = qm.a.b();
    public final vje f = (vje) q42.syncCloudEncrypt.T(vje.class);

    public class a extends um4<PullPhysicalFitRspBean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void a(DBBaseResponse dBBaseResponse) {
            super.a(dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncPhysicalFitness", str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PullPhysicalFitRspBean pullPhysicalFitRspBean) throws NumberFormatException {
            wm4.a("SyncPhysicalFitness", "pullPhysicalFitByClientId onSuccess");
            w9m.this.e(pullPhysicalFitRspBean);
            w9m.this.f();
        }
    }

    public w9m() {
        AppDatabase appDatabaseM = AppDatabase.M(q42.common.c());
        this.b = appDatabaseM.k0();
        this.c = appDatabaseM.S0();
        this.d = appDatabaseM.Z();
        this.e = appDatabaseM.h1();
    }

    public final List<String> b() {
        return this.b.g(this.a);
    }

    public void c() {
        wm4.c("SyncPhysicalFitness", "pullDataFromCloud begin!");
        List<String> listB = b();
        wm4.a("SyncPhysicalFitness", "pullDataFromCloud clientIds: " + listB);
        if (l80.b(listB)) {
            wm4.c("SyncPhysicalFitness", "pullDataFromCloud haven't value data");
            return;
        }
        for (String str : listB) {
            wm4.a("SyncPhysicalFitness", "clientId: " + str);
            d(str);
        }
    }

    public final void d(String str) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("clientDataId", str);
        this.f.a(jsonObject).subscribe(new a());
    }

    public final void e(PullPhysicalFitRspBean pullPhysicalFitRspBean) throws NumberFormatException {
        wm4.c("SyncPhysicalFitness", "saveDownloadData enter!");
        wm4.a("SyncPhysicalFitness", "saveDownloadData body: " + pullPhysicalFitRspBean.toString());
        String clientDataId = pullPhysicalFitRspBean.getClientDataId();
        DBPhysicalFitness dBPhysicalFitnessC = this.b.c(this.a);
        DBPhysicalFitness dBPhysicalFitnessE = this.b.e(this.a, clientDataId);
        dBPhysicalFitnessE.setTypeId(pullPhysicalFitRspBean.getTypeId());
        if (TextUtils.isEmpty(pullPhysicalFitRspBean.getStaminaLevel()) || pullPhysicalFitRspBean.getStaminaLevel().equals("-1.00")) {
            TrackMetaData trackMetaData = (TrackMetaData) nk8.a(this.c.y(clientDataId).get(0).getMetaData(), TrackMetaData.class);
            if (trackMetaData != null) {
                wm4.d("SyncPhysicalFitness", "metadata is null");
                RunExtra runExtra = (RunExtra) nk8.a(trackMetaData.getRunExtra(), RunExtra.class);
                if (runExtra != null) {
                    float staminaLevel = runExtra.getStaminaLevel();
                    dBPhysicalFitnessE.setHeytapLevel(staminaLevel);
                    dBPhysicalFitnessE.setStaminaLevel(zg8.b(staminaLevel));
                }
            }
        } else {
            float f = Float.parseFloat(pullPhysicalFitRspBean.getStaminaLevel());
            dBPhysicalFitnessE.setStaminaLevel(f);
            float fFloatValue = new BigDecimal(String.valueOf(zg8.a(f))).setScale(1, RoundingMode.DOWN).floatValue();
            wm4.a("SyncPhysicalFitness", "heytapStaminaLevel = " + fFloatValue);
            dBPhysicalFitnessE.setHeytapLevel(fFloatValue);
        }
        if (!TextUtils.isEmpty(pullPhysicalFitRspBean.getAerobicLevel())) {
            dBPhysicalFitnessE.setAerobicLevel(Float.parseFloat(pullPhysicalFitRspBean.getAerobicLevel()));
        }
        if (!TextUtils.isEmpty(pullPhysicalFitRspBean.getAnaerobicLevel())) {
            dBPhysicalFitnessE.setAnaerobicLevel(Float.parseFloat(pullPhysicalFitRspBean.getAnaerobicLevel()));
        }
        if (!TextUtils.isEmpty(pullPhysicalFitRspBean.getUserWorkoutId())) {
            dBPhysicalFitnessE.setUserWorkoutId(Integer.parseInt(pullPhysicalFitRspBean.getUserWorkoutId()));
        }
        dBPhysicalFitnessE.setHeartRateMax(pullPhysicalFitRspBean.getHeartRateMax());
        dBPhysicalFitnessE.setHeartRateMin(pullPhysicalFitRspBean.getHeartRateMin());
        dBPhysicalFitnessE.setHeartRateAvg(pullPhysicalFitRspBean.getHeartRateAvg());
        if (!TextUtils.isEmpty(pullPhysicalFitRspBean.getStaminaAerobicMaxUse())) {
            dBPhysicalFitnessE.setStaminaAerobicMaxUse(Integer.parseInt(pullPhysicalFitRspBean.getStaminaAerobicMaxUse()));
        }
        if (!TextUtils.isEmpty(pullPhysicalFitRspBean.getStaminaEnd())) {
            dBPhysicalFitnessE.setStaminaEnd(Integer.parseInt(pullPhysicalFitRspBean.getStaminaEnd()));
        }
        if (!TextUtils.isEmpty(pullPhysicalFitRspBean.getStaminaAerobicEnd())) {
            dBPhysicalFitnessE.setStaminaAerobicEnd(Integer.parseInt(pullPhysicalFitRspBean.getStaminaAerobicEnd()));
        }
        if (!TextUtils.isEmpty(pullPhysicalFitRspBean.getVo2Max())) {
            dBPhysicalFitnessE.setVo2Max(Float.parseFloat(pullPhysicalFitRspBean.getVo2Max()));
        }
        dBPhysicalFitnessE.setDistanceKmMax(zg8.c(dBPhysicalFitnessE.getStaminaLevel()));
        if (!TextUtils.isEmpty(pullPhysicalFitRspBean.getTrainingEffectAerobic())) {
            dBPhysicalFitnessE.setTrainingEffectAerobic(Float.parseFloat(pullPhysicalFitRspBean.getTrainingEffectAerobic()));
        }
        if (dBPhysicalFitnessC != null) {
            float fFloatValue2 = new BigDecimal(String.valueOf(dBPhysicalFitnessE.getHeytapLevel())).subtract(new BigDecimal(String.valueOf(dBPhysicalFitnessC.getHeytapLevel()))).floatValue();
            wm4.a("SyncPhysicalFitness", "staminaChange = " + fFloatValue2);
            dBPhysicalFitnessE.setStaminaChange(fFloatValue2);
        }
        dBPhysicalFitnessE.setWorkoutStatus(1);
        this.b.f(dBPhysicalFitnessE);
    }

    public void f() {
        int endTimestamp;
        long endTimestamp2;
        SportMetaData sportMetaData;
        DBOneTimeSport dBOneTimeSportX = this.c.x(this.a, g, h, 1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (dBOneTimeSportX != null) {
            sportMetaData = (SportMetaData) nk8.a(dBOneTimeSportX.getMetaData(), SportMetaData.class);
            endTimestamp2 = dBOneTimeSportX.getEndTimestamp();
            endTimestamp = (int) (dBOneTimeSportX.getEndTimestamp() / 1000);
        } else {
            endTimestamp = 0;
            endTimestamp2 = jCurrentTimeMillis;
            sportMetaData = null;
        }
        g(endTimestamp2, sportMetaData != null ? (RunExtra) nk8.a(sportMetaData.getRunExtra(), RunExtra.class) : null, endTimestamp);
    }

    public final void g(long j, RunExtra runExtra, int i) {
        StaminaParam staminaParam = new StaminaParam();
        staminaParam.setStaminaLevel(-1.0f);
        staminaParam.setCheckSum("]CXUA]CZTAZ^YC]]A[^C]]A\\XZZ\\YC_]A]C]]]]A]C]]]]A]C]]]]V_A_C^A_CYA_CZA_CTA^A^C_A^C[AYAYC\\AYC_A@TTTA@TTTA@TTTA@TTTA@TTTV\\U^CXA\\TZCXA_\\\\C^A_\\XCZA__\\C^A__YC_A__ZCUA_^^C_A_Y_CXA_XUC_A_[UCXA@TTTA@TTTA@TTTA@TTTA@TTTVZYA\\_TA\\^ZA\\XZA\\ZUA\\UZA\\T[A@TTTA@TTTA@TTTA@TTTA@TTTA@TTTA@TTTA@TTTA@TTTV]A[C_AZC\\ATCXA\\\\CUA\\^C^A\\[C\\V@\\A@\\A@\\A@\\A]V\\\\CUX");
        staminaParam.setAerobicPtc(100.0f);
        staminaParam.setAnaerobicPtc(100.0f);
        if (runExtra != null) {
            if (runExtra.getStaminaLevel() > 0.0f) {
                staminaParam.setStaminaLevel(zg8.b(runExtra.getStaminaLevel()));
            } else {
                staminaParam.setStaminaLevel(27.0f);
            }
            if (runExtra.getStamina() > 0) {
                long jMax = Math.max(runExtra.getRecoveryTime(), 1);
                int stamina = (int) (((100 - runExtra.getStamina()) * Math.min(jMax, (System.currentTimeMillis() - j) / 1000)) / jMax);
                staminaParam.setAerobicPtc(runExtra.getStamina() + stamina);
                staminaParam.setAnaerobicPtc(runExtra.getStamina() + stamina);
            }
        }
        int iN = this.d.n(this.a, 30);
        if (iN <= 10) {
            iN = "M".equals(this.e.query(this.a).getSex()) ? 71 : 74;
        } else if (iN >= 100) {
            iN = 99;
        }
        staminaParam.setMaxHeartRate(Math.max(this.d.o(this.a, 1), 100));
        staminaParam.setRestHr(iN);
        DBPhysicalFitness dBPhysicalFitnessD = this.b.d(this.a);
        staminaParam.setVo2Max(dBPhysicalFitnessD != null ? dBPhysicalFitnessD.getVo2Max() : 0.0f);
        staminaParam.setTrainingDetailList(new ArrayList());
        staminaParam.setLastWorkoutTime(i);
        String strG = nk8.g(staminaParam);
        wm4.a("SyncPhysicalFitness", "staminaParam: " + strG);
        z12.o(q42.common.c(), strG, "StaminaParmCourier");
        qq9.c cVar = q42.spData;
        cVar.s(cVar.l(), System.currentTimeMillis());
    }
}
