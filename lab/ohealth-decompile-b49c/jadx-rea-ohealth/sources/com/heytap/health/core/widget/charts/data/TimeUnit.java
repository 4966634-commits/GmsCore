package com.heytap.health.core.widget.charts.data;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

/* loaded from: classes10.dex */
public enum TimeUnit {
    ORIGINAL(1.0d),
    MSEL(500.0d),
    SECOND(1000.0d),
    MINUTE(60000.0d),
    HALF_AN_HOUR(1800000.0d),
    HOUR(3600000.0d),
    DAY(8.64E7d);

    private double unit;

    /* renamed from: com.heytap.health.core.widget.charts.data.TimeUnit$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$heytap$health$core$widget$charts$data$TimeUnit;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            $SwitchMap$com$heytap$health$core$widget$charts$data$TimeUnit = iArr;
            try {
                iArr[TimeUnit.ORIGINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$heytap$health$core$widget$charts$data$TimeUnit[TimeUnit.MSEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$heytap$health$core$widget$charts$data$TimeUnit[TimeUnit.SECOND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$heytap$health$core$widget$charts$data$TimeUnit[TimeUnit.MINUTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$heytap$health$core$widget$charts$data$TimeUnit[TimeUnit.HALF_AN_HOUR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$heytap$health$core$widget$charts$data$TimeUnit[TimeUnit.HOUR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$heytap$health$core$widget$charts$data$TimeUnit[TimeUnit.DAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    TimeUnit(double d) {
        this.unit = d;
    }

    public double getUnit() {
        return this.unit;
    }

    public double timeStampToUnitDouble(long j) {
        double epochMilli;
        double unit;
        switch (AnonymousClass1.$SwitchMap$com$heytap$health$core$widget$charts$data$TimeUnit[ordinal()]) {
            case 1:
                return j;
            case 2:
                epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                unit = getUnit();
                break;
            case 3:
                epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                unit = getUnit();
                break;
            case 4:
                epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                unit = getUnit();
                break;
            case 5:
                if (LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).getMinute() >= 30) {
                    epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).withMinute(30).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                    unit = getUnit();
                    break;
                } else {
                    epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                    unit = getUnit();
                    break;
                }
            case 6:
                epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                unit = getUnit();
                break;
            case 7:
                epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).withHour(0).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                unit = getUnit();
                break;
            default:
                throw new IllegalArgumentException();
        }
        return epochMilli / unit;
    }
}
