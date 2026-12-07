package com.heytap.health.heartrate.ui;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.health.storemodel.DataModel;
import com.heytap.health.heartrate.R$id;
import com.heytap.health.heartrate.ui.HeartRateCalendarFragment;
import com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment;
import com.heytap.health.heartrate.ui.card.HeartWarnCard;
import com.heytap.health.heartrate.ui.card.RestingChartCard;
import com.heytap.health.heartrate.ui.card.SleepChartCard;
import com.heytap.health.heartrate.utils.ChartTimeUnit;
import com.heytap.health.heartrate.viewmodel.HeartRateCardViewModel;
import com.heytap.health.heartrate.viewmodel.HeartRateStoreViewModel;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.sm8;
import com.oplus.aiunit.vision.xfl;
import com.oplus.aiunit.vision.yfl;
import com.oplus.wearable.linkservice.sdk.Node;
import java.time.LocalDate;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0014\b&\u0018\u0000 ¬\u00012\u00020\u00012\u00020\u0002:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H&¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H&¢\u0006\u0004\b\"\u0010\u0004J\u0017\u0010$\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u001aH&¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u001aH&¢\u0006\u0004\b&\u0010%J\u0019\u0010'\u001a\u00020\u001a2\b\b\u0002\u0010#\u001a\u00020\u001aH&¢\u0006\u0004\b'\u0010%J\u000f\u0010(\u001a\u00020\u0005H&¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010*\u001a\u00020)H&¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0005H\u0016¢\u0006\u0004\b-\u0010\u0004J)\u00102\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dH\u0004¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u001dH\u0004¢\u0006\u0004\b5\u00106J\u001f\u00109\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00172\u0006\u00108\u001a\u00020.H\u0004¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0017H&¢\u0006\u0004\b;\u0010\u0019J\u001d\u0010>\u001a\u00020\u00052\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00050<H\u0004¢\u0006\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010BR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010BR\"\u0010S\u001a\u00020L8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010[\u001a\u00020T8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010a\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010\u0011R\"\u0010g\u001a\u00020)8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010+\"\u0004\be\u0010fR$\u0010o\u001a\u0004\u0018\u00010h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010v\u001a\u00020\u001a8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010z\u001a\u00020\u001a8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bw\u0010q\u001a\u0004\bx\u0010s\"\u0004\by\u0010uR\"\u0010~\u001a\u00020\u001a8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b{\u0010q\u001a\u0004\b|\u0010s\"\u0004\b}\u0010uR%\u0010\u0082\u0001\u001a\u00020\u001a8\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010q\u001a\u0005\b\u0080\u0001\u0010s\"\u0005\b\u0081\u0001\u0010uR&\u0010\u0086\u0001\u001a\u00020\u001a8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010q\u001a\u0005\b\u0084\u0001\u0010s\"\u0005\b\u0085\u0001\u0010uR&\u0010\u008a\u0001\u001a\u00020\u001a8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010q\u001a\u0005\b\u0088\u0001\u0010s\"\u0005\b\u0089\u0001\u0010uR&\u0010\u008e\u0001\u001a\u00020\u001a8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010q\u001a\u0005\b\u008c\u0001\u0010s\"\u0005\b\u008d\u0001\u0010uR&\u0010\u0092\u0001\u001a\u00020\u001a8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010q\u001a\u0005\b\u0090\u0001\u0010s\"\u0005\b\u0091\u0001\u0010uR(\u0010\u0098\u0001\u001a\u00020\u00178\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0005\b\u0095\u0001\u0010\u0019\"\u0006\b\u0096\u0001\u0010\u0097\u0001R,\u0010 \u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0019\u0010£\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0019\u0010¥\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¢\u0001R\u0019\u0010¦\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010¢\u0001R\u0019\u0010¨\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¢\u0001R\u0017\u0010«\u0001\u001a\u00020\u001d8DX\u0084\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010ª\u0001¨\u0006\u00ad\u0001"}, d2 = {"Lcom/heytap/health/heartrate/ui/HeartRateHistoryBaseFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$b;", "<init>", "()V", "", "n1", "o1", "k1", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "x0", "()Lcom/coui/appcompat/panel/COUIPanelFragment;", "X0", "w2", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "Ljava/time/LocalDate;", "date", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "", "y0", "()I", "", "startTime", "endTime", "", "skip", "z1", "(JJZ)V", "u1", "t1", "timestamp", "A0", "(J)J", "W0", "i1", "z2", "Lcom/heytap/health/heartrate/viewmodel/HeartRateCardViewModel;", "w0", "()Lcom/heytap/health/heartrate/viewmodel/HeartRateCardViewModel;", "s1", "v1", "", "timeRageStr", "canPre", "canNext", "N1", "(Ljava/lang/String;ZZ)V", "scrollLeft", "A1", "(Z)V", "position", "element", "C1", "(ILjava/lang/String;)V", "V0", "Lkotlin/Function0;", "block", "B2", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/widget/ImageView;", "n", "Landroid/widget/ImageView;", "mPreIv", "o", "mNextIv", "Landroid/widget/TextView;", TtmlNode.TAG_P, "Landroid/widget/TextView;", "mDateTv", "q", "mDownIv", "Landroidx/core/widget/NestedScrollView;", "r", "Landroidx/core/widget/NestedScrollView;", "S0", "()Landroidx/core/widget/NestedScrollView;", "p2", "(Landroidx/core/widget/NestedScrollView;)V", "mScrollView", "Lcom/heytap/health/base/view/CommonScrollTopLineView;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/base/view/CommonScrollTopLineView;", "R0", "()Lcom/heytap/health/base/view/CommonScrollTopLineView;", "n2", "(Lcom/heytap/health/base/view/CommonScrollTopLineView;)V", "mScrollLine", "t", "Landroid/view/View;", "Q0", "()Landroid/view/View;", "setMLoadingView", "mLoadingView", "u", "Lcom/heytap/health/heartrate/viewmodel/HeartRateCardViewModel;", "U0", "t2", "(Lcom/heytap/health/heartrate/viewmodel/HeartRateCardViewModel;)V", "mViewModel", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "v", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "getMCalendarFragment", "()Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "setMCalendarFragment", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)V", "mCalendarFragment", "w", "J", "T0", "()J", "s2", "(J)V", "mStartTime", "x", "I0", "Y1", "mEndTime", "y", "F0", "S1", "mDefaultEmptyChartStartTime", "z", "H0", "X1", "mDefaultShowStartTime", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "G0", "U1", "mDefaultShowEndTime", "B", "P0", "m2", "mLastStartTime", "C", "M0", "h2", "mLastEndTime", "D", "D0", Node.I_TAG, "mBorderStartTime", ExifInterface.LONGITUDE_EAST, "I", "L0", "Z1", "(I)V", "mFirstHighestYValueCount", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", UserInfo.SEX_FEMALE, "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "B0", "()Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "setFamilyDetailConfig", "(Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "familyDetailConfig", "G", "Z", "isChartShowReported", "H", "isRestCardReported", "isSleepCardReported", "L", "isWarnCardReported", "r1", "()Z", "isFromFamily", "M", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartRateHistoryBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartRateHistoryBaseFragment.kt\ncom/heytap/health/heartrate/ui/HeartRateHistoryBaseFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,321:1\n254#2:322\n*S KotlinDebug\n*F\n+ 1 HeartRateHistoryBaseFragment.kt\ncom/heytap/health/heartrate/ui/HeartRateHistoryBaseFragment\n*L\n161#1:322\n*E\n"})
/* loaded from: classes10.dex */
public abstract class HeartRateHistoryBaseFragment extends BaseFragment implements HeartRateCalendarFragment.b {

