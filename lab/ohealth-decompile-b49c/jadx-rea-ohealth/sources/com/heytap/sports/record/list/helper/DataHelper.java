package com.heytap.sports.record.list.helper;

import android.content.Context;
import android.content.res.Resources;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.GameExtra;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.sport.R$drawable;
import com.heytap.health.sport.R$string;
import com.heytap.sports.R$array;
import com.heytap.sports.R$plurals;
import com.heytap.sports.record.list.bean.SportModeSelectNode;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.fuf;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.o56;
import com.oplus.aiunit.vision.pkg;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001?B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010\u000bJ)\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0&2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b'\u0010(JG\u0010.\u001a\u00020,2\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020$2\u001e\u0010-\u001a\u001a\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020,0+¢\u0006\u0004\b.\u0010/Ja\u00103\u001a\u00020,2\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010)\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\b2\u0006\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\f2\b\u00102\u001a\u0004\u0018\u00010\u00052\u001e\u0010-\u001a\u001a\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020,0+¢\u0006\u0004\b3\u00104J;\u00107\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000505j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005`62\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b7\u00108J;\u00109\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000505j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005`62\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b9\u00108J+\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001f0:2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b;\u0010<J)\u0010=\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/heytap/sports/record/list/helper/DataHelper;", "", "<init>", "()V", "value", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/Object;)Ljava/lang/String;", "", "milliseconds", CmcdData.STREAM_TYPE_LIVE, "(I)I", "", "meters", "n", "(J)Ljava/lang/String;", "", "num", "", "keep0", "o", "(DZ)Ljava/lang/String;", "Landroid/content/Context;", "context", "sportMode", "Lcom/heytap/sports/record/list/helper/DataHelper$SportNameType;", "nameType", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;ILcom/heytap/sports/record/list/helper/DataHelper$SportNameType;)Ljava/lang/String;", "Landroid/content/res/Resources;", "resources", "Lcom/heytap/sports/record/list/bean/SportModeSelectNode;", "c", "(Landroid/content/res/Resources;Lcom/heytap/sports/record/list/helper/DataHelper$SportNameType;)Lcom/heytap/sports/record/list/bean/SportModeSelectNode;", "requestCode", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "record", "Lkotlin/Pair;", "g", "(Landroid/content/Context;Lcom/heytap/databaseengine/model/TrackMetadataStat;)Lkotlin/Pair;", "showName", "data", "Lkotlin/Function3;", "", "result", "j", "(Landroid/content/Context;ZLcom/heytap/databaseengine/model/TrackMetadataStat;Lkotlin/jvm/functions/Function3;)V", "totalDistance", "totalTime", "runExtra", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;ZIJJLjava/lang/String;Lkotlin/jvm/functions/Function3;)V", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "d", "(Landroid/content/res/Resources;Lcom/heytap/sports/record/list/helper/DataHelper$SportNameType;)Ljava/util/LinkedHashMap;", "b", "", "f", "(Landroid/content/res/Resources;Lcom/heytap/sports/record/list/helper/DataHelper$SportNameType;)Ljava/util/Map;", "e", "(Landroid/content/res/Resources;Lcom/heytap/sports/record/list/helper/DataHelper$SportNameType;I)Lcom/heytap/sports/record/list/bean/SportModeSelectNode;", "SportNameType", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataHelper.kt\ncom/heytap/sports/record/list/helper/DataHelper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,676:1\n216#2,2:677\n1869#3,2:679\n1878#3,3:681\n1878#3,3:684\n1869#3,2:687\n1878#3,3:689\n*S KotlinDebug\n*F\n+ 1 DataHelper.kt\ncom/heytap/sports/record/list/helper/DataHelper\n*L\n165#1:677,2\n183#1:679,2\n219#1:681,3\n246#1:684,3\n257#1:687,2\n370#1:689,3\n*E\n"})
/* loaded from: classes7.dex */
public final class DataHelper {

