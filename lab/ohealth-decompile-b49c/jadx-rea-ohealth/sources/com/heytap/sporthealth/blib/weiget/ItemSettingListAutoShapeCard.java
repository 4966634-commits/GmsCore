package com.heytap.sporthealth.blib.weiget;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.sporthealth.blib.weiget.ItemSettingListAutoShapeCard;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$layout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001Bk\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010\u0017R\u0016\u0010+\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010&R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010-\u001a\u0004\b.\u0010/R\u0016\u00103\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010-\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010-\u001a\u0004\b;\u0010<R\u001b\u0010@\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010-\u001a\u0004\b?\u0010<R\u001b\u0010D\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010-\u001a\u0004\bB\u0010CR\u001b\u0010G\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010-\u001a\u0004\bF\u0010<R\u0016\u0010J\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010I¨\u0006M"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/ItemSettingListAutoShapeCard;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "", DBHealthReviewPlan.TITLE, "summary", "", XmlReader.VALUE_ENABLE, "", "icon", "assignment", "titleColor", "summaryColor", "assignmentColor", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Landroid/view/View;", "", "k", "(Landroid/view/View;Z)V", "enabled", "setEnabled", "(Z)V", DBHealthReviewPlan.DESC, TtmlNode.TAG_P, "(Ljava/lang/Integer;)Lcom/heytap/sporthealth/blib/weiget/ItemSettingListAutoShapeCard;", "Landroid/view/View$OnClickListener;", CmcdData.STREAM_TYPE_LIVE, "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "onAttachedToWindow", "()V", "Landroid/graphics/Canvas;", "canvas", "onDrawForeground", "(Landroid/graphics/Canvas;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "getEnable", "()Z", "setEnable", "j", "showDivider", "Landroid/graphics/Paint;", "Lkotlin/Lazy;", "getPaint", "()Landroid/graphics/Paint;", "paint", "Lcom/coui/appcompat/cardlist/COUICardListSelectedItemLayout;", "Lcom/coui/appcompat/cardlist/COUICardListSelectedItemLayout;", "selectedItemLayout", "Lcom/coui/appcompat/imageview/COUIRoundImageView;", CmcdData.OBJECT_TYPE_MANIFEST, "getImIcon", "()Lcom/coui/appcompat/imageview/COUIRoundImageView;", "imIcon", "Landroid/widget/TextView;", "n", "getTvTitle", "()Landroid/widget/TextView;", "tvTitle", "o", "getTvSummary", "tvSummary", "Landroid/widget/LinearLayout;", "getWidgetFrame", "()Landroid/widget/LinearLayout;", "widgetFrame", "q", "getTvAssignment", "tvAssignment", "r", "I", "dividerStart", CmcdData.STREAMING_FORMAT_SS, "dividerEnd", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardItemLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardItemLayout.kt\ncom/heytap/sporthealth/blib/weiget/ItemSettingListAutoShapeCard\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,276:1\n200#2:277\n200#2:279\n200#2:284\n200#2:285\n1#3:278\n53#4,4:280\n*S KotlinDebug\n*F\n+ 1 CardItemLayout.kt\ncom/heytap/sporthealth/blib/weiget/ItemSettingListAutoShapeCard\n*L\n147#1:277\n148#1:279\n233#1:284\n260#1:285\n162#1:280,4\n*E\n"})
/* loaded from: classes10.dex */
public final class ItemSettingListAutoShapeCard extends FrameLayout {

    /* renamed from: i, reason: from kotlin metadata */
    public boolean enable;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean showDivider;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy paint;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public COUICardListSelectedItemLayout selectedItemLayout;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy imIcon;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvTitle;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvSummary;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy widgetFrame;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvAssignment;

    /* renamed from: r, reason: from kotlin metadata */
    public int dividerStart;

    /* renamed from: s, reason: from kotlin metadata */
    public int dividerEnd;

    public /* synthetic */ ItemSettingListAutoShapeCard(Context context, String str, String str2, boolean z, Integer num, String str3, Integer num2, Integer num3, Integer num4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? true : z, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : num2, (i & 128) != 0 ? null : num3, (i & 256) != 0 ? null : num4);
    }

    private final COUIRoundImageView getImIcon() {
        Object value = this.imIcon.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUIRoundImageView) value;
    }

    private final Paint getPaint() {
        return (Paint) this.paint.getValue();
    }

    private final TextView getTvAssignment() {
        Object value = this.tvAssignment.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getTvSummary() {
        Object value = this.tvSummary.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getTvTitle() {
        Object value = this.tvTitle.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final LinearLayout getWidgetFrame() {
        Object value = this.widgetFrame.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public static final COUIRoundImageView h(ItemSettingListAutoShapeCard itemSettingListAutoShapeCard) {
        return (COUIRoundImageView) itemSettingListAutoShapeCard.findViewById(R.id.icon);
    }

    public static final void i(ItemSettingListAutoShapeCard itemSettingListAutoShapeCard) {
        Object parent = itemSettingListAutoShapeCard.getTvTitle().getParent();
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view = (View) parent;
        itemSettingListAutoShapeCard.dividerStart = view != null ? view.getLeft() : 0;
        itemSettingListAutoShapeCard.dividerEnd = itemSettingListAutoShapeCard.getWidth() - itemSettingListAutoShapeCard.selectedItemLayout.getPaddingEnd();
    }

    public static final Paint j(Context context, ItemSettingListAutoShapeCard itemSettingListAutoShapeCard) {
        Paint paint = new Paint();
        paint.setColor(zb2.a(context, R$attr.couiColorDivider));
        paint.setStrokeWidth(itemSettingListAutoShapeCard.getResources().getDimensionPixelOffset(R$dimen.coui_list_divider_height));
        return paint;
    }

    public static final TextView l(ItemSettingListAutoShapeCard itemSettingListAutoShapeCard) {
        return (TextView) itemSettingListAutoShapeCard.findViewById(R$id.assignment);
    }

    public static final TextView m(ItemSettingListAutoShapeCard itemSettingListAutoShapeCard) {
        return (TextView) itemSettingListAutoShapeCard.findViewById(R.id.summary);
    }

    public static final TextView n(ItemSettingListAutoShapeCard itemSettingListAutoShapeCard) {
        return (TextView) itemSettingListAutoShapeCard.findViewById(R.id.title);
    }

    public static final LinearLayout o(ItemSettingListAutoShapeCard itemSettingListAutoShapeCard) {
        return (LinearLayout) itemSettingListAutoShapeCard.findViewById(R.id.widget_frame);
    }

    public static /* synthetic */ ItemSettingListAutoShapeCard q(ItemSettingListAutoShapeCard itemSettingListAutoShapeCard, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        return itemSettingListAutoShapeCard.p(num);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final void k(View view, boolean z) {
        if (!(view instanceof ViewGroup)) {
            view.setEnabled(z);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            k(viewGroup.getChildAt(i), z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            parent = null;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        if (viewGroup != null) {
            int iIndexOfChild = viewGroup.indexOfChild(this);
            boolean z = iIndexOfChild == viewGroup.getChildCount() - 1;
            boolean z2 = iIndexOfChild == 0;
            if (!z && !z2) {
                this.showDivider = true;
                this.selectedItemLayout.setPositionInGroup(2);
                postInvalidate();
            } else if (z2 && z) {
                this.showDivider = false;
                this.selectedItemLayout.setPositionInGroup(4);
                postInvalidate();
            } else if (z2) {
                this.showDivider = true;
                this.selectedItemLayout.setPositionInGroup(1);
                postInvalidate();
            } else if (z) {
                this.showDivider = false;
                this.selectedItemLayout.setPositionInGroup(3);
                postInvalidate();
            }
        } else {
            this.selectedItemLayout.setPositionInGroup(4);
        }
        setWillNotDraw(false);
        post(new Runnable() { // from class: com.oplus.aiunit.vision.tga
            @Override // java.lang.Runnable
            public final void run() {
                ItemSettingListAutoShapeCard.i(this.i);
            }
        });
    }

    @Override // android.view.View
    public void onDrawForeground(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDrawForeground(canvas);
        if (this.showDivider) {
            canvas.drawLine(this.dividerStart, getHeight(), this.dividerEnd, getHeight(), getPaint());
        }
    }

    @NotNull
    public final ItemSettingListAutoShapeCard p(@Nullable Integer desc) {
        getWidgetFrame().removeAllViews();
        View viewInflate = View.inflate(getContext(), R$layout.coui_preference_widget_jump, getWidgetFrame());
        if (desc != null) {
            ((TextView) viewInflate.findViewById(R$id.coui_statusText1)).setText(desc.intValue());
        }
        return this;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        k(this, this.enable);
        this.selectedItemLayout.setBackgroundAnimationEnabled(enabled);
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener l) {
        this.selectedItemLayout.setOnClickListener(l);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ItemSettingListAutoShapeCard(@NotNull final Context context, @NotNull String title, @Nullable String str, boolean z, @Nullable Integer num, @Nullable String str2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        this.enable = z;
        this.paint = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.uga
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ItemSettingListAutoShapeCard.j(context, this);
            }
        });
        this.imIcon = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vga
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ItemSettingListAutoShapeCard.h(this.i);
            }
        });
        this.tvTitle = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wga
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ItemSettingListAutoShapeCard.n(this.i);
            }
        });
        this.tvSummary = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xga
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ItemSettingListAutoShapeCard.m(this.i);
            }
        });
        this.widgetFrame = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yga
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ItemSettingListAutoShapeCard.o(this.i);
            }
        });
        this.tvAssignment = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zga
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ItemSettingListAutoShapeCard.l(this.i);
            }
        });
        setForceDarkAllowed(false);
        View.inflate(context, com.heytap.health.ui.R$layout.lib_ui_health_big_padding_coui_preference, this);
        View childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.coui.appcompat.cardlist.COUICardListSelectedItemLayout");
        this.selectedItemLayout = (COUICardListSelectedItemLayout) childAt;
        getTvTitle().setText(title);
        if (num2 != null) {
            getTvTitle().setTextColor(num2.intValue());
        }
        if (str == null || str.length() == 0) {
            getTvSummary().setVisibility(8);
        } else {
            getTvSummary().setText(str);
            getTvSummary().setVisibility(0);
            if (num3 != null) {
                getTvSummary().setTextColor(num3.intValue());
            }
        }
        if (str2 == null || str2.length() == 0) {
            getTvAssignment().setVisibility(8);
        } else {
            getTvAssignment().setText(str2);
            getTvAssignment().setVisibility(0);
            if (num4 != null) {
                getTvAssignment().setTextColor(num4.intValue());
            }
        }
        if (num != null) {
            getImIcon().setImageResource(num.intValue());
            ViewParent parent = getImIcon().getParent();
            View view = (View) (parent instanceof View ? parent : null);
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            ViewParent parent2 = getImIcon().getParent();
            View view2 = (View) (parent2 instanceof View ? parent2 : null);
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        setEnabled(this.enable);
    }
}
