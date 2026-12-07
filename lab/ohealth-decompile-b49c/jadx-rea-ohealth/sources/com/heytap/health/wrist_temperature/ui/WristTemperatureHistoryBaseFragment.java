package com.heytap.health.wrist_temperature.ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.DashPathEffect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.health.storemodel.DataModel;
import com.heytap.health.wrist_temperature.R$id;
import com.heytap.health.wrist_temperature.R$layout;
import com.heytap.health.wrist_temperature.R$string;
import com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment;
import com.heytap.health.wrist_temperature.util.ChartType;
import com.heytap.health.wrist_temperature.view.WristHistoryChartTouchListener;
import com.heytap.health.wrist_temperature.view.WristTemperatureChart;
import com.heytap.health.wrist_temperature.viewmodel.WristHistoryViewModel;
import com.heytap.health.wrist_temperature.viewmodel.WristStoreViewMode;
import com.oplus.aiunit.vision.a1o;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iwp;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ly8;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.xfl;
import com.oplus.aiunit.vision.yfl;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0011\b&\u0018\u0000 æ\u00012\u00020\u0001:\u0002ç\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u001d\u0010#\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H$¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H$¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0004H$¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010*\u001a\u00020)H$¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0004H$¢\u0006\u0004\b,\u0010\u0003J\u001f\u0010-\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H$¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00042\u0006\u0010/\u001a\u00020%H&¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0016H\u0014¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0016H\u0014¢\u0006\u0004\b5\u00104J\u0017\u00106\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0016H\u0014¢\u0006\u0004\b6\u00104J\u0017\u00107\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0016H\u0014¢\u0006\u0004\b7\u00104J\u0017\u00108\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0016H\u0014¢\u0006\u0004\b8\u00104J\u0017\u00109\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0016H\u0014¢\u0006\u0004\b9\u00104J\u0017\u0010<\u001a\u00020\u00162\u0006\u0010;\u001a\u00020:H\u0014¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020:2\u0006\u00102\u001a\u00020\u0016H\u0014¢\u0006\u0004\b>\u0010?J#\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0014¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\u00132\u0006\u0010C\u001a\u00020\u0016H\u0014¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\u00162\u0006\u0010F\u001a\u00020\u0013H\u0014¢\u0006\u0004\bG\u0010HJ3\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0014¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0007¢\u0006\u0004\bL\u0010.J\r\u0010M\u001a\u00020\u0004¢\u0006\u0004\bM\u0010\u0003J\r\u0010N\u001a\u00020\u0004¢\u0006\u0004\bN\u0010\u0003R\"\u0010V\u001a\u00020O8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010Z\u001a\u00020O8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bW\u0010Q\u001a\u0004\bX\u0010S\"\u0004\bY\u0010UR\"\u0010b\u001a\u00020[8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010QR\"\u0010l\u001a\u00020e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010p\u001a\u00020[8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bm\u0010]\u001a\u0004\bn\u0010_\"\u0004\bo\u0010aR\"\u0010t\u001a\u00020[8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bq\u0010]\u001a\u0004\br\u0010_\"\u0004\bs\u0010aR\"\u0010x\u001a\u00020[8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bu\u0010]\u001a\u0004\bv\u0010_\"\u0004\bw\u0010aR\"\u0010|\u001a\u00020[8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\by\u0010]\u001a\u0004\bz\u0010_\"\u0004\b{\u0010aR\u0017\u0010\u0080\u0001\u001a\u00020}8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR'\u0010\u0085\u0001\u001a\u00020\u001e8\u0006@\u0006X\u0086.¢\u0006\u0016\n\u0005\bF\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0005\b\u0084\u0001\u0010!R&\u0010\u0089\u0001\u001a\u00020e8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010g\u001a\u0005\b\u0087\u0001\u0010i\"\u0005\b\u0088\u0001\u0010kR*\u0010\u0091\u0001\u001a\u00030\u008a\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R)\u0010\u0098\u0001\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R)\u0010\u009c\u0001\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u0093\u0001\u001a\u0006\b\u009a\u0001\u0010\u0095\u0001\"\u0006\b\u009b\u0001\u0010\u0097\u0001R)\u0010 \u0001\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009d\u0001\u0010\u0093\u0001\u001a\u0006\b\u009e\u0001\u0010\u0095\u0001\"\u0006\b\u009f\u0001\u0010\u0097\u0001R*\u0010¨\u0001\u001a\u00030¡\u00018\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R6\u0010°\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100©\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R*\u0010¸\u0001\u001a\u00030±\u00018\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R-\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0004@\u0004X\u0084.¢\u0006\u0017\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0005\b½\u0001\u0010$R(\u0010Ã\u0001\u001a\u00020\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b¾\u0001\u0010¿\u0001\u001a\u0005\bÀ\u0001\u0010\u001d\"\u0006\bÁ\u0001\u0010Â\u0001R(\u0010Æ\u0001\u001a\u00020\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b¿\u0001\u0010¿\u0001\u001a\u0005\bÄ\u0001\u0010\u001d\"\u0006\bÅ\u0001\u0010Â\u0001R*\u0010Î\u0001\u001a\u00030Ç\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R*\u0010Ò\u0001\u001a\u00030Ç\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÏ\u0001\u0010É\u0001\u001a\u0006\bÐ\u0001\u0010Ë\u0001\"\u0006\bÑ\u0001\u0010Í\u0001R*\u0010Ö\u0001\u001a\u00030Ç\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÓ\u0001\u0010É\u0001\u001a\u0006\bÔ\u0001\u0010Ë\u0001\"\u0006\bÕ\u0001\u0010Í\u0001R,\u0010Þ\u0001\u001a\u0005\u0018\u00010×\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bØ\u0001\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001\"\u0006\bÜ\u0001\u0010Ý\u0001R\u0019\u0010à\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010\u0093\u0001R\u001b\u0010ã\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u0015\u0010å\u0001\u001a\u00030Ç\u00018F¢\u0006\b\u001a\u0006\bä\u0001\u0010Ë\u0001¨\u0006è\u0001"}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryBaseFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "X1", "C1", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "x0", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)Lcom/coui/appcompat/panel/COUIPanelFragment;", "c3", "p2", "n2", "z1", "", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "dataList", "", "v1", "(Ljava/util/List;)F", "", "startTime", "endTime", "q1", "(JJ)Ljava/util/List;", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "h3", "(Ljava/util/List;)V", "Ljava/time/LocalDate;", "A0", "()Ljava/time/LocalDate;", "B1", "Lcom/heytap/health/wrist_temperature/util/ChartType;", "B0", "()Lcom/heytap/health/wrist_temperature/util/ChartType;", "d3", "w2", "(JJ)V", "date", "s2", "(Ljava/time/LocalDate;)V", "timestamp", "H0", "(J)J", "I0", "G0", "F0", "L0", "M0", "Ljava/time/LocalDateTime;", "localDateTime", "h2", "(Ljava/time/LocalDateTime;)J", "m2", "(J)Ljava/time/LocalDateTime;", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "w0", "(Ljava/util/List;)Ljava/util/List;", "time", "g3", "(J)F", "x", "j3", "(F)J", "mDataList", "r1", "(JJLjava/util/List;)Ljava/util/List;", "t2", "u0", "x2", "Landroid/widget/ImageView;", "n", "Landroid/widget/ImageView;", "i1", "()Landroid/widget/ImageView;", "P2", "(Landroid/widget/ImageView;)V", "mPreIv", "o", "f1", "O2", "mNextIv", "Landroid/widget/TextView;", TtmlNode.TAG_P, "Landroid/widget/TextView;", "W0", "()Landroid/widget/TextView;", "G2", "(Landroid/widget/TextView;)V", "mDateTv", "q", "mDownIv", "Landroid/widget/LinearLayout;", "r", "Landroid/widget/LinearLayout;", "c1", "()Landroid/widget/LinearLayout;", "M2", "(Landroid/widget/LinearLayout;)V", "mLoading", CmcdData.STREAMING_FORMAT_SS, "t1", "a3", "wristT", "t", "u1", "b3", "wristUnit", "u", "k1", "T2", "mValueTitle", "v", "b1", "L2", "mLearnMore", "Landroidx/constraintlayout/widget/ConstraintLayout;", "w", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mDataLayout", "Landroid/view/View;", "e1", "()Landroid/view/View;", "N2", "mMaskLayer", "y", "X0", "H2", "mDetailLayout", "Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;", "z", "Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;", "T0", "()Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;", "B2", "(Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;)V", "mChart", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "J", "j1", "()J", "S2", "(J)V", "mStartTime", "B", "Z0", "J2", "mEndTime", "C", "a1", "K2", "mLastDataTime", "Lcom/heytap/health/wrist_temperature/viewmodel/WristHistoryViewModel;", "D", "Lcom/heytap/health/wrist_temperature/viewmodel/WristHistoryViewModel;", "n1", "()Lcom/heytap/health/wrist_temperature/viewmodel/WristHistoryViewModel;", "U2", "(Lcom/heytap/health/wrist_temperature/viewmodel/WristHistoryViewModel;)V", "mViewModel", "Lcom/heytap/health/base/livedata/OLiveData;", ExifInterface.LONGITUDE_EAST, "Lcom/heytap/health/base/livedata/OLiveData;", "V0", "()Lcom/heytap/health/base/livedata/OLiveData;", "setMDataStatLiveData", "(Lcom/heytap/health/base/livedata/OLiveData;)V", "mDataStatLiveData", "Lcom/heytap/health/wrist_temperature/view/WristHistoryChartTouchListener;", UserInfo.SEX_FEMALE, "Lcom/heytap/health/wrist_temperature/view/WristHistoryChartTouchListener;", "o1", "()Lcom/heytap/health/wrist_temperature/view/WristHistoryChartTouchListener;", "Y2", "(Lcom/heytap/health/wrist_temperature/view/WristHistoryChartTouchListener;)V", "touchListener", "G", "Ljava/util/List;", "U0", "()Ljava/util/List;", "E2", "H", "I", "D0", "z2", "(I)V", "countDown", "s1", "setWristStat", "wristStat", "", "L", "Z", "R0", "()Z", "setIfShowCountDown", "(Z)V", "ifShowCountDown", "M", "Q0", "setIfShowBubble", "ifShowBubble", "Q", "S0", "setIfShowUnit", "ifShowUnit", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "R", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "P0", "()Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "setFamilyDetailConfig", "(Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "familyDetailConfig", ExifInterface.LONGITUDE_WEST, "jumpDate", "X", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "calendarDialogFragment", "Z1", "isFromFamily", "Y", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWristTemperatureHistoryBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WristTemperatureHistoryBaseFragment.kt\ncom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryBaseFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,646:1\n1869#2,2:647\n*S KotlinDebug\n*F\n+ 1 WristTemperatureHistoryBaseFragment.kt\ncom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryBaseFragment\n*L\n432#1:647,2\n*E\n"})
/* loaded from: classes2.dex */
public abstract class WristTemperatureHistoryBaseFragment extends BaseFragment {

