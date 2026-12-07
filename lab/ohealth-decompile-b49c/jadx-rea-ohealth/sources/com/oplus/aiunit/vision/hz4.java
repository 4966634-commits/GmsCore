package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.databaseengine.model.HeartRate;
import com.heytap.databaseengine.model.HeartRateDataStat;
import com.heytap.databaseengine.model.OneTimeSportStat;
import com.heytap.databaseengine.model.Sleep;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.SportRecord;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.databaseengine.model.proxy.BloodOxygenSaturationProxy;
import com.heytap.databaseengine.model.proxy.ECGRecordProxy;
import com.heytap.databaseengine.model.proxy.HeartRateDataStatProxy;
import com.heytap.databaseengine.model.proxy.HeartRateProxy;
import com.heytap.databaseengine.model.proxy.OneTimeSportStatProxy;
import com.heytap.databaseengine.model.proxy.SleepProxy;
import com.heytap.databaseengine.model.proxy.SportDataDetailProxy;
import com.heytap.databaseengine.model.proxy.SportDataStatProxy;
import com.heytap.databaseengine.model.proxy.SportDataStatProxyV2;
import com.heytap.databaseengine.model.proxy.SportRecordProxy;
import com.heytap.databaseengine.model.proxy.StressProxy;
import com.heytap.databaseengine.model.proxy.WeightBodyFatProxy;
import com.heytap.databaseengine.model.stress.Stress;
import com.heytap.databaseengine.model.weight.WeightBodyFat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class hz4 {
    public static int a;

    public static /* synthetic */ SportHealthData a(SportHealthData sportHealthData) {
        return new HeartRateProxy((HeartRate) sportHealthData);
    }

    public static /* synthetic */ SportHealthData b(SportHealthData sportHealthData) {
        return new SleepProxy((Sleep) sportHealthData);
    }

    public static /* synthetic */ SportHealthData c(SportHealthData sportHealthData) {
        return new SportDataDetailProxy((SportDataDetail) sportHealthData);
    }

    public static /* synthetic */ SportHealthData d(SportHealthData sportHealthData) {
        return new BloodOxygenSaturationProxy((BloodOxygenSaturation) sportHealthData);
    }

    public static /* synthetic */ SportHealthData e(SportHealthData sportHealthData) {
        return new HeartRateDataStatProxy((HeartRateDataStat) sportHealthData);
    }

    public static /* synthetic */ SportHealthData f(SportHealthData sportHealthData) {
        return new ECGRecordProxy((ECGRecord) sportHealthData);
    }

    public static /* synthetic */ SportHealthData g(SportHealthData sportHealthData) {
        return new OneTimeSportStatProxy((OneTimeSportStat) sportHealthData);
    }

    public static /* synthetic */ SportHealthData h(SportHealthData sportHealthData) {
        return a <= 1000800 ? new SportDataStatProxy((SportDataStat) sportHealthData) : new SportDataStatProxyV2((SportDataStat) sportHealthData);
    }

    public static /* synthetic */ SportHealthData i(SportHealthData sportHealthData) {
        return new SportRecordProxy((SportRecord) sportHealthData);
    }

    public static /* synthetic */ SportHealthData j(SportHealthData sportHealthData) {
        return new WeightBodyFatProxy((WeightBodyFat) sportHealthData);
    }

    public static /* synthetic */ SportHealthData k(SportHealthData sportHealthData) {
        return new StressProxy((Stress) sportHealthData);
    }

    public static int l(int i) {
        if (1 <= i && i <= 3) {
            return i;
        }
        if ((5 <= i && i <= 10) || i == 12 || i == 19) {
            return i;
        }
        if (31 > i || i > 37) {
            return 0;
        }
        return i;
    }

    public static <T> List<T> m(List<T> list, g98<T, T> g98Var) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(g98Var.apply(it.next()));
            }
            return arrayList;
        } catch (Throwable th) {
            km8.b("DataParseUtil", th.getMessage());
            return new ArrayList();
        }
    }

    public static List<SportHealthData> n(List<SportHealthData> list, int i) {
        if (i == 1005) {
            return m(list, new g98() { // from class: com.oplus.aiunit.vision.bz4
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return hz4.g((SportHealthData) obj);
                }
            });
        }
        if (i == 1012) {
            return m(list, new g98() { // from class: com.oplus.aiunit.vision.fz4
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return hz4.f((SportHealthData) obj);
                }
            });
        }
        if (i == 1014) {
            return m(list, new g98() { // from class: com.oplus.aiunit.vision.gz4
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return hz4.d((SportHealthData) obj);
                }
            });
        }
        if (i == 1017) {
            return m(list, new g98() { // from class: com.oplus.aiunit.vision.xy4
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return hz4.k((SportHealthData) obj);
                }
            });
        }
        if (i == 1021) {
            return m(list, new g98() { // from class: com.oplus.aiunit.vision.yy4
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return hz4.j((SportHealthData) obj);
                }
            });
        }
        switch (i) {
            case 1001:
                return m(list, new g98() { // from class: com.oplus.aiunit.vision.wy4
                    @Override // com.oplus.aiunit.vision.g98
                    public final Object apply(Object obj) {
                        return hz4.c((SportHealthData) obj);
                    }
                });
            case 1002:
                return m(list, new g98() { // from class: com.oplus.aiunit.vision.zy4
                    @Override // com.oplus.aiunit.vision.g98
                    public final Object apply(Object obj) {
                        return hz4.h((SportHealthData) obj);
                    }
                });
            case 1003:
                return m(list, new g98() { // from class: com.oplus.aiunit.vision.az4
                    @Override // com.oplus.aiunit.vision.g98
                    public final Object apply(Object obj) {
                        return hz4.i((SportHealthData) obj);
                    }
                });
            default:
                switch (i) {
                    case 1008:
                        return m(list, new g98() { // from class: com.oplus.aiunit.vision.cz4
                            @Override // com.oplus.aiunit.vision.g98
                            public final Object apply(Object obj) {
                                return hz4.a((SportHealthData) obj);
                            }
                        });
                    case 1009:
                        return m(list, new g98() { // from class: com.oplus.aiunit.vision.dz4
                            @Override // com.oplus.aiunit.vision.g98
                            public final Object apply(Object obj) {
                                return hz4.e((SportHealthData) obj);
                            }
                        });
                    case 1010:
                        return m(list, new g98() { // from class: com.oplus.aiunit.vision.ez4
                            @Override // com.oplus.aiunit.vision.g98
                            public final Object apply(Object obj) {
                                return hz4.b((SportHealthData) obj);
                            }
                        });
                    default:
                        return new ArrayList();
                }
        }
    }
}
