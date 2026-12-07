package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0014\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t*\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\r\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b\r\u0010\b\u001a\u0011\u0010\u000e\u001a\u00020\n*\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0014\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b\u0014\u0010\b\u001a\u0019\u0010\u0010\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0016\u001a\u0011\u0010\u0017\u001a\u00020\u0000*\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u0019\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b\u0019\u0010\b\u001a\u0011\u0010\u0011\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b\u0011\u0010\b\u001a\u0011\u0010\u001a\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b\u001a\u0010\b\u001a\u0011\u0010\u001b\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b\u001b\u0010\b\u001a\u0011\u0010\u001c\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b\u001c\u0010\b\u001a\u0011\u0010\u001d\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b\u001d\u0010\b¨\u0006\u001e"}, d2 = {"", "k", "(Ljava/lang/String;)Ljava/lang/String;", "", "j", "(Ljava/lang/String;)Z", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", "e", "(Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;)Z", "", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;)Ljava/util/Set;", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "g", "(Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;)Z", "f", DBTableConstants.BreathRateTable.CONFIG, "(Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;I)Z", "o", "(Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "c", TtmlNode.TAG_P, "n", "d", "hrv_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataUtil.kt\ncom/heytap/health/hrv/util/DataUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,287:1\n1617#2,9:288\n1869#2:297\n1870#2:299\n1626#2:300\n1#3:298\n*S KotlinDebug\n*F\n+ 1 DataUtil.kt\ncom/heytap/health/hrv/util/DataUtilKt\n*L\n122#1:288,9\n122#1:297\n122#1:299\n122#1:300\n122#1:298\n*E\n"})
/* loaded from: classes10.dex */
public final class z35 {
    public static final boolean a(@NotNull PhysicalMentalAchievement physicalMentalAchievement, int i) {
        Intrinsics.checkNotNullParameter(physicalMentalAchievement, "<this>");
        return l(physicalMentalAchievement).contains(Integer.valueOf(i));
    }

    public static final boolean b(@NotNull PhysicalMentalAchievement physicalMentalAchievement) {
        Intrinsics.checkNotNullParameter(physicalMentalAchievement, "<this>");
        return physicalMentalAchievement.getPhysicalMentalAvg() >= 50;
    }

    public static final boolean c(@NotNull PhysicalMentalAchievement physicalMentalAchievement) {
        Intrinsics.checkNotNullParameter(physicalMentalAchievement, "<this>");
        return (f(physicalMentalAchievement) && a(physicalMentalAchievement, 2)) ? !e(physicalMentalAchievement) && physicalMentalAchievement.getRegularBedTime() > 0 && physicalMentalAchievement.getRegularBedTime() <= physicalMentalAchievement.getRegularBedTimeGoal() : physicalMentalAchievement.getSleepDuration() >= 420;
    }

    public static final boolean d(@NotNull PhysicalMentalAchievement physicalMentalAchievement) {
        Intrinsics.checkNotNullParameter(physicalMentalAchievement, "<this>");
        return (f(physicalMentalAchievement) && a(physicalMentalAchievement, 9)) ? physicalMentalAchievement.getSunshineGoal() != 0 && physicalMentalAchievement.getSunshine() >= physicalMentalAchievement.getSunshineGoal() : physicalMentalAchievement.getRelaxDurationGoal() != 0 && physicalMentalAchievement.getRelaxDuration() >= RangesKt.coerceAtLeast(physicalMentalAchievement.getRelaxDurationGoal(), 2);
    }

