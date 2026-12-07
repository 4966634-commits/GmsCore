package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.core.widget.charts.customChart.WeekHorizonChart;
import com.heytap.health.core.widget.charts.customChart.WeekTrentChart;
import com.heytap.health.step.R$color;
import com.heytap.health.step.R$drawable;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$string;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.adl;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.uco;
import com.oplus.aiunit.vision.w0h;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 b2\u00020\u0001:\u0001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003Jn\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016JÀ\u0001\u0010'\u001a\u00020%2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172¦\u0001\u0010&\u001a¡\u0001\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b( \u0012\u0015\u0012\u0013\u0018\u00010!¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010!¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(#\u0012\u0015\u0012\u0013\u0018\u00010!¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b($\u0012\u0004\u0012\u00020%0\u0019¢\u0006\u0004\b'\u0010(J%\u0010-\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)¢\u0006\u0004\b-\u0010.J-\u00100\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010/\u001a\u00020,¢\u0006\u0004\b0\u00101J%\u00104\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00102\u001a\u00020,2\u0006\u00103\u001a\u00020,¢\u0006\u0004\b4\u00105J\u001f\u00109\u001a\u0002082\u0006\u00106\u001a\u00020,2\b\u00107\u001a\u0004\u0018\u00010!¢\u0006\u0004\b9\u0010:J-\u0010<\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b<\u0010=J1\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b?\u0010@J1\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\bA\u0010@JY\u0010G\u001a\u00020F2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020B2\b\b\u0002\u0010E\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\bG\u0010HJ\u001b\u0010J\u001a\u00020B2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\bJ\u0010KJ\u001b\u0010L\u001a\u00020B2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\bL\u0010KJI\u0010N\u001a\b\u0012\u0004\u0012\u00020M0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\bN\u0010OJ+\u0010Q\u001a\u00020)2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\bQ\u0010RJ/\u0010S\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\bS\u0010=J\u001f\u0010T\u001a\u00020,2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\bT\u0010UJ\u001f\u0010V\u001a\u00020,2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\bV\u0010UJ'\u0010W\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\bW\u0010XJ\u001f\u0010Y\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u0011H\u0002¢\u0006\u0004\bY\u0010ZJ%\u0010]\u001a\u00020)2\u0006\u0010[\u001a\u00020\u00062\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b]\u0010^J_\u0010`\u001a\b\u0012\u0004\u0012\u00020_0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010[\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b`\u0010a¨\u0006c"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/StepItemDataHandler;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "cardMode", "Ljava/time/LocalDate;", "beforeStartDate", "beforeEndDate", "startDate", "endDate", "", "Lcom/oplus/aiunit/vision/zdl;", "beforeStepStatList", "afterStepStatList", "", "isStepGoalView", "isFromInsight", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$StepTrent;", "w", "(Landroid/content/Context;Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;Ljava/util/List;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/View;", "subViewRoot", "Lkotlin/Function7;", "Landroid/widget/TextView;", "Lkotlin/ParameterName;", "name", "stepTitle", "stepDesc1", "stepDesc2", "stepDesc3", "Landroid/graphics/drawable/Drawable;", "increaseDrawable", "decreaseDrawable", "constantDrawable", "", "customDesc", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Landroid/view/View;Lkotlin/jvm/functions/Function7;)V", "", "stringId", "num", "", "t", "(Landroid/content/Context;II)Ljava/lang/String;", "str", "u", "(Landroid/content/Context;IILjava/lang/String;)Ljava/lang/String;", "str1", "str2", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "text", ResourcesUtil.ResourceType.DRAWABLE, "Landroid/text/SpannableStringBuilder;", "e", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)Landroid/text/SpannableStringBuilder;", "beforeChart", TtmlNode.TAG_P, "(Landroid/content/Context;ZLjava/time/LocalDate;Ljava/time/LocalDate;)Ljava/lang/String;", "freshData", "k", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;)Ljava/util/List;", CmcdData.STREAM_TYPE_LIVE, "", "beforeValue", "afterValue", "isInteger", "Lcom/heytap/health/core/widget/charts/customChart/WeekHorizonChart$HorizonData;", "q", "(Landroid/content/Context;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;FFZZ)Lcom/heytap/health/core/widget/charts/customChart/WeekHorizonChart$HorizonData;", "statList", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;)F", "j", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$RightLineMsg;", "f", "(Landroid/content/Context;Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;Ljava/util/List;Ljava/util/List;Z)Ljava/util/List;", "beforeStepStat", "v", "(Ljava/util/List;Ljava/util/List;)I", CmcdData.STREAMING_FORMAT_SS, "y", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/lang/String;", "z", "o", "(Landroid/content/Context;ZZ)I", "n", "(Landroid/content/Context;Z)I", "mode", "chartStat", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;Ljava/util/List;)I", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$SingleEntry;", "g", "(Landroid/content/Context;Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Z)Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepItemDataHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepItemDataHandler.kt\ncom/heytap/health/step/detail/ui/stephistory2/detailitem/StepItemDataHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,537:1\n774#2:538\n865#2,2:539\n774#2:541\n865#2,2:542\n774#2:545\n865#2,2:546\n1869#2,2:548\n1869#2,2:550\n1573#2:552\n1604#2,4:553\n774#2:557\n865#2,2:558\n774#2:560\n865#2,2:561\n1#3:544\n*S KotlinDebug\n*F\n+ 1 StepItemDataHandler.kt\ncom/heytap/health/step/detail/ui/stephistory2/detailitem/StepItemDataHandler\n*L\n136#1:538\n136#1:539,2\n138#1:541\n138#1:542,2\n363#1:545\n363#1:546,2\n385#1:548,2\n423#1:550,2\n478#1:552\n478#1:553,4\n528#1:557\n528#1:558,2\n534#1:560\n534#1:561,2\n*E\n"})
/* loaded from: classes11.dex */
public final class StepItemDataHandler {
    public static /* synthetic */ WeekHorizonChart.HorizonData r(StepItemDataHandler stepItemDataHandler, Context context, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, float f, float f2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 128) != 0) {
            z = false;
        }
        if ((i & 256) != 0) {
            z2 = false;
        }
        return stepItemDataHandler.q(context, localDate, localDate2, localDate3, localDate4, f, f2, z, z2);
    }

    public final void A(@Nullable View subViewRoot, @NotNull Function7<? super TextView, ? super TextView, ? super TextView, ? super TextView, ? super Drawable, ? super Drawable, ? super Drawable, Unit> customDesc) {
        Intrinsics.checkNotNullParameter(customDesc, "customDesc");
        if (subViewRoot != null) {
            TextView textView = (TextView) subViewRoot.findViewById(R$id.step_title);
            TextView textView2 = (TextView) subViewRoot.findViewById(R$id.step_desc_1);
            TextView textView3 = (TextView) subViewRoot.findViewById(R$id.step_desc_2);
            TextView textView4 = (TextView) subViewRoot.findViewById(R$id.step_desc_3);
            Drawable drawable = subViewRoot.getContext().getDrawable(R$drawable.step_ic_step_increase);
            Drawable drawable2 = subViewRoot.getContext().getDrawable(R$drawable.step_ic_step_decrease);
            Drawable drawable3 = subViewRoot.getContext().getDrawable(R$drawable.step_ic_step_constant);
            if (drawable != null) {
                drawable.setBounds(0, 0, oth.a(subViewRoot.getContext(), 16.0f), oth.a(subViewRoot.getContext(), 16.0f));
            }
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, oth.a(subViewRoot.getContext(), 16.0f), oth.a(subViewRoot.getContext(), 16.0f));
            }
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, oth.a(subViewRoot.getContext(), 16.0f), oth.a(subViewRoot.getContext(), 16.0f));
            }
            if (textView == null || textView2 == null || textView3 == null || textView4 == null) {
                return;
            }
            customDesc.invoke(textView, textView2, textView3, textView4, drawable, drawable2, drawable3);
        }
    }

    @NotNull
    public final SpannableStringBuilder e(@NotNull String text, @Nullable Drawable drawable) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (drawable == null) {
            return new SpannableStringBuilder(text);
        }
        Context applicationContext = jf8.a().getApplicationContext();
        drawable.setBounds(0, 0, oth.a(applicationContext, 16.0f), oth.a(applicationContext, 16.0f));
        String str = text + " #";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new uco(drawable), str.length() - 1, str.length(), 33);
        return spannableStringBuilder;
    }

    public final List<WeekTrentChart.RightLineMsg> f(Context context, BaseItemView.CARD_MODE cardMode, List<StepStat> beforeStepStatList, List<StepStat> afterStepStatList, boolean isStepGoalView) {
        ArrayList arrayList = new ArrayList();
        if (isStepGoalView) {
            int iV = v(beforeStepStatList, afterStepStatList);
            String string = context.getString(R$string.step_total_step_goal);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(new WeekTrentChart.RightLineMsg(string, iV, c3d.h(iV), o(context, false, false)));
            return arrayList;
        }
        int iM = m(cardMode, beforeStepStatList);
        int i = R$string.step_step_detail_average_step;
        String string2 = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        arrayList.add(new WeekTrentChart.RightLineMsg(string2, iM, c3d.h(iM), o(context, true, false)));
        int iM2 = m(cardMode, afterStepStatList);
        String string3 = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        arrayList.add(new WeekTrentChart.RightLineMsg(string3, iM2, c3d.h(iM2), o(context, false, false)));
        return arrayList;
    }

    public final List<WeekTrentChart.SingleEntry> g(Context context, BaseItemView.CARD_MODE mode, boolean beforeChart, List<StepStat> beforeStepStatList, List<StepStat> afterStepStatList, List<StepStat> chartStat, boolean isStepGoalView) {
        List<StepStat> list = chartStat;
        int i = 0;
        if (list == null || list.isEmpty()) {
            ArrayList arrayList = new ArrayList(7);
            for (int i2 = 0; i2 < 7; i2++) {
                arrayList.add(new WeekTrentChart.SingleEntry(0, CollectionsKt.mutableListOf(0, 0), n(context, beforeChart), CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(n(context, false)), Integer.valueOf(n(context, true))})));
            }
            return arrayList;
        }
        int size = beforeStepStatList.size();
        int size2 = afterStepStatList.size();
        List<StepStat> list2 = chartStat;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i3 = 0;
        for (Object obj : list2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            StepStat stepStat = (StepStat) obj;
            arrayList2.add(new WeekTrentChart.SingleEntry(mode == BaseItemView.CARD_MODE.YEAR ? stepStat.getAverageStep() : stepStat.getStep(), isStepGoalView ? CollectionsKt.mutableListOf(Integer.valueOf((!beforeChart || i3 < 0 || i3 >= size) ? (beforeChart || i3 < 0 || i3 >= size2) ? i : afterStepStatList.get(i3).getStepGoal() : beforeStepStatList.get(i3).getStepGoal())) : CollectionsKt.mutableListOf(0, 0), n(context, beforeChart), CollectionsKt.listOf(Integer.valueOf(n(context, beforeChart)))));
            i3 = i4;
            size = size;
            i = 0;
        }
        return arrayList2;
    }

    @NotNull
    public final String h(@NotNull Context context, @NotNull String str1, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str1, "str1");
        Intrinsics.checkNotNullParameter(str2, "str2");
        String string = context.getString(R$string.step_str_concat, str1, str2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final float i(@NotNull List<StepStat> statList) {
        Intrinsics.checkNotNullParameter(statList, "statList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : statList) {
            if (((StepStat) obj).getDistance() > 0.0f) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        double distance = AudioStats.AUDIO_AMPLITUDE_NONE;
        while (it.hasNext()) {
            distance += ((StepStat) it.next()).getDistance();
        }
        return new BigDecimal((float) distance).setScale(2, RoundingMode.HALF_UP).floatValue();
    }

    public final float j(@NotNull List<StepStat> statList) {
        Intrinsics.checkNotNullParameter(statList, "statList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : statList) {
            if (((StepStat) obj).getAltitude() > 0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int altitude = 0;
        while (it.hasNext()) {
            altitude += ((StepStat) it.next()).getAltitude();
        }
        return altitude;
    }

    @NotNull
    public final List<StepStat> k(@NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull List<StepStat> freshData) {
        int i;
        LocalDate startDate2 = startDate;
        Intrinsics.checkNotNullParameter(startDate2, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(freshData, "freshData");
        ArrayList arrayList = new ArrayList();
        adl.Companion.c(adl.INSTANCE, "StepDetailItemDataHandler", "fillStat startDate:" + startDate2 + ", endDate:" + endDate + ", freshData:", freshData, 0, 8, null);
        Iterator<T> it = freshData.iterator();
        LocalDate localDatePlusDays = startDate2;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            StepStat stepStat = (StepStat) it.next();
            a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
            LocalDate localDateJ = companion.j(stepStat.getTimeStamp());
            if (localDateJ.isAfter(localDatePlusDays)) {
                int iA = companion.a(localDatePlusDays, localDateJ);
                ArrayList arrayList2 = new ArrayList(iA);
                while (i < iA) {
                    a.Companion companion2 = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
                    LocalDate localDatePlusDays2 = localDatePlusDays.plusDays(i);
                    Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
                    arrayList2.add(new StepStat(companion2.p(localDatePlusDays2), 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0L, null, 0, 0, 0, 262142, null));
                    i++;
                }
                arrayList.addAll(arrayList2);
            }
            arrayList.add(stepStat);
            localDatePlusDays = localDateJ.plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        }
        if (!arrayList.isEmpty()) {
            startDate2 = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE.j(((StepStat) CollectionsKt.last((List) arrayList)).getTimeStamp()).plusDays(1L);
        }
        if (!startDate2.isAfter(endDate)) {
            a.Companion companion3 = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
            Intrinsics.checkNotNull(startDate2);
            int iA2 = companion3.a(startDate2, endDate) + 1;
            ArrayList arrayList3 = new ArrayList(iA2);
            while (i < iA2) {
                a.Companion companion4 = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
                LocalDate localDatePlusDays3 = startDate2.plusDays(i);
                Intrinsics.checkNotNullExpressionValue(localDatePlusDays3, "plusDays(...)");
                arrayList3.add(new StepStat(companion4.p(localDatePlusDays3), 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0L, null, 0, 0, 0, 262142, null));
                i++;
            }
            arrayList.addAll(arrayList3);
        }
        return arrayList;
    }

    @NotNull
    public final List<StepStat> l(@NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull List<StepStat> freshData) {
        int i;
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(freshData, "freshData");
        ArrayList arrayList = new ArrayList();
        adl.Companion.c(adl.INSTANCE, "StepDetailItemDataHandler", "fillYearStat startDate:" + startDate + ", endDate:" + endDate + ", freshData:", freshData, 0, 8, null);
        LocalDate element = startDate.withDayOfMonth(1);
        Iterator<T> it = freshData.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            StepStat stepStat = (StepStat) it.next();
            a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
            LocalDate localDateWithDayOfMonth = companion.j(stepStat.getTimeStamp()).withDayOfMonth(1);
            if (localDateWithDayOfMonth.isAfter(element)) {
                Intrinsics.checkNotNullExpressionValue(element, "element");
                Intrinsics.checkNotNull(localDateWithDayOfMonth);
                int iB = companion.b(element, localDateWithDayOfMonth);
                ArrayList arrayList2 = new ArrayList(iB);
                while (i < iB) {
                    a.Companion companion2 = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
                    LocalDate localDatePlusMonths = element.plusMonths(i);
                    Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
                    arrayList2.add(new StepStat(companion2.p(localDatePlusMonths), 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0L, null, 0, 0, 0, 262142, null));
                    i++;
                }
                arrayList.addAll(arrayList2);
            }
            arrayList.add(stepStat);
            element = localDateWithDayOfMonth.withDayOfMonth(1).plusMonths(1L);
        }
        LocalDate localDateWithDayOfMonth2 = arrayList.isEmpty() ? startDate.withDayOfMonth(1) : com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE.j(((StepStat) CollectionsKt.last((List) arrayList)).getTimeStamp()).withDayOfMonth(1).plusMonths(1L);
        if (localDateWithDayOfMonth2.isBefore(endDate.withDayOfMonth(1))) {
            a.Companion companion3 = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
            Intrinsics.checkNotNull(localDateWithDayOfMonth2);
            int iB2 = companion3.b(localDateWithDayOfMonth2, endDate) + 1;
            ArrayList arrayList3 = new ArrayList(iB2);
            while (i < iB2) {
                a.Companion companion4 = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
                LocalDate localDatePlusMonths2 = localDateWithDayOfMonth2.plusMonths(i);
                Intrinsics.checkNotNullExpressionValue(localDatePlusMonths2, "plusMonths(...)");
                arrayList3.add(new StepStat(companion4.p(localDatePlusMonths2), 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0L, null, 0, 0, 0, 262142, null));
                i++;
            }
            arrayList.addAll(arrayList3);
        }
        return arrayList;
    }

    public final int m(BaseItemView.CARD_MODE mode, List<StepStat> chartStat) {
        int step = 0;
        if (mode == BaseItemView.CARD_MODE.YEAR) {
            List<StepStat> list = chartStat;
            Iterator<T> it = list.iterator();
            int totalStepValidDays = 0;
            while (it.hasNext()) {
                totalStepValidDays += ((StepStat) it.next()).getTotalStepValidDays();
            }
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                step += ((StepStat) it2.next()).getStep();
            }
            return (int) (step / RangesKt.coerceAtLeast(totalStepValidDays, 1));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : chartStat) {
            if (((StepStat) obj).getStep() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return 0;
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            step += ((StepStat) it3.next()).getStep();
        }
        return (int) (step / arrayList.size());
    }

    public final int n(Context context, boolean beforeChart) {
        return beforeChart ? w0h.e(R$color.step_1a000000) : w0h.e(R$color.step_6629CD68);
    }

    public final int o(Context context, boolean beforeChart, boolean isStepGoalView) {
        return beforeChart ? context.getColor(R$color.step_FFB2B2B2) : context.getColor(R$color.step_FF29CD68);
    }

    @NotNull
    public final String p(@NotNull Context context, boolean beforeChart, @NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
        if (companion.a(startDate, endDate) == 6) {
            if (startDate.getDayOfWeek() != DayOfWeek.MONDAY) {
                return y(startDate, endDate);
            }
            if (beforeChart) {
                String string = context.getString(R$string.step_records_stat_last_week);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = context.getString(R$string.step_records_stat_this_week);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (companion.b(startDate, endDate) == 11) {
            if (startDate.getMonthValue() != 1) {
                return z(startDate, endDate);
            }
            String strD = op9.d(companion.p(startDate), "yyyy");
            Intrinsics.checkNotNull(strD);
            return strD;
        }
        if (startDate.getDayOfMonth() != 1 || endDate.getMonthValue() != startDate.getMonthValue()) {
            return y(startDate, endDate);
        }
        String strD2 = op9.d(companion.p(startDate), "MMM");
        Intrinsics.checkNotNull(strD2);
        return strD2;
    }

    @NotNull
    public final WeekHorizonChart.HorizonData q(@NotNull Context context, @NotNull LocalDate beforeStartDate, @NotNull LocalDate beforeEndDate, @NotNull LocalDate startDate, @NotNull LocalDate endDate, float beforeValue, float afterValue, boolean isInteger, boolean isFromInsight) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(beforeStartDate, "beforeStartDate");
        Intrinsics.checkNotNullParameter(beforeEndDate, "beforeEndDate");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return new WeekHorizonChart.HorizonData(CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(afterValue), Float.valueOf(beforeValue)}), CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(w0h.e(R$color.step_FF29CD68)), Integer.valueOf(w0h.e(R$color.step_1a000000))}), CollectionsKt.listOf((Object[]) new String[]{isFromInsight ? s(context, false, startDate, endDate) : p(context, false, startDate, endDate), isFromInsight ? s(context, true, beforeStartDate, beforeEndDate) : p(context, true, beforeStartDate, beforeEndDate)}), CollectionsKt.listOf((Object[]) new Integer[]{-1, Integer.valueOf(ViewCompat.MEASURED_STATE_MASK)}), null, isInteger, null, 80, null);
    }

    public final String s(Context context, boolean beforeChart, LocalDate startDate, LocalDate endDate) {
        a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
        if (companion.a(startDate, endDate) == 6) {
            return y(startDate, endDate);
        }
        if (companion.b(startDate, endDate) == 11) {
            return z(startDate, endDate);
        }
        if (startDate.getDayOfMonth() != 1 || endDate.getMonthValue() != startDate.getMonthValue()) {
            return y(startDate, endDate);
        }
        String strD = op9.d(companion.p(startDate), "MMM");
        Intrinsics.checkNotNull(strD);
        return strD;
    }

    @NotNull
    public final String t(@NotNull Context context, int stringId, int num) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String quantityString = context.getResources().getQuantityString(stringId, num, Integer.valueOf(num));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    @NotNull
    public final String u(@NotNull Context context, int stringId, int num, @NotNull String str) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "str");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String quantityString = context.getResources().getQuantityString(stringId, num);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        String str2 = String.format(quantityString, Arrays.copyOf(new Object[]{str, Integer.valueOf(num)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final int v(List<StepStat> beforeStepStat, List<StepStat> afterStepStatList) {
        List<StepStat> list = afterStepStatList;
        if ((list == null || list.isEmpty()) && beforeStepStat.isEmpty()) {
            return -1;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : afterStepStatList) {
            if (((StepStat) obj).getStepGoal() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = new ArrayList();
            for (Object obj2 : beforeStepStat) {
                if (((StepStat) obj2).getStepGoal() > 0) {
                    arrayList.add(obj2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return -1;
        }
        return ((StepStat) CollectionsKt.last((List) arrayList)).getStepGoal();
    }

    @Nullable
    public final Object w(@NotNull Context context, @NotNull BaseItemView.CARD_MODE card_mode, @NotNull LocalDate localDate, @NotNull LocalDate localDate2, @NotNull LocalDate localDate3, @NotNull LocalDate localDate4, @NotNull List<StepStat> list, @NotNull List<StepStat> list2, boolean z, boolean z2, @NotNull Continuation<? super WeekTrentChart.StepTrent> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new StepItemDataHandler$getStepTrentData$2(z2, this, context, localDate, localDate2, z, card_mode, list, list2, localDate3, localDate4, null), continuation);
    }

    public final String y(LocalDate startDate, LocalDate endDate) {
        a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
        long jP = companion.p(startDate);
        long jP2 = companion.p(endDate);
        return op9.d(jP, "MMMdd") + "-" + op9.d(jP2, "MMMdd");
    }

    public final String z(LocalDate startDate, LocalDate endDate) {
        a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
        long jP = companion.p(startDate);
        long jP2 = companion.p(endDate);
        return op9.d(jP, "yyyyMMM") + "-" + op9.d(jP2, "yyyyMMM");
    }
}
