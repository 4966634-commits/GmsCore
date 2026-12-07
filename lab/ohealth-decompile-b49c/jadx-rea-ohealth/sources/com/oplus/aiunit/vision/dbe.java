package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sports.recommend.bean.BaseCellId;
import com.heytap.sports.recommend.bean.BaseHrInfo;
import com.heytap.sports.recommend.bean.BloodPressureData;
import com.heytap.sports.recommend.bean.ComEntryCell;
import com.heytap.sports.recommend.bean.CompositeCell;
import com.heytap.sports.recommend.bean.EntryCell;
import com.heytap.sports.recommend.bean.EntryData;
import com.heytap.sports.recommend.bean.EntryWTime;
import com.heytap.sports.recommend.bean.FatmaxData;
import com.heytap.sports.recommend.bean.GuideSportsPurpose;
import com.heytap.sports.recommend.bean.HealthCell;
import com.heytap.sports.recommend.bean.HealthCellStatus;
import com.heytap.sports.recommend.bean.HealthSingleCell;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.bean.HealthStatusId;
import com.heytap.sports.recommend.bean.HrvCell;
import com.heytap.sports.recommend.bean.IntPair;
import com.heytap.sports.recommend.bean.LevelEntryData;
import com.heytap.sports.recommend.bean.MenstrualCell;
import com.heytap.sports.recommend.bean.MotionHealthStatus;
import com.heytap.sports.recommend.bean.MotionPostSportsStatus;
import com.heytap.sports.recommend.bean.NormalStatus;
import com.heytap.sports.recommend.bean.SleepCell;
import com.heytap.sports.recommend.bean.SportCellInfo;
import com.heytap.sports.recommend.bean.SportWorkingInfo;
import com.heytap.sports.recommend.bean.StatusEntry;
import com.heytap.sportwatch.proto.RecommendProto;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00109\u001a\u0002082\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010>\u001a\u00020=2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010C\u001a\u00020B2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010H\u001a\u00020G2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010M\u001a\u00020L2\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010R\u001a\u00020Q2\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010W\u001a\u00020V2\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bW\u0010X¨\u0006Y"}, d2 = {"Lcom/oplus/aiunit/vision/dbe;", "", "<init>", "()V", "Lcom/heytap/sportwatch/proto/RecommendProto$health_status;", "protoHealthStatus", "Lcom/heytap/sports/recommend/bean/HealthStatus;", "j", "(Lcom/heytap/sportwatch/proto/RecommendProto$health_status;)Lcom/heytap/sports/recommend/bean/HealthStatus;", "Lcom/heytap/sportwatch/proto/RecommendProto$status_entry;", "protoStatusEntry", "Lcom/heytap/sports/recommend/bean/StatusEntry;", TtmlNode.TAG_P, "(Lcom/heytap/sportwatch/proto/RecommendProto$status_entry;)Lcom/heytap/sports/recommend/bean/StatusEntry;", "Lcom/heytap/sportwatch/proto/RecommendProto$level_entry_data;", "protoLevelEntryData", "Lcom/heytap/sports/recommend/bean/LevelEntryData;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/sportwatch/proto/RecommendProto$level_entry_data;)Lcom/heytap/sports/recommend/bean/LevelEntryData;", "Lcom/heytap/sportwatch/proto/RecommendProto$entry_w_time;", "protoEntryWithTime", "Lcom/heytap/sports/recommend/bean/EntryWTime;", "g", "(Lcom/heytap/sportwatch/proto/RecommendProto$entry_w_time;)Lcom/heytap/sports/recommend/bean/EntryWTime;", "Lcom/heytap/sportwatch/proto/RecommendProto$entry_data;", "protoEntryData", "Lcom/heytap/sports/recommend/bean/EntryData;", "f", "(Lcom/heytap/sportwatch/proto/RecommendProto$entry_data;)Lcom/heytap/sports/recommend/bean/EntryData;", "Lcom/heytap/sportwatch/proto/RecommendProto$com_entry_cell;", "protoComEntryCell", "Lcom/heytap/sports/recommend/bean/ComEntryCell;", "c", "(Lcom/heytap/sportwatch/proto/RecommendProto$com_entry_cell;)Lcom/heytap/sports/recommend/bean/ComEntryCell;", "Lcom/heytap/sportwatch/proto/RecommendProto$entry_cell;", "protoEntryCell", "Lcom/heytap/sports/recommend/bean/EntryCell;", "e", "(Lcom/heytap/sportwatch/proto/RecommendProto$entry_cell;)Lcom/heytap/sports/recommend/bean/EntryCell;", "Lcom/heytap/sportwatch/proto/RecommendProto$health_cell;", "protoHealthCell", "Lcom/heytap/sports/recommend/bean/HealthCell;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/sportwatch/proto/RecommendProto$health_cell;)Lcom/heytap/sports/recommend/bean/HealthCell;", "Lcom/heytap/sportwatch/proto/RecommendProto$composite_cell;", "protoCompositeCell", "Lcom/heytap/sports/recommend/bean/CompositeCell;", "d", "(Lcom/heytap/sportwatch/proto/RecommendProto$composite_cell;)Lcom/heytap/sports/recommend/bean/CompositeCell;", "Lcom/heytap/sportwatch/proto/RecommendProto$health_single_cell;", "protoHealthSingleCell", "Lcom/heytap/sports/recommend/bean/HealthSingleCell;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/sportwatch/proto/RecommendProto$health_single_cell;)Lcom/heytap/sports/recommend/bean/HealthSingleCell;", "Lcom/heytap/sportwatch/proto/RecommendProto$blood_pressure_data;", "protoBloodPressureData", "Lcom/heytap/sports/recommend/bean/BloodPressureData;", "b", "(Lcom/heytap/sportwatch/proto/RecommendProto$blood_pressure_data;)Lcom/heytap/sports/recommend/bean/BloodPressureData;", "Lcom/heytap/sportwatch/proto/RecommendProto$int_pair;", "protoIntPair", "Lcom/heytap/sports/recommend/bean/IntPair;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/sportwatch/proto/RecommendProto$int_pair;)Lcom/heytap/sports/recommend/bean/IntPair;", "Lcom/heytap/sportwatch/proto/RecommendProto$sleep_cell;", "protoSleepCell", "Lcom/heytap/sports/recommend/bean/SleepCell;", "o", "(Lcom/heytap/sportwatch/proto/RecommendProto$sleep_cell;)Lcom/heytap/sports/recommend/bean/SleepCell;", "Lcom/heytap/sportwatch/proto/RecommendProto$hrv_cell;", "protoHrvCell", "Lcom/heytap/sports/recommend/bean/HrvCell;", "k", "(Lcom/heytap/sportwatch/proto/RecommendProto$hrv_cell;)Lcom/heytap/sports/recommend/bean/HrvCell;", "Lcom/heytap/sportwatch/proto/RecommendProto$menstrual_cell;", "protoMenstrualCell", "Lcom/heytap/sports/recommend/bean/MenstrualCell;", "n", "(Lcom/heytap/sportwatch/proto/RecommendProto$menstrual_cell;)Lcom/heytap/sports/recommend/bean/MenstrualCell;", "Lcom/heytap/sportwatch/proto/RecommendProto$sport_working_info;", "protoSportWorkingInfo", "Lcom/heytap/sports/recommend/bean/SportWorkingInfo;", "q", "(Lcom/heytap/sportwatch/proto/RecommendProto$sport_working_info;)Lcom/heytap/sports/recommend/bean/SportWorkingInfo;", "Lcom/heytap/sportwatch/proto/RecommendProto$user_base_hr_info;", "protoBaseHrInfoInfo", "Lcom/heytap/sports/recommend/bean/BaseHrInfo;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sportwatch/proto/RecommendProto$user_base_hr_info;)Lcom/heytap/sports/recommend/bean/BaseHrInfo;", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPbHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PbHandler.kt\ncom/heytap/sports/recommend/util/PbHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,309:1\n40#1:310\n40#1:311\n40#1:323\n40#1:333\n40#1:334\n40#1:335\n40#1:340\n40#1:341\n40#1:342\n40#1:354\n1563#2:312\n1634#2,3:313\n1563#2:316\n1634#2,3:317\n1563#2:320\n1634#2,2:321\n1636#2:324\n1563#2:325\n1634#2,3:326\n1563#2:329\n1634#2,3:330\n1563#2:336\n1634#2,3:337\n1563#2:343\n1634#2,3:344\n1563#2:347\n1634#2,3:348\n1563#2:351\n1634#2,2:352\n1636#2:355\n*S KotlinDebug\n*F\n+ 1 PbHandler.kt\ncom/heytap/sports/recommend/util/PbHandler\n*L\n51#1:310\n53#1:311\n101#1:323\n168#1:333\n169#1:334\n170#1:335\n207#1:340\n208#1:341\n209#1:342\n290#1:354\n60#1:312\n60#1:313,3\n89#1:316\n89#1:317,3\n100#1:320\n100#1:321,2\n100#1:324\n103#1:325\n103#1:326,3\n145#1:329\n145#1:330,3\n196#1:336\n196#1:337,3\n223#1:343\n223#1:344,3\n272#1:347\n272#1:348,3\n283#1:351\n283#1:352,2\n283#1:355\n*E\n"})
/* loaded from: classes7.dex */
public final class dbe {