    public static final boolean e(@NotNull PhysicalMentalAchievement physicalMentalAchievement) {
        Intrinsics.checkNotNullParameter(physicalMentalAchievement, "<this>");
        if (physicalMentalAchievement.getProgress() > 0) {
            return false;
        }
        Set<Integer> setL = l(physicalMentalAchievement);
        if (setL.isEmpty()) {
            return physicalMentalAchievement.getLevel() == 0 && physicalMentalAchievement.getPhysicalMentalAvg() == 0 && physicalMentalAchievement.getStep() == 0 && physicalMentalAchievement.getActivityCount() == 0 && physicalMentalAchievement.getSleepDuration() == 0 && physicalMentalAchievement.getRelaxDuration() == 0 && physicalMentalAchievement.getSunshine() == 0 && physicalMentalAchievement.getRegularBedTime() == 0 && physicalMentalAchievement.getExercise() == 0 && physicalMentalAchievement.getCalorie() == 0 && !h(physicalMentalAchievement);
        }
        boolean z = setL.contains(1) && physicalMentalAchievement.getPhysicalMentalAvg() > 0;
        if (setL.contains(2)) {
            z = z || physicalMentalAchievement.getRegularBedTime() > 0;
        }
        if (setL.contains(3)) {
            z = z || physicalMentalAchievement.getSleepDuration() > 0;
        }
        if (setL.contains(4)) {
            z = z || physicalMentalAchievement.getStep() > 0;
        }
        if (setL.contains(5)) {
            z = z || physicalMentalAchievement.getExercise() > 0;
        }
        if (setL.contains(6)) {
            z = z || physicalMentalAchievement.getCalorie() > 0;
        }
        if (setL.contains(7)) {
            z = z || physicalMentalAchievement.getActivityCount() > 0;
        }
        if (setL.contains(8)) {
            z = z || physicalMentalAchievement.getRelaxDuration() > 0;
        }
        if (setL.contains(9)) {
            z = z || physicalMentalAchievement.getSunshine() > 0;
        }
        return (z || h(physicalMentalAchievement)) ? false : true;
    }

    public static final boolean f(@NotNull PhysicalMentalAchievement physicalMentalAchievement) {
        Intrinsics.checkNotNullParameter(physicalMentalAchievement, "<this>");
        return physicalMentalAchievement.getStatsVersion() > 0;
    }

    public static final boolean g(@NotNull PhysicalMentalAchievement a, @NotNull PhysicalMentalAchievement b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return a.getDate() == b.getDate() && a.getProgress() == b.getProgress() && a.getShouldSkipToday() == b.getShouldSkipToday() && a.getLevel() == b.getLevel() && a.getPhysicalMentalAvg() == b.getPhysicalMentalAvg() && a.getStatusLevel() == b.getStatusLevel() && a.getVitalityAvg() == b.getVitalityAvg() && a.getVitalityGoal() == b.getVitalityGoal() && a.getStep() == b.getStep() && a.getStepGoal() == b.getStepGoal() && a.getActivityCount() == b.getActivityCount() && a.getActivityCountGoal() == b.getActivityCountGoal() && a.getSleepDuration() == b.getSleepDuration() && a.getSleepDurationGoalMin() == b.getSleepDurationGoalMin() && a.getSleepDurationGoalMax() == b.getSleepDurationGoalMax() && a.getRelaxDuration() == b.getRelaxDuration() && a.getRelaxDurationGoal() == b.getRelaxDurationGoal() && a.getSunshine() == b.getSunshine() && a.getSunshineGoal() == b.getSunshineGoal() && a.getRegularBedTime() == b.getRegularBedTime() && a.getRegularBedTimeGoal() == b.getRegularBedTimeGoal() && a.getExercise() == b.getExercise() && a.getExerciseGoal() == b.getExerciseGoal() && a.getCalorie() == b.getCalorie() && a.getCalorieGoal() == b.getCalorieGoal() && Intrinsics.areEqual(a.getTargetItemDisplay(), b.getTargetItemDisplay());
    }

    public static final boolean h(@NotNull PhysicalMentalAchievement physicalMentalAchievement) {
        Intrinsics.checkNotNullParameter(physicalMentalAchievement, "<this>");
        return physicalMentalAchievement.getShouldSkipToday() == 1;
    }

    public static final boolean i(@NotNull PhysicalMentalAchievement physicalMentalAchievement) {
        Intrinsics.checkNotNullParameter(physicalMentalAchievement, "<this>");
        return physicalMentalAchievement.getDate() == wv8.a.d(System.currentTimeMillis());
    }

