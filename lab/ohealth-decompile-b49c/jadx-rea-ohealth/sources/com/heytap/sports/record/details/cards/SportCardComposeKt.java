package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.StringRes;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.CandleData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.interfaces.datasets.ICandleDataSet;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.HealthCandleStickChart;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.data.HealthCandleDataSet;
import com.heytap.health.core.widget.charts.data.HealthCandleEntry;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.GradientLineChartRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.lib_chart.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.cards.SportCardComposeKt;
import com.heytap.sports.record.details.cards.SportCardComposeKt$LineChartAndroidView$3$1$1;
import com.heytap.sports.record.details.ui.SportHealthLineChart;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.eq3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.wyk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a-\u0010\u0006\u001a\u00020\u00022\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\b\u001a\u00020\u00022\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0007\u001a+\u0010\r\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u000f\u001a\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0097\u0002\u00100\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020'0&2\u0014\b\u0002\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u00002\u0014\b\u0002\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00020\u00002\"\b\u0002\u0010.\u001a\u001c\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u0013\u0018\u00010,2\u001a\b\u0002\u0010/\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00130&H\u0007¢\u0006\u0004\b0\u00101\u001a=\u00107\u001a\u00020\u0002*\u0002022\u0006\u00103\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u00132\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bH\u0007¢\u0006\u0004\b7\u00108\u001a¥\u0002\u0010>\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\"\b\u0002\u0010<\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0:\u0012\u0004\u0012\u00020;\u0018\u0001092\"\b\u0002\u0010=\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0:\u0012\u0004\u0012\u00020;\u0018\u0001092\u0014\b\u0002\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u00002\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00020\u00002\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020'0&2\u001e\u0010.\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00130,2\u0018\u0010/\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00130&H\u0007¢\u0006\u0004\b>\u0010?\u001aÓ\u0001\u0010E\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010@\u001a\u00020\t2\u0006\u0010A\u001a\u00020\t2\u0006\u0010B\u001a\u00020\u001f2\u0006\u0010C\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0014\b\u0002\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u00002\u001c\u0010D\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020\u001f0&2\u001e\u0010.\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00130,2\u0018\u0010/\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00130&H\u0007¢\u0006\u0004\bE\u0010F\u001aÓ\u0001\u0010O\u001a\u00020\u00022\u0006\u0010G\u001a\u00020\t2\b\b\u0002\u0010H\u001a\u00020\u001f2\b\b\u0002\u0010I\u001a\u00020\t2\u0006\u0010J\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010L\u001a\u00020K2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020M0#2\u0014\b\u0002\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u00002\u0014\b\u0002\u0010+\u001a\u000e\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020\u00020\u00002\u001c\u0010D\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020\u001f0&2\u001c\b\u0002\u0010.\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u0013\u0018\u00010&2\u0018\u0010/\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00130&H\u0007¢\u0006\u0004\bO\u0010P\u001aq\u0010V\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010S\u001a\b\u0012\u0004\u0012\u00020R0Q2\u0006\u0010T\u001a\u00020'2\u0006\u0010U\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0018\u0010.\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00130&2\u0018\u0010/\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00130&H\u0007¢\u0006\u0004\bV\u0010W\u001aT\u0010]\u001a\u00020\u001f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0Q2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020R0#2\u0006\u0010Y\u001a\u00020\u001f2!\u0010G\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\bZ\u0012\b\b[\u0012\u0004\b\b(\\\u0012\u0004\u0012\u00020\t0\u0000¢\u0006\u0004\b]\u0010^\u001a\u001d\u0010`\u001a\u00020\u0002*\u00020*2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b`\u0010a\u001a\u0019\u0010c\u001a\u00020\t*\u00020K2\u0006\u0010b\u001a\u00020K¢\u0006\u0004\bc\u0010d¨\u0006e"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", DataCollection.CONTENT, "X", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Z", "", DBHealthReviewPlan.TITLE, "Lkotlin/Function0;", "onClick", "h0", "(ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "y0", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "", "preview", "", "leftText", "leftValue", "leftUnit", "rightText", "rightValue", "rightUnit", "lineColor", "Landroid/graphics/drawable/Drawable;", "fillDrawable", "moveZeroY", "xAxisLabelCount", "", "xAxisMaximum", "granularity", "xCutInterval", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "list", "Lkotlin/Function2;", "", "yAxisMaximum", "checkValue", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "resetView", "Lkotlin/Function3;", "", "xAxisFormatter", "yAxisFormatter", "b0", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILandroid/graphics/drawable/Drawable;ZIFFFLjava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/foundation/layout/RowScope;", "text", "value", DBIndicatorStat.UNIT, "desOnClick", UserInfo.SEX_OTHER, "(Landroidx/compose/foundation/layout/RowScope;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "", "Landroid/util/Pair;", "Lcom/github/mikephil/charting/model/GradientColor;", "gradientColorMap", "fillColorMap", "j0", "(ZILandroid/graphics/drawable/Drawable;ZIFFFLjava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "inMaskColor", "maskColor", "maskHigh", "maskLow", "yAxisMaxMin", "Q", "(IIIFFIFFFLjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "barColor", "barWidth", "barCount", "xLabelCount", "", "duration", "Lcom/heytap/health/core/widget/charts/data/HealthCandleEntry;", "Lcom/heytap/health/core/widget/charts/HealthCandleStickChart;", "I", "(IFIIFJLjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "", "Lcom/heytap/health/core/widget/charts/data/HealthSingleBarEntry;", "barList", "xAxisValues", "yAxisMaxNumber", "r0", "(ZLjava/util/List;[FFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "result", "step", "Lkotlin/ParameterName;", "name", "index", "A0", "(Ljava/util/List;Ljava/util/List;FLkotlin/jvm/functions/Function1;)F", "avg", "B0", "(Lcom/heytap/health/core/widget/charts/HealthLineChart;Ljava/lang/Float;)V", "alpha", "D0", "(JJ)I", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCardCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCardCompose.kt\ncom/heytap/sports/record/details/cards/SportCardComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,893:1\n154#2:894\n154#2:935\n154#2:936\n154#2:977\n154#2:1025\n154#2:1066\n154#2:1067\n154#2:1143\n154#2:1179\n154#2:1227\n154#2:1252\n154#2:1264\n154#2:1265\n154#2:1272\n154#2:1273\n154#2:1292\n154#2:1293\n154#2:1319\n154#2:1320\n154#2:1333\n154#2:1334\n154#2:1341\n164#2:1357\n164#2:1358\n164#2:1359\n68#3,6:895\n74#3:929\n78#3:934\n68#3,6:1031\n74#3:1065\n78#3:1078\n78#4,11:901\n91#4:933\n78#4,11:943\n91#4:975\n78#4,11:984\n91#4:1029\n78#4,11:1037\n91#4:1077\n78#4,11:1103\n91#4:1135\n78#4,11:1150\n78#4,11:1186\n91#4:1231\n91#4:1256\n456#5,8:912\n464#5,3:926\n467#5,3:930\n456#5,8:954\n464#5,3:968\n467#5,3:972\n456#5,8:995\n464#5,3:1009\n467#5,3:1026\n456#5,8:1048\n464#5,3:1062\n467#5,3:1074\n456#5,8:1114\n464#5,3:1128\n467#5,3:1132\n456#5,8:1161\n464#5,3:1175\n456#5,8:1197\n464#5,3:1211\n467#5,3:1228\n467#5,3:1253\n3737#6,6:920\n3737#6,6:962\n3737#6,6:1003\n3737#6,6:1056\n3737#6,6:1122\n3737#6,6:1169\n3737#6,6:1205\n74#7,6:937\n80#7:971\n84#7:976\n74#7,6:1144\n80#7:1178\n84#7:1257\n87#8,6:978\n93#8:1012\n97#8:1030\n87#8,6:1097\n93#8:1131\n97#8:1136\n87#8,6:1180\n93#8:1214\n97#8:1232\n1225#9,6:1013\n1225#9,6:1019\n1225#9,6:1068\n1225#9,6:1079\n1225#9,6:1085\n1225#9,6:1091\n1225#9,6:1137\n1225#9,6:1215\n1225#9,6:1221\n1225#9,6:1258\n1225#9,6:1266\n1225#9,6:1274\n1225#9,6:1280\n1225#9,6:1286\n1225#9,6:1294\n1225#9,6:1300\n1225#9,6:1306\n1225#9,6:1312\n1225#9,6:1321\n1225#9,6:1327\n1225#9,6:1335\n1225#9,6:1342\n1225#9,6:1348\n1099#10:1233\n928#10,6:1234\n928#10,6:1240\n928#10,6:1246\n1#11:1318\n1878#12,3:1354\n*S KotlinDebug\n*F\n+ 1 SportCardCompose.kt\ncom/heytap/sports/record/details/cards/SportCardComposeKt\n*L\n86#1:894\n99#1:935\n101#1:936\n111#1:977\n142#1:1025\n158#1:1066\n159#1:1067\n241#1:1143\n249#1:1179\n278#1:1227\n301#1:1252\n328#1:1264\n329#1:1265\n340#1:1272\n341#1:1273\n447#1:1292\n448#1:1293\n551#1:1319\n552#1:1320\n702#1:1333\n703#1:1334\n715#1:1341\n573#1:1357\n574#1:1358\n615#1:1359\n82#1:895,6\n82#1:929\n82#1:934\n150#1:1031,6\n150#1:1065\n150#1:1078\n82#1:901,11\n82#1:933\n94#1:943,11\n94#1:975\n107#1:984,11\n107#1:1029\n150#1:1037,11\n150#1:1077\n195#1:1103,11\n195#1:1135\n238#1:1150,11\n245#1:1186,11\n245#1:1231\n238#1:1256\n82#1:912,8\n82#1:926,3\n82#1:930,3\n94#1:954,8\n94#1:968,3\n94#1:972,3\n107#1:995,8\n107#1:1009,3\n107#1:1026,3\n150#1:1048,8\n150#1:1062,3\n150#1:1074,3\n195#1:1114,8\n195#1:1128,3\n195#1:1132,3\n238#1:1161,8\n238#1:1175,3\n245#1:1197,8\n245#1:1211,3\n245#1:1228,3\n238#1:1253,3\n82#1:920,6\n94#1:962,6\n107#1:1003,6\n150#1:1056,6\n195#1:1122,6\n238#1:1169,6\n245#1:1205,6\n94#1:937,6\n94#1:971\n94#1:976\n238#1:1144,6\n238#1:1178\n238#1:1257\n107#1:978,6\n107#1:1012\n107#1:1030\n195#1:1097,6\n195#1:1131\n195#1:1136\n245#1:1180,6\n245#1:1214\n245#1:1232\n124#1:1013,6\n139#1:1019,6\n163#1:1068,6\n188#1:1079,6\n189#1:1085,6\n191#1:1091,6\n217#1:1137,6\n262#1:1215,6\n275#1:1221,6\n319#1:1258,6\n330#1:1266,6\n342#1:1274,6\n361#1:1280,6\n440#1:1286,6\n449#1:1294,6\n458#1:1300,6\n534#1:1306,6\n535#1:1312,6\n553#1:1321,6\n561#1:1327,6\n704#1:1335,6\n716#1:1342,6\n724#1:1348,6\n284#1:1233\n285#1:1234,6\n292#1:1240,6\n293#1:1246,6\n780#1:1354,3\n*E\n"})
/* loaded from: classes7.dex */
public final class SportCardComposeKt {

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/sports/record/details/cards/SportCardComposeKt$a", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/components/AxisBase;", "axis", "", "getAxisLabel", "(FLcom/github/mikephil/charting/components/AxisBase;)Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends ValueFormatter {
        public final /* synthetic */ Function2<Integer, Double, String> a;
        public final /* synthetic */ long b;
        public final /* synthetic */ String c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super Integer, ? super Double, String> function2, long j, String str) {
            this.a = function2;
            this.b = j;
            this.c = str;
        }

        public static final String b(String str, int i, double d) {
            if (i != 0) {
                return c3d.h((int) Math.rint((d / 60) / 1000));
            }
            return c3d.h(0) + str;
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getAxisLabel(float value, AxisBase axis) {
            int i = -1;
            if (axis != null) {
                int length = axis.mEntries.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (value == axis.mEntries[i2]) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
            }
            Function2<Integer, Double, String> function2 = this.a;
            if (function2 == null) {
                final String str = this.c;
                function2 = new Function2() { // from class: com.oplus.aiunit.vision.tzj
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SportCardComposeKt.a.b(str, ((Integer) obj).intValue(), ((Double) obj2).doubleValue());
                    }
                };
            }
            return function2.invoke(Integer.valueOf(i), Double.valueOf(value * this.b));
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/sports/record/details/cards/SportCardComposeKt$b", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/components/AxisBase;", "axis", "", "getAxisLabel", "(FLcom/github/mikephil/charting/components/AxisBase;)Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends ValueFormatter {
        public final /* synthetic */ Function2<Integer, Double, String> a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function2<? super Integer, ? super Double, String> function2) {
            this.a = function2;
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getAxisLabel(float value, AxisBase axis) {
            int i = -1;
            if (axis != null) {
                int length = axis.mEntries.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (value == axis.mEntries[i2]) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
            }
            return this.a.invoke(Integer.valueOf(i), Double.valueOf(value));
        }
    }

    public static final float A0(@NotNull List<Integer> list, @NotNull List<HealthSingleBarEntry> result, float f, @NotNull Function1<? super Integer, Integer> barColor) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(barColor, "barColor");
        float fCoerceAtLeast = 0.0f;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            float fIntValue = ((Number) obj).intValue();
            fCoerceAtLeast = RangesKt.coerceAtLeast(fCoerceAtLeast, fIntValue);
            result.add(new HealthSingleBarEntry((i * f) + 5.0f, fIntValue, barColor.invoke(Integer.valueOf(i)).intValue()));
            i = i2;
        }
        return ((int) fCoerceAtLeast) % 2 == 0 ? fCoerceAtLeast : fCoerceAtLeast + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void B0(@NotNull HealthLineChart healthLineChart, @Nullable Float f) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(healthLineChart, "<this>");
        T dataSetByIndex = ((LineData) healthLineChart.getData()).getDataSetByIndex(0);
        LineDataSet lineDataSet = dataSetByIndex instanceof LineDataSet ? (LineDataSet) dataSetByIndex : null;
        if (lineDataSet == null || lineDataSet.getValues().size() <= 0) {
            return;
        }
        float axisMinimum = healthLineChart.getAxisRight().getAxisMinimum();
        Object obj = lineDataSet.getValues().get(0);
        if (lineDataSet.getValues().size() == 1) {
            fFloatValue = ((Entry) lineDataSet.getValues().get(0)).getY();
        } else {
            Object obj2 = lineDataSet.getValues().get(0);
            int size = lineDataSet.getValues().size();
            float f2 = 0.0f;
            int i = 1;
            while (i < size) {
                Entry entry = (Entry) lineDataSet.getValues().get(i);
                if (entry.getY() > ((Entry) obj).getY()) {
                    obj = entry;
                }
                Entry entry2 = (Entry) obj2;
                float x = entry.getX() - entry2.getX();
                float y = entry.getY() + entry2.getY();
                float f3 = 2;
                f2 += (x * (y - (axisMinimum * f3))) / f3;
                i++;
                obj2 = entry;
            }
            List<T> values = lineDataSet.getValues();
            Intrinsics.checkNotNullExpressionValue(values, "getValues(...)");
            float x2 = ((Entry) CollectionsKt.last((List) values)).getX();
            List<T> values2 = lineDataSet.getValues();
            Intrinsics.checkNotNullExpressionValue(values2, "getValues(...)");
            float x3 = (f2 / (x2 - ((Entry) CollectionsKt.first((List) values2)).getX())) + axisMinimum;
            f2b.c("showMaxPointAndAvgLine", "yMin:" + axisMinimum + " calAvg:" + x3 + " avg:" + f);
            fFloatValue = x3;
        }
        int color = lineDataSet.getColor();
        float fA = oth.a(healthLineChart.getContext(), 3.0f);
        YAxis axisRight = healthLineChart.getAxisRight();
        if (f != null) {
            fFloatValue = f.floatValue();
        }
        LimitLine limitLine = new LimitLine(fFloatValue);
        limitLine.setLineColor(color);
        limitLine.setLineWidth(1.0f);
        limitLine.enableDashedLine(fA, fA, 0.0f);
        axisRight.addLimitLine(limitLine);
        LineDataSet lineDataSet2 = new LineDataSet(CollectionsKt.listOf(obj), "");
        lineDataSet2.setAxisDependency(YAxis.AxisDependency.RIGHT);
        lineDataSet2.setCircleRadius(6.0f);
        lineDataSet2.setCircleHoleRadius(5.0f);
        lineDataSet2.setCircleHoleColor(color);
        lineDataSet2.setCircleColor(-1);
        lineDataSet2.setColors(ViewCompat.MEASURED_SIZE_MASK);
        lineDataSet2.setDrawFilled(false);
        lineDataSet2.setDrawCircles(true);
        lineDataSet2.setDrawCircleHole(true);
        lineDataSet2.setDrawValues(false);
        ((LineData) healthLineChart.getData()).getDataSets().add(0, lineDataSet2);
    }

    public static /* synthetic */ void C0(HealthLineChart healthLineChart, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = null;
        }
        B0(healthLineChart, f);
    }

    public static final int D0(long j, long j2) {
        return j2 >= 100 ? (int) j : (int) ((j & 16777215) | (((j2 * 255) / 100) << 24));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0120  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void I(final int i, float f, int i2, final int i3, final float f2, final long j, @NotNull final List<HealthCandleEntry> list, @Nullable Function1<? super Float, Float> function1, @Nullable Function1<? super HealthCandleStickChart, Unit> function12, @NotNull final Function2<? super Float, ? super Float, Float> yAxisMaxMin, @Nullable Function2<? super Integer, ? super Double, String> function2, @NotNull final Function2<? super Integer, ? super Double, String> yAxisFormatter, @Nullable Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        float f3;
        int i8;
        float f4;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        Function1<? super Float, Float> function13;
        Function1<? super HealthCandleStickChart, Unit> function14;
        float f5;
        Iterator<T> it;
        final float f6;
        final Function2<? super Integer, ? super Double, String> function22;
        final Function1<? super HealthCandleStickChart, Unit> function15;
        Composer composer2;
        final Function1<? super HealthCandleStickChart, Unit> function16;
        final Function1<? super Float, Float> function17;
        final float f7;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(yAxisMaxMin, "yAxisMaxMin");
        Intrinsics.checkNotNullParameter(yAxisFormatter, "yAxisFormatter");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1239870423);
        if ((i4 & 6) == 0) {
            i7 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i14 = i6 & 2;
        if (i14 != 0) {
            i7 |= 48;
            f3 = f;
        } else {
            f3 = f;
            if ((i4 & 48) == 0) {
                i7 |= composerStartRestartGroup.changed(f3) ? 32 : 16;
            }
        }
        int i15 = i6 & 4;
        if (i15 == 0) {
            if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                i8 = i2;
                i7 |= composerStartRestartGroup.changed(i8) ? 256 : 128;
            }
            if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
                i7 |= composerStartRestartGroup.changed(i3) ? 2048 : 1024;
            }
            if ((i4 & 24576) != 0) {
                f4 = f2;
                i7 |= composerStartRestartGroup.changed(f4) ? 16384 : 8192;
            } else {
                f4 = f2;
            }
            if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                i7 |= composerStartRestartGroup.changed(j) ? 131072 : 65536;
            }
            if ((i4 & 1572864) == 0) {
                i7 |= composerStartRestartGroup.changedInstance(list) ? 1048576 : 524288;
            }
            i9 = i6 & 128;
            if (i9 == 0) {
                i7 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                i7 |= composerStartRestartGroup.changedInstance(function1) ? 8388608 : 4194304;
            }
            i10 = i6 & 256;
            if (i10 == 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                i7 |= composerStartRestartGroup.changedInstance(function12) ? 67108864 : 33554432;
            }
            if ((i4 & 805306368) == 0) {
                i7 |= composerStartRestartGroup.changedInstance(yAxisMaxMin) ? 536870912 : 268435456;
            }
            i11 = i6 & 1024;
            if (i11 == 0) {
                i13 = i5 | 6;
                i12 = i11;
            } else if ((i5 & 6) == 0) {
                i12 = i11;
                i13 = i5 | (composerStartRestartGroup.changedInstance(function2) ? 4 : 2);
            } else {
                i12 = i11;
                i13 = i5;
            }
            if ((i5 & 48) == 0) {
                i13 |= composerStartRestartGroup.changedInstance(yAxisFormatter) ? 32 : 16;
            }
            int i16 = i13;
            if ((i7 & 306783379) != 306783378 && (i16 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                function16 = function12;
                function22 = function2;
                composer2 = composerStartRestartGroup;
                f7 = f3;
                function17 = function1;
            } else {
                float f8 = i14 == 0 ? 0.5f : f3;
                if (i15 != 0) {
                    i8 = 100;
                }
                if (i9 == 0) {
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.vyj
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Float.valueOf(SportCardComposeKt.J(((Float) obj).floatValue()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    function13 = (Function1) objRememberedValue;
                } else {
                    function13 = function1;
                }
                if (i10 == 0) {
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.xyj
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SportCardComposeKt.K((HealthCandleStickChart) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    function14 = (Function1) objRememberedValue2;
                } else {
                    function14 = function12;
                }
                Function2<? super Integer, ? super Double, String> function23 = i12 == 0 ? null : function2;
                if (ComposerKt.isTraceInProgress()) {
                    f5 = f8;
                } else {
                    f5 = f8;
                    ComposerKt.traceEventStart(-1239870423, i7, i16, "com.heytap.sports.record.details.cards.CandleStickChartAndroidView (SportCardCompose.kt:538)");
                }
                List<HealthCandleEntry> list2 = list;
                it = list2.iterator();
                if (it.hasNext()) {
                    throw new NoSuchElementException();
                }
                float low = ((HealthCandleEntry) it.next()).getLow();
                while (it.hasNext()) {
                    low = Math.min(low, ((HealthCandleEntry) it.next()).getLow());
                    list2 = list2;
                }
                final float fFloatValue = function13.invoke(Float.valueOf(low)).floatValue();
                Iterator it2 = list2.iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                float high = ((HealthCandleEntry) it2.next()).getHigh();
                while (it2.hasNext()) {
                    high = Math.max(high, ((HealthCandleEntry) it2.next()).getHigh());
                    it2 = it2;
                }
                final float fFloatValue2 = function13.invoke(Float.valueOf(high)).floatValue();
                final Function1<? super Float, Float> function18 = function13;
                final int iM2113toArgb8_81llA = ColorKt.m2113toArgb8_81llA(ColorResources_androidKt.colorResource(R$color.lib_core_charts_grid_line, composerStartRestartGroup, 0));
                Function1<? super HealthCandleStickChart, Unit> function19 = function14;
                final int iM2113toArgb8_81llA2 = ColorKt.m2113toArgb8_81llA(ColorResources_androidKt.colorResource(R$color.lib_core_charts_axis_label, composerStartRestartGroup, 0));
                final boolean zA = eq3.a(composerStartRestartGroup, 0);
                final String strStringResource = StringResources_androidKt.stringResource(R$string.sports_minute, composerStartRestartGroup, 0);
                final long j2 = j / i8;
                Function2<? super Integer, ? super Double, String> function24 = function23;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(140)), 0.0f, Dp.m4370constructorimpl(13), Dp.m4370constructorimpl(6), 0.0f, 9, null);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                Composer.Companion companion = Composer.INSTANCE;
                if (objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.yyj
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SportCardComposeKt.L((Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                Function1 function110 = (Function1) objRememberedValue3;
                boolean zChanged = ((i16 & 112) == 32) | ((234881024 & i7) == 67108864) | ((i7 & 896) == 256) | ((57344 & i7) == 16384) | ((458752 & i7) == 131072) | ((i7 & 7168) == 2048) | composerStartRestartGroup.changed(zA) | ((i16 & 14) == 4) | composerStartRestartGroup.changed(strStringResource) | composerStartRestartGroup.changed(j2) | ((1879048192 & i7) == 536870912) | composerStartRestartGroup.changed(fFloatValue) | composerStartRestartGroup.changed(fFloatValue2) | composerStartRestartGroup.changed(iM2113toArgb8_81llA) | composerStartRestartGroup.changed(iM2113toArgb8_81llA2) | composerStartRestartGroup.changedInstance(list) | ((29360128 & i7) == 8388608) | ((i7 & 112) == 32) | ((i7 & 14) == 4);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue4 == companion.getEmpty()) {
                    f6 = f5;
                    final int i17 = i8;
                    function22 = function24;
                    final float f9 = f4;
                    function15 = function19;
                    Function1 function111 = new Function1() { // from class: com.oplus.aiunit.vision.zyj
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SportCardComposeKt.M(function15, yAxisMaxMin, fFloatValue, fFloatValue2, list, i17, f9, j, i3, zA, function22, j2, strStringResource, iM2113toArgb8_81llA, iM2113toArgb8_81llA2, yAxisFormatter, function18, f6, i, (HealthCandleStickChart) obj);
                        }
                    };
                    i8 = i17;
                    function18 = function18;
                    composer2 = composerStartRestartGroup;
                    composer2.updateRememberedValue(function111);
                    objRememberedValue4 = function111;
                } else {
                    function15 = function19;
                    function22 = function24;
                    f6 = f5;
                    composer2 = composerStartRestartGroup;
                }
                AndroidView_androidKt.AndroidView(function110, modifierM558paddingqDBjuR0$default, (Function1) objRememberedValue4, composer2, 54, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function16 = function15;
                function17 = function18;
                f7 = f6;
            }
            final int i18 = i8;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.azj
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SportCardComposeKt.N(i, f7, i18, i3, f2, j, list, function17, function16, yAxisMaxMin, function22, yAxisFormatter, i4, i5, i6, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i7 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        i8 = i2;
        if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
        }
        if ((i4 & 24576) != 0) {
        }
        if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        if ((i4 & 1572864) == 0) {
        }
        i9 = i6 & 128;
        if (i9 == 0) {
        }
        i10 = i6 & 256;
        if (i10 == 0) {
        }
        if ((i4 & 805306368) == 0) {
        }
        i11 = i6 & 1024;
        if (i11 == 0) {
        }
        if ((i5 & 48) == 0) {
        }
        int i162 = i13;
        if ((i7 & 306783379) != 306783378) {
            if (i14 == 0) {
            }
            if (i15 != 0) {
            }
            if (i9 == 0) {
            }
            if (i10 == 0) {
            }
            if (i12 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            List<HealthCandleEntry> list22 = list;
            it = list22.iterator();
            if (it.hasNext()) {
            }
        }
        final int i182 = i8;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final float J(float f) {
        return f;
    }

    public static final Unit K(HealthCandleStickChart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final HealthCandleStickChart L(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HealthCandleStickChart healthCandleStickChart = new HealthCandleStickChart(it);
        healthCandleStickChart.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return healthCandleStickChart;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit M(Function1 function1, Function2 function2, float f, float f2, List list, int i, float f3, long j, int i2, boolean z, Function2 function22, long j2, String str, int i3, int i4, Function2 function23, Function1 function12, float f4, int i5, HealthCandleStickChart it) {
        int i6 = 2;
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        it.setOnTouchListener((ChartTouchListener) null);
        boolean z2 = true;
        it.customOffsetsEnabled(true, false, true, false);
        float f5 = 0.0f;
        it.setOffsets(16.0f, 0.0f, 35.0f, 0.0f);
        it.setGridLineStartPos(BaseYAxisRenderer.LinePosition.WITH_X, 0.0f);
        YAxisRenderer rendererRightYAxis = it.getRendererRightYAxis();
        HealthYAxisRenderer healthYAxisRenderer = rendererRightYAxis instanceof HealthYAxisRenderer ? (HealthYAxisRenderer) rendererRightYAxis : null;
        if (healthYAxisRenderer != null) {
            healthYAxisRenderer.setDrawZeroGridLine(true);
        }
        XAxis xAxis = it.getXAxis();
        xAxis.setAxisMinimum(-0.5f);
        float f6 = i;
        xAxis.setAxisMaximum(0.5f + f6);
        xAxis.setGranularity((f6 * f3) / j);
        xAxis.setLabelCount(i2);
        float f7 = (float) 0.7d;
        xAxis.setGridLineWidth(Dp.m4370constructorimpl(f7));
        float f8 = (float) 3.67d;
        xAxis.setGridDashedLine(new DashPathEffect(new float[]{Dp.m4370constructorimpl(f8), Dp.m4370constructorimpl(f8)}, 0.0f));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawAxisLine(false);
        xAxis.setAvoidFirstLastClipping(true);
        if (z) {
            xAxis.setGridColor(it.getContext().getColor(R$color.lib_core_charts_grid_line_night));
            xAxis.setTextColor(it.getContext().getColor(R$color.lib_core_charts_axis_label_night));
        } else {
            xAxis.setGridColor(it.getContext().getColor(R$color.lib_core_charts_grid_line));
            xAxis.setTextColor(it.getContext().getColor(R$color.lib_core_charts_axis_label));
        }
        xAxis.setValueFormatter(new a(function22, j2, str));
        it.getAxisLeft().setEnabled(false);
        float fFloatValue = ((Number) function2.invoke(Float.valueOf(f), null)).floatValue();
        float fFloatValue2 = ((Number) function2.invoke(null, Float.valueOf(f2))).floatValue();
        YAxis axisRight = it.getAxisRight();
        axisRight.setLabelCount(3, true);
        axisRight.setAxisMinimum(fFloatValue);
        axisRight.setAxisMaximum(fFloatValue2);
        axisRight.setGridColor(i3);
        axisRight.setDrawAxisLine(false);
        axisRight.setGridLineWidth(Dp.m4370constructorimpl(f7));
        axisRight.setTextColor(i4);
        axisRight.setTextSize(TextUnit.m4561getValueimpl(TextUnitKt.getSp(10)));
        if (z) {
            axisRight.setGridColor(it.getContext().getColor(R$color.lib_core_charts_grid_line_night));
            axisRight.setTextColor(it.getContext().getColor(R$color.lib_core_charts_axis_label_night));
        } else {
            axisRight.setGridColor(it.getContext().getColor(R$color.lib_core_charts_grid_line));
            axisRight.setTextColor(it.getContext().getColor(R$color.lib_core_charts_axis_label));
        }
        axisRight.setValueFormatter(new b(function23));
        float f9 = (fFloatValue2 - fFloatValue) * 0.025f;
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        int i7 = 0;
        while (i7 < size) {
            HealthCandleEntry healthCandleEntry = (HealthCandleEntry) list.get(i7);
            float f10 = f5;
            float fFloatValue3 = ((Number) function12.invoke(Float.valueOf(healthCandleEntry.getLow()))).floatValue();
            boolean z3 = z2;
            float fFloatValue4 = ((Number) function12.invoke(Float.valueOf(healthCandleEntry.getHigh()))).floatValue();
            float fAbs = f9 - Math.abs(fFloatValue4 - fFloatValue3);
            if (fAbs > f10) {
                float f11 = fAbs / i6;
                fFloatValue4 += f11;
                fFloatValue3 -= f11;
                if (fFloatValue3 < fFloatValue) {
                    fFloatValue4 += fFloatValue - fFloatValue3;
                    fFloatValue3 = fFloatValue;
                } else if (fFloatValue4 > fFloatValue2) {
                    fFloatValue3 -= fFloatValue4 - fFloatValue2;
                    fFloatValue4 = fFloatValue2;
                }
            }
            arrayList.add(new HealthCandleEntry(healthCandleEntry.getX() / j2, fFloatValue3, fFloatValue4));
            i7++;
            f5 = f10;
            z2 = z3;
            i6 = 2;
        }
        int i8 = z2;
        HealthCandleDataSet healthCandleDataSet = new HealthCandleDataSet(arrayList, "");
        healthCandleDataSet.setBarSpace(1.0f - f4);
        healthCandleDataSet.setDrawIcons(false);
        healthCandleDataSet.setDrawValues(false);
        healthCandleDataSet.setDrawHighlightIndicators(false);
        healthCandleDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        healthCandleDataSet.setShowCandleBar(i8);
        healthCandleDataSet.setShadowColorSameAsCandle(false);
        healthCandleDataSet.setShadowColor(ViewCompat.MEASURED_SIZE_MASK);
        Paint.Style style = Paint.Style.FILL;
        healthCandleDataSet.setIncreasingPaintStyle(style);
        healthCandleDataSet.setDecreasingPaintStyle(style);
        healthCandleDataSet.setColor(i5);
        healthCandleDataSet.setIncreasingColor(i5);
        Unit unit = Unit.INSTANCE;
        ICandleDataSet[] iCandleDataSetArr = new ICandleDataSet[i8];
        iCandleDataSetArr[0] = healthCandleDataSet;
        it.setData(new CandleData(iCandleDataSetArr));
        return Unit.INSTANCE;
    }

    public static final Unit N(int i, float f, int i2, int i3, float f2, long j, List list, Function1 function1, Function1 function12, Function2 function2, Function2 function22, Function2 function23, int i4, int i5, int i6, Composer composer, int i7) {
        I(i, f, i2, i3, f2, j, list, function1, function12, function2, function22, function23, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02d4  */
    /* JADX WARN: Type inference failed for: r1v14, types: [androidx.compose.ui.Modifier] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void O(@NotNull final RowScope rowScope, @NotNull final String text, @NotNull String value, @NotNull String str, @Nullable Function0<Unit> function0, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        final Function0<Unit> function02;
        int i4;
        Function0<Unit> function03;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        Modifier.Companion companion;
        Function0<Unit> function04;
        Modifier.Companion companion2;
        Composer composer2;
        int i5;
        Function0<Unit> function05;
        DefaultConstructorMarker defaultConstructorMarker;
        int i6;
        int i7;
        String str2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        String unit = str;
        Intrinsics.checkNotNullParameter(rowScope, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Composer composerStartRestartGroup = composer.startRestartGroup(-601479649);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(rowScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(text) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(value) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(unit) ? 2048 : 1024;
        }
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 24576) == 0) {
                function02 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function02) ? 16384 : 8192;
            }
            i4 = i3;
            if ((i4 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                function03 = i8 == 0 ? null : function02;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-601479649, i4, -1, "com.heytap.sports.record.details.cards.ChartLabelItem (SportCardCompose.kt:236)");
                }
                Modifier.Companion companion3 = Modifier.INSTANCE;
                float f = 16;
                Modifier modifierWeight$default = RowScope.weight$default(rowScope, PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(companion3, null, false, 3, null), Dp.m4370constructorimpl(f), 0.0f, 0.0f, 0.0f, 14, null), 1.0f, false, 2, null);
                Alignment.Companion companion4 = Alignment.INSTANCE;
                Alignment.Horizontal start = companion4.getStart();
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Arrangement arrangement = Arrangement.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), start, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion5.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWeight$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor);
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion5.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion5.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion5.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.wrapContentWidth$default(companion3, null, false, 3, null), null, false, 3, null), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null);
                Alignment.Vertical centerVertically = companion4.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion5.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor2);
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion5.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion5.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion5.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                long jColorResource = ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_chart_title_color, composerStartRestartGroup, 0);
                long sp = TextUnitKt.getSp(14);
                FontFamily fontFamilyC = wyk.c(0, 1, null);
                composerStartRestartGroup.startReplaceGroup(895304298);
                if (function03 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1809141463);
                    composerStartRestartGroup.endReplaceGroup();
                    companion = companion3;
                    function04 = function03;
                    companion2 = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1809141462);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ?? M234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(companion3, (MutableInteractionSource) objRememberedValue, null, false, null, null, function03, 28, null);
                    companion = companion3;
                    function04 = function03;
                    composerStartRestartGroup.endReplaceGroup();
                    companion2 = M234clickableO2vRcR0$default;
                }
                Modifier.Companion companion6 = companion2 != null ? companion : companion2;
                composerStartRestartGroup.endReplaceGroup();
                TextKt.m1514Text4IGK_g(text, (Modifier) companion6, jColorResource, sp, (FontStyle) null, (FontWeight) null, fontFamilyC, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i4 >> 3) & 14) | ConfigPackage.FRAME_SIZE_4, 0, 130992);
                composer2 = composerStartRestartGroup;
                if (function04 != null) {
                    composer2.startReplaceGroup(1985010236);
                    composer2.endReplaceGroup();
                    function05 = function04;
                    i6 = 4;
                    defaultConstructorMarker = null;
                    i7 = 1;
                    i5 = 0;
                } else {
                    composer2.startReplaceGroup(1985010237);
                    i5 = 0;
                    Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sports_record_info, composer2, 0);
                    Object objRememberedValue2 = composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = InteractionSourceKt.MutableInteractionSource();
                        composer2.updateRememberedValue(objRememberedValue2);
                    }
                    Function0<Unit> function06 = function04;
                    function05 = function06;
                    defaultConstructorMarker = null;
                    Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(ClickableKt.m234clickableO2vRcR0$default(companion, (MutableInteractionSource) objRememberedValue2, null, false, null, null, function06, 28, null), null, false, 3, null);
                    i6 = 4;
                    i7 = 1;
                    ImageKt.Image(painterPainterResource, "", PaddingKt.m558paddingqDBjuR0$default(modifierWrapContentHeight$default, Dp.m4370constructorimpl(4), Dp.m4370constructorimpl(1), Dp.m4370constructorimpl(f), 0.0f, 8, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 120);
                    Unit unit2 = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                }
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.startReplaceGroup(282297935);
                AnnotatedString.Builder builder = new AnnotatedString.Builder(i5, i7, defaultConstructorMarker);
                long sp2 = TextUnitKt.getSp(30);
                int i9 = com.heytap.sports.R$color.sports_record_card_value_text;
                int iPushStyle = builder.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(i9, composer2, i5), sp2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.a(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
                str2 = value;
                try {
                    builder.append(str2);
                    Unit unit3 = Unit.INSTANCE;
                    builder.pop(iPushStyle);
                    iPushStyle = builder.pushStyle(new SpanStyle(0L, TextUnitKt.getSp(7), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65533, (DefaultConstructorMarker) null));
                    try {
                        builder.append(" ");
                        builder.pop(iPushStyle);
                        iPushStyle = builder.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(i9, composer2, i5), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.e(i5, i7, defaultConstructorMarker), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
                        unit = str;
                        try {
                            builder.append(unit);
                            builder.pop(iPushStyle);
                            AnnotatedString annotatedString = builder.toAnnotatedString();
                            composer2.endReplaceGroup();
                            TextKt.m1515TextIbK3jfQ(annotatedString, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(i6), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer2, 48, 0, 262140);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function02 = function05;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                str2 = value;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                final String str3 = unit;
                final String str4 = str2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.uyj
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SportCardComposeKt.P(rowScope, text, str4, str3, function02, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 24576;
        function02 = function0;
        i4 = i3;
        if ((i4 & 9363) == 9362) {
            if (i8 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Modifier.Companion companion32 = Modifier.INSTANCE;
            float f2 = 16;
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScope, PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(companion32, null, false, 3, null), Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null), 1.0f, false, 2, null);
            Alignment.Companion companion42 = Alignment.INSTANCE;
            Alignment.Horizontal start2 = companion42.getStart();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement2 = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement2.getTop(), start2, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion52 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor3 = companion52.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierWeight$default2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion52.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap3, companion52.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion52.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.wrapContentWidth$default(companion32, null, false, 3, null), null, false, 3, null), 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null);
                Alignment.Vertical centerVertically2 = companion42.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically2, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor22 = companion52.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy2, companion52.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion52.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion52.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting()) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    long jColorResource2 = ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_chart_title_color, composerStartRestartGroup, 0);
                    long sp3 = TextUnitKt.getSp(14);
                    FontFamily fontFamilyC2 = wyk.c(0, 1, null);
                    composerStartRestartGroup.startReplaceGroup(895304298);
                    if (function03 != null) {
                    }
                    if (companion2 != null) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    TextKt.m1514Text4IGK_g(text, (Modifier) companion6, jColorResource2, sp3, (FontStyle) null, (FontWeight) null, fontFamilyC2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i4 >> 3) & 14) | ConfigPackage.FRAME_SIZE_4, 0, 130992);
                    composer2 = composerStartRestartGroup;
                    if (function04 != null) {
                    }
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    composer2.startReplaceGroup(282297935);
                    AnnotatedString.Builder builder2 = new AnnotatedString.Builder(i5, i7, defaultConstructorMarker);
                    long sp22 = TextUnitKt.getSp(30);
                    int i92 = com.heytap.sports.R$color.sports_record_card_value_text;
                    int iPushStyle2 = builder2.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(i92, composer2, i5), sp22, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.a(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
                    str2 = value;
                    builder2.append(str2);
                    Unit unit32 = Unit.INSTANCE;
                    builder2.pop(iPushStyle2);
                    iPushStyle2 = builder2.pushStyle(new SpanStyle(0L, TextUnitKt.getSp(7), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65533, (DefaultConstructorMarker) null));
                    builder2.append(" ");
                    builder2.pop(iPushStyle2);
                    iPushStyle2 = builder2.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(i92, composer2, i5), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.e(i5, i7, defaultConstructorMarker), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
                    unit = str;
                    builder2.append(unit);
                    builder2.pop(iPushStyle2);
                    AnnotatedString annotatedString2 = builder2.toAnnotatedString();
                    composer2.endReplaceGroup();
                    TextKt.m1515TextIbK3jfQ(annotatedString2, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(i6), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer2, 48, 0, 262140);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    function02 = function05;
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit P(RowScope rowScope, String str, String str2, String str3, Function0 function0, int i, int i2, Composer composer, int i3) {
        O(rowScope, str, str2, str3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void Q(final int i, final int i2, final int i3, final float f, final float f2, final int i4, final float f3, final float f4, final float f5, @NotNull final List<TimeStampedData> list, @Nullable Function1<? super Float, Float> function1, @NotNull final Function2<? super Float, ? super Float, Float> yAxisMaxMin, @NotNull final Function3<? super Integer, ? super Double, ? super Double, String> xAxisFormatter, @NotNull final Function2<? super Integer, ? super Double, String> yAxisFormatter, @Nullable Composer composer, final int i5, final int i6, final int i7) {
        int i8;
        int i9;
        int i10;
        float f6;
        int i11;
        int i12;
        Function1<? super Float, Float> function12;
        Function1<? super Float, Float> function13;
        Composer composer2;
        final Function1<? super Float, Float> function14;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(yAxisMaxMin, "yAxisMaxMin");
        Intrinsics.checkNotNullParameter(xAxisFormatter, "xAxisFormatter");
        Intrinsics.checkNotNullParameter(yAxisFormatter, "yAxisFormatter");
        Composer composerStartRestartGroup = composer.startRestartGroup(1907647231);
        if ((i5 & 6) == 0) {
            i8 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i5;
        } else {
            i8 = i5;
        }
        if ((i5 & 48) == 0) {
            i9 = i2;
            i8 |= composerStartRestartGroup.changed(i9) ? 32 : 16;
        } else {
            i9 = i2;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i10 = i3;
            i8 |= composerStartRestartGroup.changed(i10) ? 256 : 128;
        } else {
            i10 = i3;
        }
        if ((i5 & ConfigPackage.FRAME_SIZE_4) == 0) {
            f6 = f;
            i8 |= composerStartRestartGroup.changed(f6) ? 2048 : 1024;
        } else {
            f6 = f;
        }
        if ((i5 & 24576) == 0) {
            i8 |= composerStartRestartGroup.changed(f2) ? 16384 : 8192;
        }
        if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i8 |= composerStartRestartGroup.changed(i4) ? 131072 : 65536;
        }
        if ((i5 & 1572864) == 0) {
            i8 |= composerStartRestartGroup.changed(f3) ? 1048576 : 524288;
        }
        if ((i5 & 12582912) == 0) {
            i8 |= composerStartRestartGroup.changed(f4) ? 8388608 : 4194304;
        }
        if ((i5 & 100663296) == 0) {
            i8 |= composerStartRestartGroup.changed(f5) ? 67108864 : 33554432;
        }
        if ((i5 & 805306368) == 0) {
            i8 |= composerStartRestartGroup.changedInstance(list) ? 536870912 : 268435456;
        }
        int i13 = i7 & 1024;
        if (i13 != 0) {
            i12 = i6 | 6;
            i11 = i13;
        } else if ((i6 & 6) == 0) {
            i11 = i13;
            i12 = i6 | (composerStartRestartGroup.changedInstance(function1) ? 4 : 2);
        } else {
            i11 = i13;
            i12 = i6;
        }
        if ((i6 & 48) == 0) {
            i12 |= composerStartRestartGroup.changedInstance(yAxisMaxMin) ? 32 : 16;
        }
        if ((i6 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i12 |= composerStartRestartGroup.changedInstance(xAxisFormatter) ? 256 : 128;
        }
        if ((i6 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i12 |= composerStartRestartGroup.changedInstance(yAxisFormatter) ? 2048 : 1024;
        }
        int i14 = i12;
        if ((i8 & 306783379) == 306783378 && (i14 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            function14 = function1;
            composer2 = composerStartRestartGroup;
        } else {
            if (i11 != 0) {
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.nzj
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Float.valueOf(SportCardComposeKt.R(((Float) obj).floatValue()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function12 = (Function1) objRememberedValue;
            } else {
                function12 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                function13 = function12;
                ComposerKt.traceEventStart(1907647231, i8, i14, "com.heytap.sports.record.details.cards.HeartRateChart (SportCardCompose.kt:443)");
            } else {
                function13 = function12;
            }
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(140)), 0.0f, Dp.m4370constructorimpl(13), Dp.m4370constructorimpl(6), 0.0f, 9, null);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ozj
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SportCardComposeKt.S((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function15 = (Function1) objRememberedValue2;
            boolean zChangedInstance = ((i8 & 896) == 256) | ((i8 & 7168) == 2048) | ((57344 & i8) == 16384) | ((i8 & 14) == 4) | ((i8 & 112) == 32) | ((i14 & 7168) == 2048) | ((i14 & 896) == 256) | composerStartRestartGroup.changedInstance(list) | ((458752 & i8) == 131072) | ((3670016 & i8) == 1048576) | ((29360128 & i8) == 8388608) | ((234881024 & i8) == 67108864) | ((i14 & 14) == 4) | ((i14 & 112) == 32);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                composer2 = composerStartRestartGroup;
                final int i15 = i9;
                final float f7 = f6;
                final int i16 = i10;
                function14 = function13;
                Function1 function16 = new Function1() { // from class: com.oplus.aiunit.vision.pzj
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SportCardComposeKt.T(i16, f7, f2, i, i15, list, i4, f3, f4, f5, function14, yAxisMaxMin, yAxisFormatter, xAxisFormatter, (SportHealthLineChart) obj);
                    }
                };
                composer2.updateRememberedValue(function16);
                objRememberedValue3 = function16;
            } else {
                function14 = function13;
                composer2 = composerStartRestartGroup;
            }
            AndroidView_androidKt.AndroidView(function15, modifierM558paddingqDBjuR0$default, (Function1) objRememberedValue3, composer2, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.qzj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportCardComposeKt.W(i, i2, i3, f, f2, i4, f3, f4, f5, list, function14, yAxisMaxMin, xAxisFormatter, yAxisFormatter, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float R(float f) {
        return f;
    }

    public static final SportHealthLineChart S(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SportHealthLineChart sportHealthLineChart = new SportHealthLineChart(it);
        sportHealthLineChart.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        sportHealthLineChart.setOnTouchListener((ChartTouchListener) null);
        return sportHealthLineChart;
    }

    public static final Unit T(int i, float f, float f2, int i2, int i3, List list, int i4, float f3, float f4, float f5, Function1 function1, Function2 function2, final Function2 function22, final Function3 function3, final SportHealthLineChart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("LineChartAndroidView", "HealthLineChart:w=" + it.getWidth() + " h=" + it.getHeight());
        it.setMarkColor(i);
        it.setMaskHigh(f);
        it.setMaskLow(f2);
        it.setYAxisMinimum(0.0f);
        it.setYAxisLabelCount(2);
        it.setShowYAxisStartLine(true);
        it.setFillDrawable(null);
        it.setLineColor(i2);
        it.setInMaskColor(i3);
        it.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.fzj
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i5, double d) {
                return SportCardComposeKt.U(function22, i5, d);
            }
        });
        it.setExtraTopOffset(20.0f);
        it.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.gzj
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i5, double d) {
                return SportCardComposeKt.V(function3, it, i5, d);
            }
        });
        it.setXAxisMinimum(0.0f);
        it.setXAxisTimeUnit(TimeUnit.SECOND);
        it.setXCutInterval(300.0f);
        List list2 = list;
        if (!list2.isEmpty()) {
            it.setXAxisLabelCount(i4);
            it.setXAxisMaximum(f3);
            XAxis xAxis = it.getXAxis();
            if (xAxis != null) {
                xAxis.setGranularity(f4);
            }
            it.setXCutInterval(f5);
        }
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        float fFloatValue = Float.MAX_VALUE;
        float fFloatValue2 = -3.4028235E38f;
        for (int i5 = 0; i5 < size; i5++) {
            float fFloatValue3 = ((Number) function1.invoke(Float.valueOf(((TimeStampedData) list.get(i5)).getY()))).floatValue();
            ((TimeStampedData) list.get(i5)).setY(fFloatValue3);
            if (fFloatValue3 > fFloatValue2) {
                fFloatValue2 = fFloatValue3;
            }
            if (fFloatValue3 < fFloatValue) {
                fFloatValue = fFloatValue3;
            }
        }
        list.removeAll(arrayList);
        if (fFloatValue2 == -3.4028235E38f) {
            fFloatValue2 = ((Number) function1.invoke(Float.valueOf(100.0f))).floatValue();
        }
        if (fFloatValue == Float.MAX_VALUE) {
            fFloatValue = ((Number) function1.invoke(Float.valueOf(0.0f))).floatValue();
        }
        if (fFloatValue2 == fFloatValue) {
            float f6 = 10;
            it.setYAxisMaximum(((Number) function2.invoke(null, Float.valueOf(fFloatValue2 + f6))).floatValue());
            it.setYAxisMinimum(((Number) function2.invoke(Float.valueOf(fFloatValue - f6), null)).floatValue());
        } else {
            it.setYAxisMaximum(((Number) function2.invoke(null, Float.valueOf(fFloatValue2))).floatValue());
            it.setYAxisMinimum(((Number) function2.invoke(Float.valueOf(fFloatValue), null)).floatValue());
        }
        it.setData((List<? extends TimeStampedData>) list);
        return Unit.INSTANCE;
    }

    public static final String U(Function2 function2, int i, double d) {
        return (String) function2.invoke(Integer.valueOf(i), Double.valueOf(d));
    }

    public static final String V(Function3 function3, SportHealthLineChart sportHealthLineChart, int i, double d) {
        return (String) function3.invoke(Integer.valueOf(i), Double.valueOf(d), Double.valueOf(sportHealthLineChart.getXAxisTimeUnit().getUnit()));
    }

    public static final Unit W(int i, int i2, int i3, float f, float f2, int i4, float f3, float f4, float f5, List list, Function1 function1, Function2 function2, Function3 function3, Function2 function22, int i5, int i6, int i7, Composer composer, int i8) {
        Q(i, i2, i3, f, f2, i4, f3, f4, f5, list, function1, function2, function3, function22, composer, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), RecomposeScopeImplKt.updateChangedFlags(i6), i7);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void X(@NotNull final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(1231663879);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(content) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1231663879, i2, -1, "com.heytap.sports.record.details.cards.LayoutCardRoot (SportCardCompose.kt:80)");
            }
            float f = 16;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(12), Dp.m4370constructorimpl(f), 0.0f, 8, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Z(content, composerStartRestartGroup, i2 & 14);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lyj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportCardComposeKt.Y(content, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit Y(Function3 function3, int i, Composer composer, int i2) {
        X(function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void Z(@NotNull final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(1603157713);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(content) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1603157713, i2, -1, "com.heytap.sports.record.details.cards.LayoutCardRootColumn (SportCardCompose.kt:92)");
            }
            float f = 14;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_detail_card, composerStartRestartGroup, 0), RoundedCornerShapeKt.m824RoundedCornerShapea9UjIt4(Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f))), 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(20), 7, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            content.invoke(ColumnScopeInstance.INSTANCE, composerStartRestartGroup, Integer.valueOf(((i2 << 3) & 112) | 6));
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.hzj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportCardComposeKt.a0(content, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit a0(Function3 function3, int i, Composer composer, int i2) {
        Z(function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void b0(boolean z, @NotNull final String leftText, @NotNull final String leftValue, @NotNull final String leftUnit, @NotNull final String rightText, @NotNull final String rightValue, @NotNull final String rightUnit, final int i, @NotNull final Drawable fillDrawable, boolean z2, final int i2, final float f, final float f2, final float f3, @NotNull final List<TimeStampedData> list, @NotNull final Function2<? super Float, ? super Float, float[]> yAxisMaximum, @Nullable Function1<? super Float, Float> function1, @Nullable Function1<? super HealthLineChart, Unit> function12, @Nullable Function3<? super Integer, ? super Double, ? super Double, String> function3, @Nullable Function2<? super Integer, ? super Double, String> function2, @Nullable Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        Function1<? super Float, Float> function13;
        Function1<? super HealthLineChart, Unit> function14;
        Function2<? super Integer, ? super Double, String> function22;
        Function3<? super Integer, ? super Double, ? super Double, String> function32;
        final boolean z3;
        final boolean z4;
        final Function1<? super Float, Float> function15;
        final Function1<? super HealthLineChart, Unit> function16;
        final Function2<? super Integer, ? super Double, String> function23;
        final Function3<? super Integer, ? super Double, ? super Double, String> function33;
        Intrinsics.checkNotNullParameter(leftText, "leftText");
        Intrinsics.checkNotNullParameter(leftValue, "leftValue");
        Intrinsics.checkNotNullParameter(leftUnit, "leftUnit");
        Intrinsics.checkNotNullParameter(rightText, "rightText");
        Intrinsics.checkNotNullParameter(rightValue, "rightValue");
        Intrinsics.checkNotNullParameter(rightUnit, "rightUnit");
        Intrinsics.checkNotNullParameter(fillDrawable, "fillDrawable");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(yAxisMaximum, "yAxisMaximum");
        Composer composerStartRestartGroup = composer.startRestartGroup(-848470168);
        int i10 = i5 & 1;
        if (i10 != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = i3 | (composerStartRestartGroup.changed(z) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= composerStartRestartGroup.changed(leftText) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= composerStartRestartGroup.changed(leftValue) ? 256 : 128;
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i6 |= composerStartRestartGroup.changed(leftUnit) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i6 |= composerStartRestartGroup.changed(rightText) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i6 |= composerStartRestartGroup.changed(rightValue) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i6 |= composerStartRestartGroup.changed(rightUnit) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i7 = 1572864;
            i6 |= composerStartRestartGroup.changed(i) ? 8388608 : 4194304;
        } else {
            i7 = 1572864;
        }
        if ((i3 & 100663296) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(fillDrawable) ? 67108864 : 33554432;
        }
        int i11 = i5 & 512;
        if (i11 != 0) {
            i6 |= 805306368;
        } else if ((i3 & 805306368) == 0) {
            i6 |= composerStartRestartGroup.changed(z2) ? 536870912 : 268435456;
        }
        int i12 = i6;
        if ((i4 & 6) == 0) {
            i8 = i4 | (composerStartRestartGroup.changed(i2) ? 4 : 2);
        } else {
            i8 = i4;
        }
        if ((i4 & 48) == 0) {
            i8 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i8 |= composerStartRestartGroup.changed(f2) ? 256 : 128;
        }
        if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i8 |= composerStartRestartGroup.changed(f3) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i8 |= composerStartRestartGroup.changedInstance(list) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i8 |= composerStartRestartGroup.changedInstance(yAxisMaximum) ? 131072 : 65536;
        }
        int i13 = i5 & 65536;
        if (i13 != 0) {
            i8 |= i7;
            i9 = i13;
        } else {
            i9 = i13;
            if ((i4 & i7) == 0) {
                i8 |= composerStartRestartGroup.changedInstance(function1) ? 1048576 : 524288;
            }
        }
        int i14 = i5 & 131072;
        if (i14 != 0) {
            i8 |= 12582912;
        } else if ((i4 & 12582912) == 0) {
            i8 |= composerStartRestartGroup.changedInstance(function12) ? 8388608 : 4194304;
        }
        int i15 = i5 & 262144;
        if (i15 != 0) {
            i8 |= 100663296;
        } else if ((i4 & 100663296) == 0) {
            i8 |= composerStartRestartGroup.changedInstance(function3) ? 67108864 : 33554432;
        }
        int i16 = i5 & 524288;
        if (i16 != 0) {
            i8 |= 805306368;
        } else if ((i4 & 805306368) == 0) {
            i8 |= composerStartRestartGroup.changedInstance(function2) ? 536870912 : 268435456;
        }
        int i17 = i8;
        if ((i12 & 306783379) == 306783378 && (306783379 & i17) == 306783378 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            z3 = z;
            z4 = z2;
            function15 = function1;
            function16 = function12;
            function33 = function3;
            function23 = function2;
        } else {
            boolean z5 = i10 != 0 ? false : z;
            boolean z6 = i11 != 0 ? false : z2;
            if (i9 != 0) {
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.rzj
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Float.valueOf(SportCardComposeKt.c0(((Float) obj).floatValue()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function13 = (Function1) objRememberedValue;
            } else {
                function13 = function1;
            }
            if (i14 != 0) {
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.szj
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SportCardComposeKt.d0((HealthLineChart) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                function14 = (Function1) objRememberedValue2;
            } else {
                function14 = function12;
            }
            Function3<? super Integer, ? super Double, ? super Double, String> function34 = i15 != 0 ? null : function3;
            if (i16 != 0) {
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function2() { // from class: com.oplus.aiunit.vision.myj
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SportCardComposeKt.e0(((Integer) obj).intValue(), ((Double) obj2).doubleValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                function22 = (Function2) objRememberedValue3;
            } else {
                function22 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-848470168, i12, i17, "com.heytap.sports.record.details.cards.LayoutChart (SportCardCompose.kt:193)");
            }
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            O(rowScopeInstance, leftText, leftValue, leftUnit, null, composerStartRestartGroup, 6 | (i12 & 112) | (i12 & 896) | (i12 & 7168), 8);
            int i18 = i12 >> 9;
            O(rowScopeInstance, rightText, rightValue, rightUnit, null, composerStartRestartGroup, 6 | (i18 & 112) | (i18 & 896) | (i18 & 7168), 8);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            final String strStringResource = StringResources_androidKt.stringResource(R$string.sports_minute, composerStartRestartGroup, 0);
            if (function34 == null) {
                composerStartRestartGroup.startReplaceGroup(-890738952);
                boolean zChanged = composerStartRestartGroup.changed(strStringResource);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function3() { // from class: com.oplus.aiunit.vision.nyj
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return SportCardComposeKt.f0(strStringResource, ((Integer) obj).intValue(), ((Double) obj2).doubleValue(), ((Double) obj3).doubleValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                function32 = (Function3) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(664002588);
                composerStartRestartGroup.endReplaceGroup();
                function32 = function34;
            }
            int i19 = i12 >> 18;
            int i20 = (i12 & 14) | (i19 & 112) | (i19 & 896) | (i19 & 7168);
            int i21 = i17 << 12;
            Function2<? super Integer, ? super Double, String> function24 = function22;
            boolean z7 = z6;
            Function1<? super HealthLineChart, Unit> function17 = function14;
            Function1<? super Float, Float> function18 = function13;
            boolean z8 = z5;
            j0(z8, i, fillDrawable, z7, i2, f, f2, f3, list, null, null, function18, function17, yAxisMaximum, function32, function24, composerStartRestartGroup, i20 | (57344 & i21) | (458752 & i21) | (3670016 & i21) | (29360128 & i21) | (i21 & 234881024), ((i17 >> 15) & 1008) | ((i17 >> 6) & 7168) | ((i17 >> 12) & 458752), 1536);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z3 = z8;
            z4 = z7;
            function15 = function18;
            function16 = function17;
            function23 = function24;
            function33 = function34;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.oyj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportCardComposeKt.g0(z3, leftText, leftValue, leftUnit, rightText, rightValue, rightUnit, i, fillDrawable, z4, i2, f, f2, f3, list, yAxisMaximum, function15, function16, function33, function23, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float c0(float f) {
        return f;
    }

    public static final Unit d0(HealthLineChart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final String e0(int i, double d) {
        return c3d.h((int) d);
    }

    public static final String f0(String str, int i, double d, double d2) {
        int i2 = (int) ((d * d2) / 60000);
        if (i != 0) {
            return String.valueOf(i2);
        }
        return i2 + str;
    }

    public static final Unit g0(boolean z, String str, String str2, String str3, String str4, String str5, String str6, int i, Drawable drawable, boolean z2, int i2, float f, float f2, float f3, List list, Function2 function2, Function1 function1, Function1 function12, Function3 function3, Function2 function22, int i3, int i4, int i5, Composer composer, int i6) {
        b0(z, str, str2, str3, str4, str5, str6, i, drawable, z2, i2, f, f2, f3, list, function2, function1, function12, function3, function22, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v8, types: [androidx.compose.ui.Modifier] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h0(@StringRes final int i, @Nullable Function0<Unit> function0, @Nullable Composer composer, final int i2, final int i3) {
        int i4;
        final Function0<Unit> function02;
        Function0<Unit> function03;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composer2;
        int i5;
        Modifier.Companion companion;
        Function0<Unit> function04;
        Modifier.Companion companion2;
        Function0<Unit> function05;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1727152738);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i3 & 2;
        if (i6 == 0) {
            if ((i2 & 48) == 0) {
                function02 = function0;
                i4 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
            }
            if ((i4 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                function03 = i6 == 0 ? null : function02;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1727152738, i4, -1, "com.heytap.sports.record.details.cards.LayoutTitle (SportCardCompose.kt:105)");
                }
                Modifier.Companion companion3 = Modifier.INSTANCE;
                float f = 16;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion3, 0.0f, 1, null), null, false, 3, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), 0.0f, 8, null);
                Alignment.Companion companion4 = Alignment.INSTANCE;
                Alignment.Vertical centerVertically = companion4.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion5.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor);
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion5.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion5.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion5.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                String strStringResource = StringResources_androidKt.stringResource(i, composerStartRestartGroup, i4 & 14);
                long jColorResource = ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_card_title, composerStartRestartGroup, 0);
                int iM4313getVisiblegIe3tQ8 = TextOverflow.INSTANCE.m4313getVisiblegIe3tQ8();
                long sp = TextUnitKt.getSp(14);
                FontFamily fontFamilyC = wyk.c(0, 1, null);
                composerStartRestartGroup.startReplaceGroup(-1061488102);
                if (function03 != null) {
                    composerStartRestartGroup.startReplaceGroup(677826056);
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                    companion = companion3;
                    function04 = function03;
                    i5 = 3;
                    companion2 = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(677826057);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composer2 = composerStartRestartGroup;
                    i5 = 3;
                    ?? M234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(companion3, (MutableInteractionSource) objRememberedValue, null, false, null, null, function03, 28, null);
                    companion = companion3;
                    function04 = function03;
                    composer2.endReplaceGroup();
                    companion2 = M234clickableO2vRcR0$default;
                }
                if (companion2 == null) {
                    companion2 = companion;
                }
                composer2.endReplaceGroup();
                Composer composer3 = composer2;
                TextKt.m1514Text4IGK_g(strStringResource, rowScopeInstance.weight(SizeKt.wrapContentHeight$default(SizeKt.wrapContentWidth$default(companion2, companion4.getStart(), false, 2, null), null, false, i5, null), 1.0f, false), jColorResource, sp, (FontStyle) null, (FontWeight) null, fontFamilyC, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM4313getVisiblegIe3tQ8, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 48, 128944);
                composerStartRestartGroup = composer3;
                if (function04 != null) {
                    composerStartRestartGroup.startReplaceGroup(1454022886);
                    composerStartRestartGroup.endReplaceGroup();
                    function05 = function04;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1454022887);
                    Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sports_record_info, composerStartRestartGroup, 0);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    function05 = function04;
                    ImageKt.Image(painterPainterResource, "", PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(ClickableKt.m234clickableO2vRcR0$default(companion, (MutableInteractionSource) objRememberedValue2, null, false, null, null, function05, 28, null), null, false, 3, null), Dp.m4370constructorimpl(4), Dp.m4370constructorimpl(1), Dp.m4370constructorimpl(f), 0.0f, 8, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function02 = function05;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.wyj
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SportCardComposeKt.i0(i, function02, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i4 |= 48;
        function02 = function0;
        if ((i4 & 19) == 18) {
            if (i6 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Modifier.Companion companion32 = Modifier.INSTANCE;
            float f2 = 16;
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion32, 0.0f, 1, null), null, false, 3, null), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2), 0.0f, 8, null);
            Alignment.Companion companion42 = Alignment.INSTANCE;
            Alignment.Vertical centerVertically2 = companion42.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion52 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor2 = companion52.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy2, companion52.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion52.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion52.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                String strStringResource2 = StringResources_androidKt.stringResource(i, composerStartRestartGroup, i4 & 14);
                long jColorResource2 = ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_card_title, composerStartRestartGroup, 0);
                int iM4313getVisiblegIe3tQ82 = TextOverflow.INSTANCE.m4313getVisiblegIe3tQ8();
                long sp2 = TextUnitKt.getSp(14);
                FontFamily fontFamilyC2 = wyk.c(0, 1, null);
                composerStartRestartGroup.startReplaceGroup(-1061488102);
                if (function03 != null) {
                }
                if (companion2 == null) {
                }
                composer2.endReplaceGroup();
                Composer composer32 = composer2;
                TextKt.m1514Text4IGK_g(strStringResource2, rowScopeInstance2.weight(SizeKt.wrapContentHeight$default(SizeKt.wrapContentWidth$default(companion2, companion42.getStart(), false, 2, null), null, false, i5, null), 1.0f, false), jColorResource2, sp2, (FontStyle) null, (FontWeight) null, fontFamilyC2, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM4313getVisiblegIe3tQ82, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer32, ConfigPackage.FRAME_SIZE_4, 48, 128944);
                composerStartRestartGroup = composer32;
                if (function04 != null) {
                }
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
                function02 = function05;
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit i0(int i, Function0 function0, int i2, int i3, Composer composer, int i4) {
        h0(i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:225:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0156  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j0(boolean z, final int i, @NotNull final Drawable fillDrawable, final boolean z2, final int i2, final float f, final float f2, final float f3, @NotNull final List<TimeStampedData> list, @Nullable Map<Pair<Float, Float>, ? extends GradientColor> map, @Nullable Map<Pair<Float, Float>, ? extends GradientColor> map2, @Nullable Function1<? super Float, Float> function1, @NotNull final Function1<? super HealthLineChart, Unit> resetView, @NotNull final Function2<? super Float, ? super Float, float[]> yAxisMaximum, @NotNull final Function3<? super Integer, ? super Double, ? super Double, String> xAxisFormatter, @NotNull final Function2<? super Integer, ? super Double, String> yAxisFormatter, @Nullable Composer composer, final int i3, final int i4, final int i5) {
        boolean z3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z4;
        Function1<? super Float, Float> function12;
        Function1<? super Float, Float> function13;
        Map<Pair<Float, Float>, ? extends GradientColor> map3;
        Map<Pair<Float, Float>, ? extends GradientColor> map4;
        Composer composer2;
        Function1<? super Float, Float> function14;
        final Function1<? super Float, Float> function15;
        final Map<Pair<Float, Float>, ? extends GradientColor> map5;
        final boolean z5;
        final Map<Pair<Float, Float>, ? extends GradientColor> map6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(fillDrawable, "fillDrawable");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(resetView, "resetView");
        Intrinsics.checkNotNullParameter(yAxisMaximum, "yAxisMaximum");
        Intrinsics.checkNotNullParameter(xAxisFormatter, "xAxisFormatter");
        Intrinsics.checkNotNullParameter(yAxisFormatter, "yAxisFormatter");
        Composer composerStartRestartGroup = composer.startRestartGroup(1742290938);
        int i14 = i5 & 1;
        if (i14 != 0) {
            i6 = i3 | 6;
            z3 = z;
        } else if ((i3 & 6) == 0) {
            z3 = z;
            i6 = (composerStartRestartGroup.changed(z3) ? 4 : 2) | i3;
        } else {
            z3 = z;
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(fillDrawable) ? 256 : 128;
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i6 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i7 = i2;
            i6 |= composerStartRestartGroup.changed(i7) ? 16384 : 8192;
        } else {
            i7 = i2;
        }
        if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i6 |= composerStartRestartGroup.changed(f) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i6 |= composerStartRestartGroup.changed(f2) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i6 |= composerStartRestartGroup.changed(f3) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(list) ? 67108864 : 33554432;
        }
        int i15 = i5 & 512;
        if (i15 != 0) {
            i6 |= 805306368;
        } else {
            if ((i3 & 805306368) == 0) {
                i8 = i15;
                i6 |= composerStartRestartGroup.changedInstance(map) ? 536870912 : 268435456;
            }
            i9 = i5 & 1024;
            if (i9 == 0) {
                i11 = i4 | 6;
                i10 = i9;
            } else if ((i4 & 6) == 0) {
                i10 = i9;
                i11 = i4 | (composerStartRestartGroup.changedInstance(map2) ? 4 : 2);
            } else {
                i10 = i9;
                i11 = i4;
            }
            i12 = i5 & 2048;
            if (i12 != 0) {
                if ((i4 & 48) == 0) {
                    i13 = i12;
                    i11 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
                }
                if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    i11 |= composerStartRestartGroup.changedInstance(resetView) ? 256 : 128;
                }
                if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
                    i11 |= composerStartRestartGroup.changedInstance(yAxisMaximum) ? 2048 : 1024;
                }
                if ((i4 & 24576) == 0) {
                    i11 |= composerStartRestartGroup.changedInstance(xAxisFormatter) ? 16384 : 8192;
                }
                if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i11 |= composerStartRestartGroup.changedInstance(yAxisFormatter) ? 131072 : 65536;
                }
                int i16 = i11;
                if ((i6 & 306783379) == 306783378 && (74899 & i16) == 74898 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    map6 = map2;
                    function15 = function1;
                    z5 = z3;
                    map5 = map;
                } else {
                    z4 = i14 == 0 ? false : z3;
                    Map<Pair<Float, Float>, ? extends GradientColor> map7 = i8 == 0 ? null : map;
                    Map<Pair<Float, Float>, ? extends GradientColor> map8 = i10 == 0 ? null : map2;
                    if (i13 == 0) {
                        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.pyj
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Float.valueOf(SportCardComposeKt.k0(((Float) obj).floatValue()));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        function12 = (Function1) objRememberedValue;
                    } else {
                        function12 = function1;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        function13 = function12;
                    } else {
                        function13 = function12;
                        ComposerKt.traceEventStart(1742290938, i6, i16, "com.heytap.sports.record.details.cards.LineChartAndroidView (SportCardCompose.kt:324)");
                    }
                    if (z4) {
                        final Map<Pair<Float, Float>, ? extends GradientColor> map9 = map7;
                        final Map<Pair<Float, Float>, ? extends GradientColor> map10 = map8;
                        composerStartRestartGroup.startReplaceGroup(-89250435);
                        Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(13), Dp.m4370constructorimpl(6), 0.0f, 9, null), Dp.m4370constructorimpl(140));
                        boolean zChangedInstance = composerStartRestartGroup.changedInstance(map9) | composerStartRestartGroup.changedInstance(map10);
                        Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ryj
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SportCardComposeKt.m0(map9, map10, (Context) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        Function1 function16 = (Function1) objRememberedValue2;
                        boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(fillDrawable) | ((i6 & 112) == 32) | ((458752 & i16) == 131072) | ((57344 & i16) == 16384) | composerStartRestartGroup.changedInstance(list) | ((57344 & i6) == 16384) | ((458752 & i6) == 131072) | ((3670016 & i6) == 1048576) | ((29360128 & i6) == 8388608) | ((i6 & 7168) == 2048) | ((i16 & 112) == 32) | ((i16 & 7168) == 2048) | ((i16 & 896) == 256);
                        Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            final Function1<? super Float, Float> function17 = function13;
                            final int i17 = i7;
                            map3 = map10;
                            map4 = map9;
                            composer2 = composerStartRestartGroup;
                            Function1 function18 = new Function1() { // from class: com.oplus.aiunit.vision.syj
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SportCardComposeKt.n0(fillDrawable, i, list, i17, f, f2, f3, z2, function17, yAxisMaximum, resetView, yAxisFormatter, xAxisFormatter, (SportCardComposeKt$LineChartAndroidView$3$1$1) obj);
                                }
                            };
                            function14 = function17;
                            composer2.updateRememberedValue(function18);
                            objRememberedValue3 = function18;
                        } else {
                            map4 = map9;
                            composer2 = composerStartRestartGroup;
                            map3 = map10;
                            function14 = function13;
                        }
                        composerStartRestartGroup = composer2;
                        AndroidView_androidKt.AndroidView(function16, modifierM589height3ABfNKs, (Function1) objRememberedValue3, composerStartRestartGroup, 48, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-89727959);
                        Modifier modifierM589height3ABfNKs2 = SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(13), Dp.m4370constructorimpl(6), 0.0f, 9, null), Dp.m4370constructorimpl(140));
                        Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.qyj
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SportCardComposeKt.l0((Context) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        AndroidView_androidKt.AndroidView((Function1) objRememberedValue4, modifierM589height3ABfNKs2, null, composerStartRestartGroup, 54, 4);
                        composerStartRestartGroup.endReplaceGroup();
                        map4 = map7;
                        map3 = map8;
                        function14 = function13;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function15 = function14;
                    map5 = map4;
                    z5 = z4;
                    map6 = map3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.tyj
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SportCardComposeKt.q0(z5, i, fillDrawable, z2, i2, f, f2, f3, list, map5, map6, function15, resetView, yAxisMaximum, xAxisFormatter, yAxisFormatter, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i11 |= 48;
            i13 = i12;
            if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            }
            if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
            }
            if ((i4 & 24576) == 0) {
            }
            if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            }
            int i162 = i11;
            if ((i6 & 306783379) == 306783378) {
                if (i14 == 0) {
                }
                if (i8 == 0) {
                }
                if (i10 == 0) {
                }
                if (i13 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                if (z4) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                function15 = function14;
                map5 = map4;
                z5 = z4;
                map6 = map3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        i8 = i15;
        i9 = i5 & 1024;
        if (i9 == 0) {
        }
        i12 = i5 & 2048;
        if (i12 != 0) {
        }
        i13 = i12;
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
        }
        if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
        }
        if ((i4 & 24576) == 0) {
        }
        if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        int i1622 = i11;
        if ((i6 & 306783379) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    public static final float k0(float f) {
        return f;
    }

    public static final View l0(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = new View(it);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return view;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.github.mikephil.charting.charts.Chart, com.heytap.sports.record.details.cards.SportCardComposeKt$LineChartAndroidView$3$1$1] */
    public static final SportCardComposeKt$LineChartAndroidView$3$1$1 m0(final Map map, final Map map2, final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r02 = new HealthLineChart(context) { // from class: com.heytap.sports.record.details.cards.SportCardComposeKt$LineChartAndroidView$3$1$1
            @Override // com.heytap.health.core.widget.charts.HealthLineChart, com.heytap.health.core.widget.charts.ControllableOffsetLineChart, com.github.mikephil.charting.charts.LineChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
            public void init() {
                super.init();
                Map<Pair<Float, Float>, GradientColor> map3 = map;
                if (map3 != null) {
                    Map<Pair<Float, Float>, GradientColor> map4 = map2;
                    GradientLineChartRenderer gradientLineChartRenderer = new GradientLineChartRenderer(this, this.mAnimator, this.mViewPortHandler);
                    gradientLineChartRenderer.setGradientColorMap(map3);
                    if (map4 != null) {
                        gradientLineChartRenderer.setFillPathMap(map4);
                    }
                    this.mRenderer = gradientLineChartRenderer;
                }
            }
        };
        r02.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r02.setOnTouchListener(null);
        return r02;
    }

    public static final Unit n0(Drawable drawable, int i, List list, int i2, float f, float f2, float f3, boolean z, Function1 function1, Function2 function2, Function1 function12, final Function2 function22, final Function3 function3, final SportCardComposeKt$LineChartAndroidView$3$1$1 chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        f2b.o("LineChartAndroidView", "HealthLineChart:w=" + chart.getWidth() + " h=" + chart.getHeight());
        float f4 = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        chart.setYAxisMinimum(0.0f);
        chart.setYAxisLabelCount(2);
        chart.setShowYAxisStartLine(true);
        chart.setFillDrawable(drawable);
        chart.setLineColor(i);
        chart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.izj
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i3, double d) {
                return SportCardComposeKt.o0(function22, i3, d);
            }
        });
        chart.setExtraTopOffset(20.0f);
        chart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.jzj
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i3, double d) {
                return SportCardComposeKt.p0(function3, chart, i3, d);
            }
        });
        chart.setXAxisMinimum(0.0f);
        chart.setXAxisTimeUnit(TimeUnit.SECOND);
        chart.setXCutInterval(300.0f);
        List list2 = list;
        if (!list2.isEmpty()) {
            chart.setXAxisLabelCount(i2);
            chart.setXAxisMaximum(f);
            XAxis xAxis = chart.getXAxis();
            if (xAxis != null) {
                xAxis.setGranularity(f2);
            }
            chart.setXCutInterval(f3);
        }
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        float fFloatValue = Float.MAX_VALUE;
        float fFloatValue2 = -3.4028235E38f;
        int i3 = 0;
        while (i3 < size) {
            float y = ((TimeStampedData) list.get(i3)).getY();
            if (z && y == f4) {
                arrayList.add(list.get(i3));
            } else {
                float fFloatValue3 = ((Number) function1.invoke(Float.valueOf(y))).floatValue();
                ((TimeStampedData) list.get(i3)).setY(fFloatValue3);
                if (fFloatValue3 > fFloatValue2) {
                    fFloatValue2 = fFloatValue3;
                }
                if (fFloatValue3 < fFloatValue) {
                    fFloatValue = fFloatValue3;
                }
            }
            i3++;
            f4 = 0.0f;
        }
        list.removeAll(arrayList);
        if (fFloatValue2 == -3.4028235E38f) {
            fFloatValue2 = ((Number) function1.invoke(Float.valueOf(100.0f))).floatValue();
        }
        if (fFloatValue == Float.MAX_VALUE) {
            fFloatValue = ((Number) function1.invoke(fValueOf)).floatValue();
        }
        float[] fArr = (float[]) function2.invoke(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2));
        Float[] fArr2 = fArr.length < 2 ? new Float[]{fValueOf, Float.valueOf(100.0f)} : new Float[]{Float.valueOf(fArr[0]), Float.valueOf(fArr[1])};
        float fFloatValue4 = fArr2[0].floatValue();
        float fFloatValue5 = fArr2[1].floatValue();
        if (fFloatValue4 == fFloatValue5) {
            chart.setYAxisMinimum(fFloatValue4 * 0.9f);
            chart.setYAxisMaximum(fFloatValue5 * 1.1f);
        } else {
            chart.setYAxisMinimum(fFloatValue4);
            chart.setYAxisMaximum(fFloatValue5);
        }
        chart.setData((List<? extends TimeStampedData>) list);
        function12.invoke(chart);
        return Unit.INSTANCE;
    }

    public static final String o0(Function2 function2, int i, double d) {
        return (String) function2.invoke(Integer.valueOf(i), Double.valueOf(d));
    }

    public static final String p0(Function3 function3, SportCardComposeKt$LineChartAndroidView$3$1$1 sportCardComposeKt$LineChartAndroidView$3$1$1, int i, double d) {
        return (String) function3.invoke(Integer.valueOf(i), Double.valueOf(d), Double.valueOf(sportCardComposeKt$LineChartAndroidView$3$1$1.getXAxisTimeUnit().getUnit()));
    }

    public static final Unit q0(boolean z, int i, Drawable drawable, boolean z2, int i2, float f, float f2, float f3, List list, Map map, Map map2, Function1 function1, Function1 function12, Function2 function2, Function3 function3, Function2 function22, int i3, int i4, int i5, Composer composer, int i6) {
        j0(z, i, drawable, z2, i2, f, f2, f3, list, map, map2, function1, function12, function2, function3, function22, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void r0(final boolean z, @NotNull final List<? extends HealthSingleBarEntry> barList, @NotNull final float[] xAxisValues, final float f, final float f2, @NotNull final Function2<? super Integer, ? super Double, String> xAxisFormatter, @NotNull final Function2<? super Integer, ? super Double, String> yAxisFormatter, @Nullable Composer composer, final int i) {
        int i2;
        float f3;
        Intrinsics.checkNotNullParameter(barList, "barList");
        Intrinsics.checkNotNullParameter(xAxisValues, "xAxisValues");
        Intrinsics.checkNotNullParameter(xAxisFormatter, "xAxisFormatter");
        Intrinsics.checkNotNullParameter(yAxisFormatter, "yAxisFormatter");
        Composer composerStartRestartGroup = composer.startRestartGroup(-343144327);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(barList) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(xAxisValues) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            f3 = f;
            i2 |= composerStartRestartGroup.changed(f3) ? 2048 : 1024;
        } else {
            f3 = f;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(f2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(xAxisFormatter) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(yAxisFormatter) ? 1048576 : 524288;
        }
        if ((599187 & i2) == 599186 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-343144327, i2, -1, "com.heytap.sports.record.details.cards.SwingSpeedBarView (SportCardCompose.kt:697)");
            }
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-590180754);
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(140)), 0.0f, Dp.m4370constructorimpl(13), Dp.m4370constructorimpl(6), 0.0f, 9, null);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.bzj
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SportCardComposeKt.s0((Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                AndroidView_androidKt.AndroidView((Function1) objRememberedValue, modifierM558paddingqDBjuR0$default, null, composerStartRestartGroup, 54, 4);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-589690179);
                Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(140));
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                Composer.Companion companion = Composer.INSTANCE;
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.czj
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SportCardComposeKt.t0((Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function1 function1 = (Function1) objRememberedValue2;
                boolean zChangedInstance = ((i2 & 7168) == 2048) | ((3670016 & i2) == 1048576) | ((458752 & i2) == 131072) | composerStartRestartGroup.changedInstance(xAxisValues) | ((i2 & 57344) == 16384) | composerStartRestartGroup.changedInstance(barList);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                    final float f4 = f3;
                    Function1 function12 = new Function1() { // from class: com.oplus.aiunit.vision.dzj
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SportCardComposeKt.u0(f4, xAxisValues, f2, barList, yAxisFormatter, xAxisFormatter, (HealthBarChart) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function12);
                    objRememberedValue3 = function12;
                }
                AndroidView_androidKt.AndroidView(function1, modifierM589height3ABfNKs, (Function1) objRememberedValue3, composerStartRestartGroup, 54, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ezj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportCardComposeKt.x0(z, barList, xAxisValues, f, f2, xAxisFormatter, yAxisFormatter, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final View s0(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = new View(it);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return view;
    }

    public static final HealthBarChart t0(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HealthBarChart healthBarChart = new HealthBarChart(it);
        healthBarChart.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return healthBarChart;
    }

    public static final Unit u0(float f, float[] fArr, float f2, List list, final Function2 function2, final Function2 function22, HealthBarChart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float f3 = fwk.L() ? 4.0f : 6.5f;
        it.setYAxisMinimum(0.0f);
        it.setYAxisMaximum(f);
        it.setYAxisLabelCount(2);
        it.setShowYAxisStartLine(true);
        it.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.kzj
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return SportCardComposeKt.v0(function2, i, d);
            }
        });
        it.setExtraTopOffset(20.0f);
        it.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.lzj
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return SportCardComposeKt.w0(function22, i, d);
            }
        });
        it.setXAxisMinimum(0.0f);
        it.setXAxisMaximum(ArraysKt.last(fArr) + f3);
        it.getXAxis().setLabelCount(fArr.length);
        it.setForceGranularity(true);
        it.getXAxis().setGranularity(f2);
        it.setOnTouchListener((ChartTouchListener) null);
        it.setShowBarRoundTop(true);
        it.setRadius(2.5f);
        it.setForceRadiusHalfBarWidth(false);
        it.setBarWidth(f3, it.getContext());
        XAxisRenderer rendererXAxis = it.getRendererXAxis();
        Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
        ((LineCombinedXAxisRenderer) rendererXAxis).setXAxisValues(fArr);
        it.setXAxisTimeUnit(TimeUnit.ORIGINAL);
        if (!list.isEmpty()) {
            it.setEntryList(list);
        }
        return Unit.INSTANCE;
    }

    public static final String v0(Function2 function2, int i, double d) {
        return (String) function2.invoke(Integer.valueOf(i), Double.valueOf(d));
    }

    public static final String w0(Function2 function2, int i, double d) {
        return (String) function2.invoke(Integer.valueOf(i), Double.valueOf(d));
    }

    public static final Unit x0(boolean z, List list, float[] fArr, float f, float f2, Function2 function2, Function2 function22, int i, Composer composer, int i2) {
        r0(z, list, fArr, f, f2, function2, function22, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void y0(@NotNull final Function0<Unit> onClick, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-738321155);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onClick) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-738321155, i2, -1, "com.heytap.sports.record.details.cards.UnfoldChartButton (SportCardCompose.kt:148)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sports_bt_unfold_chart, composerStartRestartGroup, 0);
            Modifier modifierAlign = boxScopeInstance.align(companion, companion2.getTopEnd());
            float f = 14;
            Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(modifierAlign, 0.0f, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), 0.0f, 9, null), Dp.m4370constructorimpl(24));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composer2 = composerStartRestartGroup;
            ImageKt.Image(painterPainterResource, "", ClickableKt.m234clickableO2vRcR0$default(modifierM603size3ABfNKs, (MutableInteractionSource) objRememberedValue, null, false, null, null, onClick, 28, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 120);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.mzj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportCardComposeKt.z0(onClick, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit z0(Function0 function0, int i, Composer composer, int i2) {
        y0(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
