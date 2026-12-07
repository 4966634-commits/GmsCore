package com.heytap.health.step.detail.ui.stephistory2.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.text.Spannable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.detail.bean.StepChartType;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.b;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment;
import com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag;
import com.heytap.health.step.detail.ui.stephistory2.view.StepRecycleAttrHelper;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.WeekPair;
import com.oplus.aiunit.vision.a8l;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gsn;
import com.oplus.aiunit.vision.j9e;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pda;
import com.oplus.aiunit.vision.qc7;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.xdn;
import com.oplus.wearable.linkservice.sdk.Node;
import java.time.LocalDate;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u0000 À\u00012\u00020\u00012\u00020\u0002:\u0006Á\u0001Â\u0001Ã\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010!\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010\u0004J\u0019\u0010&\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010\u0004J\r\u0010)\u001a\u00020\u000b¢\u0006\u0004\b)\u0010\u0004J\r\u0010*\u001a\u00020\u000b¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u000bH&¢\u0006\u0004\b+\u0010\u0004J\r\u0010,\u001a\u00020\u000b¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u000bH\u0016¢\u0006\u0004\b-\u0010\u0004J\r\u0010.\u001a\u00020\u000b¢\u0006\u0004\b.\u0010\u0004J\u0015\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000bH\u0016¢\u0006\u0004\b3\u0010\u0004J\r\u00104\u001a\u00020\u000b¢\u0006\u0004\b4\u0010\u0004J\u0015\u00108\u001a\u0002072\u0006\u00106\u001a\u000205¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H&¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020:H&¢\u0006\u0004\b=\u0010<J)\u0010A\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020:2\u0006\u0010?\u001a\u00020:2\b\b\u0002\u0010@\u001a\u00020\tH\u0016¢\u0006\u0004\bA\u0010BJ\u001f\u0010C\u001a\u0002052\u0006\u0010>\u001a\u00020:2\u0006\u0010?\u001a\u00020:H\u0016¢\u0006\u0004\bC\u0010DJ\r\u0010F\u001a\u00020E¢\u0006\u0004\bF\u0010GJ/\u0010M\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u00072\u0006\u0010I\u001a\u00020\u00072\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020JH\u0016¢\u0006\u0004\bM\u0010NJ\u001f\u0010Q\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u0007H\u0016¢\u0006\u0004\bQ\u0010RJ\r\u0010T\u001a\u00020S¢\u0006\u0004\bT\u0010UJN\u0010[\u001a \u0012\u0004\u0012\u00020Y\u0012\n\u0012\b\u0012\u0004\u0012\u00020Y0Z\u0012\n\u0012\b\u0012\u0004\u0012\u00020Y0Z0X2\u0006\u0010V\u001a\u00020:2\u0006\u0010W\u001a\u00020:2\u0006\u0010>\u001a\u00020:2\u0006\u0010?\u001a\u00020:H\u0096@¢\u0006\u0004\b[\u0010\\J'\u0010^\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u00072\u0006\u0010I\u001a\u00020\u00072\u0006\u0010]\u001a\u00020EH\u0016¢\u0006\u0004\b^\u0010_J\u001f\u0010`\u001a\u00020\u000b2\u0006\u0010]\u001a\u00020E2\b\b\u0002\u0010@\u001a\u00020\t¢\u0006\u0004\b`\u0010aJ!\u0010b\u001a\u00020\u000b2\u0006\u0010]\u001a\u00020E2\b\b\u0002\u0010@\u001a\u00020\tH\u0016¢\u0006\u0004\bb\u0010aJ\u001d\u0010c\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u00072\u0006\u0010I\u001a\u00020\u0007¢\u0006\u0004\bc\u0010RJ\u001f\u0010e\u001a\u00020\u000b2\u0006\u0010d\u001a\u00020\u001a2\u0006\u0010]\u001a\u00020EH\u0016¢\u0006\u0004\be\u0010fJ\u0019\u0010g\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\bg\u0010hJ3\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070l2\u0006\u0010i\u001a\u00020:2\u0006\u0010j\u001a\u00020\u001a2\u0006\u0010k\u001a\u00020\u0017H\u0016¢\u0006\u0004\bm\u0010nJ\u001d\u0010q\u001a\u00020\u000b2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u000b0oH\u0004¢\u0006\u0004\bq\u0010rR\u001b\u0010\u0006\u001a\u00020s8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u001b\u0010|\u001a\u00020x8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010u\u001a\u0004\bz\u0010{R\u001d\u0010\u0081\u0001\u001a\u00020}8FX\u0086\u0084\u0002¢\u0006\r\n\u0004\b~\u0010u\u001a\u0005\b\u007f\u0010\u0080\u0001R,\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R \u0010\u008e\u0001\u001a\u00030\u008a\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u008b\u0001\u0010u\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R \u0010\u0093\u0001\u001a\u00030\u008f\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0090\u0001\u0010u\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R)\u0010\u009a\u0001\u001a\u00020J8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R)\u0010\u009e\u0001\u001a\u00020J8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u0095\u0001\u001a\u0006\b\u009c\u0001\u0010\u0097\u0001\"\u0006\b\u009d\u0001\u0010\u0099\u0001R,\u0010¦\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R)\u0010ª\u0001\u001a\u00020J8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b§\u0001\u0010\u0095\u0001\u001a\u0006\b¨\u0001\u0010\u0097\u0001\"\u0006\b©\u0001\u0010\u0099\u0001R(\u0010°\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0005\b\u00ad\u0001\u0010\u001c\"\u0006\b®\u0001\u0010¯\u0001R(\u0010´\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b±\u0001\u0010¬\u0001\u001a\u0005\b²\u0001\u0010\u001c\"\u0006\b³\u0001\u0010¯\u0001R,\u0010¼\u0001\u001a\u0005\u0018\u00010µ\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R\u0017\u0010¿\u0001\u001a\u00020\t8DX\u0084\u0004¢\u0006\b\u001a\u0006\b½\u0001\u0010¾\u0001¨\u0006Ä\u0001"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag;", "Lcom/heytap/health/base/base/BaseFragment;", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$a;", "<init>", "()V", "Lcom/heytap/health/core/widget/charts/HealthBarChart;", "chart", "", "entryX", "", "isLongPress", "", "P2", "(Lcom/heytap/health/core/widget/charts/HealthBarChart;FZ)V", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "T0", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)Lcom/coui/appcompat/panel/COUIPanelFragment;", "G0", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "U0", "()Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "Lcom/heytap/health/step/detail/bean/StepChartType;", "Z0", "()Lcom/heytap/health/step/detail/bean/StepChartType;", "", "h0", "()I", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "M0", "Z1", "U1", "initView", "(Landroid/view/View;)V", "parseIntent", "m2", "h2", "G2", "v1", "initData", "L2", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "u1", "(Landroidx/recyclerview/widget/RecyclerView;)V", "s1", "O2", "", "text", "", "n1", "(Ljava/lang/String;)Ljava/lang/CharSequence;", "Ljava/time/LocalDate;", "k1", "()Ljava/time/LocalDate;", "j1", "startDate", "endDate", "isPatch", "p2", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Z)V", "H0", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/ggp;", "a1", "()Lcom/oplus/aiunit/vision/ggp;", "lowX", "highX", "", "startTime", "endTime", "Y1", "(FFJJ)V", "motionX", "motionY", "X1", "(FF)V", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag$a;", "X0", "()Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag$a;", "lastWeekStartDay", "lastWeekEndDay", "Lkotlin/Triple;", "Lcom/oplus/aiunit/vision/zdl;", "", "Q0", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "weekPair", "n2", "(FFLcom/oplus/aiunit/vision/ggp;)V", "x2", "(Lcom/oplus/aiunit/vision/ggp;Z)V", "t2", "E2", "goal", "B2", "(ILcom/oplus/aiunit/vision/ggp;)V", "S0", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$a;", "jumpDate", "dateRange", "chartType", "Lkotlin/Pair;", "S1", "(Ljava/time/LocalDate;ILcom/heytap/health/step/detail/bean/StepChartType;)Lkotlin/Pair;", "Lkotlin/Function0;", "block", "P0", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "n", "Lkotlin/Lazy;", "V0", "()Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "Lcom/oplus/aiunit/vision/xdn;", "o", "q1", "()Lcom/oplus/aiunit/vision/xdn;", "timeControl", "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", TtmlNode.TAG_P, "getDetailViewModel", "()Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", "detailViewModel", "Lcom/heytap/health/step/detail/ui/stephistory2/view/StepRecycleAttrHelper;", "q", "Lcom/heytap/health/step/detail/ui/stephistory2/view/StepRecycleAttrHelper;", "o1", "()Lcom/heytap/health/step/detail/ui/stephistory2/view/StepRecycleAttrHelper;", "setStepRecycleAttrHelper", "(Lcom/heytap/health/step/detail/ui/stephistory2/view/StepRecycleAttrHelper;)V", "stepRecycleAttrHelper", "Lcom/oplus/aiunit/vision/gsn;", "r", "r1", "()Lcom/oplus/aiunit/vision/gsn;", "trackUtil", "Lcom/oplus/aiunit/vision/pda;", CmcdData.STREAMING_FORMAT_SS, "c1", "()Lcom/oplus/aiunit/vision/pda;", "intentHandler", "t", "J", "i1", "()J", "K2", "(J)V", "lastStartTime", "u", "f1", "J2", "lastEndTime", "Lcom/oplus/aiunit/vision/a8l;", "v", "Lcom/oplus/aiunit/vision/a8l;", "W0", "()Lcom/oplus/aiunit/vision/a8l;", "setChartAttrHelper", "(Lcom/oplus/aiunit/vision/a8l;)V", "chartAttrHelper", "w", "e1", "setJumpTime", "jumpTime", "x", "I", "getTab", "setTab", "(I)V", "tab", "y", "b1", "H2", "dataFetchProgress", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "z", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "getFamilyDetailConfig", "()Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "setFamilyDetailConfig", "(Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "familyDetailConfig", Node.I_TAG, "()Z", "isFromFamily", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "DataFetchProgress", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public abstract class StepDetailBaseFrag extends BaseFragment implements CalendarPanelFragment.a {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final long B;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public StepRecycleAttrHelper stepRecycleAttrHelper;

    /* renamed from: t, reason: from kotlin metadata */
    public long lastStartTime;

    /* renamed from: u, reason: from kotlin metadata */
    public long lastEndTime;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public a8l chartAttrHelper;

    /* renamed from: x, reason: from kotlin metadata */
    public int tab;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyDetailConfig;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy chart = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.y8l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailBaseFrag.I0(this.i);
        }
    });

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy timeControl = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.z8l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailBaseFrag.T2();
        }
    });

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy detailViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.a9l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailBaseFrag.L0(this.i);
        }
    });

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy trackUtil = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.b9l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailBaseFrag.U2();
        }
    });

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy intentHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.c9l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailBaseFrag.N1();
        }
    });

    /* renamed from: w, reason: from kotlin metadata */
    public long jumpTime = B;

    /* renamed from: y, reason: from kotlin metadata */
    public int dataFetchProgress = DataFetchProgress.NOT_BACK.getProgress();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag$DataFetchProgress;", "", "progress", "", "<init>", "(Ljava/lang/String;II)V", "getProgress", "()I", "NOT_BACK", "DAY_LESS", "ALL_BACK", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DataFetchProgress {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DataFetchProgress[] $VALUES;
        private final int progress;
        public static final DataFetchProgress NOT_BACK = new DataFetchProgress("NOT_BACK", 0, 0);
        public static final DataFetchProgress DAY_LESS = new DataFetchProgress("DAY_LESS", 1, 1);
        public static final DataFetchProgress ALL_BACK = new DataFetchProgress("ALL_BACK", 2, 2);

        private static final /* synthetic */ DataFetchProgress[] $values() {
            return new DataFetchProgress[]{NOT_BACK, DAY_LESS, ALL_BACK};
        }

        static {
            DataFetchProgress[] dataFetchProgressArr$values = $values();
            $VALUES = dataFetchProgressArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(dataFetchProgressArr$values);
        }

        private DataFetchProgress(String str, int i, int i2) {
            this.progress = i2;
        }

        @NotNull
        public static EnumEntries<DataFetchProgress> getEntries() {
            return $ENTRIES;
        }

        public static DataFetchProgress valueOf(String str) {
            return (DataFetchProgress) Enum.valueOf(DataFetchProgress.class, str);
        }

        public static DataFetchProgress[] values() {
            return (DataFetchProgress[]) $VALUES.clone();
        }

        public final int getProgress() {
            return this.progress;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010 R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010 R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010$\u001a\u0004\b!\u0010%\"\u0004\b&\u0010'R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b\u001c\u0010*\"\u0004\b+\u0010,R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0018\u001a\u0004\b(\u0010\u0019\"\u0004\b-\u0010\u001b¨\u0006."}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag$a;", "", "", "barWidth", "", "xLabelCount", "yLabelCount", "Lcom/heytap/health/core/widget/charts/data/TimeUnit;", "timeUnit", "Lcom/heytap/health/step/detail/bean/StepChartType;", "chartType", "xOffsetInYAxis", "<init>", "(FIILcom/heytap/health/core/widget/charts/data/TimeUnit;Lcom/heytap/health/step/detail/bean/StepChartType;F)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "()F", "setBarWidth", "(F)V", "b", "I", "d", "setXLabelCount", "(I)V", "c", "f", "setYLabelCount", "Lcom/heytap/health/core/widget/charts/data/TimeUnit;", "()Lcom/heytap/health/core/widget/charts/data/TimeUnit;", "setTimeUnit", "(Lcom/heytap/health/core/widget/charts/data/TimeUnit;)V", "e", "Lcom/heytap/health/step/detail/bean/StepChartType;", "()Lcom/heytap/health/step/detail/bean/StepChartType;", "setChartType", "(Lcom/heytap/health/step/detail/bean/StepChartType;)V", "setXOffsetInYAxis", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag$a, reason: from toString */
    public static final /* data */ class ChartStat {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public float barWidth;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public int xLabelCount;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public int yLabelCount;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public TimeUnit timeUnit;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public StepChartType chartType;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public float xOffsetInYAxis;

        public ChartStat() {
            this(0.0f, 0, 0, null, null, 0.0f, 63, null);
        }

        /* renamed from: a, reason: from getter */
        public final float getBarWidth() {
            return this.barWidth;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final StepChartType getChartType() {
            return this.chartType;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final TimeUnit getTimeUnit() {
            return this.timeUnit;
        }

        /* renamed from: d, reason: from getter */
        public final int getXLabelCount() {
            return this.xLabelCount;
        }

        /* renamed from: e, reason: from getter */
        public final float getXOffsetInYAxis() {
            return this.xOffsetInYAxis;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChartStat)) {
                return false;
            }
            ChartStat chartStat = (ChartStat) other;
            return Float.compare(this.barWidth, chartStat.barWidth) == 0 && this.xLabelCount == chartStat.xLabelCount && this.yLabelCount == chartStat.yLabelCount && this.timeUnit == chartStat.timeUnit && this.chartType == chartStat.chartType && Float.compare(this.xOffsetInYAxis, chartStat.xOffsetInYAxis) == 0;
        }

        /* renamed from: f, reason: from getter */
        public final int getYLabelCount() {
            return this.yLabelCount;
        }

        public int hashCode() {
            return (((((((((Float.hashCode(this.barWidth) * 31) + Integer.hashCode(this.xLabelCount)) * 31) + Integer.hashCode(this.yLabelCount)) * 31) + this.timeUnit.hashCode()) * 31) + this.chartType.hashCode()) * 31) + Float.hashCode(this.xOffsetInYAxis);
        }

        @NotNull
        public String toString() {
            return "ChartStat(barWidth=" + this.barWidth + ", xLabelCount=" + this.xLabelCount + ", yLabelCount=" + this.yLabelCount + ", timeUnit=" + this.timeUnit + ", chartType=" + this.chartType + ", xOffsetInYAxis=" + this.xOffsetInYAxis + ")";
        }

        public ChartStat(float f, int i, int i2, @NotNull TimeUnit timeUnit, @NotNull StepChartType chartType, float f2) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            Intrinsics.checkNotNullParameter(chartType, "chartType");
            this.barWidth = f;
            this.xLabelCount = i;
            this.yLabelCount = i2;
            this.timeUnit = timeUnit;
            this.chartType = chartType;
            this.xOffsetInYAxis = f2;
        }

        public /* synthetic */ ChartStat(float f, int i, int i2, TimeUnit timeUnit, StepChartType stepChartType, float f2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0.5f : f, (i3 & 2) != 0 ? 7 : i, (i3 & 4) != 0 ? 3 : i2, (i3 & 8) != 0 ? TimeUnit.DAY : timeUnit, (i3 & 16) != 0 ? StepChartType.WEEK : stepChartType, (i3 & 32) != 0 ? 3.0f : f2);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag$b;", "", "<init>", "()V", "", "DEFAULT_JUMP_TIME", "J", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()J", "", "TAG", "Ljava/lang/String;", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a() {
            return StepDetailBaseFrag.B;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BaseItemView.CARD_MODE.values().length];
            try {
                iArr[BaseItemView.CARD_MODE.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BaseItemView.CARD_MODE.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BaseItemView.CARD_MODE.YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        B = b.m(localDateNow);
    }

    public static final Unit A1(StepDetailBaseFrag stepDetailBaseFrag, float f, float f2, long j, long j2) {
        stepDetailBaseFrag.Y1(f, f2, j, j2);
        return Unit.INSTANCE;
    }

    public static final Unit B1(StepDetailBaseFrag stepDetailBaseFrag, float f, float f2) {
        stepDetailBaseFrag.X1(f, f2);
        return Unit.INSTANCE;
    }

    public static final void C1(StepDetailBaseFrag stepDetailBaseFrag, View view) {
        stepDetailBaseFrag.L2();
    }

    public static final HealthTimeXBarChart I0(StepDetailBaseFrag stepDetailBaseFrag) {
        return (HealthTimeXBarChart) stepDetailBaseFrag.g0(R$id.week_chart);
    }

    public static final StepDetailViewModel L0(StepDetailBaseFrag stepDetailBaseFrag) {
        FragmentActivity fragmentActivityRequireActivity = stepDetailBaseFrag.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (StepDetailViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(StepDetailViewModel.class);
    }

    public static final void L1(StepDetailBaseFrag stepDetailBaseFrag, View view) {
        stepDetailBaseFrag.L2();
    }

    public static final Unit M2(final StepDetailBaseFrag stepDetailBaseFrag) {
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        cOUIBottomSheetDialogFragment.setDraggable(false);
        cOUIBottomSheetDialogFragment.setMainPanelFragment(stepDetailBaseFrag.T0(cOUIBottomSheetDialogFragment));
        FragmentActivity activity = stepDetailBaseFrag.getActivity();
        if (activity != null) {
            stepDetailBaseFrag.P0(new Function0() { // from class: com.oplus.aiunit.vision.t8l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StepDetailBaseFrag.N2(this.i);
                }
            });
            cOUIBottomSheetDialogFragment.show(activity.getSupportFragmentManager(), "calendarPanelFragment");
        }
        return Unit.INSTANCE;
    }

    public static final pda N1() {
        return new pda();
    }

    public static final Unit N2(StepDetailBaseFrag stepDetailBaseFrag) {
        stepDetailBaseFrag.r1().j();
        return Unit.INSTANCE;
    }

    private final void P2(HealthBarChart chart, float entryX, boolean isLongPress) {
        if (entryX == -1.0f) {
            ((Group) g0(R$id.header_text_group)).setVisibility(0);
            chart.highlightValue((Highlight) null, true);
            chart.setHighlightPerTapEnabled(false);
        } else {
            ((Group) g0(R$id.header_text_group)).setVisibility(4);
            chart.highlightValue(entryX, 0);
            if (!isLongPress) {
                chart.animateMarker(false);
            }
            chart.setHighlightPerTapEnabled(false);
        }
    }

    public static /* synthetic */ Object R0(StepDetailBaseFrag stepDetailBaseFrag, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, Continuation<? super Triple<StepStat, ? extends List<StepStat>, ? extends List<StepStat>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new StepDetailBaseFrag$fetchRangeStat$2(stepDetailBaseFrag, localDate3, localDate4, localDate, localDate2, null), continuation);
    }

    public static /* synthetic */ void S2(StepDetailBaseFrag stepDetailBaseFrag, HealthBarChart healthBarChart, float f, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showHeader");
        }
        if ((i & 2) != 0) {
            f = -1.0f;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        stepDetailBaseFrag.P2(healthBarChart, f, z);
    }

    private final COUIPanelFragment T0(COUIBottomSheetDialogFragment dialogFragment) {
        CalendarPanelFragment.a aVarS0 = S0(dialogFragment);
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
        return new CalendarPanelFragment(aVarS0, familyMoreDataDetailConfigBean != null ? familyMoreDataDetailConfigBean.getSsoid() : null);
    }

    public static final xdn T2() {
        return new xdn(java.util.concurrent.TimeUnit.SECONDS);
    }

    public static final gsn U2() {
        return new gsn();
    }

    private final pda c1() {
        return (pda) this.intentHandler.getValue();
    }

    public static /* synthetic */ void s2(StepDetailBaseFrag stepDetailBaseFrag, LocalDate localDate, LocalDate localDate2, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshHeader");
        }
        if ((i & 4) != 0) {
            z = false;
        }
        stepDetailBaseFrag.p2(localDate, localDate2, z);
    }

    public static final Unit t1(StepDetailBaseFrag stepDetailBaseFrag) {
        stepDetailBaseFrag.G2();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void w2(StepDetailBaseFrag stepDetailBaseFrag, WeekPair weekPair, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshStatView");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        stepDetailBaseFrag.t2(weekPair, z);
    }

    public static final Unit z1(StepDetailBaseFrag stepDetailBaseFrag) {
        ((Group) stepDetailBaseFrag.g0(R$id.header_text_group)).setVisibility(4);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void z2(StepDetailBaseFrag stepDetailBaseFrag, WeekPair weekPair, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshViewExceptChart");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        stepDetailBaseFrag.x2(weekPair, z);
    }

    public void B2(int goal, @NotNull WeekPair weekPair) {
        Intrinsics.checkNotNullParameter(weekPair, "weekPair");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new StepDetailBaseFrag$refreshViewOnSetGoalSuccess$1(weekPair, this, null), 3, null);
    }

    public final void E2(float lowX, float highX) {
        f2b.o("StepDetailBaseFrag", "refreshYAxis lowX:" + lowX + ", highX:" + highX + "}");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new StepDetailBaseFrag$refreshYAxis$1(this, lowX, highX, null), 3, null);
    }

    public final void G0() {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator interpolator2;
        TextView textView = (TextView) g0(R$id.week_steps);
        TextView textView2 = (TextView) g0(R$id.week_total_step);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = textView.animate();
        if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(333L)) != null && (interpolator2 = duration2.setInterpolator(AnimatorUtil.INSTANCE.getCommonInterpolator())) != null) {
            interpolator2.start();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = textView2.animate();
        if (viewPropertyAnimatorAnimate2 == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate2.alpha(1.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(333L)) == null || (interpolator = duration.setInterpolator(AnimatorUtil.INSTANCE.getCommonInterpolator())) == null) {
            return;
        }
        interpolator.start();
    }

    public abstract void G2();

    @NotNull
    public String H0(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        int year = startDate.getYear();
        a.Companion companion = a.INSTANCE;
        if (year == companion.s().getYear() && endDate.getYear() == companion.s().getYear()) {
            return b.n(startDate) + "-" + b.n(endDate);
        }
        return b.s(startDate) + "-" + b.s(endDate);
    }

    public final void H2(int i) {
        this.dataFetchProgress = i;
    }

    public final void J2(long j) {
        this.lastEndTime = j;
    }

    public final void K2(long j) {
        this.lastStartTime = j;
    }

    public final void L2() {
        q1().a(1, new Function0() { // from class: com.oplus.aiunit.vision.s8l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailBaseFrag.M2(this.i);
            }
        });
    }

    public void M0() {
        boolean z = this.chartAttrHelper == null;
        f2b.o("StepDetailBaseFrag", "doAnimation,chartAttrHelper == null:" + z + ",dataFetchProgress:" + this.dataFetchProgress);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new StepDetailBaseFrag$doAnimation$1(this, null), 3, null);
    }

    public final void O2() {
        if (qc7.a()) {
            S2(this, V0(), -1.0f, false, 4, null);
        }
    }

    public final void P0(@NotNull Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (R1()) {
            return;
        }
        block.invoke();
    }

    @Nullable
    public Object Q0(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, @NotNull LocalDate localDate3, @NotNull LocalDate localDate4, @NotNull Continuation<? super Triple<StepStat, ? extends List<StepStat>, ? extends List<StepStat>>> continuation) {
        return R0(this, localDate, localDate2, localDate3, localDate4, continuation);
    }

    public final boolean R1() {
        return this.familyDetailConfig != null;
    }

    @NotNull
    public abstract CalendarPanelFragment.a S0(@Nullable COUIBottomSheetDialogFragment dialogFragment);

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public Pair<Float, Float> S1(@NotNull LocalDate jumpDate, int dateRange, @NotNull StepChartType chartType) {
        Intrinsics.checkNotNullParameter(jumpDate, "jumpDate");
        Intrinsics.checkNotNullParameter(chartType, "chartType");
        a8l a8lVar = this.chartAttrHelper;
        float fH = a8lVar != null ? a8lVar.h(jumpDate) : ((BarData) V0().getData()).getXMax() - dateRange;
        float f = dateRange;
        float f2 = fH + f;
        V0().moveViewToX(fH);
        a8l a8lVar2 = this.chartAttrHelper;
        float fK = a8lVar2 != null ? a8lVar2.k(fH, f2) : RangesKt.coerceAtLeast(((BarData) V0().getData()).getYMax(), 0.0f);
        f2b.o("StepDetailBaseFrag", "week fetch data end, xMinRange:" + (V0().getXAxisMaximum() - f) + " to " + V0().getXAxisMaximum() + ",xMaxInRange:" + fK);
        a8l a8lVar3 = this.chartAttrHelper;
        if (a8lVar3 != null) {
            a8lVar3.E(chartType, fK);
        }
        return TuplesKt.to(Float.valueOf(fH), Float.valueOf(f2));
    }

    public final BaseItemView.CARD_MODE U0() {
        return this instanceof StepDetailYearFrag ? BaseItemView.CARD_MODE.YEAR : this instanceof StepDetailWeekFrag ? BaseItemView.CARD_MODE.WEEK : this instanceof StepDetailMonthFrag ? BaseItemView.CARD_MODE.MONTH : BaseItemView.CARD_MODE.DAY;
    }

    public void U1() {
        f2b.o("StepDetailBaseFrag", "onAroundFragmentUnSelected:" + this);
        a8l a8lVar = this.chartAttrHelper;
        if (a8lVar != null) {
            a8lVar.B();
        }
        O2();
    }

    @NotNull
    public final HealthTimeXBarChart V0() {
        Object value = this.chart.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (HealthTimeXBarChart) value;
    }

    @Nullable
    /* renamed from: W0, reason: from getter */
    public final a8l getChartAttrHelper() {
        return this.chartAttrHelper;
    }

    @NotNull
    public final ChartStat X0() {
        if (this instanceof StepDetailMonthFrag) {
            return new ChartStat(0.0f, 5, 0, null, StepChartType.MONTH, 4.0f, 13, null);
        }
        if (this instanceof StepDetailYearFrag) {
            return new ChartStat(0.0f, 12, 0, null, StepChartType.YEAR, 4.0f, 13, null);
        }
        return new ChartStat(0.0f, 0, 0, null, null, 0.0f, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void X1(float motionX, float motionY) {
        a8l a8lVar = this.chartAttrHelper;
        if (a8lVar == null || !a8lVar.y(motionX, motionY)) {
            a8l a8lVar2 = this.chartAttrHelper;
            if (!Intrinsics.areEqual(a8lVar2 != null ? Float.valueOf(a8lVar2.A(motionX, motionY, 0.5f)) : null, -1.0f)) {
                a8l a8lVar3 = this.chartAttrHelper;
                float fA = a8lVar3 != null ? a8lVar3.A(motionX, motionY, 0.5f) : -1.0f;
                float f = fA;
                S2(this, V0(), f == ((BarEntry) ((IBarDataSet) ((BarData) V0().getData()).getDataSetByIndex(0)).getEntryForXValue(fA, 0.0f)).getX() ? f : -1.0f, false, 4, null);
                return;
            }
        }
        S2(this, V0(), -1.0f, false, 4, null);
    }

    public void Y1(float lowX, float highX, long startTime, long endTime) {
        S2(this, V0(), -1.0f, false, 4, null);
    }

    public final StepChartType Z0() {
        return this instanceof StepDetailDayFrag ? StepChartType.DAY : this instanceof StepDetailWeekFrag ? StepChartType.WEEK : this instanceof StepDetailMonthFrag ? StepChartType.MONTH : StepChartType.YEAR;
    }

    public void Z1() {
        f2b.o("StepDetailBaseFrag", "onFragmentSelected:" + this);
        M0();
    }

    @NotNull
    public final WeekPair a1() {
        LocalDate localDate = V0().getLowestVisiableDate().toLocalDate();
        int i = c.$EnumSwitchMapping$0[U0().ordinal()];
        if (i == 1) {
            LocalDate localDatePlusDays = localDate.plusDays(6L);
            a.Companion companion = a.INSTANCE;
            Intrinsics.checkNotNull(localDate);
            Intrinsics.checkNotNull(localDatePlusDays);
            return companion.r(localDate, localDatePlusDays);
        }
        if (i == 2) {
            LocalDate localDatePlusDays2 = localDate.plusDays(30L);
            a.Companion companion2 = a.INSTANCE;
            Intrinsics.checkNotNull(localDate);
            Intrinsics.checkNotNull(localDatePlusDays2);
            return companion2.l(localDate, localDatePlusDays2);
        }
        if (i == 3) {
            LocalDate localDateK1 = k1();
            float f = 2;
            LocalDate localDatePlusMonths = localDateK1.plusMonths(MathKt.roundToInt(V0().getLowestVisibleValueX() + (V0().getBarWidth() / f) + V0().getExtraXAxisSpace()));
            LocalDate localDatePlusMonths2 = localDateK1.plusMonths(MathKt.roundToInt((V0().getHighestVisibleValueX() - (V0().getBarWidth() / f)) - V0().getExtraXAxisSpace()));
            a.Companion companion3 = a.INSTANCE;
            Intrinsics.checkNotNull(localDatePlusMonths);
            Intrinsics.checkNotNull(localDatePlusMonths2);
            return companion3.t(localDatePlusMonths, localDatePlusMonths2);
        }
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        LocalDate localDateNow2 = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
        LocalDate localDateNow3 = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow3, "now(...)");
        LocalDate localDateNow4 = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow4, "now(...)");
        return new WeekPair(localDateNow, localDateNow2, localDateNow3, localDateNow4);
    }

    /* renamed from: b1, reason: from getter */
    public final int getDataFetchProgress() {
        return this.dataFetchProgress;
    }

    /* renamed from: e1, reason: from getter */
    public final long getJumpTime() {
        return this.jumpTime;
    }

    /* renamed from: f1, reason: from getter */
    public final long getLastEndTime() {
        return this.lastEndTime;
    }

    @NotNull
    public final StepDetailViewModel getDetailViewModel() {
        return (StepDetailViewModel) this.detailViewModel.getValue();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getLayout() {
        return R$layout.step_fragment_step_detail_week;
    }

    public final void h2() {
        this.jumpTime = c1().b(this, R1(), U0());
    }

    /* renamed from: i1, reason: from getter */
    public final long getLastStartTime() {
        return this.lastStartTime;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        parseIntent();
        P0(new Function0() { // from class: com.oplus.aiunit.vision.r8l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailBaseFrag.t1(this.i);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        this.stepRecycleAttrHelper = new StepRecycleAttrHelper(getContext(), U0(), R1());
        ((TextView) g0(R$id.step_date)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.q8l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StepDetailBaseFrag.C1(this.i, view2);
            }
        });
        ((ImageView) g0(R$id.iv_down)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.u8l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StepDetailBaseFrag.L1(this.i, view2);
            }
        });
        ChartStat chartStatX0 = X0();
        a8l a8lVar = new a8l(V0(), chartStatX0.getChartType());
        a8lVar.r(chartStatX0, new Function4() { // from class: com.oplus.aiunit.vision.v8l
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return StepDetailBaseFrag.A1(this.i, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), ((Long) obj3).longValue(), ((Long) obj4).longValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.w8l
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return StepDetailBaseFrag.B1(this.i, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.x8l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailBaseFrag.z1(this.i);
            }
        });
        this.chartAttrHelper = a8lVar;
        s1();
        v1();
        rlo.d(this, g0(R$id.top_view));
    }

    @NotNull
    public abstract LocalDate j1();

    @NotNull
    public abstract LocalDate k1();

    public final void m2() {
        Intent intent;
        String stringExtra;
        try {
            h2();
            FragmentActivity activity = getActivity();
            this.tab = (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("tab")) == null) ? 0 : Integer.parseInt(stringExtra);
        } catch (Exception e) {
            f2b.g("StepDetailBaseFrag", "parseWeekIntent error:" + e);
        }
    }

    @NotNull
    public final CharSequence n1(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Spannable spannableA = new j9e.a(V0().getContext(), text).h(ViewCompat.MEASURED_STATE_MASK).i(2).j(oth.n(V0().getContext(), 34.0f)).g().a();
        Intrinsics.checkNotNullExpressionValue(spannableA, "getText(...)");
        return spannableA;
    }

    public void n2(float lowX, float highX, @NotNull WeekPair weekPair) {
        Intrinsics.checkNotNullParameter(weekPair, "weekPair");
        LocalDate startDate = weekPair.getStartDate();
        LocalDate endDate = weekPair.getEndDate();
        E2(lowX, highX);
        w2(this, weekPair, false, 2, null);
        s2(this, startDate, endDate, false, 4, null);
    }

    @Nullable
    /* renamed from: o1, reason: from getter */
    public final StepRecycleAttrHelper getStepRecycleAttrHelper() {
        return this.stepRecycleAttrHelper;
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        String ssoid;
        Intrinsics.checkNotNullParameter(view, "view");
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBeanA = c1().a(this);
        this.familyDetailConfig = familyMoreDataDetailConfigBeanA;
        if (familyMoreDataDetailConfigBeanA != null && (ssoid = familyMoreDataDetailConfigBeanA.getSsoid()) != null) {
            getDetailViewModel().R0(ssoid);
        }
        super.onViewCreated(view, savedInstanceState);
    }

    public void p2(@NotNull LocalDate startDate, @NotNull LocalDate endDate, boolean isPatch) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        f2b.o("StepDetailBaseFrag", "refreshHeader:" + startDate + "-" + endDate + "}");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new StepDetailBaseFrag$refreshHeader$1(this, startDate, endDate, isPatch, null), 3, null);
    }

    public void parseIntent() {
        m2();
    }

    public final xdn q1() {
        return (xdn) this.timeControl.getValue();
    }

    @NotNull
    public final gsn r1() {
        return (gsn) this.trackUtil.getValue();
    }

    public void s1() {
    }

    public void t2(@NotNull WeekPair weekPair, boolean isPatch) {
        Intrinsics.checkNotNullParameter(weekPair, "weekPair");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new StepDetailBaseFrag$refreshStatView$1(this, weekPair.getBeforeStartDate(), weekPair.getBeforeEndDate(), isPatch, weekPair.getStartDate(), weekPair.getEndDate(), null), 3, null);
    }

    public final void u1(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        StepRecycleAttrHelper stepRecycleAttrHelper = this.stepRecycleAttrHelper;
        if (stepRecycleAttrHelper != null) {
            StepRecycleAttrHelper.r(stepRecycleAttrHelper, recyclerView, null, 2, null);
        }
    }

    public final void v1() {
        ((CommonScrollTopLineView) g0(R$id.vp_line)).m(getContext(), (NestedScrollView) g0(R$id.vp_view));
    }

    public final void x2(@NotNull WeekPair weekPair, boolean isPatch) {
        Intrinsics.checkNotNullParameter(weekPair, "weekPair");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new StepDetailBaseFrag$refreshViewExceptChart$1(weekPair, this, isPatch, null), 3, null);
    }
}