    public static final boolean j(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return (Intrinsics.areEqual(str, "0") || Intrinsics.areEqual(str, AbstractJsonLexerKt.NULL)) ? false : true;
    }

    @NotNull
    public static final String k(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Context contextA = jf8.a();
        if (!Intrinsics.areEqual(str, "0") && !Intrinsics.areEqual(str, AbstractJsonLexerKt.NULL)) {
            return str;
        }
        String string = contextA.getString(com.heytap.health.hrv.R$string.health_hrv_status_no_data);
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static final Set<Integer> l(PhysicalMentalAchievement physicalMentalAchievement) {
        if (StringsKt.isBlank(physicalMentalAchievement.getTargetItemDisplay())) {
            return SetsKt.emptySet();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.trim((CharSequence) physicalMentalAchievement.getTargetItemDisplay()).toString(), (CharSequence) "["), (CharSequence) "]"), new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) it.next()).toString());
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        return CollectionsKt.toSet(arrayList);
    }

    public static final int m(@NotNull PhysicalMentalAchievement physicalMentalAchievement) {
        Intrinsics.checkNotNullParameter(physicalMentalAchievement, "<this>");
        if (h(physicalMentalAchievement)) {
            return 100;
        }
        return physicalMentalAchievement.getProgress();
    }

    public static final boolean n(@NotNull PhysicalMentalAchievement physicalMentalAchievement) {
        Intrinsics.checkNotNullParameter(physicalMentalAchievement, "<this>");
        return physicalMentalAchievement.getActivityCountGoal() != 0 && physicalMentalAchievement.getActivityCount() >= physicalMentalAchievement.getActivityCountGoal();
    }

    @NotNull
    public static final String o(@NotNull PhysicalMentalAchievement physicalMentalAchievement) {
        Intrinsics.checkNotNullParameter(physicalMentalAchievement, "<this>");
        Context contextA = jf8.a();
        switch (physicalMentalAchievement.getTodaySkipReason()) {
            case 1:
                String string = contextA.getString(com.heytap.health.hrv.R$string.health_hrv_skip_today_item1);
                Intrinsics.checkNotNull(string);
                return string;
            case 2:
                String string2 = contextA.getString(com.heytap.health.hrv.R$string.health_hrv_skip_today_item2);
                Intrinsics.checkNotNull(string2);
                return string2;
            case 3:
                String string3 = contextA.getString(com.heytap.health.hrv.R$string.health_hrv_skip_today_item3);
                Intrinsics.checkNotNull(string3);
                return string3;
            case 4:
                String string4 = contextA.getString(com.heytap.health.hrv.R$string.health_hrv_skip_today_item4);
                Intrinsics.checkNotNull(string4);
                return string4;
            case 5:
                String string5 = contextA.getString(com.heytap.health.hrv.R$string.health_hrv_skip_today_item5);
                Intrinsics.checkNotNull(string5);
                return string5;
            case 6:
                String string6 = contextA.getString(com.heytap.health.hrv.R$string.health_hrv_skip_today_item6);
                Intrinsics.checkNotNull(string6);
                return string6;
            default:
                return "";
        }
    }

    public static final boolean p(@NotNull PhysicalMentalAchievement physicalMentalAchievement) {
        Intrinsics.checkNotNullParameter(physicalMentalAchievement, "<this>");
        return f(physicalMentalAchievement) ? a(physicalMentalAchievement, 5) ? physicalMentalAchievement.getExerciseGoal() != 0 && physicalMentalAchievement.getExercise() >= physicalMentalAchievement.getExerciseGoal() : a(physicalMentalAchievement, 6) ? physicalMentalAchievement.getCalorieGoal() != 0 && physicalMentalAchievement.getCalorie() >= physicalMentalAchievement.getCalorieGoal() : physicalMentalAchievement.getStepGoal() != 0 && physicalMentalAchievement.getStep() >= physicalMentalAchievement.getStepGoal() : physicalMentalAchievement.getStepGoal() != 0 && physicalMentalAchievement.getStep() >= physicalMentalAchievement.getStepGoal();
    }
}
