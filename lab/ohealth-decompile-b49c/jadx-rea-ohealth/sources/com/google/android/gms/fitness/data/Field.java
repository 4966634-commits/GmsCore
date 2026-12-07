package com.google.android.gms.fitness.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.lvs;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class Field extends AbstractSafeParcelable {
    public static final int FORMAT_FLOAT = 2;
    public static final int FORMAT_INT32 = 1;
    public static final int FORMAT_MAP = 4;
    public static final int FORMAT_STRING = 3;
    public static final int MEAL_TYPE_BREAKFAST = 1;
    public static final int MEAL_TYPE_DINNER = 3;
    public static final int MEAL_TYPE_LUNCH = 2;
    public static final int MEAL_TYPE_SNACK = 4;
    public static final int MEAL_TYPE_UNKNOWN = 0;

    @RecentlyNonNull
    public static final String NUTRIENT_CALCIUM = "calcium";

    @RecentlyNonNull
    public static final String NUTRIENT_CALORIES = "calories";

    @RecentlyNonNull
    public static final String NUTRIENT_CHOLESTEROL = "cholesterol";

    @RecentlyNonNull
    public static final String NUTRIENT_DIETARY_FIBER = "dietary_fiber";

    @RecentlyNonNull
    public static final String NUTRIENT_IRON = "iron";

    @RecentlyNonNull
    public static final String NUTRIENT_MONOUNSATURATED_FAT = "fat.monounsaturated";

    @RecentlyNonNull
    public static final String NUTRIENT_POLYUNSATURATED_FAT = "fat.polyunsaturated";

    @RecentlyNonNull
    public static final String NUTRIENT_POTASSIUM = "potassium";

    @RecentlyNonNull
    public static final String NUTRIENT_PROTEIN = "protein";

    @RecentlyNonNull
    public static final String NUTRIENT_SATURATED_FAT = "fat.saturated";

    @RecentlyNonNull
    public static final String NUTRIENT_SODIUM = "sodium";

    @RecentlyNonNull
    public static final String NUTRIENT_SUGAR = "sugar";

    @RecentlyNonNull
    public static final String NUTRIENT_TOTAL_CARBS = "carbs.total";

    @RecentlyNonNull
    public static final String NUTRIENT_TOTAL_FAT = "fat.total";

    @RecentlyNonNull
    public static final String NUTRIENT_TRANS_FAT = "fat.trans";

    @RecentlyNonNull
    public static final String NUTRIENT_UNSATURATED_FAT = "fat.unsaturated";

    @RecentlyNonNull
    public static final String NUTRIENT_VITAMIN_A = "vitamin_a";

    @RecentlyNonNull
    public static final String NUTRIENT_VITAMIN_C = "vitamin_c";
    public static final int RESISTANCE_TYPE_BARBELL = 1;
    public static final int RESISTANCE_TYPE_BODY = 6;
    public static final int RESISTANCE_TYPE_CABLE = 2;
    public static final int RESISTANCE_TYPE_DUMBBELL = 3;
    public static final int RESISTANCE_TYPE_KETTLEBELL = 4;
    public static final int RESISTANCE_TYPE_MACHINE = 5;
    public static final int RESISTANCE_TYPE_UNKNOWN = 0;
    private final int format;
    private final String name;

    @Nullable
    private final Boolean zzmy;

    @RecentlyNonNull
    public static final Parcelable.Creator<Field> CREATOR = new lvs();

    @RecentlyNonNull
    public static final Field FIELD_ACTIVITY = zzc("activity");

    @RecentlyNonNull
    public static final Field FIELD_SLEEP_SEGMENT_TYPE = zzc("sleep_segment_type");

    @RecentlyNonNull
    public static final Field FIELD_CONFIDENCE = zze("confidence");

    @RecentlyNonNull
    public static final Field FIELD_STEPS = zzc(DBTableConstants.DBSportDetailTable.STEPS);

    @RecentlyNonNull
    @Deprecated
    public static final Field FIELD_STEP_LENGTH = zze("step_length");

    @RecentlyNonNull
    public static final Field FIELD_DURATION = zzc("duration");

    @RecentlyNonNull
    public static final Field zzmz = zzd("duration");
    private static final Field zzna = zzg("activity_duration.ascending");
    private static final Field zznb = zzg("activity_duration.descending");

    @RecentlyNonNull
    public static final Field FIELD_BPM = zze("bpm");

    @RecentlyNonNull
    public static final Field zznc = zze("respiratory_rate");

    @RecentlyNonNull
    public static final Field FIELD_LATITUDE = zze("latitude");

    @RecentlyNonNull
    public static final Field FIELD_LONGITUDE = zze("longitude");

    @RecentlyNonNull
    public static final Field FIELD_ACCURACY = zze("accuracy");

    @RecentlyNonNull
    public static final Field FIELD_ALTITUDE = zzf("altitude");

    @RecentlyNonNull
    public static final Field FIELD_DISTANCE = zze("distance");

    @RecentlyNonNull
    public static final Field FIELD_HEIGHT = zze(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT);

    @RecentlyNonNull
    public static final Field FIELD_WEIGHT = zze("weight");

    @RecentlyNonNull
    public static final Field FIELD_PERCENTAGE = zze("percentage");

    @RecentlyNonNull
    public static final Field FIELD_SPEED = zze(RecordCombinedLineChart.KEY_SPEED);

    @RecentlyNonNull
    public static final Field FIELD_RPM = zze("rpm");

    @RecentlyNonNull
    public static final Field zznd = zzh("google.android.fitness.GoalV2");

    @RecentlyNonNull
    public static final Field zzne = zzh("google.android.fitness.Device");

    @RecentlyNonNull
    public static final Field FIELD_REVOLUTIONS = zzc("revolutions");

    @RecentlyNonNull
    public static final Field FIELD_CALORIES = zze("calories");

    @RecentlyNonNull
    public static final Field FIELD_WATTS = zze("watts");

    @RecentlyNonNull
    public static final Field FIELD_VOLUME = zze("volume");

    @RecentlyNonNull
    public static final Field FIELD_MEAL_TYPE = zzd("meal_type");

    @RecentlyNonNull
    public static final Field FIELD_FOOD_ITEM = new Field("food_item", 3, Boolean.TRUE);

    @RecentlyNonNull
    public static final Field FIELD_NUTRIENTS = zzg("nutrients");

    @RecentlyNonNull
    public static final Field FIELD_EXERCISE = new Field(DBPhysicalMentalAchievement.EXERCISE, 3);

    @RecentlyNonNull
    public static final Field FIELD_REPETITIONS = zzd("repetitions");

    @RecentlyNonNull
    public static final Field FIELD_RESISTANCE = zzf(DBTableConstants.DBWeightBodyFatTable.RESISTANCE);

    @RecentlyNonNull
    public static final Field FIELD_RESISTANCE_TYPE = zzd("resistance_type");

    @RecentlyNonNull
    public static final Field FIELD_NUM_SEGMENTS = zzc("num_segments");

    @RecentlyNonNull
    public static final Field FIELD_AVERAGE = zze(Element.ELEMENT_NAME_AVERAGE);

    @RecentlyNonNull
    public static final Field FIELD_MAX = zze("max");

    @RecentlyNonNull
    public static final Field FIELD_MIN = zze("min");

    @RecentlyNonNull
    public static final Field FIELD_LOW_LATITUDE = zze("low_latitude");

    @RecentlyNonNull
    public static final Field FIELD_LOW_LONGITUDE = zze("low_longitude");

    @RecentlyNonNull
    public static final Field FIELD_HIGH_LATITUDE = zze("high_latitude");

    @RecentlyNonNull
    public static final Field FIELD_HIGH_LONGITUDE = zze("high_longitude");

    @RecentlyNonNull
    public static final Field FIELD_OCCURRENCES = zzc("occurrences");

    @RecentlyNonNull
    public static final Field zznf = zzc("sensor_type");

    @RecentlyNonNull
    public static final Field zzng = new Field("timestamps", 5);

    @RecentlyNonNull
    public static final Field zznh = new Field("sensor_values", 6);

    @RecentlyNonNull
    public static final Field FIELD_INTENSITY = zze("intensity");

    @RecentlyNonNull
    public static final Field zzni = zzg("activity_confidence");

    @RecentlyNonNull
    public static final Field zznj = zze("probability");

    @RecentlyNonNull
    public static final Field zznk = zzh("google.android.fitness.SleepAttributes");

    @RecentlyNonNull
    public static final Field zznl = zzh("google.android.fitness.SleepSchedule");

    @RecentlyNonNull
    @Deprecated
    public static final Field FIELD_CIRCUMFERENCE = zze("circumference");

    public Field(@RecentlyNonNull String str, int i) {
        this(str, i, null);
    }

    private static Field zzc(String str) {
        return new Field(str, 1);
    }

    @RecentlyNonNull
    public static Field zzd(@RecentlyNonNull String str) {
        return new Field(str, 1, Boolean.TRUE);
    }

    @RecentlyNonNull
    public static Field zze(@RecentlyNonNull String str) {
        return new Field(str, 2);
    }

    private static Field zzf(String str) {
        return new Field(str, 2, Boolean.TRUE);
    }

    private static Field zzg(String str) {
        return new Field(str, 4);
    }

    private static Field zzh(String str) {
        return new Field(str, 7);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Field)) {
            return false;
        }
        Field field = (Field) obj;
        return this.name.equals(field.name) && this.format == field.format;
    }

    public final int getFormat() {
        return this.format;
    }

    @RecentlyNonNull
    public final String getName() {
        return this.name;
    }

    public final int hashCode() {
        return this.name.hashCode();
    }

    @RecentlyNullable
    public final Boolean isOptional() {
        return this.zzmy;
    }

    @RecentlyNonNull
    public final String toString() {
        return String.format("%s(%s)", this.name, this.format == 1 ? CmcdData.OBJECT_TYPE_INIT_SEGMENT : "f");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, getName(), false);
        xoh.u(parcel, 2, getFormat());
        xoh.i(parcel, 3, isOptional(), false);
        xoh.b(parcel, iA);
    }

    public Field(@RecentlyNonNull String str, int i, @Nullable Boolean bool) {
        this.name = (String) ise.l(str);
        this.format = i;
        this.zzmy = bool;
    }
}
