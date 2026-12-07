package com.heytap.health.bloodoxygen.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.CandleData;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.ICandleDataSet;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.heytap.databaseengine.model.Spo2Warning;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturationDataStat;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.ScrollListenerView;
import com.heytap.health.bloodoxygen.R$id;
import com.heytap.health.bloodoxygen.R$layout;
import com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment;
import com.heytap.health.bloodoxygen.util.BloodOxygenChartTouchListener;
import com.heytap.health.bloodoxygen.view.Spo2WarningView;
import com.heytap.health.bloodoxygen.viewmodel.BloodOxygenStoreViewModel;
import com.heytap.health.bloodoxygen.viewmodel.BloodOxygenViewModel;
import com.heytap.health.core.widget.charts.BloodOxCandleChart;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.HeartRateData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.health.storemodel.DataModel;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.ny0;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oy0;
import com.oplus.aiunit.vision.qy0;
import com.oplus.aiunit.vision.rlo;
import com.oplus.wearable.linkservice.sdk.Node;
import com.platform.account.webview.constant.Constants;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 Ý\u00012\u00020\u0001:\u0002Þ\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0082@¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J#\u0010*\u001a\u00020\u00042\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130(H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020\u00042\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0014¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u00042\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0004H\u0016¢\u0006\u0004\b8\u0010\u0003J\u001d\u0010;\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\u0013¢\u0006\u0004\b;\u0010\u001aJ\u0015\u0010=\u001a\u00020\u00042\u0006\u0010<\u001a\u00020 ¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\u00042\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,H$¢\u0006\u0004\b@\u00100J\u000f\u0010A\u001a\u00020\u0004H\u0016¢\u0006\u0004\bA\u0010\u0003J\u001b\u0010B\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002010(H&¢\u0006\u0004\bB\u0010CJ\u0019\u0010F\u001a\u00020\u00042\b\u0010E\u001a\u0004\u0018\u00010DH&¢\u0006\u0004\bF\u0010GJ\u001f\u0010H\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\u0013H\u0004¢\u0006\u0004\bH\u0010\u001aJ\u0017\u0010J\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\u0013H$¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\u0013H$¢\u0006\u0004\bL\u0010KJ\u000f\u0010M\u001a\u000201H&¢\u0006\u0004\bM\u00103J\u000f\u0010N\u001a\u00020\nH&¢\u0006\u0004\bN\u0010OJ\u001f\u0010P\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013H\u0004¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u0004H\u0016¢\u0006\u0004\bR\u0010\u0003R\"\u0010X\u001a\u00020$8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010'R\u0018\u0010[\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\"\u0010a\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010\u0016R\"\u0010e\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bb\u0010]\u001a\u0004\bc\u0010_\"\u0004\bd\u0010\u0016R\"\u0010i\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bf\u0010]\u001a\u0004\bg\u0010_\"\u0004\bh\u0010\u0016R\"\u0010m\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bj\u0010]\u001a\u0004\bk\u0010_\"\u0004\bl\u0010\u0016R\"\u0010s\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010>R\"\u0010u\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010o\u001a\u0004\bu\u0010q\"\u0004\bv\u0010>R\u001b\u0010|\u001a\u00020w8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\"\u0010~\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b}\u0010o\u001a\u0004\b~\u0010q\"\u0004\b\u007f\u0010>R&\u0010\u0081\u0001\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010o\u001a\u0005\b\u0081\u0001\u0010q\"\u0005\b\u0082\u0001\u0010>R&\u0010\u0084\u0001\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010o\u001a\u0005\b\u0084\u0001\u0010q\"\u0005\b\u0085\u0001\u0010>R*\u0010\u008d\u0001\u001a\u00030\u0086\u00018\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R,\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R,\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001c\u0010¡\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001c\u0010©\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001c\u0010«\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010¨\u0001R\u001c\u0010\u00ad\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010¨\u0001R\u001c\u0010¯\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¨\u0001R\u001c\u0010³\u0001\u001a\u0005\u0018\u00010°\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001c\u0010µ\u0001\u001a\u0005\u0018\u00010°\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010²\u0001R\u001c\u0010·\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010¨\u0001R\u001b\u0010º\u0001\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R,\u0010Â\u0001\u001a\u0005\u0018\u00010»\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Ä\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÃ\u0001\u0010]R!\u0010Ç\u0001\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u001c\u0010Ë\u0001\u001a\u0005\u0018\u00010È\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R,\u0010Ð\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Í\u00010,0Ì\u00018BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\bo\u0010y\u001a\u0006\bÎ\u0001\u0010Ï\u0001R\u0016\u0010Ò\u0001\u001a\u00020 8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÑ\u0001\u0010qR\u0016\u0010Ô\u0001\u001a\u00020$8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÓ\u0001\u0010VR\u0018\u0010Ø\u0001\u001a\u00030Õ\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÖ\u0001\u0010×\u0001R\u0016\u0010Ú\u0001\u001a\u00020\u00138DX\u0084\u0004¢\u0006\u0007\u001a\u0005\bÙ\u0001\u0010_R\u0016\u0010Ü\u0001\u001a\u00020\u00138DX\u0084\u0004¢\u0006\u0007\u001a\u0005\bÛ\u0001\u0010_¨\u0006á\u0001²\u0006\u000e\u0010à\u0001\u001a\u00030ß\u00018\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/bloodoxygen/ui/BloodOxygenHistoryBaseFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "q1", "z1", "O2", "s2", "K2", "Ljava/time/LocalDate;", "date", "h2", "(Ljava/time/LocalDate;)V", "Lkotlin/Function0;", "block", "Q0", "(Lkotlin/jvm/functions/Function0;)V", "r1", "", "defaultTime", "w2", "(J)V", "startTime", "endTime", Node.I_TAG, "(JJ)V", "H0", "", "startX", "P0", "(F)V", "", "isNextDate", "I0", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "spo2RangeStr", "P2", "(Ljava/lang/String;)V", "Lkotlin/Pair;", "timeRange", "R0", "(Lkotlin/Pair;)V", "", "Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturationDataStat;", "statData", "p2", "(Ljava/util/List;)V", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "visibleStartTime", "visibleEndTime", "U1", "isSelect", "m2", "(Z)V", "dataList", "Y1", "S2", "U0", "()Lkotlin/Pair;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "Z1", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "T2", "time", "k1", "(J)J", "j1", "M0", "W0", "()Ljava/time/LocalDate;", "o1", "(JJ)F", Constants.JS_ACTION_ON_RESUME, "n", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "J2", "TAG", "o", "Ljava/lang/Long;", "earliestDataTime", TtmlNode.TAG_P, "J", "X0", "()J", "setChartStartTime", "chartStartTime", "q", "V0", "setChartEndTime", "chartEndTime", "r", "c1", "E2", "lastStartTime", CmcdData.STREAMING_FORMAT_SS, "b1", "B2", "lastEndTime", "t", "Z", "getEmptyData", "()Z", "x2", "emptyData", "u", "isInAnimation", "z2", "Lcom/heytap/health/bloodoxygen/viewmodel/BloodOxygenViewModel;", "v", "Lkotlin/Lazy;", "n1", "()Lcom/heytap/health/bloodoxygen/viewmodel/BloodOxygenViewModel;", "viewModel", "w", "isViewInit", "setViewInit", "x", "isSelected", "setSelected", "y", "isResume", "setResume", "Lcom/heytap/health/core/widget/charts/BloodOxCandleChart;", "z", "Lcom/heytap/health/core/widget/charts/BloodOxCandleChart;", "T0", "()Lcom/heytap/health/core/widget/charts/BloodOxCandleChart;", "t2", "(Lcom/heytap/health/core/widget/charts/BloodOxCandleChart;)V", "candleChart", "Lcom/heytap/health/core/widget/charts/components/markerview/CommonMarkerView;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/health/core/widget/charts/components/markerview/CommonMarkerView;", "f1", "()Lcom/heytap/health/core/widget/charts/components/markerview/CommonMarkerView;", "H2", "(Lcom/heytap/health/core/widget/charts/components/markerview/CommonMarkerView;)V", "markerView", "Landroid/widget/LinearLayout;", "B", "Landroid/widget/LinearLayout;", "e1", "()Landroid/widget/LinearLayout;", "G2", "(Landroid/widget/LinearLayout;)V", "mLoadingLayout", "Lcom/heytap/health/base/view/ScrollListenerView;", "C", "Lcom/heytap/health/base/view/ScrollListenerView;", "scrollView", "Lcom/heytap/health/bloodoxygen/view/Spo2WarningView;", "D", "Lcom/heytap/health/bloodoxygen/view/Spo2WarningView;", "spo2WarningView", "Landroid/widget/TextView;", ExifInterface.LONGITUDE_EAST, "Landroid/widget/TextView;", "rangeValueLabelText", UserInfo.SEX_FEMALE, "rangeValueText", "G", "rangeValueUnitText", "H", "emptyValueText", "Landroid/widget/ImageView;", "I", "Landroid/widget/ImageView;", "lastDateBtn", "L", "nextDateBtn", "M", "dateText", "Q", "Landroid/view/View;", "dateDownText", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "R", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "getDialogFragment", "()Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "setDialogFragment", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)V", "dialogFragment", ExifInterface.LONGITUDE_WEST, "dataEndTime", "X", "Ljava/util/List;", "dataCache", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "Y", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyDetailConfig", "Landroidx/lifecycle/Observer;", "Lcom/heytap/databaseengine/model/Spo2Warning;", "i1", "()Landroidx/lifecycle/Observer;", "spo2WarningObserver", "N1", "isFromFamily", "getSsoid", "ssoid", "Lcom/heytap/health/bloodoxygen/ui/CalendarPanelFragment;", "S0", "()Lcom/heytap/health/bloodoxygen/ui/CalendarPanelFragment;", "calendarFragment", "a1", "defaultStartTime", "Z0", "defaultEndTime", "d0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/bloodoxygen/viewmodel/BloodOxygenStoreViewModel;", "storeViewModel", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodOxygenHistoryBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodOxygenHistoryBaseFragment.kt\ncom/heytap/health/bloodoxygen/ui/BloodOxygenHistoryBaseFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,714:1\n172#2,9:715\n1869#3,2:724\n1869#3,2:726\n*S KotlinDebug\n*F\n+ 1 BloodOxygenHistoryBaseFragment.kt\ncom/heytap/health/bloodoxygen/ui/BloodOxygenHistoryBaseFragment\n*L\n242#1:715,9\n315#1:724,2\n631#1:726,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class BloodOxygenHistoryBaseFragment extends BaseFragment {

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public CommonMarkerView markerView;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public LinearLayout mLoadingLayout;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public ScrollListenerView scrollView;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public Spo2WarningView spo2WarningView;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public TextView rangeValueLabelText;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public TextView rangeValueText;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public TextView rangeValueUnitText;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public TextView emptyValueText;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public ImageView lastDateBtn;

    /* renamed from: L, reason: from kotlin metadata */
    @Nullable
    public ImageView nextDateBtn;

    /* renamed from: M, reason: from kotlin metadata */
    @Nullable
    public TextView dateText;

    /* renamed from: Q, reason: from kotlin metadata */
    @Nullable
    public View dateDownText;

    /* renamed from: R, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment dialogFragment;

    /* renamed from: X, reason: from kotlin metadata */
    @Nullable
    public List<? extends BloodOxygenSaturationDataStat> dataCache;

    /* renamed from: Y, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyDetailConfig;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Long earliestDataTime;

    /* renamed from: q, reason: from kotlin metadata */
    public long chartEndTime;

    /* renamed from: r, reason: from kotlin metadata */
    public long lastStartTime;

    /* renamed from: s, reason: from kotlin metadata */
    public long lastEndTime;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean emptyData;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean isInAnimation;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean isViewInit;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean isSelected;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean isResume;

    /* renamed from: z, reason: from kotlin metadata */
    public BloodOxCandleChart candleChart;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public String TAG = "BloodOxygenHistoryBaseFragment";

    /* renamed from: p, reason: from kotlin metadata */
    public long chartStartTime = ny0.INSTANCE.d();

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.br1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BloodOxygenHistoryBaseFragment.U2(this.i);
        }
    });

    /* renamed from: W, reason: from kotlin metadata */
    public long dataEndTime = System.currentTimeMillis();

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public final Lazy spo2WarningObserver = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cr1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BloodOxygenHistoryBaseFragment.M2(this.i);
        }
    });

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/bloodoxygen/ui/BloodOxygenHistoryBaseFragment$b", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends SimpleChartGestureListener {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            BloodOxygenHistoryBaseFragment.this.Z1(state);
            BloodOxygenHistoryBaseFragment.this.S2();
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/bloodoxygen/ui/BloodOxygenHistoryBaseFragment$c", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements OnChartValueSelectedListener {
        public c() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            BloodOxygenHistoryBaseFragment.this.T0().setSelectedIndex(-1);
            BloodOxygenHistoryBaseFragment.this.S2();
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            oy0.a(BloodOxygenHistoryBaseFragment.this.getTAG(), "entry=" + e + " ; dataIndex=" + (h != null ? Integer.valueOf(h.getDataIndex()) : null) + " Highlight=" + h + " ");
            BloodOxygenHistoryBaseFragment.this.T0().setSelectedIndex(MathKt.roundToInt(e != null ? e.getX() : -1.0f));
            BloodOxygenHistoryBaseFragment.this.S2();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public d(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final void A1(BloodOxygenHistoryBaseFragment bloodOxygenHistoryBaseFragment, View view) {
        bloodOxygenHistoryBaseFragment.K2();
    }

    public static final void B1(BloodOxygenHistoryBaseFragment bloodOxygenHistoryBaseFragment, View view) {
        bloodOxygenHistoryBaseFragment.K2();
    }

    public static final void C1(BloodOxygenHistoryBaseFragment bloodOxygenHistoryBaseFragment, View view) {
        if (bloodOxygenHistoryBaseFragment.isInAnimation) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(bloodOxygenHistoryBaseFragment), null, null, new BloodOxygenHistoryBaseFragment$initMonitor$3$1(bloodOxygenHistoryBaseFragment, null), 3, null);
    }

    public static final Unit F0(BloodOxygenHistoryBaseFragment bloodOxygenHistoryBaseFragment, LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        oy0.a(bloodOxygenHistoryBaseFragment.TAG, "onClickDate date=" + date);
        bloodOxygenHistoryBaseFragment.h2(date);
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = bloodOxygenHistoryBaseFragment.dialogFragment;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        return Unit.INSTANCE;
    }

    private final void K2() {
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        FragmentActivity activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (fragments = supportFragmentManager.getFragments()) == null) {
            return;
        }
        for (Fragment fragment : fragments) {
            int iM0 = M0();
            if (iM0 != 0 ? iM0 != 1 ? iM0 != 2 ? false : fragment instanceof BloodOxygenYearFragment : fragment instanceof BloodOxygenMonthFragment : fragment instanceof BloodOxygenWeekFragment) {
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.dialogFragment;
                if (cOUIBottomSheetDialogFragment != null) {
                    cOUIBottomSheetDialogFragment.dismiss();
                }
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = new COUIBottomSheetDialogFragment();
                this.dialogFragment = cOUIBottomSheetDialogFragment2;
                Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment");
                CalendarPanelFragment calendarPanelFragmentS0 = ((BloodOxygenHistoryBaseFragment) fragment).S0();
                ny0.Companion companion = ny0.INSTANCE;
                long jG = companion.g(W0());
                Long l = this.earliestDataTime;
                calendarPanelFragmentS0.setSelectDate(companion.e(Math.max(jG, l != null ? l.longValue() : jG)));
                cOUIBottomSheetDialogFragment2.setMainPanelFragment(calendarPanelFragmentS0);
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    Q0(new Function0() { // from class: com.oplus.aiunit.vision.xq1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BloodOxygenHistoryBaseFragment.L2();
                        }
                    });
                    COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = this.dialogFragment;
                    if (cOUIBottomSheetDialogFragment3 != null) {
                        cOUIBottomSheetDialogFragment3.show(activity2.getSupportFragmentManager(), "calendarPanelfragment");
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    public static final Unit L0(boolean z, BloodOxygenHistoryBaseFragment bloodOxygenHistoryBaseFragment) {
        qy0 qy0VarA = qy0.INSTANCE.a();
        boolean z2 = !z;
        TextView textView = bloodOxygenHistoryBaseFragment.dateText;
        qy0VarA.i(z2, String.valueOf(textView != null ? textView.getText() : null));
        return Unit.INSTANCE;
    }

    public static final void L1(BloodOxygenHistoryBaseFragment bloodOxygenHistoryBaseFragment, View view) {
        if (bloodOxygenHistoryBaseFragment.isInAnimation) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(bloodOxygenHistoryBaseFragment), null, null, new BloodOxygenHistoryBaseFragment$initMonitor$4$1(bloodOxygenHistoryBaseFragment, null), 3, null);
    }

    public static final Unit L2() {
        qy0.INSTANCE.a().l();
        return Unit.INSTANCE;
    }

    public static final Observer M2(final BloodOxygenHistoryBaseFragment bloodOxygenHistoryBaseFragment) {
        return new Observer() { // from class: com.oplus.aiunit.vision.vq1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BloodOxygenHistoryBaseFragment.N2(this.i, (List) obj);
            }
        };
    }

    private final boolean N1() {
        return this.familyDetailConfig != null;
    }

    public static final void N2(BloodOxygenHistoryBaseFragment bloodOxygenHistoryBaseFragment, List spo2Warnings) {
        Intrinsics.checkNotNullParameter(spo2Warnings, "spo2Warnings");
        f2b.b("fetchSpo2Warning result:" + spo2Warnings.size() + "/" + bloodOxygenHistoryBaseFragment.M0());
        Spo2WarningView spo2WarningView = bloodOxygenHistoryBaseFragment.spo2WarningView;
        Intrinsics.checkNotNull(spo2WarningView);
        spo2WarningView.c(spo2Warnings, 1);
    }

    private final void O2() {
        R1(this.chartStartTime, this.chartEndTime);
        U1(a1(), Z0());
    }

    private final void Q0(Function0<Unit> block) {
        if (N1()) {
            return;
        }
        block.invoke();
    }

    public static final Unit S1(BloodOxygenHistoryBaseFragment bloodOxygenHistoryBaseFragment, List list) {
        BloodOxygenSaturationDataStat bloodOxygenSaturationDataStat;
        bloodOxygenHistoryBaseFragment.dataCache = list;
        if (list != null && (bloodOxygenSaturationDataStat = (BloodOxygenSaturationDataStat) CollectionsKt.getOrNull(list, 0)) != null) {
            Long lValueOf = Long.valueOf(h55.a(bloodOxygenSaturationDataStat.getDate()));
            bloodOxygenHistoryBaseFragment.earliestDataTime = lValueOf;
            Intrinsics.checkNotNull(lValueOf);
            bloodOxygenHistoryBaseFragment.chartStartTime = bloodOxygenHistoryBaseFragment.k1(lValueOf.longValue());
        }
        bloodOxygenHistoryBaseFragment.T2(bloodOxygenHistoryBaseFragment.a1(), bloodOxygenHistoryBaseFragment.Z0());
        oy0.c(bloodOxygenHistoryBaseFragment.TAG, "loadChartData: isShowed=" + bloodOxygenHistoryBaseFragment.isSelected);
        if (bloodOxygenHistoryBaseFragment.isSelected || bloodOxygenHistoryBaseFragment.isResume) {
            bloodOxygenHistoryBaseFragment.Y1(list);
            bloodOxygenHistoryBaseFragment.H0();
        }
        return Unit.INSTANCE;
    }

    public static final BloodOxygenViewModel U2(BloodOxygenHistoryBaseFragment bloodOxygenHistoryBaseFragment) {
        return (BloodOxygenViewModel) new ViewModelProvider(bloodOxygenHistoryBaseFragment).get(BloodOxygenViewModel.class);
    }

    public static final Unit X1(BloodOxygenHistoryBaseFragment bloodOxygenHistoryBaseFragment, List list) {
        bloodOxygenHistoryBaseFragment.p2(list);
        return Unit.INSTANCE;
    }

    private final String getSsoid() {
        String ssoid;
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
        if (familyMoreDataDetailConfigBean != null && (ssoid = familyMoreDataDetailConfigBean.getSsoid()) != null) {
            return ssoid;
        }
        String ssoid2 = bm.a().getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid2, "getSsoid(...)");
        return ssoid2;
    }

    private final void h2(LocalDate date) {
        ny0.Companion companion = ny0.INSTANCE;
        long jMax = Math.max(companion.g(date), this.chartStartTime);
        long jK1 = k1(jMax);
        long jJ1 = j1(jMax);
        double year = M0() == 2 ? (date.with(TemporalAdjusters.firstDayOfYear()).getYear() - companion.e(this.chartStartTime).getYear()) * 12 : T0().getXAxisTimeUnit().timeStampToUnitDouble(jK1);
        double dTimeStampToUnitDouble = T0().getXAxisTimeUnit().timeStampToUnitDouble(jMax) - T0().getXAxisOffset();
        T0().highlightValue((Highlight) null, true);
        float f = 2;
        T0().moveToDataX(year - (T0().getBarWidth() / f), 0.0f, YAxis.AxisDependency.LEFT);
        T0().setYAxisLabel(o1(jK1, jJ1));
        P0((float) ((year - (T0().getBarWidth() / f)) - T0().getXAxisOffset()));
        oy0.a(this.TAG, "onDateSelect date=" + date + "; visibleStartTime=" + companion.e(jK1) + " startOffset=" + year + "; selectOffset=" + dTimeStampToUnitDouble + "; xStart=" + T0().getXAxisOffset());
        U1(jK1, jJ1);
        T2(jK1, jJ1);
    }

    public static final Unit n2(BloodOxygenHistoryBaseFragment bloodOxygenHistoryBaseFragment) {
        qy0 qy0VarA = qy0.INSTANCE.a();
        int iM0 = bloodOxygenHistoryBaseFragment.M0();
        Spo2WarningView spo2WarningView = bloodOxygenHistoryBaseFragment.spo2WarningView;
        boolean z = false;
        if (spo2WarningView != null && spo2WarningView.getIsSupportSpo2Warning()) {
            z = true;
        }
        qy0VarA.o(iM0, z);
        return Unit.INSTANCE;
    }

    private final void q1() {
        Bundle arguments = getArguments();
        this.familyDetailConfig = (FamilyMoreDataDetailConfigBean) (arguments != null ? arguments.getSerializable("ARGUMENT_MORE_DATA_DETAIL") : null);
        n1().B(getSsoid());
    }

    public static final String s1(int i, double d2) {
        return c3d.h((int) d2);
    }

    private final void s2() {
        if (!(T0().getAnimator() instanceof CustomChartAnimator)) {
            T0().getAnimator().setPhaseY(0.0f);
            return;
        }
        ChartAnimator animator = T0().getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.animator.CustomChartAnimator");
        ((CustomChartAnimator) animator).resetChartYAxisToZeroState();
    }

    public static final BloodOxygenStoreViewModel t1(Lazy<BloodOxygenStoreViewModel> lazy) {
        return lazy.getValue();
    }

    public static final Unit u1(BloodOxygenHistoryBaseFragment bloodOxygenHistoryBaseFragment, Long l) {
        Intrinsics.checkNotNull(l);
        bloodOxygenHistoryBaseFragment.w2(l.longValue());
        bloodOxygenHistoryBaseFragment.O2();
        return Unit.INSTANCE;
    }

    public static final Unit v1() {
        return Unit.INSTANCE;
    }

    private final void z1() {
        ((CommonScrollTopLineView) g0(R$id.vp_line)).o(getContext(), this.scrollView);
        TextView textView = this.dateText;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gr1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BloodOxygenHistoryBaseFragment.A1(this.i, view);
                }
            });
        }
        View view = this.dateDownText;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hr1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BloodOxygenHistoryBaseFragment.B1(this.i, view2);
                }
            });
        }
        ImageView imageView = this.nextDateBtn;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tq1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BloodOxygenHistoryBaseFragment.C1(this.i, view2);
                }
            });
        }
        ImageView imageView2 = this.lastDateBtn;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.uq1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BloodOxygenHistoryBaseFragment.L1(this.i, view2);
                }
            });
        }
    }

    public final void B2(long j) {
        this.lastEndTime = j;
    }

    public final void E2(long j) {
        this.lastStartTime = j;
    }

    public void G2(@Nullable LinearLayout linearLayout) {
        this.mLoadingLayout = linearLayout;
    }

    public final void H0() {
        float fTimeStampToUnitDouble;
        float barWidth;
        float lowestVisibleX = T0().getLowestVisibleX();
        double lowestVisibleValueX = T0().getLowestVisibleValueX();
        double xAxisOffset = T0().getXAxisOffset();
        if (M0() == 2) {
            ny0.Companion companion = ny0.INSTANCE;
            fTimeStampToUnitDouble = (companion.e(a1()).getYear() - companion.e(this.chartStartTime).getYear()) * 12;
            barWidth = T0().getBarWidth();
        } else {
            fTimeStampToUnitDouble = (float) T0().getXAxisTimeUnit().timeStampToUnitDouble(a1());
            barWidth = T0().getBarWidth();
        }
        float f = fTimeStampToUnitDouble - barWidth;
        oy0.a(this.TAG, "animationChartOnFragmentShow() startX=" + lowestVisibleX + " startValueX=" + lowestVisibleValueX + " defaultStartX=" + f + " startOffset=" + xAxisOffset);
        if (lowestVisibleX <= 0.0f) {
            lowestVisibleX = (float) (f - lowestVisibleValueX);
        }
        P0(lowestVisibleX);
    }

    public void H2(@Nullable CommonMarkerView commonMarkerView) {
        this.markerView = commonMarkerView;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object I0(final boolean z, Continuation<? super Unit> continuation) {
        BloodOxygenHistoryBaseFragment$changePager$1 bloodOxygenHistoryBaseFragment$changePager$1;
        if (continuation instanceof BloodOxygenHistoryBaseFragment$changePager$1) {
            bloodOxygenHistoryBaseFragment$changePager$1 = (BloodOxygenHistoryBaseFragment$changePager$1) continuation;
            int i = bloodOxygenHistoryBaseFragment$changePager$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bloodOxygenHistoryBaseFragment$changePager$1.label = i - Integer.MIN_VALUE;
            } else {
                bloodOxygenHistoryBaseFragment$changePager$1 = new BloodOxygenHistoryBaseFragment$changePager$1(this, continuation);
            }
        }
        Object obj = bloodOxygenHistoryBaseFragment$changePager$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bloodOxygenHistoryBaseFragment$changePager$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            double lowestVisibleValueX = T0().getLowestVisibleValueX();
            Pair<Integer, Integer> pairU0 = U0();
            int iIntValue = pairU0.component1().intValue();
            int iIntValue2 = pairU0.component2().intValue();
            int i3 = z ? iIntValue2 : iIntValue;
            oy0.a(this.TAG, "changePager visibleStartValue=" + lowestVisibleValueX + "; offset=" + i3 + "; ");
            double d2 = ((double) i3) + lowestVisibleValueX;
            T0().moveToDataX(d2, 0.0f, YAxis.AxisDependency.LEFT);
            P0((float) (d2 - T0().getXAxisOffset()));
            bloodOxygenHistoryBaseFragment$changePager$1.Z$0 = z;
            bloodOxygenHistoryBaseFragment$changePager$1.D$0 = lowestVisibleValueX;
            bloodOxygenHistoryBaseFragment$changePager$1.I$0 = iIntValue;
            bloodOxygenHistoryBaseFragment$changePager$1.I$1 = iIntValue2;
            bloodOxygenHistoryBaseFragment$changePager$1.I$2 = i3;
            bloodOxygenHistoryBaseFragment$changePager$1.label = 1;
            if (DelayKt.delay(50L, bloodOxygenHistoryBaseFragment$changePager$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = bloodOxygenHistoryBaseFragment$changePager$1.Z$0;
            ResultKt.throwOnFailure(obj);
        }
        Z1(null);
        T0().highlightValue((Highlight) null, true);
        Q0(new Function0() { // from class: com.oplus.aiunit.vision.sq1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BloodOxygenHistoryBaseFragment.L0(z, this);
            }
        });
        return Unit.INSTANCE;
    }

    public final void J2(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.TAG = str;
    }

    public abstract int M0();

    public final void P0(float startX) {
        int labelCount = T0().getXAxis().getLabelCount();
        oy0.a(this.TAG, "doChartAnimation() startX=" + startX + " xcount=" + labelCount);
        T0().animateWaveY(Float.valueOf(startX), Float.valueOf(startX + ((float) labelCount)));
    }

    public final void P2(String spo2RangeStr) {
        if (TextUtils.isEmpty(spo2RangeStr)) {
            TextView textView = this.emptyValueText;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.rangeValueText;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = this.rangeValueUnitText;
            if (textView3 != null) {
                textView3.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView4 = this.emptyValueText;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        TextView textView5 = this.rangeValueText;
        if (textView5 != null) {
            textView5.setVisibility(0);
        }
        TextView textView6 = this.rangeValueText;
        if (textView6 != null) {
            textView6.setText(spo2RangeStr);
        }
        TextView textView7 = this.rangeValueUnitText;
        if (textView7 != null) {
            textView7.setVisibility(0);
        }
    }

    public final void R0(Pair<Long, Long> timeRange) {
        n1().t(timeRange.getFirst().longValue(), timeRange.getSecond().longValue(), M0()).observe(this, i1());
    }

    public final void R1(long startTime, long endTime) {
        n1().A(startTime, endTime, M0() == 2 ? 6 : 4).observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.er1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BloodOxygenHistoryBaseFragment.S1(this.i, (List) obj);
            }
        }));
    }

    public final CalendarPanelFragment S0() {
        return new CalendarPanelFragment(getSsoid(), null, this.earliestDataTime, new Function1() { // from class: com.oplus.aiunit.vision.yq1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BloodOxygenHistoryBaseFragment.F0(this.i, (LocalDate) obj);
            }
        }, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void S2() {
        boolean z;
        float fCeil = (float) Math.ceil(T0().getLowestVisibleX());
        float fFloor = (float) Math.floor(T0().getHighestVisibleX());
        double xAxisOffset = T0().getXAxisOffset();
        int selectedIndex = T0().getSelectedIndex();
        oy0.a(this.TAG, "updateRangeValueVisible() xStart=" + xAxisOffset + " low=" + fCeil + "; high=" + fFloor + "; selectedIndex=" + T0().getSelectedIndex() + " ");
        if (selectedIndex >= 0) {
            float f = selectedIndex;
            z = f >= fCeil && f <= fFloor;
        }
        TextView textView = this.rangeValueUnitText;
        Float fValueOf = textView != null ? Float.valueOf(textView.getAlpha()) : null;
        float f2 = z ? 0.0f : 1.0f;
        if (Intrinsics.areEqual(fValueOf, f2)) {
            return;
        }
        TextView textView2 = this.rangeValueUnitText;
        if (textView2 != null) {
            textView2.setAlpha(f2);
        }
        TextView textView3 = this.rangeValueText;
        if (textView3 != null) {
            textView3.setAlpha(f2);
        }
        TextView textView4 = this.rangeValueLabelText;
        if (textView4 != null) {
            textView4.setAlpha(f2);
        }
        TextView textView5 = this.emptyValueText;
        if (textView5 != null) {
            textView5.setAlpha(f2);
        }
    }

    @NotNull
    public final BloodOxCandleChart T0() {
        BloodOxCandleChart bloodOxCandleChart = this.candleChart;
        if (bloodOxCandleChart != null) {
            return bloodOxCandleChart;
        }
        Intrinsics.throwUninitializedPropertyAccessException("candleChart");
        return null;
    }

    public final void T2(long visibleStartTime, long visibleEndTime) {
        String strD;
        ny0.Companion companion = ny0.INSTANCE;
        LocalDate localDateE = companion.e(visibleStartTime);
        LocalDate localDateE2 = companion.e(visibleEndTime);
        oy0.a(this.TAG, "updateTimeRangeText() startDate=" + localDateE + "; endDate=" + localDateE2 + " ");
        LocalDate localDateE3 = companion.e(this.chartStartTime);
        LocalDate localDateE4 = companion.e(this.chartEndTime);
        oy0.c(this.TAG, "timeRange currentStart=" + localDateE + "; boDataStart=" + localDateE3 + " ");
        oy0.c(this.TAG, "timeRange currentEnd=" + localDateE2 + "; boDataEnd=" + localDateE4);
        if (M0() == 2) {
            ImageView imageView = this.lastDateBtn;
            if (imageView != null) {
                imageView.setVisibility((localDateE.getYear() == localDateE3.getYear() && localDateE.getMonthValue() == 1) ? 4 : 0);
            }
            ImageView imageView2 = this.nextDateBtn;
            if (imageView2 != null) {
                imageView2.setVisibility((localDateE2.getYear() == localDateE4.getYear() && localDateE2.getMonthValue() == 12) ? 4 : 0);
            }
        } else {
            ImageView imageView3 = this.lastDateBtn;
            if (imageView3 != null) {
                imageView3.setVisibility((localDateE.getYear() == localDateE3.getYear() && localDateE.getDayOfYear() == localDateE3.getDayOfYear()) ? 4 : 0);
            }
            ImageView imageView4 = this.nextDateBtn;
            if (imageView4 != null) {
                imageView4.setVisibility((localDateE2.getYear() == localDateE4.getYear() && localDateE2.getDayOfYear() == localDateE4.getDayOfYear()) ? 4 : 0);
            }
        }
        boolean z = companion.a().getYear() == localDateE.getYear();
        int iM0 = M0();
        if (iM0 != 1) {
            if (iM0 != 2) {
                if (z) {
                    strD = op9.d(visibleStartTime, "MMMd") + "-" + op9.d(visibleEndTime, "MMMd");
                } else {
                    strD = op9.d(visibleStartTime, "yyyMMMd") + "-" + op9.d(visibleEndTime, "yyyMMMd");
                }
            } else if (W0().getMonthValue() == 1 || localDateE.getMonthValue() == 1) {
                strD = op9.d(visibleStartTime, "yyy");
                Intrinsics.checkNotNull(strD);
            } else {
                strD = op9.d(visibleStartTime, "yyyMMM") + "-" + op9.d(visibleEndTime, "yyyMMM");
            }
        } else if (W0().getDayOfMonth() == 1 || localDateE.getDayOfMonth() == 1) {
            strD = op9.d(visibleStartTime, "yyyMMM");
            Intrinsics.checkNotNull(strD);
        } else if (z) {
            strD = op9.d(visibleStartTime, "MMMd") + "-" + op9.d(visibleEndTime, "MMMd");
        } else {
            strD = op9.d(visibleStartTime, "yyyMMMd") + "-" + op9.d(visibleEndTime, "yyyMMMd");
        }
        TextView textView = this.dateText;
        if (textView != null) {
            textView.setText(strD);
        }
        R0(TuplesKt.to(Long.valueOf(visibleStartTime), Long.valueOf(visibleEndTime)));
    }

    @NotNull
    public abstract Pair<Integer, Integer> U0();

    public final void U1(long visibleStartTime, long visibleEndTime) {
        oy0.a(this.TAG, "loadStatData() visibleStartTime=" + visibleStartTime + " ");
        List<? extends BloodOxygenSaturationDataStat> list = this.dataCache;
        if (list == null || list.isEmpty()) {
            n1().A(visibleStartTime, visibleEndTime, 8).observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.fr1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BloodOxygenHistoryBaseFragment.X1(this.i, (List) obj);
                }
            }));
            return;
        }
        List<? extends BloodOxygenSaturationDataStat> list2 = this.dataCache;
        Intrinsics.checkNotNull(list2);
        int iMin = 101;
        int iMax = -1;
        for (BloodOxygenSaturationDataStat bloodOxygenSaturationDataStat : list2) {
            long jA = h55.a(bloodOxygenSaturationDataStat.getDate());
            if (visibleStartTime <= jA && jA <= visibleEndTime) {
                iMin = Math.min(bloodOxygenSaturationDataStat.getMinBloodOxygenSaturation(), iMin);
                iMax = Math.max(bloodOxygenSaturationDataStat.getMaxBloodOxygenSaturation(), iMax);
            }
        }
        if (iMin > 100 || iMax <= 0) {
            P2("");
        } else {
            P2(c3d.c(iMin, iMax));
        }
        oy0.a(this.TAG, "loadStatData() dateCache = min=" + iMin + " max=" + iMax + " ");
    }

    /* renamed from: V0, reason: from getter */
    public final long getChartEndTime() {
        return this.chartEndTime;
    }

    @NotNull
    public abstract LocalDate W0();

    /* renamed from: X0, reason: from getter */
    public final long getChartStartTime() {
        return this.chartStartTime;
    }

    public abstract void Y1(@Nullable List<? extends BloodOxygenSaturationDataStat> dataList);

    public final long Z0() {
        return j1(a1());
    }

    public abstract void Z1(@Nullable ChartScrollState state);

    public final long a1() {
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
        return k1(familyMoreDataDetailConfigBean != null ? familyMoreDataDetailConfigBean.getDayTime() : this.dataEndTime);
    }

    /* renamed from: b1, reason: from getter */
    public final long getLastEndTime() {
        return this.lastEndTime;
    }

    /* renamed from: c1, reason: from getter */
    public final long getLastStartTime() {
        return this.lastStartTime;
    }

    @Nullable
    /* renamed from: e1, reason: from getter */
    public LinearLayout getMLoadingLayout() {
        return this.mLoadingLayout;
    }

    @Nullable
    /* renamed from: f1, reason: from getter */
    public CommonMarkerView getMarkerView() {
        return this.markerView;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getLayout() {
        return R$layout.health_blood_oxygen_fragment_history_base;
    }

    public final Observer<List<Spo2Warning>> i1() {
        return (Observer) this.spo2WarningObserver.getValue();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        if (N1()) {
            FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
            Intrinsics.checkNotNull(familyMoreDataDetailConfigBean);
            w2(familyMoreDataDetailConfigBean.getDayTime());
            O2();
        } else {
            final Function0 function0 = null;
            Lazy lazyCreateViewModelLazy = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(BloodOxygenStoreViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment$initData$$inlined$activityViewModels$default$1
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ViewModelStore invoke() {
                    ViewModelStore store = this.requireActivity().getStore();
                    Intrinsics.checkNotNullExpressionValue(store, "requireActivity().viewModelStore");
                    return store;
                }
            }, new Function0<CreationExtras>() { // from class: com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment$initData$$inlined$activityViewModels$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final CreationExtras invoke() {
                    CreationExtras creationExtras;
                    Function0 function02 = function0;
                    if (function02 != null && (creationExtras = (CreationExtras) function02.invoke()) != null) {
                        return creationExtras;
                    }
                    CreationExtras defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                    return defaultViewModelCreationExtras;
                }
            }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment$initData$$inlined$activityViewModels$default$3
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ViewModelProvider.Factory invoke() {
                    ViewModelProvider.Factory defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                    return defaultViewModelProviderFactory;
                }
            });
            t1(lazyCreateViewModelLazy).r(DataModel.LAST);
            t1(lazyCreateViewModelLazy).p().observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.zq1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BloodOxygenHistoryBaseFragment.u1(this.i, (Long) obj);
                }
            }));
        }
        Q0(new Function0() { // from class: com.oplus.aiunit.vision.ar1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BloodOxygenHistoryBaseFragment.v1();
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        q1();
        G2((LinearLayout) view.findViewById(R$id.rank_loading_layout));
        View viewFindViewById = view.findViewById(R$id.view_blood_oxygen_candle_chart);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        t2((BloodOxCandleChart) viewFindViewById);
        int i = R$id.spo2_warning_view;
        this.spo2WarningView = (Spo2WarningView) view.findViewById(i);
        this.scrollView = (ScrollListenerView) view.findViewById(R$id.scrollview);
        this.rangeValueLabelText = (TextView) view.findViewById(R$id.tv_range_label);
        this.rangeValueText = (TextView) view.findViewById(R$id.tv_range_value);
        this.rangeValueUnitText = (TextView) view.findViewById(R$id.tv_range_value_unit);
        this.emptyValueText = (TextView) view.findViewById(R$id.tv_empty_value);
        this.dateText = (TextView) view.findViewById(R$id.tv_title_date);
        this.dateDownText = view.findViewById(R$id.iv_down);
        this.lastDateBtn = (ImageView) view.findViewById(R$id.iv_last);
        this.nextDateBtn = (ImageView) view.findViewById(R$id.iv_next);
        this.isViewInit = true;
        rlo.d(this, view.findViewById(R$id.top_view));
        rlo.d(this, view.findViewById(R$id.cl_chart));
        rlo.d(this, view.findViewById(i));
        z1();
        r1();
        TextView textView = (TextView) view.findViewById(R$id.tv_blood_oxygen_normal_value);
        if (textView != null) {
            textView.setText("\u202a≥" + c3d.h(90) + "\u202c");
        }
        TextView textView2 = (TextView) view.findViewById(R$id.tv_blood_oxygen_low_value);
        if (textView2 != null) {
            textView2.setText(c3d.a(70, 89));
        }
    }

    public abstract long j1(long time);

    public abstract long k1(long time);

    public final void m2(boolean isSelect) {
        List<? extends BloodOxygenSaturationDataStat> list;
        if (this.isViewInit) {
            if (!isSelect) {
                s2();
                T0().highlightValue((Highlight) null, true);
                return;
            }
            Q0(new Function0() { // from class: com.oplus.aiunit.vision.wq1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BloodOxygenHistoryBaseFragment.n2(this.i);
                }
            });
            if (!this.isSelected && (list = this.dataCache) != null) {
                Y1(list);
            }
            this.isSelected = true;
            H0();
        }
    }

    @NotNull
    public final BloodOxygenViewModel n1() {
        return (BloodOxygenViewModel) this.viewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float o1(long startTime, long endTime) {
        List<T> dataSets;
        if (T0().getData() != 0 && (dataSets = ((CandleData) T0().getData()).getDataSets()) != 0 && dataSets.size() != 0) {
            ICandleDataSet iCandleDataSet = (ICandleDataSet) dataSets.get(0);
            if (iCandleDataSet != null && iCandleDataSet.getEntryCount() != 0) {
                Object data = ((CandleEntry) iCandleDataSet.getEntryForIndex(0)).getData();
                if ((data instanceof HeartRateData ? (HeartRateData) data : null) == null) {
                    return 0.0f;
                }
                int entryCount = iCandleDataSet.getEntryCount();
                float f = 0.0f;
                for (int i = 0; i < entryCount; i++) {
                    Object data2 = ((CandleEntry) iCandleDataSet.getEntryForIndex(i)).getData();
                    Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.HeartRateData");
                    HeartRateData heartRateData = (HeartRateData) data2;
                    long timestamp = heartRateData.getTimestamp();
                    if (startTime <= timestamp && timestamp <= endTime && (heartRateData.getMinimum() != 0 || heartRateData.getMaximum() != 0)) {
                        float minimum = heartRateData.getMinimum();
                        if (minimum < f || f == 0.0f) {
                            f = minimum;
                        }
                    }
                }
                return f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        oy0.a(this.TAG, "onResume()");
        this.isResume = true;
    }

    public final void p2(List<? extends BloodOxygenSaturationDataStat> statData) {
        if (statData == null || statData.isEmpty()) {
            P2("");
            return;
        }
        BloodOxygenSaturationDataStat bloodOxygenSaturationDataStat = statData.get(0);
        bloodOxygenSaturationDataStat.getAverageBloodOxygenSaturation();
        P2(c3d.c(bloodOxygenSaturationDataStat.getMinBloodOxygenSaturation(), bloodOxygenSaturationDataStat.getMaxBloodOxygenSaturation()));
    }

    public final void r1() {
        T0().initLifecycle(this);
        T0().setShowYAxisStartLine(true);
        T0().setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.dr1
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return BloodOxygenHistoryBaseFragment.s1(i, d2);
            }
        });
        T0().setTopOffset(78.0f);
        T0().setOnChartGestureListener(new b());
        T0().setOnTouchListener((ChartTouchListener) new BloodOxygenChartTouchListener(this, T0(), T0().getViewPortHandler().getMatrixTouch(), 3.0f, M0()));
        T0().setOnChartValueSelectedListener(new c());
        s2();
    }

    public final void t2(@NotNull BloodOxCandleChart bloodOxCandleChart) {
        Intrinsics.checkNotNullParameter(bloodOxCandleChart, "<set-?>");
        this.candleChart = bloodOxCandleChart;
    }

    public final void w2(long defaultTime) {
        long jH;
        oy0.c(this.TAG, "prepareFetchData: " + defaultTime);
        if (defaultTime == Long.MIN_VALUE) {
            ny0.Companion companion = ny0.INSTANCE;
            LocalDateTime localDateTimeOf = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);
            Intrinsics.checkNotNullExpressionValue(localDateTimeOf, "of(...)");
            jH = companion.h(localDateTimeOf);
        } else {
            LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(defaultTime), ZoneId.systemDefault());
            ny0.Companion companion2 = ny0.INSTANCE;
            LocalDateTime localDateTimeOf2 = LocalDateTime.of(localDateTimeOfInstant.toLocalDate(), LocalTime.MAX);
            Intrinsics.checkNotNullExpressionValue(localDateTimeOf2, "of(...)");
            jH = companion2.h(localDateTimeOf2);
        }
        this.dataEndTime = jH;
        this.chartEndTime = j1(System.currentTimeMillis());
        oy0.c(this.TAG, "initLastDataTime: defaultStartTime" + a1() + "; endTime=" + this.chartEndTime + "; ");
    }

    public final void x2(boolean z) {
        this.emptyData = z;
    }

    public final void z2(boolean z) {
        this.isInAnimation = z;
    }
}
