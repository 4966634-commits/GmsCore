package com.heytap.health.wallet.entrance.ui.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.wallet.entrance.ui.activities.EntranceTunningParamActivity;
import com.heytap.health.wallet.entrance.ui.activities.EntranceTunningParamDialog;
import com.heytap.health.wallet.entrance.vmodel.EntranceTunningParamVm;
import com.heytap.health.wallet.model.response.ErrorResponse;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jin;
import com.oplus.aiunit.vision.y1b;
import com.oppo.lib.common.R;
import java.util.Arrays;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/entrance/tunningParam")
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0011\u0010\u0004J\u001f\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004R\u001c\u0010'\u001a\n $*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010*R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010*R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010H\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001b\u0010N\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010GR\u0018\u0010Q\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bP\u0010&R\u0018\u0010S\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bR\u0010&R\u0018\u0010U\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bT\u0010&¨\u0006V"}, d2 = {"Lcom/heytap/health/wallet/entrance/ui/activities/EntranceTunningParamActivity;", "Lcom/heytap/health/wallet/entrance/ui/activities/EntranceBaseActivity;", "Lcom/heytap/health/wallet/entrance/ui/activities/EntranceTunningParamDialog$a;", "<init>", "()V", "", "Ba", "Ma", "Ca", "ra", "", "oa", "()I", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "sa", "currentIndex", "", "isWorkSuc", "t3", "(IZ)V", "isNeedReset", "Qa", "(Z)V", "Oa", "Pa", "La", "Da", "Na", "Sa", "Ka", "Ja", "Ra", "", "kotlin.jvm.PlatformType", "j", "Ljava/lang/String;", "tag", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "mTvTunningCardName", CmcdData.STREAM_TYPE_LIVE, "mTvTunningTitleHint", CmcdData.OBJECT_TYPE_MANIFEST, "mTvSubTitleHint", "Lcom/coui/appcompat/button/COUIButton;", "n", "Lcom/coui/appcompat/button/COUIButton;", "mBtnStartTunning", "o", "mBtnRestoreTunning", "Landroidx/constraintlayout/widget/ConstraintLayout;", TtmlNode.TAG_P, "Landroidx/constraintlayout/widget/ConstraintLayout;", "rnRoot", "Landroidx/core/widget/NestedScrollView;", "q", "Landroidx/core/widget/NestedScrollView;", "scrollView", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "r", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "toolbar", "Lcom/heytap/health/wallet/entrance/ui/activities/EntranceTunningParamDialog;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/wallet/entrance/ui/activities/EntranceTunningParamDialog;", "mTunningParamDialog", "t", "I", "mCurrentIndex", "Lcom/heytap/health/wallet/entrance/vmodel/EntranceTunningParamVm;", "u", "Lkotlin/Lazy;", "Aa", "()Lcom/heytap/health/wallet/entrance/vmodel/EntranceTunningParamVm;", "viewModel", "mSumIndex", "w", "mCardName", "x", "mAppCode", "y", "mAid", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEntranceTunningParamActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntranceTunningParamActivity.kt\ncom/heytap/health/wallet/entrance/ui/activities/EntranceTunningParamActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,266:1\n256#2,2:267\n256#2,2:269\n256#2,2:271\n256#2,2:273\n256#2,2:275\n256#2,2:277\n256#2,2:279\n256#2,2:281\n256#2,2:283\n256#2,2:285\n*S KotlinDebug\n*F\n+ 1 EntranceTunningParamActivity.kt\ncom/heytap/health/wallet/entrance/ui/activities/EntranceTunningParamActivity\n*L\n92#1:267,2\n93#1:269,2\n218#1:271,2\n219#1:273,2\n222#1:275,2\n223#1:277,2\n258#1:279,2\n259#1:281,2\n263#1:283,2\n264#1:285,2\n*E\n"})
/* loaded from: classes10.dex */
public final class EntranceTunningParamActivity extends EntranceBaseActivity implements EntranceTunningParamDialog.a {

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public TextView mTvTunningCardName;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public TextView mTvTunningTitleHint;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public TextView mTvSubTitleHint;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public COUIButton mBtnStartTunning;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public TextView mBtnRestoreTunning;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout rnRoot;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public NestedScrollView scrollView;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public COUIToolbar toolbar;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public EntranceTunningParamDialog mTunningParamDialog;

    /* renamed from: w, reason: from kotlin metadata */
    @Autowired(name = "cardName")
    @JvmField
    @Nullable
    public String mCardName;

    /* renamed from: x, reason: from kotlin metadata */
    @Autowired(name = "appCode")
    @JvmField
    @Nullable
    public String mAppCode;

    /* renamed from: y, reason: from kotlin metadata */
    @Autowired(name = "aid")
    @JvmField
    @Nullable
    public String mAid;

    /* renamed from: j, reason: from kotlin metadata */
    public final String tag = EntranceTunningParamActivity.class.getSimpleName();

