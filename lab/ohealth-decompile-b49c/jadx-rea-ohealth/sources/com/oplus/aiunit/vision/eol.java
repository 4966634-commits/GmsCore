package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.DividerKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.WavUtil;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.core.ConfigPackage;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u001aA\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0015\u0010\u0014\u001a\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0016\u0010\u0014\u001a\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010#\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b#\u0010\"\u001a\u000f\u0010$\u001a\u00020\tH\u0007¢\u0006\u0004\b$\u0010%\u001a\u0017\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u001eH\u0007¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010)\u001a\u00020\t2\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"", "type", "Landroidx/lifecycle/LiveData;", "Lcom/oplus/aiunit/vision/ga0;", "analyzeDataLD", "Lcom/oplus/aiunit/vision/wvb;", "menstrualLD", "Landroidx/compose/ui/Modifier;", "modifier", "", "k", "(ILandroidx/lifecycle/LiveData;Landroidx/lifecycle/LiveData;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "stateValue", "Landroidx/compose/ui/graphics/Brush;", "B", "(ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Brush;", "analyzeData", "u", "(Lcom/oplus/aiunit/vision/ga0;Landroidx/compose/runtime/Composer;I)V", CmcdData.OBJECT_TYPE_MANIFEST, "(ILcom/oplus/aiunit/vision/ga0;Landroidx/compose/runtime/Composer;I)V", "o", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/ykl;", "data", "", "C", "(Lcom/oplus/aiunit/vision/ykl;)Z", "", "timeStamp", "", "z", "(IJ)Ljava/lang/String;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(J)Ljava/lang/String;", "y", CmcdData.STREAMING_FORMAT_SS, "(Landroidx/compose/runtime/Composer;I)V", "text", "q", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "w", "(Landroidx/lifecycle/LiveData;Landroidx/compose/runtime/Composer;II)V", "hrv_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStressStatAnalyzeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressStatAnalyzeView.kt\ncom/heytap/health/hrv/ui/item/StressStatAnalyzeViewKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,500:1\n154#2:501\n164#2:537\n154#2:538\n154#2:619\n154#2:794\n154#2:959\n154#2:970\n154#2:1132\n164#2:1178\n154#2:1179\n154#2:1180\n164#2:1216\n154#2:1217\n74#3,6:502\n80#3:536\n84#3:543\n74#3,6:579\n80#3:613\n84#3:618\n74#3,6:620\n80#3:654\n84#3:659\n74#3,6:700\n80#3:734\n84#3:793\n74#3,6:795\n80#3:829\n84#3:847\n74#3,6:888\n80#3:922\n84#3:969\n74#3,6:971\n80#3:1005\n84#3:1010\n74#3,6:1051\n80#3:1085\n84#3:1131\n74#3,6:1133\n80#3:1167\n84#3:1172\n74#3,6:1181\n80#3:1215\n84#3:1222\n78#4,11:508\n91#4:542\n78#4,11:550\n78#4,11:585\n91#4:617\n78#4,11:626\n91#4:658\n91#4:663\n78#4,11:671\n78#4,11:706\n78#4,11:742\n91#4:787\n91#4:792\n78#4,11:801\n91#4:846\n91#4:851\n78#4,11:859\n78#4,11:894\n78#4,11:930\n91#4:963\n91#4:968\n78#4,11:977\n91#4:1009\n91#4:1014\n78#4,11:1022\n78#4,11:1057\n78#4,11:1093\n91#4:1125\n91#4:1130\n78#4,11:1139\n91#4:1171\n91#4:1176\n78#4,11:1187\n91#4:1221\n456#5,8:519\n464#5,3:533\n467#5,3:539\n456#5,8:561\n464#5,3:575\n456#5,8:596\n464#5,3:610\n467#5,3:614\n456#5,8:637\n464#5,3:651\n467#5,3:655\n467#5,3:660\n456#5,8:682\n464#5,3:696\n456#5,8:717\n464#5,3:731\n456#5,8:753\n464#5,3:767\n467#5,3:784\n467#5,3:789\n456#5,8:812\n464#5,3:826\n467#5,3:843\n467#5,3:848\n456#5,8:870\n464#5,3:884\n456#5,8:905\n464#5,3:919\n456#5,8:941\n464#5,3:955\n467#5,3:960\n467#5,3:965\n456#5,8:988\n464#5,3:1002\n467#5,3:1006\n467#5,3:1011\n456#5,8:1033\n464#5,3:1047\n456#5,8:1068\n464#5,3:1082\n456#5,8:1104\n464#5,3:1118\n467#5,3:1122\n467#5,3:1127\n456#5,8:1150\n464#5,3:1164\n467#5,3:1168\n467#5,3:1173\n456#5,8:1198\n464#5,3:1212\n467#5,3:1218\n3737#6,6:527\n3737#6,6:569\n3737#6,6:604\n3737#6,6:645\n3737#6,6:690\n3737#6,6:725\n3737#6,6:761\n3737#6,6:820\n3737#6,6:878\n3737#6,6:913\n3737#6,6:949\n3737#6,6:996\n3737#6,6:1041\n3737#6,6:1076\n3737#6,6:1112\n3737#6,6:1158\n3737#6,6:1206\n87#7,6:544\n93#7:578\n97#7:664\n87#7,6:665\n93#7:699\n86#7,7:735\n93#7:770\n97#7:788\n97#7:852\n87#7,6:853\n93#7:887\n86#7,7:923\n93#7:958\n97#7:964\n97#7:1015\n87#7,6:1016\n93#7:1050\n86#7,7:1086\n93#7:1121\n97#7:1126\n97#7:1177\n1099#8:771\n928#8,6:772\n928#8,6:778\n1099#8:830\n928#8,6:831\n928#8,6:837\n77#9:1223\n*S KotlinDebug\n*F\n+ 1 StressStatAnalyzeView.kt\ncom/heytap/health/hrv/ui/item/StressStatAnalyzeViewKt\n*L\n84#1:501\n89#1:537\n90#1:538\n165#1:619\n225#1:794\n293#1:959\n303#1:970\n363#1:1132\n447#1:1178\n448#1:1179\n469#1:1180\n474#1:1216\n475#1:1217\n82#1:502,6\n82#1:536\n82#1:543\n150#1:579,6\n150#1:613\n150#1:618\n162#1:620,6\n162#1:654\n162#1:659\n193#1:700,6\n193#1:734\n193#1:793\n222#1:795,6\n222#1:829\n222#1:847\n265#1:888,6\n265#1:922\n265#1:969\n300#1:971,6\n300#1:1005\n300#1:1010\n333#1:1051,6\n333#1:1085\n333#1:1131\n360#1:1133,6\n360#1:1167\n360#1:1172\n467#1:1181,6\n467#1:1215\n467#1:1222\n82#1:508,11\n82#1:542\n145#1:550,11\n150#1:585,11\n150#1:617\n162#1:626,11\n162#1:658\n145#1:663\n188#1:671,11\n193#1:706,11\n195#1:742,11\n195#1:787\n193#1:792\n222#1:801,11\n222#1:846\n188#1:851\n260#1:859,11\n265#1:894,11\n272#1:930,11\n272#1:963\n265#1:968\n300#1:977,11\n300#1:1009\n260#1:1014\n328#1:1022,11\n333#1:1057,11\n340#1:1093,11\n340#1:1125\n333#1:1130\n360#1:1139,11\n360#1:1171\n328#1:1176\n467#1:1187,11\n467#1:1221\n82#1:519,8\n82#1:533,3\n82#1:539,3\n145#1:561,8\n145#1:575,3\n150#1:596,8\n150#1:610,3\n150#1:614,3\n162#1:637,8\n162#1:651,3\n162#1:655,3\n145#1:660,3\n188#1:682,8\n188#1:696,3\n193#1:717,8\n193#1:731,3\n195#1:753,8\n195#1:767,3\n195#1:784,3\n193#1:789,3\n222#1:812,8\n222#1:826,3\n222#1:843,3\n188#1:848,3\n260#1:870,8\n260#1:884,3\n265#1:905,8\n265#1:919,3\n272#1:941,8\n272#1:955,3\n272#1:960,3\n265#1:965,3\n300#1:988,8\n300#1:1002,3\n300#1:1006,3\n260#1:1011,3\n328#1:1033,8\n328#1:1047,3\n333#1:1068,8\n333#1:1082,3\n340#1:1104,8\n340#1:1118,3\n340#1:1122,3\n333#1:1127,3\n360#1:1150,8\n360#1:1164,3\n360#1:1168,3\n328#1:1173,3\n467#1:1198,8\n467#1:1212,3\n467#1:1218,3\n82#1:527,6\n145#1:569,6\n150#1:604,6\n162#1:645,6\n188#1:690,6\n193#1:725,6\n195#1:761,6\n222#1:820,6\n260#1:878,6\n265#1:913,6\n272#1:949,6\n300#1:996,6\n328#1:1041,6\n333#1:1076,6\n340#1:1112,6\n360#1:1158,6\n467#1:1206,6\n145#1:544,6\n145#1:578\n145#1:664\n188#1:665,6\n188#1:699\n195#1:735,7\n195#1:770\n195#1:788\n188#1:852\n260#1:853,6\n260#1:887\n272#1:923,7\n272#1:958\n272#1:964\n260#1:1015\n328#1:1016,6\n328#1:1050\n340#1:1086,7\n340#1:1121\n340#1:1126\n328#1:1177\n198#1:771\n199#1:772,6\n208#1:778,6\n228#1:830\n229#1:831,6\n238#1:837,6\n486#1:1223\n*E\n"})
/* loaded from: classes10.dex */
public final class eol {
    public static final String A(long j) {
        LocalDate localDate = Instant.ofEpochMilli(j).atZone(ZoneId.systemDefault()).toLocalDate();
        Context contextA = jf8.a();
        String[] strArr = {contextA.getString(com.heytap.health.base.R$string.lib_base_date_monday), contextA.getString(com.heytap.health.base.R$string.lib_base_date_tuesday), contextA.getString(com.heytap.health.base.R$string.lib_base_date_wednesday), contextA.getString(com.heytap.health.base.R$string.lib_base_date_thursday), contextA.getString(com.heytap.health.base.R$string.lib_base_date_friday), contextA.getString(com.heytap.health.base.R$string.lib_base_date_saturday), contextA.getString(com.heytap.health.base.R$string.lib_base_date_sunday)};
        String strD = op9.d(j, "HHmm");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s %s", Arrays.copyOf(new Object[]{strArr[localDate.getDayOfWeek().getValue() - 1], strD}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Composable
    public static final Brush B(int i, Composer composer, int i2) {
        Brush brushM2008horizontalGradient8A3gB4$default;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1405313530, i2, -1, "com.heytap.health.hrv.ui.item.createBrushWithState (StressStatAnalyzeView.kt:101)");
        }
        if (76 <= i && i < 101) {
            composer.startReplaceGroup(-1886566996);
            brushM2008horizontalGradient8A3gB4$default = Brush.Companion.m2008horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_excellent_start, composer, 0)), Color.m2049boximpl(ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_excellent_end, composer, 0))}), 0.0f, 0.0f, 0, 14, (Object) null);
            composer.endReplaceGroup();
        } else if (51 <= i && i < 76) {
            composer.startReplaceGroup(-1886557726);
            brushM2008horizontalGradient8A3gB4$default = Brush.Companion.m2008horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_good_start, composer, 0)), Color.m2049boximpl(ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_good_end, composer, 0))}), 0.0f, 0.0f, 0, 14, (Object) null);
            composer.endReplaceGroup();
        } else if (26 <= i && i < 51) {
            composer.startReplaceGroup(-1886548762);
            brushM2008horizontalGradient8A3gB4$default = Brush.Companion.m2008horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_normal_start, composer, 0)), Color.m2049boximpl(ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_normal_end, composer, 0))}), 0.0f, 0.0f, 0, 14, (Object) null);
            composer.endReplaceGroup();
        } else if (1 > i || i >= 26) {
            composer.startReplaceGroup(-1886530898);
            Brush.Companion companion = Brush.INSTANCE;
            int i3 = com.heytap.health.health_base.R$color.health_base_black_90alpha;
            brushM2008horizontalGradient8A3gB4$default = Brush.Companion.m2008horizontalGradient8A3gB4$default(companion, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorResources_androidKt.colorResource(i3, composer, 0)), Color.m2049boximpl(ColorResources_androidKt.colorResource(i3, composer, 0))}), 0.0f, 0.0f, 0, 14, (Object) null);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-1886539710);
            brushM2008horizontalGradient8A3gB4$default = Brush.Companion.m2008horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_over_start, composer, 0)), Color.m2049boximpl(ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_over_end, composer, 0))}), 0.0f, 0.0f, 0, 14, (Object) null);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return brushM2008horizontalGradient8A3gB4$default;
    }

    public static final boolean C(StressDetailData stressDetailData) {
        return (stressDetailData.getStress() == Integer.MAX_VALUE || stressDetailData.getStress() == Integer.MIN_VALUE || stressDetailData.getStress() == 0) ? false : true;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void i(final int i, final AnalyzeData analyzeData, Composer composer, final int i2) {
        int i3;
        String strStringResource;
        String strStringResource2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1874700140);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(analyzeData) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1874700140, i3, -1, "com.heytap.health.hrv.ui.item.CurrentNotice (StressStatAnalyzeView.kt:326)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierX0 = skl.x0(IntrinsicKt.height(companion, IntrinsicSize.Max), 0.0f, 0.0f, 3, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierX0);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            if (i == 5) {
                composerStartRestartGroup.startReplaceGroup(201227968);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_current_week_notice_v1, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(201345055);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_current_month_notice_v1, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            q(strStringResource, composerStartRestartGroup, 0);
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            int i4 = com.heytap.health.hrv.R$plurals.health_hrv_stress_notice_count_v1;
            String strE = xt7.e(i4, analyzeData.getCurrentNotice(), c3d.h(analyzeData.getCurrentNotice()));
            if (!C(analyzeData.getMostStress())) {
                strE = "--";
            }
            Intrinsics.checkNotNull(strE);
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0);
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            TextKt.m1514Text4IGK_g(strE, (Modifier) null, jColorResource, TextUnitKt.getSp(24), (FontStyle) null, companion4.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            s(composerStartRestartGroup, 0);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), Dp.m4370constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor4);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            if (i == 5) {
                composerStartRestartGroup.startReplaceGroup(21673011);
                strStringResource2 = StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_last_week_stress_notice_v1, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(21794066);
                strStringResource2 = StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_last_month_stress_notice_v1, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            q(strStringResource2, composerStartRestartGroup, 0);
            String strE2 = analyzeData.getLastStressAvg() != 0 ? xt7.e(i4, analyzeData.getLastNotice(), c3d.h(analyzeData.getLastNotice())) : "--";
            Intrinsics.checkNotNull(strE2);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(strE2, (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(24), (FontStyle) null, companion4.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 0, 131026);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.znl
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return eol.j(i, analyzeData, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit j(int i, AnalyzeData analyzeData, int i2, Composer composer, int i3) {
        i(i, analyzeData, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0137  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(final int i, @Nullable LiveData<AnalyzeData> liveData, @Nullable LiveData<MenstrualCycleData> liveData2, @Nullable Modifier modifier, @Nullable Composer composer, final int i2, final int i3) {
        int i4;
        LiveData<AnalyzeData> liveData3;
        LiveData<MenstrualCycleData> liveData4;
        Modifier modifier2;
        final LiveData<AnalyzeData> mutableLiveData;
        LiveData<MenstrualCycleData> mutableLiveData2;
        int i5;
        LiveData<MenstrualCycleData> liveData5;
        Modifier modifier3;
        AnalyzeData analyzeData;
        Modifier modifier4;
        final LiveData<MenstrualCycleData> liveData6;
        final Modifier modifier5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-758914408);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2) == 0) {
                liveData3 = liveData;
                int i6 = composerStartRestartGroup.changedInstance(liveData3) ? 32 : 16;
                i4 |= i6;
            } else {
                liveData3 = liveData;
            }
            i4 |= i6;
        } else {
            liveData3 = liveData;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            if ((i3 & 4) == 0) {
                liveData4 = liveData2;
                int i7 = composerStartRestartGroup.changedInstance(liveData4) ? 256 : 128;
                i4 |= i7;
            } else {
                liveData4 = liveData2;
            }
            i4 |= i7;
        } else {
            liveData4 = liveData2;
        }
        int i8 = i3 & 8;
        if (i8 == 0) {
            if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i4 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if ((i3 & 2) == 0) {
                        mutableLiveData = new MutableLiveData<>(new AnalyzeData(0, 0, null, null, 0, 0, 0, 0, 0, 511, null));
                        i4 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                    } else {
                        mutableLiveData = liveData3;
                    }
                    if ((i3 & 4) == 0) {
                        mutableLiveData2 = new MutableLiveData<>(new MenstrualCycleData(false, 0, 0, 0, 0, 31, null));
                        i4 &= -897;
                    } else {
                        mutableLiveData2 = liveData4;
                    }
                    if (i8 == 0) {
                        LiveData<MenstrualCycleData> liveData7 = mutableLiveData2;
                        i5 = i4;
                        liveData5 = liveData7;
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        LiveData<MenstrualCycleData> liveData8 = mutableLiveData2;
                        i5 = i4;
                        liveData5 = liveData8;
                        modifier3 = modifier2;
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i3 & 2) != 0) {
                        i4 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                    }
                    mutableLiveData = liveData3;
                    modifier3 = modifier2;
                    i5 = i4;
                    liveData5 = liveData4;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-758914408, i5, -1, "com.heytap.health.hrv.ui.item.DataAnalyze (StressStatAnalyzeView.kt:72)");
                }
                State stateObserveAsState = LiveDataAdapterKt.observeAsState(mutableLiveData, composerStartRestartGroup, (i5 >> 3) & 14);
                MenstrualCycleData menstrualCycleData = (MenstrualCycleData) LiveDataAdapterKt.observeAsState(liveData5, composerStartRestartGroup, (i5 >> 6) & 14).getValue();
                boolean hasData = menstrualCycleData != null ? true ^ menstrualCycleData.getHasData() : true;
                analyzeData = (AnalyzeData) stateObserveAsState.getValue();
                if (analyzeData != null) {
                    composerStartRestartGroup.startReplaceGroup(-110742904);
                    composerStartRestartGroup.endReplaceGroup();
                    modifier4 = modifier3;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-110742903);
                    float f = 10;
                    modifier4 = modifier3;
                    Modifier modifierP = dq3.p(PaddingKt.m558paddingqDBjuR0$default(modifier3, 0.0f, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(hasData ? 20 : 0), 5, null));
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierP);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    q(StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_data_detail_title, composerStartRestartGroup, 0), composerStartRestartGroup, 0);
                    DividerKt.m1316DivideroMI9zvI(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(4), 5, null), ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_10alpha, composerStartRestartGroup, 0), Dp.m4370constructorimpl((float) 0.33d), 0.0f, composerStartRestartGroup, TemplateImageItem.DEFAULT_WIDTH, 8);
                    u(analyzeData, composerStartRestartGroup, 0);
                    int i9 = i5 & 14;
                    m(i, analyzeData, composerStartRestartGroup, i9);
                    o(i, analyzeData, composerStartRestartGroup, i9);
                    i(i, analyzeData, composerStartRestartGroup, i9);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                liveData6 = liveData5;
                modifier5 = modifier4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                mutableLiveData = liveData3;
                liveData6 = liveData4;
                modifier5 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xnl
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return eol.l(i, mutableLiveData, liveData6, modifier5, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i4 |= ConfigPackage.FRAME_SIZE_4;
        modifier2 = modifier;
        if ((i4 & 1171) == 1170) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if ((i3 & 2) == 0) {
                }
                if ((i3 & 4) == 0) {
                }
                if (i8 == 0) {
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                State stateObserveAsState2 = LiveDataAdapterKt.observeAsState(mutableLiveData, composerStartRestartGroup, (i5 >> 3) & 14);
                MenstrualCycleData menstrualCycleData2 = (MenstrualCycleData) LiveDataAdapterKt.observeAsState(liveData5, composerStartRestartGroup, (i5 >> 6) & 14).getValue();
                if (menstrualCycleData2 != null) {
                }
                analyzeData = (AnalyzeData) stateObserveAsState2.getValue();
                if (analyzeData != null) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                liveData6 = liveData5;
                modifier5 = modifier4;
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit l(int i, LiveData liveData, LiveData liveData2, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        k(i, liveData, liveData2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void m(final int i, final AnalyzeData analyzeData, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-713801762);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(analyzeData) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-713801762, i3, -1, "com.heytap.health.hrv.ui.item.MinAndMax (StressStatAnalyzeView.kt:186)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierX0 = skl.x0(IntrinsicKt.height(companion, IntrinsicSize.Max), 0.0f, 0.0f, 3, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierX0);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            q(StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_most_relax, composerStartRestartGroup, 0), composerStartRestartGroup, 0);
            Alignment.Vertical bottom = companion2.getBottom();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), bottom, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composerStartRestartGroup.startReplaceGroup(1482424885);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            Brush brushB = B(analyzeData.getMostRelax().getStress(), composerStartRestartGroup, 0);
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            int iPushStyle = builder.pushStyle(new SpanStyle(brushB, 0.0f, TextUnitKt.getSp(24), companion4.getW700(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 131058, null));
            try {
                builder.append(c3d.e(analyzeData.getMostRelax().getStress(), null, 1, null));
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                long sp = TextUnitKt.getSp(12);
                int i4 = com.heytap.health.health_base.R$color.health_base_black_55alpha;
                iPushStyle = builder.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65532, (DefaultConstructorMarker) null));
                try {
                    builder.append("  ");
                    builder.append(z(i, analyzeData.getMostRelax().getStartTimestamp()));
                    builder.pop(iPushStyle);
                    AnnotatedString annotatedString = builder.toAnnotatedString();
                    composerStartRestartGroup.endReplaceGroup();
                    TextKt.m1515TextIbK3jfQ(annotatedString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composerStartRestartGroup, 0, 0, 262142);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    s(composerStartRestartGroup, 0);
                    Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), Dp.m4370constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null);
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor4);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                        composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                    }
                    function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    q(StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_most_stress, composerStartRestartGroup, 0), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1210388395);
                    builder = new AnnotatedString.Builder(0, 1, null);
                    iPushStyle = builder.pushStyle(new SpanStyle(B(analyzeData.getMostStress().getStress(), composerStartRestartGroup, 0), 0.0f, TextUnitKt.getSp(24), companion4.getW700(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 131058, null));
                    try {
                        builder.append(c3d.e(analyzeData.getMostStress().getStress(), null, 1, null));
                        builder.pop(iPushStyle);
                        iPushStyle = builder.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65532, (DefaultConstructorMarker) null));
                        try {
                            builder.append("  ");
                            builder.append(z(i, analyzeData.getMostStress().getStartTimestamp()));
                            builder.pop(iPushStyle);
                            composer2 = composerStartRestartGroup;
                            AnnotatedString annotatedString2 = builder.toAnnotatedString();
                            composer2.endReplaceGroup();
                            TextKt.m1515TextIbK3jfQ(annotatedString2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer2, 0, 0, 262142);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.bol
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return eol.n(i, analyzeData, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit n(int i, AnalyzeData analyzeData, int i2, Composer composer, int i3) {
        m(i, analyzeData, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void o(final int i, final AnalyzeData analyzeData, Composer composer, final int i2) {
        int i3;
        String strStringResource;
        String strD;
        String strStringResource2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-439453396);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(analyzeData) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-439453396, i3, -1, "com.heytap.health.hrv.ui.item.StressPercent (StressStatAnalyzeView.kt:258)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierX0 = skl.x0(IntrinsicKt.height(companion, IntrinsicSize.Max), 0.0f, 0.0f, 3, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierX0);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            if (i == 5) {
                composerStartRestartGroup.startReplaceGroup(2068272322);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_compare_to_last_week, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(2068387425);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_compare_to_last_month, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            q(strStringResource, composerStartRestartGroup, 0);
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            if (analyzeData.getCurrentAvgIncrease() == 0) {
                composerStartRestartGroup.startReplaceGroup(964320603);
                strD = StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_stress_compare_to_equal, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(964446153);
                composerStartRestartGroup.endReplaceGroup();
                strD = c3d.d(Math.abs(analyzeData.getCurrentAvgIncrease()), "%");
            }
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0);
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            TextKt.m1514Text4IGK_g(strD, (Modifier) null, jColorResource, TextUnitKt.getSp(24), (FontStyle) null, companion4.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            int i4 = analyzeData.getCurrentAvgIncrease() > 0 ? com.heytap.health.hrv.R$drawable.health_hrv_ic_up : com.heytap.health.hrv.R$drawable.health_hrv_ic_down;
            if (analyzeData.getCurrentAvgIncrease() == 0 || analyzeData.getCurrentAvgIncrease() == Integer.MIN_VALUE) {
                composerStartRestartGroup.startReplaceGroup(954276820);
            } else {
                composerStartRestartGroup.startReplaceGroup(965207575);
                ImageKt.Image(PainterResources_androidKt.painterResource(i4, composerStartRestartGroup, 0), "", PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 0.0f, 14, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            s(composerStartRestartGroup, 0);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), Dp.m4370constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor4);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            if (i == 5) {
                composerStartRestartGroup.startReplaceGroup(1888717241);
                strStringResource2 = StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_last_week_avg_stress, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1888832344);
                strStringResource2 = StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_last_month_avg_stress, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            q(strStringResource2, composerStartRestartGroup, 0);
            TextKt.m1514Text4IGK_g(c3d.e(analyzeData.getLastStressAvg(), null, 1, null), (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(24), (FontStyle) null, companion4.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.aol
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return eol.p(i, analyzeData, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit p(int i, AnalyzeData analyzeData, int i2, Composer composer, int i3) {
        o(i, analyzeData, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void q(@NotNull final String text, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer composerStartRestartGroup = composer.startRestartGroup(943654669);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(text) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(943654669, i2, -1, "com.heytap.health.hrv.ui.item.SubTitle (StressStatAnalyzeView.kt:453)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(text, (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (14 & i2) | 199680, 0, 131026);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ynl
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return eol.r(text, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit r(String str, int i, Composer composer, int i2) {
        q(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void s(@Nullable Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-487040627);
        if (i == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-487040627, i, -1, "com.heytap.health.hrv.ui.item.VerticalDivider (StressStatAnalyzeView.kt:442)");
            }
            float f = 6;
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(PaddingKt.m558paddingqDBjuR0$default(SizeKt.m608width3ABfNKs(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl((float) 0.33d)), 0.0f, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 5, null), ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_20alpha, composerStartRestartGroup, 0), null, 2, null), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.dol
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return eol.t(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit t(int i, Composer composer, int i2) {
        s(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void u(final AnalyzeData analyzeData, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1248071101);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(analyzeData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1248071101, i2, -1, "com.heytap.health.hrv.ui.item.WorkAndWeekend (StressStatAnalyzeView.kt:143)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierX0 = skl.x0(IntrinsicKt.height(companion, IntrinsicSize.Max), 0.0f, 0.0f, 3, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierX0);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            q(StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_workday_avg_stress, composerStartRestartGroup, 0), composerStartRestartGroup, 0);
            String strE = c3d.e(analyzeData.getWorkDayAvg(), null, 1, null);
            Brush brushB = B(analyzeData.getWorkDayAvg(), composerStartRestartGroup, 0);
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            TextKt.m1514Text4IGK_g(strE, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(brushB, 0.0f, TextUnitKt.getSp(24), companion4.getW700(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33554418, (DefaultConstructorMarker) null), composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            s(composerStartRestartGroup, 0);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), Dp.m4370constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            q(StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_weekend_avg_stress, composerStartRestartGroup, 0), composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(c3d.e(analyzeData.getWeekendAvg(), null, 1, null), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(B(analyzeData.getWeekendAvg(), composerStartRestartGroup, 0), 0.0f, TextUnitKt.getSp(24), companion4.getW700(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33554418, (DefaultConstructorMarker) null), composer2, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.col
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return eol.v(analyzeData, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit v(AnalyzeData analyzeData, int i, Composer composer, int i2) {
        u(analyzeData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ab  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void w(@Nullable LiveData<AnalyzeData> liveData, @Nullable Composer composer, final int i, final int i2) {
        LiveData<AnalyzeData> mutableLiveData;
        int i3;
        final LiveData<AnalyzeData> liveData2;
        AnalyzeData analyzeData;
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1713119485);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                mutableLiveData = liveData;
                if (composerStartRestartGroup.changedInstance(mutableLiveData)) {
                    i4 = 4;
                }
                i3 = i4 | i;
            } else {
                mutableLiveData = liveData;
            }
            i4 = 2;
            i3 = i4 | i;
        } else {
            mutableLiveData = liveData;
            i3 = i;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            liveData2 = mutableLiveData;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    mutableLiveData = new MutableLiveData<>(new AnalyzeData(0, 0, null, null, 0, 0, 0, 0, 0, 511, null));
                    i3 &= -15;
                }
                liveData2 = mutableLiveData;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1713119485, i3, -1, "com.heytap.health.hrv.ui.item.YearAnalyze (StressStatAnalyzeView.kt:463)");
                }
                analyzeData = (AnalyzeData) LiveDataAdapterKt.observeAsState(liveData2, composerStartRestartGroup, i3 & 14).getValue();
                if (analyzeData != null) {
                    composerStartRestartGroup.startReplaceGroup(1554005241);
                } else {
                    composerStartRestartGroup.startReplaceGroup(1554005242);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    float f = 10;
                    Modifier modifierP = dq3.p(PaddingKt.m558paddingqDBjuR0$default(dv0.c(companion), 0.0f, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(20), 5, null));
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion2.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierP);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    q(StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_data_detail_title, composerStartRestartGroup, 0), composerStartRestartGroup, 0);
                    DividerKt.m1316DivideroMI9zvI(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(4), 5, null), ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_10alpha, composerStartRestartGroup, 0), Dp.m4370constructorimpl((float) 0.33d), 0.0f, composerStartRestartGroup, TemplateImageItem.DEFAULT_WIDTH, 8);
                    m(6, analyzeData, composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
                liveData2 = mutableLiveData;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                analyzeData = (AnalyzeData) LiveDataAdapterKt.observeAsState(liveData2, composerStartRestartGroup, i3 & 14).getValue();
                if (analyzeData != null) {
                }
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.wnl
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return eol.x(liveData2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit x(LiveData liveData, int i, int i2, Composer composer, int i3) {
        w(liveData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final String y(long j) {
        String strD = op9.d(j, "MMMdd");
        Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
        return strD;
    }

    public static final String z(int i, long j) {
        return j == 0 ? "" : i == 5 ? A(j) : y(j);
    }
}
