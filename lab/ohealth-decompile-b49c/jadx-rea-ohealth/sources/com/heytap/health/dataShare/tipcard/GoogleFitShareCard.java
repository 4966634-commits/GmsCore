package com.heytap.health.dataShare.tipcard;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.dataShare.tipcard.TipContract;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$layout;
import com.heytap.health.main.GoogleFitCardView;
import com.oplus.aiunit.vision.tx2;
import com.platform.account.webview.constant.Constants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u00019B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00172\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c\"\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J+\u0010!\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00172\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c\"\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010 J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0017H\u0016¢\u0006\u0004\b#\u0010\u001aJ\u0017\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u0017H\u0016¢\u0006\u0004\b%\u0010\u001aJ\u0017\u0010(\u001a\u00020\f2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\fH\u0016¢\u0006\u0004\b*\u0010\u0016J\u0019\u0010-\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/heytap/health/dataShare/tipcard/GoogleFitShareCard;", "Lcom/oplus/aiunit/vision/tx2;", "Lcom/heytap/health/dataShare/tipcard/TipContract$View;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "mContext", "<init>", "(Landroid/content/Context;)V", "Landroid/view/View;", "root", "Lcom/heytap/health/dataShare/tipcard/GoogleFitShareCard$TipUIData;", "uiData", "", "initView", "(Landroid/view/View;Lcom/heytap/health/dataShare/tipcard/GoogleFitShareCard$TipUIData;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroid/view/View;", Constants.JS_ACTION_ON_RESUME, "()V", "", "mIconResourceId", "updateIcon", "(I)V", "mContentTextId", "", "", "format", "updateTitle", "(I[Ljava/lang/Object;)V", "updateContent", "mNegativeTextId", "updateNegative", "mPositiveTextId", "updatePositive", "", "isShow", "setVisibility", "(Z)V", "refreshUI", "Lcom/heytap/health/dataShare/tipcard/TipContract$Presenter;", "presenter", "setPresenter", "(Lcom/heytap/health/dataShare/tipcard/TipContract$Presenter;)V", "v", "onClick", "(Landroid/view/View;)V", "Landroid/content/Context;", "Landroid/view/View;", "Lcom/heytap/health/dataShare/tipcard/TipPresenter;", "mPresenter", "Lcom/heytap/health/dataShare/tipcard/TipPresenter;", "mUiData", "Lcom/heytap/health/dataShare/tipcard/GoogleFitShareCard$TipUIData;", "TipUIData", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGoogleFitShareCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GoogleFitShareCard.kt\ncom/heytap/health/dataShare/tipcard/GoogleFitShareCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,109:1\n1#2:110\n257#3,2:111\n*S KotlinDebug\n*F\n+ 1 GoogleFitShareCard.kt\ncom/heytap/health/dataShare/tipcard/GoogleFitShareCard\n*L\n46#1:111,2\n*E\n"})
/* loaded from: classes10.dex */
public final class GoogleFitShareCard extends tx2 implements TipContract.View, View.OnClickListener {
    public static final int $stable = 8;

    @NotNull
    private final Context mContext;

    @NotNull
    private final TipPresenter mPresenter;

    @NotNull
    private TipUIData mUiData;