    /* renamed from: t, reason: from kotlin metadata */
    public int mCurrentIndex = 5;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.iy6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EntranceTunningParamActivity.Ta(this.i);
        }
    });

    /* renamed from: v, reason: from kotlin metadata */
    public int mSumIndex = 3;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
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

    private final void Ba() {
        this.mAid = getIntent().getStringExtra("aid");
        this.mCardName = getIntent().getStringExtra("cardName");
        String stringExtra = getIntent().getStringExtra("appCode");
        this.mAppCode = stringExtra;
        y1b.b(this.tag, "mCardName = " + this.mCardName + ", mAppCode = " + stringExtra + ", mAid = " + this.mAid);
        Ca();
        Aa().y(this.mAid, this.mAppCode);
    }

    private final void Ca() {
        Da();
    }

    public static final Unit Ea(EntranceTunningParamActivity entranceTunningParamActivity, Boolean bool) {
        y1b.b(entranceTunningParamActivity.tag, "observeIndexData setIndexSuccess = " + bool);
        if (bool.booleanValue()) {
            entranceTunningParamActivity.Ka();
        } else {
            entranceTunningParamActivity.Ja();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Fa(EntranceTunningParamActivity entranceTunningParamActivity, Boolean bool) {
        y1b.b(entranceTunningParamActivity.tag, "observeIndexData setIndexSuccess = " + bool);
        if (bool.booleanValue()) {
            entranceTunningParamActivity.Sa();
        } else {
            entranceTunningParamActivity.Ra();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ga(EntranceTunningParamActivity entranceTunningParamActivity, Boolean bool) {
        y1b.b(entranceTunningParamActivity.tag, "observeIndexData isLoading = " + bool);
        if (bool.booleanValue()) {
            entranceTunningParamActivity.l();
        } else {
            entranceTunningParamActivity.pa();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ha(EntranceTunningParamActivity entranceTunningParamActivity, ErrorResponse errorResponse) {
        String message;
        if (errorResponse == null || (message = errorResponse.getMessage()) == null || message.length() == 0) {
            return Unit.INSTANCE;
        }
        String message2 = errorResponse.getMessage();
        String message3 = errorResponse.getMessage();
        if (Intrinsics.areEqual(message3, entranceTunningParamActivity.Aa().getSendToWatchError())) {
            message2 = entranceTunningParamActivity.getString(R.string.wallet_common_send_fail);
        } else if (Intrinsics.areEqual(message3, entranceTunningParamActivity.Aa().getGetFromWatchError())) {
            message2 = entranceTunningParamActivity.getString(R.string.wallet_common_get_fail);
        }
        jin.f(jf8.a()).o(jf8.a(), message2);
        entranceTunningParamActivity.Aa().x();
        entranceTunningParamActivity.finish();
        return Unit.INSTANCE;
    }

    public static final Unit Ia(EntranceTunningParamActivity entranceTunningParamActivity, Integer num) {
        y1b.b(entranceTunningParamActivity.tag, "observeIndexData sumIndex = " + num);
        Intrinsics.checkNotNull(num);
        entranceTunningParamActivity.mSumIndex = num.intValue();
        return Unit.INSTANCE;
    }

    private final void Ma() {
        COUIToolbar cOUIToolbar = this.toolbar;
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle("");
        }
        initToolbar(this, this.toolbar, true);
    }

    public static final EntranceTunningParamVm Ta(EntranceTunningParamActivity entranceTunningParamActivity) {
        return (EntranceTunningParamVm) new ViewModelProvider(entranceTunningParamActivity).get(EntranceTunningParamVm.class);
    }

    public final EntranceTunningParamVm Aa() {
        return (EntranceTunningParamVm) this.viewModel.getValue();
    }

    public final void Da() {
        Aa().D().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.jy6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EntranceTunningParamActivity.Ea(this.i, (Boolean) obj);
            }
        }));
        Aa().F().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.ky6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EntranceTunningParamActivity.Fa(this.i, (Boolean) obj);
            }
        }));
        Aa().C().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.ly6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EntranceTunningParamActivity.Ga(this.i, (Boolean) obj);
            }
        }));
        Aa().z().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.my6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EntranceTunningParamActivity.Ha(this.i, (ErrorResponse) obj);
            }
        }));
        Aa().G().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.ny6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EntranceTunningParamActivity.Ia(this.i, (Integer) obj);
            }
        }));
    }

    public final void Ja() {
        COUIButton cOUIButton = this.mBtnStartTunning;
        if (cOUIButton != null) {
            cOUIButton.setVisibility(0);
        }
        TextView textView = this.mBtnRestoreTunning;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    public final void Ka() {
        Bundle bundle = new Bundle();
        bundle.putInt("TYPE", 1);
        bundle.putString(TypedValues.TransitionType.S_FROM, "restoreTunning");
        bundle.putString("cardName", this.mCardName);
        bundle.putString("aid", this.mAid);
        bundle.putString("appCode", this.mAppCode);
        Intent intent = new Intent(this, (Class<?>) EntranceTunningResultActivity.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public final void La() {
        y1b.b(this.tag, "Enter restoreTunningCard");
        Aa().H(this.mAid, this.mAppCode, 0);
    }

    public final void Na() {
        TextView textView = this.mTvTunningCardName;
        if (textView != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getString(R.string.entrance_swip_card_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{this.mCardName}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
    }

    public final void Oa() {
        Pa();
    }

    public final void Pa() {
        EntranceTunningParamActivity entranceTunningParamActivity;
        EntranceTunningParamDialog entranceTunningParamDialog = this.mTunningParamDialog;
        if (entranceTunningParamDialog == null) {
            entranceTunningParamActivity = this;
            entranceTunningParamActivity.mTunningParamDialog = new EntranceTunningParamDialog(entranceTunningParamActivity, this.mAppCode, this.mAid, this, this.mSumIndex, Aa());
        } else {
            entranceTunningParamActivity = this;
            if (entranceTunningParamDialog != null) {
                entranceTunningParamDialog.p(0);
            }
        }
        EntranceTunningParamDialog entranceTunningParamDialog2 = entranceTunningParamActivity.mTunningParamDialog;
        if (entranceTunningParamDialog2 != null) {
            entranceTunningParamDialog2.show();
        }
        COUIButton cOUIButton = entranceTunningParamActivity.mBtnStartTunning;
        if (cOUIButton != null) {
            cOUIButton.setVisibility(8);
        }
        TextView textView = entranceTunningParamActivity.mBtnRestoreTunning;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public final void Qa(boolean isNeedReset) {
        if (isNeedReset) {
            COUIButton cOUIButton = this.mBtnStartTunning;
            if (cOUIButton != null) {
                cOUIButton.setVisibility(0);
            }
            TextView textView = this.mBtnRestoreTunning;
            if (textView != null) {
                textView.setVisibility(0);
                return;
            }
            return;
        }
        COUIButton cOUIButton2 = this.mBtnStartTunning;
        if (cOUIButton2 != null) {
            cOUIButton2.setVisibility(8);
        }
        TextView textView2 = this.mBtnRestoreTunning;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public final void Ra() {
        COUIButton cOUIButton = this.mBtnStartTunning;
        if (cOUIButton != null) {
            cOUIButton.setVisibility(0);
        }
        TextView textView = this.mBtnRestoreTunning;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    public final void Sa() {
        Bundle bundle = new Bundle();
        bundle.putInt("TYPE", 1);
        bundle.putString(TypedValues.TransitionType.S_FROM, "startTunning");
        bundle.putString("appCode", this.mAppCode);
        bundle.putString("cardName", this.mCardName);
        bundle.putString("aid", this.mAid);
        Intent intent = new Intent(this, (Class<?>) EntranceTunningResultActivity.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity, com.heytap.health.wallet.NfcBaseActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity
    public int oa() {
        return R.layout.activity_entrance_tunning_param;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        if (Intrinsics.areEqual(v, this.mBtnStartTunning)) {
            Oa();
        } else if (Intrinsics.areEqual(v, this.mBtnRestoreTunning)) {
            La();
        }
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity
    public void ra() {
        this.mTvTunningCardName = (TextView) findViewById(R.id.tv_entrance_card_name);
        this.mBtnStartTunning = (COUIButton) findViewById(R.id.btn_start_tunning);
        this.mBtnRestoreTunning = (TextView) findViewById(R.id.btn_restore_tunning);
        this.mTvTunningTitleHint = (TextView) findViewById(R.id.tv_title_hint);
        this.mTvSubTitleHint = (TextView) findViewById(R.id.tv_subtitle_describe_hint);
        this.rnRoot = (ConstraintLayout) findViewById(R.id.rnRoot);
        this.scrollView = (NestedScrollView) findViewById(R.id.scrollView);
        this.toolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        Ma();
        Ba();
        Na();
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity
    public void sa() {
        ta(this.mBtnStartTunning);
        ta(this.mBtnRestoreTunning);
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceTunningParamDialog.a
    public void t3(int currentIndex, boolean isWorkSuc) {
        y1b.b(this.tag, "onBackTunningParam currentIndex = " + currentIndex + ",isWorkSuc = " + isWorkSuc);
        this.mCurrentIndex = currentIndex;
        if (isWorkSuc) {
            Sa();
            return;
        }
        if (currentIndex < this.mSumIndex) {
            Qa(false);
            EntranceTunningParamDialog entranceTunningParamDialog = this.mTunningParamDialog;
            if (entranceTunningParamDialog != null) {
                entranceTunningParamDialog.show();
            }
            EntranceTunningParamDialog entranceTunningParamDialog2 = this.mTunningParamDialog;
            if (entranceTunningParamDialog2 != null) {
                entranceTunningParamDialog2.p(this.mCurrentIndex);
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("TYPE", 2);
        bundle.putString("appCode", "whitedoor");
        bundle.putString(TypedValues.TransitionType.S_FROM, null);
        bundle.putString("cardName", this.mCardName);
        bundle.putString("aid", this.mAid);
        Intent intent = new Intent(this, (Class<?>) EntranceTunningResultActivity.class);
        intent.putExtras(bundle);
        startActivity(intent);
        Qa(true);
        Aa().K(this.mAid, this.mAppCode, 0);
    }
}
