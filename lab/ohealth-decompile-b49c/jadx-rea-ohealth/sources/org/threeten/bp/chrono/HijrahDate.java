package org.threeten.bp.chrono;

import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.health.protocol.familydevice.FamilyDeviceProto$SID;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.a5n;
import com.oplus.aiunit.vision.b5n;
import com.oplus.aiunit.vision.c5n;
import com.oplus.aiunit.vision.e5n;
import com.oplus.aiunit.vision.f5n;
import com.oplus.aiunit.vision.i5n;
import com.oplus.aiunit.vision.oha;
import com.oplus.aiunit.vision.q63;
import com.oplus.aiunit.vision.r63;
import java.io.BufferedReader;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.text.ParseException;
import java.util.HashMap;
import java.util.StringTokenizer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.threeten.bp.Clock;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.DayOfWeek;
import org.threeten.bp.LocalDate;
import org.threeten.bp.LocalTime;
import org.threeten.bp.ZoneId;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.bp.temporal.ValueRange;

/* loaded from: classes6.dex */
public final class HijrahDate extends ChronoDateImpl<HijrahDate> implements Serializable {
    private static final Long[] ADJUSTED_CYCLES;
    private static final HashMap<Integer, Integer[]> ADJUSTED_CYCLE_YEARS;
    private static final Integer[] ADJUSTED_LEAST_MAX_VALUES;
    private static final Integer[] ADJUSTED_MAX_VALUES;
    private static final Integer[] ADJUSTED_MIN_VALUES;
    private static final HashMap<Integer, Integer[]> ADJUSTED_MONTH_DAYS;
    private static final HashMap<Integer, Integer[]> ADJUSTED_MONTH_LENGTHS;
    private static final int[] CYCLEYEAR_START_DATE;
    private static final String DEFAULT_CONFIG_FILENAME = "hijrah_deviation.cfg";
    private static final String DEFAULT_CONFIG_PATH;
    private static final Integer[] DEFAULT_CYCLE_YEARS;
    private static final Integer[] DEFAULT_LEAP_MONTH_DAYS;
    private static final Integer[] DEFAULT_LEAP_MONTH_LENGTHS;
    private static final Integer[] DEFAULT_MONTH_DAYS;
    private static final Integer[] DEFAULT_MONTH_LENGTHS;
    private static final char FILE_SEP;
    private static final int HIJRAH_JAN_1_1_GREGORIAN_DAY = -492148;
    private static final int[] LEAP_MONTH_LENGTH;
    private static final int[] LEAP_NUM_DAYS;
    private static final int[] LEAST_MAX_VALUES;
    private static final int MAX_ADJUSTED_CYCLE = 334;
    private static final int[] MAX_VALUES;
    public static final int MAX_VALUE_OF_ERA = 9999;
    private static final int[] MIN_VALUES;
    public static final int MIN_VALUE_OF_ERA = 1;
    private static final int[] MONTH_LENGTH;
    private static final int[] NUM_DAYS;
    private static final String PATH_SEP;
    private static final int POSITION_DAY_OF_MONTH = 5;
    private static final int POSITION_DAY_OF_YEAR = 6;
    private static final long serialVersionUID = -5207853542612002020L;
    private final transient int dayOfMonth;
    private final transient DayOfWeek dayOfWeek;
    private final transient int dayOfYear;
    private final transient HijrahEra era;
    private final long gregorianEpochDay;
    private final transient boolean isLeapYear;
    private final transient int monthOfYear;
    private final transient int yearOfEra;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ChronoField.values().length];
            a = iArr;
            try {
                iArr[ChronoField.DAY_OF_MONTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ChronoField.DAY_OF_YEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ChronoField.ALIGNED_WEEK_OF_MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ChronoField.YEAR_OF_ERA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ChronoField.DAY_OF_WEEK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ChronoField.EPOCH_DAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ChronoField.ALIGNED_WEEK_OF_YEAR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ChronoField.MONTH_OF_YEAR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[ChronoField.YEAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[ChronoField.ERA.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        int i = 0;
        int[] iArr = {0, 30, 59, 89, 118, Opcodes.LCMP, 177, 207, FitnessProto$FitnessCmdId.CMD_SUNLIGHT_DETAIL_VALUE, FamilyDeviceProto$SID.SID_FAMILY_DEVICE_VALUE, 295, 325};
        NUM_DAYS = iArr;
        LEAP_NUM_DAYS = new int[]{0, 30, 59, 89, 118, Opcodes.LCMP, 177, 207, FitnessProto$FitnessCmdId.CMD_SUNLIGHT_DETAIL_VALUE, FamilyDeviceProto$SID.SID_FAMILY_DEVICE_VALUE, 295, 325};
        MONTH_LENGTH = new int[]{30, 29, 30, 29, 30, 29, 30, 29, 30, 29, 30, 29};
        LEAP_MONTH_LENGTH = new int[]{30, 29, 30, 29, 30, 29, 30, 29, 30, 29, 30, 30};
        MIN_VALUES = new int[]{0, 1, 0, 1, 0, 1, 1};
        LEAST_MAX_VALUES = new int[]{1, 9999, 11, 51, 5, 29, 354};
        MAX_VALUES = new int[]{1, 9999, 11, 52, 6, 30, 355};
        CYCLEYEAR_START_DATE = new int[]{0, 354, 709, 1063, 1417, 1772, 2126, 2481, 2835, 3189, 3544, 3898, 4252, 4607, 4961, 5315, 5670, 6024, 6379, 6733, 7087, 7442, 7796, 8150, 8505, 8859, 9214, 9568, 9922, 10277};
        char c = File.separatorChar;
        FILE_SEP = c;
        PATH_SEP = File.pathSeparator;
        DEFAULT_CONFIG_PATH = "org" + c + "threeten" + c + "bp" + c + "chrono";
        ADJUSTED_MONTH_DAYS = new HashMap<>();
        ADJUSTED_MONTH_LENGTHS = new HashMap<>();
        ADJUSTED_CYCLE_YEARS = new HashMap<>();
        DEFAULT_MONTH_DAYS = new Integer[iArr.length];
        int i2 = 0;
        while (true) {
            int[] iArr2 = NUM_DAYS;
            if (i2 >= iArr2.length) {
                break;
            }
            DEFAULT_MONTH_DAYS[i2] = Integer.valueOf(iArr2[i2]);
            i2++;
        }
        DEFAULT_LEAP_MONTH_DAYS = new Integer[LEAP_NUM_DAYS.length];
        int i3 = 0;
        while (true) {
            int[] iArr3 = LEAP_NUM_DAYS;
            if (i3 >= iArr3.length) {
                break;
            }
            DEFAULT_LEAP_MONTH_DAYS[i3] = Integer.valueOf(iArr3[i3]);
            i3++;
        }
        DEFAULT_MONTH_LENGTHS = new Integer[MONTH_LENGTH.length];
        int i4 = 0;
        while (true) {
            int[] iArr4 = MONTH_LENGTH;
            if (i4 >= iArr4.length) {
                break;
            }
            DEFAULT_MONTH_LENGTHS[i4] = Integer.valueOf(iArr4[i4]);
            i4++;
        }
        DEFAULT_LEAP_MONTH_LENGTHS = new Integer[LEAP_MONTH_LENGTH.length];
        int i5 = 0;
        while (true) {
            int[] iArr5 = LEAP_MONTH_LENGTH;
            if (i5 >= iArr5.length) {
                break;
            }
            DEFAULT_LEAP_MONTH_LENGTHS[i5] = Integer.valueOf(iArr5[i5]);
            i5++;
        }
        DEFAULT_CYCLE_YEARS = new Integer[CYCLEYEAR_START_DATE.length];
        int i6 = 0;
        while (true) {
            int[] iArr6 = CYCLEYEAR_START_DATE;
            if (i6 >= iArr6.length) {
                break;
            }
            DEFAULT_CYCLE_YEARS[i6] = Integer.valueOf(iArr6[i6]);
            i6++;
        }
        ADJUSTED_CYCLES = new Long[MAX_ADJUSTED_CYCLE];
        int i7 = 0;
        while (true) {
            Long[] lArr = ADJUSTED_CYCLES;
            if (i7 >= lArr.length) {
                break;
            }
            lArr[i7] = Long.valueOf(i7 * 10631);
            i7++;
        }
        ADJUSTED_MIN_VALUES = new Integer[MIN_VALUES.length];
        int i8 = 0;
        while (true) {
            int[] iArr7 = MIN_VALUES;
            if (i8 >= iArr7.length) {
                break;
            }
            ADJUSTED_MIN_VALUES[i8] = Integer.valueOf(iArr7[i8]);
            i8++;
        }
        ADJUSTED_LEAST_MAX_VALUES = new Integer[LEAST_MAX_VALUES.length];
        int i9 = 0;
        while (true) {
            int[] iArr8 = LEAST_MAX_VALUES;
            if (i9 >= iArr8.length) {
                break;
            }
            ADJUSTED_LEAST_MAX_VALUES[i9] = Integer.valueOf(iArr8[i9]);
            i9++;
        }
        ADJUSTED_MAX_VALUES = new Integer[MAX_VALUES.length];
        while (true) {
            int[] iArr9 = MAX_VALUES;
            if (i >= iArr9.length) {
                try {
                    readDeviationConfig();
                    return;
                } catch (IOException | ParseException unused) {
                    return;
                }
            } else {
                ADJUSTED_MAX_VALUES[i] = Integer.valueOf(iArr9[i]);
                i++;
            }
        }
    }

    private HijrahDate(long j) {
        int[] hijrahDateInfo = getHijrahDateInfo(j);
        checkValidYearOfEra(hijrahDateInfo[1]);
        checkValidMonth(hijrahDateInfo[2]);
        checkValidDayOfMonth(hijrahDateInfo[3]);
        checkValidDayOfYear(hijrahDateInfo[4]);
        this.era = HijrahEra.of(hijrahDateInfo[0]);
        int i = hijrahDateInfo[1];
        this.yearOfEra = i;
        this.monthOfYear = hijrahDateInfo[2];
        this.dayOfMonth = hijrahDateInfo[3];
        this.dayOfYear = hijrahDateInfo[4];
        this.dayOfWeek = DayOfWeek.of(hijrahDateInfo[5]);
        this.gregorianEpochDay = j;
        this.isLeapYear = isLeapYear(i);
    }

    private static void addDeviationAsHijrah(int i, int i2, int i3, int i4, int i5) {
        char c;
        int i6;
        int i7 = 1;
        if (i < 1) {
            throw new IllegalArgumentException("startYear < 1");
        }
        if (i3 < 1) {
            throw new IllegalArgumentException("endYear < 1");
        }
        if (i2 >= 0) {
            char c2 = 11;
            if (i2 <= 11) {
                if (i4 < 0 || i4 > 11) {
                    throw new IllegalArgumentException("endMonth < 0 || endMonth > 11");
                }
                if (i3 > 9999) {
                    throw new IllegalArgumentException("endYear > 9999");
                }
                if (i3 < i) {
                    throw new IllegalArgumentException("startYear > endYear");
                }
                if (i3 == i && i4 < i2) {
                    throw new IllegalArgumentException("startYear == endYear && endMonth < startMonth");
                }
                boolean zIsLeapYear = isLeapYear(i);
                Integer[] numArr = ADJUSTED_MONTH_DAYS.get(Integer.valueOf(i));
                if (numArr == null) {
                    if (!zIsLeapYear) {
                        numArr = new Integer[NUM_DAYS.length];
                        int i8 = 0;
                        while (true) {
                            int[] iArr = NUM_DAYS;
                            if (i8 >= iArr.length) {
                                break;
                            }
                            numArr[i8] = Integer.valueOf(iArr[i8]);
                            i8++;
                        }
                    } else {
                        numArr = new Integer[LEAP_NUM_DAYS.length];
                        int i9 = 0;
                        while (true) {
                            int[] iArr2 = LEAP_NUM_DAYS;
                            if (i9 >= iArr2.length) {
                                break;
                            }
                            numArr[i9] = Integer.valueOf(iArr2[i9]);
                            i9++;
                        }
                    }
                }
                Integer[] numArr2 = new Integer[numArr.length];
                for (int i10 = 0; i10 < 12; i10++) {
                    if (i10 > i2) {
                        numArr2[i10] = Integer.valueOf(numArr[i10].intValue() - i5);
                    } else {
                        Integer num = numArr[i10];
                        num.intValue();
                        numArr2[i10] = num;
                    }
                }
                ADJUSTED_MONTH_DAYS.put(Integer.valueOf(i), numArr2);
                Integer[] numArr3 = ADJUSTED_MONTH_LENGTHS.get(Integer.valueOf(i));
                if (numArr3 == null) {
                    if (!zIsLeapYear) {
                        numArr3 = new Integer[MONTH_LENGTH.length];
                        int i11 = 0;
                        while (true) {
                            int[] iArr3 = MONTH_LENGTH;
                            if (i11 >= iArr3.length) {
                                break;
                            }
                            numArr3[i11] = Integer.valueOf(iArr3[i11]);
                            i11++;
                        }
                    } else {
                        numArr3 = new Integer[LEAP_MONTH_LENGTH.length];
                        int i12 = 0;
                        while (true) {
                            int[] iArr4 = LEAP_MONTH_LENGTH;
                            if (i12 >= iArr4.length) {
                                break;
                            }
                            numArr3[i12] = Integer.valueOf(iArr4[i12]);
                            i12++;
                        }
                    }
                }
                Integer[] numArr4 = new Integer[numArr3.length];
                for (int i13 = 0; i13 < 12; i13++) {
                    if (i13 == i2) {
                        numArr4[i13] = Integer.valueOf(numArr3[i13].intValue() - i5);
                    } else {
                        Integer num2 = numArr3[i13];
                        num2.intValue();
                        numArr4[i13] = num2;
                    }
                }
                ADJUSTED_MONTH_LENGTHS.put(Integer.valueOf(i), numArr4);
                if (i != i3) {
                    int i14 = i - 1;
                    int i15 = i14 / 30;
                    int i16 = i14 % 30;
                    Integer[] numArr5 = ADJUSTED_CYCLE_YEARS.get(Integer.valueOf(i15));
                    if (numArr5 == null) {
                        int length = CYCLEYEAR_START_DATE.length;
                        Integer[] numArr6 = new Integer[length];
                        for (int i17 = 0; i17 < length; i17++) {
                            numArr6[i17] = Integer.valueOf(CYCLEYEAR_START_DATE[i17]);
                        }
                        numArr5 = numArr6;
                    }
                    for (int i18 = i16 + 1; i18 < CYCLEYEAR_START_DATE.length; i18++) {
                        numArr5[i18] = Integer.valueOf(numArr5[i18].intValue() - i5);
                    }
                    ADJUSTED_CYCLE_YEARS.put(Integer.valueOf(i15), numArr5);
                    int i19 = i3 - 1;
                    int i20 = i19 / 30;
                    if (i15 != i20) {
                        int i21 = i15 + 1;
                        while (true) {
                            Long[] lArr = ADJUSTED_CYCLES;
                            if (i21 >= lArr.length) {
                                break;
                            }
                            lArr[i21] = Long.valueOf(lArr[i21].longValue() - i5);
                            i21++;
                            i7 = i7;
                            c2 = c2;
                        }
                        i6 = i7;
                        c = c2;
                        int i22 = i20 + 1;
                        while (true) {
                            Long[] lArr2 = ADJUSTED_CYCLES;
                            if (i22 >= lArr2.length) {
                                break;
                            }
                            lArr2[i22] = Long.valueOf(lArr2[i22].longValue() + i5);
                            i22++;
                            i20 = i20;
                        }
                    } else {
                        i6 = 1;
                        c = 11;
                    }
                    int i23 = i20;
                    int i24 = i19 % 30;
                    Integer[] numArr7 = ADJUSTED_CYCLE_YEARS.get(Integer.valueOf(i23));
                    if (numArr7 == null) {
                        int length2 = CYCLEYEAR_START_DATE.length;
                        Integer[] numArr8 = new Integer[length2];
                        for (int i25 = 0; i25 < length2; i25++) {
                            numArr8[i25] = Integer.valueOf(CYCLEYEAR_START_DATE[i25]);
                        }
                        numArr7 = numArr8;
                    }
                    for (int i26 = i24 + i6; i26 < CYCLEYEAR_START_DATE.length; i26++) {
                        numArr7[i26] = Integer.valueOf(numArr7[i26].intValue() + i5);
                    }
                    ADJUSTED_CYCLE_YEARS.put(Integer.valueOf(i23), numArr7);
                } else {
                    c = 11;
                }
                boolean zIsLeapYear2 = isLeapYear(i3);
                Integer[] numArr9 = ADJUSTED_MONTH_DAYS.get(Integer.valueOf(i3));
                if (numArr9 == null) {
                    if (!zIsLeapYear2) {
                        numArr9 = new Integer[NUM_DAYS.length];
                        int i27 = 0;
                        while (true) {
                            int[] iArr5 = NUM_DAYS;
                            if (i27 >= iArr5.length) {
                                break;
                            }
                            numArr9[i27] = Integer.valueOf(iArr5[i27]);
                            i27++;
                        }
                    } else {
                        numArr9 = new Integer[LEAP_NUM_DAYS.length];
                        int i28 = 0;
                        while (true) {
                            int[] iArr6 = LEAP_NUM_DAYS;
                            if (i28 >= iArr6.length) {
                                break;
                            }
                            numArr9[i28] = Integer.valueOf(iArr6[i28]);
                            i28++;
                        }
                    }
                }
                Integer[] numArr10 = new Integer[numArr9.length];
                for (int i29 = 0; i29 < 12; i29++) {
                    if (i29 > i4) {
                        numArr10[i29] = Integer.valueOf(numArr9[i29].intValue() + i5);
                    } else {
                        Integer num3 = numArr9[i29];
                        num3.intValue();
                        numArr10[i29] = num3;
                    }
                }
                ADJUSTED_MONTH_DAYS.put(Integer.valueOf(i3), numArr10);
                Integer[] numArr11 = ADJUSTED_MONTH_LENGTHS.get(Integer.valueOf(i3));
                if (numArr11 == null) {
                    if (!zIsLeapYear2) {
                        numArr11 = new Integer[MONTH_LENGTH.length];
                        int i30 = 0;
                        while (true) {
                            int[] iArr7 = MONTH_LENGTH;
                            if (i30 >= iArr7.length) {
                                break;
                            }
                            numArr11[i30] = Integer.valueOf(iArr7[i30]);
                            i30++;
                        }
                    } else {
                        numArr11 = new Integer[LEAP_MONTH_LENGTH.length];
                        int i31 = 0;
                        while (true) {
                            int[] iArr8 = LEAP_MONTH_LENGTH;
                            if (i31 >= iArr8.length) {
                                break;
                            }
                            numArr11[i31] = Integer.valueOf(iArr8[i31]);
                            i31++;
                        }
                    }
                }
                Integer[] numArr12 = new Integer[numArr11.length];
                for (int i32 = 0; i32 < 12; i32++) {
                    if (i32 == i4) {
                        numArr12[i32] = Integer.valueOf(numArr11[i32].intValue() + i5);
                    } else {
                        Integer num4 = numArr11[i32];
                        num4.intValue();
                        numArr12[i32] = num4;
                    }
                }
                HashMap<Integer, Integer[]> map = ADJUSTED_MONTH_LENGTHS;
                map.put(Integer.valueOf(i3), numArr12);
                Integer[] numArr13 = map.get(Integer.valueOf(i));
                Integer[] numArr14 = map.get(Integer.valueOf(i3));
                HashMap<Integer, Integer[]> map2 = ADJUSTED_MONTH_DAYS;
                Integer[] numArr15 = map2.get(Integer.valueOf(i));
                Integer[] numArr16 = map2.get(Integer.valueOf(i3));
                int iIntValue = numArr13[i2].intValue();
                int iIntValue2 = numArr14[i4].intValue();
                int iIntValue3 = numArr15[c].intValue() + numArr13[c].intValue();
                int iIntValue4 = numArr16[c].intValue() + numArr14[c].intValue();
                Integer[] numArr17 = ADJUSTED_MAX_VALUES;
                int iIntValue5 = numArr17[5].intValue();
                Integer[] numArr18 = ADJUSTED_LEAST_MAX_VALUES;
                int iIntValue6 = numArr18[5].intValue();
                if (iIntValue5 < iIntValue) {
                    iIntValue5 = iIntValue;
                }
                if (iIntValue5 < iIntValue2) {
                    iIntValue5 = iIntValue2;
                }
                numArr17[5] = Integer.valueOf(iIntValue5);
                if (iIntValue6 <= iIntValue) {
                    iIntValue = iIntValue6;
                }
                if (iIntValue <= iIntValue2) {
                    iIntValue2 = iIntValue;
                }
                numArr18[5] = Integer.valueOf(iIntValue2);
                int iIntValue7 = numArr17[6].intValue();
                int iIntValue8 = numArr18[6].intValue();
                if (iIntValue7 < iIntValue3) {
                    iIntValue7 = iIntValue3;
                }
                if (iIntValue7 < iIntValue4) {
                    iIntValue7 = iIntValue4;
                }
                numArr17[6] = Integer.valueOf(iIntValue7);
                if (iIntValue8 <= iIntValue3) {
                    iIntValue3 = iIntValue8;
                }
                if (iIntValue3 <= iIntValue4) {
                    iIntValue4 = iIntValue3;
                }
                numArr18[6] = Integer.valueOf(iIntValue4);
                return;
            }
        }
        throw new IllegalArgumentException("startMonth < 0 || startMonth > 11");
    }

    private static void checkValidDayOfMonth(int i) {
        if (i < 1 || i > getMaximumDayOfMonth()) {
            throw new DateTimeException("Invalid day of month of Hijrah date, day " + i + " greater than " + getMaximumDayOfMonth() + " or less than 1");
        }
    }

    private static void checkValidDayOfYear(int i) {
        if (i < 1 || i > getMaximumDayOfYear()) {
            throw new DateTimeException("Invalid day of year of Hijrah date");
        }
    }

    private static void checkValidMonth(int i) {
        if (i < 1 || i > 12) {
            throw new DateTimeException("Invalid month of Hijrah date");
        }
    }

    private static void checkValidYearOfEra(int i) {
        if (i < 1 || i > 9999) {
            throw new DateTimeException("Invalid year of Hijrah Era");
        }
    }

    public static HijrahDate from(b5n b5nVar) {
        return HijrahChronology.INSTANCE.date(b5nVar);
    }

    private static Integer[] getAdjustedCycle(int i) {
        Integer[] numArr;
        try {
            numArr = ADJUSTED_CYCLE_YEARS.get(Integer.valueOf(i));
        } catch (ArrayIndexOutOfBoundsException unused) {
            numArr = null;
        }
        return numArr == null ? DEFAULT_CYCLE_YEARS : numArr;
    }

    private static Integer[] getAdjustedMonthDays(int i) {
        Integer[] numArr;
        try {
            numArr = ADJUSTED_MONTH_DAYS.get(Integer.valueOf(i));
        } catch (ArrayIndexOutOfBoundsException unused) {
            numArr = null;
        }
        return numArr == null ? isLeapYear((long) i) ? DEFAULT_LEAP_MONTH_DAYS : DEFAULT_MONTH_DAYS : numArr;
    }

    private static Integer[] getAdjustedMonthLength(int i) {
        Integer[] numArr;
        try {
            numArr = ADJUSTED_MONTH_LENGTHS.get(Integer.valueOf(i));
        } catch (ArrayIndexOutOfBoundsException unused) {
            numArr = null;
        }
        return numArr == null ? isLeapYear((long) i) ? DEFAULT_LEAP_MONTH_LENGTHS : DEFAULT_MONTH_LENGTHS : numArr;
    }

    private static InputStream getConfigFileInputStream() throws IOException {
        ZipFile zipFile;
        String property = System.getProperty("org.threeten.bp.i18n.HijrahDate.deviationConfigFile");
        if (property == null) {
            property = DEFAULT_CONFIG_FILENAME;
        }
        String property2 = System.getProperty("org.threeten.bp.i18n.HijrahDate.deviationConfigDir");
        if (property2 != null) {
            if (property2.length() != 0 || !property2.endsWith(System.getProperty("file.separator"))) {
                property2 = property2 + System.getProperty("file.separator");
            }
            File file = new File(property2 + FILE_SEP + property);
            if (file.exists()) {
                return new FileInputStream(file);
            }
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(System.getProperty("java.class.path"), PATH_SEP);
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            File file2 = new File(strNextToken);
            if (file2.exists()) {
                if (file2.isDirectory()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(strNextToken);
                    char c = FILE_SEP;
                    sb.append(c);
                    String str = DEFAULT_CONFIG_PATH;
                    sb.append(str);
                    if (new File(sb.toString(), property).exists()) {
                        return new FileInputStream(strNextToken + c + str + c + property);
                    }
                } else {
                    try {
                        zipFile = new ZipFile(file2);
                    } catch (IOException unused) {
                        zipFile = null;
                    }
                    if (zipFile != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(DEFAULT_CONFIG_PATH);
                        char c2 = FILE_SEP;
                        sb2.append(c2);
                        sb2.append(property);
                        String string = sb2.toString();
                        ZipEntry entry = zipFile.getEntry(string);
                        if (entry == null) {
                            if (c2 == '/') {
                                string = string.replace('/', AbstractJsonLexerKt.STRING_ESC);
                            } else if (c2 == '\\') {
                                string = string.replace(AbstractJsonLexerKt.STRING_ESC, '/');
                            }
                            entry = zipFile.getEntry(string);
                        }
                        if (entry != null) {
                            return zipFile.getInputStream(entry);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    private static int getCycleNumber(long j) {
        Long[] lArr = ADJUSTED_CYCLES;
        for (int i = 0; i < lArr.length; i++) {
            try {
                if (j < lArr[i].longValue()) {
                    return i - 1;
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
                return ((int) j) / 10631;
            }
        }
        return ((int) j) / 10631;
    }

    private static int getDayOfCycle(long j, int i) {
        Long lValueOf;
        try {
            lValueOf = ADJUSTED_CYCLES[i];
        } catch (ArrayIndexOutOfBoundsException unused) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            lValueOf = Long.valueOf(i * 10631);
        }
        return (int) (j - lValueOf.longValue());
    }

    private static int getDayOfMonth(int i, int i2, int i3) {
        int iIntValue;
        Integer[] adjustedMonthDays = getAdjustedMonthDays(i3);
        if (i < 0) {
            i = isLeapYear((long) i3) ? i + 355 : i + 354;
            if (i2 <= 0) {
                return i;
            }
            iIntValue = adjustedMonthDays[i2].intValue();
        } else {
            if (i2 <= 0) {
                return i;
            }
            iIntValue = adjustedMonthDays[i2].intValue();
        }
        return i - iIntValue;
    }

    private static int getDayOfYear(int i, int i2, int i3) {
        Integer[] adjustedCycle = getAdjustedCycle(i);
        return i2 > 0 ? i2 - adjustedCycle[i3].intValue() : adjustedCycle[i3].intValue() + i2;
    }

    private static long getGregorianEpochDay(int i, int i2, int i3) {
        return yearToGregorianEpochDay(i) + getMonthDays(i2 - 1, i) + i3;
    }

    private static int[] getHijrahDateInfo(long j) {
        int i;
        int dayOfYear;
        int monthOfYear;
        int dayOfMonth;
        int value;
        long j2 = j - (-492148);
        if (j2 >= 0) {
            int cycleNumber = getCycleNumber(j2);
            int dayOfCycle = getDayOfCycle(j2, cycleNumber);
            int yearInCycle = getYearInCycle(cycleNumber, dayOfCycle);
            dayOfYear = getDayOfYear(cycleNumber, dayOfCycle, yearInCycle);
            i = (cycleNumber * 30) + yearInCycle + 1;
            monthOfYear = getMonthOfYear(dayOfYear, i);
            dayOfMonth = getDayOfMonth(dayOfYear, monthOfYear, i) + 1;
            value = HijrahEra.AH.getValue();
        } else {
            int i2 = (int) j2;
            int i3 = i2 / 10631;
            int i4 = i2 % 10631;
            if (i4 == 0) {
                i3++;
                i4 = -10631;
            }
            int yearInCycle2 = getYearInCycle(i3, i4);
            int dayOfYear2 = getDayOfYear(i3, i4, yearInCycle2);
            i = 1 - ((i3 * 30) - yearInCycle2);
            dayOfYear = isLeapYear((long) i) ? dayOfYear2 + 355 : dayOfYear2 + 354;
            monthOfYear = getMonthOfYear(dayOfYear, i);
            dayOfMonth = getDayOfMonth(dayOfYear, monthOfYear, i) + 1;
            value = HijrahEra.BEFORE_AH.getValue();
        }
        int i5 = (int) ((j - (-492153)) % 7);
        return new int[]{value, i, monthOfYear + 1, dayOfMonth, dayOfYear + 1, i5 + (i5 <= 0 ? 7 : 0)};
    }

    public static int getMaximumDayOfMonth() {
        return ADJUSTED_MAX_VALUES[5].intValue();
    }

    public static int getMaximumDayOfYear() {
        return ADJUSTED_MAX_VALUES[6].intValue();
    }

    private static int getMonthDays(int i, int i2) {
        return getAdjustedMonthDays(i2)[i].intValue();
    }

    public static int getMonthLength(int i, int i2) {
        return getAdjustedMonthLength(i2)[i].intValue();
    }

    private static int getMonthOfYear(int i, int i2) {
        Integer[] adjustedMonthDays = getAdjustedMonthDays(i2);
        int i3 = 0;
        if (i >= 0) {
            while (i3 < adjustedMonthDays.length) {
                if (i < adjustedMonthDays[i3].intValue()) {
                    return i3 - 1;
                }
                i3++;
            }
            return 11;
        }
        int i4 = isLeapYear((long) i2) ? i + 355 : i + 354;
        while (i3 < adjustedMonthDays.length) {
            if (i4 < adjustedMonthDays[i3].intValue()) {
                return i3 - 1;
            }
            i3++;
        }
        return 11;
    }

    public static int getSmallestMaximumDayOfMonth() {
        return ADJUSTED_LEAST_MAX_VALUES[5].intValue();
    }

    public static int getSmallestMaximumDayOfYear() {
        return ADJUSTED_LEAST_MAX_VALUES[6].intValue();
    }

    private static int getYearInCycle(int i, long j) {
        Integer[] adjustedCycle = getAdjustedCycle(i);
        int i2 = 0;
        if (j == 0) {
            return 0;
        }
        if (j > 0) {
            while (i2 < adjustedCycle.length) {
                if (j < adjustedCycle[i2].intValue()) {
                    return i2 - 1;
                }
                i2++;
            }
            return 29;
        }
        long j2 = -j;
        while (i2 < adjustedCycle.length) {
            if (j2 <= adjustedCycle[i2].intValue()) {
                return i2 - 1;
            }
            i2++;
        }
        return 29;
    }

    public static int getYearLength(int i) {
        Integer[] numArr;
        int i2 = i - 1;
        int i3 = i2 / 30;
        try {
            numArr = ADJUSTED_CYCLE_YEARS.get(Integer.valueOf(i3));
        } catch (ArrayIndexOutOfBoundsException unused) {
            numArr = null;
        }
        if (numArr == null) {
            return isLeapYear((long) i) ? 355 : 354;
        }
        int i4 = i2 % 30;
        if (i4 != 29) {
            return numArr[i4 + 1].intValue() - numArr[i4].intValue();
        }
        Long[] lArr = ADJUSTED_CYCLES;
        return (lArr[i3 + 1].intValue() - lArr[i3].intValue()) - numArr[i4].intValue();
    }

    public static HijrahDate now() {
        return now(Clock.systemDefaultZone());
    }

    public static HijrahDate of(int i, int i2, int i3) {
        return i >= 1 ? of(HijrahEra.AH, i, i2, i3) : of(HijrahEra.BEFORE_AH, 1 - i, i2, i3);
    }

    public static HijrahDate ofEpochDay(long j) {
        return new HijrahDate(j);
    }

    private static void parseLine(String str, int i) throws NumberFormatException, ParseException {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ";");
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            int iIndexOf = strNextToken.indexOf(58);
            if (iIndexOf == -1) {
                throw new ParseException("Offset has incorrect format at line " + i + ".", i);
            }
            try {
                int i2 = Integer.parseInt(strNextToken.substring(iIndexOf + 1, strNextToken.length()));
                int iIndexOf2 = strNextToken.indexOf(45);
                if (iIndexOf2 == -1) {
                    throw new ParseException("Start and end year/month has incorrect format at line " + i + ".", i);
                }
                String strSubstring = strNextToken.substring(0, iIndexOf2);
                String strSubstring2 = strNextToken.substring(iIndexOf2 + 1, iIndexOf);
                int iIndexOf3 = strSubstring.indexOf(47);
                int iIndexOf4 = strSubstring2.indexOf(47);
                if (iIndexOf3 == -1) {
                    throw new ParseException("Start year/month has incorrect format at line " + i + ".", i);
                }
                String strSubstring3 = strSubstring.substring(0, iIndexOf3);
                String strSubstring4 = strSubstring.substring(iIndexOf3 + 1, strSubstring.length());
                try {
                    int i3 = Integer.parseInt(strSubstring3);
                    try {
                        int i4 = Integer.parseInt(strSubstring4);
                        if (iIndexOf4 == -1) {
                            throw new ParseException("End year/month has incorrect format at line " + i + ".", i);
                        }
                        String strSubstring5 = strSubstring2.substring(0, iIndexOf4);
                        String strSubstring6 = strSubstring2.substring(iIndexOf4 + 1, strSubstring2.length());
                        try {
                            int i5 = Integer.parseInt(strSubstring5);
                            try {
                                int i6 = Integer.parseInt(strSubstring6);
                                if (i3 == -1 || i4 == -1 || i5 == -1 || i6 == -1) {
                                    throw new ParseException("Unknown error at line " + i + ".", i);
                                }
                                addDeviationAsHijrah(i3, i4, i5, i6, i2);
                            } catch (NumberFormatException unused) {
                                throw new ParseException("End month is not properly set at line " + i + ".", i);
                            }
                        } catch (NumberFormatException unused2) {
                            throw new ParseException("End year is not properly set at line " + i + ".", i);
                        }
                    } catch (NumberFormatException unused3) {
                        throw new ParseException("Start month is not properly set at line " + i + ".", i);
                    }
                } catch (NumberFormatException unused4) {
                    throw new ParseException("Start year is not properly set at line " + i + ".", i);
                }
            } catch (NumberFormatException unused5) {
                throw new ParseException("Offset is not properly set at line " + i + ".", i);
            }
        }
    }

    private static void readDeviationConfig() throws Throwable {
        InputStream configFileInputStream = getConfigFileInputStream();
        if (configFileInputStream == null) {
            return;
        }
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(configFileInputStream));
            int i = 0;
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        bufferedReader2.close();
                        return;
                    } else {
                        i++;
                        parseLine(line.trim(), i);
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static org.threeten.bp.chrono.a readExternal(DataInput dataInput) throws IOException {
        return HijrahChronology.INSTANCE.date(dataInput.readInt(), (int) dataInput.readByte(), (int) dataInput.readByte());
    }

    private Object readResolve() {
        return new HijrahDate(this.gregorianEpochDay);
    }

    private static HijrahDate resolvePreviousValid(int i, int i2, int i3) {
        int monthDays = getMonthDays(i2 - 1, i);
        if (i3 > monthDays) {
            i3 = monthDays;
        }
        return of(i, i2, i3);
    }

    private Object writeReplace() {
        return new Ser((byte) 3, this);
    }

    private static long yearToGregorianEpochDay(int i) {
        Long lValueOf;
        int i2 = i - 1;
        int i3 = i2 / 30;
        int i4 = i2 % 30;
        int iIntValue = getAdjustedCycle(i3)[Math.abs(i4)].intValue();
        if (i4 < 0) {
            iIntValue = -iIntValue;
        }
        try {
            lValueOf = ADJUSTED_CYCLES[i3];
        } catch (ArrayIndexOutOfBoundsException unused) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            lValueOf = Long.valueOf(i3 * 10631);
        }
        return (lValueOf.longValue() + iIntValue) - 492149;
    }

    @Override // org.threeten.bp.chrono.ChronoDateImpl, org.threeten.bp.chrono.a
    public final q63<HijrahDate> atTime(LocalTime localTime) {
        return super.atTime(localTime);
    }

    @Override // org.threeten.bp.chrono.ChronoDateImpl, com.oplus.aiunit.vision.b5n
    public long getLong(f5n f5nVar) {
        int value;
        int i;
        if (!(f5nVar instanceof ChronoField)) {
            return f5nVar.getFrom(this);
        }
        switch (a.a[((ChronoField) f5nVar).ordinal()]) {
            case 1:
                value = this.dayOfMonth;
                return value;
            case 2:
                value = this.dayOfYear;
                return value;
            case 3:
                i = (this.dayOfMonth - 1) / 7;
                value = i + 1;
                return value;
            case 4:
                value = this.yearOfEra;
                return value;
            case 5:
                value = this.dayOfWeek.getValue();
                return value;
            case 6:
                i = (this.dayOfMonth - 1) % 7;
                value = i + 1;
                return value;
            case 7:
                i = (this.dayOfYear - 1) % 7;
                value = i + 1;
                return value;
            case 8:
                return toEpochDay();
            case 9:
                i = (this.dayOfYear - 1) / 7;
                value = i + 1;
                return value;
            case 10:
                value = this.monthOfYear;
                return value;
            case 11:
                value = this.yearOfEra;
                return value;
            case 12:
                value = this.era.getValue();
                return value;
            default:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + f5nVar);
        }
    }

    @Override // org.threeten.bp.chrono.a
    public boolean isLeapYear() {
        return this.isLeapYear;
    }

    @Override // org.threeten.bp.chrono.a
    public int lengthOfMonth() {
        return getMonthLength(this.monthOfYear - 1, this.yearOfEra);
    }

    @Override // org.threeten.bp.chrono.a
    public int lengthOfYear() {
        return getYearLength(this.yearOfEra);
    }

    @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public ValueRange range(f5n f5nVar) {
        if (!(f5nVar instanceof ChronoField)) {
            return f5nVar.rangeRefinedBy(this);
        }
        if (isSupported(f5nVar)) {
            ChronoField chronoField = (ChronoField) f5nVar;
            int i = a.a[chronoField.ordinal()];
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? getChronology().range(chronoField) : ValueRange.of(1L, 1000L) : ValueRange.of(1L, 5L) : ValueRange.of(1L, lengthOfYear()) : ValueRange.of(1L, lengthOfMonth());
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + f5nVar);
    }

    @Override // org.threeten.bp.chrono.a
    public long toEpochDay() {
        return getGregorianEpochDay(this.yearOfEra, this.monthOfYear, this.dayOfMonth);
    }

    @Override // org.threeten.bp.chrono.ChronoDateImpl, com.oplus.aiunit.vision.a5n
    public /* bridge */ /* synthetic */ long until(a5n a5nVar, i5n i5nVar) {
        return super.until(a5nVar, i5nVar);
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(get(ChronoField.YEAR));
        dataOutput.writeByte(get(ChronoField.MONTH_OF_YEAR));
        dataOutput.writeByte(get(ChronoField.DAY_OF_MONTH));
    }

    public static boolean isLeapYear(long j) {
        if (j <= 0) {
            j = -j;
        }
        return ((j * 11) + 14) % 30 < 11;
    }

    public static HijrahDate now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    @Override // org.threeten.bp.chrono.a
    public HijrahChronology getChronology() {
        return HijrahChronology.INSTANCE;
    }

    @Override // org.threeten.bp.chrono.a
    public HijrahEra getEra() {
        return this.era;
    }

    @Override // org.threeten.bp.chrono.ChronoDateImpl
    public HijrahDate plusDays(long j) {
        return new HijrahDate(this.gregorianEpochDay + j);
    }

    @Override // org.threeten.bp.chrono.ChronoDateImpl
    public HijrahDate plusMonths(long j) {
        if (j == 0) {
            return this;
        }
        int i = (this.monthOfYear - 1) + ((int) j);
        int iO = i / 12;
        int i2 = i % 12;
        while (i2 < 0) {
            i2 += 12;
            iO = oha.o(iO, 1);
        }
        return of(this.era, oha.j(this.yearOfEra, iO), i2 + 1, this.dayOfMonth);
    }

    @Override // org.threeten.bp.chrono.ChronoDateImpl
    public HijrahDate plusYears(long j) {
        if (j == 0) {
            return this;
        }
        return of(this.era, oha.j(this.yearOfEra, (int) j), this.monthOfYear, this.dayOfMonth);
    }

    @Override // org.threeten.bp.chrono.ChronoDateImpl, org.threeten.bp.chrono.a
    public /* bridge */ /* synthetic */ r63 until(org.threeten.bp.chrono.a aVar) {
        return super.until(aVar);
    }

    public static HijrahDate now(Clock clock) {
        return HijrahChronology.INSTANCE.dateNow(clock);
    }

    public static HijrahDate of(HijrahEra hijrahEra, int i, int i2, int i3) {
        oha.i(hijrahEra, "era");
        checkValidYearOfEra(i);
        checkValidMonth(i2);
        checkValidDayOfMonth(i3);
        return new HijrahDate(getGregorianEpochDay(hijrahEra.prolepticYear(i), i2, i3));
    }

    @Override // org.threeten.bp.chrono.a, com.oplus.aiunit.vision.md5
    public HijrahDate minus(e5n e5nVar) {
        return (HijrahDate) super.minus(e5nVar);
    }

    @Override // org.threeten.bp.chrono.a, com.oplus.aiunit.vision.md5, com.oplus.aiunit.vision.a5n
    public HijrahDate with(c5n c5nVar) {
        return (HijrahDate) super.with(c5nVar);
    }

    @Override // org.threeten.bp.chrono.a, com.oplus.aiunit.vision.md5, com.oplus.aiunit.vision.a5n
    public HijrahDate minus(long j, i5n i5nVar) {
        return (HijrahDate) super.minus(j, i5nVar);
    }

    @Override // org.threeten.bp.chrono.a, com.oplus.aiunit.vision.md5
    public HijrahDate plus(e5n e5nVar) {
        return (HijrahDate) super.plus(e5nVar);
    }

    @Override // org.threeten.bp.chrono.a, com.oplus.aiunit.vision.a5n
    public HijrahDate with(f5n f5nVar, long j) {
        if (f5nVar instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) f5nVar;
            chronoField.checkValidValue(j);
            int i = (int) j;
            switch (a.a[chronoField.ordinal()]) {
                case 1:
                    return resolvePreviousValid(this.yearOfEra, this.monthOfYear, i);
                case 2:
                    int i2 = i - 1;
                    return resolvePreviousValid(this.yearOfEra, (i2 / 30) + 1, (i2 % 30) + 1);
                case 3:
                    return plusDays((j - getLong(ChronoField.ALIGNED_WEEK_OF_MONTH)) * 7);
                case 4:
                    if (this.yearOfEra < 1) {
                        i = 1 - i;
                    }
                    return resolvePreviousValid(i, this.monthOfYear, this.dayOfMonth);
                case 5:
                    return plusDays(j - this.dayOfWeek.getValue());
                case 6:
                    return plusDays(j - getLong(ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH));
                case 7:
                    return plusDays(j - getLong(ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR));
                case 8:
                    return new HijrahDate(i);
                case 9:
                    return plusDays((j - getLong(ChronoField.ALIGNED_WEEK_OF_YEAR)) * 7);
                case 10:
                    return resolvePreviousValid(this.yearOfEra, i, this.dayOfMonth);
                case 11:
                    return resolvePreviousValid(i, this.monthOfYear, this.dayOfMonth);
                case 12:
                    return resolvePreviousValid(1 - this.yearOfEra, this.monthOfYear, this.dayOfMonth);
                default:
                    throw new UnsupportedTemporalTypeException("Unsupported field: " + f5nVar);
            }
        }
        return (HijrahDate) f5nVar.adjustInto(this, j);
    }

    @Override // org.threeten.bp.chrono.ChronoDateImpl, org.threeten.bp.chrono.a, com.oplus.aiunit.vision.a5n
    public HijrahDate plus(long j, i5n i5nVar) {
        return (HijrahDate) super.plus(j, i5nVar);
    }

    public static HijrahDate of(LocalDate localDate) {
        return new HijrahDate(localDate.toEpochDay());
    }
}