    @Nullable
    private View root;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\"\b\u0082\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001cJV\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\n2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0010R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\t\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006,"}, d2 = {"Lcom/heytap/health/dataShare/tipcard/GoogleFitShareCard$TipUIData;", "", "iconResourceId", "", "titleContent", "", "contentTextStr", "mNegativeTextId", "mPositiveTextId", "isShow", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getIconResourceId", "()Ljava/lang/Integer;", "setIconResourceId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTitleContent", "()Ljava/lang/String;", "setTitleContent", "(Ljava/lang/String;)V", "getContentTextStr", "setContentTextStr", "getMNegativeTextId", "setMNegativeTextId", "getMPositiveTextId", "setMPositiveTextId", "()Ljava/lang/Boolean;", "setShow", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/heytap/health/dataShare/tipcard/GoogleFitShareCard$TipUIData;", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipUIData {

        @Nullable
        private String contentTextStr;

        @Nullable
        private Integer iconResourceId;

        @Nullable
        private Boolean isShow;

        @Nullable
        private Integer mNegativeTextId;

        @Nullable
        private Integer mPositiveTextId;

        @Nullable
        private String titleContent;

        public TipUIData() {
            this(null, null, null, null, null, null, 63, null);
        }

        public static /* synthetic */ TipUIData copy$default(TipUIData tipUIData, Integer num, String str, String str2, Integer num2, Integer num3, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                num = tipUIData.iconResourceId;
            }
            if ((i & 2) != 0) {
                str = tipUIData.titleContent;
            }
            if ((i & 4) != 0) {
                str2 = tipUIData.contentTextStr;
            }
            if ((i & 8) != 0) {
                num2 = tipUIData.mNegativeTextId;
            }
            if ((i & 16) != 0) {
                num3 = tipUIData.mPositiveTextId;
            }
            if ((i & 32) != 0) {
                bool = tipUIData.isShow;
            }
            Integer num4 = num3;
            Boolean bool2 = bool;
            return tipUIData.copy(num, str, str2, num2, num4, bool2);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final Integer getIconResourceId() {
            return this.iconResourceId;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getTitleContent() {
            return this.titleContent;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final String getContentTextStr() {
            return this.contentTextStr;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final Integer getMNegativeTextId() {
            return this.mNegativeTextId;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final Integer getMPositiveTextId() {
            return this.mPositiveTextId;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final Boolean getIsShow() {
            return this.isShow;
        }

        @NotNull
        public final TipUIData copy(@Nullable Integer iconResourceId, @Nullable String titleContent, @Nullable String contentTextStr, @Nullable Integer mNegativeTextId, @Nullable Integer mPositiveTextId, @Nullable Boolean isShow) {
            return new TipUIData(iconResourceId, titleContent, contentTextStr, mNegativeTextId, mPositiveTextId, isShow);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TipUIData)) {
                return false;
            }
            TipUIData tipUIData = (TipUIData) other;
            return Intrinsics.areEqual(this.iconResourceId, tipUIData.iconResourceId) && Intrinsics.areEqual(this.titleContent, tipUIData.titleContent) && Intrinsics.areEqual(this.contentTextStr, tipUIData.contentTextStr) && Intrinsics.areEqual(this.mNegativeTextId, tipUIData.mNegativeTextId) && Intrinsics.areEqual(this.mPositiveTextId, tipUIData.mPositiveTextId) && Intrinsics.areEqual(this.isShow, tipUIData.isShow);
        }

        @Nullable
        public final String getContentTextStr() {
            return this.contentTextStr;
        }

        @Nullable
        public final Integer getIconResourceId() {
            return this.iconResourceId;
        }

        @Nullable
        public final Integer getMNegativeTextId() {
            return this.mNegativeTextId;
        }

        @Nullable
        public final Integer getMPositiveTextId() {
            return this.mPositiveTextId;
        }

        @Nullable
        public final String getTitleContent() {
            return this.titleContent;
        }

        public int hashCode() {
            Integer num = this.iconResourceId;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.titleContent;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.contentTextStr;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num2 = this.mNegativeTextId;
            int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.mPositiveTextId;
            int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Boolean bool = this.isShow;
            return iHashCode5 + (bool != null ? bool.hashCode() : 0);
        }

        @Nullable
        public final Boolean isShow() {
            return this.isShow;
        }

        public final void setContentTextStr(@Nullable String str) {
            this.contentTextStr = str;
        }

        public final void setIconResourceId(@Nullable Integer num) {
            this.iconResourceId = num;
        }

        public final void setMNegativeTextId(@Nullable Integer num) {
            this.mNegativeTextId = num;
        }

        public final void setMPositiveTextId(@Nullable Integer num) {
            this.mPositiveTextId = num;
        }

        public final void setShow(@Nullable Boolean bool) {
            this.isShow = bool;
        }

        public final void setTitleContent(@Nullable String str) {
            this.titleContent = str;
        }

        @NotNull
        public String toString() {
            return "TipUIData(iconResourceId=" + this.iconResourceId + ", titleContent=" + this.titleContent + ", contentTextStr=" + this.contentTextStr + ", mNegativeTextId=" + this.mNegativeTextId + ", mPositiveTextId=" + this.mPositiveTextId + ", isShow=" + this.isShow + ")";
        }

        public TipUIData(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Boolean bool) {
            this.iconResourceId = num;
            this.titleContent = str;
            this.contentTextStr = str2;
            this.mNegativeTextId = num2;
            this.mPositiveTextId = num3;
            this.isShow = bool;
        }

        public /* synthetic */ TipUIData(Integer num, String str, String str2, Integer num2, Integer num3, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : num3, (i & 32) != 0 ? null : bool);
        }
    }

    public GoogleFitShareCard(@NotNull Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.mPresenter = new TipPresenter(mContext, this);
        this.mUiData = new TipUIData(null, null, null, null, null, null, 63, null);
    }

    private final void initView(View root, TipUIData uiData) {
        if (root == null) {
            return;
        }
        GoogleFitCardView googleFitCardView = (GoogleFitCardView) root.findViewById(R$id.view_daily_activity_unbind_root);
        TextView textView = (TextView) googleFitCardView.findViewById(R$id.tv_ignore_button);
        TextView textView2 = (TextView) googleFitCardView.findViewById(R$id.tv_go_to_set_google_auth_button);
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
        TextView textView3 = (TextView) googleFitCardView.findViewById(R$id.tv_card_view_title);
        TextView textView4 = (TextView) googleFitCardView.findViewById(R$id.tv_card_view_subtitle);
        ImageView imageView = (ImageView) googleFitCardView.findViewById(R$id.iv_card_view_logo);
        Integer iconResourceId = uiData.getIconResourceId();
        if (iconResourceId != null) {
            imageView.setImageResource(iconResourceId.intValue());
        }
        String titleContent = uiData.getTitleContent();
        if (titleContent != null) {
            textView3.setText(titleContent);
        }
        String contentTextStr = uiData.getContentTextStr();
        if (contentTextStr != null) {
            textView4.setText(contentTextStr);
        }
        Integer mNegativeTextId = uiData.getMNegativeTextId();
        if (mNegativeTextId != null) {
            textView.setText(mNegativeTextId.intValue());
        }
        Integer mPositiveTextId = uiData.getMPositiveTextId();
        if (mPositiveTextId != null) {
            textView2.setText(mPositiveTextId.intValue());
        }
        Boolean boolIsShow = uiData.isShow();
        if (boolIsShow != null) {
            root.setVisibility(boolIsShow.booleanValue() ? 0 : 8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        if (v != null && v.getId() == R$id.tv_ignore_button) {
            this.mPresenter.ignore();
        } else {
            if (v == null || v.getId() != R$id.tv_go_to_set_google_auth_button) {
                return;
            }
            this.mPresenter.authorization(this.mContext);
        }
    }

    @Override // com.oplus.aiunit.vision.tp9
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @NotNull ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewInflate = inflater.inflate(R$layout.health_google_fit_share_layout, container, false);
        this.root = viewInflate;
        initView(viewInflate, this.mUiData);
        View view = this.root;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.View");
        return view;
    }

    @Override // com.oplus.aiunit.vision.tx2
    public void onResume() {
        super.onResume();
        this.mPresenter.refresh();
    }

    @Override // com.heytap.health.dataShare.tipcard.TipContract.View
    public void refreshUI() {
        initView(this.root, this.mUiData);
    }

    @Override // com.heytap.health.dataShare.tipcard.TipContract.View, com.oplus.aiunit.vision.pf1
    public void setPresenter(@Nullable TipContract.Presenter presenter) {
    }

    @Override // com.heytap.health.dataShare.tipcard.TipContract.View
    public void setVisibility(boolean isShow) {
        this.mUiData.setShow(Boolean.valueOf(isShow));
    }

    @Override // com.heytap.health.dataShare.tipcard.TipContract.View
    public void updateContent(int mContentTextId, @NotNull Object... format) {
        Intrinsics.checkNotNullParameter(format, "format");
        this.mUiData.setShow(Boolean.TRUE);
        if (format.length == 0) {
            this.mUiData.setContentTextStr(this.mContext.getString(mContentTextId));
        } else {
            this.mUiData.setContentTextStr(this.mContext.getString(mContentTextId, Arrays.copyOf(format, format.length)));
        }
    }

    @Override // com.heytap.health.dataShare.tipcard.TipContract.View
    public void updateIcon(int mIconResourceId) {
        this.mUiData.setIconResourceId(Integer.valueOf(mIconResourceId));
    }

    @Override // com.heytap.health.dataShare.tipcard.TipContract.View
    public void updateNegative(int mNegativeTextId) {
        this.mUiData.setMNegativeTextId(Integer.valueOf(mNegativeTextId));
    }

    @Override // com.heytap.health.dataShare.tipcard.TipContract.View
    public void updatePositive(int mPositiveTextId) {
        this.mUiData.setMPositiveTextId(Integer.valueOf(mPositiveTextId));
    }

    @Override // com.heytap.health.dataShare.tipcard.TipContract.View
    public void updateTitle(int mContentTextId, @NotNull Object... format) {
        Intrinsics.checkNotNullParameter(format, "format");
        this.mUiData.setShow(Boolean.TRUE);
        if (format.length == 0) {
            this.mUiData.setTitleContent(this.mContext.getString(mContentTextId));
        } else {
            this.mUiData.setTitleContent(this.mContext.getString(mContentTextId, Arrays.copyOf(format, format.length)));
        }
    }
}
