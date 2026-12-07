package com.heytap.health.wrist_temperature.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.ViewPager;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.github.mikephil.charting.highlight.Highlight;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.BounceScrollView;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.wrist_temperature.R$id;
import com.heytap.health.wrist_temperature.R$layout;
import com.heytap.health.wrist_temperature.R$plurals;
import com.heytap.health.wrist_temperature.R$string;
import com.heytap.health.wrist_temperature.ui.WristDayChart;
import com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryDayFragment;
import com.heytap.health.wrist_temperature.view.WristTemperatureChart;
import com.heytap.health.wrist_temperature.viewmodel.WristHistoryViewModel;
import com.heytap.sporthealth.blib.weiget.ZFlowLayout;
import com.oplus.aiunit.vision.a1o;
import com.oplus.aiunit.vision.az8;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.iwp;
import com.oplus.aiunit.vision.jwp;
import com.oplus.aiunit.vision.ly8;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vyp;
import com.oplus.aiunit.vision.wv8;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ·\u00012\u00020\u00012\u00020\u0002:\u0002¸\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J%\u0010\r\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u00052\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\bH\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000bH\u0014¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0005H\u0016¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0005H\u0016¢\u0006\u0004\b.\u0010\u0004J\r\u0010/\u001a\u00020\u0005¢\u0006\u0004\b/\u0010\u0004J\r\u00100\u001a\u00020\u0005¢\u0006\u0004\b0\u0010\u0004R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u00108\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00103R\u0016\u0010:\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u00103R\u0016\u0010<\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u00103R\u0016\u0010>\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u00103R\u0016\u0010@\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u00103R\u0016\u0010B\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u00103R\u0016\u0010D\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u00103R\u0016\u0010F\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u00103R\u0016\u0010H\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u00103R\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010N\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010KR\u0016\u0010P\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010KR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010SR\u0016\u0010X\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010SR\u0016\u0010Z\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010SR\u0016\u0010\\\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010SR\u0016\u0010`\u001a\u00020]8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010f\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010cR\u0016\u0010j\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010n\u001a\u00020k8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010r\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010v\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010uR\u001c\u0010y\u001a\b\u0012\u0004\u0012\u00020\"0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010|\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010~\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010eR\u0017\u0010\u0080\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010eR\u0019\u0010\u0083\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010\u007fR\u0019\u0010\u0085\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010\u007fR\u001c\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\u008e\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u007fR\u0019\u0010\u0090\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010\u007fR$\u0010\u0095\u0001\u001a\r \u0092\u0001*\u0005\u0018\u00010\u0091\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R)\u0010\u009c\u0001\u001a\u00030\u0096\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0097\u0001\u0010[\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R)\u0010 \u0001\u001a\u00030\u0096\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u009d\u0001\u0010[\u001a\u0006\b\u009e\u0001\u0010\u0099\u0001\"\u0006\b\u009f\u0001\u0010\u009b\u0001R'\u0010¥\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b¡\u0001\u0010{\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0005\b¤\u0001\u0010\u0012R'\u0010©\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b¦\u0001\u0010{\u001a\u0006\b§\u0001\u0010£\u0001\"\u0005\b¨\u0001\u0010\u0012R\u0018\u0010«\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bª\u0001\u0010{R\u0018\u0010¯\u0001\u001a\u00030¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u001c\u0010³\u0001\u001a\u0005\u0018\u00010°\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0018\u0010¶\u0001\u001a\u00030\u0081\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b´\u0001\u0010µ\u0001¨\u0006¹\u0001"}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryDayFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Lcom/heytap/health/wrist_temperature/ui/WristDayChart$a;", "<init>", "()V", "", "a1", "M0", "", "Lcom/oplus/aiunit/vision/jwp;", "dataList", "", "currentItem", "s1", "(Ljava/util/List;I)V", "", "timestamp", "t1", "(J)V", "r1", "o1", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "fragment", "n1", "(Lcom/coui/appcompat/panel/COUIPanelFragment;)V", "num", "q1", "(I)V", "", "messageList", "f1", "(Ljava/util/List;)V", "I0", "(J)I", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "wristTemperatureStat", "L0", "(Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;)I", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "b0", "onNothingSelected", "initData", "H0", "i1", "Landroid/widget/TextView;", "n", "Landroid/widget/TextView;", "mDateTv", "o", "mInstructionsText", TtmlNode.TAG_P, "mDialogTitle1", "q", "mDialogTitle2", "r", "mDialogContent1", CmcdData.STREAMING_FORMAT_SS, "mLearnMoreTv", "t", "mStateNoData", "u", "mChartTitle", "v", "mChartUnit", "w", "mWristValue", "x", "mWristDetailValue", "Landroidx/cardview/widget/CardView;", "y", "Landroidx/cardview/widget/CardView;", "mExplanationLayout", "z", "mAboutWristTLayout", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mStateCardView", "Landroid/widget/ImageView;", "B", "Landroid/widget/ImageView;", "mPreIv", "C", "mNextIv", "D", "mDownIv", ExifInterface.LONGITUDE_EAST, "mDialogDismiss", UserInfo.SEX_FEMALE, "mCardViewDismiss", "Landroidx/constraintlayout/widget/ConstraintLayout;", "G", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mDataDetailLayout", "Landroid/widget/LinearLayout;", "H", "Landroid/widget/LinearLayout;", "mNoDataLayout", "I", "mLoading", "Lcom/heytap/sporthealth/blib/weiget/ZFlowLayout;", "L", "Lcom/heytap/sporthealth/blib/weiget/ZFlowLayout;", "mStateLayout", "Lcom/heytap/health/base/view/BounceScrollView;", "M", "Lcom/heytap/health/base/view/BounceScrollView;", "mScrollView", "Lcom/heytap/health/wrist_temperature/ui/WristDayChart;", "Q", "Lcom/heytap/health/wrist_temperature/ui/WristDayChart;", "mDayChart", "Lcom/heytap/health/wrist_temperature/viewmodel/WristHistoryViewModel;", "R", "Lcom/heytap/health/wrist_temperature/viewmodel/WristHistoryViewModel;", "wristHistoryViewModel", ExifInterface.LONGITUDE_WEST, "Ljava/util/List;", "mDataStatList", "X", "J", "mLastDataTime", "Y", "countDown", "Z", "wristStat", "", "d0", "ifShowCountDown", "e0", "ifShowBubble", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "f0", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "mDialogFragment", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "g0", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "mPageListener", "ifRequest", "i0", "ifShowUnit", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "j0", "Ljava/time/LocalDate;", "currentDate", "", "k0", "getCurMinWrist", "()F", "setCurMinWrist", "(F)V", "curMinWrist", "l0", "getCurMaxWrist", "setCurMaxWrist", "curMaxWrist", "m0", "getCurChartStartTime", "()J", "k1", "curChartStartTime", "n0", "getCurChartEndTime", "j1", "curChartEndTime", "o0", "jumpDate", "Lcom/oplus/aiunit/vision/az8;", "p0", "Lcom/oplus/aiunit/vision/az8;", "pageUtils", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "q0", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyDetailConfig", "e1", "()Z", "isFromFamily", "r0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWristTemperatureHistoryDayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WristTemperatureHistoryDayFragment.kt\ncom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryDayFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,634:1\n1#2:635\n*E\n"})
/* loaded from: classes2.dex */
public final class WristTemperatureHistoryDayFragment extends BaseFragment implements WristDayChart.a {

    /* renamed from: A, reason: from kotlin metadata */
    public CardView mStateCardView;

    /* renamed from: B, reason: from kotlin metadata */
    public ImageView mPreIv;

    /* renamed from: C, reason: from kotlin metadata */
    public ImageView mNextIv;

    /* renamed from: D, reason: from kotlin metadata */
    public ImageView mDownIv;

    /* renamed from: E, reason: from kotlin metadata */
    public ImageView mDialogDismiss;

    /* renamed from: F, reason: from kotlin metadata */
    public ImageView mCardViewDismiss;

    /* renamed from: G, reason: from kotlin metadata */
    public ConstraintLayout mDataDetailLayout;

    /* renamed from: H, reason: from kotlin metadata */
    public LinearLayout mNoDataLayout;

    /* renamed from: I, reason: from kotlin metadata */
    public LinearLayout mLoading;

    /* renamed from: L, reason: from kotlin metadata */
    public ZFlowLayout mStateLayout;

    /* renamed from: M, reason: from kotlin metadata */
    public BounceScrollView mScrollView;

    /* renamed from: Q, reason: from kotlin metadata */
    public WristDayChart mDayChart;

    /* renamed from: R, reason: from kotlin metadata */
    public WristHistoryViewModel wristHistoryViewModel;

    /* renamed from: d0, reason: from kotlin metadata */
    public boolean ifShowCountDown;

    /* renamed from: e0, reason: from kotlin metadata */
    public boolean ifShowBubble;

    /* renamed from: f0, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment mDialogFragment;

    /* renamed from: g0, reason: from kotlin metadata */
    @Nullable
    public ViewPager.OnPageChangeListener mPageListener;

    /* renamed from: h0, reason: from kotlin metadata */
    public boolean ifRequest;

    /* renamed from: i0, reason: from kotlin metadata */
    public boolean ifShowUnit;

    /* renamed from: k0, reason: from kotlin metadata */
    public float curMinWrist;

    /* renamed from: l0, reason: from kotlin metadata */
    public float curMaxWrist;

    /* renamed from: m0, reason: from kotlin metadata */
    public long curChartStartTime;

    /* renamed from: n, reason: from kotlin metadata */
    public TextView mDateTv;

    /* renamed from: n0, reason: from kotlin metadata */
    public long curChartEndTime;

    /* renamed from: o, reason: from kotlin metadata */
    public TextView mInstructionsText;

    /* renamed from: o0, reason: from kotlin metadata */
    public long jumpDate;

    /* renamed from: p, reason: from kotlin metadata */
    public TextView mDialogTitle1;

    /* renamed from: q, reason: from kotlin metadata */
    public TextView mDialogTitle2;

    /* renamed from: q0, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyDetailConfig;

    /* renamed from: r, reason: from kotlin metadata */
    public TextView mDialogContent1;

    /* renamed from: s, reason: from kotlin metadata */
    public TextView mLearnMoreTv;

    /* renamed from: t, reason: from kotlin metadata */
    public TextView mStateNoData;

    /* renamed from: u, reason: from kotlin metadata */
    public TextView mChartTitle;

    /* renamed from: v, reason: from kotlin metadata */
    public TextView mChartUnit;

    /* renamed from: w, reason: from kotlin metadata */
    public TextView mWristValue;

    /* renamed from: x, reason: from kotlin metadata */
    public TextView mWristDetailValue;

    /* renamed from: y, reason: from kotlin metadata */
    public CardView mExplanationLayout;

    /* renamed from: z, reason: from kotlin metadata */
    public CardView mAboutWristTLayout;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public List<WristTemperatureStat> mDataStatList = new ArrayList();

    /* renamed from: X, reason: from kotlin metadata */
    public long mLastDataTime = System.currentTimeMillis();

    /* renamed from: Y, reason: from kotlin metadata */
    public int countDown = -1;

    /* renamed from: Z, reason: from kotlin metadata */
    public int wristStat = -1;

    /* renamed from: j0, reason: from kotlin metadata */
    public LocalDate currentDate = LocalDate.now();

    /* renamed from: p0, reason: from kotlin metadata */
    @NotNull
    public final az8 pageUtils = new az8(SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME, wv8.a.n(System.currentTimeMillis()));

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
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

    private final void M0() {
        WristHistoryViewModel wristHistoryViewModel = this.wristHistoryViewModel;
        if (wristHistoryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wristHistoryViewModel");
            wristHistoryViewModel = null;
        }
        wristHistoryViewModel.w(SlicePageUtil.CHART_DETAILS_START_TIME, System.currentTimeMillis());
    }

    public static final void P0(WristTemperatureHistoryDayFragment wristTemperatureHistoryDayFragment, View view) {
        FragmentActivity activity = wristTemperatureHistoryDayFragment.getActivity();
        if (activity != null) {
            activity.startActivity(new Intent(wristTemperatureHistoryDayFragment.getActivity(), (Class<?>) WristTemperatureDescriptionActivity.class));
        }
        if (wristTemperatureHistoryDayFragment.e1()) {
            return;
        }
        pqc.a().a("moduleid", 4).a("position1", 1).a("position2", 2).b();
    }

    public static final Unit Q0(WristTemperatureHistoryDayFragment wristTemperatureHistoryDayFragment, az8.b bVar) {
        WristHistoryViewModel wristHistoryViewModel = wristTemperatureHistoryDayFragment.wristHistoryViewModel;
        if (wristHistoryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wristHistoryViewModel");
            wristHistoryViewModel = null;
        }
        wristHistoryViewModel.z(bVar.sendStartTimestamp, bVar.sendEndTimestamp, 4);
        return Unit.INSTANCE;
    }

    public static final void R0(WristTemperatureHistoryDayFragment wristTemperatureHistoryDayFragment, View view) {
        CardView cardView = wristTemperatureHistoryDayFragment.mAboutWristTLayout;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAboutWristTLayout");
            cardView = null;
        }
        cardView.setVisibility(8);
        hnh.m("wrist_day_explain").D("wrist_day_explain", false);
        if (wristTemperatureHistoryDayFragment.e1()) {
            return;
        }
        pqc.a().a("moduleid", 4).a("position1", 1).a("position2", 1).b();
    }

    public static final void S0(WristTemperatureHistoryDayFragment wristTemperatureHistoryDayFragment, View view) {
        CardView cardView = wristTemperatureHistoryDayFragment.mExplanationLayout;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExplanationLayout");
            cardView = null;
        }
        cardView.setVisibility(8);
        hnh.m("wrist_day_bubble").D("wrist_day_bubble", false);
    }

    public static final void T0(WristTemperatureHistoryDayFragment wristTemperatureHistoryDayFragment, View view) {
        wristTemperatureHistoryDayFragment.n1(new WristTemperatureUndulationFrag());
    }

    public static final void U0(WristTemperatureHistoryDayFragment wristTemperatureHistoryDayFragment, View view) {
        wristTemperatureHistoryDayFragment.n1(new WristTemperatureScopeFrag(wristTemperatureHistoryDayFragment.curMinWrist, wristTemperatureHistoryDayFragment.curMaxWrist, wristTemperatureHistoryDayFragment.curChartStartTime, wristTemperatureHistoryDayFragment.curChartEndTime));
        if (wristTemperatureHistoryDayFragment.e1()) {
            return;
        }
        pqc.a().a("moduleid", 5).a("position1", 1).b();
    }

    public static final void V0(WristTemperatureHistoryDayFragment wristTemperatureHistoryDayFragment, View view) {
        wristTemperatureHistoryDayFragment.o1();
    }

    public static final void W0(WristTemperatureHistoryDayFragment wristTemperatureHistoryDayFragment, View view) {
        wristTemperatureHistoryDayFragment.o1();
    }

    public static final void X0(WristTemperatureHistoryDayFragment wristTemperatureHistoryDayFragment, View view) throws Resources.NotFoundException {
        WristDayChart wristDayChart = wristTemperatureHistoryDayFragment.mDayChart;
        WristDayChart wristDayChart2 = null;
        if (wristDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            wristDayChart = null;
        }
        WristDayChart wristDayChart3 = wristTemperatureHistoryDayFragment.mDayChart;
        if (wristDayChart3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
        } else {
            wristDayChart2 = wristDayChart3;
        }
        wristDayChart.setCurrentItem(wristDayChart2.getCurrentItem() - 1, true);
        if (wristTemperatureHistoryDayFragment.e1()) {
            return;
        }
        pqc.a().a("moduleid", 3).a("position1", 1).a("element", wristTemperatureHistoryDayFragment.currentDate.plusDays(-1L).toString()).b();
    }

    public static final void Z0(WristTemperatureHistoryDayFragment wristTemperatureHistoryDayFragment, View view) throws Resources.NotFoundException {
        WristDayChart wristDayChart = wristTemperatureHistoryDayFragment.mDayChart;
        WristDayChart wristDayChart2 = null;
        if (wristDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            wristDayChart = null;
        }
        WristDayChart wristDayChart3 = wristTemperatureHistoryDayFragment.mDayChart;
        if (wristDayChart3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
        } else {
            wristDayChart2 = wristDayChart3;
        }
        wristDayChart.setCurrentItem(wristDayChart2.getCurrentItem() + 1, true);
        if (wristTemperatureHistoryDayFragment.e1()) {
            return;
        }
        pqc.a().a("moduleid", 3).a("position1", 2).a("element", wristTemperatureHistoryDayFragment.currentDate.plusDays(1L).toString()).b();
    }

    private final void a1() {
        this.wristHistoryViewModel = (WristHistoryViewModel) new ViewModelProvider(this).get(WristHistoryViewModel.class);
        WristHistoryViewModel wristHistoryViewModel = null;
        if (e1()) {
            WristHistoryViewModel wristHistoryViewModel2 = this.wristHistoryViewModel;
            if (wristHistoryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wristHistoryViewModel");
                wristHistoryViewModel2 = null;
            }
            FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
            Intrinsics.checkNotNull(familyMoreDataDetailConfigBean);
            wristHistoryViewModel2.A(familyMoreDataDetailConfigBean.getSsoid());
        }
        WristHistoryViewModel wristHistoryViewModel3 = this.wristHistoryViewModel;
        if (wristHistoryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wristHistoryViewModel");
            wristHistoryViewModel3 = null;
        }
        wristHistoryViewModel3.u().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.xxp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WristTemperatureHistoryDayFragment.b1(this.i, (List) obj);
            }
        }));
        WristHistoryViewModel wristHistoryViewModel4 = this.wristHistoryViewModel;
        if (wristHistoryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wristHistoryViewModel");
        } else {
            wristHistoryViewModel = wristHistoryViewModel4;
        }
        wristHistoryViewModel.v().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.yxp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WristTemperatureHistoryDayFragment.c1(this.i, (List) obj);
            }
        }));
    }

    public static final Unit b1(WristTemperatureHistoryDayFragment wristTemperatureHistoryDayFragment, List list) throws Resources.NotFoundException {
        if (!bwa.a(list)) {
            f2b.o("WTDayFragment", "wrist data size" + list.size());
            f2b.o("WTDayFragment", "wrist data " + list);
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(i, iwp.INSTANCE.g((jwp) list.get(i)));
            }
            iwp.INSTANCE.i(wristTemperatureHistoryDayFragment.mDataStatList, arrayList);
            wristTemperatureHistoryDayFragment.s1(arrayList, wristTemperatureHistoryDayFragment.pageUtils.getCurrentItemIndex());
        }
        return Unit.INSTANCE;
    }

    public static final Unit c1(WristTemperatureHistoryDayFragment wristTemperatureHistoryDayFragment, List list) throws Resources.NotFoundException {
        long jO;
        long jN;
        long jO2;
        f2b.o("WTDayFragment", "wrist stat data size" + list.size());
        f2b.o("WTDayFragment", "wrist stat data " + list);
        if (bwa.a(list)) {
            f2b.o("WTDayFragment", "wrist DataStat is NullOrEmpty");
            long j = wristTemperatureHistoryDayFragment.jumpDate;
            if (j != 0) {
                wv8 wv8Var = wv8.a;
                jO = wv8Var.o(j);
                jN = wv8Var.n(wristTemperatureHistoryDayFragment.jumpDate);
            } else if (wristTemperatureHistoryDayFragment.e1()) {
                wv8 wv8Var2 = wv8.a;
                FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = wristTemperatureHistoryDayFragment.familyDetailConfig;
                Intrinsics.checkNotNull(familyMoreDataDetailConfigBean);
                jO = wv8Var2.o(familyMoreDataDetailConfigBean.getDayTime());
                FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean2 = wristTemperatureHistoryDayFragment.familyDetailConfig;
                Intrinsics.checkNotNull(familyMoreDataDetailConfigBean2);
                jN = wv8Var2.n(familyMoreDataDetailConfigBean2.getDayTime());
            } else {
                wv8 wv8Var3 = wv8.a;
                jO = wv8Var3.o(System.currentTimeMillis());
                jN = wv8Var3.n(System.currentTimeMillis());
            }
            long j2 = jO;
            long j3 = jN;
            jwp jwpVar = new jwp(j2, j3, new ArrayList());
            wristTemperatureHistoryDayFragment.pageUtils.g(j2);
            wristTemperatureHistoryDayFragment.s1(CollectionsKt.listOf(jwpVar), 0);
            wristTemperatureHistoryDayFragment.t1(0L);
            wristTemperatureHistoryDayFragment.r1(wv8.a.b(j3));
        } else {
            wv8 wv8Var4 = wv8.a;
            long jF = wv8Var4.f(((WristTemperatureStat) list.get(0)).getDate());
            wristTemperatureHistoryDayFragment.mLastDataTime = wv8Var4.f(((WristTemperatureStat) list.get(list.size() - 1)).getDate());
            wristTemperatureHistoryDayFragment.pageUtils.g(wv8Var4.o(jF));
            if (wristTemperatureHistoryDayFragment.e1()) {
                az8 az8Var = wristTemperatureHistoryDayFragment.pageUtils;
                FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean3 = wristTemperatureHistoryDayFragment.familyDetailConfig;
                Intrinsics.checkNotNull(familyMoreDataDetailConfigBean3);
                az8Var.f(wv8Var4.o(familyMoreDataDetailConfigBean3.getDayTime()), 5, 20, false);
                FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean4 = wristTemperatureHistoryDayFragment.familyDetailConfig;
                Intrinsics.checkNotNull(familyMoreDataDetailConfigBean4);
                jO2 = familyMoreDataDetailConfigBean4.getDayTime();
            } else {
                long j4 = wristTemperatureHistoryDayFragment.jumpDate;
                if (j4 != 0) {
                    f2b.o("WTDayFragment", "jumpData" + j4);
                    if (wristTemperatureHistoryDayFragment.jumpDate < wv8Var4.o(jF)) {
                        wristTemperatureHistoryDayFragment.pageUtils.g(wristTemperatureHistoryDayFragment.jumpDate);
                    }
                    wristTemperatureHistoryDayFragment.pageUtils.f(wristTemperatureHistoryDayFragment.jumpDate, 5, 20, false);
                    jO2 = wristTemperatureHistoryDayFragment.jumpDate;
                } else {
                    wristTemperatureHistoryDayFragment.pageUtils.f(wv8Var4.o(wristTemperatureHistoryDayFragment.mLastDataTime), 5, 20, false);
                    jO2 = wv8Var4.o(wristTemperatureHistoryDayFragment.mLastDataTime);
                }
            }
            Intrinsics.checkNotNull(list);
            wristTemperatureHistoryDayFragment.mDataStatList = list;
            wristTemperatureHistoryDayFragment.t1(jO2);
            wristTemperatureHistoryDayFragment.r1(jO2);
        }
        return Unit.INSTANCE;
    }

    private final boolean e1() {
        return this.familyDetailConfig != null;
    }

    private final void n1(COUIPanelFragment fragment) {
        FragmentManager supportFragmentManager;
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment;
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = this.mDialogFragment;
        if (cOUIBottomSheetDialogFragment2 != null) {
            cOUIBottomSheetDialogFragment2.dismiss();
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = new COUIBottomSheetDialogFragment();
        this.mDialogFragment = cOUIBottomSheetDialogFragment3;
        cOUIBottomSheetDialogFragment3.setMainPanelFragment(fragment);
        FragmentActivity activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (cOUIBottomSheetDialogFragment = this.mDialogFragment) == null) {
            return;
        }
        cOUIBottomSheetDialogFragment.show(supportFragmentManager, "bottomfragment");
    }

    private final void o1() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.widget.LinearLayout] */
    @SuppressLint({"StringFormatMatches"})
    private final void q1(int num) throws Resources.NotFoundException {
        String quantityString;
        Resources resources;
        ConstraintLayout constraintLayout = this.mDataDetailLayout;
        TextView textView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataDetailLayout");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(8);
        LinearLayout linearLayout = this.mNoDataLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNoDataLayout");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        if (num == -1) {
            ConstraintLayout constraintLayout2 = this.mDataDetailLayout;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDataDetailLayout");
                constraintLayout2 = null;
            }
            constraintLayout2.setVisibility(0);
            ?? r7 = this.mNoDataLayout;
            if (r7 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("mNoDataLayout");
            } else {
                textView = r7;
            }
            textView.setVisibility(8);
            return;
        }
        if (num == 0) {
            TextView textView2 = this.mDialogTitle1;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDialogTitle1");
                textView2 = null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.mDialogTitle2;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDialogTitle2");
                textView3 = null;
            }
            textView3.setVisibility(8);
            TextView textView4 = this.mDialogContent1;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDialogContent1");
            } else {
                textView = textView4;
            }
            textView.setText(getString(R$string.health_wrist_no_data_1));
            return;
        }
        if (num == 1) {
            TextView textView5 = this.mDialogTitle1;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDialogTitle1");
                textView5 = null;
            }
            textView5.setVisibility(0);
            TextView textView6 = this.mDialogTitle2;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDialogTitle2");
                textView6 = null;
            }
            textView6.setVisibility(8);
            TextView textView7 = this.mDialogContent1;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDialogContent1");
            } else {
                textView = textView7;
            }
            textView.setText(getString(R$string.health_wrist_no_data_2));
            return;
        }
        if (num != 2) {
            return;
        }
        TextView textView8 = this.mDialogTitle1;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDialogTitle1");
            textView8 = null;
        }
        textView8.setVisibility(8);
        TextView textView9 = this.mDialogTitle2;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDialogTitle2");
            textView9 = null;
        }
        textView9.setVisibility(0);
        TextView textView10 = this.mDialogTitle2;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDialogTitle2");
            textView10 = null;
        }
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null) {
            quantityString = null;
        } else {
            int i = R$plurals.health_wrist_base_line_count_down;
            int i2 = this.countDown;
            quantityString = resources.getQuantityString(i, i2, Integer.valueOf(i2));
        }
        textView10.setText(quantityString);
        TextView textView11 = this.mDialogContent1;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDialogContent1");
        } else {
            textView = textView11;
        }
        textView.setText(getString(R$string.health_wrist_no_data_3));
    }

    private final void s1(List<jwp> dataList, int currentItem) throws Resources.NotFoundException {
        WristDayChart wristDayChart = this.mDayChart;
        WristDayChart wristDayChart2 = null;
        if (wristDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            wristDayChart = null;
        }
        wristDayChart.setData(dataList);
        this.ifRequest = false;
        if (dataList.size() == 1) {
            ViewPager.OnPageChangeListener onPageChangeListener = this.mPageListener;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageSelected(0);
                return;
            }
            return;
        }
        WristDayChart wristDayChart3 = this.mDayChart;
        if (wristDayChart3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
        } else {
            wristDayChart2 = wristDayChart3;
        }
        wristDayChart2.setCurrentItem(currentItem, false);
    }

    public final void H0() {
        WristDayChart wristDayChart = this.mDayChart;
        if (wristDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            wristDayChart = null;
        }
        wristDayChart.c();
    }

    public final int I0(long timestamp) {
        List<WristTemperatureStat> list = this.mDataStatList;
        if (list != null && !list.isEmpty()) {
            int size = this.mDataStatList.size();
            for (int i = 0; i < size; i++) {
                wv8 wv8Var = wv8.a;
                if (wv8Var.b(timestamp) == wv8Var.b(wv8Var.f(this.mDataStatList.get(i).getDate()))) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final int L0(WristTemperatureStat wristTemperatureStat) {
        if (wristTemperatureStat.getWristTemperature() == 0 && wristTemperatureStat.getConfidence() == 0) {
            f2b.o("WTDayFragment", "wristTemperature is 0 and confidence is 0");
            return 1;
        }
        if (this.curChartEndTime - this.curChartStartTime < 1200000) {
            f2b.o("WTDayFragment", "time less than 20");
            return 0;
        }
        if (wristTemperatureStat.getMax() != 0 && wristTemperatureStat.getMin() != 0) {
            return -1;
        }
        f2b.o("WTDayFragment", "max or min is 0");
        return 0;
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristDayChart.a
    public void b0() {
        TextView textView = this.mWristValue;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWristValue");
            textView = null;
        }
        textView.setVisibility(4);
        TextView textView3 = this.mChartTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChartTitle");
            textView3 = null;
        }
        textView3.setVisibility(4);
        TextView textView4 = this.mChartUnit;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChartUnit");
        } else {
            textView2 = textView4;
        }
        textView2.setVisibility(4);
    }

    @SuppressLint({"InflateParams"})
    public final void f1(List<String> messageList) {
        List<String> list = messageList;
        if (list == null || list.isEmpty()) {
            return;
        }
        ZFlowLayout zFlowLayout = this.mStateLayout;
        if (zFlowLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStateLayout");
            zFlowLayout = null;
        }
        zFlowLayout.setVisibility(0);
        TextView textView = this.mStateNoData;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStateNoData");
            textView = null;
        }
        textView.setVisibility(8);
        ZFlowLayout zFlowLayout2 = this.mStateLayout;
        if (zFlowLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStateLayout");
            zFlowLayout2 = null;
        }
        zFlowLayout2.removeAllViews();
        if (messageList.size() > 3) {
            ZFlowLayout zFlowLayout3 = this.mStateLayout;
            if (zFlowLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStateLayout");
                zFlowLayout3 = null;
            }
            zFlowLayout3.n(true);
        } else {
            ZFlowLayout zFlowLayout4 = this.mStateLayout;
            if (zFlowLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStateLayout");
                zFlowLayout4 = null;
            }
            zFlowLayout4.n(false);
        }
        int size = messageList.size();
        for (int i = 0; i < size; i++) {
            View viewInflate = LayoutInflater.from(getActivity()).inflate(R$layout.health_wrist_state_card_item, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R$id.wrist_state_item_tv)).setText(messageList.get(i));
            ZFlowLayout zFlowLayout5 = this.mStateLayout;
            if (zFlowLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStateLayout");
                zFlowLayout5 = null;
            }
            zFlowLayout5.addView(viewInflate);
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_wrist_temperature_fragment_day;
    }

    public final void i1() {
        WristDayChart wristDayChart = this.mDayChart;
        if (wristDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            wristDayChart = null;
        }
        wristDayChart.d();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        String ssoid;
        Integer numA;
        M0();
        if (e1()) {
            FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
            if (familyMoreDataDetailConfigBean == null || (ssoid = familyMoreDataDetailConfigBean.getSsoid()) == null || (numA = vyp.INSTANCE.a(ssoid)) == null) {
                return;
            }
            this.countDown = numA.intValue();
            return;
        }
        String strH = ly8.h();
        this.countDown = ((IDataSyncService) u1.c().g(IDataSyncService.class)).i(strH);
        int iD = ((IDataSyncService) u1.c().g(IDataSyncService.class)).d(strH);
        this.wristStat = iD;
        if (iD == 3) {
            this.ifShowBubble = hnh.m("wrist_day_bubble").h("wrist_day_bubble", true);
        }
        int i = this.countDown;
        this.ifShowCountDown = (i == 0 || i == -1) ? false : true;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        if (getActivity() instanceof WristTemperatureHistoryActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryActivity");
            this.jumpDate = ((WristTemperatureHistoryActivity) activity).getJumpDate();
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryActivity");
            if (((WristTemperatureHistoryActivity) activity2).getFamilyDetailConfig() != null) {
                FragmentActivity activity3 = getActivity();
                Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryActivity");
                this.familyDetailConfig = ((WristTemperatureHistoryActivity) activity3).getFamilyDetailConfig();
            }
        }
        a1();
        View viewG0 = g0(R$id.tv_date);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        this.mDateTv = (TextView) viewG0;
        View viewG02 = g0(R$id.date_icon);
        Intrinsics.checkNotNullExpressionValue(viewG02, "findViewById(...)");
        this.mDownIv = (ImageView) viewG02;
        View viewG03 = g0(R$id.iv_previous);
        Intrinsics.checkNotNullExpressionValue(viewG03, "findViewById(...)");
        this.mPreIv = (ImageView) viewG03;
        View viewG04 = g0(R$id.iv_next);
        Intrinsics.checkNotNullExpressionValue(viewG04, "findViewById(...)");
        this.mNextIv = (ImageView) viewG04;
        View viewG05 = g0(R$id.health_wrist_day_chart);
        Intrinsics.checkNotNullExpressionValue(viewG05, "findViewById(...)");
        this.mDayChart = (WristDayChart) viewG05;
        View viewG06 = g0(R$id.loading_health_wrist_t_history);
        Intrinsics.checkNotNullExpressionValue(viewG06, "findViewById(...)");
        this.mLoading = (LinearLayout) viewG06;
        View viewG07 = g0(R$id.scrollview_wrist_t);
        Intrinsics.checkNotNullExpressionValue(viewG07, "findViewById(...)");
        this.mScrollView = (BounceScrollView) viewG07;
        View viewG08 = g0(R$id.health_wrist_t_view_instructions);
        Intrinsics.checkNotNullExpressionValue(viewG08, "findViewById(...)");
        this.mInstructionsText = (TextView) viewG08;
        View viewG09 = g0(R$id.health_wrist_t_explanation_Layout);
        Intrinsics.checkNotNullExpressionValue(viewG09, "findViewById(...)");
        this.mExplanationLayout = (CardView) viewG09;
        View viewG010 = g0(R$id.dialog_dismiss);
        Intrinsics.checkNotNullExpressionValue(viewG010, "findViewById(...)");
        this.mDialogDismiss = (ImageView) viewG010;
        View viewG011 = g0(R$id.no_data_detail_title1);
        Intrinsics.checkNotNullExpressionValue(viewG011, "findViewById(...)");
        this.mDialogTitle1 = (TextView) viewG011;
        View viewG012 = g0(R$id.no_data_detail_title2);
        Intrinsics.checkNotNullExpressionValue(viewG012, "findViewById(...)");
        this.mDialogTitle2 = (TextView) viewG012;
        View viewG013 = g0(R$id.no_data_detail_content1);
        Intrinsics.checkNotNullExpressionValue(viewG013, "findViewById(...)");
        this.mDialogContent1 = (TextView) viewG013;
        View viewG014 = g0(R$id.data_detail_layout);
        Intrinsics.checkNotNullExpressionValue(viewG014, "findViewById(...)");
        this.mDataDetailLayout = (ConstraintLayout) viewG014;
        View viewG015 = g0(R$id.no_data_detail_layout);
        Intrinsics.checkNotNullExpressionValue(viewG015, "findViewById(...)");
        this.mNoDataLayout = (LinearLayout) viewG015;
        View viewG016 = g0(R$id.about_wrist_temperature_layout);
        Intrinsics.checkNotNullExpressionValue(viewG016, "findViewById(...)");
        this.mAboutWristTLayout = (CardView) viewG016;
        View viewG017 = g0(R$id.about_wrist_temperature_dismiss);
        Intrinsics.checkNotNullExpressionValue(viewG017, "findViewById(...)");
        this.mCardViewDismiss = (ImageView) viewG017;
        View viewG018 = g0(R$id.wrist_t_learn_more);
        Intrinsics.checkNotNullExpressionValue(viewG018, "findViewById(...)");
        this.mLearnMoreTv = (TextView) viewG018;
        View viewG019 = g0(R$id.wrist_t_state_layout);
        Intrinsics.checkNotNullExpressionValue(viewG019, "findViewById(...)");
        this.mStateLayout = (ZFlowLayout) viewG019;
        View viewG020 = g0(R$id.tv_wrist_t_state_nodata);
        Intrinsics.checkNotNullExpressionValue(viewG020, "findViewById(...)");
        this.mStateNoData = (TextView) viewG020;
        View viewG021 = g0(R$id.health_wrist_t_range_text);
        Intrinsics.checkNotNullExpressionValue(viewG021, "findViewById(...)");
        this.mChartTitle = (TextView) viewG021;
        View viewG022 = g0(R$id.tv_health_wrist_t_range);
        Intrinsics.checkNotNullExpressionValue(viewG022, "findViewById(...)");
        this.mWristValue = (TextView) viewG022;
        View viewG023 = g0(R$id.tv_health_wrist_unit);
        Intrinsics.checkNotNullExpressionValue(viewG023, "findViewById(...)");
        this.mChartUnit = (TextView) viewG023;
        View viewG024 = g0(R$id.tv_wrist_t_range);
        Intrinsics.checkNotNullExpressionValue(viewG024, "findViewById(...)");
        this.mWristDetailValue = (TextView) viewG024;
        View viewG025 = g0(R$id.wrist_state_cardview);
        Intrinsics.checkNotNullExpressionValue(viewG025, "findViewById(...)");
        this.mStateCardView = (CardView) viewG025;
        rlo.d(this, g0(R$id.fl_stress_date_container));
        rlo.d(this, g0(R$id.ll_range_container));
        rlo.d(this, g0(R$id.health_stress_view_explanation));
        rlo.d(this, g0(R$id.ll_wrist_day_content));
        WristDayChart wristDayChart = this.mDayChart;
        WristDayChart wristDayChart2 = null;
        if (wristDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            wristDayChart = null;
        }
        wristDayChart.f(this);
        ZFlowLayout zFlowLayout = this.mStateLayout;
        if (zFlowLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStateLayout");
            zFlowLayout = null;
        }
        zFlowLayout.l(oth.a(getContext(), 8.0f));
        ZFlowLayout zFlowLayout2 = this.mStateLayout;
        if (zFlowLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStateLayout");
            zFlowLayout2 = null;
        }
        zFlowLayout2.o(oth.a(getContext(), 14.0f));
        ZFlowLayout zFlowLayout3 = this.mStateLayout;
        if (zFlowLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStateLayout");
            zFlowLayout3 = null;
        }
        zFlowLayout3.l(oth.a(zFlowLayout3.getContext(), 8.0f));
        zFlowLayout3.o(oth.a(zFlowLayout3.getContext(), 14.0f));
        zFlowLayout3.m(4);
        if (hnh.m("wrist_day_explain").h("wrist_day_explain", true)) {
            CardView cardView = this.mAboutWristTLayout;
            if (cardView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAboutWristTLayout");
                cardView = null;
            }
            cardView.setVisibility(0);
        }
        TextView textView = this.mLearnMoreTv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLearnMoreTv");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.wxp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WristTemperatureHistoryDayFragment.P0(this.i, view2);
            }
        });
        ImageView imageView = this.mCardViewDismiss;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCardViewDismiss");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zxp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WristTemperatureHistoryDayFragment.R0(this.i, view2);
            }
        });
        ImageView imageView2 = this.mDialogDismiss;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDialogDismiss");
            imageView2 = null;
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ayp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WristTemperatureHistoryDayFragment.S0(this.i, view2);
            }
        });
        TextView textView2 = this.mInstructionsText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstructionsText");
            textView2 = null;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.byp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WristTemperatureHistoryDayFragment.T0(this.i, view2);
            }
        });
        ConstraintLayout constraintLayout = this.mDataDetailLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataDetailLayout");
            constraintLayout = null;
        }
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.cyp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WristTemperatureHistoryDayFragment.U0(this.i, view2);
            }
        });
        TextView textView3 = this.mDateTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDateTv");
            textView3 = null;
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.dyp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WristTemperatureHistoryDayFragment.V0(this.i, view2);
            }
        });
        ImageView imageView3 = this.mDownIv;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDownIv");
            imageView3 = null;
        }
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.eyp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WristTemperatureHistoryDayFragment.W0(this.i, view2);
            }
        });
        ImageView imageView4 = this.mPreIv;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreIv");
            imageView4 = null;
        }
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fyp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Resources.NotFoundException {
                WristTemperatureHistoryDayFragment.X0(this.i, view2);
            }
        });
        ImageView imageView5 = this.mNextIv;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNextIv");
            imageView5 = null;
        }
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gyp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Resources.NotFoundException {
                WristTemperatureHistoryDayFragment.Z0(this.i, view2);
            }
        });
        this.mPageListener = new ViewPager.OnPageChangeListener() { // from class: com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryDayFragment.initView.11
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onPageSelected(int position) throws Resources.NotFoundException {
                WristDayChart wristDayChart3 = WristTemperatureHistoryDayFragment.this.mDayChart;
                if (wristDayChart3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
                    wristDayChart3 = null;
                }
                jwp jwpVar = wristDayChart3.getData().get(position);
                WristTemperatureHistoryDayFragment.this.k1(jwpVar.getStartTimestamp());
                WristTemperatureHistoryDayFragment.this.j1(jwpVar.getEndTimestamp());
                if (position == 0) {
                    wv8 wv8Var = wv8.a;
                    if (wv8Var.n(jwpVar.getEndTimestamp() - 1000) == WristTemperatureHistoryDayFragment.this.pageUtils.getBorderEndTime() || wv8Var.o(jwpVar.getStartTimestamp()) == WristTemperatureHistoryDayFragment.this.pageUtils.getBorderStartTime()) {
                        f2b.o("WTDayFragment", "the end");
                    } else {
                        long jB = wv8Var.b(jwpVar.getEndTimestamp());
                        if (jB != WristTemperatureHistoryDayFragment.this.pageUtils.getLastRequestTime() && !WristTemperatureHistoryDayFragment.this.ifRequest) {
                            WristTemperatureHistoryDayFragment.this.pageUtils.f(jB, 5, 20, true);
                            WristTemperatureHistoryDayFragment.this.ifRequest = true;
                        }
                    }
                } else {
                    WristDayChart wristDayChart4 = WristTemperatureHistoryDayFragment.this.mDayChart;
                    if (wristDayChart4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
                        wristDayChart4 = null;
                    }
                    if (position == wristDayChart4.getData().size() - 1) {
                    }
                }
                f2b.o("WTDayFragment", "selected date is" + jwpVar.getStartTimestamp());
                WristTemperatureHistoryDayFragment.this.r1(jwpVar.getStartTimestamp());
                WristTemperatureHistoryDayFragment.this.t1(jwpVar.getStartTimestamp());
                WristDayChart wristDayChart5 = WristTemperatureHistoryDayFragment.this.mDayChart;
                if (wristDayChart5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
                    wristDayChart5 = null;
                }
                wristDayChart5.g(position);
                WristDayChart wristDayChart6 = WristTemperatureHistoryDayFragment.this.mDayChart;
                if (wristDayChart6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
                    wristDayChart6 = null;
                }
                WristTemperatureChart mChart = wristDayChart6.getMChart();
                if (mChart != null) {
                    mChart.highlightValue((Highlight) null, true);
                }
            }
        };
        WristDayChart wristDayChart3 = this.mDayChart;
        if (wristDayChart3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
        } else {
            wristDayChart2 = wristDayChart3;
        }
        wristDayChart2.setOnPageChangeListener(this.mPageListener);
        this.pageUtils.e().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.hyp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WristTemperatureHistoryDayFragment.Q0(this.i, (az8.b) obj);
            }
        }));
    }

    public final void j1(long j) {
        this.curChartEndTime = j;
    }

    public final void k1(long j) {
        this.curChartStartTime = j;
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristDayChart.a
    public void onNothingSelected() {
        TextView textView = this.mWristValue;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWristValue");
            textView = null;
        }
        textView.setVisibility(0);
        TextView textView3 = this.mChartTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChartTitle");
            textView3 = null;
        }
        textView3.setVisibility(0);
        if (this.ifShowUnit) {
            TextView textView4 = this.mChartUnit;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChartUnit");
            } else {
                textView2 = textView4;
            }
            textView2.setVisibility(0);
        }
    }

    public final void r1(long timestamp) {
        wv8 wv8Var = wv8.a;
        TextView textView = null;
        if (wv8Var.o(timestamp) <= this.pageUtils.getBorderStartTime() || timestamp == 0) {
            ImageView imageView = this.mPreIv;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPreIv");
                imageView = null;
            }
            imageView.setVisibility(4);
        } else {
            ImageView imageView2 = this.mPreIv;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPreIv");
                imageView2 = null;
            }
            imageView2.setVisibility(0);
        }
        if (wv8Var.n(timestamp) >= this.pageUtils.getBorderEndTime() || timestamp == 0) {
            ImageView imageView3 = this.mNextIv;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNextIv");
                imageView3 = null;
            }
            imageView3.setVisibility(4);
        } else {
            ImageView imageView4 = this.mNextIv;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNextIv");
                imageView4 = null;
            }
            imageView4.setVisibility(0);
        }
        long jN = wv8Var.n(timestamp);
        this.currentDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(jN), ZoneId.systemDefault()).toLocalDate();
        if (LocalDate.now().getYear() == i55.q(jN)) {
            TextView textView2 = this.mDateTv;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDateTv");
            } else {
                textView = textView2;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s, %s", Arrays.copyOf(new Object[]{op9.d(jN, "MMMdd"), op9.a(requireActivity(), jN)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            return;
        }
        TextView textView3 = this.mDateTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDateTv");
        } else {
            textView = textView3;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("%s, %s", Arrays.copyOf(new Object[]{op9.d(jN, "yyyyMMMdd"), op9.a(requireActivity(), jN)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView.setText(str2);
    }

    @SuppressLint({"StringFormatMatches"})
    public final void t1(long timestamp) throws Resources.NotFoundException {
        int iI0 = timestamp == 0 ? -1 : I0(wv8.a.n(timestamp));
        WristTemperatureStat wristTemperatureStat = iI0 == -1 ? new WristTemperatureStat(null, null, null, 0, null, 0, 1, 0, 0, 0, 0, 0, 0L, 0, 16319, null) : this.mDataStatList.get(iI0);
        f2b.o("WTDayFragment", "updateData :" + wristTemperatureStat);
        iwp.Companion companion = iwp.INSTANCE;
        float fE = companion.e(wristTemperatureStat);
        int iL0 = L0(wristTemperatureStat);
        CardView cardView = null;
        if (fE == -10000.0f) {
            TextView textView = this.mWristValue;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWristValue");
                textView = null;
            }
            textView.setText(getString(com.heytap.health.health_base.R$string.health_base_no_data));
            TextView textView2 = this.mWristValue;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWristValue");
                textView2 = null;
            }
            textView2.setTextSize(20.0f);
            TextView textView3 = this.mChartTitle;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChartTitle");
                textView3 = null;
            }
            textView3.setText(getString(R$string.health_wrist_temperature));
            TextView textView4 = this.mChartUnit;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChartUnit");
                textView4 = null;
            }
            textView4.setVisibility(4);
            this.ifShowUnit = false;
            ZFlowLayout zFlowLayout = this.mStateLayout;
            if (zFlowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStateLayout");
                zFlowLayout = null;
            }
            zFlowLayout.setVisibility(8);
            TextView textView5 = this.mStateNoData;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStateNoData");
                textView5 = null;
            }
            textView5.setVisibility(0);
        } else {
            float wristTemperature = (wristTemperatureStat.getWristTemperature() - wristTemperatureStat.getDayBaseLineWristTemperature()) / 100.0f;
            TextView textView6 = this.mWristValue;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWristValue");
                textView6 = null;
            }
            textView6.setTextSize(34.0f);
            TextView textView7 = this.mWristValue;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWristValue");
                textView7 = null;
            }
            textView7.setText(companion.f(wristTemperature, getContext()));
            TextView textView8 = this.mChartUnit;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChartUnit");
                textView8 = null;
            }
            textView8.setVisibility(0);
            this.ifShowUnit = true;
            if (iL0 == -1) {
                this.curMaxWrist = companion.c(wristTemperatureStat);
                this.curMinWrist = companion.d(wristTemperatureStat);
                String strF = companion.f(this.curMaxWrist, getContext());
                String strF2 = companion.f(this.curMinWrist, getContext());
                if (a1o.a.b()) {
                    TextView textView9 = this.mWristDetailValue;
                    if (textView9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mWristDetailValue");
                        textView9 = null;
                    }
                    textView9.setText(getString(R$string.health_wrist_temperature_format_data, strF2, strF) + getString(R$string.health_wrist_temperature_unit_f));
                } else {
                    TextView textView10 = this.mWristDetailValue;
                    if (textView10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mWristDetailValue");
                        textView10 = null;
                    }
                    textView10.setText(getString(R$string.health_wrist_temperature_format_data, strF2, strF) + getString(R$string.health_wrist_temperature_unit));
                }
            }
            f1(companion.b(wristTemperatureStat.getSymptoms(), wristTemperatureStat.getActions(), getContext()));
        }
        if (this.ifShowBubble && Intrinsics.areEqual(this.currentDate, LocalDate.now())) {
            CardView cardView2 = this.mExplanationLayout;
            if (cardView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mExplanationLayout");
                cardView2 = null;
            }
            cardView2.setVisibility(0);
        } else {
            CardView cardView3 = this.mExplanationLayout;
            if (cardView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mExplanationLayout");
                cardView3 = null;
            }
            cardView3.setVisibility(8);
        }
        if (this.ifShowCountDown && Intrinsics.areEqual(this.currentDate, LocalDate.now())) {
            CardView cardView4 = this.mStateCardView;
            if (cardView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStateCardView");
            } else {
                cardView = cardView4;
            }
            cardView.setVisibility(8);
            iL0 = 2;
        } else {
            CardView cardView5 = this.mStateCardView;
            if (cardView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStateCardView");
            } else {
                cardView = cardView5;
            }
            cardView.setVisibility(0);
        }
        q1(iL0);
    }
}