    @NotNull
    public static final DataHelper a = new DataHelper();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/record/list/helper/DataHelper$SportNameType;", "", "<init>", "(Ljava/lang/String;I)V", "SimpleName", "CommonName", "RecordName", "StatName", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SportNameType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SportNameType[] $VALUES;
        public static final SportNameType SimpleName = new SportNameType("SimpleName", 0);
        public static final SportNameType CommonName = new SportNameType("CommonName", 1);
        public static final SportNameType RecordName = new SportNameType("RecordName", 2);
        public static final SportNameType StatName = new SportNameType("StatName", 3);

        private static final /* synthetic */ SportNameType[] $values() {
            return new SportNameType[]{SimpleName, CommonName, RecordName, StatName};
        }

        static {
            SportNameType[] sportNameTypeArr$values = $values();
            $VALUES = sportNameTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(sportNameTypeArr$values);
        }

        private SportNameType(String str, int i) {
        }

        @NotNull
        public static EnumEntries<SportNameType> getEntries() {
            return $ENTRIES;
        }

        public static SportNameType valueOf(String str) {
            return (SportNameType) Enum.valueOf(SportNameType.class, str);
        }

        public static SportNameType[] values() {
            return (SportNameType[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportNameType.values().length];
            try {
                iArr[SportNameType.SimpleName.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportNameType.CommonName.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportNameType.RecordName.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SportNameType.StatName.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void k(DataHelper dataHelper, Context context, boolean z, TrackMetadataStat trackMetadataStat, Function3 function3, int i, Object obj) throws Resources.NotFoundException {
        if ((i & 2) != 0) {
            z = true;
        }
        dataHelper.j(context, z, trackMetadataStat, function3);
    }

    @JvmStatic
    public static final int l(int milliseconds) {
        return Math.max(milliseconds, 60000) / 60000;
    }

    @JvmStatic
    @NotNull
    public static final String m(@NotNull Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            String strA = d3d.a(2, Double.parseDouble(value.toString()));
            Intrinsics.checkNotNullExpressionValue(strA, "formatDataModeDownWithXDecimalPlaces(...)");
            return strA;
        } catch (Exception unused) {
            return value.toString();
        }
    }

    @JvmStatic
    @NotNull
    public static final String n(long meters) {
        double d = meters;
        return d < 0.005d ? o(AudioStats.AUDIO_AMPLITUDE_NONE, true) : o(d / 1000.0d, true);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final String o(double num, boolean keep0) {
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setRoundingMode(RoundingMode.DOWN);
        numberFormat.setGroupingUsed(false);
        if (num < 100.0d) {
            numberFormat.setMinimumFractionDigits(keep0 ? 2 : 0);
            numberFormat.setMaximumFractionDigits(2);
            String str = numberFormat.format(num);
            Intrinsics.checkNotNull(str);
            return str;
        }
        if (num < 100.0d || num >= 1000.0d) {
            numberFormat.setMinimumFractionDigits(0);
            numberFormat.setMaximumFractionDigits(0);
            String str2 = numberFormat.format(num);
            Intrinsics.checkNotNull(str2);
            return str2;
        }
        numberFormat.setMinimumFractionDigits(keep0 ? 1 : 0);
        numberFormat.setMaximumFractionDigits(1);
        String str3 = numberFormat.format(num);
        Intrinsics.checkNotNull(str3);
        return str3;
    }

    public final int a(int requestCode) {
        if (bfk.d(requestCode)) {
            return 103;
        }
        if (bfk.j(requestCode)) {
            return 100;
        }
        if (bfk.m(requestCode)) {
            return 101;
        }
        if (bfk.l(requestCode)) {
            return 104;
        }
        if (bfk.i(requestCode)) {
            return 102;
        }
        if (bfk.a(requestCode)) {
            return 105;
        }
        if (bfk.h(requestCode)) {
            return 106;
        }
        if (bfk.o(requestCode)) {
            return 107;
        }
        if (bfk.c(requestCode)) {
            return 108;
        }
        if (bfk.k(requestCode)) {
            return 109;
        }
        if (bfk.n(requestCode)) {
            return 110;
        }
        if (bfk.g(requestCode)) {
            return 111;
        }
        if (bfk.f(requestCode)) {
            return 112;
        }
        if (bfk.b(requestCode)) {
            return 113;
        }
        return requestCode;
    }

    public final LinkedHashMap<Integer, String> b(Resources resources, SportNameType nameType) throws Resources.NotFoundException {
        String[] stringArray;
        int i = a.$EnumSwitchMapping$0[nameType.ordinal()];
        if (i == 1) {
            stringArray = resources.getStringArray(R$array.sports_sport_mode_titles_watch);
        } else if (i == 2) {
            stringArray = resources.getStringArray(R$array.sports_sport_common_name_watch);
        } else if (i == 3) {
            stringArray = resources.getStringArray(R$array.sports_record_list_titles_watch);
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            stringArray = resources.getStringArray(R$array.sports_statistics_titles_watch);
        }
        Intrinsics.checkNotNull(stringArray);
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{102, 104, 106, 105, 108, 109, 110, 111, 113});
        LinkedHashMap<Integer, String> linkedHashMapD = d(resources, nameType);
        int i2 = 0;
        for (Object obj : listListOf) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            linkedHashMapD.put(Integer.valueOf(((Number) obj).intValue()), stringArray[i2]);
            i2 = i3;
        }
        return linkedHashMapD;
    }

    @NotNull
    public final SportModeSelectNode c(@NotNull Resources resources, @NotNull SportNameType nameType) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(nameType, "nameType");
        Set<Map.Entry<Integer, String>> setEntrySet = b(resources, nameType).entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        SportModeSelectNode sportModeSelectNode = null;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            int iIntValue = ((Number) key).intValue();
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            SportModeSelectNode sportModeSelectNode2 = new SportModeSelectNode(iIntValue, (String) value, null, null, 12, null);
            Map<Integer, SportModeSelectNode> mapF = a.f(resources, nameType);
            if (mapF.containsKey(Integer.valueOf(iIntValue))) {
                sportModeSelectNode2.setInner(mapF.get(Integer.valueOf(iIntValue)));
            }
            if (sportModeSelectNode == null) {
                sportModeSelectNode = sportModeSelectNode2;
            } else {
                sportModeSelectNode.addNodeToEnd(sportModeSelectNode2);
            }
        }
        Intrinsics.checkNotNull(sportModeSelectNode);
        return sportModeSelectNode;
    }

