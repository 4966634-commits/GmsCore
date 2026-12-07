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
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.wrist_temperature.R$id;
import com.heytap.health.wrist_temperature.R$layout;
import com.heytap.health.wrist_temperature.R$plurals;
import com.heytap.health.wrist_temperature.R$string;
import com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryWeekFragment;
import com.heytap.health.wrist_temperature.util.ChartType;
import com.heytap.health.wrist_temperature.view.WristHistoryChartTouchListener;
import com.oplus.aiunit.vision.a1o;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iwp;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.vyp;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.z45;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 i2\u00020\u0001:\u0001jB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u001d\u0010\u0012\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b*\u0010\u001bJ/\u00101\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u000f2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102R\u001e\u00106\u001a\n 3*\u0004\u0018\u00010\u00140\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010B\u001a\u0002078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b?\u00109\u001a\u0004\b@\u0010;\"\u0004\bA\u0010=R\u0016\u0010D\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u00109R\u0016\u0010F\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u00109R\"\u0010N\u001a\u00020G8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010R\u001a\u00020G8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bO\u0010I\u001a\u0004\bP\u0010K\"\u0004\bQ\u0010MR\u0016\u0010T\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010IR\u0016\u0010V\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010IR\u0016\u0010X\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u00109R\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010[R\u0016\u0010`\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u00109R\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010g¨\u0006k"}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryWeekFragment;", "Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryBaseFragment;", "<init>", "()V", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "initData", "B1", "Lcom/heytap/health/wrist_temperature/util/ChartType;", "B0", "()Lcom/heytap/health/wrist_temperature/util/ChartType;", "d3", "", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "dataList", "h3", "(Ljava/util/List;)V", "Ljava/time/LocalDate;", "A0", "()Ljava/time/LocalDate;", "", "startTime", "endTime", "w2", "(JJ)V", "date", "s2", "(Ljava/time/LocalDate;)V", "time", "t3", "(J)Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "", "num", "b4", "(I)V", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "fragment", "a4", "(Lcom/coui/appcompat/panel/COUIPanelFragment;)V", "P3", "Landroid/content/Context;", "context", "", "messageList", "Landroid/view/ViewGroup;", TtmlNode.TAG_LAYOUT, "O3", "(Landroid/content/Context;Ljava/util/List;Landroid/view/ViewGroup;)V", "kotlin.jvm.PlatformType", "Z", "Ljava/time/LocalDate;", "currentDate", "Landroid/widget/TextView;", "d0", "Landroid/widget/TextView;", "u3", "()Landroid/widget/TextView;", "Q3", "(Landroid/widget/TextView;)V", "detailCardTitle", "e0", "v3", "V3", "noDetailTitle", "f0", "noDetailContent", "g0", "downCountTv", "Landroidx/cardview/widget/CardView;", "h0", "Landroidx/cardview/widget/CardView;", "w3", "()Landroidx/cardview/widget/CardView;", "Y3", "(Landroidx/cardview/widget/CardView;)V", "wristDetailCard", "i0", "A3", "Z3", "wristStateCard", "j0", "mExplanationLayout", "k0", "mAboutWristTLayout", "l0", "mLearnMoreTv", "Landroid/widget/ImageView;", "m0", "Landroid/widget/ImageView;", "mCardViewDismiss", "n0", "mDialogDismiss", "o0", "mInstructionsText", "Landroid/widget/LinearLayout;", "p0", "Landroid/widget/LinearLayout;", "mWristStateLayout", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "q0", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "mDialogFragment", "r0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWristTemperatureHistoryWeekFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WristTemperatureHistoryWeekFragment.kt\ncom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryWeekFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,405:1\n1#2:406\n*E\n"})
/* loaded from: classes2.dex */
public final class WristTemperatureHistoryWeekFragment extends WristTemperatureHistoryBaseFragment {

    /* renamed from: Z, reason: from kotlin metadata */
    public LocalDate currentDate = LocalDate.now();

    /* renamed from: d0, reason: from kotlin metadata */
    public TextView detailCardTitle;

    /* renamed from: e0, reason: from kotlin metadata */
    public TextView noDetailTitle;

    /* renamed from: f0, reason: from kotlin metadata */
    public TextView noDetailContent;

    /* renamed from: g0, reason: from kotlin metadata */
    public TextView downCountTv;

    /* renamed from: h0, reason: from kotlin metadata */
    public CardView wristDetailCard;

    /* renamed from: i0, reason: from kotlin metadata */
    public CardView wristStateCard;

    /* renamed from: j0, reason: from kotlin metadata */
    public CardView mExplanationLayout;

