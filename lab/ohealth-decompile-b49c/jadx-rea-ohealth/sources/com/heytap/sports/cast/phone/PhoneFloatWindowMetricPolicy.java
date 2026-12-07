package com.heytap.sports.cast.phone;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.PhoneSportDisplayData;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u0013\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/phone/PhoneFloatWindowMetricPolicy;", "", "<init>", "()V", "Lcom/heytap/sports/cast/phone/PhoneFloatWindowMetricPolicy$Emphasis;", "emphasis", "", "b", "(Lcom/heytap/sports/cast/phone/PhoneFloatWindowMetricPolicy$Emphasis;)I", "Lcom/oplus/aiunit/vision/fge;", "data", "", "distanceUnit", "caloriesUnit", "paceLabel", "", "Lcom/heytap/sports/cast/phone/PhoneFloatWindowMetricPolicy$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/fge;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "Emphasis", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PhoneFloatWindowMetricPolicy {

    @NotNull
    public static final PhoneFloatWindowMetricPolicy a = new PhoneFloatWindowMetricPolicy();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/phone/PhoneFloatWindowMetricPolicy$Emphasis;", "", "<init>", "(Ljava/lang/String;I)V", "PRIMARY", "SECONDARY", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Emphasis {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Emphasis[] $VALUES;
        public static final Emphasis PRIMARY = new Emphasis("PRIMARY", 0);
        public static final Emphasis SECONDARY = new Emphasis("SECONDARY", 1);

        private static final /* synthetic */ Emphasis[] $values() {
            return new Emphasis[]{PRIMARY, SECONDARY};
        }

        static {
            Emphasis[] emphasisArr$values = $values();
            $VALUES = emphasisArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(emphasisArr$values);
        }

        private Emphasis(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Emphasis> getEntries() {
            return $ENTRIES;
        }

        public static Emphasis valueOf(String str) {
            return (Emphasis) Enum.valueOf(Emphasis.class, str);
        }

        public static Emphasis[] values() {
            return (Emphasis[]) $VALUES.clone();
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/sports/cast/phone/PhoneFloatWindowMetricPolicy$a;", "", "", "value", "label", "Lcom/heytap/sports/cast/phone/PhoneFloatWindowMetricPolicy$Emphasis;", "emphasis", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/sports/cast/phone/PhoneFloatWindowMetricPolicy$Emphasis;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "Lcom/heytap/sports/cast/phone/PhoneFloatWindowMetricPolicy$Emphasis;", "()Lcom/heytap/sports/cast/phone/PhoneFloatWindowMetricPolicy$Emphasis;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.phone.PhoneFloatWindowMetricPolicy$a, reason: from toString */
    public static final /* data */ class Row {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String label;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Emphasis emphasis;

        public Row(@NotNull String value, @Nullable String str, @NotNull Emphasis emphasis) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(emphasis, "emphasis");
            this.value = value;
            this.label = str;
            this.emphasis = emphasis;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Emphasis getEmphasis() {
            return this.emphasis;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Row)) {
                return false;
            }
            Row row = (Row) other;
            return Intrinsics.areEqual(this.value, row.value) && Intrinsics.areEqual(this.label, row.label) && this.emphasis == row.emphasis;
        }

        public int hashCode() {
            int iHashCode = this.value.hashCode() * 31;
            String str = this.label;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.emphasis.hashCode();
        }

        @NotNull
        public String toString() {
            return "Row(value=" + this.value + ", label=" + this.label + ", emphasis=" + this.emphasis + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Emphasis.values().length];
            try {
                iArr[Emphasis.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Emphasis.SECONDARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final List<Row> a(@NotNull PhoneSportDisplayData data, @NotNull String distanceUnit, @NotNull String caloriesUnit, @NotNull String paceLabel) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(distanceUnit, "distanceUnit");
        Intrinsics.checkNotNullParameter(caloriesUnit, "caloriesUnit");
        Intrinsics.checkNotNullParameter(paceLabel, "paceLabel");
        Row row = new Row(data.getDistanceText(), distanceUnit, Emphasis.PRIMARY);
        String durationText = data.getDurationText();
        Emphasis emphasis = Emphasis.SECONDARY;
        return CollectionsKt.listOf((Object[]) new Row[]{row, new Row(durationText, null, emphasis), new Row(data.getCaloriesText(), caloriesUnit, emphasis), new Row(data.getPaceText(), paceLabel, emphasis)});
    }

    public final int b(@NotNull Emphasis emphasis) {
        Intrinsics.checkNotNullParameter(emphasis, "emphasis");
        int i = b.$EnumSwitchMapping$0[emphasis.ordinal()];
        if (i == 1) {
            return 28;
        }
        if (i == 2) {
            return 20;
        }
        throw new NoWhenBranchMatchedException();
    }
}
