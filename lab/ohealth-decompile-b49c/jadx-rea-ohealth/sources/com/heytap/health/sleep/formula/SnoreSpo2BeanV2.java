package com.heytap.health.sleep.formula;

import android.text.format.DateFormat;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.heytap.databaseengine.model.HealthOriginData;
import com.heytap.health.sleep.formula.formula.OsaSpo2Bean;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes11.dex */
public class SnoreSpo2BeanV2 extends OsaSpo2Bean {
    private static final String TAG = "SnoreSpo2";
    private long firstDataTime;
    private long lastDataTime;
    private String mac;

    public SnoreSpo2BeanV2(long j, long j2, List<HealthOriginData> list) throws NumberFormatException {
        int i;
        long j3 = j2;
        long j4 = 0;
        this.firstDataTime = 0L;
        f2b.o(TAG, "sleep range:" + i55.a(j, "yyyy-MM-dd HH:mm:ss") + "/endTime:" + i55.a(j3, "yyyy-MM-dd HH:mm:ss"));
        ArrayList arrayList = new ArrayList();
        long j5 = 0L;
        long j6 = 0L;
        for (HealthOriginData healthOriginData : list) {
            long j7 = j4;
            f2b.c(TAG, "raw spo2 time:" + i55.a(healthOriginData.getStartTimestamp(), "yyyy-MM-dd HH:mm:ss") + "/endTime:" + i55.a(healthOriginData.getEndTimestamp(), "yyyy-MM-dd HH:mm:ss"));
            if (healthOriginData.getEndTimestamp() >= j && healthOriginData.getStartTimestamp() <= j3) {
                this.mac = healthOriginData.getDeviceUniqueId();
                String data = healthOriginData.getData();
                if (data != null && data.length() > 0) {
                    String[] strArrSplit = data.split(Consistents.CONTACT_DOS);
                    int i2 = Integer.parseInt(strArrSplit[0]);
                    long startTimestamp = healthOriginData.getStartTimestamp();
                    if (arrayList.size() <= 0 || startTimestamp <= j5 || startTimestamp < j || startTimestamp >= j3) {
                        i = i2;
                    } else {
                        i = i2;
                        int i3 = ((int) ((startTimestamp - j5) / 1000)) - 1;
                        for (int i4 = 0; i4 < i3; i4++) {
                            arrayList.add((short) 0);
                            j6 = j6 == j7 ? startTimestamp : j6 + 1000;
                        }
                    }
                    int i5 = i + 1;
                    while (i5 <= strArrSplit.length - 1) {
                        int i6 = Integer.parseInt(strArrSplit[i5]);
                        int i7 = Integer.parseInt(strArrSplit[i5 + 1]);
                        String[] strArr = strArrSplit;
                        int i8 = Integer.parseInt(strArrSplit[i5 + 2]);
                        long j8 = startTimestamp + (i8 * 1000);
                        if (j8 > j5 && j8 >= j && j8 < j2) {
                            int i9 = i8 - 1;
                            if (arrayList.size() > 0) {
                                for (int i10 = 0; i10 < i9; i10++) {
                                    if (j6 < j8 - 1 && j6 > j && j6 < j2 - 2) {
                                        arrayList.add((short) 0);
                                        j6 = j6 == j7 ? j8 : j6 + 1000;
                                    }
                                }
                            }
                            if (i6 > 69) {
                                arrayList.add(Short.valueOf((short) (((byte) ((((byte) (i7 >> 4)) == 0 ? 1 : 0) << 2)) | ((byte) (((byte) (i7 << 4)) >> 4)) | ((i6 - 69) << 3))));
                                j6 = j6 == j7 ? j8 : j6 + 1000;
                                if (this.firstDataTime <= j7) {
                                    this.firstDataTime = j8;
                                }
                            } else if (arrayList.size() > 0) {
                                arrayList.add((short) 0);
                                if (j6 == j7) {
                                    j5 = j8;
                                    j6 = j5;
                                } else {
                                    j6 += 1000;
                                }
                            }
                            j5 = j8;
                        }
                        i5 += i;
                        startTimestamp = j8;
                        strArrSplit = strArr;
                    }
                }
            }
            j3 = j2;
            j4 = j7;
        }
        long j9 = j4;
        long j10 = this.firstDataTime;
        if (j10 > j9) {
            this.lastDataTime = j10 + ((arrayList.size() - 1) * 1000);
            this.spo2StartUnix = this.firstDataTime / 1000;
            this.spo2Buffs = new short[arrayList.size()];
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                this.spo2Buffs[i11] = ((Short) arrayList.get(i11)).shortValue();
            }
            this.spo2BuffLen = arrayList.size();
            f2b.o(TAG, "result:" + toString());
            f2b.c(TAG, "array result:" + Arrays.toString(this.spo2Buffs));
        }
    }

    private String getStr(int i) {
        return Integer.toBinaryString((i & 255) + 256).substring(1);
    }

    public long getFirstDataTime() {
        return this.firstDataTime;
    }

    public long getLastDataTime() {
        return this.lastDataTime;
    }

    public String getMac() {
        return this.mac;
    }

    public boolean isEmpty() {
        return this.spo2StartUnix <= 0 || this.spo2Buffs == null || this.spo2BuffLen <= 0;
    }

    public void setFirstDataTime(long j) {
        this.firstDataTime = j;
    }

    public void setLastDataTime(long j) {
        this.lastDataTime = j;
    }

    @NonNull
    public String toString() {
        return "SnoreSpo2Bean{, firstDataTime=" + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", this.firstDataTime)) + ", lastDataTime=" + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", this.lastDataTime)) + ", spo2BuffLen=" + this.spo2BuffLen + AbstractJsonLexerKt.END_OBJ;
    }
}
