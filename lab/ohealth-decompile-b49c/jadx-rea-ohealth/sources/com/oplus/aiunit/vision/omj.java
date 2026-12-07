package com.oplus.aiunit.vision;

import android.text.format.DateFormat;
import androidx.annotation.NonNull;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.databaseengine.model.snore.SnoreDbBuff;
import com.heytap.databaseengine.model.snore.SnoreDbFileInfo;
import com.heytap.databaseengine.model.snore.TypicalFragmentBean;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class omj {
    public final String a = "SnoreFrgTransform";

    public List<ykj> a(long j, @NonNull List<TypicalFragmentBean> list, List<BloodOxygenSaturation> list2, List<SnoreDbBuff> list3, List<SnoreDbFileInfo> list4) {
        omj omjVar;
        ir0 ir0VarF;
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            TypicalFragmentBean typicalFragmentBean = list.get(i);
            ykj ykjVar = new ykj();
            ykjVar.v(typicalFragmentBean.getMode());
            if (typicalFragmentBean.getMode() == 0 || typicalFragmentBean.getMode() == 1) {
                ykjVar.A(j + (typicalFragmentBean.getSpo2BeginTime() * 1000));
                ykjVar.s(j + (typicalFragmentBean.getSpo2EndTime() * 1000));
                omjVar = this;
                omjVar.d(ykjVar, j, typicalFragmentBean, list2);
            } else {
                omjVar = this;
            }
            if (typicalFragmentBean.getMode() != 0) {
                long snoreBeginUnix = typicalFragmentBean.getSnoreBeginUnix();
                long snoreEndUnix = typicalFragmentBean.getSnoreEndUnix();
                if (ykjVar.o() == 0 || ykjVar.o() > snoreBeginUnix) {
                    ykjVar.A(snoreBeginUnix);
                }
                if (ykjVar.e() == 0 || ykjVar.e() < snoreEndUnix) {
                    ykjVar.s(snoreEndUnix);
                }
                omjVar.b(ykjVar, typicalFragmentBean, list3);
                SnoreDbFileInfo snoreDbFileInfoC = omjVar.c(typicalFragmentBean, list4);
                ykjVar.x(snoreDbFileInfoC);
                if (snoreDbFileInfoC != null && (ir0VarF = sr0.f(snoreDbFileInfoC.getFilePath())) != null) {
                    ir0VarF.t(snoreDbFileInfoC.getSnoreDbStartTimestamp() / 1000);
                    ir0VarF.p(snoreDbFileInfoC.getSnoreDbEndTimestamp() / 1000);
                    ir0VarF.o(snoreDbFileInfoC.getClientFileId());
                    ykjVar.q(ir0VarF);
                }
            }
            arrayList.add(ykjVar);
        }
        return arrayList;
    }

    public final void b(@NonNull ykj ykjVar, TypicalFragmentBean typicalFragmentBean, List<SnoreDbBuff> list) {
        ArrayList arrayList = new ArrayList();
        long snoreBeginUnix = typicalFragmentBean.getSnoreBeginUnix();
        long snoreEndUnix = typicalFragmentBean.getSnoreEndUnix();
        f2b.o("SnoreFrgTransform", "buildDbBuffs: ,snoreStartTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", snoreBeginUnix)) + ",snoreEndTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", snoreEndUnix)) + ",size:" + list.size());
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        for (int i = 0; i < list.size(); i++) {
            SnoreDbBuff snoreDbBuff = list.get(i);
            if (snoreDbBuff.getUtcTimestamp() < snoreBeginUnix || snoreDbBuff.getUtcTimestamp() > snoreEndUnix) {
                if (snoreDbBuff.getUtcTimestamp() > snoreEndUnix) {
                    break;
                }
            } else {
                TimeStampedData timeStampedData = new TimeStampedData();
                timeStampedData.setTimestamp(snoreDbBuff.getUtcTimestamp());
                timeStampedData.setY(snoreDbBuff.getSecondDBValue());
                arrayList.add(timeStampedData);
                if (snoreDbBuff.getSecondDBValue() > fFloatValue) {
                    fFloatValue = snoreDbBuff.getSecondDBValue();
                }
                if (snoreDbBuff.getSecondDBValue() < fFloatValue2 || fFloatValue2 == 0.0f) {
                    fFloatValue2 = snoreDbBuff.getSecondDBValue();
                }
            }
        }
        if (rzn.a(typicalFragmentBean.getSnoreMaxDb(), 0.0f) > 0.0f) {
            fFloatValue = typicalFragmentBean.getSnoreMaxDb().floatValue();
        }
        if (rzn.a(typicalFragmentBean.getSnoreMinDb(), 0.0f) > 0.0f) {
            fFloatValue2 = typicalFragmentBean.getSnoreMinDb().floatValue();
        }
        ykjVar.y(typicalFragmentBean.getSnoreNum());
        ykjVar.t(BigDecimal.valueOf(fFloatValue).setScale(1, 4).floatValue());
        ykjVar.u(BigDecimal.valueOf(fFloatValue2).setScale(1, 4).floatValue());
        ykjVar.w(arrayList);
        f2b.o("SnoreFrgTransform", "buildDbBuffs result:" + arrayList.size());
    }

    public final SnoreDbFileInfo c(TypicalFragmentBean typicalFragmentBean, List<SnoreDbFileInfo> list) {
        long snoreBeginUnix = typicalFragmentBean.getSnoreBeginUnix();
        long snoreEndUnix = typicalFragmentBean.getSnoreEndUnix();
        f2b.o("SnoreFrgTransform", "buildDbFile: ,snoreStartTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", snoreBeginUnix)) + "/" + snoreBeginUnix + ",snoreEndTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", snoreEndUnix)) + "/" + snoreEndUnix + ",size:" + list.size());
        for (SnoreDbFileInfo snoreDbFileInfo : list) {
            if (snoreDbFileInfo.getSnoreDbStartTimestamp() >= snoreBeginUnix && snoreDbFileInfo.getSnoreDbEndTimestamp() <= snoreEndUnix) {
                f2b.c("SnoreFrgTransform", "item:" + snoreDbFileInfo.toString());
                return snoreDbFileInfo;
            }
        }
        f2b.g("SnoreFrgTransform", "buildDbFile result is null !");
        return null;
    }

    public final void d(@NonNull ykj ykjVar, long j, TypicalFragmentBean typicalFragmentBean, List<BloodOxygenSaturation> list) {
        ArrayList arrayList = new ArrayList();
        long spo2BeginTime = (typicalFragmentBean.getSpo2BeginTime() * 1000) + j;
        long spo2EndTime = (typicalFragmentBean.getSpo2EndTime() * 1000) + j;
        f2b.o("SnoreFrgTransform", "buildSpo2: ,spo2StartTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", spo2BeginTime)) + ",spo2EndTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", spo2EndTime)) + ",firstSpo2Time: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", j)) + ",size:" + list.size());
        int bloodOxygenSaturationValue = 0;
        for (int i = 0; i < list.size(); i++) {
            BloodOxygenSaturation bloodOxygenSaturation = list.get(i);
            if (bloodOxygenSaturation.getDataCreatedTimestamp() < spo2BeginTime || bloodOxygenSaturation.getDataCreatedTimestamp() > spo2EndTime) {
                if (bloodOxygenSaturation.getDataCreatedTimestamp() > spo2EndTime) {
                    break;
                }
            } else {
                TimeStampedData timeStampedData = new TimeStampedData();
                timeStampedData.setTimestamp(bloodOxygenSaturation.getDataCreatedTimestamp());
                timeStampedData.setY(bloodOxygenSaturation.getBloodOxygenSaturationValue());
                arrayList.add(timeStampedData);
                bloodOxygenSaturationValue += bloodOxygenSaturation.getBloodOxygenSaturationValue();
            }
        }
        f2b.o("SnoreFrgTransform", "buildSpo2 result:" + arrayList.size());
        ykjVar.z(arrayList);
        if (bloodOxygenSaturationValue <= 0 || arrayList.size() == 0) {
            ykjVar.r(0);
        } else {
            ykjVar.r(bloodOxygenSaturationValue / arrayList.size());
        }
    }
}