    /* renamed from: A, reason: from kotlin metadata */
    public long mDefaultShowEndTime;

    /* renamed from: B, reason: from kotlin metadata */
    public long mLastStartTime;

    /* renamed from: C, reason: from kotlin metadata */
    public long mLastEndTime;

    /* renamed from: D, reason: from kotlin metadata */
    public long mBorderStartTime = SlicePageUtil.CHART_DETAILS_START_TIME;

    /* renamed from: E, reason: from kotlin metadata */
    public int mFirstHighestYValueCount;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyDetailConfig;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean isChartShowReported;

    /* renamed from: H, reason: from kotlin metadata */
    public boolean isRestCardReported;

    /* renamed from: I, reason: from kotlin metadata */
    public boolean isSleepCardReported;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean isWarnCardReported;

    /* renamed from: n, reason: from kotlin metadata */
    public ImageView mPreIv;

    /* renamed from: o, reason: from kotlin metadata */
    public ImageView mNextIv;

    /* renamed from: p, reason: from kotlin metadata */
    public TextView mDateTv;

    /* renamed from: q, reason: from kotlin metadata */
    public ImageView mDownIv;

    /* renamed from: r, reason: from kotlin metadata */
    public NestedScrollView mScrollView;

    /* renamed from: s, reason: from kotlin metadata */
    public CommonScrollTopLineView mScrollLine;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public View mLoadingView;

