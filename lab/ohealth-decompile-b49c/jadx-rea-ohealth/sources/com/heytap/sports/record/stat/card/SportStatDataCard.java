package com.heytap.sports.record.stat.card;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.DashPathEffect;
import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import androidx.cardview.widget.CardView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.sports.R$color;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.stat.card.SportStatDataCard;
import com.oplus.aiunit.vision.SportStatCardBean;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.ec2;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.mpk;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.w0h;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u00002\u00020\u0001:\u0001}B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010#\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020'2\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b*\u0010)J\u0017\u0010+\u001a\u00020'2\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b+\u0010)J\u000f\u0010,\u001a\u00020\u0006H&¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H&¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\b\u0012\u0004\u0012\u00020403H&¢\u0006\u0004\b5\u00106J\u001f\u00109\u001a\u00020'2\u0006\u00108\u001a\u0002072\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b9\u0010:J\u001b\u0010=\u001a\b\u0012\u0004\u0012\u000204032\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\u00020?2\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b@\u0010AJ\u0015\u0010B\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020;¢\u0006\u0004\bB\u0010CJ\u0015\u0010D\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020;¢\u0006\u0004\bD\u0010CJ\u0017\u0010E\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\bE\u0010\tJ\u0017\u0010F\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\bF\u0010\tJ\r\u0010G\u001a\u00020\u0013¢\u0006\u0004\bG\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010\u0005R\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR$\u0010V\u001a\u0004\u0018\u00010M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010O\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0018\u0010X\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010OR$\u0010`\u001a\u0004\u0018\u00010Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010\\R\"\u0010i\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\\\u001a\u0004\bf\u0010-\"\u0004\bg\u0010hR\"\u0010l\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010\\\u001a\u0004\bj\u0010-\"\u0004\bk\u0010hR\"\u0010t\u001a\u00020m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR2\u0010|\u001a\u001d\u0012\u0013\u0012\u00110?¢\u0006\f\bv\u0012\b\bw\u0012\u0004\b\b(x\u0012\u0004\u0012\u00020'0u8\u0006¢\u0006\f\n\u0004\b1\u0010y\u001a\u0004\bz\u0010{¨\u0006~"}, d2 = {"Lcom/heytap/sports/record/stat/card/SportStatDataCard;", "Lcom/heytap/health/base/view/recyclercard/a;", "Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;", "style", "<init>", "(Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;)V", "", "timestamp", "D", "(J)J", ExifInterface.LONGITUDE_EAST, "C", "B", "Ljava/time/LocalDateTime;", "localDateTime", "a0", "(Ljava/time/LocalDateTime;)J", "b0", "(J)Ljava/time/LocalDateTime;", "", "c0", "()V", "e0", "", "startX", "endX", "v", "(FF)V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "k", "(Landroid/content/Context;Landroid/view/View;)V", "U", "(Landroid/content/Context;)V", "", "Q", "(Landroid/content/Context;)Ljava/lang/String;", "S", "N", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()J", "", ExifInterface.GPS_DIRECTION_TRUE, "()[F", "y", "(Landroid/content/Context;)I", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "z", "()Ljava/util/List;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "K", "(Lcom/github/mikephil/charting/data/Entry;Landroid/content/Context;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/lpk;", "bean", "w", "(Lcom/oplus/aiunit/vision/lpk;)Ljava/util/List;", "", "P", "(Lcom/oplus/aiunit/vision/lpk;)D", "L", "(Lcom/oplus/aiunit/vision/lpk;)I", "M", UserInfo.SEX_FEMALE, "G", "u", "o", "Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;", UserInfo.SEX_OTHER, "()Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;", "setStyle", "Landroid/widget/TextView;", TtmlNode.TAG_P, "Landroid/widget/TextView;", "tvTitle", "q", "R", "()Landroid/widget/TextView;", "setTvMsg", "(Landroid/widget/TextView;)V", "tvMsg", "r", "tvValue", "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "J", "()Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "setMChart", "(Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;)V", "mChart", "Lcom/heytap/health/core/widget/charts/data/TimeUnit;", "t", "Lcom/heytap/health/core/widget/charts/data/TimeUnit;", "xAxisTimeUnit", "tempTime", "getStartTime", "setStartTime", "(J)V", "startTime", "getEndTime", "setEndTime", "endTime", "", "x", "Z", "I", "()Z", "d0", "(Z)V", "ifShowMsg", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/jvm/functions/Function1;", "H", "()Lkotlin/jvm/functions/Function1;", "decimalFormat", "Style", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportStatDataCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportStatDataCard.kt\ncom/heytap/sports/record/stat/card/SportStatDataCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,489:1\n774#2:490\n865#2,2:491\n*S KotlinDebug\n*F\n+ 1 SportStatDataCard.kt\ncom/heytap/sports/record/stat/card/SportStatDataCard\n*L\n399#1:490\n399#1:491,2\n*E\n"})
/* loaded from: classes7.dex */
public abstract class SportStatDataCard extends com.heytap.health.base.view.recyclercard.a {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public Style style;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public TextView tvTitle;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public TextView tvMsg;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public TextView tvValue;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public HealthTimeXBarChart mChart;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public TimeUnit xAxisTimeUnit;

