package com.heytap.health.daily.ui.fragment;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.utils.MPPointD;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.daily.R$id;
import com.heytap.health.daily.R$layout;
import com.heytap.health.daily.bean.ConsumptionCompareData;
import com.heytap.health.daily.databinding.HealthDailyFragmentConsumptionBaseBinding;
import com.heytap.health.daily.ui.ConsumptionHistoryActivity;
import com.heytap.health.daily.ui.fragment.CalendarPanelFragment;
import com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment;
import com.heytap.health.daily.ui.itemview.CardMode;
import com.heytap.health.daily.utils.ConsumptionRecycleAttrHelper;
import com.heytap.health.daily.utils.DailyConsumptionTouchListener;
import com.heytap.health.daily.utils.ScrollMode;
import com.heytap.health.daily.view.DailyCustBarChart;
import com.heytap.health.daily.viewmodel.ConsumeStoreViewModel;
import com.heytap.health.daily.viewmodel.ConsumptionGoalViewModel;
import com.heytap.health.daily.viewmodel.ConsumptionHistoryViewModel;
import com.heytap.health.daily.viewmodel.ConsumptionTargetViewModel;
import com.oplus.aiunit.vision.e04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.pen;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.t14;
import com.oplus.aiunit.vision.u45;
import com.oplus.aiunit.vision.v14;
import com.oplus.aiunit.vision.w21;
import com.oplus.aiunit.vision.xfl;
import com.oplus.aiunit.vision.yfl;
import com.oplus.wearable.linkservice.sdk.Node;
import com.platform.account.webview.constant.Constants;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 Ò\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0003IÓ\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0006J-\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u0006J\u0017\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u001fH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u001fH\u0016¢\u0006\u0004\b'\u0010%J\u000f\u0010(\u001a\u00020\tH\u0016¢\u0006\u0004\b(\u0010\u0006J\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010\u0006J\u000f\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010\u0006J+\u00100\u001a\u00020\t2\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u0010/\u001a\u00020\u0007H\u0004¢\u0006\u0004\b0\u00101J\u001f\u00106\u001a\u0002052\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u000202H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0012H\u0014¢\u0006\u0004\b8\u0010\u0014J\u000f\u00109\u001a\u00020\tH\u0004¢\u0006\u0004\b9\u0010\u0006J\u0017\u0010<\u001a\u00020\t2\u0006\u0010;\u001a\u00020:H$¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\tH$¢\u0006\u0004\b>\u0010\u0006J\u000f\u0010?\u001a\u00020\tH\u0016¢\u0006\u0004\b?\u0010\u0006J/\u0010D\u001a\u00020\t2\u0006\u0010@\u001a\u00020-2\u0006\u0010A\u001a\u00020-2\u0006\u0010B\u001a\u0002022\u0006\u0010C\u001a\u000202H\u0016¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\t¢\u0006\u0004\bF\u0010\u0006J\u0017\u0010I\u001a\u00020\t2\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u0015\u0010K\u001a\u0002022\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u0002022\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bM\u0010LJ\u000f\u0010N\u001a\u00020\tH\u0016¢\u0006\u0004\bN\u0010\u0006J\u000f\u0010O\u001a\u00020\tH\u0016¢\u0006\u0004\bO\u0010\u0006R\u001a\u0010U\u001a\u00020P8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\"\u0010]\u001a\u00020V8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010e\u001a\u00020^8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010l\u001a\u0002028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010p\u001a\u0002028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bm\u0010g\u001a\u0004\bn\u0010i\"\u0004\bo\u0010kR\"\u0010s\u001a\u00020\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010\u000bR(\u0010~\u001a\b\u0012\u0004\u0012\u00020w0v8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R%\u0010\u0082\u0001\u001a\u0002028\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010g\u001a\u0005\b\u0080\u0001\u0010i\"\u0005\b\u0081\u0001\u0010kR%\u0010\u0085\u0001\u001a\u0002028\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0004\b&\u0010g\u001a\u0005\b\u0083\u0001\u0010i\"\u0005\b\u0084\u0001\u0010kR/\u0010\u008a\u0001\u001a\u0002022\u0007\u0010\u0086\u0001\u001a\u0002028\u0004@DX\u0084\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010g\u001a\u0005\b\u0088\u0001\u0010i\"\u0005\b\u0089\u0001\u0010kR/\u0010\u008e\u0001\u001a\u0002022\u0007\u0010\u0086\u0001\u001a\u0002028\u0004@DX\u0084\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010g\u001a\u0005\b\u008c\u0001\u0010i\"\u0005\b\u008d\u0001\u0010kR/\u0010\u0092\u0001\u001a\u0002022\u0007\u0010\u0086\u0001\u001a\u0002028\u0004@DX\u0084\u000e¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010g\u001a\u0005\b\u0090\u0001\u0010i\"\u0005\b\u0091\u0001\u0010kR\u0018\u0010\u0094\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010gR%\u0010C\u001a\u0002028\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u0095\u0001\u0010g\u001a\u0005\b\u0096\u0001\u0010i\"\u0005\b\u0097\u0001\u0010kR,\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R*\u0010§\u0001\u001a\u00030 \u00018\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010©\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¨\u0001\u0010rR \u0010¬\u0001\u001a\b\u0012\u0004\u0012\u00020w0v8\u0006¢\u0006\u000e\n\u0005\bª\u0001\u0010y\u001a\u0005\b«\u0001\u0010{R&\u0010°\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u00ad\u0001\u0010r\u001a\u0005\b®\u0001\u0010t\"\u0005\b¯\u0001\u0010\u000bR\u001c\u0010´\u0001\u001a\u0005\u0018\u00010±\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001e\u0010¸\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R,\u0010À\u0001\u001a\u0005\u0018\u00010¹\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R&\u0010Ä\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÁ\u0001\u0010r\u001a\u0005\bÂ\u0001\u0010t\"\u0005\bÃ\u0001\u0010\u000bR\u0015\u0010Ç\u0001\u001a\u00030±\u00018F¢\u0006\b\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u0016\u0010É\u0001\u001a\u0002028$X¤\u0004¢\u0006\u0007\u001a\u0005\bÈ\u0001\u0010iR\u0018\u0010Í\u0001\u001a\u00030Ê\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bË\u0001\u0010Ì\u0001R\u0018\u0010Ñ\u0001\u001a\u00030Î\u00018$X¤\u0004¢\u0006\b\u001a\u0006\bÏ\u0001\u0010Ð\u0001¨\u0006Ô\u0001"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment$b;", "Lkotlinx/coroutines/CoroutineScope;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", TtmlNode.LEFT, "", "B0", "(Z)V", "u1", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "R0", "()Lcom/coui/appcompat/panel/COUIPanelFragment;", "m2", "z1", "", "j1", "()I", "Lcom/oplus/aiunit/vision/w21$a;", "S0", "()Lcom/oplus/aiunit/vision/w21$a;", "t1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "view", "initView", "(Landroid/view/View;)V", "v", "onClick", "initData", Constants.JS_ACTION_ON_RESUME, "v1", "Lcom/heytap/health/core/widget/charts/HealthBarChart;", "chart", "", "highlightX", "isLongPressed", "O2", "(Lcom/heytap/health/core/widget/charts/HealthBarChart;FZ)V", "", "startDateTimee", "endDateTime", "", "W0", "(JJ)Ljava/lang/String;", "h0", "h2", "Lcom/oplus/aiunit/vision/pen;", "timeStampedData", "S1", "(Lcom/oplus/aiunit/vision/pen;)V", "Z1", "U1", "lowX", "highX", "startTime", "endTime", Node.I_TAG, "(FFJJ)V", "N2", "Ljava/time/LocalDate;", "date", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "o1", "(Ljava/time/LocalDate;)J", "n1", "X1", "Y1", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "n", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "e1", "()Lkotlinx/coroutines/CoroutineExceptionHandler;", "mExceptionHandler", "Lcom/heytap/health/daily/view/DailyCustBarChart;", "o", "Lcom/heytap/health/daily/view/DailyCustBarChart;", "M0", "()Lcom/heytap/health/daily/view/DailyCustBarChart;", "n2", "(Lcom/heytap/health/daily/view/DailyCustBarChart;)V", "barChart", "Lcom/heytap/health/daily/viewmodel/ConsumptionHistoryViewModel;", TtmlNode.TAG_P, "Lcom/heytap/health/daily/viewmodel/ConsumptionHistoryViewModel;", "s1", "()Lcom/heytap/health/daily/viewmodel/ConsumptionHistoryViewModel;", "M2", "(Lcom/heytap/health/daily/viewmodel/ConsumptionHistoryViewModel;)V", "viewModel", "q", "J", "Z0", "()J", "B2", "(J)V", "defaultStartTime", "r", "X0", "z2", "defaultEndTime", CmcdData.STREAMING_FORMAT_SS, "Z", "isNotData", "()Z", "K2", "", "Lcom/heytap/health/daily/bean/ConsumptionCompareData;", "t", "Ljava/util/List;", "r1", "()Ljava/util/List;", "L2", "(Ljava/util/List;)V", "timeStampedDataList", "u", "V0", "x2", "dateStatusStartTime", "U0", "w2", "dateStatusEndTime", "value", "w", "c1", "G2", "lastStartTime", "x", "b1", "E2", "lastEndTime", "y", "i1", "J2", "minTime", "z", "maxTimeMills", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getEndTime", "setEndTime", "Lcom/heytap/health/daily/utils/ConsumptionRecycleAttrHelper;", "B", "Lcom/heytap/health/daily/utils/ConsumptionRecycleAttrHelper;", "T0", "()Lcom/heytap/health/daily/utils/ConsumptionRecycleAttrHelper;", "t2", "(Lcom/heytap/health/daily/utils/ConsumptionRecycleAttrHelper;)V", "consumptionRecycleAttrHelper", "Lcom/oplus/aiunit/vision/w21;", "C", "Lcom/oplus/aiunit/vision/w21;", "P0", "()Lcom/oplus/aiunit/vision/w21;", "p2", "(Lcom/oplus/aiunit/vision/w21;)V", "barChartAttrHelper", "D", "isFirstLoad", ExifInterface.LONGITUDE_EAST, "L0", "allDataList", UserInfo.SEX_FEMALE, "f1", "H2", "mSelected", "Lcom/heytap/health/daily/databinding/HealthDailyFragmentConsumptionBaseBinding;", "G", "Lcom/heytap/health/daily/databinding/HealthDailyFragmentConsumptionBaseBinding;", "_binding", "Landroidx/lifecycle/Observer;", "H", "Landroidx/lifecycle/Observer;", "consumptionObserver", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "I", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "a1", "()Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "setDialogFragment", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)V", "dialogFragment", "L", "N1", "s2", "isChartShowReported", "Q0", "()Lcom/heytap/health/daily/databinding/HealthDailyFragmentConsumptionBaseBinding;", "binding", "q1", "statStartTime", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/heytap/health/daily/utils/ScrollMode;", "k1", "()Lcom/heytap/health/daily/utils/ScrollMode;", "scrollMode", "M", "BaseDataObserver", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDailyConsumptionBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DailyConsumptionBaseFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,609:1\n46#2,4:610\n*S KotlinDebug\n*F\n+ 1 DailyConsumptionBaseFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment\n*L\n68#1:610,4\n*E\n"})
/* loaded from: classes10.dex */
public abstract class DailyConsumptionBaseFragment extends BaseFragment implements CalendarPanelFragment.b, CoroutineScope, View.OnClickListener {