    public final LinkedHashMap<Integer, String> d(Resources resources, SportNameType nameType) throws Resources.NotFoundException {
        String[] stringArray;
        int i = a.$EnumSwitchMapping$0[nameType.ordinal()];
        if (i == 1) {
            stringArray = resources.getStringArray(R$array.sports_sport_mode_titles);
        } else if (i == 2) {
            stringArray = resources.getStringArray(R$array.sports_sport_common_name);
        } else if (i == 3) {
            stringArray = resources.getStringArray(R$array.sports_record_list_titles);
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            stringArray = resources.getStringArray(R$array.sports_statistics_titles);
        }
        Intrinsics.checkNotNull(stringArray);
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{-2, 100, 101, 103, 107});
        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>();
        int i2 = 0;
        for (Object obj : listListOf) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            linkedHashMap.put(Integer.valueOf(((Number) obj).intValue()), stringArray[i2]);
            i2 = i3;
        }
        return linkedHashMap;
    }

    public final SportModeSelectNode e(Resources resources, SportNameType nameType, int sportMode) throws Resources.NotFoundException {
        List listListOf;
        String[] stringArray;
        String str;
        SportModeSelectNode sportModeSelectNode = null;
        switch (sportMode) {
            case 105:
                listListOf = CollectionsKt.listOf((Object[]) new Integer[]{105, 31, 601, 602, 8, 603, 604, 605, 606, 607, 608, 609, 610, 611, 612, 613});
                int i = a.$EnumSwitchMapping$0[nameType.ordinal()];
                if (i != 1 && i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        stringArray = resources.getStringArray(R$array.sports_sport_all_ball_stat_name);
                        break;
                    } else {
                        stringArray = resources.getStringArray(R$array.sports_sport_all_ball_record_name);
                        break;
                    }
                } else {
                    stringArray = resources.getStringArray(R$array.sports_sport_all_ball_common_name);
                    break;
                }
                break;
            case 106:
                listListOf = CollectionsKt.listOf((Object[]) new Integer[]{106, 36, 37, 501, 502, 503, 504, 505, 506});
                int i2 = a.$EnumSwitchMapping$0[nameType.ordinal()];
                if (i2 != 1 && i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        stringArray = resources.getStringArray(R$array.sports_sport_all_outdoor_stat_name);
                        break;
                    } else {
                        stringArray = resources.getStringArray(R$array.sports_sport_all_outdoor_record_name);
                        break;
                    }
                } else {
                    stringArray = resources.getStringArray(R$array.sports_sport_all_outdoor_common_name);
                    break;
                }
                break;
            case 107:
            case 108:
            default:
                stringArray = null;
                listListOf = null;
                break;
            case 109:
                listListOf = CollectionsKt.listOf((Object[]) new Integer[]{109, 701, 702, Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.BIATHLON_VALUE), 704, 705, 706, 707});
                int i3 = a.$EnumSwitchMapping$0[nameType.ordinal()];
                if (i3 != 1 && i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        stringArray = resources.getStringArray(R$array.sports_sport_all_snow_stat_name);
                        break;
                    } else {
                        stringArray = resources.getStringArray(R$array.sports_sport_all_snow_record_name);
                        break;
                    }
                } else {
                    stringArray = resources.getStringArray(R$array.sports_sport_all_snow_common_name);
                    break;
                }
            case 110:
                listListOf = CollectionsKt.listOf((Object[]) new Integer[]{110, Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.SURFING_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.SAILBOAT_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.MOTORBOAT_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.CANOE_AND_KAYAK_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.DRIFTING_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.ROWING_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.WATER_POLO_VALUE)});
                int i4 = a.$EnumSwitchMapping$0[nameType.ordinal()];
                if (i4 != 1 && i4 != 2) {
                    if (i4 != 3) {
                        if (i4 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        stringArray = resources.getStringArray(R$array.sports_sport_all_water_stat_name);
                        break;
                    } else {
                        stringArray = resources.getStringArray(R$array.sports_sport_all_water_record_name);
                        break;
                    }
                } else {
                    stringArray = resources.getStringArray(R$array.sports_sport_all_water_common_name);
                    break;
                }
                break;
            case 111:
                listListOf = CollectionsKt.listOf((Object[]) new Integer[]{111, 901, 902, 903, 904, 905, 906, 908});
                int i5 = a.$EnumSwitchMapping$0[nameType.ordinal()];
                if (i5 != 1 && i5 != 2) {
                    if (i5 != 3) {
                        if (i5 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        stringArray = resources.getStringArray(R$array.sports_sport_all_leisure_stat_name);
                        break;
                    } else {
                        stringArray = resources.getStringArray(R$array.sports_sport_all_leisure_record_name);
                        break;
                    }
                } else {
                    stringArray = resources.getStringArray(R$array.sports_sport_all_leisure_common_name);
                    break;
                }
                break;
        }
        if (listListOf != null) {
            int i6 = 0;
            for (Object obj : listListOf) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int iIntValue = ((Number) obj).intValue();
                if (stringArray == null || (str = (String) ArraysKt.getOrNull(stringArray, i6)) == null) {
                    str = "";
                }
                SportModeSelectNode sportModeSelectNode2 = new SportModeSelectNode(iIntValue, str, null, null, 12, null);
                if (sportModeSelectNode == null) {
                    sportModeSelectNode = sportModeSelectNode2;
                } else {
                    sportModeSelectNode.addNodeToEnd(sportModeSelectNode2);
                }
                i6 = i7;
            }
        }
        return sportModeSelectNode;
    }

    public final Map<Integer, SportModeSelectNode> f(Resources resources, SportNameType nameType) throws Resources.NotFoundException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = SetsKt.setOf((Object[]) new Integer[]{106, 105, 109, 110, 111}).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            SportModeSelectNode sportModeSelectNodeE = a.e(resources, nameType, iIntValue);
            if (sportModeSelectNodeE != null) {
                linkedHashMap.put(Integer.valueOf(iIntValue), sportModeSelectNodeE);
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public final Pair<String, Integer> g(@NotNull Context context, @NotNull TrackMetadataStat record) {
        String sportName;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(record, "record");
        int sportMode = record.getSportMode();
        String sportName2 = record.getSportName();
        Integer numE = fuf.e(sportMode);
        if (numE != null) {
            sportName2 = context.getString(numE.intValue());
        }
        Integer numD = fuf.d(sportMode);
        int iIntValue = numD != null ? numD.intValue() : fuf.a.a();
        if (bfk.f(sportMode)) {
            GameExtra gameExtra = (GameExtra) nk8.a(record.getRunExtra(), GameExtra.class);
            if (gameExtra != null) {
                iIntValue = fuf.a.b(gameExtra.getGameId());
                sportName2 = context.getString(fuf.c(gameExtra.getGameId()));
            }
        } else if (bfk.b(sportMode)) {
            if (sportName2 == null || sportName2.length() == 0) {
                sportName2 = context.getString(R$string.sport_his_record_title_exclusive_custom_sports);
            }
            iIntValue = R$drawable.sports_mode_ic_custom_sports;
        }
        if (sportName2 == null || sportName2.length() == 0) {
            sportName2 = "--";
        }
        return (!Intrinsics.areEqual(record.getDeviceCategory(), o56.i) || (sportName = record.getSportName()) == null || sportName.length() == 0) ? TuplesKt.to(sportName2, Integer.valueOf(iIntValue)) : TuplesKt.to(record.getSportName(), Integer.valueOf(iIntValue));
    }

    @Nullable
    public final String h(@NotNull Context context, int sportMode, @NotNull SportNameType nameType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nameType, "nameType");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        String str = b(resources, nameType).get(Integer.valueOf(sportMode));
        if (str == null) {
            Resources resources2 = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
            Iterator<Map.Entry<Integer, SportModeSelectNode>> it = f(resources2, nameType).entrySet().iterator();
            while (it.hasNext()) {
                SportModeSelectNode sportModeSelectNodeFindNode = it.next().getValue().findNode(sportMode);
                if (sportModeSelectNodeFindNode != null) {
                    return sportModeSelectNodeFindNode.getName();
                }
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014e A[PHI: r1 r5 r11
  0x014e: PHI (r1v17 java.lang.String) = (r1v13 java.lang.String), (r1v16 java.lang.String), (r1v20 java.lang.String) binds: [B:85:0x01e4, B:74:0x018d, B:62:0x0133] A[DONT_GENERATE, DONT_INLINE]
  0x014e: PHI (r5v12 java.lang.String) = (r5v10 java.lang.String), (r5v11 java.lang.String), (r5v13 java.lang.String) binds: [B:85:0x01e4, B:74:0x018d, B:62:0x0133] A[DONT_GENERATE, DONT_INLINE]
  0x014e: PHI (r11v10 double) = (r11v8 double), (r11v9 double), (r11v11 double) binds: [B:85:0x01e4, B:74:0x018d, B:62:0x0133] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(@NotNull Context context, boolean showName, int sportMode, long totalDistance, long totalTime, @Nullable String runExtra, @NotNull Function3<Object, ? super Double, ? super String, Unit> result) throws Resources.NotFoundException {
        String strI;
        StringBuilder sb;
        String string;
        String strI2;
        double dDoubleValue;
        StringBuilder sb2;
        double dDoubleValue2;
        StringBuilder sb3;
        double dDoubleValue3;
        StringBuilder sb4;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(result, "result");
        JSONObject jSONObject = null;
        if (runExtra != null) {
            try {
                jSONObject = new JSONObject(runExtra);
            } catch (Exception unused) {
            }
        }
        cwk.Companion companion = cwk.INSTANCE;
        Double dI = companion.i(runExtra);
        int iL = l((int) totalTime);
        int iOptInt = jSONObject != null ? jSONObject.optInt(DataCollection.COUNT, 0) : 0;
        String strH = c3d.h(iL);
        double dJ = iL;
        String quantityString = context.getResources().getQuantityString(showName ? R$plurals.sports_record_name_value_min_format : R$plurals.sports_record_value_min_format, (int) dJ);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        if (sportMode != 7 && sportMode != 809) {
            if (sportMode == 908) {
                if (iOptInt > 0) {
                    strI2 = c3d.h(iOptInt);
                    dJ = iOptInt;
                    quantityString = context.getResources().getQuantityString(showName ? R$plurals.sports_record_name_value_count_format : R$plurals.sports_record_value_rope_skipping_count_format, (int) dJ);
                    Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                } else {
                    strI2 = strH;
                }
            } else if (sportMode == 31) {
                int iR = pkg.a.R(runExtra);
                if (iR > 0) {
                    strI2 = c3d.h(iR);
                    dJ = iR;
                    quantityString = context.getResources().getQuantityString(showName ? R$plurals.sports_record_name_value_chp : R$plurals.sports_record_value_badminton_count_format, (int) dJ);
                    Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                }
            } else if (sportMode == 32) {
                pkg pkgVar = pkg.a;
                if (pkgVar.K(runExtra)) {
                    int iG = pkgVar.g(runExtra);
                    strI2 = c3d.h(iG);
                    dJ = iG;
                    quantityString = context.getResources().getQuantityString(showName ? R$plurals.sports_record_name_value_step : R$plurals.sports_record_value_elliptical_machine_count_format, (int) dJ);
                    Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                }
            } else if (sportMode == 33) {
                pkg pkgVar2 = pkg.a;
                if (pkgVar2.M(runExtra)) {
                    int iQ = pkgVar2.Q(runExtra);
                    strI2 = c3d.h(iQ);
                    dJ = iQ;
                    quantityString = context.getResources().getQuantityString(showName ? R$plurals.sports_record_name_value_jiang : R$plurals.sports_record_value_rowing_machine_count_format, (int) dJ);
                    Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                }
            } else if (sportMode == 610) {
                int iV = pkg.a.v(runExtra);
                if (iV > 0) {
                    strI2 = c3d.h(iV);
                    dJ = iV;
                    String quantityString2 = context.getResources().getQuantityString(showName ? R$plurals.sports_record_name_value_tennis_count_format : R$plurals.sports_record_value_tennis_count_format, (int) dJ);
                    Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
                    str = quantityString2;
                    quantityString = StringsKt.indexOf$default((CharSequence) quantityString2, "%2$d", 0, false, 6, (Object) null) != -1 ? StringsKt.replace$default(str, "%2$d", "%2$s", false, 4, (Object) null) : str;
                }
            } else if (sportMode == 612) {
                int iM = pkg.a.m(runExtra);
                if (iM > 0) {
                    strI2 = c3d.h(iM);
                    dJ = iM;
                    String quantityString3 = context.getResources().getQuantityString(showName ? R$plurals.sports_record_name_value_tennis_count_format : R$plurals.sports_record_value_tennis_count_format, (int) dJ);
                    Intrinsics.checkNotNullExpressionValue(quantityString3, "getQuantityString(...)");
                    str = quantityString3;
                    if (StringsKt.indexOf$default((CharSequence) quantityString3, "%2$d", 0, false, 6, (Object) null) != -1) {
                        quantityString = StringsKt.replace$default(str, "%2$d", "%2$s", false, 4, (Object) null);
                    }
                }
            } else if (sportMode == 613) {
                int iJ = pkg.a.j(runExtra);
                if (iJ > 0) {
                    strI2 = c3d.h(iJ);
                    dJ = iJ;
                    String quantityString4 = context.getResources().getQuantityString(showName ? R$plurals.sports_record_name_value_tennis_count_format : R$plurals.sports_record_value_tennis_count_format, (int) dJ);
                    Intrinsics.checkNotNullExpressionValue(quantityString4, "getQuantityString(...)");
                    str = quantityString4;
                    if (StringsKt.indexOf$default((CharSequence) quantityString4, "%2$d", 0, false, 6, (Object) null) != -1) {
                        quantityString = StringsKt.replace$default(str, "%2$d", "%2$s", false, 4, (Object) null);
                    }
                }
            } else if (sportMode == 705) {
                if (pkg.a.F(runExtra)) {
                    if (dI != null) {
                        dDoubleValue3 = dI.doubleValue();
                    } else {
                        Double dC = fwk.c(Double.valueOf(totalDistance / 1000.0d));
                        Intrinsics.checkNotNullExpressionValue(dC, "autoFormat2Mile(...)");
                        dDoubleValue3 = dC.doubleValue();
                    }
                    dJ = dDoubleValue3;
                    strI = m(Double.valueOf(Math.min(dJ, 999.99d)));
                    String strC = companion.c();
                    if (showName) {
                        sb4 = new StringBuilder();
                        sb4.append("%1$s %2$s ");
                    } else {
                        sb4 = new StringBuilder();
                        sb4.append("%s ");
                    }
                    sb4.append(strC);
                    string = sb4.toString();
                }
                strI2 = strH;
            } else {
                if (sportMode == 5) {
                    RunExtra runExtra2 = (RunExtra) nk8.a(runExtra, RunExtra.class);
                    long totalFloors = runExtra2 != null ? runExtra2.getTotalFloors() : 0L;
                    dJ = totalFloors;
                    strI2 = c3d.i(totalFloors);
                    quantityString = context.getResources().getQuantityString(showName ? R$plurals.sports_climbing_floors_show_name_unit : R$plurals.sports_climbing_floors_unit, (int) totalFloors);
                    Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                } else if (sportMode == 802 || sportMode == 803 || sportMode == 804 || sportMode == 805 || sportMode == 806) {
                    if (totalDistance > 0) {
                        if (dI != null) {
                            dDoubleValue = dI.doubleValue();
                        } else {
                            Double dC2 = fwk.c(Double.valueOf(totalDistance / 1000.0d));
                            Intrinsics.checkNotNullExpressionValue(dC2, "autoFormat2Mile(...)");
                            dDoubleValue = dC2.doubleValue();
                        }
                        dJ = dDoubleValue;
                        strI = m(Double.valueOf(dJ));
                        String strC2 = companion.c();
                        if (showName) {
                            sb2 = new StringBuilder();
                            sb2.append("%1$s %2$s ");
                        } else {
                            sb2 = new StringBuilder();
                            sb2.append("%s ");
                        }
                        sb2.append(strC2);
                        string = sb2.toString();
                    }
                    strI2 = strH;
                } else {
                    if (bfk.o.contains(Integer.valueOf(sportMode)) && !bfk.p.contains(Integer.valueOf(sportMode))) {
                        if (dI != null) {
                            dDoubleValue2 = dI.doubleValue();
                        } else {
                            Double dC3 = fwk.c(Double.valueOf(totalDistance / 1000.0d));
                            Intrinsics.checkNotNullExpressionValue(dC3, "autoFormat2Mile(...)");
                            dDoubleValue2 = dC3.doubleValue();
                        }
                        dJ = dDoubleValue2;
                        strI = m(Double.valueOf(dJ));
                        String strC3 = companion.c();
                        if (showName) {
                            sb3 = new StringBuilder();
                            sb3.append("%1$s %2$s ");
                        } else {
                            sb3 = new StringBuilder();
                            sb3.append("%s ");
                        }
                        sb3.append(strC3);
                        string = sb3.toString();
                    }
                    strI2 = strH;
                }
            }
            result.invoke(strI2, Double.valueOf(dJ), quantityString);
        }
        dJ = fwk.J(runExtra, (int) totalDistance);
        strI = c3d.i((long) dJ);
        String strE = companion.e((int) dJ);
        if (showName) {
            sb = new StringBuilder();
            sb.append("%1$s %2$s ");
        } else {
            sb = new StringBuilder();
            sb.append("%s ");
        }
        sb.append(strE);
        string = sb.toString();
        quantityString = string;
        strI2 = strI;
        result.invoke(strI2, Double.valueOf(dJ), quantityString);
    }

    public final void j(@NotNull Context context, boolean showName, @NotNull TrackMetadataStat data, @NotNull Function3<Object, ? super Double, ? super String, Unit> result) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(result, "result");
        i(context, showName, data.getSportMode(), data.getTotalDistance(), data.getTotalTime(), data.getRunExtra(), result);
    }
}