    /* renamed from: A, reason: from kotlin metadata */
    public long mStartTime;

    /* renamed from: B, reason: from kotlin metadata */
    public long mEndTime;

    /* renamed from: C, reason: from kotlin metadata */
    public long mLastDataTime;

    /* renamed from: D, reason: from kotlin metadata */
    public WristHistoryViewModel mViewModel;

    /* renamed from: F, reason: from kotlin metadata */
    public WristHistoryChartTouchListener touchListener;

    /* renamed from: G, reason: from kotlin metadata */
    public List<WristTemperatureStat> mDataList;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean ifShowCountDown;

    /* renamed from: M, reason: from kotlin metadata */
    public boolean ifShowBubble;

    /* renamed from: Q, reason: from kotlin metadata */
    public boolean ifShowUnit;

    /* renamed from: R, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyDetailConfig;

    /* renamed from: W, reason: from kotlin metadata */
    public long jumpDate;

    /* renamed from: X, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment calendarDialogFragment;

    /* renamed from: n, reason: from kotlin metadata */
    public ImageView mPreIv;

    /* renamed from: o, reason: from kotlin metadata */
    public ImageView mNextIv;

    /* renamed from: p, reason: from kotlin metadata */
    public TextView mDateTv;

    /* renamed from: q, reason: from kotlin metadata */
    public ImageView mDownIv;