    @NotNull
    public static final dbe a = new dbe();

    public final BaseHrInfo a(RecommendProto.user_base_hr_info protoBaseHrInfoInfo) {
        int restHr = protoBaseHrInfoInfo.getRestHr();
        int maxHr = protoBaseHrInfoInfo.getMaxHr();
        List<Integer> hrSecList = protoBaseHrInfoInfo.getHrSecList();
        Intrinsics.checkNotNullExpressionValue(hrSecList, "getHrSecList(...)");
        return new BaseHrInfo(restHr, maxHr, hrSecList);
    }

    public final BloodPressureData b(RecommendProto.blood_pressure_data protoBloodPressureData) {
        List<Integer> dataList = protoBloodPressureData.getDataList();
        Intrinsics.checkNotNullExpressionValue(dataList, "getDataList(...)");
        List<RecommendProto.int_pair> statusRangeList = protoBloodPressureData.getStatusRangeList();
        Intrinsics.checkNotNullExpressionValue(statusRangeList, "getStatusRangeList(...)");
        List<RecommendProto.int_pair> list = statusRangeList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RecommendProto.int_pair int_pairVar : list) {
            dbe dbeVar = a;
            Intrinsics.checkNotNull(int_pairVar);
            arrayList.add(dbeVar.l(int_pairVar));
        }
        return new BloodPressureData(dataList, arrayList);
    }

    public final ComEntryCell c(RecommendProto.com_entry_cell protoComEntryCell) {
        List<RecommendProto.entry_cell> dataList = protoComEntryCell.getDataList();
        Intrinsics.checkNotNullExpressionValue(dataList, "getDataList(...)");
        List<RecommendProto.entry_cell> list = dataList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RecommendProto.entry_cell entry_cellVar : list) {
            dbe dbeVar = a;
            Intrinsics.checkNotNull(entry_cellVar);
            arrayList.add(dbeVar.e(entry_cellVar));
        }
        return new ComEntryCell(arrayList);
    }

    public final CompositeCell d(RecommendProto.composite_cell protoCompositeCell) {
        List<RecommendProto.health_single_cell> dataList = protoCompositeCell.getDataList();
        Intrinsics.checkNotNullExpressionValue(dataList, "getDataList(...)");
        List<RecommendProto.health_single_cell> list = dataList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RecommendProto.health_single_cell health_single_cellVar : list) {
            dbe dbeVar = a;
            Intrinsics.checkNotNull(health_single_cellVar);
            arrayList.add(dbeVar.i(health_single_cellVar));
        }
        return new CompositeCell(arrayList);
    }

    public final EntryCell e(RecommendProto.entry_cell protoEntryCell) {
        String langCode = protoEntryCell.getLangCode();
        Intrinsics.checkNotNullExpressionValue(langCode, "getLangCode(...)");
        String entryStr = protoEntryCell.getEntryStr();
        Intrinsics.checkNotNullExpressionValue(entryStr, "getEntryStr(...)");
        return new EntryCell(langCode, entryStr);
    }

    public final EntryData f(RecommendProto.entry_data protoEntryData) {
        ComEntryCell comEntryCellC;
        int entryId = protoEntryData.getEntryId();
        String defaultStr = protoEntryData.getDefaultStr();
        Intrinsics.checkNotNullExpressionValue(defaultStr, "getDefaultStr(...)");
        if (protoEntryData.hasTrans()) {
            RecommendProto.com_entry_cell trans = protoEntryData.getTrans();
            Intrinsics.checkNotNullExpressionValue(trans, "getTrans(...)");
            comEntryCellC = c(trans);
        } else {
            comEntryCellC = null;
        }
        return new EntryData(entryId, defaultStr, comEntryCellC);
    }

    public final EntryWTime g(RecommendProto.entry_w_time protoEntryWithTime) {
        EntryData entryDataF;
        int startTime = protoEntryWithTime.getStartTime();
        int endTime = protoEntryWithTime.getEndTime();
        int entryId = protoEntryWithTime.getEntryId();
        if (protoEntryWithTime.hasEntry()) {
            RecommendProto.entry_data entry = protoEntryWithTime.getEntry();
            Intrinsics.checkNotNullExpressionValue(entry, "getEntry(...)");
            entryDataF = f(entry);
        } else {
            entryDataF = null;
        }
        return new EntryWTime(startTime, endTime, entryId, entryDataF);
    }

    public final HealthCell h(RecommendProto.health_cell protoHealthCell) {
        CompositeCell compositeCellD;
        SleepCell sleepCellO;
        HrvCell hrvCellK;
        int healthIdValue = protoHealthCell.getHealthIdValue();
        Object obj = HealthStatusId.S_NULL;
        Object obj2 = (Enum) ArraysKt.getOrNull(HealthStatusId.values(), healthIdValue);
        if (obj2 != null) {
            obj = obj2;
        }
        HealthStatusId healthStatusId = (HealthStatusId) obj;
        int healthLevelValue = protoHealthCell.getHealthLevelValue();
        Object obj3 = HealthCellStatus.HEALTH_NULL;
        Object obj4 = (Enum) ArraysKt.getOrNull(HealthCellStatus.values(), healthLevelValue);
        if (obj4 != null) {
            obj3 = obj4;
        }
        HealthCellStatus healthCellStatus = (HealthCellStatus) obj3;
        int isNorValue = protoHealthCell.getIsNorValue();
        Object obj5 = NormalStatus.LEVEL_NONE;
        Object obj6 = (Enum) ArraysKt.getOrNull(NormalStatus.values(), isNorValue);
        if (obj6 != null) {
            obj5 = obj6;
        }
        NormalStatus normalStatus = (NormalStatus) obj5;
        MenstrualCell menstrualCellN = null;
        Integer numValueOf = protoHealthCell.getPayloadCase() == RecommendProto.health_cell.PayloadCase.HEALTH_DATA ? Integer.valueOf(protoHealthCell.getHealthData()) : null;
        if (protoHealthCell.getPayloadCase() == RecommendProto.health_cell.PayloadCase.C_DATA) {
            RecommendProto.composite_cell cData = protoHealthCell.getCData();
            Intrinsics.checkNotNullExpressionValue(cData, "getCData(...)");
            compositeCellD = d(cData);
        } else {
            compositeCellD = null;
        }
        if (protoHealthCell.getPayloadCase() == RecommendProto.health_cell.PayloadCase.S_DATA) {
            RecommendProto.sleep_cell sData = protoHealthCell.getSData();
            Intrinsics.checkNotNullExpressionValue(sData, "getSData(...)");
            sleepCellO = o(sData);
        } else {
            sleepCellO = null;
        }
        if (protoHealthCell.getPayloadCase() == RecommendProto.health_cell.PayloadCase.H_DATA) {
            RecommendProto.hrv_cell hData = protoHealthCell.getHData();
            Intrinsics.checkNotNullExpressionValue(hData, "getHData(...)");
            hrvCellK = k(hData);
        } else {
            hrvCellK = null;
        }
        if (protoHealthCell.getPayloadCase() == RecommendProto.health_cell.PayloadCase.M_DATA) {
            RecommendProto.menstrual_cell mData = protoHealthCell.getMData();
            Intrinsics.checkNotNullExpressionValue(mData, "getMData(...)");
            menstrualCellN = n(mData);
        }
        return new HealthCell(healthStatusId, healthCellStatus, normalStatus, numValueOf, compositeCellD, sleepCellO, hrvCellK, menstrualCellN);
    }

    public final HealthSingleCell i(RecommendProto.health_single_cell protoHealthSingleCell) {
        BloodPressureData bloodPressureDataB;
        int healthIdValue = protoHealthSingleCell.getHealthIdValue();
        Object obj = BaseCellId.B_NULL;
        Object obj2 = (Enum) ArraysKt.getOrNull(BaseCellId.values(), healthIdValue);
        if (obj2 != null) {
            obj = obj2;
        }
        BaseCellId baseCellId = (BaseCellId) obj;
        int isNorValue = protoHealthSingleCell.getIsNorValue();
        Object obj3 = NormalStatus.LEVEL_NONE;
        Object obj4 = (Enum) ArraysKt.getOrNull(NormalStatus.values(), isNorValue);
        if (obj4 != null) {
            obj3 = obj4;
        }
        NormalStatus normalStatus = (NormalStatus) obj3;
        int healthLevelValue = protoHealthSingleCell.getHealthLevelValue();
        Object obj5 = HealthCellStatus.HEALTH_NULL;
        Object obj6 = (Enum) ArraysKt.getOrNull(HealthCellStatus.values(), healthLevelValue);
        if (obj6 != null) {
            obj5 = obj6;
        }
        HealthCellStatus healthCellStatus = (HealthCellStatus) obj5;
        int healthValue = protoHealthSingleCell.getHealthValue();
        if (protoHealthSingleCell.hasBloodPreData()) {
            RecommendProto.blood_pressure_data bloodPreData = protoHealthSingleCell.getBloodPreData();
            Intrinsics.checkNotNullExpressionValue(bloodPreData, "getBloodPreData(...)");
            bloodPressureDataB = b(bloodPreData);
        } else {
            bloodPressureDataB = null;
        }
        return new HealthSingleCell(baseCellId, normalStatus, healthCellStatus, healthValue, bloodPressureDataB);
    }

    @NotNull
    public final HealthStatus j(@NotNull RecommendProto.health_status protoHealthStatus) {
        MotionPostSportsStatus motionPostSportsStatus;
        StatusEntry statusEntryP;
        SportWorkingInfo sportWorkingInfoQ;
        BaseHrInfo baseHrInfoA;
        Intrinsics.checkNotNullParameter(protoHealthStatus, "protoHealthStatus");
        int updateTimestamp = protoHealthStatus.getUpdateTimestamp();
        int healthValue = protoHealthStatus.getHealthValue();
        Object obj = MotionHealthStatus.H_NULL;
        Object obj2 = (Enum) ArraysKt.getOrNull(MotionHealthStatus.values(), healthValue);
        if (obj2 != null) {
            obj = obj2;
        }
        MotionHealthStatus motionHealthStatus = (MotionHealthStatus) obj;
        if (protoHealthStatus.hasAfterMotion()) {
            int afterMotionValue = protoHealthStatus.getAfterMotionValue();
            Object obj3 = MotionPostSportsStatus.P_NULL;
            Object obj4 = (Enum) ArraysKt.getOrNull(MotionPostSportsStatus.values(), afterMotionValue);
            if (obj4 != null) {
                obj3 = obj4;
            }
            motionPostSportsStatus = (MotionPostSportsStatus) obj3;
        } else {
            motionPostSportsStatus = null;
        }
        int abnormalNum = protoHealthStatus.getAbnormalNum();
        RecommendProto.status_entry mainEntry = protoHealthStatus.getMainEntry();
        Intrinsics.checkNotNullExpressionValue(mainEntry, "getMainEntry(...)");
        StatusEntry statusEntryP2 = p(mainEntry);
        if (protoHealthStatus.hasSecondEntry()) {
            RecommendProto.status_entry secondEntry = protoHealthStatus.getSecondEntry();
            Intrinsics.checkNotNullExpressionValue(secondEntry, "getSecondEntry(...)");
            statusEntryP = p(secondEntry);
        } else {
            statusEntryP = null;
        }
        List<RecommendProto.health_cell> dataCellList = protoHealthStatus.getDataCellList();
        Intrinsics.checkNotNullExpressionValue(dataCellList, "getDataCellList(...)");
        List<RecommendProto.health_cell> list = dataCellList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RecommendProto.health_cell health_cellVar : list) {
            dbe dbeVar = a;
            Intrinsics.checkNotNull(health_cellVar);
            arrayList.add(dbeVar.h(health_cellVar));
        }
        if (protoHealthStatus.hasInfo()) {
            RecommendProto.sport_working_info info = protoHealthStatus.getInfo();
            Intrinsics.checkNotNullExpressionValue(info, "getInfo(...)");
            sportWorkingInfoQ = q(info);
        } else {
            sportWorkingInfoQ = null;
        }
        if (protoHealthStatus.hasHrInfo()) {
            RecommendProto.user_base_hr_info hrInfo = protoHealthStatus.getHrInfo();
            Intrinsics.checkNotNullExpressionValue(hrInfo, "getHrInfo(...)");
            baseHrInfoA = a(hrInfo);
        } else {
            baseHrInfoA = null;
        }
        int requestValue = protoHealthStatus.getRequestValue();
        int version = protoHealthStatus.getVersion();
        int backIsInvalid = protoHealthStatus.getBackIsInvalid();
        String curLangCode = protoHealthStatus.getCurLangCode();
        Intrinsics.checkNotNullExpressionValue(curLangCode, "getCurLangCode(...)");
        return new HealthStatus(updateTimestamp, motionHealthStatus, motionPostSportsStatus, abnormalNum, statusEntryP2, statusEntryP, arrayList, sportWorkingInfoQ, baseHrInfoA, requestValue, version, backIsInvalid, curLangCode, protoHealthStatus.hasFatHrInfo() ? new FatmaxData(protoHealthStatus.getFatHrInfo().getMinHr(), protoHealthStatus.getFatHrInfo().getMaxHr()) : null);
    }

    public final HrvCell k(RecommendProto.hrv_cell protoHrvCell) {
        return new HrvCell(protoHrvCell.getValue(), protoHrvCell.getLow(), protoHrvCell.getHigh());
    }

    public final IntPair l(RecommendProto.int_pair protoIntPair) {
        return new IntPair(protoIntPair.getFirst(), protoIntPair.getSecond());
    }

    public final LevelEntryData m(RecommendProto.level_entry_data protoLevelEntryData) {
        List<Integer> purposeValueList = protoLevelEntryData.getPurposeValueList();
        Intrinsics.checkNotNullExpressionValue(purposeValueList, "getPurposeValueList(...)");
        List<Integer> list = purposeValueList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Integer num : list) {
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            Object obj = GuideSportsPurpose.NOT_SET;
            Object obj2 = (Enum) ArraysKt.getOrNull(GuideSportsPurpose.values(), iIntValue);
            if (obj2 != null) {
                obj = obj2;
            }
            arrayList.add((GuideSportsPurpose) obj);
        }
        List<RecommendProto.entry_w_time> entryArrList = protoLevelEntryData.getEntryArrList();
        Intrinsics.checkNotNullExpressionValue(entryArrList, "getEntryArrList(...)");
        List<RecommendProto.entry_w_time> list2 = entryArrList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (RecommendProto.entry_w_time entry_w_timeVar : list2) {
            dbe dbeVar = a;
            Intrinsics.checkNotNull(entry_w_timeVar);
            arrayList2.add(dbeVar.g(entry_w_timeVar));
        }
        return new LevelEntryData(arrayList, arrayList2);
    }

    public final MenstrualCell n(RecommendProto.menstrual_cell protoMenstrualCell) {
        int day = protoMenstrualCell.getDay();
        List<RecommendProto.entry_data> entryList = protoMenstrualCell.getEntryList();
        Intrinsics.checkNotNullExpressionValue(entryList, "getEntryList(...)");
        List<RecommendProto.entry_data> list = entryList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RecommendProto.entry_data entry_dataVar : list) {
            dbe dbeVar = a;
            Intrinsics.checkNotNull(entry_dataVar);
            arrayList.add(dbeVar.f(entry_dataVar));
        }
        return new MenstrualCell(day, arrayList);
    }

    public final SleepCell o(RecommendProto.sleep_cell protoSleepCell) {
        return new SleepCell(protoSleepCell.getSleepScore(), protoSleepCell.getSleepDuration());
    }

    public final StatusEntry p(RecommendProto.status_entry protoStatusEntry) {
        List<RecommendProto.level_entry_data> entryList = protoStatusEntry.getEntryList();
        Intrinsics.checkNotNullExpressionValue(entryList, "getEntryList(...)");
        List<RecommendProto.level_entry_data> list = entryList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RecommendProto.level_entry_data level_entry_dataVar : list) {
            dbe dbeVar = a;
            Intrinsics.checkNotNull(level_entry_dataVar);
            arrayList.add(dbeVar.m(level_entry_dataVar));
        }
        return new StatusEntry(arrayList);
    }

    public final SportWorkingInfo q(RecommendProto.sport_working_info protoSportWorkingInfo) {
        List<RecommendProto.sport_cell_info> dataList = protoSportWorkingInfo.getDataList();
        Intrinsics.checkNotNullExpressionValue(dataList, "getDataList(...)");
        List<RecommendProto.sport_cell_info> list = dataList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RecommendProto.sport_cell_info sport_cell_infoVar : list) {
            int startTime = sport_cell_infoVar.getStartTime();
            int sportMode = sport_cell_infoVar.getSportMode();
            int duration = sport_cell_infoVar.getDuration();
            int avgHr = sport_cell_infoVar.getAvgHr();
            int kcal = sport_cell_infoVar.getKcal();
            int sportStrengthValue = sport_cell_infoVar.getSportStrengthValue();
            Object obj = MotionPostSportsStatus.P_NULL;
            Object obj2 = (Enum) ArraysKt.getOrNull(MotionPostSportsStatus.values(), sportStrengthValue);
            if (obj2 != null) {
                obj = obj2;
            }
            arrayList.add(new SportCellInfo(startTime, sportMode, duration, avgHr, kcal, (MotionPostSportsStatus) obj));
        }
        return new SportWorkingInfo(arrayList);
    }
}