    /* renamed from: u, reason: from kotlin metadata */
    public long tempTime;

    /* renamed from: v, reason: from kotlin metadata */
    public long startTime;

    /* renamed from: w, reason: from kotlin metadata */
    public long endTime;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean ifShowMsg;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Function1<Double, String> decimalFormat;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;", "", "<init>", "(Ljava/lang/String;I)V", "WEEK", "MONTH", "YEAR", "TOTAL", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Style {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Style[] $VALUES;
        public static final Style WEEK = new Style("WEEK", 0);
        public static final Style MONTH = new Style("MONTH", 1);
        public static final Style YEAR = new Style("YEAR", 2);
        public static final Style TOTAL = new Style("TOTAL", 3);

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{WEEK, MONTH, YEAR, TOTAL};
        }

        static {
            Style[] styleArr$values = $values();
            $VALUES = styleArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(styleArr$values);
        }

        private Style(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Style.values().length];
            try {
                iArr[Style.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Style.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Style.YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Style.TOTAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/sports/record/stat/card/SportStatDataCard$b", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements OnChartValueSelectedListener {
        public b() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            TextView tvMsg;
            if (SportStatDataCard.this.getIfShowMsg() && (tvMsg = SportStatDataCard.this.getTvMsg()) != null) {
                tvMsg.setVisibility(0);
            }
            TextView textView = SportStatDataCard.this.tvValue;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(h, "h");
            TextView textView = SportStatDataCard.this.tvValue;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView tvMsg = SportStatDataCard.this.getTvMsg();
            if (tvMsg != null) {
                tvMsg.setVisibility(8);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/sports/record/stat/card/SportStatDataCard$c", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends MarkerViewValueFormatter {
        public final /* synthetic */ Context b;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Style.values().length];
                try {
                    iArr[Style.TOTAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Style.YEAR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public c(Context context) {
            this.b = context;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return SportStatDataCard.this.K(entry, this.b);
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            String strD;
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry.getData() instanceof TimeStampedData)) {
                return "anything";
            }
            int i = a.$EnumSwitchMapping$0[SportStatDataCard.this.getStyle().ordinal()];
            if (i == 1) {
                Object data = entry.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                strD = op9.d(((TimeStampedData) data).getTimestamp(), "yyy");
            } else if (i != 2) {
                Object data2 = entry.getData();
                Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                strD = op9.d(((TimeStampedData) data2).getTimestamp(), "yyyMMMdd");
            } else {
                Object data3 = entry.getData();
                Intrinsics.checkNotNull(data3, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                strD = op9.d(((TimeStampedData) data3).getTimestamp(), "yyyMMM");
            }
            Intrinsics.checkNotNull(strD);
            return strD;
        }
    }

    public SportStatDataCard(@NotNull Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.style = style;
        this.xAxisTimeUnit = TimeUnit.DAY;
        this.ifShowMsg = true;
        this.decimalFormat = new Function1() { // from class: com.oplus.aiunit.vision.npk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportStatDataCard.x(((Double) obj).doubleValue());
            }
        };
    }

    private final long B(long timestamp) {
        LocalDateTime localDateTimeWith = b0(timestamp).with(TemporalAdjusters.firstDayOfNextMonth());
        Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
        return a0(localDateTimeWith) - 1000;
    }

    private final long C(long timestamp) {
        LocalDateTime localDateTimeWith = b0(timestamp).with(TemporalAdjusters.firstDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
        return a0(localDateTimeWith);
    }

    private final long D(long timestamp) {
        return b0(timestamp).plusDays(7 - r2.getDayOfWeek().getValue()).plusDays(1L).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1;
    }

    private final long E(long timestamp) {
        return b0(timestamp).plusDays(-(r0.getDayOfWeek().getValue() - 1)).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public static final String V(HealthTimeXBarChart healthTimeXBarChart, Context context, int i, double d) {
        return op9.a(context, (long) (d * healthTimeXBarChart.getXAxisTimeUnit().getUnit()));
    }

    public static final String W(HealthTimeXBarChart healthTimeXBarChart, int i, double d) {
        return DateFormat.format("d", new Date((long) (d * healthTimeXBarChart.getXAxisTimeUnit().getUnit()))).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String X(int i, double d) {
        return c3d.h((int) (d + 1));
    }

    public static final String Y(List list, int i, double d) {
        return i >= list.size() ? "" : DateFormat.format("yyy", new Date(((TimeStampedData) list.get(i)).getTimestamp())).toString();
    }

    public static final String Z(int i, double d) {
        int i2 = (int) d;
        if (i2 < 10000) {
            return c3d.h(i2);
        }
        return c3d.h(i2 / 1000) + w0h.d().getString(R$string.sports_kilo_unit);
    }

    private final long a0(LocalDateTime localDateTime) {
        return localDateTime.toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    private final LocalDateTime b0(long timestamp) {
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
        Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant, "ofInstant(...)");
        return localDateTimeOfInstant;
    }

    private final void c0() {
        HealthTimeXBarChart healthTimeXBarChart = this.mChart;
        if (healthTimeXBarChart != null) {
            Intrinsics.checkNotNull(healthTimeXBarChart);
            healthTimeXBarChart.reset();
        }
    }

    public static final String x(double d) {
        return d3d.a(2, d);
    }

    public abstract long A();

    public long F(long timestamp) {
        LocalDateTime localDateTimeWith = b0(timestamp).with(TemporalAdjusters.firstDayOfNextYear());
        Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
        return a0(localDateTimeWith) - 1000;
    }

    public long G(long timestamp) {
        LocalDateTime localDateTimeWith = b0(timestamp).with(TemporalAdjusters.firstDayOfYear());
        Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
        return a0(localDateTimeWith);
    }

    @NotNull
    public final Function1<Double, String> H() {
        return this.decimalFormat;
    }

    /* renamed from: I, reason: from getter */
    public final boolean getIfShowMsg() {
        return this.ifShowMsg;
    }

    @Nullable
    /* renamed from: J, reason: from getter */
    public final HealthTimeXBarChart getMChart() {
        return this.mChart;
    }

    @NotNull
    public abstract String K(@NotNull Entry entry, @NotNull Context context);

    public final int L(@NotNull SportStatCardBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        List<Pair<Long, Double>> listB = bean.b();
        int size = listB.size();
        double dDoubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
        for (int i = 0; i < size; i++) {
            if (listB.get(i).getSecond().doubleValue() > dDoubleValue) {
                dDoubleValue = listB.get(i).getSecond().doubleValue();
            }
        }
        return MathKt.roundToInt(dDoubleValue);
    }

    public final int M(@NotNull SportStatCardBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        List<Pair<Long, Double>> listB = bean.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (((Number) ((Pair) obj).getSecond()).doubleValue() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return 0;
        }
        double dDoubleValue = ((Number) ((Pair) arrayList.get(0)).getSecond()).doubleValue();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((Number) ((Pair) arrayList.get(i)).getSecond()).doubleValue() < dDoubleValue && ((Number) ((Pair) arrayList.get(i)).getSecond()).doubleValue() >= AudioStats.AUDIO_AMPLITUDE_NONE) {
                dDoubleValue = ((Number) ((Pair) arrayList.get(i)).getSecond()).doubleValue();
            }
        }
        return MathKt.roundToInt(dDoubleValue);
    }

    @NotNull
    public abstract String N(@NotNull Context context);

    @NotNull
    /* renamed from: O, reason: from getter */
    public final Style getStyle() {
        return this.style;
    }

    public final double P(@NotNull SportStatCardBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        List<Pair<Long, Double>> listB = bean.b();
        if (listB.isEmpty()) {
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        int size = listB.size();
        double dDoubleValue = 0.0d;
        for (int i = 0; i < size; i++) {
            if (listB.get(i).getSecond().doubleValue() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                dDoubleValue += listB.get(i).getSecond().doubleValue();
            }
        }
        return dDoubleValue;
    }

    @NotNull
    public abstract String Q(@NotNull Context context);

    @Nullable
    /* renamed from: R, reason: from getter */
    public final TextView getTvMsg() {
        return this.tvMsg;
    }

    @NotNull
    public abstract String S(@NotNull Context context);

    @NotNull
    public abstract float[] T();

    public final void U(@NotNull final Context context) {
        double dTimeStampToUnitDouble;
        double dTimeStampToUnitDouble2;
        boolean z = true;
        Intrinsics.checkNotNullParameter(context, "context");
        this.tempTime = A();
        final HealthTimeXBarChart healthTimeXBarChart = this.mChart;
        if (healthTimeXBarChart != null) {
            healthTimeXBarChart.setGridLineEndPos(BaseYAxisRenderer.LinePosition.CUSTOM_DP, 26.0f);
            healthTimeXBarChart.getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{oth.a(context, 3.0f), oth.a(context, 3.0f)}, 0.0f));
            healthTimeXBarChart.setOnTouchListener((ChartTouchListener) new mpk(healthTimeXBarChart, healthTimeXBarChart.mVHandler.getMatrixTouch(), 3.0f));
            healthTimeXBarChart.setGridLinePos(new float[]{UIUtil.dip(context, 0.0f), oth.e(context) - UIUtil.dip(context, 92.0f)});
            if (ml0.o(context)) {
                YAxis axisRight = healthTimeXBarChart.getAxisRight();
                Resources resources = context.getResources();
                int i = R$color.sports_grid_line_night;
                axisRight.setGridColor(resources.getColor(i, null));
                healthTimeXBarChart.getAxisLeft().setGridColor(context.getResources().getColor(i, null));
            } else {
                YAxis axisRight2 = healthTimeXBarChart.getAxisRight();
                Resources resources2 = context.getResources();
                int i2 = R$color.sports_grid_line;
                axisRight2.setGridColor(resources2.getColor(i2, null));
                healthTimeXBarChart.getAxisLeft().setGridColor(context.getResources().getColor(i2, null));
            }
            healthTimeXBarChart.setDefaultBatHeightScale(0.0f);
            healthTimeXBarChart.setVibrate(false);
            healthTimeXBarChart.setShowYAxisStartLine(true);
            healthTimeXBarChart.setYAxisLabelCount(2);
            healthTimeXBarChart.setYAxisValues(new float[]{0.0f, 5.0f, 10.0f});
            healthTimeXBarChart.customOffsetsEnabled(true, false, true, false);
            healthTimeXBarChart.setOffsets(10.0f, 0.0f, 47.0f, 0.0f);
            Style style = this.style;
            int[] iArr = a.$EnumSwitchMapping$0;
            int i3 = iArr[style.ordinal()];
            if (i3 == 1) {
                healthTimeXBarChart.setBarWidth(0.5f);
                healthTimeXBarChart.setVisibleXRange(6.0f, 6.0f);
                healthTimeXBarChart.setXAxisLabelCount(7);
                healthTimeXBarChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.opk
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i4, double d) {
                        return SportStatDataCard.V(healthTimeXBarChart, context, i4, d);
                    }
                });
            } else if (i3 == 2) {
                healthTimeXBarChart.setBarWidth(0.5f);
                healthTimeXBarChart.setVisibleXRange(30.0f, 30.0f);
                healthTimeXBarChart.setXAxisLabelCount(7);
                healthTimeXBarChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.ppk
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i4, double d) {
                        return SportStatDataCard.W(healthTimeXBarChart, i4, d);
                    }
                });
            } else if (i3 != 3) {
                this.xAxisTimeUnit = TimeUnit.ORIGINAL;
                healthTimeXBarChart.setBarWidth(0.2f);
                healthTimeXBarChart.setExtraXAxisSpace((1 - healthTimeXBarChart.getBarWidth()) / 2);
                int size = z().size();
                if (size == 1) {
                    healthTimeXBarChart.ifOnlyOnePillar(Boolean.TRUE);
                    healthTimeXBarChart.getXAxis().setCenterAxisLabels(true);
                }
                healthTimeXBarChart.getXAxis().setLabelCount(size, true);
                final List<TimeStampedData> listZ = z();
                healthTimeXBarChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.rpk
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i4, double d) {
                        return SportStatDataCard.Y(listZ, i4, d);
                    }
                });
            } else {
                this.xAxisTimeUnit = TimeUnit.ORIGINAL;
                healthTimeXBarChart.setBarWidth(0.33333334f);
                healthTimeXBarChart.setVisibleXRange(11.0f, 11.0f);
                healthTimeXBarChart.getXAxis().setLabelCount(12, false);
                healthTimeXBarChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.qpk
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i4, double d) {
                        return SportStatDataCard.X(i4, d);
                    }
                });
            }
            healthTimeXBarChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.spk
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i4, double d) {
                    return SportStatDataCard.Z(i4, d);
                }
            });
            healthTimeXBarChart.setXAxisTimeUnit(this.xAxisTimeUnit);
            int i4 = iArr[this.style.ordinal()];
            if (i4 == 1) {
                this.startTime = E(this.tempTime);
                this.endTime = D(this.tempTime);
                dTimeStampToUnitDouble = this.xAxisTimeUnit.timeStampToUnitDouble(this.startTime);
                dTimeStampToUnitDouble2 = this.xAxisTimeUnit.timeStampToUnitDouble(this.endTime);
            } else if (i4 != 2) {
                dTimeStampToUnitDouble = AudioStats.AUDIO_AMPLITUDE_NONE;
                if (i4 != 3) {
                    dTimeStampToUnitDouble2 = z().size() - 1;
                } else {
                    this.startTime = G(this.tempTime);
                    this.endTime = F(this.tempTime);
                    dTimeStampToUnitDouble2 = 11.0d;
                }
            } else {
                this.startTime = C(this.tempTime);
                this.endTime = B(this.tempTime);
                dTimeStampToUnitDouble = this.xAxisTimeUnit.timeStampToUnitDouble(this.startTime);
                dTimeStampToUnitDouble2 = this.xAxisTimeUnit.timeStampToUnitDouble(this.endTime);
            }
            CommonMarkerView commonMarkerView = new CommonMarkerView(healthTimeXBarChart.getContext(), new c(context));
            healthTimeXBarChart.setMarker(commonMarkerView);
            commonMarkerView.setChartView(this.mChart);
            healthTimeXBarChart.setOnChartValueSelectedListener(new b());
            healthTimeXBarChart.setBarStyle(BaseBarChartRenderer.BarStyle.RECT);
            healthTimeXBarChart.setTimeXAxisMinimum(dTimeStampToUnitDouble);
            healthTimeXBarChart.setTimeXAxisMaximum(dTimeStampToUnitDouble2);
            healthTimeXBarChart.setYAxisValues(T());
            healthTimeXBarChart.setBarData(z());
            healthTimeXBarChart.setBarColor(y(context));
            healthTimeXBarChart.setRadius(5.0f);
            if (this.ifShowMsg) {
                if ((r15 = iArr[this.style.ordinal()]) != 1) {
                    z = false;
                    this.ifShowMsg = z;
                } else {
                    z = false;
                    this.ifShowMsg = z;
                }
            }
            e0();
        }
    }

    public final void d0(boolean z) {
        this.ifShowMsg = z;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.sports_statdata_card;
    }

    public final void e0() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (this.ifShowMsg) {
            TextView textView = this.tvMsg;
            if (textView != null) {
                textView.setVisibility(0);
            }
            HealthTimeXBarChart healthTimeXBarChart = this.mChart;
            if (healthTimeXBarChart != null) {
                healthTimeXBarChart.setExtraTopOffset(100.0f);
            }
            HealthTimeXBarChart healthTimeXBarChart2 = this.mChart;
            if (healthTimeXBarChart2 != null && (layoutParams2 = healthTimeXBarChart2.getLayoutParams()) != null) {
                layoutParams2.height = ec2.a(240);
            }
        } else {
            TextView textView2 = this.tvMsg;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            HealthTimeXBarChart healthTimeXBarChart3 = this.mChart;
            if (healthTimeXBarChart3 != null) {
                healthTimeXBarChart3.setExtraTopOffset(60.0f);
            }
            HealthTimeXBarChart healthTimeXBarChart4 = this.mChart;
            if (healthTimeXBarChart4 != null && (layoutParams = healthTimeXBarChart4.getLayoutParams()) != null) {
                layoutParams.height = ec2.a(200);
            }
        }
        HealthTimeXBarChart healthTimeXBarChart5 = this.mChart;
        if (healthTimeXBarChart5 != null) {
            healthTimeXBarChart5.requestLayout();
        }
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        CardView cardView2;
        if (context == null) {
            if (cardView != null) {
                cardView.setVisibility(8);
                return;
            }
            return;
        }
        if (cardView != null && (cardView2 = (CardView) cardView.findViewById(R$id.health_daily_activity_exercise_duration_card)) != null && ml0.o(cardView2.getContext())) {
            cardView2.setCardBackgroundColor(-12763843);
        }
        this.tvTitle = cardView != null ? (TextView) cardView.findViewById(R$id.sport_stat_title) : null;
        this.tvMsg = cardView != null ? (TextView) cardView.findViewById(R$id.sport_stat_msg) : null;
        this.tvValue = cardView != null ? (TextView) cardView.findViewById(R$id.sports_statdata_card_value) : null;
        this.mChart = cardView != null ? (HealthTimeXBarChart) cardView.findViewById(R$id.sport_stat_chart) : null;
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(Q(context));
        }
        TextView textView2 = this.tvValue;
        if (textView2 != null) {
            textView2.setText(S(context));
        }
        TextView textView3 = this.tvMsg;
        if (textView3 != null) {
            textView3.setText(N(context));
        }
        U(context);
        u();
    }

    public final void u() {
        if (this.mChart == null) {
            return;
        }
        c0();
        int i = a.$EnumSwitchMapping$0[this.style.ordinal()];
        if (i == 3) {
            v(0.0f, 12.0f);
            return;
        }
        if (i == 4) {
            v(0.0f, z().size());
            return;
        }
        HealthTimeXBarChart healthTimeXBarChart = this.mChart;
        Intrinsics.checkNotNull(healthTimeXBarChart);
        double dTimeStampToUnitDouble = healthTimeXBarChart.getXAxisTimeUnit().timeStampToUnitDouble(this.startTime);
        Intrinsics.checkNotNull(this.mChart);
        float f = 2;
        double barWidth = dTimeStampToUnitDouble - (r2.getBarWidth() / f);
        HealthTimeXBarChart healthTimeXBarChart2 = this.mChart;
        Intrinsics.checkNotNull(healthTimeXBarChart2);
        float f2 = (float) (barWidth - healthTimeXBarChart2.getxStart());
        HealthTimeXBarChart healthTimeXBarChart3 = this.mChart;
        Intrinsics.checkNotNull(healthTimeXBarChart3);
        double dTimeStampToUnitDouble2 = healthTimeXBarChart3.getXAxisTimeUnit().timeStampToUnitDouble(this.endTime);
        HealthTimeXBarChart healthTimeXBarChart4 = this.mChart;
        Intrinsics.checkNotNull(healthTimeXBarChart4);
        double d = dTimeStampToUnitDouble2 - healthTimeXBarChart4.getxStart();
        Intrinsics.checkNotNull(this.mChart);
        HealthTimeXBarChart healthTimeXBarChart5 = this.mChart;
        Intrinsics.checkNotNull(healthTimeXBarChart5);
        healthTimeXBarChart5.animateWaveY(Float.valueOf(f2), Float.valueOf((float) (d + (r4.getBarWidth() / f))));
    }

    public final void v(float startX, float endX) {
        HealthTimeXBarChart healthTimeXBarChart = this.mChart;
        if (healthTimeXBarChart != null) {
            Intrinsics.checkNotNull(healthTimeXBarChart);
            healthTimeXBarChart.animateWaveY(Float.valueOf(startX), Float.valueOf(endX));
        }
    }

    @NotNull
    public final List<TimeStampedData> w(@NotNull SportStatCardBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        ArrayList arrayList = new ArrayList();
        List<Pair<Long, Double>> listB = bean.b();
        int size = listB.size();
        for (int i = 0; i < size; i++) {
            TimeStampedData timeStampedData = new TimeStampedData();
            timeStampedData.setTimestamp(listB.get(i).getFirst().longValue());
            timeStampedData.setY((float) listB.get(i).getSecond().doubleValue());
            arrayList.add(timeStampedData);
        }
        return arrayList;
    }

    public abstract int y(@NotNull Context context);

    @NotNull
    public abstract List<TimeStampedData> z();
}
