package com.heytap.health.heartrate.ui;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.DashPathEffect;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.TextView;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.LineCandleCombinedChartTouchListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.health_base.R$color;
import com.heytap.health.heartrate.R$layout;
import com.heytap.health.heartrate.R$string;
import com.heytap.health.heartrate.ui.HeartRateDayHorizontalActivity;
import com.heytap.health.heartrate.view.HeartRateDayChart;
import com.heytap.health.heartrate.viewmodel.HeartRateCardViewModel;
import com.heytap.health.lib_chart.R$drawable;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.q49;
import com.oplus.aiunit.vision.r49;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\b\u0016\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001ZB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0019\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u0019\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\"\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00052\u0006\u0010)\u001a\u00020$H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010.\u001a\u00020\u00052\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0005H\u0002¢\u0006\u0004\b0\u0010\u0004R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010>\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u00109R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010H\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010ER\u0018\u0010K\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010JR\u0016\u0010P\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u001e\u0010T\u001a\n Q*\u0004\u0018\u00010\u001f0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR \u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190V0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006["}, d2 = {"Lcom/heytap/health/heartrate/ui/HeartRateDayHorizontalActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "initView", "za", "Da", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "isNeedSetPortrait", "()Z", "isNeedSetLandscape", "isNavigationBarColorTransparent", "allowViewSizeControl", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "va", "Ea", "Lcom/oplus/aiunit/vision/r49;", "heartRateDayBean", "Fa", "(Lcom/oplus/aiunit/vision/r49;)V", "", "position", "", "element", "status", "Ka", "(ILjava/lang/String;I)V", "Landroid/widget/TextView;", "checkTv", "unCheckTv1", "xa", "(Landroid/widget/TextView;Landroid/widget/TextView;)V", "uncheckTv", "Ma", "(Landroid/widget/TextView;)V", "Lcom/github/mikephil/charting/components/LimitLine;", "limitLine", "La", "(Lcom/github/mikephil/charting/components/LimitLine;)V", "ya", "Lcom/heytap/health/heartrate/view/HeartRateDayChart;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/heartrate/view/HeartRateDayChart;", "mChart", "j", "Landroid/view/View;", "mLoadingView", "k", "Landroid/widget/TextView;", "mTitleTv", CmcdData.STREAM_TYPE_LIVE, "mSleepTv", CmcdData.OBJECT_TYPE_MANIFEST, "mRestTv", "Lcom/heytap/health/heartrate/viewmodel/HeartRateCardViewModel;", "n", "Lcom/heytap/health/heartrate/viewmodel/HeartRateCardViewModel;", "mViewModel", "", "o", "J", "mStartTime", TtmlNode.TAG_P, "mEndTime", "q", "Lcom/github/mikephil/charting/components/LimitLine;", "mRestLimitLine", "r", "mSleepLimitLine", CmcdData.STREAMING_FORMAT_SS, "I", "mLimitLineDrawMode", "kotlin.jvm.PlatformType", "t", "Ljava/lang/String;", "ssoid", "Landroidx/lifecycle/Observer;", "", "u", "Landroidx/lifecycle/Observer;", "mObserverDetailData", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public class HeartRateDayHorizontalActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i, reason: from kotlin metadata */
    public HeartRateDayChart mChart;

    /* renamed from: j, reason: from kotlin metadata */
    public View mLoadingView;

    /* renamed from: k, reason: from kotlin metadata */
    public TextView mTitleTv;

    /* renamed from: l, reason: from kotlin metadata */
    public TextView mSleepTv;

    /* renamed from: m, reason: from kotlin metadata */
    public TextView mRestTv;

    /* renamed from: n, reason: from kotlin metadata */
    public HeartRateCardViewModel mViewModel;

    /* renamed from: o, reason: from kotlin metadata */
    public long mStartTime;

    /* renamed from: p, reason: from kotlin metadata */
    public long mEndTime;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public LimitLine mRestLimitLine;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public LimitLine mSleepLimitLine;

    /* renamed from: s, reason: from kotlin metadata */
    public int mLimitLineDrawMode;

    /* renamed from: t, reason: from kotlin metadata */
    public String ssoid = bm.a().getSsoid();

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Observer<List<r49>> mObserverDetailData = new Observer() { // from class: com.oplus.aiunit.vision.t49
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            HeartRateDayHorizontalActivity.Ga(this.i, (List) obj);
        }
    };

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/heartrate/ui/HeartRateDayHorizontalActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "startTimestamp", "", "ssoid", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;JLjava/lang/String;)V", "TAG", "Ljava/lang/String;", "TAG_START_TIME", "TAG_USER_SSOID", "", "pageUnit", "I", "LIMIT_MODE_NONE", "LIMIT_MODE_SLEEP", "LIMIT_MODE_REST", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.heartrate.ui.HeartRateDayHorizontalActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Context context, long startTimestamp, @Nullable String ssoid) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) HeartRateDayHorizontalActivity.class);
            intent.putExtra("time", startTimestamp);
            intent.putExtra("userSsoid", ssoid);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/heartrate/ui/HeartRateDayHorizontalActivity$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends MarkerViewValueFormatter {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(this.a, Arrays.copyOf(new Object[]{Integer.valueOf((int) entry.getY())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry.getData() instanceof TimeStampedData)) {
                return "";
            }
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
            return DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), "HH:mm:ss"), new Date(((TimeStampedData) data).getTimestamp())).toString();
        }
    }

    public static final String Aa(int i, double d) {
        return c3d.h(i * 6);
    }

    public static final void Ba(HeartRateDayHorizontalActivity heartRateDayHorizontalActivity) {
        HeartRateDayChart heartRateDayChart = heartRateDayHorizontalActivity.mChart;
        HeartRateDayChart heartRateDayChart2 = null;
        if (heartRateDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart = null;
        }
        if (heartRateDayChart.getRendererXAxis() instanceof LineCombinedXAxisRenderer) {
            HeartRateDayChart heartRateDayChart3 = heartRateDayHorizontalActivity.mChart;
            if (heartRateDayChart3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart3 = null;
            }
            XAxisRenderer rendererXAxis = heartRateDayChart3.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            LineCombinedXAxisRenderer lineCombinedXAxisRenderer = (LineCombinedXAxisRenderer) rendererXAxis;
            HeartRateDayChart heartRateDayChart4 = heartRateDayHorizontalActivity.mChart;
            if (heartRateDayChart4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart4 = null;
            }
            float fContentLeft = heartRateDayChart4.getViewPortHandler().contentLeft();
            HeartRateDayChart heartRateDayChart5 = heartRateDayHorizontalActivity.mChart;
            if (heartRateDayChart5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart5 = null;
            }
            float[] fArr = {fContentLeft, heartRateDayChart5.getViewPortHandler().contentRight()};
            HeartRateDayChart heartRateDayChart6 = heartRateDayHorizontalActivity.mChart;
            if (heartRateDayChart6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart6 = null;
            }
            float fContentLeft2 = heartRateDayChart6.getViewPortHandler().contentLeft();
            HeartRateDayChart heartRateDayChart7 = heartRateDayHorizontalActivity.mChart;
            if (heartRateDayChart7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
            } else {
                heartRateDayChart2 = heartRateDayChart7;
            }
            float[] fArr2 = {fContentLeft2, heartRateDayChart2.getViewPortHandler().contentRight()};
            lineCombinedXAxisRenderer.setGridLinePos(fArr);
            lineCombinedXAxisRenderer.setAxisLineStartEndPos(fArr2);
        }
    }

    public static final String Ca(int i, double d) {
        return c3d.h((int) d);
    }

    private final void Da() {
        HeartRateCardViewModel heartRateCardViewModel;
        String stringExtra = getIntent().getStringExtra("userSsoid");
        if (stringExtra != null) {
            this.ssoid = stringExtra;
        }
        HeartRateCardViewModel heartRateCardViewModel2 = (HeartRateCardViewModel) ViewModelProviders.of(this).get(HeartRateCardViewModel.class);
        this.mViewModel = heartRateCardViewModel2;
        if (heartRateCardViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            heartRateCardViewModel2 = null;
        }
        heartRateCardViewModel2.S(this.ssoid);
        long longExtra = getIntent().getLongExtra("time", System.currentTimeMillis());
        this.mStartTime = longExtra;
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(longExtra), ZoneId.systemDefault());
        this.mStartTime = localDateTimeOfInstant.toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
        this.mEndTime = localDateTimeOfInstant.toLocalDate().plusDays(1L).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
        HeartRateCardViewModel heartRateCardViewModel3 = this.mViewModel;
        if (heartRateCardViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            heartRateCardViewModel = null;
        } else {
            heartRateCardViewModel = heartRateCardViewModel3;
        }
        heartRateCardViewModel.B(this.mStartTime, this.mEndTime, false).observe(this, this.mObserverDetailData);
    }

    public static final void Ga(final HeartRateDayHorizontalActivity heartRateDayHorizontalActivity, List heartRateDayBeanList) {
        q49 q49VarE;
        Intrinsics.checkNotNullParameter(heartRateDayBeanList, "heartRateDayBeanList");
        TextView textView = null;
        if (bwa.a(heartRateDayBeanList)) {
            q49VarE = null;
        } else {
            r49 r49Var = (r49) heartRateDayBeanList.get(0);
            q49VarE = r49Var.e();
            HeartRateDayChart heartRateDayChart = heartRateDayHorizontalActivity.mChart;
            if (heartRateDayChart == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart = null;
            }
            heartRateDayChart.setTimeXAxisMinimum(heartRateDayHorizontalActivity.mStartTime);
            HeartRateDayChart heartRateDayChart2 = heartRateDayHorizontalActivity.mChart;
            if (heartRateDayChart2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart2 = null;
            }
            heartRateDayChart2.setTimeXAxisMaximum(heartRateDayHorizontalActivity.mEndTime);
            HeartRateDayChart heartRateDayChart3 = heartRateDayHorizontalActivity.mChart;
            if (heartRateDayChart3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart3 = null;
            }
            heartRateDayChart3.setVisibleXRange(1440.0f, 1440.0f);
            HeartRateDayChart heartRateDayChart4 = heartRateDayHorizontalActivity.mChart;
            if (heartRateDayChart4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart4 = null;
            }
            heartRateDayChart4.setEntryData(r49Var.j(), CollectionsKt.emptyList(), true);
            HeartRateDayChart heartRateDayChart5 = heartRateDayHorizontalActivity.mChart;
            if (heartRateDayChart5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart5 = null;
            }
            heartRateDayChart5.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.v49
                @Override // java.lang.Runnable
                public final void run() {
                    HeartRateDayHorizontalActivity.Ha(this.i);
                }
            }, 100L);
            if (r49Var.b() == 0.0f || r49Var.c() == 0.0f || r49Var.b() < r49Var.c()) {
                HeartRateDayChart heartRateDayChart6 = heartRateDayHorizontalActivity.mChart;
                if (heartRateDayChart6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mChart");
                    heartRateDayChart6 = null;
                }
                heartRateDayChart6.setYAxisRightValues(new float[]{40.0f, 80.0f, 120.0f});
            } else {
                HeartRateDayChart heartRateDayChart7 = heartRateDayHorizontalActivity.mChart;
                if (heartRateDayChart7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mChart");
                    heartRateDayChart7 = null;
                }
                heartRateDayChart7.c((int) r49Var.c(), (int) r49Var.b());
            }
            HeartRateDayChart heartRateDayChart8 = heartRateDayHorizontalActivity.mChart;
            if (heartRateDayChart8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart8 = null;
            }
            heartRateDayChart8.setOnlyDrawLine(true, false);
            heartRateDayHorizontalActivity.Fa(r49Var);
        }
        TextView textView2 = heartRateDayHorizontalActivity.mTitleTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleTv");
        } else {
            textView = textView2;
        }
        textView.setText(q49VarE != null ? heartRateDayHorizontalActivity.getString(R$string.health_heart_rate_all_day_with_num, c3d.c(q49VarE.i(), q49VarE.h())) : heartRateDayHorizontalActivity.getString(R$string.health_heart_rate_all_day_with_num, "--"));
    }

    public static final void Ha(HeartRateDayHorizontalActivity heartRateDayHorizontalActivity) {
        HeartRateDayChart heartRateDayChart = heartRateDayHorizontalActivity.mChart;
        View view = null;
        if (heartRateDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart = null;
        }
        heartRateDayChart.setVisibility(0);
        View view2 = heartRateDayHorizontalActivity.mLoadingView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
        } else {
            view = view2;
        }
        view.setVisibility(8);
    }

    @JvmStatic
    public static final void Ia(@NotNull Context context, long j, @Nullable String str) {
        INSTANCE.a(context, j, str);
    }

    public static final void Ja(HeartRateDayHorizontalActivity heartRateDayHorizontalActivity) {
        heartRateDayHorizontalActivity.va();
    }

    private final void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(getString(R$string.health_heart_rate));
        initToolbar(this, cOUIToolbar, true);
        View viewFindViewById = findViewById(com.heytap.health.heartrate.R$id.line_candle_chart);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mChart = (HeartRateDayChart) viewFindViewById;
        View viewFindViewById2 = findViewById(com.heytap.health.heartrate.R$id.loading_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mLoadingView = viewFindViewById2;
        View viewFindViewById3 = findViewById(com.heytap.health.heartrate.R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mTitleTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(com.heytap.health.heartrate.R$id.sleepHeartRateTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.mSleepTv = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(com.heytap.health.heartrate.R$id.restHeartRateTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.mRestTv = (TextView) viewFindViewById5;
        HeartRateDayChart heartRateDayChart = this.mChart;
        TextView textView = null;
        if (heartRateDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart = null;
        }
        heartRateDayChart.setVisibility(4);
        View view = this.mLoadingView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
            view = null;
        }
        view.setVisibility(0);
        TextView textView2 = this.mTitleTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleTv");
            textView2 = null;
        }
        textView2.setText(getString(R$string.health_heart_rate_all_day_with_num, "--"));
        TextView textView3 = this.mSleepTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSleepTv");
            textView3 = null;
        }
        textView3.setOnClickListener(this);
        TextView textView4 = this.mRestTv;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRestTv");
        } else {
            textView = textView4;
        }
        textView.setOnClickListener(this);
        za();
    }

    public static final WindowInsetsCompat wa(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.statusBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        Insets insets3 = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics.checkNotNullExpressionValue(insets3, "getInsets(...)");
        Insets insets4 = insets.getInsets(WindowInsetsCompat.Type.systemGestures());
        Intrinsics.checkNotNullExpressionValue(insets4, "getInsets(...)");
        Insets insets5 = insets.getInsets(WindowInsetsCompat.Type.tappableElement());
        Intrinsics.checkNotNullExpressionValue(insets5, "getInsets(...)");
        int iMax = Math.max(insets3.bottom, Math.max(insets4.bottom, insets5.bottom));
        int paddingTop = v.getPaddingTop();
        v.setPadding(insets3.left, paddingTop, insets3.right, iMax);
        f2b.o("HeartRateDayHorizontalActivity", "applySafeSystemBarInsets contentPadding LTRB=[" + insets3.left + Consistents.CONTACT_DOS + paddingTop + Consistents.CONTACT_DOS + insets3.right + Consistents.CONTACT_DOS + iMax + "] statusBars=" + insets2 + " navBars=" + insets3 + " gestures=" + insets4 + " tappable=" + insets5);
        return insets;
    }

    private final void za() {
        HeartRateDayChart heartRateDayChart = this.mChart;
        HeartRateDayChart heartRateDayChart2 = null;
        if (heartRateDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart = null;
        }
        HeartRateDayChart heartRateDayChart3 = this.mChart;
        if (heartRateDayChart3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart3 = null;
        }
        HeartRateDayChart heartRateDayChart4 = this.mChart;
        if (heartRateDayChart4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart4 = null;
        }
        heartRateDayChart.setOnTouchListener((ChartTouchListener) new LineCandleCombinedChartTouchListener(this, heartRateDayChart3, heartRateDayChart4.getViewPortHandler().getMatrixTouch(), 3.0f));
        String string = getString(R$string.health_heart_rate_charts_line_marker_content_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        HeartRateDayChart heartRateDayChart5 = this.mChart;
        if (heartRateDayChart5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart5 = null;
        }
        CommonMarkerView commonMarkerView = new CommonMarkerView(heartRateDayChart5.getContext(), new b(string));
        HeartRateDayChart heartRateDayChart6 = this.mChart;
        if (heartRateDayChart6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart6 = null;
        }
        heartRateDayChart6.setLineHighLightEnabled(false);
        HeartRateDayChart heartRateDayChart7 = this.mChart;
        if (heartRateDayChart7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart7 = null;
        }
        heartRateDayChart7.setMarker(commonMarkerView);
        HeartRateDayChart heartRateDayChart8 = this.mChart;
        if (heartRateDayChart8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart8 = null;
        }
        heartRateDayChart8.setXAxisTimeUnit(TimeUnit.MINUTE);
        HeartRateDayChart heartRateDayChart9 = this.mChart;
        if (heartRateDayChart9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart9 = null;
        }
        heartRateDayChart9.setHighlightPerTapEnabled(true);
        HeartRateDayChart heartRateDayChart10 = this.mChart;
        if (heartRateDayChart10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart10 = null;
        }
        heartRateDayChart10.setHighlightPerDragEnabled(false);
        HeartRateDayChart heartRateDayChart11 = this.mChart;
        if (heartRateDayChart11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart11 = null;
        }
        heartRateDayChart11.setXAxisLabelCount(5, true);
        HeartRateDayChart heartRateDayChart12 = this.mChart;
        if (heartRateDayChart12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart12 = null;
        }
        heartRateDayChart12.getXAxis().setGranularity(108.0f);
        HeartRateDayChart heartRateDayChart13 = this.mChart;
        if (heartRateDayChart13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart13 = null;
        }
        heartRateDayChart13.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.w49
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return HeartRateDayHorizontalActivity.Aa(i, d);
            }
        });
        HeartRateDayChart heartRateDayChart14 = this.mChart;
        if (heartRateDayChart14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart14 = null;
        }
        heartRateDayChart14.customOffsetsEnabled(true, true, true, false);
        HeartRateDayChart heartRateDayChart15 = this.mChart;
        if (heartRateDayChart15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart15 = null;
        }
        heartRateDayChart15.setOffsets(0.0f, 47.0f, 34.0f, 0.0f);
        HeartRateDayChart heartRateDayChart16 = this.mChart;
        if (heartRateDayChart16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart16 = null;
        }
        heartRateDayChart16.enableSkipBarWidthOffset();
        HeartRateDayChart heartRateDayChart17 = this.mChart;
        if (heartRateDayChart17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart17 = null;
        }
        heartRateDayChart17.setGridLineStartPos(BaseYAxisRenderer.LinePosition.CUSTOM_DP, 0.0f);
        HeartRateDayChart heartRateDayChart18 = this.mChart;
        if (heartRateDayChart18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart18 = null;
        }
        heartRateDayChart18.setGridLineEndPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
        HeartRateDayChart heartRateDayChart19 = this.mChart;
        if (heartRateDayChart19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart19 = null;
        }
        heartRateDayChart19.getAxisRight().setYOffset(10.0f);
        HeartRateDayChart heartRateDayChart20 = this.mChart;
        if (heartRateDayChart20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart20 = null;
        }
        heartRateDayChart20.getAxisRight().setXOffset(3.0f);
        HeartRateDayChart heartRateDayChart21 = this.mChart;
        if (heartRateDayChart21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart21 = null;
        }
        heartRateDayChart21.getXAxis().setDrawAxisLine(true);
        HeartRateDayChart heartRateDayChart22 = this.mChart;
        if (heartRateDayChart22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart22 = null;
        }
        heartRateDayChart22.getXAxis().setAxisLineWidth(0.6f);
        HeartRateDayChart heartRateDayChart23 = this.mChart;
        if (heartRateDayChart23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart23 = null;
        }
        heartRateDayChart23.getXAxis().setDrawGridLines(true);
        HeartRateDayChart heartRateDayChart24 = this.mChart;
        if (heartRateDayChart24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart24 = null;
        }
        heartRateDayChart24.getXAxis().setAxisLineDashedLine(new DashPathEffect(new float[]{oth.a(this, 3.0f), oth.a(this, 3.0f)}, 0.0f));
        HeartRateDayChart heartRateDayChart25 = this.mChart;
        if (heartRateDayChart25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart25 = null;
        }
        heartRateDayChart25.getAxisRight().setAxisLineDashedLine(new DashPathEffect(new float[]{oth.a(this, 3.0f), oth.a(this, 3.0f)}, 0.0f));
        HeartRateDayChart heartRateDayChart26 = this.mChart;
        if (heartRateDayChart26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart26 = null;
        }
        heartRateDayChart26.getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{oth.a(this, 3.0f), oth.a(this, 3.0f)}, 0.0f));
        HeartRateDayChart heartRateDayChart27 = this.mChart;
        if (heartRateDayChart27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart27 = null;
        }
        heartRateDayChart27.getAxisRight().setGridLineWidth(0.6f);
        HeartRateDayChart heartRateDayChart28 = this.mChart;
        if (heartRateDayChart28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart28 = null;
        }
        if (heartRateDayChart28.getRendererRightYAxis() instanceof BaseYAxisRenderer) {
            HeartRateDayChart heartRateDayChart29 = this.mChart;
            if (heartRateDayChart29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart29 = null;
            }
            YAxisRenderer rendererRightYAxis = heartRateDayChart29.getRendererRightYAxis();
            Intrinsics.checkNotNull(rendererRightYAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer");
            ((BaseYAxisRenderer) rendererRightYAxis).setUseDefaultLabelPosition(true);
        }
        HeartRateDayChart heartRateDayChart30 = this.mChart;
        if (heartRateDayChart30 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart30 = null;
        }
        heartRateDayChart30.post(new Runnable() { // from class: com.oplus.aiunit.vision.x49
            @Override // java.lang.Runnable
            public final void run() {
                HeartRateDayHorizontalActivity.Ba(this.i);
            }
        });
        HeartRateDayChart heartRateDayChart31 = this.mChart;
        if (heartRateDayChart31 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart31 = null;
        }
        heartRateDayChart31.getAxisRight().setLabelCount(3, true);
        HeartRateDayChart heartRateDayChart32 = this.mChart;
        if (heartRateDayChart32 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart32 = null;
        }
        heartRateDayChart32.getAxisRight().setDrawZeroLine(true);
        HeartRateDayChart heartRateDayChart33 = this.mChart;
        if (heartRateDayChart33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
        } else {
            heartRateDayChart2 = heartRateDayChart33;
        }
        heartRateDayChart2.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.y49
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return HeartRateDayHorizontalActivity.Ca(i, d);
            }
        });
    }

    public final void Ea() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        String strT = hnh.m("health_common_sp_name").t("display_vertical_screen");
        if (TextUtils.isEmpty(strT)) {
            return;
        }
        DisplayMetrics displayMetrics2 = (DisplayMetrics) nk8.a(strT, DisplayMetrics.class);
        if (displayMetrics2 != null) {
            float f = displayMetrics2.density;
            if (f > 0.0f) {
                float f2 = displayMetrics.density;
                if (f2 > f) {
                    f2b.o("HeartRateDayHorizontalActivity", "restore portrait density " + f + " over landscape " + f2);
                    displayMetrics.density = displayMetrics2.density;
                    displayMetrics.densityDpi = displayMetrics2.densityDpi;
                    displayMetrics.scaledDensity = displayMetrics2.scaledDensity;
                    return;
                }
                f2b.o("HeartRateDayHorizontalActivity", "keep landscape density=" + f2 + " dpi=" + displayMetrics.densityDpi + ", portrait density=" + f + " dpi=" + displayMetrics2.densityDpi);
                return;
            }
        }
        f2b.o("HeartRateDayHorizontalActivity", "spDisplayMetrics is null");
    }

    public final void Fa(r49 heartRateDayBean) {
        TextView textView = null;
        if (heartRateDayBean.g() > 0) {
            LimitLine limitLine = new LimitLine(heartRateDayBean.g(), c3d.h(heartRateDayBean.g()));
            limitLine.setLineWidth(1.0f);
            int i = R$color.health_FFEC3E50;
            limitLine.setLineColor(getColor(i));
            limitLine.setTextColor(getColor(i));
            this.mRestLimitLine = limitLine;
            TextView textView2 = this.mRestTv;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRestTv");
                textView2 = null;
            }
            textView2.setEnabled(true);
            TextView textView3 = this.mRestTv;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRestTv");
                textView3 = null;
            }
            textView3.setClickable(true);
            TextView textView4 = this.mRestTv;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRestTv");
                textView4 = null;
            }
            textView4.setTextColor(getColor(com.heytap.health.base.R$color.lib_base_colorBlack));
        } else {
            TextView textView5 = this.mRestTv;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRestTv");
                textView5 = null;
            }
            textView5.setEnabled(false);
            TextView textView6 = this.mRestTv;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRestTv");
                textView6 = null;
            }
            textView6.setClickable(false);
            TextView textView7 = this.mRestTv;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRestTv");
                textView7 = null;
            }
            textView7.setTextColor(getColor(com.heytap.health.base.R$color.lib_base_color_text_disable));
        }
        if (heartRateDayBean.a() <= 0) {
            TextView textView8 = this.mSleepTv;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSleepTv");
                textView8 = null;
            }
            textView8.setEnabled(false);
            TextView textView9 = this.mSleepTv;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSleepTv");
                textView9 = null;
            }
            textView9.setClickable(false);
            TextView textView10 = this.mSleepTv;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSleepTv");
            } else {
                textView = textView10;
            }
            textView.setTextColor(getColor(com.heytap.health.base.R$color.lib_base_color_text_disable));
            return;
        }
        LimitLine limitLine2 = new LimitLine(heartRateDayBean.a(), c3d.h(heartRateDayBean.a()));
        limitLine2.setLineWidth(1.0f);
        int i2 = R$color.health_FFEC3E50;
        limitLine2.setLineColor(getColor(i2));
        limitLine2.setTextColor(getColor(i2));
        this.mSleepLimitLine = limitLine2;
        TextView textView11 = this.mSleepTv;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSleepTv");
            textView11 = null;
        }
        textView11.setEnabled(true);
        TextView textView12 = this.mSleepTv;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSleepTv");
            textView12 = null;
        }
        textView12.setClickable(true);
        TextView textView13 = this.mSleepTv;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSleepTv");
        } else {
            textView = textView13;
        }
        textView.setTextColor(getColor(com.heytap.health.base.R$color.lib_base_colorBlack));
    }

    public final void Ka(int position, String element, int status) {
        pqc.a().a("moduleid", 4).a("position1", 3).a("position2", Integer.valueOf(position)).a("element", element + status).b();
    }

    public final void La(LimitLine limitLine) {
        if (limitLine != null) {
            HeartRateDayChart heartRateDayChart = this.mChart;
            HeartRateDayChart heartRateDayChart2 = null;
            if (heartRateDayChart == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart = null;
            }
            heartRateDayChart.getAxisRight().removeAllLimitLines();
            HeartRateDayChart heartRateDayChart3 = this.mChart;
            if (heartRateDayChart3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart3 = null;
            }
            heartRateDayChart3.getAxisRight().addLimitLine(limitLine);
            HeartRateDayChart heartRateDayChart4 = this.mChart;
            if (heartRateDayChart4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart4 = null;
            }
            heartRateDayChart4.highlightValues(null);
            HeartRateDayChart heartRateDayChart5 = this.mChart;
            if (heartRateDayChart5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart5 = null;
            }
            heartRateDayChart5.setLineHighLightEnabled(false);
            HeartRateDayChart heartRateDayChart6 = this.mChart;
            if (heartRateDayChart6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart6 = null;
            }
            heartRateDayChart6.setLineTouchable(false);
            int color = ml0.o(this) ? getColor(com.heytap.health.lib_chart.R$color.lib_chart_core_charts_heart_rate_day_bar_disable_night) : getColor(com.heytap.health.lib_chart.R$color.lib_chart_core_charts_heart_rate_day_bar_disable);
            HeartRateDayChart heartRateDayChart7 = this.mChart;
            if (heartRateDayChart7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart7 = null;
            }
            heartRateDayChart7.d(color, getDrawable(R$drawable.lib_core_charts_heart_rate_line_chart_fill_disable));
            HeartRateDayChart heartRateDayChart8 = this.mChart;
            if (heartRateDayChart8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
                heartRateDayChart8 = null;
            }
            heartRateDayChart8.notifyDataSetChanged();
            HeartRateDayChart heartRateDayChart9 = this.mChart;
            if (heartRateDayChart9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChart");
            } else {
                heartRateDayChart2 = heartRateDayChart9;
            }
            heartRateDayChart2.invalidate();
        }
    }

    public final void Ma(TextView uncheckTv) {
        uncheckTv.setBackgroundResource(com.heytap.health.heartrate.R$drawable.health_heart_rate_bg_unselect);
        uncheckTv.setTextColor(getColor(com.heytap.health.base.R$color.lib_base_colorBlack));
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.oplus.aiunit.vision.v31
    public boolean isNavigationBarColorTransparent() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.u31
    public boolean isNeedSetLandscape() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.u31
    public boolean isNeedSetPortrait() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        TextView textView = null;
        Integer numValueOf = v != null ? Integer.valueOf(v.getId()) : null;
        int i = com.heytap.health.heartrate.R$id.sleepHeartRateTv;
        int i2 = 0;
        if (numValueOf != null && numValueOf.intValue() == i) {
            if (this.mLimitLineDrawMode == 1) {
                TextView textView2 = this.mSleepTv;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSleepTv");
                    textView2 = null;
                }
                Ma(textView2);
                ya();
                TextView textView3 = this.mSleepTv;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSleepTv");
                } else {
                    textView = textView3;
                }
                Ka(3, textView.getText().toString(), 0);
            } else {
                TextView textView4 = this.mSleepTv;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSleepTv");
                    textView4 = null;
                }
                TextView textView5 = this.mRestTv;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRestTv");
                    textView5 = null;
                }
                xa(textView4, textView5);
                La(this.mSleepLimitLine);
                TextView textView6 = this.mSleepTv;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSleepTv");
                } else {
                    textView = textView6;
                }
                Ka(3, textView.getText().toString(), 1);
                i2 = 1;
            }
            this.mLimitLineDrawMode = i2;
            return;
        }
        int i3 = com.heytap.health.heartrate.R$id.restHeartRateTv;
        if (numValueOf != null && numValueOf.intValue() == i3) {
            if (this.mLimitLineDrawMode == 3) {
                TextView textView7 = this.mRestTv;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRestTv");
                    textView7 = null;
                }
                Ma(textView7);
                ya();
                TextView textView8 = this.mRestTv;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRestTv");
                } else {
                    textView = textView8;
                }
                Ka(1, textView.getText().toString(), 0);
            } else {
                TextView textView9 = this.mRestTv;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRestTv");
                    textView9 = null;
                }
                TextView textView10 = this.mSleepTv;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSleepTv");
                    textView10 = null;
                }
                xa(textView9, textView10);
                La(this.mRestLimitLine);
                TextView textView11 = this.mRestTv;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRestTv");
                } else {
                    textView = textView11;
                }
                Ka(2, textView.getText().toString(), 1);
                i2 = 3;
            }
            this.mLimitLineDrawMode = i2;
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        getWindow().setNavigationBarColor(0);
        super.onCreate(savedInstanceState);
        Ea();
        setContentView(R$layout.health_heart_rate_activity_horizontal);
        va();
        findViewById(R.id.content).post(new Runnable() { // from class: com.oplus.aiunit.vision.s49
            @Override // java.lang.Runnable
            public final void run() {
                HeartRateDayHorizontalActivity.Ja(this.i);
            }
        });
        initView();
        Da();
    }

    public final void va() {
        View viewFindViewById = findViewById(R.id.content);
        ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.oplus.aiunit.vision.u49
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return HeartRateDayHorizontalActivity.wa(view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(viewFindViewById);
    }

    public final void xa(TextView checkTv, TextView unCheckTv1) {
        checkTv.setBackgroundResource(com.heytap.health.heartrate.R$drawable.health_heart_rate_bg_select);
        checkTv.setTextColor(getColor(R$color.health_base_white));
        if (unCheckTv1.isEnabled()) {
            unCheckTv1.setBackgroundResource(com.heytap.health.heartrate.R$drawable.health_heart_rate_bg_unselect);
            unCheckTv1.setTextColor(getColor(com.heytap.health.base.R$color.lib_base_colorBlack));
        }
    }

    public final void ya() {
        HeartRateDayChart heartRateDayChart = this.mChart;
        HeartRateDayChart heartRateDayChart2 = null;
        if (heartRateDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart = null;
        }
        heartRateDayChart.getAxisRight().removeAllLimitLines();
        HeartRateDayChart heartRateDayChart3 = this.mChart;
        if (heartRateDayChart3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart3 = null;
        }
        heartRateDayChart3.setLineHighLightEnabled(true);
        HeartRateDayChart heartRateDayChart4 = this.mChart;
        if (heartRateDayChart4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart4 = null;
        }
        heartRateDayChart4.setLineTouchable(true);
        HeartRateDayChart heartRateDayChart5 = this.mChart;
        if (heartRateDayChart5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart5 = null;
        }
        heartRateDayChart5.d(getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_bar), getDrawable(R$drawable.lib_core_charts_heart_rate_line_chart_fill));
        HeartRateDayChart heartRateDayChart6 = this.mChart;
        if (heartRateDayChart6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
            heartRateDayChart6 = null;
        }
        heartRateDayChart6.notifyDataSetChanged();
        HeartRateDayChart heartRateDayChart7 = this.mChart;
        if (heartRateDayChart7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChart");
        } else {
            heartRateDayChart2 = heartRateDayChart7;
        }
        heartRateDayChart2.invalidate();
    }
}
