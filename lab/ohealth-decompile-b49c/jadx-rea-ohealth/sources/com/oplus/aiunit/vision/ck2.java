package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.cervical_vertebra.bean.CSStatData;
import com.heytap.health.cervical_vertebra.view.CSTrendBarChart;
import com.heytap.health.core.widget.charts.customChart.CSWeekTrendLineChart;
import com.oplus.aiunit.vision.nj2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0011J9\u0010\u001a\u001a\u00020\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c2\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010\"\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0018\u00105\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00100R\u0018\u00107\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00100R\u0018\u00109\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00100R\u0018\u0010;\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010:R\u0014\u0010=\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010<R\u0014\u0010?\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010<R\u0014\u0010A\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010<R)\u0010F\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u001c0\u001c0\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER#\u0010I\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010C\u001a\u0004\b>\u0010HR#\u0010K\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010C\u001a\u0004\bG\u0010HR#\u0010M\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010C\u001a\u0004\b@\u0010HR!\u0010O\u001a\b\u0012\u0004\u0012\u00020N0\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010C\u001a\u0004\bJ\u0010ER\u0014\u0010P\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010<R!\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010C\u001a\u0004\bB\u0010ER!\u0010T\u001a\b\u0012\u0004\u0012\u00020Q0\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010C\u001a\u0004\bL\u0010E¨\u0006U"}, d2 = {"Lcom/oplus/aiunit/vision/ck2;", "Lcom/oplus/aiunit/vision/ss8;", "Lcom/oplus/aiunit/vision/nj2;", "csPageType", "<init>", "(Lcom/oplus/aiunit/vision/nj2;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "o", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "x", "()V", "P", "", "Lcom/heytap/health/cervical_vertebra/bean/CSData;", "leftList", "rightList", "Lcom/heytap/health/cervical_vertebra/bean/CSStatData;", "leftStatData", "rightStatData", UserInfo.SEX_OTHER, "(Ljava/util/List;Ljava/util/List;Lcom/heytap/health/cervical_vertebra/bean/CSStatData;Lcom/heytap/health/cervical_vertebra/bean/CSStatData;)V", "", "kotlin.jvm.PlatformType", "G", "(Lcom/heytap/health/cervical_vertebra/bean/CSStatData;)Ljava/lang/String;", "rightBottomTitle", "leftBottomTitle", "y", "(Lcom/heytap/health/cervical_vertebra/bean/CSStatData;Lcom/heytap/health/cervical_vertebra/bean/CSStatData;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/nj2;", "Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart;", "q", "Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart;", "mLineChart", "Lcom/heytap/health/cervical_vertebra/view/CSTrendBarChart;", "r", "Lcom/heytap/health/cervical_vertebra/view/CSTrendBarChart;", "mBarChart", "Landroid/widget/TextView;", CmcdData.STREAMING_FORMAT_SS, "Landroid/widget/TextView;", "mTvLast", "t", "mTvPresent", "u", "mTvSummary", "v", "mTvDesc", "w", "mTvTipDesc", "Landroid/view/View;", "mLayoutBottom", "I", "mLeftLineColor", "z", "mRightLineColor", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mBottomTextColor", "B", "Lkotlin/Lazy;", UserInfo.SEX_FEMALE, "()Ljava/util/List;", "mXLabelValue", "C", "()Ljava/lang/String;", "mGoodStr", "D", "mLightStr", ExifInterface.LONGITUDE_EAST, "mHeavyStr", "Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart$RightLineMsg;", "mRightMsgList", "mLineChartEntrySize", "Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart$SingleEntry;", "H", "mLeftSingleEntryList", "mRightSingleEntryList", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCSWeightBearingCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CSWeightBearingCard.kt\ncom/heytap/health/cervical_vertebra/ui/card/CSWeightBearingCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,416:1\n2746#2,3:417\n2746#2,3:420\n*S KotlinDebug\n*F\n+ 1 CSWeightBearingCard.kt\ncom/heytap/health/cervical_vertebra/ui/card/CSWeightBearingCard\n*L\n102#1:417,3\n136#1:420,3\n*E\n"})
/* loaded from: classes8.dex */
public final class ck2 extends ss8 {

    /* renamed from: A, reason: from kotlin metadata */
    public final int mBottomTextColor;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final Lazy mXLabelValue;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final Lazy mGoodStr;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Lazy mLightStr;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final Lazy mHeavyStr;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final Lazy mRightMsgList;

    /* renamed from: G, reason: from kotlin metadata */
    public final int mLineChartEntrySize;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final Lazy mLeftSingleEntryList;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final Lazy mRightSingleEntryList;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final nj2 csPageType;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public CSWeekTrendLineChart mLineChart;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public CSTrendBarChart mBarChart;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public TextView mTvLast;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public TextView mTvPresent;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public TextView mTvSummary;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public TextView mTvDesc;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public TextView mTvTipDesc;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public View mLayoutBottom;

    /* renamed from: y, reason: from kotlin metadata */
    public final int mLeftLineColor;

    /* renamed from: z, reason: from kotlin metadata */
    public final int mRightLineColor;

    public ck2(@NotNull nj2 csPageType) {
        Intrinsics.checkNotNullParameter(csPageType, "csPageType");
        this.csPageType = csPageType;
        this.mLeftLineColor = Color.parseColor("#B3B3B3");
        this.mRightLineColor = Color.parseColor("#1ECDCD");
        this.mBottomTextColor = Color.parseColor("#14000000");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.mXLabelValue = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.oplus.aiunit.vision.vj2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ck2.N();
            }
        });
        this.mGoodStr = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.oplus.aiunit.vision.wj2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ck2.H();
            }
        });
        this.mLightStr = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.oplus.aiunit.vision.xj2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ck2.K();
            }
        });
        this.mHeavyStr = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.oplus.aiunit.vision.yj2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ck2.I();
            }
        });
        this.mRightMsgList = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zj2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ck2.L(this.i);
            }
        });
        this.mLineChartEntrySize = 7;
        this.mLeftSingleEntryList = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ak2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ck2.J(this.i);
            }
        });
        this.mRightSingleEntryList = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bk2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ck2.M(this.i);
            }
        });
    }

    public static final String H() {
        return xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_good);
    }

    public static final String I() {
        return xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_severe);
    }

    public static final List J(ck2 ck2Var) {
        int i = ck2Var.mLineChartEntrySize;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new CSWeekTrendLineChart.SingleEntry(0, CollectionsKt.mutableListOf(7), ck2Var.mLeftLineColor, CollectionsKt.emptyList()));
        }
        return arrayList;
    }

    public static final String K() {
        return xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_light);
    }

    public static final List L(ck2 ck2Var) {
        String strA = ck2Var.A();
        Intrinsics.checkNotNullExpressionValue(strA, "<get-mHeavyStr>(...)");
        CSWeekTrendLineChart.RightLineMsg rightLineMsg = new CSWeekTrendLineChart.RightLineMsg(strA, 0, null, 0, 14, null);
        String strC = ck2Var.C();
        Intrinsics.checkNotNullExpressionValue(strC, "<get-mLightStr>(...)");
        CSWeekTrendLineChart.RightLineMsg rightLineMsg2 = new CSWeekTrendLineChart.RightLineMsg(strC, 0, null, 0, 14, null);
        String strZ = ck2Var.z();
        Intrinsics.checkNotNullExpressionValue(strZ, "<get-mGoodStr>(...)");
        return CollectionsKt.listOf((Object[]) new CSWeekTrendLineChart.RightLineMsg[]{rightLineMsg, rightLineMsg2, new CSWeekTrendLineChart.RightLineMsg(strZ, 0, null, 0, 14, null)});
    }

    public static final List M(ck2 ck2Var) {
        int i = ck2Var.mLineChartEntrySize;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new CSWeekTrendLineChart.SingleEntry(0, CollectionsKt.mutableListOf(7), ck2Var.mRightLineColor, CollectionsKt.emptyList()));
        }
        return arrayList;
    }

    public static final List N() {
        return CollectionsKt.listOf((Object[]) new String[]{xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_good), xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_light), xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_severe)});
    }

    public final String A() {
        return (String) this.mHeavyStr.getValue();
    }

    public final List<CSWeekTrendLineChart.SingleEntry> B() {
        return (List) this.mLeftSingleEntryList.getValue();
    }

    public final String C() {
        return (String) this.mLightStr.getValue();
    }

    public final List<CSWeekTrendLineChart.RightLineMsg> D() {
        return (List) this.mRightMsgList.getValue();
    }

    public final List<CSWeekTrendLineChart.SingleEntry> E() {
        return (List) this.mRightSingleEntryList.getValue();
    }

    public final List<String> F() {
        return (List) this.mXLabelValue.getValue();
    }

    public final String G(CSStatData rightStatData) {
        int state = rightStatData.getState();
        return state != 1 ? state != 2 ? state != 4 ? "" : xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_desc_present_heavy_tip) : xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_desc_present_light_tip) : xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_desc_present_good_tip);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O(@NotNull List<CSData> leftList, @NotNull List<CSData> rightList, @NotNull CSStatData leftStatData, @NotNull CSStatData rightStatData) {
        CSWeekTrendLineChart cSWeekTrendLineChart;
        List<CSData> list;
        Iterator<T> it;
        ck2 ck2Var = this;
        CSStatData leftStatData2 = leftStatData;
        Intrinsics.checkNotNullParameter(leftList, "leftList");
        Intrinsics.checkNotNullParameter(rightList, "rightList");
        Intrinsics.checkNotNullParameter(leftStatData2, "leftStatData");
        Intrinsics.checkNotNullParameter(rightStatData, "rightStatData");
        List<CSData> list2 = leftList;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            list = rightList;
            if (list instanceof Collection) {
                it = list.iterator();
                while (it.hasNext()) {
                }
                if (leftStatData2.isNullData()) {
                }
            }
        } else {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!((CSData) it2.next()).isNullData()) {
                    break;
                }
            }
            list = rightList;
            if ((list instanceof Collection) || !list.isEmpty()) {
                it = list.iterator();
                while (it.hasNext()) {
                    if (!((CSData) it.next()).isNullData()) {
                        break;
                    }
                }
                if (leftStatData2.isNullData() && rightStatData.isNullData()) {
                    ck2Var.P();
                    return;
                }
            } else if (leftStatData2.isNullData()) {
                ck2Var.P();
                return;
            }
        }
        String strK = ej2.k(true, x45.c(leftStatData2.getCreatedTimestamp()), x45.c(leftStatData2.getEndTimestamp()), false, 8, null);
        String strK2 = ej2.k(false, x45.c(rightStatData.getCreatedTimestamp()), x45.c(rightStatData.getEndTimestamp()), false, 8, null);
        int i = 0;
        String strY = ck2Var.y(leftStatData2, rightStatData, ej2.j(false, x45.c(rightStatData.getCreatedTimestamp()), x45.c(rightStatData.getEndTimestamp()), true), ej2.j(true, x45.c(leftStatData2.getCreatedTimestamp()), x45.c(leftStatData2.getEndTimestamp()), true));
        String strG = ck2Var.G(rightStatData);
        TextView textView = ck2Var.mTvTipDesc;
        if (textView != null) {
            textView.setText(strG);
        }
        TextView textView2 = ck2Var.mTvTipDesc;
        if (textView2 != null) {
            Intrinsics.checkNotNull(strG);
            textView2.setVisibility(strG.length() == 0 ? 8 : 0);
        }
        TextView textView3 = ck2Var.mTvDesc;
        if (textView3 != null) {
            textView3.setText(strY);
        }
        TextView textView4 = ck2Var.mTvDesc;
        if (textView4 != null) {
            textView4.setVisibility(strY.length() == 0 ? 8 : 0);
        }
        if (Intrinsics.areEqual(ck2Var.csPageType, nj2.b.a)) {
            List<CSData> list3 = rightList;
            if ((list3 instanceof Collection) && list3.isEmpty()) {
                cSWeekTrendLineChart = ck2Var.mLineChart;
                if (cSWeekTrendLineChart != null) {
                }
            } else {
                Iterator<T> it3 = list3.iterator();
                while (it3.hasNext()) {
                    if (!((CSData) it3.next()).isNullData()) {
                        CSWeekTrendLineChart cSWeekTrendLineChart2 = ck2Var.mLineChart;
                        if (cSWeekTrendLineChart2 != null) {
                            cSWeekTrendLineChart2.setVisibility(0);
                        }
                        CSWeekTrendLineChart.TrendLineData trendLineData = new CSWeekTrendLineChart.TrendLineData(new CSWeekTrendLineChart.SingleChartData(strK, ck2Var.mBottomTextColor, ck2Var.B()), new CSWeekTrendLineChart.SingleChartData(strK2, ck2Var.mBottomTextColor, ck2Var.E()), ck2Var.D());
                        int size = leftList.size();
                        int size2 = rightList.size();
                        int i2 = ck2Var.mLineChartEntrySize;
                        int i3 = 0;
                        while (i3 < i2) {
                            ck2Var.B().get(i3).setBarValue(i);
                            ck2Var.E().get(i3).setBarValue(i);
                            if (i3 < size) {
                                CSData cSData = leftList.get(i3);
                                ck2Var.B().get(i3).setBarValue((cSData.getWearSeconds() < 3600 || cSData.isNullData()) ? i : cSData.isGood() ? 2 : cSData.isHeavy() ? 6 : 4);
                            }
                            if (i3 < size2) {
                                CSData cSData2 = rightList.get(i3);
                                ck2Var.E().get(i3).setBarValue((cSData2.getWearSeconds() < 3600 || cSData2.isNullData()) ? 0 : cSData2.isGood() ? 2 : cSData2.isHeavy() ? 6 : 4);
                            }
                            i3++;
                            i = 0;
                        }
                        CSWeekTrendLineChart cSWeekTrendLineChart3 = ck2Var.mLineChart;
                        if (cSWeekTrendLineChart3 != null) {
                            cSWeekTrendLineChart3.refreshData(trendLineData, false);
                        }
                    }
                }
                cSWeekTrendLineChart = ck2Var.mLineChart;
                if (cSWeekTrendLineChart != null) {
                    cSWeekTrendLineChart.setVisibility(8);
                }
            }
        }
        int state = rightStatData.getState();
        int i4 = state != 1 ? state != 2 ? state != 4 ? com.heytap.health.cervical_vertebra.R$string.health_cs_evaluate_card_no_data : com.heytap.health.cervical_vertebra.R$string.health_cs_weight_overall_severe : com.heytap.health.cervical_vertebra.R$string.health_cs_weight_overall_light : com.heytap.health.cervical_vertebra.R$string.health_cs_weight_overall_good;
        TextView textView5 = ck2Var.mTvSummary;
        if (textView5 != null) {
            textView5.setTextSize(20.0f);
        }
        TextView textView6 = ck2Var.mTvSummary;
        if (textView6 != null) {
            textView6.setText(xt7.f(i4));
        }
        if (leftStatData2.isNullData() && rightStatData.isNullData()) {
            CSTrendBarChart cSTrendBarChart = ck2Var.mBarChart;
            if (cSTrendBarChart != null) {
                cSTrendBarChart.setVisibility(8);
            }
            View view = ck2Var.mLayoutBottom;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        CSTrendBarChart cSTrendBarChart2 = ck2Var.mBarChart;
        int goodSeconds = 0;
        if (cSTrendBarChart2 != null) {
            cSTrendBarChart2.setVisibility(0);
        }
        View view2 = ck2Var.mLayoutBottom;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        TextView textView7 = ck2Var.mTvLast;
        if (textView7 != null) {
            textView7.setText(strK);
        }
        TextView textView8 = ck2Var.mTvPresent;
        if (textView8 != null) {
            textView8.setText(strK2);
        }
        CSTrendBarChart cSTrendBarChart3 = ck2Var.mBarChart;
        if (cSTrendBarChart3 != null) {
            ArrayList arrayList = new ArrayList();
            CSTrendBarChart.TrendBarData trendBarData = new CSTrendBarChart.TrendBarData(arrayList);
            int goodSeconds2 = leftStatData2.getGoodSeconds() + leftStatData2.getMildSeconds() + leftStatData2.getHeavySeconds();
            int goodSeconds3 = rightStatData.getGoodSeconds() + rightStatData.getMildSeconds() + rightStatData.getHeavySeconds();
            int i5 = 0;
            int goodSeconds4 = 0;
            while (i5 < 3) {
                if (i5 == 0) {
                    goodSeconds = leftStatData2.getGoodSeconds();
                    goodSeconds4 = rightStatData.getGoodSeconds();
                } else if (i5 == 1) {
                    goodSeconds = leftStatData2.getMildSeconds();
                    goodSeconds4 = rightStatData.getMildSeconds();
                } else if (i5 == 2) {
                    goodSeconds = leftStatData2.getHeavySeconds();
                    goodSeconds4 = rightStatData.getHeavySeconds();
                }
                ArrayList arrayList2 = new ArrayList();
                String str = ck2Var.F().get(i5);
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                CSTrendBarChart.SingleChartData singleChartData = new CSTrendBarChart.SingleChartData(str, ck2Var.mBottomTextColor, arrayList2);
                float f = goodSeconds;
                int i6 = goodSeconds;
                float f2 = 100;
                arrayList2.add(new CSTrendBarChart.SingleEntry(f, xt7.b(com.heytap.health.cervical_vertebra.R$color.health_cs_color_last), MathKt.roundToInt((f / RangesKt.coerceAtLeast(goodSeconds2, 1)) * f2) + "%"));
                float f3 = (float) goodSeconds4;
                arrayList2.add(new CSTrendBarChart.SingleEntry(f3, xt7.b(com.heytap.health.cervical_vertebra.R$color.health_cs_color_present), MathKt.roundToInt((f3 / ((float) RangesKt.coerceAtLeast(goodSeconds3, 1))) * f2) + "%"));
                arrayList.add(singleChartData);
                i5++;
                ck2Var = this;
                leftStatData2 = leftStatData;
                goodSeconds = i6;
            }
            cSTrendBarChart3.j(trendBarData);
        }
    }

    public final void P() {
        TextView textView = this.mTvSummary;
        if (textView != null) {
            textView.setTextSize(14.0f);
        }
        TextView textView2 = this.mTvSummary;
        if (textView2 != null) {
            textView2.setText(xt7.f(com.heytap.health.health_base.R$string.health_base_no_data));
        }
        TextView textView3 = this.mTvDesc;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        TextView textView4 = this.mTvTipDesc;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        CSTrendBarChart cSTrendBarChart = this.mBarChart;
        if (cSTrendBarChart != null) {
            cSTrendBarChart.setVisibility(8);
        }
        CSWeekTrendLineChart cSWeekTrendLineChart = this.mLineChart;
        if (cSWeekTrendLineChart != null) {
            cSWeekTrendLineChart.setVisibility(8);
        }
        View view = this.mLayoutBottom;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.health.cervical_vertebra.R$layout.health_cs_layout_weight_bearing_card;
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        this.mLineChart = (CSWeekTrendLineChart) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.chart_line);
        this.mBarChart = (CSTrendBarChart) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.chart_bar);
        this.mTvLast = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_last);
        this.mTvPresent = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_present);
        this.mTvSummary = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_summary);
        this.mTvDesc = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_desc);
        this.mTvTipDesc = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_tip_desc);
        this.mLayoutBottom = cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.layout_bottom);
    }

    public final void x() {
        CSWeekTrendLineChart cSWeekTrendLineChart;
        if (Intrinsics.areEqual(this.csPageType, nj2.b.a) && (cSWeekTrendLineChart = this.mLineChart) != null) {
            cSWeekTrendLineChart.animateY();
        }
        CSTrendBarChart cSTrendBarChart = this.mBarChart;
        if (cSTrendBarChart != null) {
            cSTrendBarChart.b();
        }
    }

    public final String y(CSStatData leftStatData, CSStatData rightStatData, String rightBottomTitle, String leftBottomTitle) {
        int goodSeconds = leftStatData.getGoodSeconds() + leftStatData.getMildSeconds() + leftStatData.getHeavySeconds();
        int goodSeconds2 = rightStatData.getGoodSeconds() + rightStatData.getMildSeconds() + rightStatData.getHeavySeconds();
        if (goodSeconds <= 0 || goodSeconds2 <= 0) {
            if (goodSeconds2 > 0) {
                float f = goodSeconds2 * 1.0f;
                float f2 = 100;
                float goodSeconds3 = (rightStatData.getGoodSeconds() / f) * f2;
                float mildSeconds = (rightStatData.getMildSeconds() / f) * f2;
                float heavySeconds = (rightStatData.getHeavySeconds() / f) * f2;
                String str = (goodSeconds3 > 0.0f ? xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_good_percent, Integer.valueOf(MathKt.roundToInt(goodSeconds3))) : "") + (mildSeconds > 0.0f ? xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_light_percent, Integer.valueOf(MathKt.roundToInt(mildSeconds))) : "") + (heavySeconds > 0.0f ? xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_heavy_percent, Integer.valueOf(MathKt.roundToInt(heavySeconds))) : "");
                int state = rightStatData.getState();
                if (state == 1) {
                    return rightBottomTitle + str + xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_desc_present_good);
                }
                if (state == 2) {
                    return rightBottomTitle + str + xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_desc_present_light);
                }
                if (state == 4) {
                    return rightBottomTitle + str + xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_desc_present_heavy);
                }
            }
            return "";
        }
        float f3 = goodSeconds * 1.0f;
        float goodSeconds4 = leftStatData.getGoodSeconds() / f3;
        float mildSeconds2 = leftStatData.getMildSeconds() / f3;
        float heavySeconds2 = leftStatData.getHeavySeconds() / f3;
        float f4 = goodSeconds2 * 1.0f;
        float goodSeconds5 = rightStatData.getGoodSeconds() / f4;
        float mildSeconds3 = rightStatData.getMildSeconds() / f4;
        float heavySeconds3 = rightStatData.getHeavySeconds() / f4;
        if (goodSeconds5 == goodSeconds4 && mildSeconds3 == mildSeconds2 && heavySeconds3 == heavySeconds2) {
            String strG = xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_desc_same, rightBottomTitle, leftBottomTitle);
            Intrinsics.checkNotNullExpressionValue(strG, "findString(...)");
            return strG;
        }
        if (goodSeconds5 > goodSeconds4 && heavySeconds3 <= heavySeconds2) {
            String strG2 = xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_desc_increase, rightBottomTitle, z(), (mildSeconds3 >= mildSeconds2 || heavySeconds3 >= heavySeconds2) ? mildSeconds3 < mildSeconds2 ? C() : A() : xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_desc_plus, C(), A()));
            Intrinsics.checkNotNullExpressionValue(strG2, "findString(...)");
            return strG2;
        }
        if (goodSeconds5 == goodSeconds4 && heavySeconds3 <= heavySeconds2) {
            String strG3 = xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_desc_heavy_decrease, rightBottomTitle, (mildSeconds3 >= mildSeconds2 || heavySeconds3 >= heavySeconds2) ? mildSeconds3 < mildSeconds2 ? C() : A() : xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_desc_plus, C(), A()));
            Intrinsics.checkNotNullExpressionValue(strG3, "findString(...)");
            return strG3;
        }
        if (heavySeconds3 > heavySeconds2) {
            String strG4 = xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_desc_heavy_increase, rightBottomTitle, mildSeconds3 > mildSeconds2 ? xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_desc_plus, C(), A()) : A());
            Intrinsics.checkNotNullExpressionValue(strG4, "findString(...)");
            return strG4;
        }
        if (goodSeconds5 <= goodSeconds4 && mildSeconds3 > mildSeconds2) {
            String strG5 = xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_desc_light_increase, rightBottomTitle, C());
            Intrinsics.checkNotNullExpressionValue(strG5, "findString(...)");
            return strG5;
        }
        return rightBottomTitle + ((goodSeconds5 > 0.0f ? xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_good_percent, Integer.valueOf(MathKt.roundToInt(goodSeconds5 * 100))) : "") + (mildSeconds3 > 0.0f ? xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_light_percent, Integer.valueOf(MathKt.roundToInt(mildSeconds3 * 100))) : "") + (heavySeconds3 > 0.0f ? xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_heavy_percent, Integer.valueOf(MathKt.roundToInt(heavySeconds3 * 100))) : "")) + xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_bearing_desc_present_light);
    }

    public final String z() {
        return (String) this.mGoodStr.getValue();
    }
}