    /* renamed from: k0, reason: from kotlin metadata */
    public CardView mAboutWristTLayout;

    /* renamed from: l0, reason: from kotlin metadata */
    public TextView mLearnMoreTv;

    /* renamed from: m0, reason: from kotlin metadata */
    public ImageView mCardViewDismiss;

    /* renamed from: n0, reason: from kotlin metadata */
    public ImageView mDialogDismiss;

    /* renamed from: o0, reason: from kotlin metadata */
    public TextView mInstructionsText;

    /* renamed from: p0, reason: from kotlin metadata */
    public LinearLayout mWristStateLayout;

    /* renamed from: q0, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment mDialogFragment;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/wrist_temperature/ui/WristTemperatureHistoryWeekFragment$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends MarkerViewValueFormatter {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (a1o.a.b()) {
                return iwp.INSTANCE.f(entry.getY(), WristTemperatureHistoryWeekFragment.this.getContext()) + WristTemperatureHistoryWeekFragment.this.getString(R$string.health_wrist_temperature_unit_f);
            }
            return iwp.INSTANCE.f(entry.getY(), WristTemperatureHistoryWeekFragment.this.getContext()) + WristTemperatureHistoryWeekFragment.this.getString(R$string.health_wrist_temperature_unit);
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object data = entry.getData();
            if (data instanceof TimeStampedData) {
                Object data2 = entry.getData();
                Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                String strD = op9.d(((TimeStampedData) data2).getTimestamp(), "yyyMMMdd");
                Intrinsics.checkNotNull(strD);
                return strD;
            }
            if (!(data instanceof TimeStampedCandleData)) {
                return "anything";
            }
            Object data3 = entry.getData();
            Intrinsics.checkNotNull(data3, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedCandleData");
            String strD2 = op9.d(((TimeStampedCandleData) data3).getTimestamp(), "yyyMMMdd");
            Intrinsics.checkNotNull(strD2);
            return strD2;
        }
    }

    public static final String B3(WristTemperatureHistoryWeekFragment wristTemperatureHistoryWeekFragment, int i, double d) {
        long unit = (long) (d * wristTemperatureHistoryWeekFragment.T0().getXAxisTimeUnit().getUnit());
        return op9.b(unit, System.currentTimeMillis()) ? wristTemperatureHistoryWeekFragment.getString(com.heytap.health.base.R$string.lib_base_chart_today) : op9.a(wristTemperatureHistoryWeekFragment.getContext(), unit);
    }

    public static final void C3(WristTemperatureHistoryWeekFragment wristTemperatureHistoryWeekFragment, View view) {
        FragmentActivity activity = wristTemperatureHistoryWeekFragment.getActivity();
        if (activity != null) {
            activity.startActivity(new Intent(wristTemperatureHistoryWeekFragment.getActivity(), (Class<?>) WristTemperatureDescriptionActivity.class));
        }
        if (wristTemperatureHistoryWeekFragment.Z1()) {
            return;
        }
        pqc.a().a("moduleid", 4).a("position1", 1).a("position2", 2).b();
    }

    public static final void E3(WristTemperatureHistoryWeekFragment wristTemperatureHistoryWeekFragment, View view) {
        CardView cardView = wristTemperatureHistoryWeekFragment.mAboutWristTLayout;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAboutWristTLayout");
            cardView = null;
        }
        cardView.setVisibility(8);
        hnh.m("wrist_day_explain").D("wrist_day_explain", false);
        if (wristTemperatureHistoryWeekFragment.Z1()) {
            return;
        }
        pqc.a().a("moduleid", 4).a("position1", 1).a("position2", 1).b();
    }

    public static final void F3(WristTemperatureHistoryWeekFragment wristTemperatureHistoryWeekFragment, View view) {
        CardView cardView = wristTemperatureHistoryWeekFragment.mExplanationLayout;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExplanationLayout");
            cardView = null;
        }
        cardView.setVisibility(8);
        hnh.m("wrist_day_bubble").D("wrist_day_bubble", false);
    }

    public static final void M3(WristTemperatureHistoryWeekFragment wristTemperatureHistoryWeekFragment, View view) {
        wristTemperatureHistoryWeekFragment.a4(new WristTemperatureUndulationFrag());
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    @NotNull
    public LocalDate A0() {
        LocalDate currentDate = this.currentDate;
        Intrinsics.checkNotNullExpressionValue(currentDate, "currentDate");
        return currentDate;
    }

    @NotNull
    public final CardView A3() {
        CardView cardView = this.wristStateCard;
        if (cardView != null) {
            return cardView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("wristStateCard");
        return null;
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    @NotNull
    public ChartType B0() {
        return ChartType.WEEK;
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    public void B1() {
        T0().getXAxis().setLabelCount(7);
        T0().setExtraSpace(0.5f);
        T0().setXAxisTimeUnit(TimeUnit.DAY);
        CommonMarkerView commonMarkerView = new CommonMarkerView(T0().getContext(), new b());
        T0().setMarker(commonMarkerView);
        commonMarkerView.setChartView(T0());
        T0().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.nyp
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return WristTemperatureHistoryWeekFragment.B3(this.a, i, d);
            }
        });
        Y2(new WristHistoryChartTouchListener(this, T0(), T0().getViewPortHandler().getMatrixTouch(), 3.0f, 0, 0, 32, null));
        T0().setOnTouchListener((ChartTouchListener) o1());
    }

    public final void O3(Context context, List<String> messageList, ViewGroup layout) {
        if (messageList.isEmpty()) {
            return;
        }
        layout.removeAllViews();
        int size = messageList.size();
        for (int i = 0; i < size; i++) {
            View viewInflate = LayoutInflater.from(context).inflate(R$layout.health_wrist_state_card_item, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R$id.wrist_state_item_tv)).setText(messageList.get(i));
            layout.addView(viewInflate);
        }
    }

    public final void P3(long startTime, long endTime) {
        A3().setVisibility(0);
        ArrayList arrayList = new ArrayList();
        wv8 wv8Var = wv8.a;
        int iD = wv8Var.d(startTime);
        int iD2 = wv8Var.d(endTime);
        int size = U0().size();
        for (int i = 0; i < size; i++) {
            int date = U0().get(i).getDate();
            if (iD <= date && date <= iD2 && U0().get(i).getDayBaseLineWristTemperature() != 0 && U0().get(i).getSymptoms() != 255 && U0().get(i).getActions() != 255 && (U0().get(i).getSymptoms() != 0 || U0().get(i).getActions() != 0)) {
                arrayList.add(U0().get(i));
            }
        }
        if (arrayList.isEmpty()) {
            A3().setVisibility(8);
            return;
        }
        LinearLayout linearLayout = this.mWristStateLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWristStateLayout");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            List<String> listB = iwp.INSTANCE.b(((WristTemperatureStat) arrayList.get(i2)).getSymptoms(), ((WristTemperatureStat) arrayList.get(i2)).getActions(), getContext());
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            int i3 = R$layout.health_wrist_state_item;
            LinearLayout linearLayout2 = this.mWristStateLayout;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWristStateLayout");
                linearLayout2 = null;
            }
            View viewInflate = layoutInflaterFrom.inflate(i3, (ViewGroup) linearLayout2, false);
            TextView textView = (TextView) viewInflate.findViewById(R$id.tv_date);
            View viewFindViewById = viewInflate.findViewById(R$id.wrist_state_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            textView.setText(op9.d(wv8.a.f(((WristTemperatureStat) arrayList.get(i2)).getDate()), "MMMdd"));
            O3(getContext(), listB, (ViewGroup) viewFindViewById);
            LinearLayout linearLayout3 = this.mWristStateLayout;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWristStateLayout");
                linearLayout3 = null;
            }
            linearLayout3.addView(viewInflate);
        }
    }

    public final void Q3(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.detailCardTitle = textView;
    }

    public final void V3(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.noDetailTitle = textView;
    }

    public final void Y3(@NotNull CardView cardView) {
        Intrinsics.checkNotNullParameter(cardView, "<set-?>");
        this.wristDetailCard = cardView;
    }

    public final void Z3(@NotNull CardView cardView) {
        Intrinsics.checkNotNullParameter(cardView, "<set-?>");
        this.wristStateCard = cardView;
    }

    public final void a4(COUIPanelFragment fragment) {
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

    @SuppressLint({"StringFormatMatches"})
    public final void b4(int num) {
        Resources resources;
        if (num == -1) {
            w3().setVisibility(8);
            return;
        }
        TextView textView = null;
        if (num == 0) {
            v3().setVisibility(8);
            v3().setVisibility(8);
            u3().setText(getString(R$string.health_wrist_temperature_no_details));
            TextView textView2 = this.noDetailContent;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noDetailContent");
            } else {
                textView = textView2;
            }
            textView.setText(getString(R$string.health_wrist_no_data_1));
            return;
        }
        if (num == 1) {
            u3().setText(getString(R$string.health_wrist_temperature_no_details));
            v3().setVisibility(8);
            v3().setVisibility(8);
            TextView textView3 = this.noDetailContent;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noDetailContent");
            } else {
                textView = textView3;
            }
            textView.setText(getString(R$string.health_wrist_no_data_2));
            return;
        }
        if (num != 2) {
            return;
        }
        v3().setVisibility(0);
        TextView textView4 = this.downCountTv;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downCountTv");
            textView4 = null;
        }
        textView4.setVisibility(0);
        u3().setText(getString(R$string.health_wrist_temperature_details));
        TextView textViewV3 = v3();
        Context context = getContext();
        textViewV3.setText((context == null || (resources = context.getResources()) == null) ? null : resources.getQuantityString(R$plurals.health_wrist_base_line_count_down, getCountDown(), Integer.valueOf(getCountDown())));
        TextView textView5 = this.noDetailContent;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noDetailContent");
        } else {
            textView = textView5;
        }
        textView.setText(getString(R$string.health_wrist_no_data_3));
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    public void d3() {
        f2b.o("WTWeekFragment", "mStartTime:" + getMStartTime() + " mEndTime:" + getMEndTime() + " mLastDataTime:" + getMLastDataTime());
        n1().x(V0(), getMStartTime(), getMEndTime());
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    public void h3(@NotNull List<WristTemperatureStat> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        f2b.o("WTWeekFragment", "week updateChart list:" + dataList);
        T0().setTimeXAxisMinimum(getMStartTime());
        T0().setTimeXAxisMaximum(getMEndTime());
        T0().setVisibleXRange(7.0f, 7.0f);
        E2(dataList);
        T0().setEntryData(w0(dataList));
        T0().moveViewToX(g3(I0(getMLastDataTime())));
        w2(I0(getMLastDataTime()), H0(getMLastDataTime()));
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initData() {
        FamilyMoreDataDetailConfigBean familyDetailConfig;
        String ssoid;
        Integer numA;
        super.initData();
        if (!Z1() || (familyDetailConfig = getFamilyDetailConfig()) == null || (ssoid = familyDetailConfig.getSsoid()) == null || (numA = vyp.INSTANCE.a(ssoid)) == null) {
            return;
        }
        z2(numA.intValue());
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        super.initView(view);
        X0().setVisibility(0);
        View viewG0 = g0(R$id.tv_wrist_t_detail_text);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        Q3((TextView) viewG0);
        View viewG02 = g0(R$id.no_data_detail_title);
        Intrinsics.checkNotNullExpressionValue(viewG02, "findViewById(...)");
        V3((TextView) viewG02);
        View viewG03 = g0(R$id.no_data_detail_content);
        Intrinsics.checkNotNullExpressionValue(viewG03, "findViewById(...)");
        this.noDetailContent = (TextView) viewG03;
        View viewG04 = g0(R$id.wrist_detail_card);
        Intrinsics.checkNotNullExpressionValue(viewG04, "findViewById(...)");
        Y3((CardView) viewG04);
        View viewG05 = g0(R$id.wrist_state_cardview);
        Intrinsics.checkNotNullExpressionValue(viewG05, "findViewById(...)");
        Z3((CardView) viewG05);
        View viewG06 = g0(R$id.about_wrist_temperature_layout);
        Intrinsics.checkNotNullExpressionValue(viewG06, "findViewById(...)");
        this.mAboutWristTLayout = (CardView) viewG06;
        View viewG07 = g0(R$id.health_wrist_t_explanation_Layout);
        Intrinsics.checkNotNullExpressionValue(viewG07, "findViewById(...)");
        this.mExplanationLayout = (CardView) viewG07;
        View viewG08 = g0(R$id.tv_wrist_t_learn_more);
        Intrinsics.checkNotNullExpressionValue(viewG08, "findViewById(...)");
        this.mLearnMoreTv = (TextView) viewG08;
        View viewG09 = g0(R$id.about_wrist_temperature_dismiss);
        Intrinsics.checkNotNullExpressionValue(viewG09, "findViewById(...)");
        this.mCardViewDismiss = (ImageView) viewG09;
        View viewG010 = g0(R$id.dialog_dismiss);
        Intrinsics.checkNotNullExpressionValue(viewG010, "findViewById(...)");
        this.mDialogDismiss = (ImageView) viewG010;
        View viewG011 = g0(R$id.health_wrist_t_view_instructions);
        Intrinsics.checkNotNullExpressionValue(viewG011, "findViewById(...)");
        this.mInstructionsText = (TextView) viewG011;
        View viewG012 = g0(R$id.wrist_state_viewgroup);
        Intrinsics.checkNotNullExpressionValue(viewG012, "findViewById(...)");
        this.mWristStateLayout = (LinearLayout) viewG012;
        View viewG013 = g0(R$id.wrist_downcount_content);
        Intrinsics.checkNotNullExpressionValue(viewG013, "findViewById(...)");
        this.downCountTv = (TextView) viewG013;
        TextView textView = null;
        if (hnh.m("wrist_day_explain").h("wrist_day_explain", true)) {
            CardView cardView = this.mAboutWristTLayout;
            if (cardView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAboutWristTLayout");
                cardView = null;
            }
            cardView.setVisibility(0);
        }
        TextView textView2 = this.mLearnMoreTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLearnMoreTv");
            textView2 = null;
        }
        textView2.setTextColor(zb2.a(getContext(), R$attr.couiColorPrimary));
        TextView textView3 = this.mLearnMoreTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLearnMoreTv");
            textView3 = null;
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jyp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WristTemperatureHistoryWeekFragment.C3(this.i, view2);
            }
        });
        ImageView imageView = this.mCardViewDismiss;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCardViewDismiss");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kyp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WristTemperatureHistoryWeekFragment.E3(this.i, view2);
            }
        });
        ImageView imageView2 = this.mDialogDismiss;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDialogDismiss");
            imageView2 = null;
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lyp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WristTemperatureHistoryWeekFragment.F3(this.i, view2);
            }
        });
        TextView textView4 = this.mInstructionsText;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstructionsText");
        } else {
            textView = textView4;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.myp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WristTemperatureHistoryWeekFragment.M3(this.i, view2);
            }
        });
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    public void s2(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        long jI0 = I0(h2(z45.v(date)));
        long jH0 = H0(h2(z45.v(date)));
        T0().moveViewToX(g3(jI0));
        w2(jI0, jH0);
        t2(jI0, jH0);
    }

    public final WristTemperatureStat t3(long time) {
        int iD = wv8.a.d(time);
        int size = U0().size();
        for (int i = 0; i < size; i++) {
            if (iD == U0().get(i).getDate()) {
                return U0().get(i);
            }
        }
        return null;
    }

    @NotNull
    public final TextView u3() {
        TextView textView = this.detailCardTitle;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("detailCardTitle");
        return null;
    }

    @NotNull
    public final TextView v3() {
        TextView textView = this.noDetailTitle;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("noDetailTitle");
        return null;
    }

    @Override // com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment
    public void w2(long startTime, long endTime) {
        String strD;
        String strD2;
        f2b.o("WTWeekFragment", "week refreshDate startTime:" + startTime + ",endTime:" + endTime);
        Calendar calendar = Calendar.getInstance();
        int i = 1;
        int i2 = calendar.get(1);
        calendar.setTimeInMillis(startTime);
        int i3 = calendar.get(1);
        calendar.setTimeInMillis(endTime);
        int i4 = calendar.get(1);
        if (i2 == i3 && i2 == i4) {
            strD = op9.d(startTime, "MMMdd");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            strD2 = op9.d(endTime, "MMMdd");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
        } else {
            strD = op9.d(startTime, "yyyyMMMdd");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            strD2 = op9.d(endTime, "yyyyMMMdd");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
        }
        this.currentDate = m2(startTime).toLocalDate();
        W0().setText(getResources().getString(R$string.health_wrist_temperature_format_date, strD, strD2));
        if (startTime <= getMStartTime()) {
            i1().setVisibility(8);
        } else {
            i1().setVisibility(0);
        }
        if (endTime >= getMEndTime()) {
            f1().setVisibility(8);
        } else {
            f1().setVisibility(0);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (startTime <= jCurrentTimeMillis && jCurrentTimeMillis <= endTime) {
            w3().setVisibility(0);
            WristTemperatureStat wristTemperatureStatT3 = t3(System.currentTimeMillis());
            i = (wristTemperatureStatT3 == null || wristTemperatureStatT3.getDayBaseLineWristTemperature() == 0) ? 0 : -1;
            int wristStat = getWristStat();
            if (wristStat == 1) {
                f2b.o("WTWeekFragment", "wristStat is 1");
                i = 0;
            } else if (wristStat != 2) {
                if (wristStat == 3 && getIfShowBubble()) {
                    CardView cardView = this.mExplanationLayout;
                    if (cardView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mExplanationLayout");
                        cardView = null;
                    }
                    cardView.setVisibility(0);
                }
                i = i;
            }
            i = getIfShowCountDown() ? 2 : i;
        }
        b4(i);
        P3(startTime, endTime);
    }

    @NotNull
    public final CardView w3() {
        CardView cardView = this.wristDetailCard;
        if (cardView != null) {
            return cardView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("wristDetailCard");
        return null;
    }
}
