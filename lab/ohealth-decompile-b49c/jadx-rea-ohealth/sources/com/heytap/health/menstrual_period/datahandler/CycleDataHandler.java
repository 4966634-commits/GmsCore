package com.heytap.health.menstrual_period.datahandler;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.menstrualcycle.Ovulation;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.menstrual.data.DateType;
import com.heytap.health.menstrual.data.MenstrualCyclePredictiveBean;
import com.heytap.health.menstrual.data.MenstrualCyclePredictiveItemBean;
import com.heytap.health.menstrual.data.PeriodCloseStatus;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.health.menstrual_period.viewmodel.CycleRepository;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.bk4;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fl4;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.r0c;
import com.oplus.aiunit.vision.ttb;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.zzd;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u0085\u00012\u00020\u0001:\u0001{B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0015\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010 \u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\u00192\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0004H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J/\u0010$\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0019H\u0002¢\u0006\u0004\b(\u0010'JM\u0010-\u001a\u00020\t2\u0006\u0010)\u001a\u00020\u000f2\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010+\u001a\u00020\u00192\b\b\u0002\u0010,\u001a\u00020\u00192\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0004H\u0002¢\u0006\u0004\b-\u0010.J'\u00102\u001a\u00020\t2\u0006\u0010)\u001a\u00020\u000f2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u0019H\u0002¢\u0006\u0004\b2\u00103JE\u00104\u001a\u0004\u0018\u00010\u00122\u0006\u0010)\u001a\u00020\u000f2\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010+\u001a\u00020\u00192\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0004H\u0002¢\u0006\u0004\b4\u00105J-\u00107\u001a\u00020\t2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0004H\u0002¢\u0006\u0004\b7\u00108J\u001d\u00109\u001a\u00020\t2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00192\u0006\u0010;\u001a\u00020/H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00192\u0006\u0010;\u001a\u00020/H\u0002¢\u0006\u0004\b>\u0010=J\u0017\u0010?\u001a\u00020\u00192\u0006\u0010;\u001a\u00020/H\u0002¢\u0006\u0004\b?\u0010=J\u001f\u0010@\u001a\u00020\u00192\u0006\u0010;\u001a\u00020/2\u0006\u0010)\u001a\u00020\u000fH\u0002¢\u0006\u0004\b@\u0010AJ\u001f\u0010B\u001a\u00020\u00192\u0006\u0010;\u001a\u00020/2\u0006\u0010)\u001a\u00020\u000fH\u0002¢\u0006\u0004\bB\u0010AJ\u001f\u0010C\u001a\u00020\u00192\u0006\u0010;\u001a\u00020/2\u0006\u0010)\u001a\u00020\u000fH\u0002¢\u0006\u0004\bC\u0010AJ\u001f\u0010D\u001a\u00020\u00192\u0006\u0010;\u001a\u00020/2\u0006\u0010)\u001a\u00020\u000fH\u0002¢\u0006\u0004\bD\u0010AJW\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0004¢\u0006\u0004\bE\u0010FJ5\u0010G\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\u0006\u0010\u0014\u001a\u00020\u00072\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0004¢\u0006\u0004\bG\u0010HJ!\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0004\bI\u0010JJk\u0010P\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020K2\u0006\u0010M\u001a\u00020K2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010O\u001a\u00020\u00192\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010+\u001a\u00020\u00192\b\b\u0002\u0010,\u001a\u00020\u00192\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0004¢\u0006\u0004\bP\u0010QJ?\u0010T\u001a\u00020\u000f2\u0006\u0010R\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u00052\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0004¢\u0006\u0004\bT\u0010UJ!\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010W\u001a\b\u0012\u0004\u0012\u00020V0\u0011¢\u0006\u0004\bX\u0010JJ-\u0010Y\u001a\u00020\u00052\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00112\u0006\u0010L\u001a\u00020/2\u0006\u0010M\u001a\u00020/¢\u0006\u0004\bY\u0010ZJ%\u0010\\\u001a\b\u0012\u0004\u0012\u00020[0\u00112\b\u0010)\u001a\u0004\u0018\u00010\u000f2\u0006\u0010;\u001a\u00020/¢\u0006\u0004\b\\\u0010]J'\u0010^\u001a\u0004\u0018\u00010\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00112\u0006\u0010;\u001a\u00020/¢\u0006\u0004\b^\u0010_J!\u0010`\u001a\u0004\u0018\u00010\u00052\b\u0010)\u001a\u0004\u0018\u00010\u000f2\u0006\u0010;\u001a\u00020/¢\u0006\u0004\b`\u0010aJ\u001d\u0010c\u001a\u00020\u00072\u0006\u0010L\u001a\u00020/2\u0006\u0010b\u001a\u00020/¢\u0006\u0004\bc\u0010dJ!\u0010e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0004\be\u0010JJ\u001d\u0010h\u001a\u00020\u000f2\u0006\u0010f\u001a\u00020\u00072\u0006\u0010g\u001a\u00020/¢\u0006\u0004\bh\u0010iJ%\u0010j\u001a\u00020\u00072\u0006\u0010;\u001a\u00020/2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011¢\u0006\u0004\bj\u0010kJ%\u0010l\u001a\u00020\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00112\u0006\u0010;\u001a\u00020/¢\u0006\u0004\bl\u0010_J+\u0010m\u001a\b\u0012\u0004\u0012\u00020[0\u00112\u0006\u0010;\u001a\u00020/2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011¢\u0006\u0004\bm\u0010nJ%\u0010p\u001a\u00020\u00072\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00112\u0006\u0010o\u001a\u00020/¢\u0006\u0004\bp\u0010qJ\u001d\u0010r\u001a\u00020\u00192\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011¢\u0006\u0004\br\u0010sJ#\u0010t\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011¢\u0006\u0004\bt\u0010JJ#\u0010u\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011¢\u0006\u0004\bu\u0010JJ\u0015\u0010v\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u000f¢\u0006\u0004\bv\u0010wJ\u0015\u0010x\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u000f¢\u0006\u0004\bx\u0010wJ\u0015\u0010y\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u000f¢\u0006\u0004\by\u0010wR\u001b\u0010\u007f\u001a\u00020z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R \u0010\u0084\u0001\u001a\u00030\u0080\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0081\u0001\u0010|\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006\u0086\u0001"}, d2 = {"Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/rbe;", "allPeriodData", "", "defaultPeriodDays", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/util/List;I)V", "Lcom/heytap/health/menstrual/data/MenstrualCyclePredictiveBean;", ExifInterface.GPS_DIRECTION_TRUE, "()Lcom/heytap/health/menstrual/data/MenstrualCyclePredictiveBean;", "Lcom/oplus/aiunit/vision/xh4;", "cycleList", "", "Lcom/oplus/aiunit/vision/zzd;", "ovulationListData", "defaultCycleDays", "e", "(Ljava/util/List;Ljava/util/List;II)V", "firstCycle", "secondCycle", "", "S", "(Lcom/oplus/aiunit/vision/xh4;Lcom/oplus/aiunit/vision/xh4;)Z", "toMergeCycle", "beMergedCycle", "isLastCycle", "pendingOvulationDeletions", "P", "(Lcom/oplus/aiunit/vision/xh4;Lcom/oplus/aiunit/vision/xh4;IZLjava/util/List;)V", "R", "(Lcom/oplus/aiunit/vision/xh4;Lcom/oplus/aiunit/vision/xh4;)V", "k", "(Lcom/oplus/aiunit/vision/xh4;Lcom/oplus/aiunit/vision/xh4;IZ)V", ExifInterface.LONGITUDE_WEST, "()Z", "M", "cycle", "allOvulationData", "isSkipCheckOvulation", "skipCreateOvulation", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/xh4;Ljava/util/List;ZZLjava/util/List;)V", "Ljava/time/LocalDate;", "allPeriodEndDate", "overlapStartExclusive", "f", "(Lcom/oplus/aiunit/vision/xh4;Ljava/time/LocalDate;Z)V", UserInfo.SEX_OTHER, "(Lcom/oplus/aiunit/vision/xh4;Ljava/util/List;ZLjava/util/List;)Lcom/oplus/aiunit/vision/zzd;", "deleteList", "j", "(Ljava/util/List;Ljava/util/List;)V", TtmlNode.TAG_P, "(Ljava/util/List;)V", "date", "N", "(Ljava/time/LocalDate;)Z", ExifInterface.LONGITUDE_EAST, "I", "J", "(Ljava/time/LocalDate;Lcom/oplus/aiunit/vision/xh4;)Z", "K", "G", "H", "X", "(Ljava/util/List;Ljava/util/List;IILjava/util/List;)Ljava/util/List;", "Q", "(Ljava/util/List;ILjava/util/List;)V", "b0", "(Ljava/util/List;)Ljava/util/List;", "", "startDate", "endDate", "periodList", "isPredict", "g", "(JJLjava/util/List;ZLjava/util/List;ZZLjava/util/List;)Lcom/oplus/aiunit/vision/xh4;", "firstPeriod", "anotherCyclePeriod", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/rbe;Lcom/oplus/aiunit/vision/rbe;Ljava/util/List;Ljava/util/List;)Lcom/oplus/aiunit/vision/xh4;", "Lcom/heytap/databaseengine/model/menstrualcycle/Ovulation;", "ovulationDbList", "Z", "z", "(Ljava/util/List;Ljava/time/LocalDate;Ljava/time/LocalDate;)Lcom/oplus/aiunit/vision/rbe;", "Lcom/heytap/health/menstrual/data/DateType;", "v", "(Lcom/oplus/aiunit/vision/xh4;Ljava/time/LocalDate;)Ljava/util/List;", "u", "(Ljava/util/List;Ljava/time/LocalDate;)Lcom/oplus/aiunit/vision/xh4;", "r", "(Lcom/oplus/aiunit/vision/xh4;Ljava/time/LocalDate;)Lcom/oplus/aiunit/vision/rbe;", "predictEndDate", "B", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)I", "c0", CityBean.POS, "fakeEndDate", "q", "(ILjava/time/LocalDate;)Lcom/oplus/aiunit/vision/xh4;", "x", "(Ljava/time/LocalDate;Ljava/util/List;)I", "y", CmcdData.STREAMING_FORMAT_SS, "(Ljava/time/LocalDate;Ljava/util/List;)Ljava/util/List;", "curDate", "w", "(Ljava/util/List;Ljava/time/LocalDate;)I", UserInfo.SEX_FEMALE, "(Ljava/util/List;)Z", "a0", "C", "L", "(Lcom/oplus/aiunit/vision/xh4;)Z", "D", "n", "Lcom/heytap/health/menstrual_period/datahandler/PeriodDataHandler;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lcom/heytap/health/menstrual_period/datahandler/PeriodDataHandler;", "periodDataHandler", "Lcom/heytap/health/menstrual_period/viewmodel/CycleRepository;", "b", "t", "()Lcom/heytap/health/menstrual_period/viewmodel/CycleRepository;", "cycleRepository", "c", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCycleDataHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CycleDataHandler.kt\ncom/heytap/health/menstrual_period/datahandler/CycleDataHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1082:1\n1011#2,2:1083\n774#2:1085\n865#2,2:1086\n1011#2,2:1089\n1869#2:1091\n1761#2,3:1092\n1870#2:1095\n1869#2,2:1096\n1011#2,2:1098\n1869#2,2:1100\n1011#2,2:1102\n774#2:1104\n865#2,2:1105\n1056#2:1107\n1869#2,2:1108\n774#2:1110\n865#2,2:1111\n1999#2,14:1113\n1869#2,2:1127\n1563#2:1129\n1634#2,3:1130\n774#2:1133\n865#2,2:1134\n295#2,2:1136\n295#2,2:1138\n295#2,2:1140\n295#2,2:1142\n774#2:1144\n865#2,2:1145\n774#2:1147\n865#2,2:1148\n1869#2,2:1150\n774#2:1152\n865#2,2:1153\n1869#2,2:1155\n774#2:1157\n865#2,2:1158\n774#2:1160\n865#2,2:1161\n774#2:1163\n865#2,2:1164\n774#2:1166\n865#2:1167\n774#2:1168\n865#2,2:1169\n866#2:1171\n1563#2:1172\n1634#2,3:1173\n2746#2,3:1176\n1563#2:1179\n1634#2,3:1180\n774#2:1183\n865#2,2:1184\n1563#2:1186\n1634#2,3:1187\n774#2:1190\n865#2,2:1191\n774#2:1193\n865#2,2:1194\n1761#2,3:1196\n1761#2,3:1199\n1#3:1088\n*S KotlinDebug\n*F\n+ 1 CycleDataHandler.kt\ncom/heytap/health/menstrual_period/datahandler/CycleDataHandler\n*L\n143#1:1083,2\n217#1:1085\n217#1:1086,2\n244#1:1089,2\n320#1:1091\n321#1:1092,3\n320#1:1095\n333#1:1096,2\n364#1:1098,2\n369#1:1100,2\n440#1:1102,2\n645#1:1104\n645#1:1105,2\n652#1:1107\n654#1:1108,2\n660#1:1110\n660#1:1111,2\n679#1:1113,14\n716#1:1127,2\n736#1:1129\n736#1:1130,3\n736#1:1133\n736#1:1134,2\n739#1:1136,2\n762#1:1138,2\n766#1:1140,2\n827#1:1142,2\n835#1:1144\n835#1:1145,2\n849#1:1147\n849#1:1148,2\n849#1:1150,2\n858#1:1152\n858#1:1153,2\n858#1:1155,2\n931#1:1157\n931#1:1158,2\n976#1:1160\n976#1:1161,2\n988#1:1163\n988#1:1164,2\n1010#1:1166\n1010#1:1167\n1011#1:1168\n1011#1:1169,2\n1010#1:1171\n1028#1:1172\n1028#1:1173,3\n1029#1:1176,3\n1041#1:1179\n1041#1:1180,3\n1043#1:1183\n1043#1:1184,2\n1052#1:1186\n1052#1:1187,3\n1054#1:1190\n1054#1:1191,2\n1064#1:1193\n1064#1:1194,2\n1068#1:1196,3\n1075#1:1199,3\n*E\n"})
/* loaded from: classes10.dex */
public final class CycleDataHandler {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;
    public static final LocalDate e = LocalDate.of(2019, 1, 1);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy periodDataHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jj4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleDataHandler.U();
        }
    });

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.kj4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleDataHandler.o();
        }
    });

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\tR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0016\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000eR\u0014\u0010\u0017\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000eR\u0014\u0010\u0019\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000eR\u0014\u0010\u001a\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000eR\u0014\u0010\u001b\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u000eR\u0014\u0010\u001c\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u000eR\u0014\u0010\u001d\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u000eR\u0014\u0010\u001e\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u000eR\u0014\u0010\u001f\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u000eR\u0014\u0010 \u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u000eR\u0014\u0010!\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u000eR\u0014\u0010\"\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u000eR\u0014\u0010$\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler$a;", "", "<init>", "()V", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "EARLIEST_DAY", "Ljava/time/LocalDate;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/time/LocalDate;", "b", "MAX_DAY", "", "OVULATION_COUNT", "I", "OVULATION_BEFORE", "OVULATION_AFTER_ALGOR", "OVULATION_AFTER_NO_ALGOR", "OVULATION_AFTER", "CALENDAR_METHOD", "CYCLE_MERGE_MIN_DAYS", "UNPERIOD_MIN_DAYS", "DEFAULT_CYCLE_DAYS", "DEFAULT_PERIOD_DAYS", "DEFAULT_AUTO_END_DAYS", "PREDICT_CYCLES", "PERIOD_MIN_DAYS", "PERIOD_MAX_DAYS", "PERIOD_AUTO_END", "CYCLE_MIN_DAYS", "CYCLE_MAX_DAYS", "END_MIN_DAYS", "END_MAX_DAYS", "PREDICTED_DATA_INTERVAL", "MIN_STAT_CYCLE_SIZE", "", "TAG", "Ljava/lang/String;", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.menstrual_period.datahandler.CycleDataHandler$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LocalDate a() {
            return CycleDataHandler.e;
        }

        @NotNull
        public final LocalDate b() {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            LocalDate localDatePlusMonths = y45.w(localDateNow).plusMonths(6L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
            return y45.j(localDatePlusMonths);
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CycleDataHandler.kt\ncom/heytap/health/menstrual_period/datahandler/CycleDataHandler\n*L\n1#1,328:1\n364#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((Cycle) t).getStartDate()), Long.valueOf(((Cycle) t2).getStartDate()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CycleDataHandler.kt\ncom/heytap/health/menstrual_period/datahandler/CycleDataHandler\n*L\n1#1,328:1\n244#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((MenstrualCyclePredictiveItemBean) t).getCycleStartDate()), Long.valueOf(((MenstrualCyclePredictiveItemBean) t2).getCycleStartDate()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CycleDataHandler.kt\ncom/heytap/health/menstrual_period/datahandler/CycleDataHandler\n*L\n1#1,328:1\n440#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        public final /* synthetic */ long i;

        public d(long j) {
            this.i = j;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(this.i), Long.valueOf(this.i));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CycleDataHandler.kt\ncom/heytap/health/menstrual_period/datahandler/CycleDataHandler\n*L\n1#1,328:1\n652#2:329\n*E\n"})
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((zzd) t).getStartDate()), Long.valueOf(((zzd) t2).getStartDate()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CycleDataHandler.kt\ncom/heytap/health/menstrual_period/datahandler/CycleDataHandler\n*L\n1#1,328:1\n143#2:329\n*E\n"})
    public static final class f<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((MenstrualCyclePredictiveItemBean) t).getCycleStartDate()), Long.valueOf(((MenstrualCyclePredictiveItemBean) t2).getCycleStartDate()));
        }
    }

    public static final PeriodDataHandler U() {
        return new PeriodDataHandler();
    }

    public static /* synthetic */ List Y(CycleDataHandler cycleDataHandler, List list, List list2, int i, int i2, List list3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        List list4 = list2;
        if ((i3 & 4) != 0) {
            i = 28;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = 5;
        }
        int i5 = i2;
        if ((i3 & 16) != 0) {
            list3 = null;
        }
        return cycleDataHandler.X(list, list4, i4, i5, list3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cycle i(CycleDataHandler cycleDataHandler, long j, long j2, List list, boolean z, List list2, boolean z2, boolean z3, List list3, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        if ((i & 32) != 0) {
            z2 = false;
        }
        if ((i & 64) != 0) {
            z3 = false;
        }
        if ((i & 128) != 0) {
            list3 = null;
        }
        return cycleDataHandler.g(j, j2, list, z, list2, z2, z3, list3);
    }

    public static /* synthetic */ void m(CycleDataHandler cycleDataHandler, Cycle cycle, List list, boolean z, boolean z2, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        List list3 = list;
        boolean z3 = (i & 4) != 0 ? false : z;
        boolean z4 = (i & 8) != 0 ? false : z2;
        if ((i & 16) != 0) {
            list2 = null;
        }
        cycleDataHandler.l(cycle, list3, z3, z4, list2);
    }

    public static final CycleRepository o() {
        return new CycleRepository();
    }

    public final PeriodDataHandler A() {
        return (PeriodDataHandler) this.periodDataHandler.getValue();
    }

    public final int B(@NotNull LocalDate startDate, @NotNull LocalDate predictEndDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(predictEndDate, "predictEndDate");
        LocalDate localDateMinusDays = predictEndDate.minusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        return (y45.f(startDate, localDateMinusDays) / RangesKt.coerceAtLeast(fl4.INSTANCE.r(), 1)) + 1;
    }

    @NotNull
    public final List<Cycle> C(@Nullable List<Cycle> cycleList) {
        List<Cycle> listA0 = a0(cycleList);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA0) {
            if (n((Cycle) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean D(@NotNull Cycle cycle) {
        Intrinsics.checkNotNullParameter(cycle, "cycle");
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        if (!y45.m(y45.y(localDateNow), y45.y(y45.A(cycle.getStartDate(), null, 1, null)), y45.y(y45.A(cycle.getEndDate(), null, 1, null)))) {
            return false;
        }
        List<Period> listE = cycle.e();
        if ((listE instanceof Collection) && listE.isEmpty()) {
            return false;
        }
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            if (((Period) it.next()).getCloseStatus() != PeriodCloseStatus.PREDICT) {
                return true;
            }
        }
        return false;
    }

    public final boolean E(LocalDate date) {
        return date.isAfter(LocalDate.now(y45.O()));
    }

    public final boolean F(@Nullable List<Cycle> cycleList) {
        List<Cycle> list = cycleList;
        if (list != null && !list.isEmpty()) {
            List<Cycle> list2 = cycleList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((Cycle) it.next()).e());
            }
            List listFlatten = CollectionsKt.flatten(arrayList);
            if ((listFlatten instanceof Collection) && listFlatten.isEmpty()) {
                return true;
            }
            Iterator it2 = listFlatten.iterator();
            while (it2.hasNext()) {
                if (((Period) it2.next()).getCloseStatus() != PeriodCloseStatus.PREDICT) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean G(LocalDate date, Cycle cycle) {
        zzd ovulation = cycle.getOvulation();
        if (ovulation != null) {
            return y45.m(y45.E(date, null, 1, null), ovulation.getStartDate(), ovulation.getEndDate());
        }
        return false;
    }

    public final boolean H(LocalDate date, Cycle cycle) {
        Long ovulationDay;
        zzd ovulation = cycle.getOvulation();
        if (ovulation == null || (ovulationDay = ovulation.getOvulationDay()) == null) {
            return false;
        }
        return Intrinsics.areEqual(date, y45.A(ovulationDay.longValue(), null, 1, null));
    }

    public final boolean I(LocalDate date) {
        return date.isBefore(LocalDate.now(y45.O()));
    }

    public final boolean J(LocalDate date, Cycle cycle) {
        List<Period> listE = cycle.e();
        ArrayList<Period> arrayList = new ArrayList();
        for (Object obj : listE) {
            if (((Period) obj).getCloseStatus() != PeriodCloseStatus.PREDICT) {
                arrayList.add(obj);
            }
        }
        for (Period period : arrayList) {
            if (y45.m(y45.E(date, null, 1, null), period.getStartDate(), period.getEndDate())) {
                return true;
            }
        }
        return false;
    }

    public final boolean K(LocalDate date, Cycle cycle) {
        List<Period> listE = cycle.e();
        ArrayList<Period> arrayList = new ArrayList();
        for (Object obj : listE) {
            if (((Period) obj).getCloseStatus() == PeriodCloseStatus.PREDICT) {
                arrayList.add(obj);
            }
        }
        for (Period period : arrayList) {
            if (y45.m(y45.E(date, null, 1, null), period.getStartDate(), period.getEndDate())) {
                return true;
            }
        }
        return false;
    }

    public final boolean L(@NotNull Cycle cycle) {
        Intrinsics.checkNotNullParameter(cycle, "cycle");
        if (cycle.e().isEmpty()) {
            return false;
        }
        List<Period> listE = cycle.e();
        if ((listE instanceof Collection) && listE.isEmpty()) {
            return false;
        }
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            if (((Period) it.next()).getCloseStatus() != PeriodCloseStatus.PREDICT) {
                return true;
            }
        }
        return false;
    }

    public final boolean M() {
        String currActiveMac = lo4.managerApi.getCurrActiveMac();
        if (currActiveMac.length() == 0) {
            f2b.o("CycleDataHandler", "currConnectMac is null");
            return true;
        }
        boolean zF3 = ttb.a(currActiveMac).f3();
        f2b.o("CycleDataHandler", "isSupportMenstrualAlgor=" + zF3);
        return zF3;
    }

    public final boolean N(LocalDate date) {
        return Intrinsics.areEqual(date, LocalDate.now(y45.O()));
    }

    public final zzd O(Cycle cycle, List<zzd> allOvulationData, boolean isSkipCheckOvulation, List<zzd> pendingOvulationDeletions) {
        int iF;
        Object next = null;
        if (allOvulationData.isEmpty()) {
            return null;
        }
        LocalDate localDateA = y45.A(cycle.getEndDate(), null, 1, null);
        ArrayList<zzd> arrayList = new ArrayList();
        for (Object obj : allOvulationData) {
            zzd zzdVar = (zzd) obj;
            if (zzdVar.getStartDate() >= cycle.getStartDate() && zzdVar.getEndDate() <= cycle.getEndDate()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new e());
        ArrayList arrayList2 = new ArrayList();
        for (zzd zzdVar2 : arrayList) {
            if (zzdVar2.getIsDbDate()) {
                arrayList2.add(zzdVar2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listSortedWith) {
            Long ovulationDay = ((zzd) obj2).getOvulationDay();
            if (ovulationDay != null) {
                LocalDate localDateA2 = y45.A(ovulationDay.longValue(), null, 1, null);
                if (isSkipCheckOvulation || (8 <= (iF = y45.f(localDateA2, localDateA)) && iF < 17)) {
                    arrayList3.add(obj2);
                }
            }
        }
        if (arrayList3.isEmpty()) {
            if (!arrayList2.isEmpty()) {
                j(arrayList2, pendingOvulationDeletions);
            }
            return null;
        }
        Iterator it = arrayList3.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Long predictedTime = ((zzd) next).getPredictedTime();
                long jLongValue = predictedTime != null ? predictedTime.longValue() : Long.MIN_VALUE;
                do {
                    Object next2 = it.next();
                    Long predictedTime2 = ((zzd) next2).getPredictedTime();
                    long jLongValue2 = predictedTime2 != null ? predictedTime2.longValue() : Long.MIN_VALUE;
                    if (jLongValue < jLongValue2) {
                        next = next2;
                        jLongValue = jLongValue2;
                    }
                } while (it.hasNext());
            }
        }
        zzd zzdVar3 = (zzd) next;
        TypeIntrinsics.asMutableCollection(arrayList2).remove(zzdVar3);
        if (!arrayList2.isEmpty()) {
            j(arrayList2, pendingOvulationDeletions);
        }
        return zzdVar3;
    }

    public final void P(Cycle toMergeCycle, Cycle beMergedCycle, int defaultCycleDays, boolean isLastCycle, List<zzd> pendingOvulationDeletions) {
        ArrayList arrayList = new ArrayList();
        if (toMergeCycle.getOvulation() != null) {
            zzd ovulation = toMergeCycle.getOvulation();
            Intrinsics.checkNotNull(ovulation);
            arrayList.add(ovulation);
        }
        if (beMergedCycle.getOvulation() != null) {
            zzd ovulation2 = beMergedCycle.getOvulation();
            Intrinsics.checkNotNull(ovulation2);
            arrayList.add(ovulation2);
        }
        k(toMergeCycle, beMergedCycle, defaultCycleDays, isLastCycle);
        R(toMergeCycle, beMergedCycle);
        m(this, toMergeCycle, arrayList, false, false, pendingOvulationDeletions, 12, null);
    }

    public final void Q(@NotNull List<Cycle> cycleList, int defaultCycleDays, @Nullable List<zzd> pendingOvulationDeletions) {
        Intrinsics.checkNotNullParameter(cycleList, "cycleList");
        ListIterator<Cycle> listIterator = cycleList.listIterator();
        while (listIterator.hasNext()) {
            Cycle next = listIterator.next();
            while (true) {
                if (listIterator.hasNext()) {
                    Cycle next2 = listIterator.next();
                    if (!S(next, next2)) {
                        listIterator.previous();
                        break;
                    } else {
                        P(next, next2, defaultCycleDays, Intrinsics.areEqual(next2, CollectionsKt.last((List) cycleList)), pendingOvulationDeletions);
                        listIterator.remove();
                    }
                }
            }
        }
    }

    public final void R(Cycle toMergeCycle, Cycle beMergedCycle) {
        toMergeCycle.e().addAll(toMergeCycle.getStartDate() > beMergedCycle.getStartDate() ? 0 : toMergeCycle.e().size(), beMergedCycle.e());
    }

    public final boolean S(Cycle firstCycle, Cycle secondCycle) {
        return y45.e(firstCycle.getStartDate(), firstCycle.getEndDate()) < 10 || y45.e(((Period) CollectionsKt.last((List) firstCycle.e())).getEndDate(), secondCycle.getStartDate()) - 1 <= 2;
    }

    public final MenstrualCyclePredictiveBean T() {
        if (!M()) {
            return null;
        }
        String strZ = r0c.z();
        f2b.o("CycleDataHandler", "predictiveDataStr = " + strZ);
        if (strZ != null && !StringsKt.isBlank(strZ)) {
            try {
                MenstrualCyclePredictiveBean menstrualCyclePredictiveBean = (MenstrualCyclePredictiveBean) GsonUtil.a(strZ, MenstrualCyclePredictiveBean.class);
                List<MenstrualCyclePredictiveItemBean> cycleList = menstrualCyclePredictiveBean != null ? menstrualCyclePredictiveBean.getCycleList() : null;
                if (cycleList != null) {
                    if (!cycleList.isEmpty()) {
                        return menstrualCyclePredictiveBean;
                    }
                }
                return null;
            } catch (Exception e2) {
                f2b.o("CycleDataHandler", "parseMenstrualCyclePredictiveData error: " + e2.getMessage());
            }
        }
        return null;
    }

    public final void V(List<Period> allPeriodData, int defaultPeriodDays) {
        A().i(allPeriodData, defaultPeriodDays);
    }

    public final boolean W() {
        if (!r0c.t()) {
            return false;
        }
        f2b.o("CycleDataHandler", "shouldSkipLastCycleOvulation latestCycleNoOvulation=true");
        return M();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<Cycle> X(@NotNull List<Period> allPeriodData, @NotNull List<zzd> allOvulationData, int defaultCycleDays, int defaultPeriodDays, @Nullable List<zzd> pendingOvulationDeletions) {
        ArrayList arrayList;
        int i;
        Cycle cycleH;
        long startDate;
        MenstrualCyclePredictiveBean menstrualCyclePredictiveBeanT;
        int i2 = defaultCycleDays;
        Intrinsics.checkNotNullParameter(allPeriodData, "allPeriodData");
        Intrinsics.checkNotNullParameter(allOvulationData, "allOvulationData");
        V(allPeriodData, defaultPeriodDays);
        if (allPeriodData.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        while (i3 < allPeriodData.size()) {
            if (i3 == allPeriodData.size() - 1) {
                Period period = allPeriodData.get(i3);
                if (period.getCloseStatus() != PeriodCloseStatus.PREDICT || i3 <= 0) {
                    startDate = allPeriodData.get(i3).getStartDate();
                    long jA = y45.a(startDate, i2);
                    menstrualCyclePredictiveBeanT = T();
                    if (menstrualCyclePredictiveBeanT != null) {
                        List<MenstrualCyclePredictiveItemBean> cycleList = menstrualCyclePredictiveBeanT.getCycleList();
                        if (cycleList.size() > 1) {
                            CollectionsKt.sortWith(cycleList, new f());
                        }
                        LocalDate localDateMinusDays = y45.A(((MenstrualCyclePredictiveItemBean) CollectionsKt.first((List) menstrualCyclePredictiveBeanT.getCycleList())).getCycleStartDate(), null, 1, null).minusDays(1L);
                        Intrinsics.checkNotNull(localDateMinusDays);
                        int iE = y45.e(jA, y45.E(localDateMinusDays, null, 1, null));
                        if (!y45.A(jA, null, 1, null).isAfter(localDateMinusDays) && iE < 15) {
                            jA = y45.E(localDateMinusDays, null, 1, null);
                        }
                        if (y45.A(startDate, null, 1, null).isBefore(localDateMinusDays) && y45.A(jA, null, 1, null).isAfter(localDateMinusDays)) {
                            jA = y45.E(localDateMinusDays, null, 1, null);
                        }
                    }
                    boolean zW = W();
                    f2b.o("CycleDataHandler", "lastPeriodStartDate =" + startDate + "; lastPeriodEndDate = " + jA + "; skipCreateOvulation = " + zW);
                    arrayList = arrayList2;
                    i = i3;
                    cycleH = i(this, startDate, jA, CollectionsKt.mutableListOf(allPeriodData.get(i3)), false, allOvulationData, true, zW, pendingOvulationDeletions, 8, null);
                } else {
                    int i4 = i3 - 1;
                    if (Intrinsics.areEqual(y45.A(allPeriodData.get(i4).getEndDate(), null, 1, null).plusDays(1L), y45.A(period.getStartDate(), null, 1, null))) {
                        startDate = allPeriodData.get(i4).getStartDate();
                    }
                    long jA2 = y45.a(startDate, i2);
                    menstrualCyclePredictiveBeanT = T();
                    if (menstrualCyclePredictiveBeanT != null) {
                    }
                    boolean zW2 = W();
                    f2b.o("CycleDataHandler", "lastPeriodStartDate =" + startDate + "; lastPeriodEndDate = " + jA2 + "; skipCreateOvulation = " + zW2);
                    arrayList = arrayList2;
                    i = i3;
                    cycleH = i(this, startDate, jA2, CollectionsKt.mutableListOf(allPeriodData.get(i3)), false, allOvulationData, true, zW2, pendingOvulationDeletions, 8, null);
                }
            } else {
                arrayList = arrayList2;
                i = i3;
                cycleH = h(allPeriodData.get(i), allPeriodData.get(i + 1), allOvulationData, pendingOvulationDeletions);
            }
            arrayList.add(cycleH);
            i3 = i + 1;
            i2 = defaultCycleDays;
            arrayList2 = arrayList;
        }
        ArrayList arrayList3 = arrayList2;
        Q(arrayList3, i2, pendingOvulationDeletions);
        if (!arrayList3.isEmpty()) {
            e(arrayList3, allOvulationData, i2, defaultPeriodDays);
        }
        return arrayList3;
    }

    @NotNull
    public final List<zzd> Z(@NotNull List<Ovulation> ovulationDbList) {
        Intrinsics.checkNotNullParameter(ovulationDbList, "ovulationDbList");
        ArrayList arrayList = new ArrayList();
        for (Ovulation ovulation : ovulationDbList) {
            arrayList.add(new zzd(h55.a(ovulation.getOvulaBeginDate()), h55.a(ovulation.getOvulaEndDate()), Long.valueOf(h55.a(ovulation.getOvulaDate())), Long.valueOf(ovulation.getOvulaDateAlgorTime()), ovulation.getOvulationPreType(), true, ovulation.getDataClient()));
        }
        return arrayList;
    }

    @NotNull
    public final List<Cycle> a0(@Nullable List<Cycle> cycleList) {
        List<Cycle> list = cycleList;
        if (list == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List<Cycle> list2 = cycleList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Cycle.b((Cycle) it.next(), 0L, 0L, null, null, false, 31, null));
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            Cycle cycle = (Cycle) obj;
            if (L(cycle) && (n(cycle) || D(cycle))) {
                arrayList3.add(obj);
            }
        }
        arrayList2.addAll(arrayList3);
        if (arrayList2.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List<Period> listE = ((Cycle) CollectionsKt.last((List) arrayList2)).e();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listE, 10));
        Iterator<T> it2 = listE.iterator();
        while (it2.hasNext()) {
            arrayList4.add(Period.b((Period) it2.next(), 0L, 0L, 0L, null, null, 31, null));
        }
        Cycle cycle2 = (Cycle) CollectionsKt.last((List) arrayList2);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : arrayList4) {
            if (((Period) obj2).getCloseStatus() != PeriodCloseStatus.PREDICT) {
                arrayList5.add(obj2);
            }
        }
        cycle2.j(CollectionsKt.toMutableList((Collection) arrayList5));
        Cycle cycle3 = (Cycle) CollectionsKt.last((List) arrayList2);
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        cycle3.h(y45.E(localDateNow, null, 1, null));
        return arrayList2;
    }

    @NotNull
    public final List<Cycle> b0(@NotNull List<Cycle> cycleList) {
        Intrinsics.checkNotNullParameter(cycleList, "cycleList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : cycleList) {
            if (!((Cycle) obj).getIsPredict()) {
                arrayList.add(obj);
            }
        }
        Cycle cycle = (Cycle) CollectionsKt.lastOrNull((List) arrayList);
        if (cycle != null) {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            cycle.h(y45.E(localDateNow, null, 1, null));
        }
        return arrayList;
    }

    @NotNull
    public final List<Cycle> c0(@NotNull List<Cycle> cycleList) {
        Intrinsics.checkNotNullParameter(cycleList, "cycleList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : cycleList) {
            if (!((Cycle) obj).getIsPredict()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0399  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(List<Cycle> cycleList, List<zzd> ovulationListData, int defaultCycleDays, int defaultPeriodDays) {
        String str;
        MenstrualCyclePredictiveBean menstrualCyclePredictiveBean;
        LocalDate localDate;
        String str2;
        ZoneId zoneId;
        int i;
        String str3;
        String str4;
        int i2;
        LocalDate localDateMinusDays;
        String str5 = "CycleDataHandler";
        if (cycleList.isEmpty() || ((Cycle) CollectionsKt.last((List) cycleList)).e().isEmpty()) {
            f2b.o("CycleDataHandler", "addPredictCycles skip, cycleList or period is empty");
            return;
        }
        long endDate = ((Cycle) CollectionsKt.last((List) cycleList)).getEndDate();
        long endDate2 = ((Period) CollectionsKt.last((List) ((Cycle) CollectionsKt.last((List) cycleList)).e())).getEndDate();
        y45.A(endDate, null, 1, null).plusDays(1L);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(ovulationListData);
        MenstrualCyclePredictiveBean menstrualCyclePredictiveBeanT = T();
        if (menstrualCyclePredictiveBeanT != null) {
            if (!menstrualCyclePredictiveBeanT.getCycleList().isEmpty()) {
                List<MenstrualCyclePredictiveItemBean> cycleList2 = menstrualCyclePredictiveBeanT.getCycleList();
                if (cycleList2.size() > 1) {
                    CollectionsKt.sortWith(cycleList2, new c());
                }
                LocalDate localDateMinusDays2 = y45.A(((MenstrualCyclePredictiveItemBean) CollectionsKt.first((List) menstrualCyclePredictiveBeanT.getCycleList())).getCycleStartDate(), null, 1, null).minusDays(1L);
                f2b.o("CycleDataHandler", " predictiveDataStartDate = " + localDateMinusDays2 + ", modifiedTime = " + menstrualCyclePredictiveBeanT.getModifiedTime());
                LocalDate localDateA = y45.A(((Cycle) CollectionsKt.last((List) cycleList)).getStartDate(), null, 1, null);
                if (localDateMinusDays2.isAfter(y45.A(((Cycle) CollectionsKt.last((List) cycleList)).getEndDate(), null, 1, null))) {
                    Intrinsics.checkNotNull(localDateMinusDays2);
                    int iF = y45.f(localDateA, localDateMinusDays2);
                    int i3 = defaultCycleDays + 15;
                    f2b.o("CycleDataHandler", " bridgeDaysFromLastCycleStart = " + iF + " ; mergeThreshold = " + i3 + " ; CycleDays = " + defaultCycleDays);
                    if (iF < i3) {
                        Cycle cycle = (Cycle) CollectionsKt.lastOrNull((List) cycleList);
                        if (cycle != null) {
                            cycle.h(y45.E(localDateMinusDays2, null, 1, null));
                            arrayList = arrayList;
                            str2 = "predictive data is isBefore lastCycleEndDate";
                            localDate = localDateMinusDays2;
                            m(this, cycle, arrayList, false, W(), null, 20, null);
                            Unit unit = Unit.INSTANCE;
                            str = "CycleDataHandler";
                            menstrualCyclePredictiveBean = menstrualCyclePredictiveBeanT;
                        } else {
                            localDate = localDateMinusDays2;
                            str = "CycleDataHandler";
                            menstrualCyclePredictiveBean = menstrualCyclePredictiveBeanT;
                            str2 = "predictive data is isBefore lastCycleEndDate";
                            arrayList = arrayList;
                        }
                        i = 1;
                        zoneId = null;
                        if (y45.A(endDate2, zoneId, i, zoneId).isBefore(localDate)) {
                            f2b.o(str, str2);
                        } else {
                            for (MenstrualCyclePredictiveItemBean menstrualCyclePredictiveItemBean : menstrualCyclePredictiveBean.getCycleList()) {
                                long cycleStartDate = menstrualCyclePredictiveItemBean.getCycleStartDate();
                                long cycleEndDate = menstrualCyclePredictiveItemBean.getCycleEndDate();
                                List listMutableListOf = CollectionsKt.mutableListOf(new Period(menstrualCyclePredictiveItemBean.getPeriodStartDate(), menstrualCyclePredictiveItemBean.getPeriodEndDate(), System.currentTimeMillis(), PeriodCloseStatus.PREDICT, null, 16, null));
                                long ovulationStartDate = menstrualCyclePredictiveItemBean.getOvulationStartDate();
                                long ovulationEndDate = menstrualCyclePredictiveItemBean.getOvulationEndDate();
                                Long lValueOf = Long.valueOf(menstrualCyclePredictiveItemBean.getOvulationDay());
                                cycleList.add(new Cycle(cycleStartDate, cycleEndDate, listMutableListOf, new zzd(ovulationStartDate, ovulationEndDate, lValueOf.longValue() > 0 ? lValueOf : null, Long.valueOf(menstrualCyclePredictiveBean.getModifiedTime()), 1, false, null, 96, null), true));
                            }
                        }
                    } else {
                        localDate = localDateMinusDays2;
                        ArrayList arrayList2 = arrayList;
                        ArrayList<Cycle> arrayList3 = new ArrayList();
                        Cycle cycle2 = (Cycle) CollectionsKt.last((List) cycleList);
                        Iterator<T> it = cycle2.e().iterator();
                        if (!it.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        Cycle cycle3 = cycle2;
                        menstrualCyclePredictiveBean = menstrualCyclePredictiveBeanT;
                        int i4 = 1;
                        LocalDate localDateA2 = y45.A(((Period) it.next()).getEndDate(), null, 1, null);
                        while (it.hasNext()) {
                            ArrayList arrayList4 = arrayList2;
                            LocalDate localDateA3 = y45.A(((Period) it.next()).getEndDate(), null, 1, null);
                            if (localDateA2.compareTo(localDateA3) < 0) {
                                localDateA2 = localDateA3;
                            }
                            arrayList2 = arrayList4;
                        }
                        ArrayList arrayList5 = arrayList2;
                        LocalDate localDate2 = (LocalDate) RangesKt.coerceAtLeast(localDateA2, localDateA);
                        LocalDate localDate3 = localDate;
                        while (true) {
                            LocalDate localDateMinusDays3 = localDate3.minusDays(defaultCycleDays - 1);
                            str3 = str5;
                            LocalDate localDateMinusDays4 = localDateMinusDays3.minusDays(1L);
                            if (localDateMinusDays3.isBefore(localDateA) || localDateMinusDays4.isBefore(localDate2)) {
                                break;
                            }
                            Intrinsics.checkNotNull(localDateMinusDays3);
                            long jE = y45.E(localDateMinusDays3, null, i4, null);
                            Intrinsics.checkNotNull(localDate3);
                            long jE2 = y45.E(localDate3, null, i4, null);
                            long jE3 = y45.E(localDateMinusDays3, null, i4, null);
                            LocalDate localDateB = y45.b(localDateMinusDays3, defaultPeriodDays);
                            Intrinsics.checkNotNullExpressionValue(localDateB, "countEndDays(...)");
                            arrayList3.add(i(this, jE, jE2, CollectionsKt.mutableListOf(new Period(jE3, y45.E(localDateB, null, i4, null), System.currentTimeMillis(), PeriodCloseStatus.PREDICT, null, 16, null)), true, arrayList5, false, false, null, 224, null));
                            cycle3 = cycle3;
                            localDate2 = localDate2;
                            str5 = str3;
                            localDate3 = localDateMinusDays4;
                            i4 = 1;
                        }
                        LocalDate localDate4 = localDate2;
                        Cycle cycle4 = cycle3;
                        arrayList = arrayList5;
                        Cycle cycle5 = (Cycle) CollectionsKt.lastOrNull((List) arrayList3);
                        if (cycle5 != null) {
                            i2 = 1;
                            str4 = "predictive data is isBefore lastCycleEndDate";
                            localDateMinusDays = y45.A(cycle5.getStartDate(), null, 1, null).minusDays(1L);
                            if (localDateMinusDays == null) {
                            }
                            if (!localDateMinusDays.isBefore(localDate4) || Intrinsics.areEqual(localDateMinusDays, y45.A(cycle4.getEndDate(), null, i2, null))) {
                                str = str3;
                            } else {
                                str = str3;
                                f2b.o(str, " shrink lastLocalCycle endDate from " + y45.A(cycle4.getEndDate(), null, i2, null) + " to " + localDateMinusDays + " to keep predict cycle complete");
                                Intrinsics.checkNotNull(localDateMinusDays);
                                cycle4.h(y45.E(localDateMinusDays, null, 1, null));
                                m(this, cycle4, arrayList, false, W(), null, 20, null);
                            }
                            for (Cycle cycle6 : arrayList3) {
                                List<Cycle> list = cycleList;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    for (Cycle cycle7 : list) {
                                        if (cycle7.getStartDate() > cycle6.getStartDate() || cycle7.getEndDate() < cycle6.getEndDate()) {
                                        }
                                    }
                                }
                                cycleList.add(cycle6);
                            }
                            Unit unit2 = Unit.INSTANCE;
                            str2 = str4;
                        } else {
                            str4 = "predictive data is isBefore lastCycleEndDate";
                            i2 = 1;
                        }
                        localDateMinusDays = localDate;
                        if (localDateMinusDays.isBefore(localDate4)) {
                            str = str3;
                            while (r4.hasNext()) {
                            }
                            Unit unit22 = Unit.INSTANCE;
                            str2 = str4;
                        }
                    }
                } else {
                    str = "CycleDataHandler";
                    menstrualCyclePredictiveBean = menstrualCyclePredictiveBeanT;
                    localDate = localDateMinusDays2;
                    str2 = "predictive data is isBefore lastCycleEndDate";
                    arrayList = arrayList;
                    f2b.o(str, str2);
                    Unit unit3 = Unit.INSTANCE;
                }
                zoneId = null;
                i = 1;
                if (y45.A(endDate2, zoneId, i, zoneId).isBefore(localDate)) {
                }
            }
            Unit unit4 = Unit.INSTANCE;
        }
        if (cycleList.size() > 1) {
            CollectionsKt.sortWith(cycleList, new b());
        }
        long endDate3 = ((Cycle) CollectionsKt.last((List) cycleList)).getEndDate();
        LocalDate element = y45.A(endDate3, null, 1, null).plusDays(1L);
        CycleDataHandler cycleDataHandler = this;
        Iterator<Integer> it2 = RangesKt.until(0, cycleDataHandler.B(y45.A(endDate3, null, 1, null), INSTANCE.b())).iterator();
        while (it2.hasNext()) {
            ((IntIterator) it2).nextInt();
            Intrinsics.checkNotNullExpressionValue(element, "element");
            ArrayList arrayList6 = arrayList;
            long jE4 = y45.E(element, null, 1, null);
            LocalDate localDateB2 = y45.b(element, defaultCycleDays);
            Intrinsics.checkNotNullExpressionValue(localDateB2, "countEndDays(...)");
            long jE5 = y45.E(localDateB2, null, 1, null);
            long jE6 = y45.E(element, null, 1, null);
            LocalDate localDateB3 = y45.b(element, defaultPeriodDays);
            Intrinsics.checkNotNullExpressionValue(localDateB3, "countEndDays(...)");
            arrayList = arrayList6;
            cycleList.add(i(cycleDataHandler, jE4, jE5, CollectionsKt.mutableListOf(new Period(jE6, y45.E(localDateB3, null, 1, null), System.currentTimeMillis(), PeriodCloseStatus.PREDICT, null, 16, null)), true, arrayList6, false, false, null, 224, null));
            element = element.plusDays(defaultCycleDays);
            cycleDataHandler = this;
        }
    }

    public final void f(Cycle cycle, LocalDate allPeriodEndDate, boolean overlapStartExclusive) {
        boolean zM = M();
        int i = zM ? 0 : 4;
        Long lValueOf = null;
        LocalDate localDateMinusDays = y45.A(cycle.getEndDate(), null, 1, null).minusDays(13L);
        LocalDate localDateMinusDays2 = localDateMinusDays.minusDays(5L);
        LocalDate localDatePlusDays = localDateMinusDays.plusDays(i);
        f2b.o("CycleDataHandler", "applyCalendarOvulation supportAlgor=" + zM + ", before=5, after=" + i);
        if (zM) {
            if (!localDatePlusDays.isAfter(allPeriodEndDate)) {
                cycle.i(null);
                return;
            }
            if (overlapStartExclusive) {
                if (localDateMinusDays2.isBefore(allPeriodEndDate)) {
                    localDateMinusDays2 = allPeriodEndDate.plusDays(1L);
                }
            } else if (!localDateMinusDays2.isAfter(allPeriodEndDate)) {
                localDateMinusDays2 = allPeriodEndDate.plusDays(1L);
            }
            Intrinsics.checkNotNull(localDateMinusDays2);
            long jE = y45.E(localDateMinusDays2, null, 1, null);
            Intrinsics.checkNotNull(localDatePlusDays);
            long jE2 = y45.E(localDatePlusDays, null, 1, null);
            Intrinsics.checkNotNull(localDateMinusDays);
            cycle.i(new zzd(jE, jE2, Long.valueOf(y45.E(localDateMinusDays, null, 1, null)), 0L, 1, false, null, 96, null));
            return;
        }
        if (localDatePlusDays.isBefore(allPeriodEndDate)) {
            cycle.i(null);
            return;
        }
        LocalDate localDatePlusDays2 = allPeriodEndDate.plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
        LocalDate localDate = (LocalDate) RangesKt.coerceAtLeast(localDateMinusDays2, localDatePlusDays2);
        Intrinsics.checkNotNull(localDate);
        long jE3 = y45.E(localDate, null, 1, null);
        Intrinsics.checkNotNull(localDatePlusDays);
        long jE4 = y45.E(localDatePlusDays, null, 1, null);
        if (!localDateMinusDays.isBefore(allPeriodEndDate)) {
            Intrinsics.checkNotNull(localDateMinusDays);
            lValueOf = Long.valueOf(y45.E(localDateMinusDays, null, 1, null));
        }
        cycle.i(new zzd(jE3, jE4, lValueOf, 0L, 1, false, null, 96, null));
    }

    @NotNull
    public final Cycle g(long startDate, long endDate, @NotNull List<Period> periodList, boolean isPredict, @NotNull List<zzd> allOvulationData, boolean isSkipCheckOvulation, boolean skipCreateOvulation, @Nullable List<zzd> pendingOvulationDeletions) {
        Intrinsics.checkNotNullParameter(periodList, "periodList");
        Intrinsics.checkNotNullParameter(allOvulationData, "allOvulationData");
        if (periodList.size() > 1) {
            CollectionsKt.sortWith(periodList, new d(startDate));
        }
        LocalDate localDateA = y45.A(((Period) CollectionsKt.last((List) periodList)).getEndDate(), null, 1, null);
        double dCeil = Math.ceil(y45.f(y45.A(startDate, null, 1, null), localDateA) / r12) * y45.e(startDate, endDate);
        if (dCeil > 90.0d) {
            dCeil = 90.0d;
        }
        LocalDate localDateB = y45.b(y45.A(startDate, null, 1, null), (int) dCeil);
        Intrinsics.checkNotNullExpressionValue(localDateB, "countEndDays(...)");
        Cycle cycle = new Cycle(startDate, y45.E(localDateB, null, 1, null), periodList, null, isPredict);
        l(cycle, allOvulationData, isSkipCheckOvulation, skipCreateOvulation, pendingOvulationDeletions);
        return cycle;
    }

    @NotNull
    public final Cycle h(@NotNull Period firstPeriod, @NotNull Period anotherCyclePeriod, @NotNull List<zzd> allOvulationData, @Nullable List<zzd> pendingOvulationDeletions) {
        Intrinsics.checkNotNullParameter(firstPeriod, "firstPeriod");
        Intrinsics.checkNotNullParameter(anotherCyclePeriod, "anotherCyclePeriod");
        Intrinsics.checkNotNullParameter(allOvulationData, "allOvulationData");
        long startDate = firstPeriod.getStartDate();
        LocalDate localDateMinusDays = y45.A(anotherCyclePeriod.getStartDate(), null, 1, null).minusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        return i(this, startDate, y45.E(localDateMinusDays, null, 1, null), CollectionsKt.mutableListOf(firstPeriod), false, allOvulationData, false, false, pendingOvulationDeletions, 104, null);
    }

    public final void j(List<zzd> deleteList, List<zzd> pendingOvulationDeletions) {
        if (pendingOvulationDeletions != null) {
            pendingOvulationDeletions.addAll(deleteList);
        } else {
            p(deleteList);
        }
    }

    public final void k(Cycle toMergeCycle, Cycle beMergedCycle, int defaultCycleDays, boolean isLastCycle) {
        LocalDate localDateA = y45.A(toMergeCycle.getStartDate(), null, 1, null);
        LocalDate localDateA2 = y45.A(toMergeCycle.getEndDate(), null, 1, null);
        LocalDate localDateA3 = y45.A(beMergedCycle.getStartDate(), null, 1, null);
        LocalDate localDateA4 = y45.A(beMergedCycle.getEndDate(), null, 1, null);
        toMergeCycle.k(y45.E(y45.q(localDateA, localDateA3), null, 1, null));
        toMergeCycle.h(y45.E(y45.p(localDateA2, localDateA4), null, 1, null));
        if (isLastCycle) {
            LocalDate localDatePlusDays = localDateA.plusDays(defaultCycleDays - 1);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            toMergeCycle.h(y45.E(localDatePlusDays, null, 1, null));
        }
    }

    public final void l(Cycle cycle, List<zzd> allOvulationData, boolean isSkipCheckOvulation, boolean skipCreateOvulation, List<zzd> pendingOvulationDeletions) {
        if (skipCreateOvulation) {
            cycle.i(null);
            return;
        }
        if (y45.e(cycle.getStartDate(), cycle.getEndDate()) < 14) {
            return;
        }
        LocalDate localDateA = y45.A(((Period) CollectionsKt.last((List) cycle.e())).getEndDate(), null, 1, null);
        if (!M()) {
            f2b.o("CycleDataHandler", "countOvulation: device not support algor, skip DB ovulation");
            f(cycle, localDateA, false);
            return;
        }
        zzd zzdVarO = O(cycle, allOvulationData, isSkipCheckOvulation, pendingOvulationDeletions);
        if (zzdVarO == null) {
            f(cycle, localDateA, false);
            return;
        }
        if (y45.A(zzdVarO.getStartDate(), null, 1, null).isAfter(localDateA)) {
            cycle.i(zzdVarO);
            return;
        }
        if (!y45.A(zzdVarO.getEndDate(), null, 1, null).isAfter(localDateA) && zzdVarO.getIsDbDate()) {
            j(CollectionsKt.listOf(zzdVarO), pendingOvulationDeletions);
        }
        f(cycle, localDateA, true);
    }

    public final boolean n(@NotNull Cycle cycle) {
        Intrinsics.checkNotNullParameter(cycle, "cycle");
        return y45.A(cycle.getEndDate(), null, 1, null).isBefore(LocalDate.now()) && L(cycle);
    }

    public final void p(List<zzd> deleteList) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("CycleData")), null, null, new CycleDataHandler$executeDeleteOvulations$1(deleteList, this, null), 3, null);
    }

    @NotNull
    public final Cycle q(int pos, @NotNull LocalDate fakeEndDate) {
        Intrinsics.checkNotNullParameter(fakeEndDate, "fakeEndDate");
        LocalDate EARLIEST_DAY = e;
        Intrinsics.checkNotNullExpressionValue(EARLIEST_DAY, "EARLIEST_DAY");
        LocalDate localDateMinusDays = fakeEndDate.minusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        int iF = y45.f(EARLIEST_DAY, localDateMinusDays) % 30;
        if (pos == 0) {
            Intrinsics.checkNotNullExpressionValue(EARLIEST_DAY, "EARLIEST_DAY");
            long jE = y45.E(EARLIEST_DAY, null, 1, null);
            Intrinsics.checkNotNullExpressionValue(EARLIEST_DAY, "EARLIEST_DAY");
            LocalDate localDateB = y45.b(EARLIEST_DAY, iF);
            Intrinsics.checkNotNullExpressionValue(localDateB, "countEndDays(...)");
            return new Cycle(jE, y45.E(localDateB, null, 1, null), new ArrayList(), null, false, 24, null);
        }
        LocalDate localDatePlusDays = EARLIEST_DAY.plusDays(iF + ((pos - 1) * 30));
        Intrinsics.checkNotNull(localDatePlusDays);
        long jE2 = y45.E(localDatePlusDays, null, 1, null);
        LocalDate localDateB2 = y45.b(localDatePlusDays, 30);
        Intrinsics.checkNotNullExpressionValue(localDateB2, "countEndDays(...)");
        return new Cycle(jE2, y45.E(localDateB2, null, 1, null), new ArrayList(), null, false, 24, null);
    }

    @Nullable
    public final Period r(@Nullable Cycle cycle, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        if (cycle == null) {
            return null;
        }
        List<Period> listE = cycle.e();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE) {
            Period period = (Period) obj;
            if (y45.n(date, y45.A(period.getStartDate(), null, 1, null), y45.A(period.getEndDate(), null, 1, null))) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Period) CollectionsKt.first((List) arrayList);
    }

    @NotNull
    public final List<DateType> s(@NotNull LocalDate date, @Nullable List<Cycle> cycleList) {
        Intrinsics.checkNotNullParameter(date, "date");
        return v(u(cycleList, date), date);
    }

    public final CycleRepository t() {
        return (CycleRepository) this.cycleRepository.getValue();
    }

    @Nullable
    public final Cycle u(@Nullable List<Cycle> cycleList, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        List<Cycle> list = cycleList;
        Object obj = null;
        if (list == null || list.isEmpty() || !y45.m(y45.E(date, null, 1, null), ((Cycle) CollectionsKt.first((List) cycleList)).getStartDate(), ((Cycle) CollectionsKt.last((List) cycleList)).getEndDate())) {
            return null;
        }
        Iterator<T> it = cycleList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Cycle cycle = (Cycle) next;
            if (y45.m(y45.E(date, null, 1, null), cycle.getStartDate(), cycle.getEndDate())) {
                obj = next;
                break;
            }
        }
        return (Cycle) obj;
    }

    @NotNull
    public final List<DateType> v(@Nullable Cycle cycle, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ArrayList arrayList = new ArrayList();
        if (N(date)) {
            arrayList.add(DateType.TODAY);
        }
        if (E(date)) {
            arrayList.add(DateType.FUTURE);
        }
        if (I(date)) {
            arrayList.add(DateType.PAST);
        }
        if (cycle != null) {
            if (J(date, cycle)) {
                arrayList.add(DateType.PERIOD);
            }
            if (K(date, cycle)) {
                arrayList.add(DateType.PREDICT_PERIOD);
            }
            if (G(date, cycle)) {
                arrayList.add(DateType.OVULATION);
            }
            if (H(date, cycle)) {
                arrayList.add(DateType.OVULATION_DAY);
            }
        }
        return arrayList;
    }

    public final int w(@Nullable List<Cycle> cycleList, @NotNull LocalDate curDate) {
        Intrinsics.checkNotNullParameter(curDate, "curDate");
        List<Cycle> list = cycleList;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : cycleList) {
            List<Period> listE = ((Cycle) obj).e();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listE) {
                if (((Period) obj2).getCloseStatus() == PeriodCloseStatus.PREDICT) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList2.isEmpty()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return 0;
        }
        LocalDate localDatePlusDays = y45.A(((Cycle) CollectionsKt.last((List) arrayList)).getEndDate(), null, 1, null).plusDays(1L);
        if (!curDate.isAfter(localDatePlusDays)) {
            return 0;
        }
        Intrinsics.checkNotNull(localDatePlusDays);
        return y45.f(localDatePlusDays, curDate);
    }

    public final int x(@NotNull LocalDate date, @Nullable List<Cycle> cycleList) {
        Intrinsics.checkNotNullParameter(date, "date");
        List<Cycle> list = cycleList;
        if (list != null && !list.isEmpty() && !date.isBefore(y45.A(((Cycle) CollectionsKt.first((List) cycleList)).getStartDate(), null, 1, null))) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : cycleList) {
                Cycle cycle = (Cycle) obj;
                if (y45.n(date, y45.A(cycle.getStartDate(), null, 1, null), y45.A(cycle.getEndDate(), null, 1, null))) {
                    arrayList.add(obj);
                }
            }
            LocalDate EARLIEST_DAY = e;
            Intrinsics.checkNotNullExpressionValue(EARLIEST_DAY, "EARLIEST_DAY");
            return B(EARLIEST_DAY, y45.A(((Cycle) CollectionsKt.first((List) cycleList)).getStartDate(), null, 1, null)) + (arrayList.isEmpty() ? 0 : cycleList.indexOf(CollectionsKt.first((List) arrayList)));
        }
        int iR = fl4.INSTANCE.r();
        LocalDate localDateNow = (list == null || list.isEmpty()) ? LocalDate.now() : y45.A(((Cycle) CollectionsKt.first((List) cycleList)).getStartDate(), null, 1, null);
        LocalDate EARLIEST_DAY2 = e;
        Intrinsics.checkNotNullExpressionValue(EARLIEST_DAY2, "EARLIEST_DAY");
        Intrinsics.checkNotNull(localDateNow);
        int iF = y45.f(EARLIEST_DAY2, localDateNow) % iR;
        if (iF == 0) {
            iF = iR;
        }
        Intrinsics.checkNotNullExpressionValue(EARLIEST_DAY2, "EARLIEST_DAY");
        if (y45.f(EARLIEST_DAY2, date) < iF) {
            return 0;
        }
        Intrinsics.checkNotNullExpressionValue(EARLIEST_DAY2, "EARLIEST_DAY");
        return ((y45.f(EARLIEST_DAY2, date) - iF) / iR) + 1;
    }

    @NotNull
    public final Cycle y(@Nullable List<Cycle> cycleList, @NotNull LocalDate date) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(date, "date");
        if (cycleList != null) {
            arrayList = new ArrayList();
            for (Object obj : cycleList) {
                Cycle cycle = (Cycle) obj;
                if (y45.n(date, y45.A(cycle.getStartDate(), null, 1, null), y45.A(cycle.getEndDate(), null, 1, null))) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            return (Cycle) CollectionsKt.first((List) arrayList);
        }
        int iX = x(date, cycleList);
        List<Cycle> list = cycleList;
        LocalDate localDateNow = (list == null || list.isEmpty()) ? LocalDate.now() : y45.A(((Cycle) CollectionsKt.first((List) cycleList)).getStartDate(), null, 1, null);
        Intrinsics.checkNotNull(localDateNow);
        return q(iX, localDateNow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Period z(@Nullable List<Cycle> cycleList, @NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        ArrayList arrayList;
        Period period;
        Object next;
        Period next2;
        Object next3;
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        if (cycleList != null) {
            List<Cycle> list = cycleList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Cycle) it.next()).e());
            }
            List listFlatten = CollectionsKt.flatten(arrayList2);
            if (listFlatten != null) {
                arrayList = new ArrayList();
                for (Object obj : listFlatten) {
                    if (((Period) obj).getCloseStatus() != PeriodCloseStatus.PREDICT) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
        }
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it2.next();
                Period period2 = (Period) next3;
                if (y45.n(endDate, y45.A(period2.getStartDate(), null, 1, null), y45.A(period2.getEndDate(), null, 1, null))) {
                    break;
                }
            }
            period = (Period) next3;
        } else {
            period = null;
        }
        bk4.Companion aVar = bk4.INSTANCE;
        aVar.b("CycleDataHandler", "getMergePeriod " + period + Consistents.SPLIT_DOS + startDate + "-" + endDate);
        if (period != null && Intrinsics.areEqual(y45.A(period.getStartDate(), null, 1, null), startDate) && Intrinsics.areEqual(y45.A(period.getEndDate(), null, 1, null), endDate) && period.getCloseStatus() == PeriodCloseStatus.OPENING) {
            period.k(PeriodCloseStatus.MANUAL_CLOSE);
            period.j(System.currentTimeMillis());
            return period;
        }
        PeriodCloseStatus closeStatus = Intrinsics.areEqual(endDate, LocalDate.now(y45.O())) ? PeriodCloseStatus.OPENING : PeriodCloseStatus.MANUAL_CLOSE;
        long jE = y45.E(startDate, null, 1, null);
        long jE2 = y45.E(endDate, null, 1, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strK = xim.k();
        Intrinsics.checkNotNullExpressionValue(strK, "getDataClient(...)");
        Period period3 = new Period(jE, jE2, jCurrentTimeMillis, closeStatus, strK);
        if (arrayList == null || arrayList.isEmpty()) {
            aVar.b("CycleDataHandler", "getMergePeriod return " + period3);
            return period3;
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
            if (Intrinsics.areEqual(startDate.minusDays(1L), y45.A(((Period) next).getEndDate(), null, 1, null))) {
                break;
            }
        }
        Period period4 = (Period) next;
        bk4.INSTANCE.b("CycleDataHandler", "getMergePeriod beforePeriod:" + period4);
        Iterator it4 = arrayList.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next2 = 0;
                break;
            }
            next2 = it4.next();
            if (Intrinsics.areEqual(endDate.plusDays(1L), y45.A(((Period) next2).getStartDate(), null, 1, null))) {
                break;
            }
        }
        Period period5 = next2;
        if (period4 != null && period5 == null) {
            long startDate2 = period4.getStartDate();
            long jE3 = y45.E(endDate, null, 1, null);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (!Intrinsics.areEqual(endDate, LocalDate.now())) {
                closeStatus = period4.getCloseStatus();
            }
            PeriodCloseStatus periodCloseStatus = closeStatus;
            String strK2 = xim.k();
            Intrinsics.checkNotNullExpressionValue(strK2, "getDataClient(...)");
            Period period6 = new Period(startDate2, jE3, jCurrentTimeMillis2, periodCloseStatus, strK2);
            bk4.INSTANCE.b("CycleDataHandler", "getMergePeriod return " + period6);
            return period6;
        }
        if (period4 != null && period5 != null) {
            long startDate3 = period4.getStartDate();
            long endDate2 = period5.getEndDate();
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            PeriodCloseStatus closeStatus2 = period5.getCloseStatus();
            String strK3 = xim.k();
            Intrinsics.checkNotNullExpressionValue(strK3, "getDataClient(...)");
            return new Period(startDate3, endDate2, jCurrentTimeMillis3, closeStatus2, strK3);
        }
        bk4.Companion aVar2 = bk4.INSTANCE;
        aVar2.b("CycleDataHandler", "getMergePeriod afterPeriod:" + period5);
        if (period5 != null) {
            period5.l(y45.E(startDate, null, 1, null));
            period5.j(System.currentTimeMillis());
            String strK4 = xim.k();
            Intrinsics.checkNotNullExpressionValue(strK4, "getDataClient(...)");
            period5.h(strK4);
        }
        if (period5 != null) {
            period3 = period5;
        }
        aVar2.b("CycleDataHandler", "getMergePeriod return:" + period3);
        return period3;
    }
}
