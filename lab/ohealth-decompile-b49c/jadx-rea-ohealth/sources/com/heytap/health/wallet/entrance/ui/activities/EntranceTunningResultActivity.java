package com.heytap.health.wallet.entrance.ui.activities;

import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.airbnb.lottie.LottieAnimationView;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.wallet.entrance.ui.activities.EntranceTunningResultActivity;
import com.heytap.health.wallet.entrance.vmodel.EntranceTunningParamVm;
import com.oplus.aiunit.vision.y1b;
import com.oppo.lib.common.R;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/entrance/tunningParamResult")
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 E2\u00020\u0001:\u0001FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0018\u0010!\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010\u0017R\u0018\u0010#\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0017R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010&R\u0018\u00108\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u00107R\u0018\u0010:\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00102R\u0018\u0010<\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00102R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006G"}, d2 = {"Lcom/heytap/health/wallet/entrance/ui/activities/EntranceTunningResultActivity;", "Lcom/heytap/health/wallet/entrance/ui/activities/EntranceBaseActivity;", "<init>", "()V", "", "ya", "va", "za", "ra", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "onDestroy", "sa", "onBackPressed", "", "oa", "()I", "wa", "Aa", "", "j", "Ljava/lang/String;", "TAG", "k", "Ljava/lang/Integer;", "mTunningType", CmcdData.STREAM_TYPE_LIVE, "mCardName", CmcdData.OBJECT_TYPE_MANIFEST, "mAppCode", "n", "mAid", "o", "mFrom", "Landroidx/constraintlayout/widget/ConstraintLayout;", TtmlNode.TAG_P, "Landroidx/constraintlayout/widget/ConstraintLayout;", "mCstSuccess", "q", "mCstfail", "Lcom/coui/appcompat/button/COUIButton;", "r", "Lcom/coui/appcompat/button/COUIButton;", "mBtnComplete", CmcdData.STREAMING_FORMAT_SS, "mBtnOpenEmptyCard", "Landroid/widget/TextView;", "t", "Landroid/widget/TextView;", "mBtnTunningAgain", "u", "rnRoot", "Lcom/airbnb/lottie/LottieAnimationView;", "Lcom/airbnb/lottie/LottieAnimationView;", "mAnimationView", "w", "mSucessSettingTv", "x", "mSucessSettingDesTv", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "y", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "mToolBar", "Lcom/heytap/health/wallet/entrance/vmodel/EntranceTunningParamVm;", "z", "Lcom/heytap/health/wallet/entrance/vmodel/EntranceTunningParamVm;", "viewModel", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EntranceTunningResultActivity extends EntranceBaseActivity {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "TunningResultABC";

    /* renamed from: k, reason: from kotlin metadata */
    @Autowired(name = "TYPE")
    @JvmField
    @Nullable
    public Integer mTunningType = 0;

    /* renamed from: l, reason: from kotlin metadata */
    @Autowired(name = "cardName")
    @JvmField
    @Nullable
    public String mCardName;

    /* renamed from: m, reason: from kotlin metadata */
    @Autowired(name = "appCode")
    @JvmField
    @Nullable
    public String mAppCode;

    /* renamed from: n, reason: from kotlin metadata */
    @Autowired(name = "aid")
    @JvmField
    @Nullable
    public String mAid;

    /* renamed from: o, reason: from kotlin metadata */
    @Autowired(name = TypedValues.TransitionType.S_FROM)
    @JvmField
    @Nullable
    public String mFrom;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout mCstSuccess;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout mCstfail;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public COUIButton mBtnComplete;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public COUIButton mBtnOpenEmptyCard;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public TextView mBtnTunningAgain;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout rnRoot;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public LottieAnimationView mAnimationView;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public TextView mSucessSettingTv;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public TextView mSucessSettingDesTv;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public COUIToolbar mToolBar;

    /* renamed from: z, reason: from kotlin metadata */
    public EntranceTunningParamVm viewModel;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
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

    private final void va() {
        ViewModelProvider.AndroidViewModelFactory.Companion companion = ViewModelProvider.AndroidViewModelFactory.INSTANCE;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        this.viewModel = (EntranceTunningParamVm) companion.getInstance(application).create(EntranceTunningParamVm.class);
        wa();
        this.mTunningType = Integer.valueOf(getIntent().getIntExtra("TYPE", 1));
        this.mAid = getIntent().getStringExtra("aid");
        this.mCardName = getIntent().getStringExtra("cardName");
        this.mAppCode = getIntent().getStringExtra("appCode");
        this.mFrom = getIntent().getStringExtra(TypedValues.TransitionType.S_FROM);
        y1b.b(this.TAG, "mCardName = " + this.mCardName + ",mAppCode = " + this.mAppCode + ",mAid = " + this.mAid + ",mTunningType = " + this.mTunningType);
    }

    public static final Unit xa(EntranceTunningResultActivity entranceTunningResultActivity, Boolean bool) {
        if (bool.booleanValue()) {
            entranceTunningResultActivity.l();
        } else {
            entranceTunningResultActivity.pa();
        }
        return Unit.INSTANCE;
    }

    private final void ya() {
        COUIToolbar cOUIToolbar = this.mToolBar;
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle("");
        }
        initToolbar(this, this.mToolBar, true);
    }

    private final void za() {
        Integer num = this.mTunningType;
        if (num != null && num.intValue() == 1) {
            ConstraintLayout constraintLayout = this.mCstSuccess;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            ConstraintLayout constraintLayout2 = this.mCstfail;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(8);
            }
            COUIToolbar cOUIToolbar = this.mToolBar;
            if (cOUIToolbar != null) {
                cOUIToolbar.setVisibility(4);
            }
        } else if (num != null && num.intValue() == 2) {
            ConstraintLayout constraintLayout3 = this.mCstSuccess;
            if (constraintLayout3 != null) {
                constraintLayout3.setVisibility(8);
            }
            ConstraintLayout constraintLayout4 = this.mCstfail;
            if (constraintLayout4 != null) {
                constraintLayout4.setVisibility(0);
            }
            COUIToolbar cOUIToolbar2 = this.mToolBar;
            if (cOUIToolbar2 != null) {
                cOUIToolbar2.setVisibility(0);
            }
        }
        if (StringsKt.equals$default(this.mFrom, "restoreTunning", false, 2, null)) {
            TextView textView = this.mSucessSettingTv;
            if (textView != null) {
                textView.setText(R.string.entrance_tunning_restore_success_hint);
            }
            TextView textView2 = this.mSucessSettingDesTv;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView3 = this.mSucessSettingTv;
        if (textView3 != null) {
            textView3.setText(R.string.entrance_tunning_success_hint);
        }
        TextView textView4 = this.mSucessSettingDesTv;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
    }

    public final void Aa() {
        Bundle bundle = new Bundle();
        bundle.putString("aid", this.mAid);
        bundle.putString("cardName", this.mCardName);
        bundle.putString("appCode", this.mAppCode);
        bundle.putString("KEY_ACTION", "key_edit");
        Intent intent = new Intent(this, (Class<?>) CardDetailActivity.class);
        intent.putExtras(bundle);
        startActivity(intent);
        finish();
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity, com.heytap.health.wallet.NfcBaseActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity
    public int oa() {
        return R.layout.activity_entrance_tunning_param_result;
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Integer num = this.mTunningType;
        if (num != null && num.intValue() == 1) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        Integer numValueOf = v != null ? Integer.valueOf(v.getId()) : null;
        int i = R.id.btn_complete;
        if (numValueOf != null && numValueOf.intValue() == i) {
            Aa();
            return;
        }
        int i2 = R.id.tv_tunning_again;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            Aa();
            return;
        }
        int i3 = R.id.btn_go_open;
        if (numValueOf != null && numValueOf.intValue() == i3) {
            finish();
        }
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity
    public void ra() {
        this.mCstSuccess = (ConstraintLayout) findViewById(R.id.cst_layout_tunning_success);
        this.mSucessSettingTv = (TextView) findViewById(R.id.tv_hint);
        this.mSucessSettingDesTv = (TextView) findViewById(R.id.tv_hint_des);
        this.mCstfail = (ConstraintLayout) findViewById(R.id.cst_layout_tunning_fail);
        this.mBtnComplete = (COUIButton) findViewById(R.id.btn_complete);
        this.mBtnOpenEmptyCard = (COUIButton) findViewById(R.id.btn_go_open);
        this.mBtnTunningAgain = (TextView) findViewById(R.id.tv_tunning_again);
        this.rnRoot = (ConstraintLayout) findViewById(R.id.rnRoot);
        this.mAnimationView = (LottieAnimationView) findViewById(R.id.lottie_logo);
        this.mToolBar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        ya();
        va();
        za();
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity
    public void sa() {
        ta(this.mBtnComplete);
        ta(this.mBtnOpenEmptyCard);
        ta(this.mBtnTunningAgain);
    }

    public final void wa() {
        EntranceTunningParamVm entranceTunningParamVm = this.viewModel;
        if (entranceTunningParamVm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            entranceTunningParamVm = null;
        }
        entranceTunningParamVm.C().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.py6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EntranceTunningResultActivity.xa(this.i, (Boolean) obj);
            }
        }));
    }
}
