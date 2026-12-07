package com.heytap.facekit.converter.mcuJsonEncoder.text;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import com.heytap.facekit.converter.context.EncodingMode;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TimeStyleOption;
import com.oplus.aiunit.vision.GroupSlot;
import com.oplus.aiunit.vision.LocalizedText;
import com.oplus.aiunit.vision.ck8;
import com.oplus.aiunit.vision.dk8;
import com.oplus.aiunit.vision.npl;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJO\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J[\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00150\u00142\u0018\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\f\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ[\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00150\u00142\u0018\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\f\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJS\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00150\u00142\u0018\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\f\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJS\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00150\u00142\u0018\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\f\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u001f\u0010\u001eR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"¨\u0006%"}, d2 = {"Lcom/heytap/facekit/converter/mcuJsonEncoder/text/GroupTextRuleResolver;", "", "<init>", "()V", "", "groupType", "language", "Lcom/oplus/aiunit/vision/npl;", "stringPool", "Lcom/heytap/facekit/converter/context/EncodingMode;", "encodingMode", "fontName", "", "Lcom/oplus/aiunit/vision/xj8;", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/npl;Lcom/heytap/facekit/converter/context/EncodingMode;Ljava/lang/String;)Ljava/util/List;", "slots", "o", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/oplus/aiunit/vision/npl;Lcom/heytap/facekit/converter/context/EncodingMode;Ljava/lang/String;)Ljava/util/List;", "", "Lkotlin/Function1;", "", "writeCont", "Lcom/oplus/aiunit/vision/lza;", "writeList", "", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "c", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", CmcdData.STREAM_TYPE_LIVE, "", "b", "Ljava/util/Set;", "NUMERIC_TEXT_TYPES", "NUMERIC_DOT_TEXT_TYPES", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class GroupTextRuleResolver {

    @NotNull
    public static final GroupTextRuleResolver a = new GroupTextRuleResolver();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> NUMERIC_TEXT_TYPES = SetsKt.setOf((Object[]) new String[]{"HOUR", "HOUR_HIGH", "HOUR_LOW", "MINUTE", "MINUTE_HIGH", "MINUTE_LOW", "SECOND", "SECOND_HIGH", "SECOND_LOW", "YEAR", "MONTH_1", "MONTH_2", "DAY_1", "DAY_2", "BPM", "STRESS", "PAM", "STEP_CUR", "STEP_TARGET", "KACL_CUR", "KCAL_CUR", "ACTIVITY_CUR", "WORKOUT_CUR", "TEMP", "TEMP_ET", "TEMP_MAX_ET", "TEMP_MIN_ET", "HUMIDITY", HeytapHealthParams.PRESSURE, "WIND_POWER", "WIND_SPEED", "PM25", "AQI", "AQI_ET", "UV", "SUNRISE", "SUNSET", "ALTITUDE", "DAY_RUN", "DURATION", "ALTITUDE_MAX", "ALTITUDE_MIN", "NEW_PRESSURE_MAX", "NEW_PRESSURE_MIN", "TEMP_FEEL", "BPM_RANGE", "BPM_RESTING", "BPM_WALK_AVG", "BPM_SLEEP_BENCHMARK", "SPO_RANGE", HeytapHealthParams.SLEEP, "KCAL_TARGET", "WORKOUT_TARGET", "ACTIVITY_TARGET", "STAR_JAR_ALL", "SUN_EXPOSURE_DURATION"});

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> NUMERIC_DOT_TEXT_TYPES = SetsKt.setOf("Vo2");

    public static final void d(List<GroupSlot> list, int i, int i2) {
        if (i < 0 || i >= list.size() || i2 < 0) {
            return;
        }
        list.set(i, GroupSlot.b(list.get(i), 0, false, false, false, i2, 0, 0, 0, 0, 495, null));
    }

    public static final void e(List<GroupSlot> list, int i, int i2) {
        if (i < 0 || i >= list.size() || i2 < 0) {
            return;
        }
        list.set(i, GroupSlot.b(list.get(i), 0, false, false, false, 0, 0, i2, 0, 0, 447, null));
    }

    public static final void g(List<GroupSlot> list, int i, int i2) {
        if (i < 0 || i >= list.size() || i2 < 0) {
            return;
        }
        list.set(i, GroupSlot.b(list.get(i), 0, false, false, false, i2, 0, 0, 0, 0, 495, null));
    }

    public static final void h(List<GroupSlot> list, int i, int i2) {
        if (i < 0 || i >= list.size() || i2 < 0) {
            return;
        }
        list.set(i, GroupSlot.b(list.get(i), 0, false, false, false, 0, 0, i2, 0, 0, 447, null));
    }

    public static final void j(List<GroupSlot> list, int i, int i2) {
        if (i < 0 || i >= list.size() || i2 < 0) {
            return;
        }
        list.set(i, GroupSlot.b(list.get(i), 0, false, false, false, i2, 0, 0, 0, 0, 495, null));
    }

    public static final void k(List<GroupSlot> list, int i, int i2) {
        if (i < 0 || i >= list.size() || i2 < 0) {
            return;
        }
        list.set(i, GroupSlot.b(list.get(i), 0, false, false, false, 0, 0, i2, 0, 0, 447, null));
    }

    public static final void m(List<GroupSlot> list, int i, int i2) {
        if (i < 0 || i >= list.size() || i2 < 0) {
            return;
        }
        list.set(i, GroupSlot.b(list.get(i), 0, false, false, false, i2, 0, 0, 0, 0, 495, null));
    }

    public static final void n(List<GroupSlot> list, int i, int i2) {
        if (i < 0 || i >= list.size() || i2 < 0) {
            return;
        }
        list.set(i, GroupSlot.b(list.get(i), 0, false, false, false, 0, 0, i2, 0, 0, 447, null));
    }

    public static final void p(List<GroupSlot> list, int i, int i2) {
        if (i < 0 || i >= list.size() || i2 < 0) {
            return;
        }
        list.set(i, GroupSlot.b(list.get(i), 0, false, false, false, i2, 0, 0, 0, 0, 495, null));
    }

    public static final int q(npl nplVar, EncodingMode encodingMode, String str, String str2) {
        return nplVar.e(encodingMode, ck8.j(str2), str);
    }

    public static final int r(npl nplVar, EncodingMode encodingMode, String str, List<LocalizedText> list) {
        return nplVar.f(encodingMode, list, str);
    }

    public final void c(String groupType, String language, List<GroupSlot> slots, Function1<? super String, Integer> writeCont, Function1<? super List<LocalizedText>, Integer> writeList) {
        switch (groupType.hashCode()) {
            case -1738377563:
                if (groupType.equals("WEEK_0")) {
                    d(slots, 0, writeList.invoke(ck8.u()).intValue());
                    return;
                }
                return;
            case -1738377562:
                if (groupType.equals("WEEK_1")) {
                    d(slots, 0, writeList.invoke(ck8.v()).intValue());
                    return;
                }
                return;
            case -1738377561:
                if (groupType.equals("WEEK_2")) {
                    d(slots, 0, writeList.invoke(ck8.w()).intValue());
                    return;
                }
                return;
            case -321650481:
                if (groupType.equals(TimeStyleOption.TYPE_HOUR_MINUTE)) {
                    e(slots, 0, writeList.invoke(ck8.p(":", ":", ":", ":")).intValue());
                    int iIntValue = writeCont.invoke("0123456789").intValue();
                    d(slots, 0, iIntValue);
                    d(slots, 1, iIntValue);
                    return;
                }
                return;
            case 2575053:
                if (groupType.equals("TIME")) {
                    int iIntValue2 = writeList.invoke(ck8.p(":", ":", ":", ":")).intValue();
                    int iIntValue3 = writeCont.invoke("0123456789").intValue();
                    e(slots, 0, iIntValue2);
                    d(slots, 0, iIntValue3);
                    e(slots, 1, iIntValue2);
                    d(slots, 1, iIntValue3);
                    d(slots, 2, iIntValue3);
                    return;
                }
                return;
            case 64824365:
                if (groupType.equals("DAY_0")) {
                    e(slots, 0, writeList.invoke(ck8.p("日", " ", "日", "日")).intValue());
                    d(slots, 0, writeCont.invoke(" -:0123456789").intValue());
                    return;
                }
                return;
            case 1935486038:
                if (!groupType.equals("DATE_WEEK_0")) {
                    return;
                }
                break;
            case 1935486039:
                if (!groupType.equals("DATE_WEEK_1")) {
                    return;
                }
                break;
            case 1935486040:
                if (!groupType.equals("DATE_WEEK_2")) {
                    return;
                }
                break;
            case 1954618897:
                if (groupType.equals("MONTH_0")) {
                    d(slots, 0, writeList.invoke(ck8.m()).intValue());
                    return;
                }
                return;
            case 2009382879:
                if (groupType.equals("DATE_0")) {
                    d(slots, 0, writeList.invoke(ck8.m()).intValue());
                    d(slots, 1, writeList.invoke(ck8.e()).intValue());
                    return;
                }
                return;
            case 2009382880:
                if (groupType.equals("DATE_1")) {
                    e(slots, 0, writeList.invoke(ck8.p("/", "/", "/", "/")).intValue());
                    int iIntValue4 = writeCont.invoke(" -:0123456789").intValue();
                    d(slots, 0, iIntValue4);
                    d(slots, 1, iIntValue4);
                    return;
                }
                return;
            default:
                return;
        }
        f(groupType, language, slots, writeCont, writeList);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final void f(String groupType, String language, List<GroupSlot> slots, Function1<? super String, Integer> writeCont, Function1<? super List<LocalizedText>, Integer> writeList) {
        if (Intrinsics.areEqual(language, "0x16")) {
            g(slots, 0, writeList.invoke(ck8.m()).intValue());
            g(slots, 1, writeList.invoke(ck8.f()).intValue());
            g(slots, 2, writeList.invoke(ck8.z()).intValue());
        }
        if (Intrinsics.areEqual(language, "0xFFFFFFE9")) {
            switch (groupType.hashCode()) {
                case 1935486038:
                    if (groupType.equals("DATE_WEEK_0")) {
                        h(slots, 0, writeList.invoke(ck8.p("/", "/", "/", "/")).intValue());
                        int iIntValue = writeCont.invoke(" -:0123456789").intValue();
                        g(slots, 0, iIntValue);
                        g(slots, 1, iIntValue);
                        g(slots, 2, writeList.invoke(ck8.z()).intValue());
                        break;
                    }
                    break;
                case 1935486039:
                    if (groupType.equals("DATE_WEEK_1")) {
                        g(slots, 0, writeList.invoke(ck8.x()).intValue());
                        g(slots, 1, writeList.invoke(ck8.n()).intValue());
                        g(slots, 2, writeCont.invoke(" -:0123456789").intValue());
                        break;
                    }
                    break;
                case 1935486040:
                    if (groupType.equals("DATE_WEEK_2")) {
                        g(slots, 0, writeList.invoke(ck8.n()).intValue());
                        g(slots, 1, writeCont.invoke(" -:0123456789").intValue());
                        g(slots, 2, writeList.invoke(ck8.y()).intValue());
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public final void i(String groupType, List<GroupSlot> slots, Function1<? super String, Integer> writeCont, Function1<? super List<LocalizedText>, Integer> writeList) {
        switch (groupType.hashCode()) {
            case -1023205445:
                if (groupType.equals("HUMIDITY_ET")) {
                    k(slots, 0, writeList.invoke(ck8.p("%", "%", "%", "%")).intValue());
                    j(slots, 0, writeCont.invoke(" -:0123456789").intValue());
                    break;
                }
                break;
            case -752668039:
                if (groupType.equals("SUN_EXPOSURE_DURATION")) {
                    j(slots, 0, writeCont.invoke(" -:0123456789.分钟鐘小时時hm").intValue());
                    break;
                }
                break;
            case -571944670:
                if (groupType.equals("AI_SPORT_LEVEL")) {
                    j(slots, 0, writeList.invoke(ck8.a()).intValue());
                    j(slots, 1, writeCont.invoke("0123456789今日运动運動分钟鐘Today's workout:min").intValue());
                    break;
                }
                break;
            case 65525:
                if (!groupType.equals("BAT")) {
                }
                writeCont.invoke("BAT");
                j(slots, 0, writeCont.invoke(" -:0123456789").intValue());
                break;
            case 2555474:
                if (!groupType.equals("STAR")) {
                }
                k(slots, 0, writeList.invoke(ck8.p("%", "%", "%", "%")).intValue());
                j(slots, 0, writeCont.invoke(" -:0123456789.").intValue());
                break;
            case 312825691:
                if (!groupType.equals("PAM_STATUS_TIME2")) {
                }
                k(slots, 0, writeList.invoke(ck8.p(" ", " ", " ", " ")).intValue());
                j(slots, 0, writeList.invoke(ck8.o()).intValue());
                j(slots, 1, writeCont.invoke("-:0123456789.分钟鐘前小时時前刚剛minagohagoNow").intValue());
                break;
            case 332768915:
                if (groupType.equals("LUNAR_DAY")) {
                    j(slots, 0, writeList.invoke(ck8.k()).intValue());
                    break;
                }
                break;
            case 386742765:
                if (!groupType.equals("BATTERY")) {
                }
                writeCont.invoke("BAT");
                j(slots, 0, writeCont.invoke(" -:0123456789").intValue());
                break;
            case 480697469:
                if (groupType.equals("AI_SPORT")) {
                    j(slots, 0, writeList.invoke(ck8.b()).intValue());
                    break;
                }
                break;
            case 505875898:
                if (!groupType.equals("SUN_EXPOSURE")) {
                }
                k(slots, 0, writeList.invoke(ck8.p("%", "%", "%", "%")).intValue());
                j(slots, 0, writeCont.invoke(" -:0123456789.").intValue());
                break;
            case 734147944:
                if (groupType.equals("LUNAR_DATE_0")) {
                    j(slots, 0, writeList.invoke(ck8.l()).intValue());
                    j(slots, 1, writeList.invoke(ck8.k()).intValue());
                    break;
                }
                break;
            case 1023998231:
                if (!groupType.equals("VITAMIN_D")) {
                }
                k(slots, 0, writeList.invoke(ck8.p("%", "%", "%", "%")).intValue());
                j(slots, 0, writeCont.invoke(" -:0123456789.").intValue());
                break;
            case 1395564471:
                if (!groupType.equals("PAM_STATUS_TIME")) {
                }
                k(slots, 0, writeList.invoke(ck8.p(" ", " ", " ", " ")).intValue());
                j(slots, 0, writeList.invoke(ck8.o()).intValue());
                j(slots, 1, writeCont.invoke("-:0123456789.分钟鐘前小时時前刚剛minagohagoNow").intValue());
                break;
            case 1637823590:
                if (groupType.equals("WIND_DIRECTION_ET")) {
                    j(slots, 0, writeList.invoke(ck8.A()).intValue());
                    break;
                }
                break;
            case 1818494118:
                if (groupType.equals("HOUR_CN")) {
                    j(slots, 0, writeList.invoke(ck8.i()).intValue());
                    break;
                }
                break;
            case 1828346301:
                if (!groupType.equals("PAM_STATUS2")) {
                }
                j(slots, 0, writeList.invoke(ck8.o()).intValue());
                break;
            case 1838824624:
                if (groupType.equals("PAM_TIME")) {
                    k(slots, 0, writeList.invoke(ck8.p(" ", " ", " ", " ")).intValue());
                    j(slots, 0, writeCont.invoke(" -:0123456789").intValue());
                    j(slots, 1, writeCont.invoke("-:0123456789.分钟鐘前小时時前刚剛minagohagoNow").intValue());
                    break;
                }
                break;
            case 1860094229:
                if (!groupType.equals("PAM_STATUS")) {
                }
                j(slots, 0, writeList.invoke(ck8.o()).intValue());
                break;
            case 1934466202:
                if (!groupType.equals("AMPM_0")) {
                }
                j(slots, 0, writeList.invoke(ck8.c()).intValue());
                break;
            case 1934466203:
                if (!groupType.equals("AMPM_1")) {
                }
                j(slots, 0, writeList.invoke(ck8.c()).intValue());
                break;
            case 1934466204:
                if (!groupType.equals("AMPM_2")) {
                }
                j(slots, 0, writeList.invoke(ck8.d()).intValue());
                break;
            case 1934466205:
                if (!groupType.equals("AMPM_3")) {
                }
                j(slots, 0, writeList.invoke(ck8.d()).intValue());
                break;
            case 1972068279:
                if (groupType.equals("LUNAR_MONTH")) {
                    j(slots, 0, writeList.invoke(ck8.l()).intValue());
                    break;
                }
                break;
            case 1993124886:
                if (groupType.equals("WEATHER_NAME")) {
                    j(slots, 0, writeList.invoke(ck8.t()).intValue());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public final void l(String groupType, List<GroupSlot> slots, Function1<? super String, Integer> writeCont, Function1<? super List<LocalizedText>, Integer> writeList) {
        switch (groupType.hashCode()) {
            case -1718102084:
                if (!groupType.equals("FASTEST_CADENCE")) {
                }
                n(slots, 0, writeList.invoke(ck8.p("步/分", "SPM", "步/分", "步/分")).intValue());
                m(slots, 0, writeCont.invoke(" -:0123456789.").intValue());
                break;
            case -1542687872:
                if (!groupType.equals("AVG_PACE")) {
                }
                m(slots, 0, writeCont.invoke(" -:0123456789.").intValue());
                m(slots, 1, writeList.invoke(ck8.s()).intValue());
                break;
            case -1274082428:
                if (!groupType.equals("HIGHEST_BPM")) {
                }
                n(slots, 0, writeList.invoke(ck8.p("次/分", "bpm", "次/分", "次/分")).intValue());
                m(slots, 0, writeCont.invoke(" -:0123456789.").intValue());
                break;
            case -1151905343:
                if (!groupType.equals("TOTAL_CALORIES")) {
                }
                n(slots, 0, writeList.invoke(ck8.p("千卡", "kcal", "千卡", "千卡")).intValue());
                m(slots, 0, writeCont.invoke(" -:0123456789.").intValue());
                break;
            case -715972892:
                if (!groupType.equals("AVG_CADENCE")) {
                }
                n(slots, 0, writeList.invoke(ck8.p("步/分", "SPM", "步/分", "步/分")).intValue());
                m(slots, 0, writeCont.invoke(" -:0123456789.").intValue());
                break;
            case -125598723:
                if (!groupType.equals("HIGHEST_ALTITUDE")) {
                }
                n(slots, 0, writeList.invoke(ck8.p("米", CmcdData.OBJECT_TYPE_MANIFEST, "米", "米")).intValue());
                m(slots, 0, writeCont.invoke(" -:0123456789.").intValue());
                break;
            case 88770226:
                if (!groupType.equals("AVG_BPM")) {
                }
                n(slots, 0, writeList.invoke(ck8.p("次/分", "bpm", "次/分", "次/分")).intValue());
                m(slots, 0, writeCont.invoke(" -:0123456789.").intValue());
                break;
            case 842803797:
                if (!groupType.equals("TOTAL_ASCENT")) {
                }
                n(slots, 0, writeList.invoke(ck8.p("米", CmcdData.OBJECT_TYPE_MANIFEST, "米", "米")).intValue());
                m(slots, 0, writeCont.invoke(" -:0123456789.").intValue());
                break;
            case 1071086581:
                if (groupType.equals("DISTANCE")) {
                    m(slots, 0, writeCont.invoke(" -:0123456789.").intValue());
                    m(slots, 1, writeList.invoke(ck8.g()).intValue());
                    break;
                }
                break;
            case 1761640479:
                if (!groupType.equals("ACTIVE_CALORIES")) {
                }
                n(slots, 0, writeList.invoke(ck8.p("千卡", "kcal", "千卡", "千卡")).intValue());
                m(slots, 0, writeCont.invoke(" -:0123456789.").intValue());
                break;
            case 2113284520:
                if (!groupType.equals("FASTEST_PACE")) {
                }
                m(slots, 0, writeCont.invoke(" -:0123456789.").intValue());
                m(slots, 1, writeList.invoke(ck8.s()).intValue());
                break;
        }
    }

    public final List<GroupSlot> o(String groupType, String language, List<GroupSlot> slots, npl stringPool, EncodingMode encodingMode, String fontName) {
        if (slots.isEmpty() || stringPool == null || fontName == null || StringsKt.isBlank(fontName)) {
            return slots;
        }
        List<GroupSlot> mutableList = CollectionsKt.toMutableList((Collection) slots);
        if (NUMERIC_TEXT_TYPES.contains(groupType)) {
            p(mutableList, 0, q(stringPool, encodingMode, fontName, " -:0123456789"));
            return mutableList;
        }
        if (NUMERIC_DOT_TEXT_TYPES.contains(groupType)) {
            p(mutableList, 0, q(stringPool, encodingMode, fontName, " -:0123456789."));
            return mutableList;
        }
        c(groupType, language, mutableList, new GroupTextRuleResolver$applyStringPoolRules$1(stringPool, encodingMode, fontName), new GroupTextRuleResolver$applyStringPoolRules$2(stringPool, encodingMode, fontName));
        i(groupType, mutableList, new GroupTextRuleResolver$applyStringPoolRules$3(stringPool, encodingMode, fontName), new GroupTextRuleResolver$applyStringPoolRules$4(stringPool, encodingMode, fontName));
        l(groupType, mutableList, new GroupTextRuleResolver$applyStringPoolRules$5(stringPool, encodingMode, fontName), new GroupTextRuleResolver$applyStringPoolRules$6(stringPool, encodingMode, fontName));
        return mutableList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x043f  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<GroupSlot> s(@NotNull String groupType, @NotNull String language, @Nullable npl stringPool, @NotNull EncodingMode encodingMode, @Nullable String fontName) {
        List<GroupSlot> listEmptyList;
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(encodingMode, "encodingMode");
        switch (groupType.hashCode()) {
            case -2128259288:
                if (!groupType.equals("DAY_RUN")) {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                } else {
                    listEmptyList = dk8.d(groupType);
                    break;
                }
            case -2108100560:
                if (groupType.equals("SPO_RANGE")) {
                    listEmptyList = dk8.c(groupType);
                    break;
                }
                break;
            case -2082542035:
                if (!groupType.equals("STEP_CUR")) {
                }
                break;
            case -2020697580:
                if (groupType.equals("MINUTE")) {
                    listEmptyList = dk8.f(groupType, language);
                    break;
                }
                break;
            case -1946696055:
                if (!groupType.equals("MINUTE_LOW")) {
                }
                break;
            case -1852950412:
                if (!groupType.equals("SECOND")) {
                }
                break;
            case -1847361907:
                if (!groupType.equals("SECOND_HIGH")) {
                }
                break;
            case -1838660172:
                if (!groupType.equals("STRESS")) {
                }
                break;
            case -1837842794:
                if (groupType.equals("SUNSET")) {
                    listEmptyList = dk8.g(groupType);
                    break;
                }
                break;
            case -1738377563:
                if (!groupType.equals("WEEK_0")) {
                }
                break;
            case -1738377562:
                if (!groupType.equals("WEEK_1")) {
                }
                break;
            case -1738377561:
                if (!groupType.equals("WEEK_2")) {
                }
                break;
            case -1718102084:
                if (!groupType.equals("FASTEST_CADENCE")) {
                }
                break;
            case -1542687872:
                if (!groupType.equals("AVG_PACE")) {
                }
                break;
            case -1494911506:
                if (!groupType.equals("WIND_POWER")) {
                }
                break;
            case -1492128464:
                if (!groupType.equals("WIND_SPEED")) {
                }
                break;
            case -1475790174:
                if (!groupType.equals("ALTITUDE")) {
                }
                break;
            case -1274082428:
                if (!groupType.equals("HIGHEST_BPM")) {
                }
                break;
            case -1242336729:
                if (!groupType.equals("ALTITUDE_MAX")) {
                }
                break;
            case -1242336491:
                if (!groupType.equals("ALTITUDE_MIN")) {
                }
                break;
            case -1209385580:
                if (!groupType.equals("DURATION")) {
                }
                break;
            case -1166026908:
                if (!groupType.equals("KCAL_CUR")) {
                }
                break;
            case -1151905343:
                if (!groupType.equals("TOTAL_CALORIES")) {
                }
                break;
            case -1138577675:
                if (!groupType.equals("SUNRISE")) {
                }
                break;
            case -1023205445:
                if (!groupType.equals("HUMIDITY_ET")) {
                }
                break;
            case -768967330:
                if (!groupType.equals("WORKOUT_CUR")) {
                }
                break;
            case -752668039:
                if (groupType.equals("SUN_EXPOSURE_DURATION")) {
                    listEmptyList = dk8.e(groupType);
                    break;
                }
                break;
            case -715972892:
                if (!groupType.equals("AVG_CADENCE")) {
                }
                break;
            case -710102790:
                if (!groupType.equals("TEMP_ET")) {
                }
                break;
            case -571944670:
                if (!groupType.equals("AI_SPORT_LEVEL")) {
                }
                break;
            case -493615547:
                if (!groupType.equals(HeytapHealthParams.PRESSURE)) {
                }
                break;
            case -478695651:
                if (!groupType.equals("HOUR_HIGH")) {
                }
                break;
            case -363063211:
                if (!groupType.equals("TEMP_MAX_ET")) {
                }
                break;
            case -355972953:
                if (!groupType.equals("TEMP_MIN_ET")) {
                }
                break;
            case -347604752:
                if (!groupType.equals("ACTIVITY_CUR")) {
                }
                break;
            case -321650481:
                if (!groupType.equals(TimeStyleOption.TYPE_HOUR_MINUTE)) {
                }
                break;
            case -218160915:
                if (!groupType.equals("MINUTE_HIGH")) {
                }
                break;
            case -191986987:
                if (!groupType.equals("BPM_SLEEP_BENCHMARK")) {
                }
                break;
            case -125598723:
                if (!groupType.equals("HIGHEST_ALTITUDE")) {
                }
                break;
            case 2721:
                if (!groupType.equals("UV")) {
                }
                break;
            case 65049:
                if (!groupType.equals("AQI")) {
                }
                break;
            case 65525:
                if (!groupType.equals("BAT")) {
                }
                break;
            case 65983:
                if (!groupType.equals("BPM")) {
                }
                break;
            case 78972:
                if (!groupType.equals("PAM")) {
                }
                break;
            case 86137:
                if (!groupType.equals("Vo2")) {
                }
                break;
            case 2223588:
                if (!groupType.equals("HOUR")) {
                }
                break;
            case 2458880:
                if (!groupType.equals("PM25")) {
                }
                break;
            case 2555474:
                if (!groupType.equals("STAR")) {
                }
                break;
            case 2571220:
                if (!groupType.equals("TEMP")) {
                }
                break;
            case 2575053:
                if (!groupType.equals("TIME")) {
                }
                break;
            case 2719805:
                if (!groupType.equals("YEAR")) {
                }
                break;
            case 64824365:
                if (!groupType.equals("DAY_0")) {
                }
                break;
            case 64824366:
                if (!groupType.equals("DAY_1")) {
                }
                break;
            case 64824367:
                if (!groupType.equals("DAY_2")) {
                }
                break;
            case 78984887:
                if (!groupType.equals(HeytapHealthParams.SLEEP)) {
                }
                break;
            case 88770226:
                if (!groupType.equals("AVG_BPM")) {
                }
                break;
            case 141279425:
                if (!groupType.equals("ACTIVITY_TARGET")) {
                }
                break;
            case 145612969:
                if (!groupType.equals("NEW_PRESSURE_MAX")) {
                }
                break;
            case 145613207:
                if (!groupType.equals("NEW_PRESSURE_MIN")) {
                }
                break;
            case 261121636:
                if (!groupType.equals("STEP_TARGET")) {
                }
                break;
            case 312825691:
                if (!groupType.equals("PAM_STATUS_TIME2")) {
                }
                break;
            case 332768915:
                if (groupType.equals("LUNAR_DAY")) {
                    listEmptyList = dk8.a(groupType);
                    break;
                }
                break;
            case 386742765:
                if (!groupType.equals("BATTERY")) {
                }
                break;
            case 480697469:
                if (!groupType.equals("AI_SPORT")) {
                }
                break;
            case 491036465:
                if (!groupType.equals("TEMP_FEEL")) {
                }
                break;
            case 505875898:
                if (!groupType.equals("SUN_EXPOSURE")) {
                }
                break;
            case 538751577:
                if (!groupType.equals("HOUR_LOW")) {
                }
                break;
            case 686557264:
                if (!groupType.equals("STAR_JAR_ALL")) {
                }
                break;
            case 734147944:
                if (!groupType.equals("LUNAR_DATE_0")) {
                }
                break;
            case 842803797:
                if (!groupType.equals("TOTAL_ASCENT")) {
                }
                break;
            case 910243049:
                if (!groupType.equals("SECOND_LOW")) {
                }
                break;
            case 1023998231:
                if (!groupType.equals("VITAMIN_D")) {
                }
                break;
            case 1056169421:
                if (!groupType.equals("KCAL_TARGET")) {
                }
                break;
            case 1071086581:
                if (!groupType.equals("DISTANCE")) {
                }
                break;
            case 1073814173:
                if (!groupType.equals("BPM_RANGE")) {
                }
                break;
            case 1152999868:
                if (!groupType.equals("BPM_WALK_AVG")) {
                }
                break;
            case 1262797038:
                if (!groupType.equals("BPM_RESTING")) {
                }
                break;
            case 1330654387:
                if (!groupType.equals("HUMIDITY")) {
                }
                break;
            case 1395564471:
                if (!groupType.equals("PAM_STATUS_TIME")) {
                }
                break;
            case 1411191328:
                if (!groupType.equals("KACL_CUR")) {
                }
                break;
            case 1518124435:
                if (!groupType.equals("WORKOUT_TARGET")) {
                }
                break;
            case 1637823590:
                if (!groupType.equals("WIND_DIRECTION_ET")) {
                }
                break;
            case 1761640479:
                if (!groupType.equals("ACTIVE_CALORIES")) {
                }
                break;
            case 1818494118:
                if (!groupType.equals("HOUR_CN")) {
                }
                break;
            case 1828346301:
                if (!groupType.equals("PAM_STATUS2")) {
                }
                break;
            case 1838824624:
                if (!groupType.equals("PAM_TIME")) {
                }
                break;
            case 1860094229:
                if (!groupType.equals("PAM_STATUS")) {
                }
                break;
            case 1934466202:
                if (!groupType.equals("AMPM_0")) {
                }
                break;
            case 1934466203:
                if (!groupType.equals("AMPM_1")) {
                }
                break;
            case 1934466204:
                if (!groupType.equals("AMPM_2")) {
                }
                break;
            case 1934466205:
                if (!groupType.equals("AMPM_3")) {
                }
                break;
            case 1935486038:
                if (!groupType.equals("DATE_WEEK_0")) {
                }
                break;
            case 1935486039:
                if (!groupType.equals("DATE_WEEK_1")) {
                }
                break;
            case 1935486040:
                if (!groupType.equals("DATE_WEEK_2")) {
                }
                break;
            case 1937968277:
                if (!groupType.equals("AQI_ET")) {
                }
                break;
            case 1954618897:
                if (!groupType.equals("MONTH_0")) {
                }
                break;
            case 1954618898:
                if (!groupType.equals("MONTH_1")) {
                }
                break;
            case 1954618899:
                if (!groupType.equals("MONTH_2")) {
                }
                break;
            case 1972068279:
                if (!groupType.equals("LUNAR_MONTH")) {
                }
                break;
            case 1993124886:
                if (!groupType.equals("WEATHER_NAME")) {
                }
                break;
            case 2009382879:
                if (!groupType.equals("DATE_0")) {
                }
                break;
            case 2009382880:
                if (!groupType.equals("DATE_1")) {
                }
                break;
            case 2113284520:
                if (!groupType.equals("FASTEST_PACE")) {
                }
                break;
        }
        return o(groupType, language, listEmptyList, stringPool, encodingMode, fontName);
    }
}