    /* renamed from: A, reason: from kotlin metadata */
    public long endTime;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper;

    /* renamed from: C, reason: from kotlin metadata */
    public w21 barChartAttrHelper;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean isFirstLoad;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final List<ConsumptionCompareData> allDataList;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean mSelected;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public HealthDailyFragmentConsumptionBaseBinding _binding;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final Observer<Integer> consumptionObserver;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment dialogFragment;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean isChartShowReported;

    /* renamed from: o, reason: from kotlin metadata */
    public DailyCustBarChart barChart;

    /* renamed from: p, reason: from kotlin metadata */
    public ConsumptionHistoryViewModel viewModel;

    /* renamed from: q, reason: from kotlin metadata */
    public long defaultStartTime;

    /* renamed from: r, reason: from kotlin metadata */
    public long defaultEndTime;

    /* renamed from: u, reason: from kotlin metadata */
    public long dateStatusStartTime;

    /* renamed from: v, reason: from kotlin metadata */
    public long dateStatusEndTime;

    /* renamed from: w, reason: from kotlin metadata */
    public long lastStartTime;

    /* renamed from: x, reason: from kotlin metadata */
    public long lastEndTime;

    /* renamed from: y, reason: from kotlin metadata */
    public long minTime;

    /* renamed from: z, reason: from kotlin metadata */
    public long maxTimeMills;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler mExceptionHandler = new d(CoroutineExceptionHandler.INSTANCE);

