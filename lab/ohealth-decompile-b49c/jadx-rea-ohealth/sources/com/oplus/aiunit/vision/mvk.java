package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import androidx.camera.video.AudioStats;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.SwimExtra;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.cwk;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b`\u001ac\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a9\u0010\u0016\u001a\u00020\u0011*\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u0018\u001a\u00020\u0011*\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a5\u0010\u001b\u001a\u00020\u0011*\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u001a\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a-\u0010 \u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u001eH\u0002¢\u0006\u0004\b \u0010!\u001a-\u0010$\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\"\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010%\u001a7\u0010)\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\b2\u001e\u0010(\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110'H\u0002¢\u0006\u0004\b)\u0010*\u001a\u0017\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.\u001a\u0017\u0010/\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b/\u0010.\u001a\u0017\u00101\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u0004H\u0002¢\u0006\u0004\b1\u00102\u001a\u001b\u00103\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b3\u00104\u001a\u0017\u00106\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u0002H\u0002¢\u0006\u0004\b6\u00107\u001a\u0017\u00108\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b8\u00109\u001a\u001b\u0010;\u001a\u0004\u0018\u00010\u000e2\b\u0010:\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b;\u0010<\u001a!\u0010>\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\b2\b\b\u0002\u0010=\u001a\u00020\u0000H\u0002¢\u0006\u0004\b>\u0010?\u001a\u001b\u0010A\u001a\u0004\u0018\u00010\u000e2\b\u0010@\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bA\u0010<\u001a!\u0010C\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020\u00022\b\b\u0002\u0010=\u001a\u00020\u0000H\u0002¢\u0006\u0004\bC\u0010D\u001a\u0019\u0010F\u001a\u0004\u0018\u00010\u000e2\u0006\u0010E\u001a\u00020\u0004H\u0002¢\u0006\u0004\bF\u00102\u001a\u0017\u0010H\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020\u0004H\u0002¢\u0006\u0004\bH\u00102\u001a\u0017\u0010J\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\u0004H\u0002¢\u0006\u0004\bJ\u00102\u001a\u0019\u0010L\u001a\u0004\u0018\u00010\u000e2\u0006\u0010K\u001a\u00020\u0004H\u0002¢\u0006\u0004\bL\u00102\u001a#\u0010N\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010M\u001a\u00020\u0000H\u0002¢\u0006\u0004\bN\u0010O\u001a!\u0010Q\u001a\u0004\u0018\u00010\u000e2\u0006\u0010P\u001a\u00020\u00042\u0006\u0010M\u001a\u00020\u0000H\u0002¢\u0006\u0004\bQ\u0010O\u001a\u0019\u0010S\u001a\u0004\u0018\u00010\u000e2\u0006\u0010R\u001a\u00020\u0004H\u0002¢\u0006\u0004\bS\u00102\u001a\u0019\u0010T\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\bT\u00102\u001a\u0017\u0010U\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\bU\u0010.\u001a\u0017\u0010W\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020\u0004H\u0002¢\u0006\u0004\bW\u00102\u001a\u0017\u0010Y\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020\u0002H\u0002¢\u0006\u0004\bY\u00107\u001a\u0017\u0010Z\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020\u0002H\u0002¢\u0006\u0004\bZ\u00107\u001a!\u0010\\\u001a\u0004\u0018\u00010\u000e2\u0006\u0010[\u001a\u00020\u00042\u0006\u0010M\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\\\u0010O\u001a\u0017\u0010]\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b]\u00102\u001a\u0017\u0010^\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b^\u00102\u001a\u0017\u0010_\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b_\u00102\u001a\u0017\u0010`\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b`\u00102\u001a\u0017\u0010a\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\ba\u00102\u001a\u0017\u0010b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\bb\u00102\u001a\u0017\u0010c\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\bc\u00102\u001a\u0017\u0010d\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\bd\u00102\u001a\u0017\u0010e\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020\u0002H\u0002¢\u0006\u0004\be\u00107\u001a\u0019\u0010g\u001a\u0004\u0018\u00010\u000e2\u0006\u0010f\u001a\u00020\u0004H\u0002¢\u0006\u0004\bg\u00102\u001a\u0019\u0010i\u001a\u0004\u0018\u00010\u000e2\u0006\u0010h\u001a\u00020\u0004H\u0002¢\u0006\u0004\bi\u00102\u001a\u0019\u0010k\u001a\u0004\u0018\u00010\u000e2\u0006\u0010j\u001a\u00020\u0004H\u0002¢\u0006\u0004\bk\u00102\u001a\u0019\u0010m\u001a\u0004\u0018\u00010\u000e2\u0006\u0010l\u001a\u00020\u0004H\u0002¢\u0006\u0004\bm\u00102\u001a\u001b\u0010n\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bn\u0010<\u001a\u001b\u0010o\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bo\u0010<\u001a\u0017\u0010p\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020\u0002H\u0002¢\u0006\u0004\bp\u00107\u001a\u001b\u0010q\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bq\u0010<\u001a\u001b\u0010r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\br\u0010<\u001a\u001b\u0010s\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bs\u0010<\u001a\u0019\u0010u\u001a\u0004\u0018\u00010\u000e2\u0006\u0010t\u001a\u00020\u0004H\u0002¢\u0006\u0004\bu\u00102\u001a\u0019\u0010w\u001a\u0004\u0018\u00010\u000e2\u0006\u0010v\u001a\u00020\u0004H\u0002¢\u0006\u0004\bw\u00102\u001a\u0019\u0010y\u001a\u0004\u0018\u00010\u000e2\u0006\u0010x\u001a\u00020\u0004H\u0002¢\u0006\u0004\by\u00102\u001a\u0019\u0010{\u001a\u0004\u0018\u00010\u000e2\u0006\u0010z\u001a\u00020\u0004H\u0002¢\u0006\u0004\b{\u00102\u001a\u0019\u0010}\u001a\u0004\u0018\u00010\u000e2\u0006\u0010|\u001a\u00020\u0004H\u0002¢\u0006\u0004\b}\u00102\u001a\u0019\u0010\u007f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010~\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u007f\u00102\u001a\u001c\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u000e2\u0007\u0010\u0080\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0005\b\u0081\u0001\u00102\u001a9\u0010\u0083\u0001\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00062\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u001b\u0010\u0086\u0001\u001a\u00020\u00062\u0007\u0010\u0085\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u001e\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0005\b\u0089\u0001\u0010<\u001a\u001d\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0005\b\u008a\u0001\u00104¨\u0006\u008b\u0001"}, d2 = {"", "isPhone", "", "bestSpeed", "", "sportMode", "", "deviceType", "Lcom/heytap/databaseengine/model/SportMetaData;", "metadata", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtraObj", "chartDetail", "", "Lcom/oplus/aiunit/vision/eqk;", "list", "showClimbItem", "", "w5", "(ZDILjava/lang/String;Lcom/heytap/databaseengine/model/SportMetaData;Lcom/heytap/databaseengine/model/RunExtra;Ljava/lang/String;Ljava/util/List;Z)V", "totalCal", RecordCombinedLineChart.KEY_HEART_RATE, "O1", "(Ljava/util/List;Lcom/heytap/databaseengine/model/SportMetaData;DIZ)V", "K1", "(Ljava/util/List;Lcom/heytap/databaseengine/model/SportMetaData;)V", DataCollection.COUNT, "H1", "(Ljava/util/List;ILcom/heytap/databaseengine/model/SportMetaData;Lcom/heytap/databaseengine/model/RunExtra;)V", "value", "Lkotlin/Function1;", "block", "N1", "(Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", "data", "index", "L1", "(Ljava/util/List;Lcom/oplus/aiunit/vision/eqk;I)Z", "metaData", "Lkotlin/Function3;", "result", "u5", "(Lcom/heytap/databaseengine/model/SportMetaData;Lkotlin/jvm/functions/Function3;)V", "", "totalDuration", "t3", "(J)Lcom/oplus/aiunit/vision/eqk;", "L2", "activeDuration", "Q1", "(I)Lcom/oplus/aiunit/vision/eqk;", "j5", "(Lcom/heytap/databaseengine/model/RunExtra;)Lcom/oplus/aiunit/vision/eqk;", "dyncCalories", "w3", "(D)Lcom/oplus/aiunit/vision/eqk;", "j2", "(Lcom/heytap/databaseengine/model/SportMetaData;)Lcom/oplus/aiunit/vision/eqk;", "avgPace", "g2", "(Ljava/lang/Integer;)Lcom/oplus/aiunit/vision/eqk;", "isSki", "v2", "(Lcom/heytap/databaseengine/model/SportMetaData;Z)Lcom/oplus/aiunit/vision/eqk;", RecordCombinedLineChart.KEY_SPEED, "X1", "maxSpeed", "E3", "(DZ)Lcom/oplus/aiunit/vision/eqk;", "distance", "p3", RecordCombinedLineChart.KEY_STEP_CADENCE, "F4", DBTableConstants.DBSportDetailTable.STEPS, "J4", RecordCombinedLineChart.KEY_STRIDE, "N4", "available", "b2", "(IZ)Lcom/oplus/aiunit/vision/eqk;", "originClimb", "l3", "elevation", "V3", "z4", "w4", "skiDuration", "q4", "decline", "m4", "t4", "altitude", "R3", "C4", "g5", "d5", "a5", "j4", "g4", "S2", "I2", "A3", "stanceBalance", "J3", "avgStance", "E2", "avgVertical", "q5", "avgPower", "r2", "T1", "n2", "O2", "Z3", "d4", "n5", "stroke", "U4", "swolf", "X4", "laps", "R4", "totalConsume", "Z2", "avgRate", "V2", "totalNum", "h3", "avgSugarRate", "d3", DBAssessmentRecord.EXTRA, "v5", "(Ljava/lang/String;ILjava/lang/String;Lcom/heytap/databaseengine/model/RunExtra;)Z", "sec", "P1", "(I)Ljava/lang/String;", "mainSwimType", "O3", "A2", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportSummaryHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportSummaryHelper.kt\ncom/heytap/sports/record/details/cards/SportSummaryHelperKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1488:1\n1869#2,2:1489\n1869#2,2:1491\n*S KotlinDebug\n*F\n+ 1 SportSummaryHelper.kt\ncom/heytap/sports/record/details/cards/SportSummaryHelperKt\n*L\n384#1:1489,2\n558#1:1491,2\n*E\n"})
/* loaded from: classes7.dex */
public final class mvk {
    public static final SportSummaryBean A2(RunExtra runExtra) {
        final int iIntValue;
        if (runExtra == null) {
            return null;
        }
        Integer numValueOf = fwk.L() ? runExtra.getBsAvgStrokeDistance() == null ? Integer.valueOf((int) (fwk.i(runExtra.getAvgStrokeDistance() / 100.0d) * 100)) : runExtra.getBsAvgStrokeDistance() : Integer.valueOf(runExtra.getAvgStrokeDistance());
        if (numValueOf == null || (iIntValue = numValueOf.intValue()) <= 0) {
            return null;
        }
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_avg_swim_stroke, new Function2() { // from class: com.oplus.aiunit.vision.tsk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.B2((Context) obj, ((Integer) obj2).intValue());
            }
        }, iIntValue, false, new Function2() { // from class: com.oplus.aiunit.vision.usk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.C2(iIntValue, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.vsk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.D2((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 913, null);
    }

    public static final SportSummaryBean A3(final double d) {
        final String strH = d == AudioStats.AUDIO_AMPLITUDE_NONE ? "0" : c3d.h(BigDecimal.valueOf(fwk.m(Math.min(d, 200.0d))).setScale(0, RoundingMode.DOWN).intValue());
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_ic_highest_speed, new Function2() { // from class: com.oplus.aiunit.vision.tqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.C3((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.uqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.D3(strH, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.vqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.B3(d, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 921, null);
    }

    public static final String A4(Context context, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String quantityString = context.getResources().getQuantityString(com.heytap.sports.R$plurals.sports_playground_run_laps, i);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public static final boolean A5(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final String B2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_open_water_swim_avg_stroke_dis_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String B3(double d, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return cwk.INSTANCE.h((int) d);
    }

    public static final String B4(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(i);
    }

    public static final String C2(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(i / 100.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String C3(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_badminton_max_swing);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final SportSummaryBean C4(final int i) {
        return new SportSummaryBean("trip_count", com.heytap.sports.R$drawable.sports_ic_times, new Function2() { // from class: com.oplus.aiunit.vision.wuk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.D4((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.xuk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.E4(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 984, null);
    }

    public static final String D2(Context con, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(con, "con");
        String quantityString = con.getResources().getQuantityString(fwk.L() ? com.heytap.sports.R$plurals.sports_open_water_swim_avg_stroke_dis_unit_yard : com.heytap.sports.R$plurals.sports_open_water_swim_avg_stroke_dis_unit, i);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public static final String D3(String str, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return str;
    }

    public static final String D4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_ski_trip_count_dec);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final SportSummaryBean E2(final int i) {
        if (i <= 0) {
            return null;
        }
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_running_posture_avg_touchdown_time, new Function2() { // from class: com.oplus.aiunit.vision.pqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.F2((Context) obj, ((Integer) obj2).intValue());
            }
        }, adh.a.p(i), false, new Function2() { // from class: com.oplus.aiunit.vision.rqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.G2(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.sqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.H2((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 913, null);
    }

    public static final SportSummaryBean E3(double d, boolean z) {
        final String strM;
        double dM = fwk.m(d);
        if (dM == AudioStats.AUDIO_AMPLITUDE_NONE) {
            strM = "0";
        } else if (z) {
            strM = yyk.e(yyk.k(dM));
            Intrinsics.checkNotNullExpressionValue(strM, "formatSkiRecordSpeed(...)");
        } else {
            strM = yyk.m(yyk.l(dM));
            Intrinsics.checkNotNullExpressionValue(strM, "transformDataWithOneDecimalPlaces(...)");
        }
        return new SportSummaryBean("max_speed", com.heytap.sports.R$drawable.sports_ic_highest_speed, new Function2() { // from class: com.oplus.aiunit.vision.rtk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.G3((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.stk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.H3(strM, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.utk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.I3(strM, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 920, null);
    }

    public static final String E4(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(i);
    }

    public static final String F2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_summary_running_posture_avg_touchdown_time);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static /* synthetic */ SportSummaryBean F3(double d, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return E3(d, z);
    }

    public static final SportSummaryBean F4(final int i) {
        return new SportSummaryBean("", com.heytap.sports.R$drawable.sports_running_step_frequency, new Function2() { // from class: com.oplus.aiunit.vision.lsk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.G4((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.nsk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.H4(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.osk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.I4((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 920, null);
    }

    public static final String G2(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(adh.a.p(i));
    }

    public static final String G3(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_ski_detail_fastest_speed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String G4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_summary_running_steps_frequency);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final void H1(final List<SportSummaryBean> list, int i, SportMetaData sportMetaData, final RunExtra runExtra) {
        N1(runExtra != null ? Integer.valueOf(runExtra.getActiveDuration()) : null, new Function1() { // from class: com.oplus.aiunit.vision.ruk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return mvk.J1(list, ((Integer) obj).intValue());
            }
        });
        list.add(L2(sportMetaData != null ? sportMetaData.getTotalTime() : 0L));
        N1(runExtra != null ? Integer.valueOf(runExtra.getMaxSwingSpeed()) : null, new Function1() { // from class: com.oplus.aiunit.vision.suk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return mvk.I1(list, runExtra, ((Integer) obj).intValue());
            }
        });
        M1(list, Z3(runExtra != null ? Integer.valueOf(runExtra.getMaxTribble()) : null), 0, 2, null);
        list.add(S2(runExtra != null ? runExtra.getForeHandNum() : 0));
        list.add(I2(runExtra != null ? runExtra.getBackHandNum() : 0));
        M1(list, d4(runExtra != null ? Integer.valueOf(runExtra.getOverHandNum()) : null), 0, 2, null);
        M1(list, n5(runExtra != null ? Integer.valueOf(runExtra.getUnderHandNum()) : null), 0, 2, null);
        if (i > 0) {
            M1(list, j5(runExtra), 0, 2, null);
            M1(list, w3(sportMetaData != null ? sportMetaData.getTotalCalories() / 1000.0d : AudioStats.AUDIO_AMPLITUDE_NONE), 0, 2, null);
        }
        M1(list, c2(sportMetaData != null ? sportMetaData.getAvgHeartRate() : 0, false, 2, null), 0, 2, null);
        K1(list, sportMetaData);
    }

    public static final String H2(Context context, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String quantityString = context.getResources().getQuantityString(com.heytap.sports.R$plurals.sports_unit_ms, i, "");
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public static final String H3(String str, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return str;
    }

    public static final String H4(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        String strI = yyk.i(i);
        Intrinsics.checkNotNullExpressionValue(strI, "formattingIntNum(...)");
        return strI;
    }

    public static final Unit I1(List list, RunExtra runExtra, int i) {
        list.add(O2(runExtra != null ? runExtra.getMaxSwingSpeed() : 0));
        return Unit.INSTANCE;
    }

    public static final SportSummaryBean I2(final int i) {
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sport_vic_ymq_fs, new Function2() { // from class: com.oplus.aiunit.vision.krk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.J2((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.lrk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.K2(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 985, null);
    }

    public static final String I3(String str, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        cwk.Companion companion = cwk.INSTANCE;
        Double doubleOrNull = StringsKt.toDoubleOrNull(str);
        return companion.h(doubleOrNull != null ? (int) doubleOrNull.doubleValue() : 0);
    }

    public static final String I4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_running_steps_fre_unit);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final Unit J1(List list, int i) {
        list.add(Q1(i));
        return Unit.INSTANCE;
    }

    public static final String J2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_badminton_fs);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final SportSummaryBean J3(final int i) {
        if (i <= 0) {
            return null;
        }
        int i2 = com.heytap.sports.R$drawable.sports_running_posture_left_right_touchdown_balance;
        Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.wsk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.K3((Context) obj, ((Integer) obj2).intValue());
            }
        };
        Function2 function22 = new Function2() { // from class: com.oplus.aiunit.vision.ysk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.L3(i, (Context) obj, ((Integer) obj2).intValue());
            }
        };
        Function2 function23 = new Function2() { // from class: com.oplus.aiunit.vision.zsk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.M3((Context) obj, ((Integer) obj2).intValue());
            }
        };
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(adh.a.o(r1.r(i) / 10.0f))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return new SportSummaryBean(null, i2, function2, 0, false, function22, function23, null, str, new Function2() { // from class: com.oplus.aiunit.vision.atk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.N3((Context) obj, ((Integer) obj2).intValue());
            }
        }, 153, null);
    }

    public static final SportSummaryBean J4(final int i) {
        return new SportSummaryBean("", com.heytap.sports.R$drawable.sports_running_total_steps, new Function2() { // from class: com.oplus.aiunit.vision.hvk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.K4((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.ivk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.L4(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.jvk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.M4((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 920, null);
    }

    public static final void K1(List<SportSummaryBean> list, SportMetaData sportMetaData) {
        RunExtra runExtra;
        if (sportMetaData == null || (runExtra = (RunExtra) GsonUtil.a(sportMetaData.getRunExtra(), RunExtra.class)) == null || runExtra.getSupportFatBurning() != 1) {
            return;
        }
        if (runExtra.getFatBurning() > 0) {
            M1(list, Z2(runExtra.getFatBurning()), 0, 2, null);
        }
        if (runExtra.getAvgFatBurningRate() > 0) {
            M1(list, V2(runExtra.getAvgFatBurningRate()), 0, 2, null);
        }
        if (runExtra.getSugarConsumption() > 0) {
            M1(list, h3(runExtra.getSugarConsumption()), 0, 2, null);
        }
        if (runExtra.getSugarConsumptionRate() > 0) {
            M1(list, d3(runExtra.getSugarConsumptionRate()), 0, 2, null);
        }
    }

    public static final String K2(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(i);
    }

    public static final String K3(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String K4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_walk_step);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final boolean L1(List<SportSummaryBean> list, SportSummaryBean sportSummaryBean, int i) {
        if (sportSummaryBean == null) {
            return false;
        }
        if (i < 0 || i > list.size()) {
            list.add(sportSummaryBean);
            return true;
        }
        list.add(i, sportSummaryBean);
        return true;
    }

    public static final SportSummaryBean L2(final long j) {
        return new SportSummaryBean("duration", com.heytap.sports.R$drawable.sports_running_duration, new Function2() { // from class: com.oplus.aiunit.vision.drk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.M2((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.erk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.N2(j, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 984, null);
    }

    public static final String L3(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(adh.a.r(i) / 10.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String L4(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(Math.min(99999, i));
    }

    public static /* synthetic */ boolean M1(List list, SportSummaryBean sportSummaryBean, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = -1;
        }
        return L1(list, sportSummaryBean, i);
    }

    public static final String M2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.fit_his_static_total_duration);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String M3(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return "%";
    }

    public static final String M4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_running_steps_unit);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final void N1(Integer num, Function1<? super Integer, Unit> function1) {
        if (num == null || num.intValue() <= 0) {
            return;
        }
        function1.invoke(num);
    }

    public static final String N2(long j, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return P1((int) (j / 1000));
    }

    public static final String N3(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return "%";
    }

    public static final SportSummaryBean N4(final int i) {
        if (i <= 0) {
            return null;
        }
        return new SportSummaryBean("", com.heytap.sports.R$drawable.sports_ic_stride, new Function2() { // from class: com.oplus.aiunit.vision.gsk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.O4((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.hsk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.P4(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.isk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.Q4(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 920, null);
    }

    public static final void O1(List<SportSummaryBean> list, SportMetaData sportMetaData, double d, int i, boolean z) {
        M1(list, j5((RunExtra) GsonUtil.a(sportMetaData.getRunExtra(), RunExtra.class)), 0, 2, null);
        M1(list, w3(d), 0, 2, null);
        M1(list, b2(i, !z), 0, 2, null);
        K1(list, sportMetaData);
    }

    public static final SportSummaryBean O2(final double d) {
        final String strH = d == AudioStats.AUDIO_AMPLITUDE_NONE ? c3d.h(0) : c3d.h(BigDecimal.valueOf(fwk.m(Math.min(d, 510.0d))).setScale(0, RoundingMode.DOWN).intValue());
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_ic_highest_speed, new Function2() { // from class: com.oplus.aiunit.vision.frk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.P2((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.grk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.Q2(strH, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.hrk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.R2(d, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 921, null);
    }

    public static final SportSummaryBean O3(Integer num) {
        final int iIntValue;
        if (num == null || (iIntValue = num.intValue()) <= 0) {
            return null;
        }
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_ic_main_swim_type, new Function2() { // from class: com.oplus.aiunit.vision.ask
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.P3((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.csk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.Q3(iIntValue, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 985, null);
    }

    public static final String O4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_summary_avg_stride);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String P1(int i) {
        int i2 = i / 60;
        String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2 / 60), Integer.valueOf(i2 % 60), Integer.valueOf(i % 60)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return "\u202a" + str + "\u202c";
    }

    public static final String P2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_badminton_max_swing);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String P3(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_record_details_summary_label_main_swim_type);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String P4(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        String strA = d3d.a(2, fwk.g(Math.min(300, i) / 100.0d));
        Intrinsics.checkNotNullExpressionValue(strA, "formatDataModeDownWithXDecimalPlaces(...)");
        return strA;
    }

    public static final SportSummaryBean Q1(final int i) {
        return new SportSummaryBean("", com.heytap.sports.R$drawable.sports_ic_active_duration, new Function2() { // from class: com.oplus.aiunit.vision.ttk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.R1((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.euk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.S1(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 984, null);
    }

    public static final String Q2(String str, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return str;
    }

    public static final String Q3(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(pkg.a.u(i));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String Q4(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return cwk.INSTANCE.d(i);
    }

    public static final String R1(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_record_tennis_active_duration);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String R2(double d, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return cwk.INSTANCE.h((int) d);
    }

    public static final SportSummaryBean R3(final int i, boolean z) {
        if (z) {
            return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_total_climb, new Function2() { // from class: com.oplus.aiunit.vision.etk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mvk.S3((Context) obj, ((Integer) obj2).intValue());
                }
            }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.ftk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mvk.T3(i, (Context) obj, ((Integer) obj2).intValue());
                }
            }, new Function2() { // from class: com.oplus.aiunit.vision.gtk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mvk.U3(i, (Context) obj, ((Integer) obj2).intValue());
                }
            }, null, null, null, 921, null);
        }
        return null;
    }

    public static final SportSummaryBean R4(final int i) {
        if (i == 0) {
            return null;
        }
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_ic_swim_laps, new Function2() { // from class: com.oplus.aiunit.vision.psk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.S4((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.qsk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.T4(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 985, null);
    }

    public static final String S1(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return P1(i);
    }

    public static final SportSummaryBean S2(final int i) {
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sport_vic_ymq_zs, new Function2() { // from class: com.oplus.aiunit.vision.irk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.T2((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.jrk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.U2(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 985, null);
    }

    public static final String S3(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_altitude);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String S4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_record_swim_train_number_dec);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final SportSummaryBean T1(final Integer num) {
        if (num == null || num.intValue() == 0) {
            return null;
        }
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sport_avg_frequency, new Function2() { // from class: com.oplus.aiunit.vision.htk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.U1((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.jtk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.V1(num, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.ktk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.W1((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 921, null);
    }

    public static final String T2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_badminton_zs);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String T3(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        String strI = yyk.i(fwk.h(i));
        Intrinsics.checkNotNullExpressionValue(strI, "formattingIntNum(...)");
        return strI;
    }

    public static final String T4(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return String.valueOf(i);
    }

    public static final String U1(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_avg_cadence);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String U2(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(i);
    }

    public static final String U3(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return cwk.INSTANCE.d(i);
    }

    public static final SportSummaryBean U4(final int i) {
        if (i == 0) {
            return null;
        }
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sport_num_of_strokes, new Function2() { // from class: com.oplus.aiunit.vision.iqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.V4((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.jqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.W4(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 985, null);
    }

    public static final String V1(Integer num, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(num.intValue());
    }

    public static final SportSummaryBean V2(int i) {
        final float f = (i / 10) / 10.0f;
        return new SportSummaryBean("avg_fat_burning_rate", com.heytap.sports.R$drawable.sports_ic_speed_orange, new Function2() { // from class: com.oplus.aiunit.vision.btk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.W2((Context) obj, ((Integer) obj2).intValue());
            }
        }, (int) f, false, new Function2() { // from class: com.oplus.aiunit.vision.ctk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.X2(f, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.dtk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.Y2((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 912, null);
    }

    public static final SportSummaryBean V3(int i) {
        final int iH = fwk.h(i);
        if (i == 0) {
            return null;
        }
        return new SportSummaryBean("", com.heytap.sports.R$drawable.sports_total_climb, new Function2() { // from class: com.oplus.aiunit.vision.tuk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.W3((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.uuk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.X3(iH, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.vuk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.Y3(iH, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 920, null);
    }

    public static final String V4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_record_swim_stroke_number);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String W1(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_avg_cadence_unit);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String W2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_record_avg_burn_fat_rate);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String W3(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_track_record_altitude_best);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String W4(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return String.valueOf(i);
    }

    public static final SportSummaryBean X1(Integer num) {
        if (num == null) {
            return null;
        }
        final int iIntValue = num.intValue();
        if (iIntValue < 0) {
            iIntValue = 0;
        } else if (iIntValue > 96) {
            iIntValue = 96;
        }
        return new SportSummaryBean("", com.heytap.sports.R$drawable.sports_ic_avg_speed, new Function2() { // from class: com.oplus.aiunit.vision.auk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.Y1((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.buk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.Z1(iIntValue, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.cuk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.a2((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 920, null);
    }

    public static final String X2(float f, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return String.valueOf(f);
    }

    public static final String X3(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        String strI = yyk.i(i);
        Intrinsics.checkNotNullExpressionValue(strI, "formattingIntNum(...)");
        return strI;
    }

    public static final SportSummaryBean X4(final int i) {
        if (i == 0) {
            return null;
        }
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_ic_swim_swolf, new Function2() { // from class: com.oplus.aiunit.vision.rsk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.Y4((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.ssk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.Z4(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 985, null);
    }

    public static final String Y1(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_summary_avg_climb_speed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String Y2(Context context, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String quantityString = context.getResources().getQuantityString(com.heytap.sports.R$plurals.sports_record_burn_fat_speed, i, "");
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public static final String Y3(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return cwk.INSTANCE.d(i);
    }

    public static final String Y4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_record_swim_avg_swolf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String Z1(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(fwk.h(i));
    }

    public static final SportSummaryBean Z2(int i) {
        final float f = (i / 10) / 10.0f;
        return new SportSummaryBean("fat_burning", com.heytap.sports.R$drawable.sports_running_calorie, new Function2() { // from class: com.oplus.aiunit.vision.ltk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.a3((Context) obj, ((Integer) obj2).intValue());
            }
        }, (int) f, false, new Function2() { // from class: com.oplus.aiunit.vision.mtk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.b3(f, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.ntk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.c3((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 912, null);
    }

    public static final SportSummaryBean Z3(final Integer num) {
        if (num == null || num.intValue() == 0) {
            return null;
        }
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sport_badminton_zclp, new Function2() { // from class: com.oplus.aiunit.vision.rrk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.a4((Context) obj, ((Integer) obj2).intValue());
            }
        }, num.intValue(), false, new Function2() { // from class: com.oplus.aiunit.vision.srk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.b4(num, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.trk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.c4((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 913, null);
    }

    public static final String Z4(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return String.valueOf(i);
    }

    public static final String a2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(fwk.L() ? com.heytap.sports.R$string.sports_climb_speed_unit_ft : com.heytap.sports.R$string.sports_climb_speed_unit);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String a3(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_record_burn_fat_total_cal);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String a4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_badminton_zclp);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final SportSummaryBean a5(final int i) {
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_ic_backhand, new Function2() { // from class: com.oplus.aiunit.vision.mrk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.b5((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.urk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.c5(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 985, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0009 A[PHI: r14
  0x0009: PHI (r14v3 int) = (r14v1 int), (r14v2 int) binds: [B:6:0x0007, B:9:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final SportSummaryBean b2(final int i, boolean z) {
        if (i <= 0 || !z) {
            return null;
        }
        int i2 = 40;
        if (i < 40) {
            i = i2;
        } else {
            i2 = 220;
            if (i > 220) {
            }
        }
        return new SportSummaryBean("", com.heytap.sports.R$drawable.sports_avg_hr, new Function2() { // from class: com.oplus.aiunit.vision.mqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.d2((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.nqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.e2(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.oqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.f2((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 920, null);
    }

    public static final String b3(float f, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return String.valueOf(f);
    }

    public static final String b4(Integer num, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(num.intValue());
    }

    public static final String b5(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_record_tennis_backhand);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static /* synthetic */ SportSummaryBean c2(int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        return b2(i, z);
    }

    public static final String c3(Context context, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String quantityString = context.getResources().getQuantityString(com.heytap.sports.R$plurals.sports_record_weight_g, i, "");
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public static final String c4(Context context, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String quantityString = context.getResources().getQuantityString(com.heytap.sports.R$plurals.sports_badminton_swing_unit, i);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public static final String c5(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(i);
    }

    public static final String d2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_running_avg_hr);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final SportSummaryBean d3(int i) {
        final float f = (i / 10) / 10.0f;
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_ic_speed_red, new Function2() { // from class: com.oplus.aiunit.vision.kvk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.e3((Context) obj, ((Integer) obj2).intValue());
            }
        }, (int) f, false, new Function2() { // from class: com.oplus.aiunit.vision.gqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.f3(f, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.hqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.g3((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 913, null);
    }

    public static final SportSummaryBean d4(final Integer num) {
        if (num == null || num.intValue() == 0) {
            return null;
        }
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sport_badminton_ssq, new Function2() { // from class: com.oplus.aiunit.vision.nrk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.e4((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.ork
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.f4(num, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 985, null);
    }

    public static final SportSummaryBean d5(final int i) {
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_ic_forehand, new Function2() { // from class: com.oplus.aiunit.vision.puk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.e5((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.avk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.f5(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 985, null);
    }

    public static final String e2(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        String strI = yyk.i(i);
        Intrinsics.checkNotNullExpressionValue(strI, "formattingIntNum(...)");
        return strI;
    }

    public static final String e3(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_record_avg_sugar_consumption_rate);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String e4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_badminton_ssq);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String e5(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_record_tennis_forehand);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String f2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_running_avg_hr_unit);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String f3(float f, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return String.valueOf(f);
    }

    public static final String f4(Integer num, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(num.intValue());
    }

    public static final String f5(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(i);
    }

    public static final SportSummaryBean g2(Integer num) {
        if (num == null) {
            return null;
        }
        final int I = fwk.I(num.intValue());
        return new SportSummaryBean(Element.ELEMENT_NAME_AVG_PACE, com.heytap.sports.R$drawable.sports_ic_avg_speed, new Function2() { // from class: com.oplus.aiunit.vision.juk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.h2((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.kuk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.i2(I, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 984, null);
    }

    public static final String g3(Context context, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String quantityString = context.getResources().getQuantityString(com.heytap.sports.R$plurals.sports_record_burn_fat_speed, i, "");
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public static final SportSummaryBean g4(final int i) {
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_ic_backhand, new Function2() { // from class: com.oplus.aiunit.vision.vrk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.h4((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.wrk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.i4(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 985, null);
    }

    public static final SportSummaryBean g5(final int i) {
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_ic_tennis_serve, new Function2() { // from class: com.oplus.aiunit.vision.vtk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.h5((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.wtk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.i5(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 985, null);
    }

    public static final String h2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return cwk.INSTANCE.g();
    }

    public static final SportSummaryBean h3(int i) {
        final float f = (i / 10) / 10.0f;
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_ic_sugar_consume, new Function2() { // from class: com.oplus.aiunit.vision.nuk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.i3((Context) obj, ((Integer) obj2).intValue());
            }
        }, (int) f, false, new Function2() { // from class: com.oplus.aiunit.vision.ouk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.j3(f, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.quk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.k3((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 913, null);
    }

    public static final String h4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_record_tennis_backhand);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String h5(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_record_tennis_serve);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String i2(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        String strG = yyk.g(i);
        Intrinsics.checkNotNullExpressionValue(strG, "formatSwimPace(...)");
        return strG;
    }

    public static final String i3(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_record_total_sugar_consumption);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String i4(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(i);
    }

    public static final String i5(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final SportSummaryBean j2(SportMetaData sportMetaData) {
        final String strP;
        int avgPace = sportMetaData.getAvgPace();
        if (sportMetaData.getModifiedTotalDistance() != 0) {
            avgPace = (int) (sportMetaData.getTotalTime() / sportMetaData.getModifiedTotalDistance());
        }
        RunExtra runExtra = (RunExtra) GsonUtil.a(sportMetaData.getRunExtra(), RunExtra.class);
        if (fwk.L()) {
            if ((runExtra != null ? runExtra.getBsTotalDistance() : 0L) > 0) {
                strP = syk.a(fwk.H(sportMetaData.getRunExtra(), sportMetaData.getAvgPace(), sportMetaData.getTotalTime()));
            }
        } else {
            strP = yyk.p(avgPace);
        }
        return new SportSummaryBean(Element.ELEMENT_NAME_AVG_PACE, com.heytap.sports.R$drawable.sports_ic_avg_speed, new Function2() { // from class: com.oplus.aiunit.vision.zqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.k2((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.ark
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.l2(strP, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.crk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.m2((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 920, null);
    }

    public static final String j3(float f, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return String.valueOf(f);
    }

    public static final SportSummaryBean j4(final int i) {
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_ic_forehand, new Function2() { // from class: com.oplus.aiunit.vision.duk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.k4((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.fuk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.l4(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 985, null);
    }

    public static final SportSummaryBean j5(RunExtra runExtra) {
        if (runExtra != null) {
            int totalCal = runExtra.getTotalCal();
            if (runExtra.getTotalCal() > 0) {
                final int iE = fwk.e(totalCal);
                final int i = com.heytap.sports.R$string.sports_record_total_consumption;
                return new SportSummaryBean("calories", com.heytap.sports.R$drawable.sports_running_calorie, new Function2() { // from class: com.oplus.aiunit.vision.otk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return mvk.k5(i, (Context) obj, ((Integer) obj2).intValue());
                    }
                }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.ptk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return mvk.l5(iE, (Context) obj, ((Integer) obj2).intValue());
                    }
                }, new Function2() { // from class: com.oplus.aiunit.vision.qtk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return mvk.m5(iE, (Context) obj, ((Integer) obj2).intValue());
                    }
                }, null, null, null, 920, null);
            }
        }
        return null;
    }

    public static final String k2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_avg_pace);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String k3(Context context, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String quantityString = context.getResources().getQuantityString(com.heytap.sports.R$plurals.sports_record_weight_g, i, "");
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public static final String k4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_record_tennis_forehand);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String k5(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String l2(String str, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static final SportSummaryBean l3(int i, boolean z) {
        int i2;
        if (i < 0) {
            i2 = 0;
        } else {
            i2 = 9999;
            if (i <= 9999) {
                i2 = i;
            }
        }
        final int iH = fwk.h(i2);
        if (i == -1 || !z) {
            return null;
        }
        return new SportSummaryBean("", com.heytap.sports.R$drawable.sports_total_climb, new Function2() { // from class: com.oplus.aiunit.vision.guk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.m3((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.huk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.n3(iH, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.iuk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.o3(iH, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 920, null);
    }

    public static final String l4(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(i);
    }

    public static final String l5(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        String strI = yyk.i(Math.min(9999, i));
        Intrinsics.checkNotNullExpressionValue(strI, "formattingIntNum(...)");
        return strI;
    }

    public static final String m2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return cwk.INSTANCE.f();
    }

    public static final String m3(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_running_climb);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final SportSummaryBean m4(final double d) {
        return new SportSummaryBean("ski_max_drop", com.heytap.sports.R$drawable.sports_ic_cumulative_decline, new Function2() { // from class: com.oplus.aiunit.vision.xtk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.n4((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.ytk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.o4(d, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.ztk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.p4((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 920, null);
    }

    public static final String m5(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return cwk.INSTANCE.b(i);
    }

    public static final SportSummaryBean n2(final Integer num) {
        if (num == null || num.intValue() == 0) {
            return null;
        }
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sport_avg_frequency, new Function2() { // from class: com.oplus.aiunit.vision.xrk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.o2((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.yrk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.p2(num, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.zrk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.q2((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 921, null);
    }

    public static final String n3(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        String strI = yyk.i(i);
        Intrinsics.checkNotNullExpressionValue(strI, "formattingIntNum(...)");
        return strI;
    }

    public static final String n4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_ski_cumulative_decline);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final SportSummaryBean n5(final Integer num) {
        if (num == null || num.intValue() == 0) {
            return null;
        }
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sport_badminton_xsq, new Function2() { // from class: com.oplus.aiunit.vision.prk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.o5((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.qrk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.p5(num, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 985, null);
    }

    public static final String o2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_avg_paddle);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String o3(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return cwk.INSTANCE.d(i);
    }

    public static final String o4(double d, Context context, int i) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        String strC = yyk.c(fwk.c(Double.valueOf(d / 1000.0d)).toString());
        Intrinsics.checkNotNullExpressionValue(strC, "formatSingleSkiRecordDecline(...)");
        return strC;
    }

    public static final String o5(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_badminton_xsq);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String p2(Integer num, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(num.intValue());
    }

    public static final SportSummaryBean p3(int i) {
        if (i <= 0) {
            return null;
        }
        Double dC = fwk.c(Double.valueOf(i / 1000.0d));
        Intrinsics.checkNotNull(dC);
        final String strD = yyk.d(Math.min(999.9d, dC.doubleValue()));
        return new SportSummaryBean("", com.heytap.sports.R$drawable.sports_ic_distance, new Function2() { // from class: com.oplus.aiunit.vision.lvk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.q3((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.qqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.r3(strD, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.brk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.s3((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 920, null);
    }

    public static final String p4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return cwk.INSTANCE.c();
    }

    public static final String p5(Integer num, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(num.intValue());
    }

    public static final String q2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_avg_paddle_unit);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String q3(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_goal_mileage);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final SportSummaryBean q4(final int i) {
        return new SportSummaryBean("ski_duration", com.heytap.sports.R$drawable.sports_ic_ski_duration, new Function2() { // from class: com.oplus.aiunit.vision.yuk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.r4((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.zuk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.s4(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 984, null);
    }

    public static final SportSummaryBean q5(int i) {
        if (i <= 0) {
            return null;
        }
        final float fQ = adh.a.q(i) / 10.0f;
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_running_posture_avg_vertical_amplitude, new Function2() { // from class: com.oplus.aiunit.vision.wqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.r5((Context) obj, ((Integer) obj2).intValue());
            }
        }, (int) fQ, false, new Function2() { // from class: com.oplus.aiunit.vision.xqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.s5(fQ, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.yqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.t5(fQ, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 913, null);
    }

    public static final SportSummaryBean r2(final int i) {
        if (i <= 0) {
            return null;
        }
        return new SportSummaryBean(null, com.heytap.sports.R$drawable.sports_running_power_card_avg_power, new Function2() { // from class: com.oplus.aiunit.vision.dsk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.s2((Context) obj, ((Integer) obj2).intValue());
            }
        }, i, false, new Function2() { // from class: com.oplus.aiunit.vision.esk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.t2(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.fsk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.u2((Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 913, null);
    }

    public static final String r3(String str, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static final String r4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_ski_duration);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String r5(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_summary_running_posture_avg_vertical_amplitude);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String s2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_summary_running_power_card_avg_power);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String s3(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return cwk.INSTANCE.c();
    }

    public static final String s4(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return P1(i);
    }

    public static final String s5(float f, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String t2(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return c3d.h(i);
    }

    public static final SportSummaryBean t3(final long j) {
        return new SportSummaryBean("duration", com.heytap.sports.R$drawable.sports_running_duration, new Function2() { // from class: com.oplus.aiunit.vision.jsk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.u3((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.ksk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.v3(j, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 984, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0006 A[PHI: r0
  0x0006: PHI (r0v6 double) = (r0v0 double), (r0v1 double) binds: [B:3:0x0004, B:6:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final SportSummaryBean t4(double d) {
        double d2 = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
            d = d2;
        } else {
            d2 = 90.0d;
            if (d > 90.0d) {
            }
        }
        double dTan = Math.tan(Math.toRadians(d)) * 100;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        final String str = String.format(Locale.getDefault(), "%1$.0f°|%2$.1f%%", Arrays.copyOf(new Object[]{Double.valueOf(d), Double.valueOf(dTan)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return new SportSummaryBean("", com.heytap.sports.R$drawable.sports_ic_max_slope, new Function2() { // from class: com.oplus.aiunit.vision.xsk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.u4((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.itk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.v4(str, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 984, null);
    }

    public static final String t5(float f, Context context, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String quantityString = context.getResources().getQuantityString(com.heytap.health.base.R$plurals.lib_base_unit_cm, (int) f);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public static final String u2(Context context, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String quantityString = context.getResources().getQuantityString(com.heytap.sports.R$plurals.sports_running_power_unit, i, "");
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public static final String u3(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_time_duration);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String u4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_ski_max_slope);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final void u5(SportMetaData sportMetaData, Function3<? super Integer, ? super Integer, ? super Integer, Unit> function3) {
        int i;
        List<String> listSplit;
        SwimExtra swimExtra = (SwimExtra) GsonUtil.a(sportMetaData.getRunExtra(), SwimExtra.class);
        if (swimExtra != null) {
            String lapDetail = swimExtra.getLapDetail();
            int stroke = 0;
            if (lapDetail == null || (listSplit = new Regex(Consistents.CONTACT_DOS).split(lapDetail, 0)) == null) {
                i = 0;
            } else {
                Iterator<T> it = listSplit.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((String) it.next()).length() > 0) {
                        i++;
                    }
                }
            }
            if (i <= 0 || swimExtra.getStroke() <= 0) {
                return;
            }
            if (swimExtra.getLap() != 0) {
                stroke = (swimExtra.getStroke() + (swimExtra.getActiveDuration() > 0 ? swimExtra.getActiveDuration() : (int) (sportMetaData.getTotalTime() / 1000))) / swimExtra.getLap();
            }
            function3.invoke(Integer.valueOf(swimExtra.getStroke()), Integer.valueOf(stroke), Integer.valueOf(i));
        }
    }

    public static final SportSummaryBean v2(SportMetaData sportMetaData, boolean z) {
        final String strE;
        int iH = fwk.H(sportMetaData.getRunExtra(), sportMetaData.getAvgPace(), sportMetaData.getTotalTime());
        if (iH != 0) {
            strE = z ? yyk.e(yyk.k(1 / (iH / 3600.0d))) : yyk.m(yyk.l(1 / (iH / 3600.0d)));
            Intrinsics.checkNotNull(strE);
        } else {
            strE = "0";
        }
        return new SportSummaryBean("avg_speed", com.heytap.sports.R$drawable.sports_ic_avg_speed, new Function2() { // from class: com.oplus.aiunit.vision.evk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.x2((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.fvk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.y2(strE, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.gvk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.z2(strE, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 920, null);
    }

    public static final String v3(long j, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return P1((int) (j / 1000));
    }

    public static final String v4(String str, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return str;
    }

    public static final boolean v5(String str, int i, String str2, RunExtra runExtra) {
        String[] BANDS = o56.m;
        Intrinsics.checkNotNullExpressionValue(BANDS, "BANDS");
        return (ArraysKt.contains(BANDS, str) || bfk.b.contains(Integer.valueOf(i)) || bfk.d.contains(Integer.valueOf(i)) || str2 == null || str2.length() == 0 || !StringsKt.contains$default((CharSequence) str2, (CharSequence) "elevation", false, 2, (Object) null) || runExtra == null || runExtra.getBarometerStatus() != 0) ? false : true;
    }

    public static /* synthetic */ SportSummaryBean w2(SportMetaData sportMetaData, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return v2(sportMetaData, z);
    }

    public static final SportSummaryBean w3(double d) {
        final int iE = fwk.e((int) d);
        final int i = com.heytap.sports.R$string.sports_record_dynamic_consumption;
        return new SportSummaryBean("calories", com.heytap.sports.R$drawable.sports_running_calorie, new Function2() { // from class: com.oplus.aiunit.vision.bvk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.x3(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.cvk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.y3(iE, (Context) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.dvk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.z3(iE, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, 920, null);
    }

    public static final SportSummaryBean w4(final long j) {
        return new SportSummaryBean("", com.heytap.sports.R$drawable.sports_running_duration, new Function2() { // from class: com.oplus.aiunit.vision.kqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.x4((Context) obj, ((Integer) obj2).intValue());
            }
        }, 0, false, new Function2() { // from class: com.oplus.aiunit.vision.lqk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.y4(j, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 984, null);
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0560  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void w5(boolean z, double d, int i, @Nullable String str, @NotNull SportMetaData metadata, @Nullable RunExtra runExtra, @Nullable String str2, @NotNull List<SportSummaryBean> list, boolean z2) {
        boolean z3;
        int i2;
        boolean z4;
        Object obj;
        int i3;
        int i4;
        List<SportSummaryBean> list2;
        Integer fatMode;
        final List<SportSummaryBean> list3 = list;
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(list3, "list");
        boolean z5 = (runExtra == null || (fatMode = runExtra.getFatMode()) == null || fatMode.intValue() != 1) ? false : true;
        double totalCalories = metadata.getTotalCalories() / 1000.0d;
        if (metadata.getModifiedTotalDistance() != 0) {
            totalCalories = kel.d(metadata.getModifiedTotalDistance() / 1000.0d, i, AudioStats.AUDIO_AMPLITUDE_NONE);
        }
        if (bfk.e(i)) {
            if (i == 5) {
                M1(list3, t3(metadata.getTotalTime()), 0, 2, null);
                M1(list3, l3(metadata.getTotalClimb(), !z && z2), 0, 2, null);
                M1(list3, X1(runExtra != null ? Integer.valueOf(runExtra.getAvgClimbSpeed()) : null), 0, 2, null);
                M1(list3, c2(metadata.getAvgHeartRate(), false, 2, null), 0, 2, null);
                M1(list3, J4(metadata.getTotalSteps()), 0, 2, null);
                M1(list3, j5(runExtra), 0, 2, null);
                M1(list3, w3(totalCalories), 0, 2, null);
            } else if (i == 290) {
                M1(list3, t3(metadata.getTotalTime()), 0, 2, null);
                M1(list3, j5(runExtra), 0, 2, null);
                M1(list3, w3(totalCalories), 0, 2, null);
                M1(list3, c2(metadata.getAvgHeartRate(), false, 2, null), 0, 2, null);
                K1(list3, metadata);
                Unit unit = Unit.INSTANCE;
            } else if (i != 610) {
                if (i == 705) {
                    if (pkg.a.F(metadata.getRunExtra())) {
                        M1(list3, q4(runExtra != null ? runExtra.getSkiDuration() : 0), 0, 2, null);
                        M1(list3, E3(d, true), 0, 2, null);
                        M1(list3, w2(metadata, false, 2, null), 0, 2, null);
                        M1(list3, m4(runExtra != null ? runExtra.getAdh() : AudioStats.AUDIO_AMPLITUDE_NONE), 0, 2, null);
                        M1(list3, t4(runExtra != null ? runExtra.getMaxInclination() : AudioStats.AUDIO_AMPLITUDE_NONE), 0, 2, null);
                        M1(list3, R3(runExtra != null ? runExtra.getElevation() : 0, z2), 0, 2, null);
                        M1(list3, C4(runExtra != null ? runExtra.getLap() : 0), 0, 2, null);
                        M1(list3, w4(metadata.getTotalTime()), 0, 2, null);
                        M1(list3, j5(runExtra), 0, 2, null);
                        M1(list3, w3(totalCalories), 0, 2, null);
                        M1(list3, b2(metadata.getAvgHeartRate(), !z), 0, 2, null);
                        K1(list3, metadata);
                        list2 = list3;
                    } else {
                        list2 = list3;
                        O1(list2, metadata, totalCalories, metadata.getAvgHeartRate(), z);
                    }
                    Unit unit2 = Unit.INSTANCE;
                } else if (i == 908) {
                    list2 = list3;
                    double d2 = totalCalories;
                    if ((runExtra != null ? runExtra.getCount() : 0) > 0) {
                        M1(list2, t3(metadata.getTotalTime()), 0, 2, null);
                        M1(list2, b2(metadata.getAvgHeartRate(), !z), 0, 2, null);
                        K1(list2, metadata);
                        M1(list2, j5(runExtra), 0, 2, null);
                        M1(list2, w3(d2), 0, 2, null);
                    } else {
                        O1(list2, metadata, d2, metadata.getAvgHeartRate(), z);
                        list3 = list2;
                        Unit unit3 = Unit.INSTANCE;
                    }
                } else if (i == 612) {
                    list2 = list3;
                    double d3 = totalCalories;
                    pkg pkgVar = pkg.a;
                    if (pkgVar.m(metadata.getRunExtra()) > 0) {
                        M1(list2, j4(pkgVar.n(runExtra)), 0, 2, null);
                        M1(list2, g4(pkgVar.l(runExtra)), 0, 2, null);
                        M1(list2, Q1(runExtra != null ? runExtra.getActiveTime() : 0), 0, 2, null);
                        M1(list2, p3(metadata.getTotalDistance()), 0, 2, null);
                        M1(list2, j5(runExtra), 0, 2, null);
                        M1(list2, w3(d3), 0, 2, null);
                        M1(list2, c2(metadata.getAvgHeartRate(), false, 2, null), 0, 2, null);
                        K1(list2, metadata);
                        M1(list2, t3(metadata.getTotalTime()), 0, 2, null);
                    } else {
                        O1(list2, metadata, d3, metadata.getAvgHeartRate(), z);
                        Unit unit4 = Unit.INSTANCE;
                    }
                } else if (i != 613) {
                    switch (i) {
                        case 31:
                            list2 = list3;
                            double d4 = totalCalories;
                            int iR = pkg.a.R(metadata.getRunExtra());
                            if (iR > 0) {
                                H1(list2, iR, metadata, runExtra);
                            } else {
                                O1(list2, metadata, d4, metadata.getAvgHeartRate(), z);
                            }
                            Unit unit5 = Unit.INSTANCE;
                            break;
                        case 32:
                            list2 = list3;
                            double d5 = totalCalories;
                            if (pkg.a.K(metadata.getRunExtra())) {
                                M1(list2, t3(metadata.getTotalTime()), 0, 2, null);
                                M1(list2, T1(runExtra != null ? Integer.valueOf(runExtra.getAvgEllipticalFreq()) : null), 0, 2, null);
                                M1(list2, j5(runExtra), 0, 2, null);
                                M1(list2, w3(d5), 0, 2, null);
                                M1(list2, c2(metadata.getAvgHeartRate(), false, 2, null), 0, 2, null);
                                K1(list2, metadata);
                            } else {
                                O1(list2, metadata, d5, metadata.getAvgHeartRate(), z);
                            }
                            Unit unit6 = Unit.INSTANCE;
                            break;
                        case 33:
                            list2 = list3;
                            double d6 = totalCalories;
                            if (pkg.a.M(metadata.getRunExtra())) {
                                M1(list2, t3(metadata.getTotalTime()), 0, 2, null);
                                M1(list2, n2(runExtra != null ? Integer.valueOf(runExtra.getAvgRowingFreq()) : null), 0, 2, null);
                                M1(list2, j5(runExtra), 0, 2, null);
                                M1(list2, w3(d6), 0, 2, null);
                                M1(list2, c2(metadata.getAvgHeartRate(), false, 2, null), 0, 2, null);
                                K1(list2, metadata);
                            } else {
                                O1(list2, metadata, d6, metadata.getAvgHeartRate(), z);
                            }
                            Unit unit7 = Unit.INSTANCE;
                            break;
                        default:
                            switch (i) {
                                case SAILBOAT_VALUE:
                                case MOTORBOAT_VALUE:
                                case CANOE_AND_KAYAK_VALUE:
                                case DRIFTING_VALUE:
                                case ROWING_VALUE:
                                    list2 = list3;
                                    double d7 = totalCalories;
                                    if (metadata.getTotalDistance() > 0) {
                                        M1(list2, t3(metadata.getTotalTime()), 0, 2, null);
                                        M1(list2, j5(runExtra), 0, 2, null);
                                        M1(list2, w3(d7), 0, 2, null);
                                        M1(list2, b2(metadata.getAvgHeartRate(), !z), 0, 2, null);
                                        K1(list2, metadata);
                                    } else {
                                        O1(list2, metadata, d7, metadata.getAvgHeartRate(), z);
                                    }
                                    Unit unit8 = Unit.INSTANCE;
                                    break;
                                default:
                                    list2 = list3;
                                    O1(list2, metadata, totalCalories, metadata.getAvgHeartRate(), z);
                                    Unit unit9 = Unit.INSTANCE;
                                    break;
                            }
                    }
                } else {
                    list2 = list3;
                    double d8 = totalCalories;
                    pkg pkgVar2 = pkg.a;
                    if (pkgVar2.j(metadata.getRunExtra()) > 0) {
                        M1(list2, j4(pkgVar2.k(runExtra)), 0, 2, null);
                        M1(list2, g4(pkgVar2.i(runExtra)), 0, 2, null);
                        M1(list2, Q1(runExtra != null ? runExtra.getActiveTime() : 0), 0, 2, null);
                        M1(list2, p3(metadata.getTotalDistance()), 0, 2, null);
                        M1(list2, j5(runExtra), 0, 2, null);
                        M1(list2, w3(d8), 0, 2, null);
                        M1(list2, c2(metadata.getAvgHeartRate(), false, 2, null), 0, 2, null);
                        K1(list2, metadata);
                        M1(list2, t3(metadata.getTotalTime()), 0, 2, null);
                    } else {
                        O1(list2, metadata, d8, metadata.getAvgHeartRate(), z);
                        Unit unit10 = Unit.INSTANCE;
                    }
                }
                list3 = list2;
            } else {
                list2 = list3;
                double d9 = totalCalories;
                if (pkg.a.v(metadata.getRunExtra()) > 0) {
                    M1(list2, g5(runExtra != null ? runExtra.getTennisServe() : 0), 0, 2, null);
                    M1(list2, d5(runExtra == null ? 0 : runExtra.getForeHandSlice() + runExtra.getForeHandTopspin()), 0, 2, null);
                    M1(list2, a5(runExtra == null ? 0 : runExtra.getBackHandSlice() + runExtra.getBackHandTopspin()), 0, 2, null);
                    M1(list2, A3(metadata.getBestPace() / 10.0d), 0, 2, null);
                    M1(list2, Q1(runExtra != null ? runExtra.getActiveTime() : 0), 0, 2, null);
                    M1(list2, p3(metadata.getTotalDistance()), 0, 2, null);
                    M1(list2, j5(runExtra), 0, 2, null);
                    M1(list2, w3(d9), 0, 2, null);
                    M1(list2, c2(metadata.getAvgHeartRate(), false, 2, null), 0, 2, null);
                    K1(list2, metadata);
                    M1(list2, t3(metadata.getTotalTime()), 0, 2, null);
                    list3 = list2;
                } else {
                    O1(list2, metadata, d9, metadata.getAvgHeartRate(), z);
                    list3 = list2;
                    Unit unit11 = Unit.INSTANCE;
                }
            }
        } else if (z) {
            z3 = true;
            i2 = ScreenMirrorSportProto.OPPO_SPORT_TYPE.TREADMILL_CLIMB_VALUE;
            if (CollectionsKt.mutableListOf(36, 37, 506).contains(Integer.valueOf(i))) {
                M1(list3, t3(metadata.getTotalTime()), 0, 2, null);
                M1(list3, b2(metadata.getAvgHeartRate(), !z), 0, 2, null);
                K1(list3, metadata);
                M1(list3, l3(metadata.getTotalClimb(), (z || !z2) ? false : z3), 0, 2, null);
                M1(list3, V3(runExtra != null ? runExtra.getElevation() : 0), 0, 2, null);
                M1(list3, j5(runExtra), 0, 2, null);
                M1(list3, w3(totalCalories), 0, 2, null);
                M1(list3, j2(metadata), 0, 2, null);
                M1(list3, J4(metadata.getTotalSteps()), 0, 2, null);
                M1(list3, F4(metadata.getAvgStepRate()), 0, 2, null);
            } else {
                if (bfk.m(i) || i == i2) {
                    obj = null;
                    i3 = 2;
                    i4 = 0;
                } else if (CollectionsKt.mutableListOf(505, 905, 36, 37, 506).contains(Integer.valueOf(i))) {
                    obj = null;
                    i4 = 0;
                    i3 = 2;
                } else if (i == 3) {
                    M1(list3, t3(metadata.getTotalTime()), 0, 2, null);
                    M1(list3, w2(metadata, false, 2, null), 0, 2, null);
                    M1(list3, j5(runExtra), 0, 2, null);
                    M1(list3, w3(totalCalories), 0, 2, null);
                    M1(list3, F3(d, false, 2, null), 0, 2, null);
                    M1(list3, b2(metadata.getAvgHeartRate(), !z), 0, 2, null);
                    K1(list3, metadata);
                    M1(list3, l3(metadata.getTotalClimb(), (z || !z2) ? false : z3), 0, 2, null);
                } else if (i == 7) {
                    M1(list3, j5(runExtra), 0, 2, null);
                    M1(list3, w3(totalCalories), 0, 2, null);
                    M1(list3, t3(metadata.getTotalTime()), 0, 2, null);
                    M1(list3, g2(Integer.valueOf(metadata.getAvgPace())), 0, 2, null);
                    u5(metadata, new Function3() { // from class: com.oplus.aiunit.vision.fqk
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return mvk.y5(list3, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                        }
                    });
                    Unit unit12 = Unit.INSTANCE;
                } else if (i == 809) {
                    M1(list3, t3(metadata.getTotalTime()), 0, 2, null);
                    M1(list3, g2(runExtra != null ? Integer.valueOf(runExtra.getAvgPace() * 10) : null), 0, 2, null);
                    M1(list3, j5(runExtra), 0, 2, null);
                    M1(list3, w3(totalCalories), 0, 2, null);
                    M1(list3, O3(runExtra != null ? Integer.valueOf(runExtra.getMainSwimType()) : null), 0, 2, null);
                    M1(list3, b2(metadata.getAvgHeartRate(), !z), 0, 2, null);
                    M1(list3, A2(runExtra), 0, 2, null);
                    M1(list3, U4(runExtra != null ? runExtra.getStroke() : 0), 0, 2, null);
                    K1(list3, metadata);
                    Unit unit13 = Unit.INSTANCE;
                } else if (bfk.j(i)) {
                    M1(list3, t3(metadata.getTotalTime()), 0, 2, null);
                    M1(list3, z4(runExtra != null ? runExtra.getNumberOfTurns() : 0), 0, 2, null);
                    M1(list3, j2(metadata), 0, 2, null);
                    M1(list3, j5(runExtra), 0, 2, null);
                    M1(list3, w3(totalCalories), 0, 2, null);
                    M1(list3, F4(metadata.getAvgStepRate()), 0, 2, null);
                    M1(list3, J4(metadata.getTotalSteps()), 0, 2, null);
                    M1(list3, N4(runExtra != null ? runExtra.getStride() : 0), 0, 2, null);
                    M1(list3, b2(metadata.getAvgHeartRate(), !z), 0, 2, null);
                    K1(list3, metadata);
                    M1(list3, l3(metadata.getTotalClimb(), (z4 || (!z && z2)) ? z3 : false), 0, 2, null);
                    List listMutableListOf = CollectionsKt.mutableListOf(J3(runExtra != null ? runExtra.getAvgBalance() : 0), E2(runExtra != null ? runExtra.getAvgStance() : 0), q5(runExtra != null ? runExtra.getAvgVertical() : 0));
                    if (!listMutableListOf.contains(null)) {
                        Iterator it = listMutableListOf.iterator();
                        while (it.hasNext()) {
                            M1(list3, (SportSummaryBean) it.next(), 0, 2, null);
                        }
                    }
                    Unit unit14 = Unit.INSTANCE;
                    M1(list3, r2(runExtra != null ? runExtra.getAvgPower() : 0), 0, 2, null);
                } else if (CollectionsKt.mutableListOf(1002, 1001).contains(Integer.valueOf(i))) {
                    M1(list3, p3(metadata.getTotalDistance()), 0, 2, null);
                    M1(list3, j2(metadata), 0, 2, null);
                    M1(list3, w2(metadata, false, 2, null), 0, 2, null);
                    M1(list3, j5(runExtra), 0, 2, null);
                    M1(list3, w3(totalCalories), 0, 2, null);
                    M1(list3, F4(metadata.getAvgStepRate()), 0, 2, null);
                    M1(list3, J4(metadata.getTotalSteps()), 0, 2, null);
                    M1(list3, b2(metadata.getAvgHeartRate(), !z), 0, 2, null);
                    K1(list3, metadata);
                    Unit unit15 = Unit.INSTANCE;
                } else if (i == 1003) {
                    M1(list3, j5(runExtra), 0, 2, null);
                    M1(list3, w3(totalCalories), 0, 2, null);
                    M1(list3, c2(metadata.getAvgHeartRate(), false, 2, null), 0, 2, null);
                    K1(list3, metadata);
                    Unit unit16 = Unit.INSTANCE;
                } else {
                    M1(list3, t3(metadata.getTotalTime()), 0, 2, null);
                    M1(list3, j2(metadata), 0, 2, null);
                    M1(list3, j5(runExtra), 0, 2, null);
                    M1(list3, w3(totalCalories), 0, 2, null);
                    M1(list3, J4(metadata.getTotalSteps()), 0, 2, null);
                    M1(list3, b2(metadata.getAvgHeartRate(), !z), 0, 2, null);
                    K1(list3, metadata);
                    M1(list3, l3(metadata.getTotalClimb(), (z || !z2) ? false : z3), 0, 2, null);
                }
                M1(list3, t3(metadata.getTotalTime()), i4, i3, obj);
                M1(list3, J4(metadata.getTotalSteps()), i4, i3, obj);
                M1(list3, j5(runExtra), i4, i3, obj);
                M1(list3, w3(totalCalories), i4, i3, obj);
                M1(list3, F4(metadata.getAvgStepRate()), i4, i3, obj);
                M1(list3, b2(metadata.getAvgHeartRate(), !z), i4, i3, obj);
                K1(list3, metadata);
                M1(list3, l3(metadata.getTotalClimb(), (z4 || (!z && z2)) ? z3 : false), 0, 2, null);
            }
        } else {
            if (runExtra != null && runExtra.getSupportTreadmillSlope() == 1) {
                z3 = true;
                i2 = ScreenMirrorSportProto.OPPO_SPORT_TYPE.TREADMILL_CLIMB_VALUE;
                z4 = CollectionsKt.listOf((Object[]) new Integer[]{14, 18, 19, Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.TREADMILL_CLIMB_VALUE)}).contains(Integer.valueOf(i));
                if (CollectionsKt.mutableListOf(36, 37, 506).contains(Integer.valueOf(i))) {
                }
            }
            if (CollectionsKt.mutableListOf(36, 37, 506).contains(Integer.valueOf(i))) {
            }
        }
        if (z5) {
            final List listListOf = CollectionsKt.listOf((Object[]) new String[]{"fat_burning", "calories", "avg_fat_burning_rate"});
            final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.bsk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(mvk.z5(listListOf, (SportSummaryBean) obj2));
                }
            };
            list3.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.msk
                @Override // java.util.function.Predicate
                public final boolean test(Object obj2) {
                    return mvk.A5(function1, obj2);
                }
            });
        }
    }

    public static final String x2(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_ski_detail_avg_speed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String x3(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String x4(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_ski_total_duration);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String y2(String str, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return str;
    }

    public static final String y3(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        String strI = yyk.i(Math.min(9999, i));
        Intrinsics.checkNotNullExpressionValue(strI, "formattingIntNum(...)");
        return strI;
    }

    public static final String y4(long j, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return P1((int) (j / 1000));
    }

    public static final Unit y5(List list, int i, int i2, int i3) {
        M1(list, U4(i), 0, 2, null);
        M1(list, X4(i2), 0, 2, null);
        M1(list, R4(i3), 0, 2, null);
        return Unit.INSTANCE;
    }

    public static final String z2(String str, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        cwk.Companion companion = cwk.INSTANCE;
        Double doubleOrNull = StringsKt.toDoubleOrNull(str);
        return companion.h(doubleOrNull != null ? (int) doubleOrNull.doubleValue() : 0);
    }

    public static final String z3(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return cwk.INSTANCE.b(i);
    }

    public static final SportSummaryBean z4(final int i) {
        if (i <= 0) {
            return null;
        }
        return new SportSummaryBean("", com.heytap.sports.R$drawable.sports_ic_laps, new Function2() { // from class: com.oplus.aiunit.vision.luk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.A4((Context) obj, ((Integer) obj2).intValue());
            }
        }, i, false, new Function2() { // from class: com.oplus.aiunit.vision.muk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mvk.B4(i, (Context) obj, ((Integer) obj2).intValue());
            }
        }, null, null, null, null, 976, null);
    }

    public static final boolean z5(List list, SportSummaryBean it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return list.contains(it.getShareName());
    }
}
