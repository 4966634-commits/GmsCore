package com.heytap.sports.home.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.home.view.SportRunningRecordItem;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fuf;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.i2l;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.o56;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.syk;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xt7;
import com.oplus.aiunit.vision.yyk;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001KB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0019H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\u0018J'\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010+R\u0016\u0010.\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010+R\u0016\u00100\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010+R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u00108\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00103R\u0016\u0010:\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010+R\u0016\u0010<\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010+R\u0016\u0010>\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010+R\u0016\u0010@\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u00103R\u0016\u0010B\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u00103R\u0016\u0010D\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u00103R\u0016\u0010F\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010+R\u0018\u0010I\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006L"}, d2 = {"Lcom/heytap/sports/home/view/SportRunningRecordItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "e", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "record", "setItemTitle", "(Lcom/heytap/databaseengine/model/TrackMetadataStat;)V", "setItemValue", "setDeviceIcon", "metaData", "setListItemDetail", "position", "g", "(Lcom/heytap/databaseengine/model/TrackMetadataStat;I)V", "", "isVisible", "setMedalVisible", "(Z)V", "", "clientId", "isFatMode", "j", "(Ljava/lang/String;Z)V", CmcdData.STREAMING_FORMAT_HLS, "Landroid/view/View;", "view", "f", "(Landroid/view/View;Lcom/heytap/databaseengine/model/TrackMetadataStat;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/view/View;", "listItemGroup", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "ivMiddleItem", "k", "ivRightItem", CmcdData.STREAM_TYPE_LIVE, "ivLeftItem", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/widget/TextView;", "leftValueTV", "n", "middleValueTV", "o", "rightValueTV", TtmlNode.TAG_P, "recordBestUpIcon", "q", "traceView", "r", "recordImg", CmcdData.STREAMING_FORMAT_SS, "recordValue", "t", "recordValueUnit", "u", "recordTitle", "v", "recordDevice", "w", "Ljava/lang/String;", "titleName", "x", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportRunningRecordItem extends ConstraintLayout {
    public static final int y = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public View listItemGroup;

    /* renamed from: j, reason: from kotlin metadata */
    public ImageView ivMiddleItem;

    /* renamed from: k, reason: from kotlin metadata */
    public ImageView ivRightItem;

    /* renamed from: l, reason: from kotlin metadata */
    public ImageView ivLeftItem;

    /* renamed from: m, reason: from kotlin metadata */
    public TextView leftValueTV;

    /* renamed from: n, reason: from kotlin metadata */
    public TextView middleValueTV;

    /* renamed from: o, reason: from kotlin metadata */
    public TextView rightValueTV;

    /* renamed from: p, reason: from kotlin metadata */
    public ImageView recordBestUpIcon;

    /* renamed from: q, reason: from kotlin metadata */
    public ImageView traceView;

    /* renamed from: r, reason: from kotlin metadata */
    public ImageView recordImg;

    /* renamed from: s, reason: from kotlin metadata */
    public TextView recordValue;

    /* renamed from: t, reason: from kotlin metadata */
    public TextView recordValueUnit;

    /* renamed from: u, reason: from kotlin metadata */
    public TextView recordTitle;

    /* renamed from: v, reason: from kotlin metadata */
    public ImageView recordDevice;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public String titleName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRunningRecordItem(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        e(context);
    }

    private final void e(Context context) {
        LayoutInflater.from(context).inflate(R$layout.sports_running_record_item, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.fit_icon_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivLeftItem = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.fit_icon_left_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.leftValueTV = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.fit_icon_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivRightItem = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.fit_icon_right_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.rightValueTV = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.fit_icon_middle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.ivMiddleItem = (ImageView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.fit_icon_middle_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.middleValueTV = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.sport_record_best_up);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.recordBestUpIcon = (ImageView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.sport_item_trace_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.traceView = (ImageView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.fit_course_record_cover);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.recordImg = (ImageView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.sports_running_item_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.recordValue = (TextView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R$id.sports_running_item_unit);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.recordValueUnit = (TextView) viewFindViewById11;
        View viewFindViewById12 = findViewById(R$id.fit_course_record_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.recordTitle = (TextView) viewFindViewById12;
        View viewFindViewById13 = findViewById(R$id.content_vg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.listItemGroup = viewFindViewById13;
        View viewFindViewById14 = findViewById(R$id.sports_record_device_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.recordDevice = (ImageView) viewFindViewById14;
    }

    public static final void i(SportRunningRecordItem sportRunningRecordItem, TrackMetadataStat trackMetadataStat, int i, View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        sportRunningRecordItem.f(v, trackMetadataStat, i);
    }

    private final void setDeviceIcon(TrackMetadataStat record) {
        i2l.Companion companion = i2l.INSTANCE;
        String deviceCategory = record.getDeviceCategory();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Integer numA = companion.a(deviceCategory, context);
        ImageView imageView = null;
        if (numA == null) {
            ImageView imageView2 = this.recordDevice;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordDevice");
            } else {
                imageView = imageView2;
            }
            imageView.setVisibility(8);
            return;
        }
        ImageView imageView3 = this.recordDevice;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordDevice");
            imageView3 = null;
        }
        imageView3.setVisibility(0);
        ImageView imageView4 = this.recordDevice;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordDevice");
        } else {
            imageView = imageView4;
        }
        imageView.setImageResource(numA.intValue());
    }

    private final void setItemTitle(TrackMetadataStat record) {
        String sportName;
        String sportName2;
        int sportMode = record.getSportMode();
        Context contextA = jf8.a();
        Integer numE = fuf.e(sportMode);
        if (numE != null) {
            sportName = contextA.getString(numE.intValue());
            Intrinsics.checkNotNullExpressionValue(sportName, "getString(...)");
        } else {
            sportName = "";
        }
        if (TextUtils.isEmpty(sportName)) {
            f2b.f("initByTrackMetadataStat：have no name data error ->sportMode " + sportMode);
            sportName = record.getSportName();
            Intrinsics.checkNotNullExpressionValue(sportName, "getSportName(...)");
        }
        if (Intrinsics.areEqual(record.getDeviceCategory(), o56.i) && (sportName2 = record.getSportName()) != null && sportName2.length() != 0) {
            sportName = record.getSportName();
            Intrinsics.checkNotNullExpressionValue(sportName, "getSportName(...)");
        }
        String dateTime = DateUtils.formatDateTime(xt7.i(), record.getStartTimestamp(), 16);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%1$s | %2$s", Arrays.copyOf(new Object[]{sportName, dateTime}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.titleName = sportName;
        TextView textView = this.recordTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordTitle");
            textView = null;
        }
        textView.setText(str);
    }

    @SuppressLint({"SetTextI18n"})
    private final void setItemValue(TrackMetadataStat record) {
        Double dC = fwk.c(Double.valueOf(((int) record.getTotalDistance()) / 1000.0d));
        Intrinsics.checkNotNullExpressionValue(dC, "autoFormat2Mile(...)");
        String strA = d3d.a(2, dC.doubleValue());
        TextView textView = this.recordValue;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordValue");
            textView = null;
        }
        textView.setText(strA);
        TextView textView3 = this.recordValueUnit;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordValueUnit");
        } else {
            textView2 = textView3;
        }
        textView2.setText(cwk.INSTANCE.c());
    }

    private final void setListItemDetail(TrackMetadataStat metaData) throws Resources.NotFoundException {
        String strB;
        TextView textView = null;
        if (metaData == null) {
            TextView textView2 = this.leftValueTV;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftValueTV");
                textView2 = null;
            }
            textView2.setText("");
            TextView textView3 = this.middleValueTV;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("middleValueTV");
                textView3 = null;
            }
            textView3.setText("");
            TextView textView4 = this.rightValueTV;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightValueTV");
            } else {
                textView = textView4;
            }
            textView.setText("");
            return;
        }
        int i = metaData.getSportMode() == 10 ? R$drawable.sports_his_item_indoor_running : R$drawable.sports_his_item_outdoor_running;
        ImageView imageView = this.recordImg;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordImg");
            imageView = null;
        }
        imageView.setImageResource(i);
        ImageView imageView2 = this.ivMiddleItem;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMiddleItem");
            imageView2 = null;
        }
        int avgPace = 0;
        imageView2.setVisibility(0);
        TextView textView5 = this.middleValueTV;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleValueTV");
            textView5 = null;
        }
        textView5.setVisibility(0);
        ImageView imageView3 = this.ivRightItem;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRightItem");
            imageView3 = null;
        }
        imageView3.setVisibility(0);
        TextView textView6 = this.rightValueTV;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightValueTV");
            textView6 = null;
        }
        textView6.setVisibility(0);
        long j = 60000;
        int totalTime = (int) (metaData.getTotalTime() / j);
        long totalTime2 = metaData.getTotalTime() % j;
        long j2 = 1000;
        String strC = d3d.c(totalTime, (int) (totalTime2 / j2));
        TextView textView7 = this.leftValueTV;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftValueTV");
            textView7 = null;
        }
        textView7.setText(strC);
        int iMin = Math.min(fwk.e((int) (metaData.getTotalCalories() / j2)), 9999);
        String str = c3d.h(iMin) + " " + cwk.INSTANCE.b(iMin);
        TextView textView8 = this.rightValueTV;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightValueTV");
            textView8 = null;
        }
        textView8.setText(str);
        int sportMode = metaData.getSportMode();
        if (syk.c(sportMode)) {
            if (bfk.l(sportMode)) {
                if (809 == sportMode) {
                    RunExtra runExtra = (RunExtra) nk8.a(metaData.getRunExtra(), RunExtra.class);
                    if (runExtra != null) {
                        avgPace = runExtra.getAvgPace() * 10;
                    }
                } else {
                    avgPace = metaData.getAvgPace();
                }
                strB = yyk.g(fwk.I(avgPace));
            } else {
                strB = bfk.i(sportMode) ? syk.b(metaData.getAvgPace()) : syk.a(fwk.H(metaData.getRunExtra(), metaData.getAvgPace(), metaData.getTotalTime()));
            }
            TextView textView9 = this.middleValueTV;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("middleValueTV");
            } else {
                textView = textView9;
            }
            textView.setText(strB);
            return;
        }
        ImageView imageView4 = this.ivRightItem;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRightItem");
            imageView4 = null;
        }
        imageView4.setVisibility(8);
        TextView textView10 = this.rightValueTV;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightValueTV");
            textView10 = null;
        }
        textView10.setVisibility(8);
        ImageView imageView5 = this.ivLeftItem;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLeftItem");
            imageView5 = null;
        }
        imageView5.setVisibility(8);
        TextView textView11 = this.leftValueTV;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftValueTV");
            textView11 = null;
        }
        textView11.setVisibility(8);
        ImageView imageView6 = this.ivMiddleItem;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMiddleItem");
            imageView6 = null;
        }
        imageView6.setVisibility(8);
        TextView textView12 = this.middleValueTV;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleValueTV");
        } else {
            textView = textView12;
        }
        textView.setVisibility(8);
    }

    public final void f(View view, TrackMetadataStat record, int position) {
        pqc.a().a("moduleid", 6).a("position1", Integer.valueOf(position + 2)).a("element", this.titleName).a("sport_card_name", getContext().getString(R$string.sports_index_tab_running)).b();
        if (TextUtils.isEmpty(record.getClientDataId())) {
            f2b.o("SportRecordItem", "onBindViewHolder：数据异常 ");
        } else {
            u1.c().a("/sports/RecordDetailsActivity").withString("EXTRA_KEY_RECORD_SPORT", record.getClientDataId()).withInt("EXTRA_KEY_MOVEMENT_TYPE", record.getSportMode()).navigation(xt7.h(view), record.getSportMode());
        }
    }

    public final void g(@NotNull TrackMetadataStat record, int position) throws Resources.NotFoundException {
        Integer fatMode;
        Intrinsics.checkNotNullParameter(record, "record");
        setItemTitle(record);
        setItemValue(record);
        setListItemDetail(record);
        RunExtra runExtra = (RunExtra) nk8.a(record.getRunExtra(), RunExtra.class);
        boolean z = false;
        if (runExtra != null && (fatMode = runExtra.getFatMode()) != null && fatMode.intValue() == 1) {
            z = true;
        }
        String clientDataId = record.getClientDataId();
        Intrinsics.checkNotNullExpressionValue(clientDataId, "getClientDataId(...)");
        j(clientDataId, z);
        h(record, position);
        setDeviceIcon(record);
        invalidate();
    }

    public final void h(final TrackMetadataStat record, final int position) {
        View view = this.listItemGroup;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listItemGroup");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.uok
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SportRunningRecordItem.i(this.i, record, position, view2);
            }
        });
    }

    public final void j(String clientId, boolean isFatMode) {
        LifecycleCoroutineScope lifecycleScope;
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this);
        if (lifecycleOwner == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SportRunningRecordItem$setTrace$1(clientId, isFatMode, this, null), 3, null);
    }

    public final void setMedalVisible(boolean isVisible) {
        ImageView imageView = this.recordBestUpIcon;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordBestUpIcon");
            imageView = null;
        }
        imageView.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRunningRecordItem(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        e(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRunningRecordItem(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        e(context);
    }
}
