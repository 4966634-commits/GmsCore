package com.heytap.health.cervical_vertebra.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.model.cervicalspine.CervicalSpineAction;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.cervical_vertebra.R$id;
import com.heytap.health.cervical_vertebra.R$layout;
import com.heytap.health.cervical_vertebra.R$string;
import com.heytap.health.cervical_vertebra.ui.MobilityResultsActivity;
import com.heytap.health.cervical_vertebra.viewmodel.HandsetStateViewModel;
import com.heytap.health.cervical_vertebra.viewmodel.MobilityIntroViewModel;
import com.heytap.health.cervical_vertebra.viewmodel.MobilityResultViewModel;
import com.oplus.aiunit.vision.acc;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wbc;
import com.oplus.aiunit.vision.wrc;
import java.util.Arrays;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/cervicalVertebra/CervicalVertebraMobilityResultsActivity")
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 12\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/MobilityResultsActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initToolbar", "initView", "Aa", "ya", "wa", "va", "xa", "Ca", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Lcom/oplus/aiunit/vision/acc;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/acc;", "symmetryCard", "Lcom/oplus/aiunit/vision/wbc;", "j", "Lcom/oplus/aiunit/vision/wbc;", "anglesCard", "Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityResultViewModel;", "k", "Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityResultViewModel;", "evaluateViewModel", "Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityIntroViewModel;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityIntroViewModel;", "downloadViewModel", "Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", "handsetStateVM", "Lcom/coui/appcompat/progressbar/COUIInstallLoadProgress;", "n", "Lcom/coui/appcompat/progressbar/COUIInstallLoadProgress;", "progressBar", "", "o", "Z", "gotoNextPage", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class MobilityResultsActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    public acc symmetryCard;

    /* renamed from: j, reason: from kotlin metadata */
    public wbc anglesCard;

    /* renamed from: k, reason: from kotlin metadata */
    public MobilityResultViewModel evaluateViewModel;

    /* renamed from: l, reason: from kotlin metadata */
    public MobilityIntroViewModel downloadViewModel;

    /* renamed from: m, reason: from kotlin metadata */
    public HandsetStateViewModel handsetStateVM;

    /* renamed from: n, reason: from kotlin metadata */
    public COUIInstallLoadProgress progressBar;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean gotoNextPage;

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/heytap/health/cervical_vertebra/ui/MobilityResultsActivity$b", "Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityIntroViewModel$b;", "", "onComplete", "()V", "", "fileName", "", "throwable", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/Throwable;)V", "", "progress", "onProgress", "(F)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements MobilityIntroViewModel.b {
        public b() {
        }

        public static final void c(MobilityResultsActivity mobilityResultsActivity) {
            COUIInstallLoadProgress cOUIInstallLoadProgress = mobilityResultsActivity.progressBar;
            COUIInstallLoadProgress cOUIInstallLoadProgress2 = null;
            if (cOUIInstallLoadProgress == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                cOUIInstallLoadProgress = null;
            }
            cOUIInstallLoadProgress.setState(3);
            COUIInstallLoadProgress cOUIInstallLoadProgress3 = mobilityResultsActivity.progressBar;
            if (cOUIInstallLoadProgress3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            } else {
                cOUIInstallLoadProgress2 = cOUIInstallLoadProgress3;
            }
            cOUIInstallLoadProgress2.setText(mobilityResultsActivity.getString(R$string.health_cervical_vertebra_start));
            mobilityResultsActivity.wa();
        }

        @Override // com.heytap.health.cervical_vertebra.viewmodel.MobilityIntroViewModel.b
        public void a(String fileName, Throwable throwable) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.h("MobilityResultsActivity", "颈椎健康活动度资源下载失败。 throwable: ", throwable);
            MobilityResultsActivity.this.gotoNextPage = false;
            final MobilityResultsActivity mobilityResultsActivity = MobilityResultsActivity.this;
            mobilityResultsActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.dcc
                @Override // java.lang.Runnable
                public final void run() {
                    MobilityResultsActivity.b.c(mobilityResultsActivity);
                }
            });
        }

        @Override // com.heytap.health.cervical_vertebra.viewmodel.MobilityIntroViewModel.b
        public void onComplete() {
            if (MobilityResultsActivity.this.gotoNextPage) {
                COUIInstallLoadProgress cOUIInstallLoadProgress = MobilityResultsActivity.this.progressBar;
                if (cOUIInstallLoadProgress == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    cOUIInstallLoadProgress = null;
                }
                cOUIInstallLoadProgress.setText(MobilityResultsActivity.this.getString(R$string.health_cervical_vertebra_again));
                MobilityResultsActivity.this.Ca();
            }
        }

        @Override // com.heytap.health.cervical_vertebra.viewmodel.MobilityIntroViewModel.b
        public void onProgress(float progress) {
            if (MobilityResultsActivity.this.gotoNextPage) {
                int iRoundToInt = MathKt.roundToInt(progress);
                COUIInstallLoadProgress cOUIInstallLoadProgress = MobilityResultsActivity.this.progressBar;
                COUIInstallLoadProgress cOUIInstallLoadProgress2 = null;
                if (cOUIInstallLoadProgress == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    cOUIInstallLoadProgress = null;
                }
                cOUIInstallLoadProgress.setProgress(iRoundToInt);
                COUIInstallLoadProgress cOUIInstallLoadProgress3 = MobilityResultsActivity.this.progressBar;
                if (cOUIInstallLoadProgress3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                } else {
                    cOUIInstallLoadProgress2 = cOUIInstallLoadProgress3;
                }
                cOUIInstallLoadProgress2.setText(iRoundToInt + "%");
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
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

    private final void Aa() {
        MobilityResultViewModel mobilityResultViewModel = (MobilityResultViewModel) ViewModelProviders.of(this).get(MobilityResultViewModel.class);
        this.evaluateViewModel = mobilityResultViewModel;
        HandsetStateViewModel handsetStateViewModel = null;
        if (mobilityResultViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("evaluateViewModel");
            mobilityResultViewModel = null;
        }
        mobilityResultViewModel.s().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.ccc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MobilityResultsActivity.Ba(this.i, (CervicalSpineAction) obj);
            }
        }));
        MobilityIntroViewModel mobilityIntroViewModel = (MobilityIntroViewModel) ViewModelProviders.of(this).get(MobilityIntroViewModel.class);
        this.downloadViewModel = mobilityIntroViewModel;
        if (mobilityIntroViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadViewModel");
            mobilityIntroViewModel = null;
        }
        mobilityIntroViewModel.s(new b());
        MobilityIntroViewModel mobilityIntroViewModel2 = this.downloadViewModel;
        if (mobilityIntroViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadViewModel");
            mobilityIntroViewModel2 = null;
        }
        mobilityIntroViewModel2.x();
        HandsetStateViewModel handsetStateViewModel2 = (HandsetStateViewModel) ViewModelProviders.of(this).get(HandsetStateViewModel.class);
        this.handsetStateVM = handsetStateViewModel2;
        if (handsetStateViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handsetStateVM");
        } else {
            handsetStateViewModel = handsetStateViewModel2;
        }
        handsetStateViewModel.C();
    }

    public static final Unit Ba(MobilityResultsActivity mobilityResultsActivity, CervicalSpineAction cervicalSpineAction) {
        if (cervicalSpineAction != null) {
            f2b.c("MobilityResultsActivity", "evaluateViewModel.evaluateData： " + cervicalSpineAction);
            cervicalSpineAction.getDetectTypeList().size();
            acc accVar = mobilityResultsActivity.symmetryCard;
            wbc wbcVar = null;
            if (accVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("symmetryCard");
                accVar = null;
            }
            accVar.q(cervicalSpineAction);
            wbc wbcVar2 = mobilityResultsActivity.anglesCard;
            if (wbcVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("anglesCard");
            } else {
                wbcVar = wbcVar2;
            }
            wbcVar.n(cervicalSpineAction.getDetectTypeList());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ca() {
        u1.c().a("/cervicalVertebra/CervicalVertebraMobilityEvaluateActivity").withString("pageFrom", "/cervicalVertebra/CervicalVertebraMobilityResultsActivity").navigation();
    }

    private final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.toolbar_mobility_result);
        cOUIToolbar.setTitle(getString(R$string.health_cervical_vertebra_mobility_evaluate));
        initToolbar(cOUIToolbar, true);
    }

    private final void initView() {
        View viewFindViewById = findViewById(R$id.btn_cervical_mobility_again);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.progressBar = (COUIInstallLoadProgress) viewFindViewById;
        findViewById(R$id.view_cervical_mobility_again_mask).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bcc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MobilityResultsActivity.za(this.i, view);
            }
        });
        this.symmetryCard = new acc();
        this.anglesCard = new wbc();
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_mobility_result_container);
        LayoutInflater layoutInflater = getLayoutInflater();
        acc accVar = this.symmetryCard;
        wbc wbcVar = null;
        if (accVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("symmetryCard");
            accVar = null;
        }
        View viewInflate = layoutInflater.inflate(accVar.e(), linearLayout);
        acc accVar2 = this.symmetryCard;
        if (accVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("symmetryCard");
            accVar2 = null;
        }
        Intrinsics.checkNotNull(viewInflate);
        accVar2.k(this, viewInflate);
        LayoutInflater layoutInflater2 = getLayoutInflater();
        wbc wbcVar2 = this.anglesCard;
        if (wbcVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anglesCard");
            wbcVar2 = null;
        }
        View viewInflate2 = layoutInflater2.inflate(wbcVar2.e(), linearLayout);
        wbc wbcVar3 = this.anglesCard;
        if (wbcVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anglesCard");
        } else {
            wbcVar = wbcVar3;
        }
        Intrinsics.checkNotNull(viewInflate2);
        wbcVar.k(this, viewInflate2);
        Aa();
    }

    private final void va() {
        MobilityIntroViewModel mobilityIntroViewModel = this.downloadViewModel;
        MobilityIntroViewModel mobilityIntroViewModel2 = null;
        if (mobilityIntroViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadViewModel");
            mobilityIntroViewModel = null;
        }
        if (mobilityIntroViewModel.getVideosCached()) {
            Ca();
            return;
        }
        if (!wrc.d(this)) {
            xa();
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(R$string.health_cervical_vertebra_intro_dialog_traffic_tip);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        MobilityIntroViewModel mobilityIntroViewModel3 = this.downloadViewModel;
        if (mobilityIntroViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadViewModel");
        } else {
            mobilityIntroViewModel2 = mobilityIntroViewModel3;
        }
        Intrinsics.checkNotNullExpressionValue(String.format(string, Arrays.copyOf(new Object[]{Float.valueOf(mobilityIntroViewModel2.getDownloadSize() / 1024)}, 1)), "format(...)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wa() {
        Toast.makeText(getApplicationContext(), getString(com.heytap.health.base.R$string.lib_base_download_fail_retry), 0).show();
    }

    private final void xa() {
        if (this.gotoNextPage) {
            return;
        }
        MobilityIntroViewModel mobilityIntroViewModel = this.downloadViewModel;
        COUIInstallLoadProgress cOUIInstallLoadProgress = null;
        if (mobilityIntroViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadViewModel");
            mobilityIntroViewModel = null;
        }
        mobilityIntroViewModel.z();
        COUIInstallLoadProgress cOUIInstallLoadProgress2 = this.progressBar;
        if (cOUIInstallLoadProgress2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        } else {
            cOUIInstallLoadProgress = cOUIInstallLoadProgress2;
        }
        cOUIInstallLoadProgress.performClick();
        this.gotoNextPage = true;
        Toast.makeText(getApplicationContext(), getString(R$string.health_cervical_vertebra_download_video_toast), 0).show();
    }

    private final void ya() {
        long longExtra = -1;
        try {
            longExtra = getIntent().getLongExtra("start_time", -1L);
        } catch (Exception unused) {
        }
        MobilityResultViewModel mobilityResultViewModel = null;
        if (longExtra >= 0) {
            MobilityResultViewModel mobilityResultViewModel2 = this.evaluateViewModel;
            if (mobilityResultViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("evaluateViewModel");
            } else {
                mobilityResultViewModel = mobilityResultViewModel2;
            }
            mobilityResultViewModel.p(longExtra);
            return;
        }
        CervicalSpineAction cervicalSpineAction = (CervicalSpineAction) getIntent().getParcelableExtra("evaluate_data");
        f2b.c("MobilityResultsActivity", "data from Evaluate Activity: " + cervicalSpineAction);
        MobilityResultViewModel mobilityResultViewModel3 = this.evaluateViewModel;
        if (mobilityResultViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("evaluateViewModel");
        } else {
            mobilityResultViewModel = mobilityResultViewModel3;
        }
        mobilityResultViewModel.s().postValue(cervicalSpineAction);
    }

    public static final void za(MobilityResultsActivity mobilityResultsActivity, View view) {
        HandsetStateViewModel handsetStateViewModel = mobilityResultsActivity.handsetStateVM;
        if (handsetStateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handsetStateVM");
            handsetStateViewModel = null;
        }
        if (handsetStateViewModel.s(true)) {
            mobilityResultsActivity.va();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_cervical_vertebra_activity_mobility_result);
        initToolbar();
        initView();
        ya();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        ya();
    }
}