    /* renamed from: s, reason: from kotlin metadata */
    public boolean isNotData = true;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public List<ConsumptionCompareData> timeStampedDataList = new ArrayList();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0094\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment$BaseDataObserver;", "Landroidx/lifecycle/Observer;", "Lcom/oplus/aiunit/vision/pen;", "<init>", "(Lcom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment;)V", "list", "", "b", "(Lcom/oplus/aiunit/vision/pen;)V", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDailyConsumptionBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DailyConsumptionBaseFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment$BaseDataObserver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,609:1\n1869#2,2:610\n*S KotlinDebug\n*F\n+ 1 DailyConsumptionBaseFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment$BaseDataObserver\n*L\n593#1:610,2\n*E\n"})
    public class BaseDataObserver implements Observer<pen> {
        public BaseDataObserver() {
        }

        public static final void c(DailyConsumptionBaseFragment dailyConsumptionBaseFragment) {
            if (dailyConsumptionBaseFragment.isDetached()) {
                return;
            }
            dailyConsumptionBaseFragment.M0().setVisibility(0);
            dailyConsumptionBaseFragment.Q0().k.setVisibility(8);
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(@NotNull pen list) {
            Intrinsics.checkNotNullParameter(list, "list");
            List<ConsumptionCompareData> listB = list.b();
            Intrinsics.checkNotNullExpressionValue(listB, "getDataList(...)");
            for (ConsumptionCompareData consumptionCompareData : listB) {
                consumptionCompareData.setCalorie(fwk.d(consumptionCompareData.getCalorie()));
                consumptionCompareData.setCalorieGoal(fwk.e(consumptionCompareData.getCalorieGoal()));
                consumptionCompareData.setMonthAverageCalorie(fwk.d(consumptionCompareData.getMonthAverageCalorie()));
                consumptionCompareData.setMonthTotalCalorie(fwk.d(consumptionCompareData.getMonthTotalCalorie()));
                consumptionCompareData.setY((float) fwk.d(consumptionCompareData.getY()));
            }
            DailyConsumptionBaseFragment.this.S1(list);
            DailyCustBarChart dailyCustBarChartM0 = DailyConsumptionBaseFragment.this.M0();
            final DailyConsumptionBaseFragment dailyConsumptionBaseFragment = DailyConsumptionBaseFragment.this;
            dailyCustBarChartM0.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.eu4
                @Override // java.lang.Runnable
                public final void run() {
                    DailyConsumptionBaseFragment.BaseDataObserver.c(dailyConsumptionBaseFragment);
                }
            }, 50L);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScrollMode.values().length];
            try {
                iArr[ScrollMode.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScrollMode.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScrollMode.YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment$c", "Lcom/oplus/aiunit/vision/xfl;", "Lcom/oplus/aiunit/vision/yfl;", "rusultBean", "", "b", "(Lcom/oplus/aiunit/vision/yfl;)V", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends xfl {
        public c() {
            super(DailyConsumptionBaseFragment.this);
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(yfl rusultBean) {
            Intrinsics.checkNotNullParameter(rusultBean, "rusultBean");
            DailyConsumptionBaseFragment.this.setEndTime(d(this.c) ? LocalDateTime.of(LocalDate.now(), LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() : LocalDateTime.of(LocalDateTime.ofInstant(Instant.ofEpochMilli(this.c), ZoneId.systemDefault()).toLocalDate(), LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
            DailyConsumptionBaseFragment dailyConsumptionBaseFragment = DailyConsumptionBaseFragment.this;
            dailyConsumptionBaseFragment.B2(dailyConsumptionBaseFragment.q1());
            DailyConsumptionBaseFragment dailyConsumptionBaseFragment2 = DailyConsumptionBaseFragment.this;
            dailyConsumptionBaseFragment2.x2(dailyConsumptionBaseFragment2.getDefaultStartTime());
            DailyConsumptionBaseFragment dailyConsumptionBaseFragment3 = DailyConsumptionBaseFragment.this;
            dailyConsumptionBaseFragment3.z2(dailyConsumptionBaseFragment3.getEndTime());
            DailyConsumptionBaseFragment dailyConsumptionBaseFragment4 = DailyConsumptionBaseFragment.this;
            dailyConsumptionBaseFragment4.w2(dailyConsumptionBaseFragment4.getEndTime());
            u45.Companion companion = u45.INSTANCE;
            f2b.o("DailyConsumptionBaseFragment", "initLastDataTime dateStatusStartTime:" + companion.z(DailyConsumptionBaseFragment.this.getDateStatusStartTime()) + " dateStatusEndTime: " + DailyConsumptionBaseFragment.this.getDateStatusEndTime());
            DailyConsumptionBaseFragment dailyConsumptionBaseFragment5 = DailyConsumptionBaseFragment.this;
            dailyConsumptionBaseFragment5.J2(dailyConsumptionBaseFragment5.getDefaultStartTime());
            DailyConsumptionBaseFragment dailyConsumptionBaseFragment6 = DailyConsumptionBaseFragment.this;
            dailyConsumptionBaseFragment6.G2(companion.x(dailyConsumptionBaseFragment6.o1(companion.z(dailyConsumptionBaseFragment6.getDateStatusEndTime()))));
            DailyConsumptionBaseFragment dailyConsumptionBaseFragment7 = DailyConsumptionBaseFragment.this;
            dailyConsumptionBaseFragment7.maxTimeMills = companion.x(dailyConsumptionBaseFragment7.n1(companion.z(dailyConsumptionBaseFragment7.getDateStatusEndTime())));
            DailyConsumptionBaseFragment dailyConsumptionBaseFragment8 = DailyConsumptionBaseFragment.this;
            dailyConsumptionBaseFragment8.E2(dailyConsumptionBaseFragment8.maxTimeMills);
            DailyConsumptionBaseFragment.this.t1();
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 DailyConsumptionBaseFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment\n*L\n1#1,48:1\n69#2,2:49\n*E\n"})
    public static final class d extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public d(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("DailyConsumptionBaseFragment", "exception: " + exception);
        }
    }

    public DailyConsumptionBaseFragment() {
        u45.Companion companion = u45.INSTANCE;
        LocalDate localDateOf = LocalDate.of(2015, 1, 1);
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        this.minTime = companion.y(localDateOf);
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.maxTimeMills = n1(localDateNow);
        this.isFirstLoad = true;
        this.allDataList = new ArrayList();
        this.consumptionObserver = new Observer() { // from class: com.oplus.aiunit.vision.bu4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailyConsumptionBaseFragment.I0(this.i, ((Integer) obj).intValue());
            }
        };
    }

    public static final void A1(DailyConsumptionBaseFragment dailyConsumptionBaseFragment, View view, int i, int i2, int i3, int i4) {
        t14 t14VarB;
        t14 t14VarB2;
        v14 v14VarC;
        v14 v14VarC2;
        Rect rect = new Rect();
        view.getHitRect(rect);
        View childAt = dailyConsumptionBaseFragment.Q0().p.getChildAt(0);
        View childAt2 = dailyConsumptionBaseFragment.Q0().p.getChildAt(1);
        if (!dailyConsumptionBaseFragment.isChartShowReported && dailyConsumptionBaseFragment.M0().getLocalVisibleRect(rect)) {
            pqc.d().a("moduleid", 2).a("position1", Integer.valueOf(dailyConsumptionBaseFragment.j1())).a("position2", 1).a("element", "日均活动消耗").b();
            dailyConsumptionBaseFragment.isChartShowReported = true;
        }
        ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper = dailyConsumptionBaseFragment.consumptionRecycleAttrHelper;
        if (consumptionRecycleAttrHelper != null && (v14VarC = consumptionRecycleAttrHelper.c()) != null && !v14VarC.getIsShowReported() && childAt != null && childAt.getLocalVisibleRect(rect)) {
            pqc.d().a("moduleid", 2).a("position1", Integer.valueOf(dailyConsumptionBaseFragment.j1())).a("position2", 2).a("element", "消耗趋势").b();
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper2 = dailyConsumptionBaseFragment.consumptionRecycleAttrHelper;
            if (consumptionRecycleAttrHelper2 != null && (v14VarC2 = consumptionRecycleAttrHelper2.c()) != null) {
                v14VarC2.k(true);
            }
        }
        ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper3 = dailyConsumptionBaseFragment.consumptionRecycleAttrHelper;
        if (consumptionRecycleAttrHelper3 == null || (t14VarB = consumptionRecycleAttrHelper3.b()) == null || t14VarB.getIsShowReported() || childAt2 == null || !childAt2.getLocalVisibleRect(rect)) {
            return;
        }
        pqc.d().a("moduleid", 2).a("position1", Integer.valueOf(dailyConsumptionBaseFragment.j1())).a("position2", 3).a("element", "达标情况").b();
        ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper4 = dailyConsumptionBaseFragment.consumptionRecycleAttrHelper;
        if (consumptionRecycleAttrHelper4 == null || (t14VarB2 = consumptionRecycleAttrHelper4.b()) == null) {
            return;
        }
        t14VarB2.k(true);
    }

    private final void B0(boolean left) {
        if (this.allDataList.isEmpty()) {
            return;
        }
        LocalDate localDateJ = u45.INSTANCE.j(this.minTime);
        int i = b.$EnumSwitchMapping$0[k1().ordinal()];
        if (i == 1) {
            P0().w(M0(), localDateJ, left, new Function5() { // from class: com.oplus.aiunit.vision.ut4
                @Override // kotlin.jvm.functions.Function5
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    return DailyConsumptionBaseFragment.G0(this.i, ((Boolean) obj).booleanValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue(), ((Long) obj4).longValue(), ((Long) obj5).longValue());
                }
            });
        } else if (i == 2) {
            P0().v(M0(), localDateJ, left, new Function5() { // from class: com.oplus.aiunit.vision.vt4
                @Override // kotlin.jvm.functions.Function5
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    return DailyConsumptionBaseFragment.H0(this.i, ((Boolean) obj).booleanValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue(), ((Long) obj4).longValue(), ((Long) obj5).longValue());
                }
            });
        } else if (i == 3) {
            P0().x(M0(), localDateJ, left, new Function5() { // from class: com.oplus.aiunit.vision.wt4
                @Override // kotlin.jvm.functions.Function5
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    return DailyConsumptionBaseFragment.D0(this.i, ((Boolean) obj).booleanValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue(), ((Long) obj4).longValue(), ((Long) obj5).longValue());
                }
            });
        }
        M0().postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.xt4
            @Override // java.lang.Runnable
            public final void run() {
                DailyConsumptionBaseFragment.F0(this.i);
            }
        }, 50L);
        h2();
    }

    public static final Unit B1(DailyConsumptionBaseFragment dailyConsumptionBaseFragment, float f, float f2, long j, long j2) {
        dailyConsumptionBaseFragment.R1(f, f2, j, j2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit C1(DailyConsumptionBaseFragment dailyConsumptionBaseFragment, float f, float f2) {
        MPPointD valuesByTouchPoint = dailyConsumptionBaseFragment.M0().getTransformer(YAxis.AxisDependency.RIGHT).getValuesByTouchPoint(f, f2);
        Intrinsics.checkNotNullExpressionValue(valuesByTouchPoint, "getValuesByTouchPoint(...)");
        IBarDataSet iBarDataSet = (IBarDataSet) ((BarData) dailyConsumptionBaseFragment.M0().getData()).getDataSetByIndex(0);
        LocalDateTime lowestVisiableDate = dailyConsumptionBaseFragment.M0().getLowestVisiableDate();
        Object data = ((BarEntry) iBarDataSet.getEntryForXValue((float) valuesByTouchPoint.x, 0.0f)).getData();
        if (data instanceof TimeStampedData) {
            LocalDate localDateJ = u45.INSTANCE.j(((TimeStampedData) data).getTimestamp());
            if (lowestVisiableDate.getDayOfMonth() == 1 && localDateJ.getMonthValue() != lowestVisiableDate.getMonthValue()) {
                dailyConsumptionBaseFragment.M0().setHighlightPerTapEnabled(false);
                return Unit.INSTANCE;
            }
        }
        if (dailyConsumptionBaseFragment.P0().q(f, f2) || dailyConsumptionBaseFragment.P0().s(f, f2, 1.0f) == -1.0f) {
            P2(dailyConsumptionBaseFragment, dailyConsumptionBaseFragment.M0(), -1.0f, false, 4, null);
        } else {
            float fS = dailyConsumptionBaseFragment.P0().s(f, f2, 1.0f);
            BarEntry barEntry = (BarEntry) ((IBarDataSet) ((BarData) dailyConsumptionBaseFragment.M0().getData()).getDataSetByIndex(0)).getEntryForXValue(fS, 0.0f);
            f2b.o("DailyConsumptionBaseFragment", "final highlightX:" + fS + ",find highlightX:" + barEntry.getX());
            if (fS == barEntry.getX()) {
                float fCeil = (float) Math.ceil(dailyConsumptionBaseFragment.M0().getLowestVisibleX());
                float fFloor = (float) Math.floor(dailyConsumptionBaseFragment.M0().getHighestVisibleX());
                f2b.c("DailyConsumptionBaseFragment", "onChartSingleTap low:" + fCeil + ", high:" + fFloor + ", highlightX:" + fS);
                if (fS > fFloor || fS < fCeil) {
                    P2(dailyConsumptionBaseFragment, dailyConsumptionBaseFragment.M0(), -1.0f, false, 4, null);
                } else {
                    P2(dailyConsumptionBaseFragment, dailyConsumptionBaseFragment.M0(), fS, false, 4, null);
                }
            } else {
                f2b.c("DailyConsumptionBaseFragment", "/////");
                P2(dailyConsumptionBaseFragment, dailyConsumptionBaseFragment.M0(), -1.0f, false, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit D0(DailyConsumptionBaseFragment dailyConsumptionBaseFragment, boolean z, float f, float f2, long j, long j2) {
        w21 w21VarP0 = dailyConsumptionBaseFragment.P0();
        u45.Companion companion = u45.INSTANCE;
        w21VarP0.u(companion.d(j));
        dailyConsumptionBaseFragment.P0().t(companion.c(j2));
        dailyConsumptionBaseFragment.G2(j);
        dailyConsumptionBaseFragment.E2(j2);
        return Unit.INSTANCE;
    }

    public static final void F0(DailyConsumptionBaseFragment dailyConsumptionBaseFragment) {
        P2(dailyConsumptionBaseFragment, dailyConsumptionBaseFragment.M0(), -1.0f, false, 4, null);
    }

    public static final Unit G0(DailyConsumptionBaseFragment dailyConsumptionBaseFragment, boolean z, float f, float f2, long j, long j2) {
        w21 w21VarP0 = dailyConsumptionBaseFragment.P0();
        u45.Companion companion = u45.INSTANCE;
        w21VarP0.u(companion.d(j));
        dailyConsumptionBaseFragment.P0().t(companion.c(j2));
        dailyConsumptionBaseFragment.G2(j);
        dailyConsumptionBaseFragment.E2(j2);
        return Unit.INSTANCE;
    }

    public static final Unit H0(DailyConsumptionBaseFragment dailyConsumptionBaseFragment, boolean z, float f, float f2, long j, long j2) {
        w21 w21VarP0 = dailyConsumptionBaseFragment.P0();
        u45.Companion companion = u45.INSTANCE;
        w21VarP0.u(companion.d(j));
        dailyConsumptionBaseFragment.P0().t(companion.c(j2));
        dailyConsumptionBaseFragment.G2(j);
        dailyConsumptionBaseFragment.E2(j2);
        return Unit.INSTANCE;
    }

    public static final void I0(DailyConsumptionBaseFragment dailyConsumptionBaseFragment, int i) {
        f2b.o("DailyConsumptionBaseFragment", "consumptionGoal change: " + i);
        dailyConsumptionBaseFragment.Z1();
    }

    public static final Unit L1(DailyConsumptionBaseFragment dailyConsumptionBaseFragment) {
        dailyConsumptionBaseFragment.Q0().l.setVisibility(4);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void P2(DailyConsumptionBaseFragment dailyConsumptionBaseFragment, HealthBarChart healthBarChart, float f, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showHeader");
        }
        if ((i & 2) != 0) {
            f = -1.0f;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        dailyConsumptionBaseFragment.O2(healthBarChart, f, z);
    }

    private final COUIPanelFragment R0() {
        CalendarPanelFragment calendarPanelFragment = new CalendarPanelFragment();
        calendarPanelFragment.setLocalDate(u45.INSTANCE.j(this.lastStartTime));
        calendarPanelFragment.setOnClickDateListener(this);
        return calendarPanelFragment;
    }

    private final int j1() {
        int i = b.$EnumSwitchMapping$0[k1().ordinal()];
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 1 : 4;
        }
        return 3;
    }

    private final void m2() {
        if (this.barChart != null) {
            ChartAnimator animator = M0().getAnimator();
            if (animator instanceof CustomChartAnimator) {
                ((CustomChartAnimator) animator).resetChartYAxisToZeroState();
            }
        }
    }

    private final void u1() {
        new c().f(ConsumeStoreViewModel.class);
    }

    public static final void w0(DailyConsumptionBaseFragment dailyConsumptionBaseFragment) {
        if (dailyConsumptionBaseFragment.isDetached()) {
            return;
        }
        if (dailyConsumptionBaseFragment.lastStartTime <= dailyConsumptionBaseFragment.minTime) {
            dailyConsumptionBaseFragment.Q0().n.setVisibility(4);
        } else {
            dailyConsumptionBaseFragment.Q0().n.setVisibility(0);
        }
    }

    private final void z1() {
        Q0().q.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.du4
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                DailyConsumptionBaseFragment.A1(this.a, view, i, i2, i3, i4);
            }
        });
    }

    public final void B2(long j) {
        this.defaultStartTime = j;
    }

    public final void E2(long j) {
        long j2 = this.lastStartTime;
        if (j2 == this.minTime) {
            j = n1(u45.INSTANCE.z(j2));
        }
        this.lastEndTime = j;
        Q0().s.setText(W0(this.lastStartTime, this.lastEndTime));
        Q0().o.setVisibility(this.lastEndTime < this.maxTimeMills ? 0 : 4);
        U1();
    }

    public final void G2(long j) {
        long jX = u45.INSTANCE.x(j);
        long j2 = this.minTime;
        if (jX <= j2) {
            this.lastStartTime = j2;
            Q0().n.setVisibility(4);
        } else {
            this.lastStartTime = j;
            Q0().n.setVisibility(0);
        }
    }

    public final void H2(boolean z) {
        this.mSelected = z;
    }

    public final void J2(long j) {
        this.minTime = j;
        Q0().n.post(new Runnable() { // from class: com.oplus.aiunit.vision.cu4
            @Override // java.lang.Runnable
            public final void run() {
                DailyConsumptionBaseFragment.w0(this.i);
            }
        });
    }

    public final void K2(boolean z) {
        this.isNotData = z;
    }

    @NotNull
    public final List<ConsumptionCompareData> L0() {
        return this.allDataList;
    }

    public final void L2(@NotNull List<ConsumptionCompareData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.timeStampedDataList = list;
    }

    @NotNull
    public final DailyCustBarChart M0() {
        DailyCustBarChart dailyCustBarChart = this.barChart;
        if (dailyCustBarChart != null) {
            return dailyCustBarChart;
        }
        Intrinsics.throwUninitializedPropertyAccessException("barChart");
        return null;
    }

    public final void M2(@NotNull ConsumptionHistoryViewModel consumptionHistoryViewModel) {
        Intrinsics.checkNotNullParameter(consumptionHistoryViewModel, "<set-?>");
        this.viewModel = consumptionHistoryViewModel;
    }

    /* renamed from: N1, reason: from getter */
    public final boolean getIsChartShowReported() {
        return this.isChartShowReported;
    }

    public final void N2() {
        FragmentManager supportFragmentManager;
        if (getActivity() instanceof ConsumptionHistoryActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.heytap.health.daily.ui.ConsumptionHistoryActivity");
            if (((ConsumptionHistoryActivity) activity).ra().isEmpty()) {
                return;
            }
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (supportFragmentManager = activity2.getSupportFragmentManager()) == null || supportFragmentManager.getFragments() == null) {
            return;
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.dialogFragment;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = new COUIBottomSheetDialogFragment();
        this.dialogFragment = cOUIBottomSheetDialogFragment2;
        cOUIBottomSheetDialogFragment2.setMainPanelFragment(R0());
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            pqc.d().a("moduleid", 3).a("position1", 3).b();
            COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = this.dialogFragment;
            if (cOUIBottomSheetDialogFragment3 != null) {
                cOUIBottomSheetDialogFragment3.show(activity3.getSupportFragmentManager(), "calendarPanelfragment");
            }
        }
    }

    public final void O2(@NotNull HealthBarChart chart, float highlightX, boolean isLongPressed) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        if (highlightX == -1.0f) {
            f2b.o("DailyConsumptionBaseFragment", "***** showHeader *****");
            Q0().l.setVisibility(0);
            chart.highlightValue((Highlight) null, false);
            chart.setHighlightPerTapEnabled(false);
            return;
        }
        f2b.o("DailyConsumptionBaseFragment", "***** showhighlight ****");
        Q0().l.setVisibility(4);
        chart.highlightValue(highlightX, 0);
        if (!isLongPressed) {
            chart.animateMarker(false);
        }
        chart.setHighlightPerTapEnabled(false);
    }

    @NotNull
    public final w21 P0() {
        w21 w21Var = this.barChartAttrHelper;
        if (w21Var != null) {
            return w21Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("barChartAttrHelper");
        return null;
    }

    @NotNull
    public final HealthDailyFragmentConsumptionBaseBinding Q0() {
        HealthDailyFragmentConsumptionBaseBinding healthDailyFragmentConsumptionBaseBinding = this._binding;
        Intrinsics.checkNotNull(healthDailyFragmentConsumptionBaseBinding);
        return healthDailyFragmentConsumptionBaseBinding;
    }

    public void R1(float lowX, float highX, long startTime, long endTime) {
        P2(this, M0(), -1.0f, false, 4, null);
    }

    public final w21.ChartStat S0() {
        ScrollMode scrollModeK1 = k1();
        ScrollMode scrollMode = ScrollMode.MONTH;
        if (scrollModeK1 == scrollMode) {
            return new w21.ChartStat(0.0f, 5, 0, null, scrollMode, 4.0f, 13, null);
        }
        ScrollMode scrollModeK12 = k1();
        ScrollMode scrollMode2 = ScrollMode.YEAR;
        if (scrollModeK12 == scrollMode2) {
            return new w21.ChartStat(0.0f, 12, 0, null, scrollMode2, 4.0f, 13, null);
        }
        return new w21.ChartStat(0.0f, 0, 0, null, null, 0.0f, 63, null);
    }

    public abstract void S1(@NotNull pen timeStampedData);

    @Nullable
    /* renamed from: T0, reason: from getter */
    public final ConsumptionRecycleAttrHelper getConsumptionRecycleAttrHelper() {
        return this.consumptionRecycleAttrHelper;
    }

    /* renamed from: U0, reason: from getter */
    public final long getDateStatusEndTime() {
        return this.dateStatusEndTime;
    }

    public void U1() {
        f2b.o("DailyConsumptionBaseFragment", "onDateChange lastStartTime " + this.lastStartTime + " lastEndTime " + this.lastEndTime);
    }

    /* renamed from: V0, reason: from getter */
    public final long getDateStatusStartTime() {
        return this.dateStatusStartTime;
    }

    @NotNull
    public String W0(long startDateTimee, long endDateTime) {
        u45.Companion companion = u45.INSTANCE;
        LocalDate localDateJ = companion.j(startDateTimee);
        LocalDate localDateJ2 = companion.j(endDateTime);
        String str = (localDateJ.getYear() == companion.r().getYear() && localDateJ2.getYear() == companion.r().getYear()) ? "MMMdd" : "yyyyMMMdd";
        return op9.d(companion.p(localDateJ), str) + "-" + op9.d(RangesKt.coerceAtMost(companion.p(localDateJ2), companion.p(companion.r())), str);
    }

    /* renamed from: X0, reason: from getter */
    public final long getDefaultEndTime() {
        return this.defaultEndTime;
    }

    public void X1() {
        t14 t14VarB;
        v14 v14VarC;
        e04 e04VarA;
        this.mSelected = true;
        if (this.barChart != null) {
            M0().animateWaveY();
        }
        ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper = this.consumptionRecycleAttrHelper;
        if (consumptionRecycleAttrHelper != null && (e04VarA = consumptionRecycleAttrHelper.a()) != null) {
            e04VarA.c();
        }
        ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper2 = this.consumptionRecycleAttrHelper;
        if (consumptionRecycleAttrHelper2 != null && (v14VarC = consumptionRecycleAttrHelper2.c()) != null) {
            v14VarC.c();
        }
        ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper3 = this.consumptionRecycleAttrHelper;
        if (consumptionRecycleAttrHelper3 == null || (t14VarB = consumptionRecycleAttrHelper3.b()) == null) {
            return;
        }
        t14VarB.c();
    }

    public void Y1() {
        this.mSelected = false;
        m2();
    }

    /* renamed from: Z0, reason: from getter */
    public final long getDefaultStartTime() {
        return this.defaultStartTime;
    }

    public abstract void Z1();

    @Override // com.heytap.health.daily.ui.fragment.CalendarPanelFragment.b
    public void a(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        G2(o1(date));
        E2(n1(date));
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.dialogFragment;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        P2(this, M0(), -1.0f, false, 4, null);
    }

    @Nullable
    /* renamed from: a1, reason: from getter */
    public final COUIBottomSheetDialogFragment getDialogFragment() {
        return this.dialogFragment;
    }

    /* renamed from: b1, reason: from getter */
    public final long getLastEndTime() {
        return this.lastEndTime;
    }

    /* renamed from: c1, reason: from getter */
    public final long getLastStartTime() {
        return this.lastStartTime;
    }

    @NotNull
    /* renamed from: e1, reason: from getter */
    public final CoroutineExceptionHandler getMExceptionHandler() {
        return this.mExceptionHandler;
    }

    /* renamed from: f1, reason: from getter */
    public final boolean getMSelected() {
        return this.mSelected;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return Dispatchers.getIO();
    }

    public final long getEndTime() {
        return this.endTime;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_daily_fragment_consumption_base;
    }

    public final void h2() {
        M0().e(this.lastStartTime, this.lastEndTime, -1.0f, k1());
    }

    /* renamed from: i1, reason: from getter */
    public final long getMinTime() {
        return this.minTime;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        v1();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        rlo.d(this, Q0().p);
        rlo.d(this, Q0().j);
        rlo.d(this, Q0().r);
        DailyCustBarChart viewDailyConsumptionChartBase = Q0().v;
        Intrinsics.checkNotNullExpressionValue(viewDailyConsumptionChartBase, "viewDailyConsumptionChartBase");
        n2(viewDailyConsumptionChartBase);
        p2(new w21(M0()));
        int i = b.$EnumSwitchMapping$0[k1().ordinal()];
        ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper = new ConsumptionRecycleAttrHelper(getContext(), i != 1 ? i != 2 ? i != 3 ? CardMode.WEEK : CardMode.YEAR : CardMode.MONTH : CardMode.WEEK);
        this.consumptionRecycleAttrHelper = consumptionRecycleAttrHelper;
        Intrinsics.checkNotNull(consumptionRecycleAttrHelper);
        RecyclerView recyclerView = Q0().p;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        consumptionRecycleAttrHelper.d(recyclerView);
        DailyCustBarChart dailyCustBarChartM0 = M0();
        dailyCustBarChartM0.setNoDataText("");
        dailyCustBarChartM0.initLifecycle(this);
        dailyCustBarChartM0.setOnTouchListener((ChartTouchListener) new DailyConsumptionTouchListener(this, M0(), M0().getViewPortHandler().getMatrixTouch(), 3.0f, k1()));
        dailyCustBarChartM0.setForceDarkAllowed(false);
        P0().i(S0());
        P0().k(new Function4() { // from class: com.oplus.aiunit.vision.yt4
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return DailyConsumptionBaseFragment.B1(this.i, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), ((Long) obj3).longValue(), ((Long) obj4).longValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.zt4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DailyConsumptionBaseFragment.C1(this.i, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.au4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DailyConsumptionBaseFragment.L1(this.i);
            }
        });
        Q0().n.setOnClickListener(this);
        Q0().o.setOnClickListener(this);
        Q0().s.setOnClickListener(this);
        Q0().m.setOnClickListener(this);
        z1();
    }

    @NotNull
    public abstract ScrollMode k1();

    public final long n1(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        int i = b.$EnumSwitchMapping$0[k1().ordinal()];
        if (i == 1) {
            int value = date.getDayOfWeek().getValue();
            u45.Companion companion = u45.INSTANCE;
            LocalDate localDatePlusDays = date.plusDays(7 - value).plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            return companion.y(localDatePlusDays) - 1000;
        }
        if (i == 2) {
            u45.Companion companion2 = u45.INSTANCE;
            LocalDate localDatePlusDays2 = date.with(TemporalAdjusters.lastDayOfMonth()).plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
            return companion2.y(localDatePlusDays2) - 1000;
        }
        if (i == 3) {
            u45.Companion companion3 = u45.INSTANCE;
            LocalDate localDatePlusDays3 = date.with(TemporalAdjusters.lastDayOfYear()).plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays3, "plusDays(...)");
            return companion3.y(localDatePlusDays3) - 1000;
        }
        int value2 = date.getDayOfWeek().getValue();
        u45.Companion companion4 = u45.INSTANCE;
        LocalDate localDatePlusDays4 = date.plusDays(7 - value2).plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays4, "plusDays(...)");
        return companion4.y(localDatePlusDays4);
    }

    public final void n2(@NotNull DailyCustBarChart dailyCustBarChart) {
        Intrinsics.checkNotNullParameter(dailyCustBarChart, "<set-?>");
        this.barChart = dailyCustBarChart;
    }

    public final long o1(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        int i = b.$EnumSwitchMapping$0[k1().ordinal()];
        if (i == 1) {
            int value = date.getDayOfWeek().getValue();
            u45.Companion companion = u45.INSTANCE;
            LocalDate localDateMinusDays = date.minusDays(value - 1);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            return companion.y(localDateMinusDays);
        }
        if (i == 2) {
            u45.Companion companion2 = u45.INSTANCE;
            LocalDate localDateWith = date.with(TemporalAdjusters.firstDayOfMonth());
            Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
            return companion2.y(localDateWith);
        }
        if (i == 3) {
            u45.Companion companion3 = u45.INSTANCE;
            LocalDate localDateWith2 = date.with(TemporalAdjusters.firstDayOfYear());
            Intrinsics.checkNotNullExpressionValue(localDateWith2, "with(...)");
            return companion3.y(localDateWith2);
        }
        int value2 = date.getDayOfWeek().getValue();
        u45.Companion companion4 = u45.INSTANCE;
        LocalDate localDateMinusDays2 = date.minusDays(value2 - 1);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays2, "minusDays(...)");
        return companion4.y(localDateMinusDays2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R$id.iv_last) {
            B0(true);
            pqc.a().a("moduleid", 3).a("position1", 1).a("element", W0(this.lastStartTime, this.lastEndTime)).b();
        } else if (id == R$id.iv_next) {
            B0(false);
            pqc.a().a("moduleid", 3).a("position1", 2).a("element", W0(this.lastStartTime, this.lastEndTime)).b();
        } else if (id == R$id.tv_date || id == R$id.iv_down) {
            N2();
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = HealthDailyFragmentConsumptionBaseBinding.c(inflater, container, false);
        return Q0().getRoot();
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.isFirstLoad) {
            this.isFirstLoad = false;
        }
    }

    public final void p2(@NotNull w21 w21Var) {
        Intrinsics.checkNotNullParameter(w21Var, "<set-?>");
        this.barChartAttrHelper = w21Var;
    }

    public abstract long q1();

    @NotNull
    public final List<ConsumptionCompareData> r1() {
        return this.timeStampedDataList;
    }

    @NotNull
    public final ConsumptionHistoryViewModel s1() {
        ConsumptionHistoryViewModel consumptionHistoryViewModel = this.viewModel;
        if (consumptionHistoryViewModel != null) {
            return consumptionHistoryViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void s2(boolean z) {
        this.isChartShowReported = z;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void t1() {
        ((ConsumptionTargetViewModel) ViewModelProviders.of(this).get(ConsumptionTargetViewModel.class)).o().observe(this, this.consumptionObserver);
        ((ConsumptionGoalViewModel) ViewModelProviders.of(requireActivity()).get(ConsumptionGoalViewModel.class)).o().observe(this, this.consumptionObserver);
    }

    public final void t2(@Nullable ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper) {
        this.consumptionRecycleAttrHelper = consumptionRecycleAttrHelper;
    }

    public void v1() {
        M2((ConsumptionHistoryViewModel) ViewModelProviders.of(this).get(ConsumptionHistoryViewModel.class));
        u1();
    }

    public final void w2(long j) {
        this.dateStatusEndTime = j;
    }

    public final void x2(long j) {
        this.dateStatusStartTime = j;
    }

    public final void z2(long j) {
        this.defaultEndTime = j;
    }
}