    /* renamed from: r, reason: from kotlin metadata */
    public LinearLayout mLoading;

    /* renamed from: s, reason: from kotlin metadata */
    public TextView wristT;

    /* renamed from: t, reason: from kotlin metadata */
    public TextView wristUnit;

    /* renamed from: u, reason: from kotlin metadata */
    public TextView mValueTitle;

    /* renamed from: v, reason: from kotlin metadata */
    public TextView mLearnMore;

    /* renamed from: w, reason: from kotlin metadata */
    public ConstraintLayout mDataLayout;

    /* renamed from: x, reason: from kotlin metadata */
    public View mMaskLayer;

    /* renamed from: y, reason: from kotlin metadata */
    public LinearLayout mDetailLayout;

    /* renamed from: z, reason: from kotlin metadata */
    public WristTemperatureChart mChart;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public OLiveData<List<WristTemperatureStat>> mDataStatLiveData = new OLiveData<>();

    /* renamed from: H, reason: from kotlin metadata */
    public int countDown = -1;

    /* renamed from: I, reason: from kotlin metadata */
    public int wristStat = -1;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/wrist_temperature/ui/WristTemperatureHistoryBaseFragment$b", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements OnChartValueSelectedListener {
        public b() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            WristTemperatureHistoryBaseFragment.this.t1().setVisibility(0);
            WristTemperatureHistoryBaseFragment.this.k1().setVisibility(0);
            if (WristTemperatureHistoryBaseFragment.this.getIfShowUnit()) {
                WristTemperatureHistoryBaseFragment.this.u1().setVisibility(0);
            }
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(h, "h");
            WristTemperatureHistoryBaseFragment.this.t1().setVisibility(4);
            WristTemperatureHistoryBaseFragment.this.k1().setVisibility(4);
            WristTemperatureHistoryBaseFragment.this.u1().setVisibility(4);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/wrist_temperature/ui/WristTemperatureHistoryBaseFragment$c", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends SimpleChartGestureListener {
        public c() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            long jJ3;
            long jJ32;
            Intrinsics.checkNotNullParameter(state, "state");
            if (state != ChartScrollState.IDLE) {
                return;
            }
            float lowX = WristTemperatureHistoryBaseFragment.this.o1().getLowX() < 0.0f ? 0.0f : WristTemperatureHistoryBaseFragment.this.o1().getLowX();
            Number numberValueOf = WristTemperatureHistoryBaseFragment.this.o1().getIndex() < 0 ? Float.valueOf(0.0f) : WristTemperatureHistoryBaseFragment.this.o1().getIndex() >= WristTemperatureHistoryBaseFragment.this.U0().size() ? Integer.valueOf(WristTemperatureHistoryBaseFragment.this.U0().size() - 12) : Integer.valueOf(WristTemperatureHistoryBaseFragment.this.o1().getIndex());
            if (WristTemperatureHistoryBaseFragment.this.B0() == ChartType.YEAR) {
                WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment = WristTemperatureHistoryBaseFragment.this;
                jJ3 = wristTemperatureHistoryBaseFragment.G0(wv8.a.f(wristTemperatureHistoryBaseFragment.U0().get(numberValueOf.intValue()).getDate()));
                WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment2 = WristTemperatureHistoryBaseFragment.this;
                LocalDateTime localDateTimePlusMonths = wristTemperatureHistoryBaseFragment2.m2(jJ3).plusMonths(11L);
                Intrinsics.checkNotNullExpressionValue(localDateTimePlusMonths, "plusMonths(...)");
                jJ32 = wristTemperatureHistoryBaseFragment2.F0(wristTemperatureHistoryBaseFragment2.h2(localDateTimePlusMonths));
            } else if (WristTemperatureHistoryBaseFragment.this.B0() == ChartType.MONTH) {
                WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment3 = WristTemperatureHistoryBaseFragment.this;
                jJ3 = wristTemperatureHistoryBaseFragment3.j3(wristTemperatureHistoryBaseFragment3.T0().getExtraXAxisSpace() + lowX);
                WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment4 = WristTemperatureHistoryBaseFragment.this;
                jJ32 = wristTemperatureHistoryBaseFragment4.j3(lowX + wristTemperatureHistoryBaseFragment4.T0().getExtraXAxisSpace() + 30);
            } else {
                WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment5 = WristTemperatureHistoryBaseFragment.this;
                jJ3 = wristTemperatureHistoryBaseFragment5.j3(wristTemperatureHistoryBaseFragment5.T0().getExtraXAxisSpace() + lowX);
                WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment6 = WristTemperatureHistoryBaseFragment.this;
                jJ32 = wristTemperatureHistoryBaseFragment6.j3(lowX + wristTemperatureHistoryBaseFragment6.T0().getExtraXAxisSpace() + 6);
            }
            wv8 wv8Var = wv8.a;
            if (jJ32 > wv8Var.a(WristTemperatureHistoryBaseFragment.this.getMEndTime()) || jJ3 < wv8Var.b(WristTemperatureHistoryBaseFragment.this.getMStartTime())) {
                return;
            }
            WristTemperatureHistoryBaseFragment.this.w2(wv8Var.b(jJ3), wv8Var.a(jJ32));
            WristTemperatureHistoryBaseFragment.this.t2(wv8Var.o(jJ3), wv8Var.n(jJ32));
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/wrist_temperature/ui/WristTemperatureHistoryBaseFragment$d", "Lcom/oplus/aiunit/vision/xfl;", "Lcom/oplus/aiunit/vision/yfl;", "rusultBean", "", "b", "(Lcom/oplus/aiunit/vision/yfl;)V", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends xfl {
        public d() {
            super(WristTemperatureHistoryBaseFragment.this);
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(yfl rusultBean) {
            long jA;
            long jF0;
            Intrinsics.checkNotNullParameter(rusultBean, "rusultBean");
            long jCurrentTimeMillis = rusultBean.a() == SlicePageUtil.CHART_DETAILS_START_TIME ? System.currentTimeMillis() : rusultBean.a();
            WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment = WristTemperatureHistoryBaseFragment.this;
            if (rusultBean.b() instanceof WristTemperatureStat) {
                Object objB = rusultBean.b();
                Intrinsics.checkNotNull(objB, "null cannot be cast to non-null type com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat");
                jA = h55.a(((WristTemperatureStat) objB).getDate());
            } else {
                jA = LocalDate.now().plusDays(1L).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
            }
            wristTemperatureHistoryBaseFragment.K2(jA);
            if (WristTemperatureHistoryBaseFragment.this.getIfShowCountDown()) {
                WristTemperatureHistoryBaseFragment.this.K2(System.currentTimeMillis());
            }
            f2b.o("WTBaseFragment", "firstDataDateTime: " + jCurrentTimeMillis + " mLastDataTime: " + WristTemperatureHistoryBaseFragment.this.getMLastDataTime());
            if (WristTemperatureHistoryBaseFragment.this.jumpDate != 0 && jCurrentTimeMillis > WristTemperatureHistoryBaseFragment.this.jumpDate) {
                jCurrentTimeMillis = WristTemperatureHistoryBaseFragment.this.jumpDate;
            }
            if (WristTemperatureHistoryBaseFragment.this.B0() == ChartType.WEEK) {
                WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment2 = WristTemperatureHistoryBaseFragment.this;
                wristTemperatureHistoryBaseFragment2.S2(wristTemperatureHistoryBaseFragment2.I0(jCurrentTimeMillis));
                WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment3 = WristTemperatureHistoryBaseFragment.this;
                wristTemperatureHistoryBaseFragment3.J2(wristTemperatureHistoryBaseFragment3.H0(System.currentTimeMillis()));
            } else if (WristTemperatureHistoryBaseFragment.this.B0() == ChartType.MONTH) {
                int iLengthOfMonth = LocalDate.now().lengthOfMonth();
                WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment4 = WristTemperatureHistoryBaseFragment.this;
                wristTemperatureHistoryBaseFragment4.S2(wristTemperatureHistoryBaseFragment4.G0(jCurrentTimeMillis));
                WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment5 = WristTemperatureHistoryBaseFragment.this;
                if (iLengthOfMonth < 31) {
                    LocalDate localDatePlusDays = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth()).plusDays(31 - iLengthOfMonth);
                    WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment6 = WristTemperatureHistoryBaseFragment.this;
                    LocalDateTime localDateTimeAtStartOfDay = localDatePlusDays.atStartOfDay();
                    Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
                    jF0 = wristTemperatureHistoryBaseFragment6.h2(localDateTimeAtStartOfDay);
                } else {
                    jF0 = wristTemperatureHistoryBaseFragment5.F0(System.currentTimeMillis());
                }
                wristTemperatureHistoryBaseFragment5.J2(jF0);
            } else {
                WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment7 = WristTemperatureHistoryBaseFragment.this;
                wristTemperatureHistoryBaseFragment7.S2(wristTemperatureHistoryBaseFragment7.M0(jCurrentTimeMillis));
                WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment8 = WristTemperatureHistoryBaseFragment.this;
                LocalDateTime localDateTimeAtStartOfDay2 = LocalDate.now().with(TemporalAdjusters.lastDayOfYear()).atStartOfDay();
                Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay2, "atStartOfDay(...)");
                wristTemperatureHistoryBaseFragment8.J2(wristTemperatureHistoryBaseFragment8.h2(localDateTimeAtStartOfDay2));
            }
            WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment9 = WristTemperatureHistoryBaseFragment.this;
            FamilyMoreDataDetailConfigBean familyDetailConfig = wristTemperatureHistoryBaseFragment9.getFamilyDetailConfig();
            wristTemperatureHistoryBaseFragment9.K2(familyDetailConfig != null ? familyDetailConfig.getDayTime() : WristTemperatureHistoryBaseFragment.this.getMLastDataTime());
            if (WristTemperatureHistoryBaseFragment.this.jumpDate != 0) {
                WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment10 = WristTemperatureHistoryBaseFragment.this;
                wristTemperatureHistoryBaseFragment10.K2(wristTemperatureHistoryBaseFragment10.jumpDate);
            }
            WristTemperatureHistoryBaseFragment.this.d3();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public e(Function1 function) {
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

    public static final String A1(WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment, int i, double d2) {
        double dFloor = d2 > AudioStats.AUDIO_AMPLITUDE_NONE ? Math.floor(d2) : Math.ceil(d2);
        if (d2 == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return "";
        }
        if (a1o.a.b()) {
            return iwp.INSTANCE.f((float) dFloor, wristTemperatureHistoryBaseFragment.getContext()) + wristTemperatureHistoryBaseFragment.getString(R$string.health_wrist_temperature_unit_f);
        }
        return iwp.INSTANCE.f((float) dFloor, wristTemperatureHistoryBaseFragment.getContext()) + wristTemperatureHistoryBaseFragment.getString(R$string.health_wrist_temperature_unit);
    }

    private final void C1() {
        String strH = ly8.h();
        UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(strH);
        if (boundDeviceInfoByMac != null && boundDeviceInfoByMac.isCurrTerminal()) {
            this.countDown = ((IDataSyncService) u1.c().g(IDataSyncService.class)).i(strH);
            this.wristStat = ((IDataSyncService) u1.c().g(IDataSyncService.class)).d(strH);
        }
        if (this.wristStat == 3) {
            this.ifShowBubble = hnh.m("wrist_day_bubble").h("wrist_day_bubble", true);
        }
        int i = this.countDown;
        this.ifShowCountDown = (i == 0 || i == -1) ? false : true;
        new d().k(DataModel.LAST).f(WristStoreViewMode.class);
    }

    public static final void L1(WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment, View view) {
        wristTemperatureHistoryBaseFragment.p2();
    }

    public static final void N1(WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment, View view) {
        wristTemperatureHistoryBaseFragment.n2();
    }

    public static final void R1(WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment, View view) {
        wristTemperatureHistoryBaseFragment.c3();
    }

    public static final void S1(WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment, View view) {
        wristTemperatureHistoryBaseFragment.c3();
    }

    public static final void U1(WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment, View view) {
        FragmentActivity activity = wristTemperatureHistoryBaseFragment.getActivity();
        if (activity != null) {
            activity.startActivity(new Intent(wristTemperatureHistoryBaseFragment.getActivity(), (Class<?>) WristTemperatureDescriptionActivity.class));
        }
    }

    private final void X1() {
        U2((WristHistoryViewModel) new ViewModelProvider(this).get(WristHistoryViewModel.class));
        if (Z1()) {
            WristHistoryViewModel wristHistoryViewModelN1 = n1();
            FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
            Intrinsics.checkNotNull(familyMoreDataDetailConfigBean);
            wristHistoryViewModelN1.A(familyMoreDataDetailConfigBean.getSsoid());
        }
        this.mDataStatLiveData.observe(this, new e(new Function1() { // from class: com.oplus.aiunit.vision.txp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WristTemperatureHistoryBaseFragment.Y1(this.i, (List) obj);
            }
        }));
    }

