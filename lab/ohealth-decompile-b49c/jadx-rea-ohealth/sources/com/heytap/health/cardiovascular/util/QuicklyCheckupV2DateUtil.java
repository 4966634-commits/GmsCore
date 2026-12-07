package com.heytap.health.cardiovascular.util;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.bean.QuicklyCheckupV2CardType;
import com.heytap.health.cardiovascular.model.BloodPressureInfo;
import com.heytap.health.cardiovascular.model.BodyRecoveryInfo;
import com.heytap.health.cardiovascular.model.CardioHistoryInfo;
import com.heytap.health.cardiovascular.model.DataType;
import com.heytap.health.cardiovascular.model.EcgHistoryInfo;
import com.heytap.health.cardiovascular.model.HrvInfo;
import com.heytap.health.cardiovascular.model.MultipleSignsAnalysis;
import com.heytap.health.cardiovascular.model.ScoreAnalysis;
import com.heytap.health.cardiovascular.model.SignsData;
import com.heytap.health.cardiovascular.model.SingleOsaInfo;
import com.heytap.health.cardiovascular.model.SingleSleepInfo;
import com.heytap.health.cardiovascular.model.SnoreAnalysis;
import com.heytap.health.cardiovascular.model.TempCrossAnalysis;
import com.heytap.health.cardiovascular.model.TimeToFloatValueInfo;
import com.heytap.health.cardiovascular.model.TimeToIntValueInfoWithBaseLine;
import com.heytap.health.cardiovascular.model.VascularAgeInfo;
import com.heytap.health.cardiovascular.model.WristTemperatureInfo;
import com.heytap.health.cardiovascular.util.QuicklyCheckupV2DateUtil;
import com.heytap.health.cardiovascular.util.b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.mdf;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/cardiovascular/util/QuicklyCheckupV2DateUtil;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Companion", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class QuicklyCheckupV2DateUtil {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001:\u00036\u001a7B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ9\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000fj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f`\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\tJ\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\tJ\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0018\u0010\u0019J?\u0010\u001a\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000fj\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0013`\u0010*\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J#\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\u0006\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020 ¢\u0006\u0004\b&\u0010'J'\u0010-\u001a\u0004\u0018\u00010,2\b\u0010)\u001a\u0004\u0018\u00010(2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0006¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u0004¢\u0006\u0004\b0\u0010\u0015J\u0017\u00102\u001a\u0002012\b\u0010/\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b2\u00103R\u0014\u00104\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u00105¨\u00068"}, d2 = {"Lcom/heytap/health/cardiovascular/util/QuicklyCheckupV2DateUtil$Companion;", "", "<init>", "()V", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "record", "", "Lcom/heytap/health/cardiovascular/bean/QuicklyCheckupV2CardType;", "d", "(Lcom/heytap/databaseengine/model/AssessmentRecord;)Ljava/util/List;", "Landroid/content/Context;", "context", "", "e", "(Landroid/content/Context;Lcom/heytap/databaseengine/model/AssessmentRecord;)Ljava/util/List;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "f", "(Landroid/content/Context;Lcom/heytap/databaseengine/model/AssessmentRecord;)Ljava/util/LinkedHashMap;", "", "n", "(Lcom/heytap/databaseengine/model/AssessmentRecord;)Z", "g", "k", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/util/List;", "b", "(Ljava/util/List;Lcom/heytap/databaseengine/model/AssessmentRecord;)Ljava/util/LinkedHashMap;", "cardType", "Lcom/oplus/aiunit/vision/mdf;", "j", "(Lcom/heytap/health/cardiovascular/bean/QuicklyCheckupV2CardType;)Lcom/oplus/aiunit/vision/mdf;", "", "type", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/Integer;)Ljava/lang/Integer;", "value", "size", "c", "(II)Ljava/util/List;", "Lcom/heytap/health/cardiovascular/model/TempCrossAnalysis;", "tempCrossAnalysis", "Lcom/heytap/health/cardiovascular/model/TimeToIntValueInfoWithBaseLine;", "historyInfo", "Lcom/heytap/health/cardiovascular/util/QuicklyCheckupV2DateUtil$Companion$b;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/cardiovascular/model/TempCrossAnalysis;Ljava/util/List;)Lcom/heytap/health/cardiovascular/util/QuicklyCheckupV2DateUtil$Companion$b;", "data", "o", "", TtmlNode.TAG_P, "(Lcom/heytap/databaseengine/model/AssessmentRecord;)V", "TAG", "Ljava/lang/String;", "TimeStepType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nQuicklyCheckupV2DateUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupV2DateUtil.kt\ncom/heytap/health/cardiovascular/util/QuicklyCheckupV2DateUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,592:1\n183#1,10:648\n193#1,6:662\n200#1,17:669\n183#1,10:696\n193#1,6:710\n200#1,17:717\n1563#2:593\n1634#2,3:594\n774#2:597\n865#2,2:598\n1617#2,9:600\n1869#2:609\n1870#2:611\n1626#2:612\n1252#2,4:613\n1252#2,4:626\n1740#2,3:630\n1252#2,4:633\n1252#2,4:639\n1252#2,2:660\n1255#2:668\n1236#2,4:686\n1208#2,2:690\n1236#2,4:692\n1252#2,2:708\n1255#2:716\n1878#2,3:734\n1#3:610\n1#3:647\n536#4:617\n521#4,6:618\n463#4:624\n413#4:625\n478#4:637\n424#4:638\n478#4:658\n424#4:659\n478#4:706\n424#4:707\n11308#5:643\n11643#5,3:644\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupV2DateUtil.kt\ncom/heytap/health/cardiovascular/util/QuicklyCheckupV2DateUtil$Companion\n*L\n379#1:648,10\n379#1:662,6\n379#1:669,17\n400#1:696,10\n400#1:710,6\n400#1:717,17\n60#1:593\n60#1:594,3\n63#1:597\n63#1:598,2\n66#1:600,9\n66#1:609\n66#1:611\n66#1:612\n73#1:613,4\n79#1:626,4\n87#1:630,3\n140#1:633,4\n192#1:639,4\n379#1:660,2\n379#1:668\n388#1:686,4\n401#1:690,2\n401#1:692,4\n400#1:708,2\n400#1:716\n408#1:734,3\n66#1:610\n76#1:617\n76#1:618,6\n79#1:624\n79#1:625\n192#1:637\n192#1:638\n379#1:658\n379#1:659\n400#1:706\n400#1:707\n325#1:643\n325#1:644,3\n*E\n"})
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/cardiovascular/util/QuicklyCheckupV2DateUtil$Companion$TimeStepType;", "", "<init>", "(Ljava/lang/String;I)V", "Day", "Month", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class TimeStepType {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ TimeStepType[] $VALUES;
            public static final TimeStepType Day = new TimeStepType("Day", 0);
            public static final TimeStepType Month = new TimeStepType("Month", 1);

            private static final /* synthetic */ TimeStepType[] $values() {
                return new TimeStepType[]{Day, Month};
            }

            static {
                TimeStepType[] timeStepTypeArr$values = $values();
                $VALUES = timeStepTypeArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(timeStepTypeArr$values);
            }

            private TimeStepType(String str, int i) {
            }

            @NotNull
            public static EnumEntries<TimeStepType> getEntries() {
                return $ENTRIES;
            }

            public static TimeStepType valueOf(String str) {
                return (TimeStepType) Enum.valueOf(TimeStepType.class, str);
            }

            public static TimeStepType[] values() {
                return (TimeStepType[]) $VALUES.clone();
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, d2 = {"Lcom/heytap/health/cardiovascular/util/QuicklyCheckupV2DateUtil$Companion$a;", "", "", "time", "hrValue", "", "isRisk", "sleepInTime", "", "wristTemp", "<init>", "(IIZLjava/lang/Integer;Ljava/lang/Float;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", "Z", "e", "()Z", "d", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Ljava/lang/Float;", "()Ljava/lang/Float;", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.cardiovascular.util.QuicklyCheckupV2DateUtil$Companion$a, reason: from toString */
        public static final /* data */ class SleepHrChartBar {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final int time;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            public final int hrValue;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            public final boolean isRisk;

            /* renamed from: d, reason: from kotlin metadata and from toString */
            @Nullable
            public final Integer sleepInTime;

            /* renamed from: e, reason: from kotlin metadata and from toString */
            @Nullable
            public final Float wristTemp;

            public SleepHrChartBar(int i, int i2, boolean z, @Nullable Integer num, @Nullable Float f) {
                this.time = i;
                this.hrValue = i2;
                this.isRisk = z;
                this.sleepInTime = num;
                this.wristTemp = f;
            }

            /* renamed from: a, reason: from getter */
            public final int getHrValue() {
                return this.hrValue;
            }

            @Nullable
            /* renamed from: b, reason: from getter */
            public final Integer getSleepInTime() {
                return this.sleepInTime;
            }

            /* renamed from: c, reason: from getter */
            public final int getTime() {
                return this.time;
            }

            @Nullable
            /* renamed from: d, reason: from getter */
            public final Float getWristTemp() {
                return this.wristTemp;
            }

            /* renamed from: e, reason: from getter */
            public final boolean getIsRisk() {
                return this.isRisk;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SleepHrChartBar)) {
                    return false;
                }
                SleepHrChartBar sleepHrChartBar = (SleepHrChartBar) other;
                return this.time == sleepHrChartBar.time && this.hrValue == sleepHrChartBar.hrValue && this.isRisk == sleepHrChartBar.isRisk && Intrinsics.areEqual(this.sleepInTime, sleepHrChartBar.sleepInTime) && Intrinsics.areEqual((Object) this.wristTemp, (Object) sleepHrChartBar.wristTemp);
            }

            public int hashCode() {
                int iHashCode = ((((Integer.hashCode(this.time) * 31) + Integer.hashCode(this.hrValue)) * 31) + Boolean.hashCode(this.isRisk)) * 31;
                Integer num = this.sleepInTime;
                int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                Float f = this.wristTemp;
                return iHashCode2 + (f != null ? f.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "SleepHrChartBar(time=" + this.time + ", hrValue=" + this.hrValue + ", isRisk=" + this.isRisk + ", sleepInTime=" + this.sleepInTime + ", wristTemp=" + this.wristTemp + ")";
            }
        }

        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\"\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0018\u0010\u001bR>\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007`\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/heytap/health/cardiovascular/util/QuicklyCheckupV2DateUtil$Companion$b;", "", "", "type", "curHrValue", "baseLine", "Ljava/util/LinkedHashMap;", "Lcom/heytap/health/cardiovascular/util/QuicklyCheckupV2DateUtil$Companion$a;", "Lkotlin/collections/LinkedHashMap;", "barData", "<init>", "(IILjava/lang/Integer;Ljava/util/LinkedHashMap;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "b", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Ljava/util/LinkedHashMap;", "()Ljava/util/LinkedHashMap;", "e", "(Ljava/util/LinkedHashMap;)V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.cardiovascular.util.QuicklyCheckupV2DateUtil$Companion$b, reason: from toString */
        public static final /* data */ class SleepHrChartInfo {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final int type;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            public final int curHrValue;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            @Nullable
            public final Integer baseLine;

            /* renamed from: d, reason: from kotlin metadata and from toString */
            @NotNull
            public LinkedHashMap<Integer, SleepHrChartBar> barData;

            public SleepHrChartInfo(int i, int i2, @Nullable Integer num, @NotNull LinkedHashMap<Integer, SleepHrChartBar> barData) {
                Intrinsics.checkNotNullParameter(barData, "barData");
                this.type = i;
                this.curHrValue = i2;
                this.baseLine = num;
                this.barData = barData;
            }

            @NotNull
            public final LinkedHashMap<Integer, SleepHrChartBar> a() {
                return this.barData;
            }

            @Nullable
            /* renamed from: b, reason: from getter */
            public final Integer getBaseLine() {
                return this.baseLine;
            }

            /* renamed from: c, reason: from getter */
            public final int getCurHrValue() {
                return this.curHrValue;
            }

            /* renamed from: d, reason: from getter */
            public final int getType() {
                return this.type;
            }

            public final void e(@NotNull LinkedHashMap<Integer, SleepHrChartBar> linkedHashMap) {
                Intrinsics.checkNotNullParameter(linkedHashMap, "<set-?>");
                this.barData = linkedHashMap;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SleepHrChartInfo)) {
                    return false;
                }
                SleepHrChartInfo sleepHrChartInfo = (SleepHrChartInfo) other;
                return this.type == sleepHrChartInfo.type && this.curHrValue == sleepHrChartInfo.curHrValue && Intrinsics.areEqual(this.baseLine, sleepHrChartInfo.baseLine) && Intrinsics.areEqual(this.barData, sleepHrChartInfo.barData);
            }

            public int hashCode() {
                int iHashCode = ((Integer.hashCode(this.type) * 31) + Integer.hashCode(this.curHrValue)) * 31;
                Integer num = this.baseLine;
                return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.barData.hashCode();
            }

            @NotNull
            public String toString() {
                return "SleepHrChartInfo(type=" + this.type + ", curHrValue=" + this.curHrValue + ", baseLine=" + this.baseLine + ", barData=" + this.barData + ")";
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class c {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[QuicklyCheckupV2CardType.values().length];
                try {
                    iArr[QuicklyCheckupV2CardType.ECG.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[QuicklyCheckupV2CardType.HEART_RATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[QuicklyCheckupV2CardType.REST_HEART_RATE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[QuicklyCheckupV2CardType.BLOOD_OXYGEN.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[QuicklyCheckupV2CardType.VASCULAR.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[QuicklyCheckupV2CardType.VASCULAR_AGE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[QuicklyCheckupV2CardType.BLOOD_PRESSURE.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[QuicklyCheckupV2CardType.SLEEP_SCORE.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[QuicklyCheckupV2CardType.SLEEP_RECOVERY.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[QuicklyCheckupV2CardType.SLEEP_SNORE.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[QuicklyCheckupV2CardType.SLEEP_BASE_HEART_RATE.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[QuicklyCheckupV2CardType.WRIST_TEMPERATURE.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[QuicklyCheckupV2CardType.HRV.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[QuicklyCheckupV2CardType.WEEK_HRV.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[QuicklyCheckupV2CardType.HRV_FOCUS_ACTION.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final boolean m(TimeToIntValueInfoWithBaseLine it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.getValue() <= 0) {
                return false;
            }
            int lowLine = it.getLowLine();
            int highLine = it.getHighLine();
            int value = it.getValue();
            return lowLine > value || value > highLine;
        }

        @NotNull
        public final LinkedHashMap<QuicklyCheckupV2CardType, Boolean> b(@NotNull List<? extends QuicklyCheckupV2CardType> list, @NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            Intrinsics.checkNotNullParameter(record, "record");
            LinkedHashMap<QuicklyCheckupV2CardType, Boolean> linkedHashMap = new LinkedHashMap<>();
            for (QuicklyCheckupV2CardType quicklyCheckupV2CardType : list) {
                linkedHashMap.put(quicklyCheckupV2CardType, QuicklyCheckupV2DateUtil.INSTANCE.j(quicklyCheckupV2CardType).a(record));
            }
            return linkedHashMap;
        }

        @NotNull
        public final List<Boolean> c(int value, int size) {
            String binaryString = Integer.toBinaryString(value);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%32s", Arrays.copyOf(new Object[]{binaryString}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            char[] charArray = StringsKt.replace$default(str, ' ', '0', false, 4, (Object) null).toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            ArrayList arrayList = new ArrayList(charArray.length);
            for (char c2 : charArray) {
                arrayList.add(Boolean.valueOf(c2 == '1'));
            }
            return CollectionsKt.takeLast(arrayList, size);
        }

        @NotNull
        public final List<QuicklyCheckupV2CardType> d(@NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(g(record));
            arrayList.addAll(k(record));
            arrayList.addAll(i());
            return CollectionsKt.toList(arrayList);
        }

        @NotNull
        public final List<String> e(@NotNull Context context, @NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(record, "record");
            List<QuicklyCheckupV2CardType> listD = d(record);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
            Iterator<T> it = listD.iterator();
            while (it.hasNext()) {
                arrayList.add(QuicklyCheckupV2DateUtil.INSTANCE.j((QuicklyCheckupV2CardType) it.next()).b().invoke(record, context.getResources()));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                Pair pair = (Pair) obj;
                if (Intrinsics.areEqual(pair.getFirst(), Boolean.TRUE) && pair.getSecond() != null) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                String str = (String) ((Pair) it2.next()).getSecond();
                if (str != null) {
                    arrayList3.add(str);
                }
            }
            return arrayList3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final LinkedHashMap<QuicklyCheckupV2CardType, String> f(@NotNull Context context, @NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(record, "record");
            List<QuicklyCheckupV2CardType> listD = d(record);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (QuicklyCheckupV2CardType quicklyCheckupV2CardType : listD) {
                linkedHashMap.put(quicklyCheckupV2CardType, QuicklyCheckupV2DateUtil.INSTANCE.j(quicklyCheckupV2CardType).b().invoke(record, context.getResources()));
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (Intrinsics.areEqual(((Pair) entry.getValue()).getFirst(), Boolean.TRUE) && ((Pair) entry.getValue()).getSecond() != null) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap<QuicklyCheckupV2CardType, String> linkedHashMap3 = new LinkedHashMap<>(MapsKt.mapCapacity(linkedHashMap2.size()));
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                linkedHashMap3.put(entry2.getKey(), (String) ((Pair) entry2.getValue()).getSecond());
            }
            return linkedHashMap3;
        }

        @NotNull
        public final List<QuicklyCheckupV2CardType> g(@NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            QuicklyCheckupV2CardType quicklyCheckupV2CardType = QuicklyCheckupV2CardType.ECG;
            QuicklyCheckupV2CardType quicklyCheckupV2CardType2 = QuicklyCheckupV2CardType.HEART_RATE;
            QuicklyCheckupV2CardType quicklyCheckupV2CardType3 = QuicklyCheckupV2CardType.REST_HEART_RATE;
            QuicklyCheckupV2CardType quicklyCheckupV2CardType4 = QuicklyCheckupV2CardType.BLOOD_OXYGEN;
            QuicklyCheckupV2CardType quicklyCheckupV2CardType5 = QuicklyCheckupV2CardType.VASCULAR;
            QuicklyCheckupV2CardType quicklyCheckupV2CardType6 = QuicklyCheckupV2CardType.VASCULAR_AGE;
            List<QuicklyCheckupV2CardType> listMutableListOf = CollectionsKt.mutableListOf(quicklyCheckupV2CardType, quicklyCheckupV2CardType2, quicklyCheckupV2CardType3, quicklyCheckupV2CardType4, quicklyCheckupV2CardType5, quicklyCheckupV2CardType6);
            b.Companion aVar = b.INSTANCE;
            if (aVar.o(record)) {
                listMutableListOf.remove(quicklyCheckupV2CardType);
            }
            if (aVar.q(record)) {
                listMutableListOf.remove(quicklyCheckupV2CardType5);
                listMutableListOf.remove(quicklyCheckupV2CardType6);
            }
            return listMutableListOf;
        }

        @Nullable
        public final Integer h(@Nullable Integer type) {
            if (type != null && type.intValue() == 1) {
                return Integer.valueOf(R$string.health_cardiovascular_60s_v2_hrv_focus_action_stay_up);
            }
            if (type != null && type.intValue() == 2) {
                return Integer.valueOf(R$string.health_cardiovascular_60s_v2_hrv_focus_action_less_activity);
            }
            if (type != null && type.intValue() == 3) {
                return Integer.valueOf(R$string.health_cardiovascular_60s_v2_hrv_focus_action_pressure_overload);
            }
            return null;
        }

        @NotNull
        public final List<QuicklyCheckupV2CardType> i() {
            return CollectionsKt.listOf((Object[]) new QuicklyCheckupV2CardType[]{QuicklyCheckupV2CardType.HRV, QuicklyCheckupV2CardType.WEEK_HRV, QuicklyCheckupV2CardType.HRV_FOCUS_ACTION});
        }

        @NotNull
        public final mdf j(@NotNull QuicklyCheckupV2CardType cardType) {
            Intrinsics.checkNotNullParameter(cardType, "cardType");
            switch (c.$EnumSwitchMapping$0[cardType.ordinal()]) {
                case 1:
                    return mdf.d.b;
                case 2:
                    return mdf.e.b;
                case 3:
                    return mdf.i.b;
                case 4:
                    return mdf.a.b;
                case 5:
                    return mdf.m.b;
                case 6:
                    return mdf.n.b;
                case 7:
                    return mdf.b.b;
                case 8:
                    return mdf.k.b;
                case 9:
                    return mdf.c.b;
                case 10:
                    return mdf.l.b;
                case 11:
                    return mdf.j.b;
                case 12:
                    return mdf.o.b;
                case 13:
                    return mdf.g.b;
                case 14:
                    return mdf.h.b;
                case 15:
                    return mdf.f.b;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        @NotNull
        public final List<QuicklyCheckupV2CardType> k(@NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            QuicklyCheckupV2CardType quicklyCheckupV2CardType = QuicklyCheckupV2CardType.SLEEP_SCORE;
            QuicklyCheckupV2CardType quicklyCheckupV2CardType2 = QuicklyCheckupV2CardType.SLEEP_RECOVERY;
            QuicklyCheckupV2CardType quicklyCheckupV2CardType3 = QuicklyCheckupV2CardType.SLEEP_SNORE;
            List<QuicklyCheckupV2CardType> listMutableListOf = CollectionsKt.mutableListOf(quicklyCheckupV2CardType, quicklyCheckupV2CardType2, quicklyCheckupV2CardType3, QuicklyCheckupV2CardType.SLEEP_BASE_HEART_RATE, QuicklyCheckupV2CardType.WRIST_TEMPERATURE);
            if (o(record)) {
                listMutableListOf.remove(quicklyCheckupV2CardType2);
            }
            if (b.INSTANCE.p(record)) {
                listMutableListOf.remove(quicklyCheckupV2CardType3);
            }
            return listMutableListOf;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:185:0x03fa  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00d4  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00d7  */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final SleepHrChartInfo l(@Nullable TempCrossAnalysis tempCrossAnalysis, @NotNull List<TimeToIntValueInfoWithBaseLine> historyInfo) {
            Object[] objArr;
            long j;
            LocalDate localDateO;
            List listReversed;
            LinkedHashMap linkedHashMap;
            boolean z;
            SleepHrChartInfo sleepHrChartInfo;
            Collection<SleepHrChartBar> collectionValues;
            SleepHrChartBar sleepHrChartBar;
            MultipleSignsAnalysis analysisResult;
            List listReversed2;
            Integer num;
            MultipleSignsAnalysis analysisResult2;
            List<SignsData> details;
            Object next;
            List<Integer> baselines;
            Collection<SleepHrChartBar> collectionValues2;
            SleepHrChartBar sleepHrChartBar2;
            MultipleSignsAnalysis analysisResult3;
            Intrinsics.checkNotNullParameter(historyInfo, "historyInfo");
            new Function1() { // from class: com.oplus.aiunit.vision.phf
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(QuicklyCheckupV2DateUtil.Companion.m((TimeToIntValueInfoWithBaseLine) obj));
                }
            };
            Set of = SetsKt.setOf((Object[]) new String[]{"feverStart", "feverIncr", "feverDecr", "feverEnd"});
            Set of2 = SetsKt.setOf("stayHr");
            SleepHrChartInfo sleepHrChartInfo2 = 0;
            sleepHrChartInfo2 = 0;
            sleepHrChartInfo2 = 0;
            if (tempCrossAnalysis != null) {
                Set setPlus = SetsKt.plus(of, (Iterable) of2);
                MultipleSignsAnalysis analysisResult4 = tempCrossAnalysis.getAnalysisResult();
                objArr = CollectionsKt.contains(setPlus, analysisResult4 != null ? analysisResult4.getCode() : null);
            }
            int hrValue = -1;
            if (objArr == true) {
                if (CollectionsKt.contains(of2, (tempCrossAnalysis == null || (analysisResult3 = tempCrossAnalysis.getAnalysisResult()) == null) ? null : analysisResult3.getCode())) {
                    LinkedHashMap<Integer, SleepHrChartBar> linkedHashMapA = a.a(tempCrossAnalysis != null ? tempCrossAnalysis.getAnalysisResult() : null);
                    if (linkedHashMapA != null && (collectionValues2 = linkedHashMapA.values()) != null && (sleepHrChartBar2 = (SleepHrChartBar) CollectionsKt.lastOrNull(collectionValues2)) != null) {
                        hrValue = sleepHrChartBar2.getHrValue();
                    }
                    if (linkedHashMapA != null) {
                        if (tempCrossAnalysis == null || (analysisResult2 = tempCrossAnalysis.getAnalysisResult()) == null || (details = analysisResult2.getDetails()) == null) {
                            num = null;
                            sleepHrChartInfo = new SleepHrChartInfo(1, hrValue, num != null ? Integer.valueOf(((num.intValue() * 60) + 14400) % 86400) : null, linkedHashMapA);
                            sleepHrChartInfo2 = sleepHrChartInfo;
                        } else {
                            Iterator<T> it = details.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                int type = DataType.INSLEEP.getType();
                                Integer type2 = ((SignsData) next).getType();
                                if (type2 != null && type == type2.intValue()) {
                                    break;
                                }
                            }
                            SignsData signsData = (SignsData) next;
                            if (signsData != null && (baselines = signsData.getBaselines()) != null) {
                                num = (Integer) CollectionsKt.lastOrNull((List) baselines);
                            }
                            sleepHrChartInfo = new SleepHrChartInfo(1, hrValue, num != null ? Integer.valueOf(((num.intValue() * 60) + 14400) % 86400) : null, linkedHashMapA);
                            sleepHrChartInfo2 = sleepHrChartInfo;
                        }
                    }
                } else if (CollectionsKt.contains(of, (tempCrossAnalysis == null || (analysisResult = tempCrossAnalysis.getAnalysisResult()) == null) ? null : analysisResult.getCode())) {
                    LinkedHashMap<Integer, SleepHrChartBar> linkedHashMapB = a.b(tempCrossAnalysis != null ? tempCrossAnalysis.getAnalysisResult() : null);
                    if (linkedHashMapB != null && (collectionValues = linkedHashMapB.values()) != null && (sleepHrChartBar = (SleepHrChartBar) CollectionsKt.lastOrNull(collectionValues)) != null) {
                        hrValue = sleepHrChartBar.getHrValue();
                    }
                    if (linkedHashMapB != null) {
                        sleepHrChartInfo = new SleepHrChartInfo(2, hrValue, null, linkedHashMapB);
                        sleepHrChartInfo2 = sleepHrChartInfo;
                    }
                }
                if (sleepHrChartInfo2 != 0) {
                    LinkedHashMap<Integer, SleepHrChartBar> linkedHashMapA2 = sleepHrChartInfo2.a();
                    TimeStepType timeStepType = TimeStepType.Day;
                    Iterator<T> it2 = sleepHrChartInfo2.a().entrySet().iterator();
                    if (!it2.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int iIntValue = ((Number) ((Map.Entry) it2.next()).getKey()).intValue();
                    while (it2.hasNext()) {
                        int iIntValue2 = ((Number) ((Map.Entry) it2.next()).getKey()).intValue();
                        if (iIntValue < iIntValue2) {
                            iIntValue = iIntValue2;
                        }
                    }
                    if (linkedHashMapA2.isEmpty()) {
                        listReversed2 = CollectionsKt.emptyList();
                    } else {
                        LocalDate localDateT = timeStepType == TimeStepType.Day ? z45.t(iIntValue * 1000) : z45.o(z45.t(iIntValue * 1000));
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMapA2.size()));
                        Iterator<T> it3 = linkedHashMapA2.entrySet().iterator();
                        while (it3.hasNext()) {
                            Map.Entry entry = (Map.Entry) it3.next();
                            linkedHashMap2.put(timeStepType == TimeStepType.Day ? z45.t(((Number) entry.getKey()).longValue() * 1000) : z45.o(z45.t(((Number) entry.getKey()).longValue() * 1000)), entry.getValue());
                        }
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        for (int i = 0; i < 7; i++) {
                            LocalDate localDateMinusDays = timeStepType == TimeStepType.Day ? localDateT.minusDays(i) : localDateT.minusMonths(i);
                            if (linkedHashMap2.containsKey(localDateMinusDays)) {
                                Object obj = linkedHashMap2.get(localDateMinusDays);
                                Intrinsics.checkNotNull(obj);
                                linkedHashMap3.put(localDateMinusDays, obj);
                            } else {
                                Intrinsics.checkNotNull(localDateMinusDays);
                                linkedHashMap3.put(localDateMinusDays, new SleepHrChartBar((int) (z45.n(localDateMinusDays) / 1000), -1, false, null, null));
                            }
                        }
                        Collection collectionValues3 = linkedHashMap3.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
                        listReversed2 = CollectionsKt.reversed(collectionValues3);
                    }
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    for (Object obj2 : listReversed2) {
                        linkedHashMap4.put(Integer.valueOf(((SleepHrChartBar) obj2).getTime()), obj2);
                    }
                    sleepHrChartInfo2.e(linkedHashMap4);
                }
                f2b.c("QuicklyCheckupV2DateUtil", "getSleepHrChartData() hasAnalysisData result = " + sleepHrChartInfo2);
                return sleepHrChartInfo2;
            }
            if (historyInfo.isEmpty()) {
                f2b.c("QuicklyCheckupV2DateUtil", "getSleepHrChartData() no analysisData and historyInfo, return null");
                return null;
            }
            TimeToIntValueInfoWithBaseLine timeToIntValueInfoWithBaseLine = (TimeToIntValueInfoWithBaseLine) CollectionsKt.lastOrNull((List) historyInfo);
            int value = timeToIntValueInfoWithBaseLine != null ? timeToIntValueInfoWithBaseLine.getValue() : -1;
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            List<TimeToIntValueInfoWithBaseLine> list = historyInfo;
            LinkedHashMap linkedHashMap6 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj3 : list) {
                linkedHashMap6.put(Integer.valueOf(((TimeToIntValueInfoWithBaseLine) obj3).getTime()), obj3);
            }
            TimeStepType timeStepType2 = TimeStepType.Day;
            Iterator<T> it4 = list.iterator();
            if (!it4.hasNext()) {
                throw new NoSuchElementException();
            }
            int time = ((TimeToIntValueInfoWithBaseLine) it4.next()).getTime();
            while (it4.hasNext()) {
                int time2 = ((TimeToIntValueInfoWithBaseLine) it4.next()).getTime();
                if (time < time2) {
                    time = time2;
                }
            }
            if (linkedHashMap6.isEmpty()) {
                listReversed = CollectionsKt.emptyList();
            } else {
                if (timeStepType2 == TimeStepType.Day) {
                    j = 1000;
                    localDateO = z45.t(time * 1000);
                } else {
                    j = 1000;
                    localDateO = z45.o(z45.t(time * 1000));
                }
                LinkedHashMap linkedHashMap7 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap6.size()));
                for (Map.Entry entry2 : linkedHashMap6.entrySet()) {
                    linkedHashMap7.put(timeStepType2 == TimeStepType.Day ? z45.t(((Number) entry2.getKey()).longValue() * j) : z45.o(z45.t(((Number) entry2.getKey()).longValue() * j)), entry2.getValue());
                }
                LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                int i2 = 0;
                while (i2 < 7) {
                    LocalDate localDateMinusDays2 = timeStepType2 == TimeStepType.Day ? localDateO.minusDays(i2) : localDateO.minusMonths(i2);
                    if (linkedHashMap7.containsKey(localDateMinusDays2)) {
                        Object obj4 = linkedHashMap7.get(localDateMinusDays2);
                        Intrinsics.checkNotNull(obj4);
                        linkedHashMap8.put(localDateMinusDays2, obj4);
                        linkedHashMap = linkedHashMap7;
                    } else {
                        Intrinsics.checkNotNull(localDateMinusDays2);
                        linkedHashMap = linkedHashMap7;
                        linkedHashMap8.put(localDateMinusDays2, new TimeToIntValueInfoWithBaseLine((int) (z45.n(localDateMinusDays2) / 1000), -1, 0, 0));
                    }
                    i2++;
                    linkedHashMap7 = linkedHashMap;
                }
                Collection collectionValues4 = linkedHashMap8.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues4, "<get-values>(...)");
                listReversed = CollectionsKt.reversed(collectionValues4);
            }
            int i3 = 0;
            for (Object obj5 : listReversed) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                TimeToIntValueInfoWithBaseLine timeToIntValueInfoWithBaseLine2 = (TimeToIntValueInfoWithBaseLine) obj5;
                if (timeToIntValueInfoWithBaseLine2.getValue() <= 0 || timeToIntValueInfoWithBaseLine2.getHighLine() <= 0) {
                    z = false;
                } else {
                    int lowLine = timeToIntValueInfoWithBaseLine2.getLowLine();
                    int highLine = timeToIntValueInfoWithBaseLine2.getHighLine();
                    int value2 = timeToIntValueInfoWithBaseLine2.getValue();
                    if (lowLine > value2 || value2 > highLine) {
                        z = true;
                    }
                }
                f2b.c("QuicklyCheckupV2DateUtil", "getSleepHrChartData() historyInfo index = " + i3 + " isRisk = " + z);
                linkedHashMap5.put(Integer.valueOf(timeToIntValueInfoWithBaseLine2.getTime()), new SleepHrChartBar(timeToIntValueInfoWithBaseLine2.getTime(), timeToIntValueInfoWithBaseLine2.getValue(), z, null, null));
                i3 = i4;
            }
            SleepHrChartInfo sleepHrChartInfo3 = new SleepHrChartInfo(3, value, null, linkedHashMap5);
            f2b.c("QuicklyCheckupV2DateUtil", "getSleepHrChartData() historyInfo result = " + sleepHrChartInfo3);
            return sleepHrChartInfo3;
        }

        public final boolean n(@NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            List<QuicklyCheckupV2CardType> listD = d(record);
            if ((listD instanceof Collection) && listD.isEmpty()) {
                return true;
            }
            Iterator<T> it = listD.iterator();
            while (it.hasNext()) {
                if (QuicklyCheckupV2DateUtil.INSTANCE.j((QuicklyCheckupV2CardType) it.next()).a(record) == null) {
                    return false;
                }
            }
            return true;
        }

        public final boolean o(@NotNull AssessmentRecord data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return true;
        }

        public final void p(@Nullable AssessmentRecord data) {
            TimeToIntValueInfoWithBaseLine timeToIntValueInfoWithBaseLine;
            if (data == null) {
                f2b.c("QuicklyCheckupV2DateUtil", "logRecordDetail() data is null");
                return;
            }
            String strF = z45.F(data.getEndTimestamp());
            b.Companion aVar = b.INSTANCE;
            CardioHistoryInfo cardioHistoryInfo = (CardioHistoryInfo) aVar.u(data.getCardioHistoryInfo(), CardioHistoryInfo.class);
            List<EcgHistoryInfo> ecgAbnormalHistoryList = cardioHistoryInfo != null ? cardioHistoryInfo.getEcgAbnormalHistoryList() : null;
            f2b.c("QuicklyCheckupV2DateUtil", "time=" + strF + "; type=Ecg ; data : ecgResult=" + data.getEcgDiagnosisResults() + " ecgHistoryList=" + (ecgAbnormalHistoryList != null ? CollectionsKt.joinToString$default(ecgAbnormalHistoryList, null, null, null, 0, null, null, 63, null) : null));
            List<TimeToIntValueInfoWithBaseLine> restHeartRateHistoryList = cardioHistoryInfo != null ? cardioHistoryInfo.getRestHeartRateHistoryList() : null;
            f2b.c("QuicklyCheckupV2DateUtil", "time=" + strF + "; type=RestHr ; data : lastData=" + ((restHeartRateHistoryList == null || (timeToIntValueInfoWithBaseLine = (TimeToIntValueInfoWithBaseLine) CollectionsKt.lastOrNull((List) restHeartRateHistoryList)) == null) ? null : Integer.valueOf(timeToIntValueInfoWithBaseLine.getValue())) + ", historyList=" + (restHeartRateHistoryList != null ? CollectionsKt.joinToString$default(restHeartRateHistoryList, null, null, null, 0, null, null, 63, null) : null));
            List<TimeToFloatValueInfo> pwvHistoryAvgList = cardioHistoryInfo != null ? cardioHistoryInfo.getPwvHistoryAvgList() : null;
            f2b.c("QuicklyCheckupV2DateUtil", "time=" + strF + "; type=Vascular ; data : pwv=" + data.getPwv() + ", pwvHistoryList=" + (pwvHistoryAvgList != null ? CollectionsKt.joinToString$default(pwvHistoryAvgList, null, null, null, 0, null, null, 63, null) : null));
            VascularAgeInfo vascularAgeInfo = (VascularAgeInfo) aVar.u(data.getVascularAgeInfo(), VascularAgeInfo.class);
            StringBuilder sb = new StringBuilder();
            sb.append("time=");
            sb.append(strF);
            sb.append("; type=VascularAge ; data : vascularAgeInfo=");
            sb.append(vascularAgeInfo);
            f2b.c("QuicklyCheckupV2DateUtil", sb.toString());
            f2b.c("QuicklyCheckupV2DateUtil", "time=" + strF + "; type=BloodPressure ; data : bloodPressureInfo=" + ((BloodPressureInfo) aVar.u(data.getBloodPressureInfo(), BloodPressureInfo.class)));
            SingleSleepInfo singleSleepInfo = (SingleSleepInfo) aVar.u(data.getSingleSleepInfo(), SingleSleepInfo.class);
            ScoreAnalysis scoreAnalysis = (ScoreAnalysis) aVar.u(data.getScoreAnalysis(), ScoreAnalysis.class);
            MultipleSignsAnalysis multipleSignsAnalysis = (MultipleSignsAnalysis) aVar.u(data.getSleepCrossAnalysis(), MultipleSignsAnalysis.class);
            f2b.c("QuicklyCheckupV2DateUtil", "time=" + strF + "; type=SleepScore ; data : singleSleepInfo=" + singleSleepInfo);
            f2b.c("QuicklyCheckupV2DateUtil", "time=" + strF + "; type=SleepScore ; data : historyList=" + scoreAnalysis);
            f2b.c("QuicklyCheckupV2DateUtil", "time=" + strF + "; type=SleepScore ; data : sleepCrossAnalysis=" + multipleSignsAnalysis);
            f2b.c("QuicklyCheckupV2DateUtil", "time=" + strF + "; type=BodyRecovery ; data : bodyRecoveryInfo=" + ((BodyRecoveryInfo) aVar.u(data.getBodyRecoveryInfo(), BodyRecoveryInfo.class)));
            SingleOsaInfo singleOsaInfo = (SingleOsaInfo) aVar.u(data.getSingleOsaInfo(), SingleOsaInfo.class);
            SnoreAnalysis snoreAnalysis = (SnoreAnalysis) aVar.u(data.getSnoreAnalysis(), SnoreAnalysis.class);
            f2b.c("QuicklyCheckupV2DateUtil", "time=" + strF + "; type=SleepSnore ; data : singleOsaInfo=" + singleOsaInfo);
            f2b.c("QuicklyCheckupV2DateUtil", "time=" + strF + "; type=SleepSnore ; data : weekSnore=" + snoreAnalysis);
            List<TimeToIntValueInfoWithBaseLine> sleepHeartRateHistoryList = cardioHistoryInfo != null ? cardioHistoryInfo.getSleepHeartRateHistoryList() : null;
            TempCrossAnalysis tempCrossAnalysis = (TempCrossAnalysis) aVar.u(data.getTempCrossAnalysis(), TempCrossAnalysis.class);
            f2b.c("QuicklyCheckupV2DateUtil", "time=" + strF + "; type=SleepBaseHr ; data : sleepHrHistoryList=" + (sleepHeartRateHistoryList != null ? CollectionsKt.joinToString$default(sleepHeartRateHistoryList, null, null, null, 0, null, null, 63, null) : null));
            f2b.c("QuicklyCheckupV2DateUtil", "time=" + strF + "; type=SleepBaseHr ; data : tempCrossAnalysis=" + tempCrossAnalysis);
            f2b.c("QuicklyCheckupV2DateUtil", "time=" + strF + "; type=WristTemp ; data : wristTemperatureInfo=" + ((WristTemperatureInfo) aVar.u(data.getWristTemperatureInfo(), WristTemperatureInfo.class)));
            f2b.c("QuicklyCheckupV2DateUtil", "time=" + strF + "; type=HrvState ; data : hrvInfo=" + ((HrvInfo) aVar.u(data.getHrvInfo(), HrvInfo.class)));
        }

        public Companion() {
        }
    }
}