    /* renamed from: u, reason: from kotlin metadata */
    public HeartRateCardViewModel mViewModel;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment mCalendarFragment;

    /* renamed from: w, reason: from kotlin metadata */
    public long mStartTime;

    /* renamed from: x, reason: from kotlin metadata */
    public long mEndTime;

    /* renamed from: y, reason: from kotlin metadata */
    public long mDefaultEmptyChartStartTime;

    /* renamed from: z, reason: from kotlin metadata */
    public long mDefaultShowStartTime;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/heartrate/ui/HeartRateHistoryBaseFragment$b", "Lcom/oplus/aiunit/vision/xfl;", "Lcom/oplus/aiunit/vision/yfl;", "resultBean", "", "b", "(Lcom/oplus/aiunit/vision/yfl;)V", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends xfl {
        public b() {
            super(HeartRateHistoryBaseFragment.this);
        }

        public static final void m(HeartRateHistoryBaseFragment heartRateHistoryBaseFragment) {
            FragmentActivity activity = heartRateHistoryBaseFragment.getActivity();
            if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            heartRateHistoryBaseFragment.z2();
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(yfl resultBean) {
            Intrinsics.checkNotNullParameter(resultBean, "resultBean");
            sm8.c("HeartRateHistoryBaseFragment", "prepareFetchData:" + i55.a(resultBean.a(), "yyyy-MM-dd HH:mm:ss"));
            HeartRateHistoryBaseFragment.this.s2(SlicePageUtil.CHART_DETAILS_START_TIME);
            HeartRateHistoryBaseFragment heartRateHistoryBaseFragment = HeartRateHistoryBaseFragment.this;
            heartRateHistoryBaseFragment.Y1(heartRateHistoryBaseFragment.A0(System.currentTimeMillis()));
            HeartRateHistoryBaseFragment heartRateHistoryBaseFragment2 = HeartRateHistoryBaseFragment.this;
            heartRateHistoryBaseFragment2.S1(HeartRateHistoryBaseFragment.j1(heartRateHistoryBaseFragment2, 0L, 1, null));
            long mEndTime = d(resultBean.a()) ? HeartRateHistoryBaseFragment.this.getMEndTime() : resultBean.a();
            FamilyMoreDataDetailConfigBean familyDetailConfig = HeartRateHistoryBaseFragment.this.getFamilyDetailConfig();
            if (familyDetailConfig != null) {
                mEndTime = familyDetailConfig.getDayTime();
            }
            HeartRateHistoryBaseFragment heartRateHistoryBaseFragment3 = HeartRateHistoryBaseFragment.this;
            heartRateHistoryBaseFragment3.X1(heartRateHistoryBaseFragment3.W0(mEndTime));
            HeartRateHistoryBaseFragment heartRateHistoryBaseFragment4 = HeartRateHistoryBaseFragment.this;
            heartRateHistoryBaseFragment4.U1(heartRateHistoryBaseFragment4.A0(mEndTime));
            final HeartRateHistoryBaseFragment heartRateHistoryBaseFragment5 = HeartRateHistoryBaseFragment.this;
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.c69
                @Override // java.lang.Runnable
                public final void run() {
                    HeartRateHistoryBaseFragment.b.m(heartRateHistoryBaseFragment5);
                }
            }, HeartRateHistoryBaseFragment.this instanceof HeartRateHistoryDayFragment ? 0L : 500L);
        }
    }

    public static final Unit B1(boolean z) {
        pqc.a().a("moduleid", 4).a("position1", Integer.valueOf(z ? 1 : 2)).b();
        return Unit.INSTANCE;
    }

    public static final Unit L1(HeartRateHistoryBaseFragment heartRateHistoryBaseFragment, int i, String str) {
        pqc.d().a("moduleid", 2).a("position1", Integer.valueOf(heartRateHistoryBaseFragment.V0())).a("position2", Integer.valueOf(i)).a("element", str).b();
        return Unit.INSTANCE;
    }

    public static final void Z0(final HeartRateHistoryBaseFragment heartRateHistoryBaseFragment, View view) {
        heartRateHistoryBaseFragment.u1();
        heartRateHistoryBaseFragment.B2(new Function0() { // from class: com.oplus.aiunit.vision.b69
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HeartRateHistoryBaseFragment.a1(this.i);
            }
        });
    }

    public static final Unit a1(HeartRateHistoryBaseFragment heartRateHistoryBaseFragment) {
        pqc.a aVarA = pqc.a().a("moduleid", 3).a("position1", 1);
        TextView textView = heartRateHistoryBaseFragment.mDateTv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDateTv");
            textView = null;
        }
        aVarA.a("element", textView.getText()).b();
        return Unit.INSTANCE;
    }

    public static final void b1(final HeartRateHistoryBaseFragment heartRateHistoryBaseFragment, View view) {
        heartRateHistoryBaseFragment.t1();
        heartRateHistoryBaseFragment.B2(new Function0() { // from class: com.oplus.aiunit.vision.a69
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HeartRateHistoryBaseFragment.c1(this.i);
            }
        });
    }

    public static final Unit c1(HeartRateHistoryBaseFragment heartRateHistoryBaseFragment) {
        pqc.a aVarA = pqc.a().a("moduleid", 3).a("position1", 2);
        TextView textView = heartRateHistoryBaseFragment.mDateTv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDateTv");
            textView = null;
        }
        aVarA.a("element", textView.getText()).b();
        return Unit.INSTANCE;
    }

    public static final void e1(HeartRateHistoryBaseFragment heartRateHistoryBaseFragment, View view) {
        heartRateHistoryBaseFragment.w2();
    }

    public static final void f1(HeartRateHistoryBaseFragment heartRateHistoryBaseFragment, View view) {
        heartRateHistoryBaseFragment.w2();
    }

    public static /* synthetic */ long j1(HeartRateHistoryBaseFragment heartRateHistoryBaseFragment, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initDefaultStartTime");
        }
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return heartRateHistoryBaseFragment.i1(j);
    }

    private final void k1() {
        new b().k(DataModel.LAST).f(HeartRateStoreViewModel.class);
    }

    private final void n1() {
        R0().m(getContext(), S0());
    }

    private final void o1() {
        final LinearLayout linearLayout = (LinearLayout) g0(R$id.content_container);
        final View.OnScrollChangeListener onScrollChangeListenerK = R0().k();
        S0().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.w59
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                HeartRateHistoryBaseFragment.q1(onScrollChangeListenerK, linearLayout, this, view, i, i2, i3, i4);
            }
        });
    }

    public static final void q1(View.OnScrollChangeListener onScrollChangeListener, LinearLayout linearLayout, HeartRateHistoryBaseFragment heartRateHistoryBaseFragment, View view, int i, int i2, int i3, int i4) {
        View view2;
        if (onScrollChangeListener != null) {
            view2 = view;
            onScrollChangeListener.onScrollChange(view2, i, i2, i3, i4);
        } else {
            view2 = view;
        }
        Rect rect = new Rect();
        view2.getHitRect(rect);
        Intrinsics.checkNotNull(linearLayout);
        int i5 = 1;
        for (View view3 : ViewGroupKt.getChildren(linearLayout)) {
            if (view3 instanceof RestingChartCard) {
                i5++;
                if (!heartRateHistoryBaseFragment.isRestCardReported && view3.getLocalVisibleRect(rect)) {
                    heartRateHistoryBaseFragment.C1(i5, "静息心率");
                    heartRateHistoryBaseFragment.isRestCardReported = true;
                }
            } else if (view3 instanceof SleepChartCard) {
                i5++;
                if (!heartRateHistoryBaseFragment.isSleepCardReported && view3.getLocalVisibleRect(rect)) {
                    heartRateHistoryBaseFragment.C1(i5, "睡眠基准心率");
                    heartRateHistoryBaseFragment.isSleepCardReported = true;
                }
            } else if (view3 instanceof HeartWarnCard) {
                if (view3.getVisibility() == 0) {
                    i5++;
                    if (!heartRateHistoryBaseFragment.isWarnCardReported && view3.getLocalVisibleRect(rect)) {
                        heartRateHistoryBaseFragment.C1(i5, "安静心率预警");
                        heartRateHistoryBaseFragment.isWarnCardReported = true;
                    }
                }
            } else if ((view3 instanceof ConstraintLayout) && !heartRateHistoryBaseFragment.isChartShowReported && view3.getLocalVisibleRect(rect)) {
                heartRateHistoryBaseFragment.C1(i5, "心率范围");
                heartRateHistoryBaseFragment.isChartShowReported = true;
            }
        }
    }

    private final COUIPanelFragment x0() {
        HeartRateCalendarFragment heartRateCalendarFragment = new HeartRateCalendarFragment(this.mLastStartTime, y0() == ChartTimeUnit.DAY.getTimeUnit());
        heartRateCalendarFragment.setOnClickDateListener(this);
        return heartRateCalendarFragment;
    }

    public static final Unit x2() {
        pqc.d().a("moduleid", 3).a("position1", 3).a("position2", -1).b();
        return Unit.INSTANCE;
    }

    public abstract long A0(long timestamp);

    public final void A1(final boolean scrollLeft) {
        B2(new Function0() { // from class: com.oplus.aiunit.vision.y59
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HeartRateHistoryBaseFragment.B1(scrollLeft);
            }
        });
    }

    @Nullable
    /* renamed from: B0, reason: from getter */
    public final FamilyMoreDataDetailConfigBean getFamilyDetailConfig() {
        return this.familyDetailConfig;
    }

    public final void B2(@NotNull Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (r1()) {
            return;
        }
        block.invoke();
    }

    public final void C1(final int position, @NotNull final String element) {
        Intrinsics.checkNotNullParameter(element, "element");
        B2(new Function0() { // from class: com.oplus.aiunit.vision.z59
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HeartRateHistoryBaseFragment.L1(this.i, position, element);
            }
        });
    }

    /* renamed from: D0, reason: from getter */
    public final long getMBorderStartTime() {
        return this.mBorderStartTime;
    }

    /* renamed from: F0, reason: from getter */
    public final long getMDefaultEmptyChartStartTime() {
        return this.mDefaultEmptyChartStartTime;
    }

    /* renamed from: G0, reason: from getter */
    public final long getMDefaultShowEndTime() {
        return this.mDefaultShowEndTime;
    }

    /* renamed from: H0, reason: from getter */
    public final long getMDefaultShowStartTime() {
        return this.mDefaultShowStartTime;
    }

    /* renamed from: I0, reason: from getter */
    public final long getMEndTime() {
        return this.mEndTime;
    }

    /* renamed from: L0, reason: from getter */
    public final int getMFirstHighestYValueCount() {
        return this.mFirstHighestYValueCount;
    }

    /* renamed from: M0, reason: from getter */
    public final long getMLastEndTime() {
        return this.mLastEndTime;
    }

    public final void N1(@Nullable String timeRageStr, boolean canPre, boolean canNext) {
        TextView textView = this.mDateTv;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDateTv");
            textView = null;
        }
        textView.setText(timeRageStr);
        ImageView imageView2 = this.mPreIv;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreIv");
            imageView2 = null;
        }
        imageView2.setVisibility(canPre ? 0 : 4);
        ImageView imageView3 = this.mNextIv;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNextIv");
        } else {
            imageView = imageView3;
        }
        imageView.setVisibility(canNext ? 0 : 4);
    }

    /* renamed from: P0, reason: from getter */
    public final long getMLastStartTime() {
        return this.mLastStartTime;
    }

    @Nullable
    /* renamed from: Q0, reason: from getter */
    public final View getMLoadingView() {
        return this.mLoadingView;
    }

    @NotNull
    public final CommonScrollTopLineView R0() {
        CommonScrollTopLineView commonScrollTopLineView = this.mScrollLine;
        if (commonScrollTopLineView != null) {
            return commonScrollTopLineView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mScrollLine");
        return null;
    }

    public final void R1(long j) {
        this.mBorderStartTime = j;
    }

    @NotNull
    public final NestedScrollView S0() {
        NestedScrollView nestedScrollView = this.mScrollView;
        if (nestedScrollView != null) {
            return nestedScrollView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mScrollView");
        return null;
    }

    public final void S1(long j) {
        this.mDefaultEmptyChartStartTime = j;
    }

    /* renamed from: T0, reason: from getter */
    public final long getMStartTime() {
        return this.mStartTime;
    }

    @NotNull
    public final HeartRateCardViewModel U0() {
        HeartRateCardViewModel heartRateCardViewModel = this.mViewModel;
        if (heartRateCardViewModel != null) {
            return heartRateCardViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        return null;
    }

    public final void U1(long j) {
        this.mDefaultShowEndTime = j;
    }

    public abstract int V0();

    public abstract long W0(long timestamp);

    public final void X0() {
        ImageView imageView = this.mPreIv;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreIv");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.s59
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeartRateHistoryBaseFragment.Z0(this.i, view);
            }
        });
        ImageView imageView2 = this.mNextIv;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNextIv");
            imageView2 = null;
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.t59
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeartRateHistoryBaseFragment.b1(this.i, view);
            }
        });
        ImageView imageView3 = this.mDownIv;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDownIv");
            imageView3 = null;
        }
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.u59
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeartRateHistoryBaseFragment.e1(this.i, view);
            }
        });
        TextView textView2 = this.mDateTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDateTv");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.v59
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeartRateHistoryBaseFragment.f1(this.i, view);
            }
        });
    }

    public final void X1(long j) {
        this.mDefaultShowStartTime = j;
    }

    public final void Y1(long j) {
        this.mEndTime = j;
    }

    public final void Z1(int i) {
        this.mFirstHighestYValueCount = i;
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateCalendarFragment.b
    public void a(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.mFirstHighestYValueCount = 0;
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.mCalendarFragment;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        long epochMilli = date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
        z1(W0(epochMilli), A0(epochMilli), true);
    }

    public final void h2(long j) {
        this.mLastEndTime = j;
    }

    public abstract long i1(long timestamp);

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        String ssoid;
        t2(w0());
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
        if (familyMoreDataDetailConfigBean != null && (ssoid = familyMoreDataDetailConfigBean.getSsoid()) != null) {
            U0().S(ssoid);
        }
        k1();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Bundle arguments = getArguments();
        this.familyDetailConfig = (FamilyMoreDataDetailConfigBean) (arguments != null ? arguments.getSerializable("ARGUMENT_MORE_DATA_DETAIL") : null);
        View viewFindViewById = view.findViewById(R$id.iv_pre);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mPreIv = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.iv_next);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mNextIv = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.tv_date);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mDateTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.iv_down);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.mDownIv = (ImageView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.content_scroll_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        p2((NestedScrollView) viewFindViewById5);
        View viewFindViewById6 = view.findViewById(R$id.scroll_line);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        n2((CommonScrollTopLineView) viewFindViewById6);
        this.mLoadingView = view.findViewById(R$id.loading_view);
        n1();
        X0();
        o1();
    }

    public final void m2(long j) {
        this.mLastStartTime = j;
    }

    public final void n2(@NotNull CommonScrollTopLineView commonScrollTopLineView) {
        Intrinsics.checkNotNullParameter(commonScrollTopLineView, "<set-?>");
        this.mScrollLine = commonScrollTopLineView;
    }

    public final void p2(@NotNull NestedScrollView nestedScrollView) {
        Intrinsics.checkNotNullParameter(nestedScrollView, "<set-?>");
        this.mScrollView = nestedScrollView;
    }

    public final boolean r1() {
        return this.familyDetailConfig != null;
    }

    public void s1() {
    }

    public final void s2(long j) {
        this.mStartTime = j;
    }

    public abstract void t1();

    public final void t2(@NotNull HeartRateCardViewModel heartRateCardViewModel) {
        Intrinsics.checkNotNullParameter(heartRateCardViewModel, "<set-?>");
        this.mViewModel = heartRateCardViewModel;
    }

    public abstract void u1();

    public void v1() {
    }

    @NotNull
    public abstract HeartRateCardViewModel w0();

    public final void w2() {
        FragmentManager supportFragmentManager;
        FragmentActivity activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || supportFragmentManager.getFragments() == null) {
            return;
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.mCalendarFragment;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = new COUIBottomSheetDialogFragment();
        this.mCalendarFragment = cOUIBottomSheetDialogFragment2;
        cOUIBottomSheetDialogFragment2.setDraggable(false);
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = this.mCalendarFragment;
        if (cOUIBottomSheetDialogFragment3 != null) {
            cOUIBottomSheetDialogFragment3.setMainPanelFragment(x0());
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment4 = this.mCalendarFragment;
            if (cOUIBottomSheetDialogFragment4 != null) {
                cOUIBottomSheetDialogFragment4.show(activity2.getSupportFragmentManager(), "HeartRateCalendarFragment");
            }
            B2(new Function0() { // from class: com.oplus.aiunit.vision.x59
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HeartRateHistoryBaseFragment.x2();
                }
            });
        }
    }

    public abstract int y0();

    public abstract void z1(long startTime, long endTime, boolean skip);

    public abstract void z2();
}