    public static final Unit Y1(WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment, List list) {
        Intrinsics.checkNotNull(list);
        wristTemperatureHistoryBaseFragment.h3(list);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(wristTemperatureHistoryBaseFragment), null, null, new WristTemperatureHistoryBaseFragment$initViewModel$1$1(wristTemperatureHistoryBaseFragment, null), 3, null);
        if (wristTemperatureHistoryBaseFragment.B0() == ChartType.WEEK) {
            wristTemperatureHistoryBaseFragment.t2(wristTemperatureHistoryBaseFragment.I0(wristTemperatureHistoryBaseFragment.mLastDataTime), wristTemperatureHistoryBaseFragment.H0(wristTemperatureHistoryBaseFragment.mLastDataTime));
        } else if (wristTemperatureHistoryBaseFragment.B0() == ChartType.MONTH) {
            wristTemperatureHistoryBaseFragment.t2(wristTemperatureHistoryBaseFragment.G0(wristTemperatureHistoryBaseFragment.mLastDataTime), wristTemperatureHistoryBaseFragment.F0(wristTemperatureHistoryBaseFragment.mLastDataTime));
        } else {
            wristTemperatureHistoryBaseFragment.t2(wristTemperatureHistoryBaseFragment.M0(wristTemperatureHistoryBaseFragment.mLastDataTime), wristTemperatureHistoryBaseFragment.L0(wristTemperatureHistoryBaseFragment.mLastDataTime));
        }
        return Unit.INSTANCE;
    }

    private final void c3() {
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        FragmentActivity activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (fragments = supportFragmentManager.getFragments()) == null) {
            return;
        }
        Iterator<T> it = fragments.iterator();
        while (it.hasNext()) {
            if (((Fragment) it.next()) instanceof WristTemperatureHistoryBaseFragment) {
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.calendarDialogFragment;
                if (cOUIBottomSheetDialogFragment != null) {
                    cOUIBottomSheetDialogFragment.dismiss();
                }
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = new COUIBottomSheetDialogFragment();
                this.calendarDialogFragment = cOUIBottomSheetDialogFragment2;
                cOUIBottomSheetDialogFragment2.setMainPanelFragment(x0(cOUIBottomSheetDialogFragment2));
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    pqc.d().a("moduleid", 3).a("position1", 3).a("position2", -1).b();
                    COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = this.calendarDialogFragment;
                    if (cOUIBottomSheetDialogFragment3 != null) {
                        cOUIBottomSheetDialogFragment3.show(activity2.getSupportFragmentManager(), "calendar Panel fragment");
                    }
                }
            }
        }
    }

    private final void n2() {
        o1().scrollToNextPage(true);
        u0();
    }

    private final void p2() {
        o1().scrollToNextPage(false);
        u0();
    }

    private final COUIPanelFragment x0(final COUIBottomSheetDialogFragment dialogFragment) {
        LocalDate localDateA0 = A0();
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
        return new WristTCalendarPanelFrag(familyMoreDataDetailConfigBean != null ? familyMoreDataDetailConfigBean.getSsoid() : null, localDateA0, new Function1() { // from class: com.oplus.aiunit.vision.vxp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WristTemperatureHistoryBaseFragment.y0(this.i, dialogFragment, (LocalDate) obj);
            }
        });
    }

    public static final Unit y0(WristTemperatureHistoryBaseFragment wristTemperatureHistoryBaseFragment, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        wristTemperatureHistoryBaseFragment.s2(date);
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public abstract LocalDate A0();

    @NotNull
    public abstract ChartType B0();

    public abstract void B1();

    public final void B2(@NotNull WristTemperatureChart wristTemperatureChart) {
        Intrinsics.checkNotNullParameter(wristTemperatureChart, "<set-?>");
        this.mChart = wristTemperatureChart;
    }

    /* renamed from: D0, reason: from getter */
    public final int getCountDown() {
        return this.countDown;
    }

    public final void E2(@NotNull List<WristTemperatureStat> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mDataList = list;
    }

    public long F0(long timestamp) {
        LocalDateTime localDateTimeWith = m2(timestamp).with(TemporalAdjusters.firstDayOfNextMonth());
        Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
        return h2(localDateTimeWith) - 1000;
    }

    public long G0(long timestamp) {
        LocalDateTime localDateTimeWith = m2(timestamp).with(TemporalAdjusters.firstDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
        return h2(localDateTimeWith);
    }

    public final void G2(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mDateTv = textView;
    }

    public long H0(long timestamp) {
        return m2(timestamp).plusDays(7 - r2.getDayOfWeek().getValue()).plusDays(1L).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1;
    }

    public final void H2(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.mDetailLayout = linearLayout;
    }

    public long I0(long timestamp) {
        return m2(timestamp).plusDays(-(r0.getDayOfWeek().getValue() - 1)).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final void J2(long j) {
        this.mEndTime = j;
    }

    public final void K2(long j) {
        this.mLastDataTime = j;
    }

    public long L0(long timestamp) {
        LocalDateTime localDateTimeWith = m2(timestamp).with(TemporalAdjusters.firstDayOfNextYear());
        Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
        return h2(localDateTimeWith) - 1000;
    }

    public final void L2(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mLearnMore = textView;
    }

    public long M0(long timestamp) {
        LocalDateTime localDateTimeWith = m2(timestamp).with(TemporalAdjusters.firstDayOfYear());
        Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
        return h2(localDateTimeWith);
    }

    public final void M2(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.mLoading = linearLayout;
    }

    public final void N2(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mMaskLayer = view;
    }

    public final void O2(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.mNextIv = imageView;
    }

    @Nullable
    /* renamed from: P0, reason: from getter */
    public final FamilyMoreDataDetailConfigBean getFamilyDetailConfig() {
        return this.familyDetailConfig;
    }

    public final void P2(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.mPreIv = imageView;
    }

    /* renamed from: Q0, reason: from getter */
    public final boolean getIfShowBubble() {
        return this.ifShowBubble;
    }

    /* renamed from: R0, reason: from getter */
    public final boolean getIfShowCountDown() {
        return this.ifShowCountDown;
    }

    /* renamed from: S0, reason: from getter */
    public final boolean getIfShowUnit() {
        return this.ifShowUnit;
    }

    public final void S2(long j) {
        this.mStartTime = j;
    }

    @NotNull
    public final WristTemperatureChart T0() {
        WristTemperatureChart wristTemperatureChart = this.mChart;
        if (wristTemperatureChart != null) {
            return wristTemperatureChart;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mChart");
        return null;
    }

    public final void T2(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mValueTitle = textView;
    }

    @NotNull
    public final List<WristTemperatureStat> U0() {
        List<WristTemperatureStat> list = this.mDataList;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mDataList");
        return null;
    }

    public final void U2(@NotNull WristHistoryViewModel wristHistoryViewModel) {
        Intrinsics.checkNotNullParameter(wristHistoryViewModel, "<set-?>");
        this.mViewModel = wristHistoryViewModel;
    }

    @NotNull
    public final OLiveData<List<WristTemperatureStat>> V0() {
        return this.mDataStatLiveData;
    }

    @NotNull
    public final TextView W0() {
        TextView textView = this.mDateTv;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mDateTv");
        return null;
    }

    @NotNull
    public final LinearLayout X0() {
        LinearLayout linearLayout = this.mDetailLayout;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mDetailLayout");
        return null;
    }

    public final void Y2(@NotNull WristHistoryChartTouchListener wristHistoryChartTouchListener) {
        Intrinsics.checkNotNullParameter(wristHistoryChartTouchListener, "<set-?>");
        this.touchListener = wristHistoryChartTouchListener;
    }

    /* renamed from: Z0, reason: from getter */
    public final long getMEndTime() {
        return this.mEndTime;
    }

    public final boolean Z1() {
        return this.familyDetailConfig != null;
    }

    /* renamed from: a1, reason: from getter */
    public final long getMLastDataTime() {
        return this.mLastDataTime;
    }

    public final void a3(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.wristT = textView;
    }

    @NotNull
    public final TextView b1() {
        TextView textView = this.mLearnMore;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLearnMore");
        return null;
    }

    public final void b3(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.wristUnit = textView;
    }

    @NotNull
    public final LinearLayout c1() {
        LinearLayout linearLayout = this.mLoading;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLoading");
        return null;
    }

    public abstract void d3();

    @NotNull
    public final View e1() {
        View view = this.mMaskLayer;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mMaskLayer");
        return null;
    }

    @NotNull
    public final ImageView f1() {
        ImageView imageView = this.mNextIv;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mNextIv");
        return null;
    }

    public float g3(long time) {
        return (float) (((time / T0().getXAxisTimeUnit().getUnit()) - T0().getXStart()) - T0().getExtraXAxisSpace());
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_wrist_temperature_fragment_base;
    }

    public long h2(@NotNull LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(localDateTime, "localDateTime");
        return localDateTime.toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public abstract void h3(@NotNull List<WristTemperatureStat> dataList);

    @NotNull
    public final ImageView i1() {
        ImageView imageView = this.mPreIv;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPreIv");
        return null;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        C1();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        Bundle arguments = getArguments();
        ImageView imageView = null;
        this.familyDetailConfig = (FamilyMoreDataDetailConfigBean) (arguments != null ? arguments.getSerializable("ARGUMENT_MORE_DATA_DETAIL") : null);
        Bundle arguments2 = getArguments();
        this.jumpDate = arguments2 != null ? arguments2.getLong("SLEEP_JUMP_DATE", 0L) : 0L;
        X1();
        View viewG0 = g0(R$id.iv_previous);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        P2((ImageView) viewG0);
        View viewG02 = g0(R$id.iv_next);
        Intrinsics.checkNotNullExpressionValue(viewG02, "findViewById(...)");
        O2((ImageView) viewG02);
        View viewG03 = g0(R$id.tv_date);
        Intrinsics.checkNotNullExpressionValue(viewG03, "findViewById(...)");
        G2((TextView) viewG03);
        View viewG04 = g0(R$id.date_icon);
        Intrinsics.checkNotNullExpressionValue(viewG04, "findViewById(...)");
        this.mDownIv = (ImageView) viewG04;
        View viewG05 = g0(R$id.loading_health_wrist_t_history);
        Intrinsics.checkNotNullExpressionValue(viewG05, "findViewById(...)");
        M2((LinearLayout) viewG05);
        View viewG06 = g0(R$id.tv_health_wrist_t_range);
        Intrinsics.checkNotNullExpressionValue(viewG06, "findViewById(...)");
        a3((TextView) viewG06);
        View viewG07 = g0(R$id.tv_health_wrist_unit);
        Intrinsics.checkNotNullExpressionValue(viewG07, "findViewById(...)");
        b3((TextView) viewG07);
        if (a1o.a.b()) {
            u1().setText(getString(R$string.health_wrist_temperature_unit_f));
        }
        View viewG08 = g0(R$id.health_wrist_base_chart);
        Intrinsics.checkNotNullExpressionValue(viewG08, "findViewById(...)");
        B2((WristTemperatureChart) viewG08);
        View viewG09 = g0(R$id.health_wrist_t_range_text);
        Intrinsics.checkNotNullExpressionValue(viewG09, "findViewById(...)");
        T2((TextView) viewG09);
        View viewG010 = g0(R$id.wrist_t_learn_more);
        Intrinsics.checkNotNullExpressionValue(viewG010, "findViewById(...)");
        L2((TextView) viewG010);
        int i = R$id.ll_range_container;
        View viewG011 = g0(i);
        Intrinsics.checkNotNullExpressionValue(viewG011, "findViewById(...)");
        this.mDataLayout = (ConstraintLayout) viewG011;
        View viewG012 = g0(R$id.maskLayer_view);
        Intrinsics.checkNotNullExpressionValue(viewG012, "findViewById(...)");
        N2(viewG012);
        View viewG013 = g0(R$id.wrist_detail_data_layout);
        Intrinsics.checkNotNullExpressionValue(viewG013, "findViewById(...)");
        H2((LinearLayout) viewG013);
        rlo.d(this, g0(R$id.fl_stress_date_container));
        rlo.d(this, g0(i));
        rlo.d(this, g0(R$id.health_wrist_t_view_explanation));
        rlo.d(this, g0(R$id.base_wrist_container));
        i1().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.oxp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WristTemperatureHistoryBaseFragment.L1(this.i, view2);
            }
        });
        f1().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.pxp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WristTemperatureHistoryBaseFragment.N1(this.i, view2);
            }
        });
        ImageView imageView2 = this.mDownIv;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDownIv");
        } else {
            imageView = imageView2;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.qxp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WristTemperatureHistoryBaseFragment.R1(this.i, view2);
            }
        });
        W0().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rxp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WristTemperatureHistoryBaseFragment.S1(this.i, view2);
            }
        });
        b1().setTextColor(zb2.a(getContext(), R$attr.couiColorPrimary));
        b1().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sxp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WristTemperatureHistoryBaseFragment.U1(this.i, view2);
            }
        });
        z1();
        B1();
    }

    /* renamed from: j1, reason: from getter */
    public final long getMStartTime() {
        return this.mStartTime;
    }

    public long j3(float x) {
        return (long) ((x + T0().getXStart()) * T0().getXAxisTimeUnit().getUnit());
    }

    @NotNull
    public final TextView k1() {
        TextView textView = this.mValueTitle;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mValueTitle");
        return null;
    }

    @NotNull
    public LocalDateTime m2(long timestamp) {
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
        Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant, "ofInstant(...)");
        return localDateTimeOfInstant;
    }

    @NotNull
    public final WristHistoryViewModel n1() {
        WristHistoryViewModel wristHistoryViewModel = this.mViewModel;
        if (wristHistoryViewModel != null) {
            return wristHistoryViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        return null;
    }

    @NotNull
    public final WristHistoryChartTouchListener o1() {
        WristHistoryChartTouchListener wristHistoryChartTouchListener = this.touchListener;
        if (wristHistoryChartTouchListener != null) {
            return wristHistoryChartTouchListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("touchListener");
        return null;
    }

    public final List<WristTemperatureStat> q1(long startTime, long endTime) {
        ArrayList arrayList = new ArrayList();
        int size = U0().size();
        for (int i = 0; i < size; i++) {
            long jF = wv8.a.f(U0().get(i).getDate());
            if (startTime <= jF && jF <= endTime) {
                arrayList.add(U0().get(i));
            }
        }
        return arrayList;
    }

    @NotNull
    public List<Float> r1(long startTime, long endTime, @NotNull List<WristTemperatureStat> mDataList) {
        Intrinsics.checkNotNullParameter(mDataList, "mDataList");
        ArrayList arrayList = new ArrayList();
        if (mDataList.isEmpty()) {
            return arrayList;
        }
        int size = mDataList.size();
        float f = 10000.0f;
        float f2 = -10000.0f;
        for (int i = 0; i < size; i++) {
            long jF = wv8.a.f(mDataList.get(i).getDate());
            float fE = iwp.INSTANCE.e(mDataList.get(i));
            if (fE != -10000.0f && startTime <= jF && jF <= endTime) {
                if (fE > f2) {
                    f2 = fE;
                }
                if (fE < f) {
                    f = fE;
                }
            }
        }
        arrayList.add(Float.valueOf(f));
        arrayList.add(Float.valueOf(f2));
        return arrayList;
    }

    /* renamed from: s1, reason: from getter */
    public final int getWristStat() {
        return this.wristStat;
    }

    public abstract void s2(@NotNull LocalDate date);

    @NotNull
    public final TextView t1() {
        TextView textView = this.wristT;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("wristT");
        return null;
    }

    @SuppressLint({"StringFormatInvalid", "StringFormatMatches"})
    public final void t2(long startTime, long endTime) {
        String string;
        List<Float> listR1 = r1(startTime, endTime, U0());
        t1().setVisibility(0);
        k1().setVisibility(0);
        T0().highlightValue(null);
        if (listR1.isEmpty() || listR1.get(0).floatValue() == 10000.0f || listR1.get(1).floatValue() == -10000.0f) {
            string = getString(com.heytap.health.health_base.R$string.health_base_no_data);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            t1().setTextSize(20.0f);
            k1().setText(getString(R$string.health_wrist_temperature));
            u1().setVisibility(8);
            T0().setIfDrawMask(false);
            this.ifShowUnit = false;
        } else {
            this.ifShowUnit = true;
            T0().setIfDrawMask(true);
            u1().setVisibility(0);
            float fV1 = v1(q1(startTime, endTime));
            T0().setYAxisRightValues(new float[]{-fV1, 0.0f, fV1});
            if (listR1.get(0).floatValue() == listR1.get(1).floatValue()) {
                string = iwp.INSTANCE.f(listR1.get(0).floatValue(), getContext());
            } else {
                iwp.Companion companion = iwp.INSTANCE;
                string = getString(R$string.health_wrist_temperature_format_data, companion.f(listR1.get(0).floatValue(), getContext()), companion.f(listR1.get(1).floatValue(), getContext()));
                Intrinsics.checkNotNull(string);
            }
            t1().setTextSize(34.0f);
            k1().setText(getString(R$string.health_wrist_temperature_range));
        }
        t1().setText(string);
    }

    public final void u0() {
        T0().animateShow();
    }

    @NotNull
    public final TextView u1() {
        TextView textView = this.wristUnit;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("wristUnit");
        return null;
    }

    public final float v1(List<WristTemperatureStat> dataList) {
        int size = dataList.size();
        int i = -2;
        int i2 = 2;
        for (int i3 = 0; i3 < size; i3++) {
            float fE = iwp.INSTANCE.e(dataList.get(i3));
            if (fE != -10000.0f && fE != 10000.0f) {
                if (fE > i2) {
                    i2 = fE % ((float) 2) == 0.0f ? (int) fE : ((((int) fE) / 2) + 1) * 2;
                }
                if (fE < i) {
                    i = fE % ((float) 2) == 0.0f ? (int) fE : ((((int) fE) / 2) - 1) * 2;
                }
            }
        }
        int i4 = -i;
        if (i4 > i2) {
            i2 = i4;
        }
        return i2 + 0.05f;
    }

    @NotNull
    public List<TimeStampedData> w0(@NotNull List<WristTemperatureStat> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ArrayList arrayList = new ArrayList();
        int size = dataList.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new TimeStampedData(wv8.a.f(dataList.get(i).getDate()), iwp.INSTANCE.e(dataList.get(i))));
        }
        return arrayList;
    }

    public abstract void w2(long startTime, long endTime);

    public final void x2() {
        T0().reset();
    }

    public final void z1() {
        T0().setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.uxp
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return WristTemperatureHistoryBaseFragment.A1(this.a, i, d2);
            }
        });
        T0().setDrawZeroGridLine(true);
        T0().getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{oth.a(getContext(), 3.0f), oth.a(getContext(), 3.0f)}, 0.0f));
        T0().getXAxis().setLabelCount(7);
        T0().setChartType(1);
        T0().setIfIntercept(true);
        T0().setGridLinePos(new float[]{0.0f, oth.e(getContext()) - UIUtil.dip(requireContext(), 67.0f), (oth.e(getContext()) / 2) - UIUtil.dip(requireContext(), 33.0f)});
        T0().setOnChartValueSelectedListener(new b());
        T0().setOnChartGestureListener(new c());
    }

    public final void z2(int i) {
        this.countDown = i;
    }
}
