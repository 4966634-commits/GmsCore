package com.heytap.health.cervical_vertebra.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.cervical_vertebra.R$layout;
import com.heytap.health.cervical_vertebra.R$string;
import com.heytap.health.cervical_vertebra.card.MobilityIntroActionsCard;
import com.heytap.health.cervical_vertebra.ui.MobilityIntroActivity;
import com.heytap.health.cervical_vertebra.viewmodel.HandsetStateViewModel;
import com.heytap.health.cervical_vertebra.viewmodel.MobilityIntroViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vbc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/cervicalVertebra/CervicalVertebraMobilityIntroActivity")
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/MobilityIntroActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initToolbar", "initView", "Aa", "ya", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "isFullScreen", "()Z", "allowViewSizeControl", "onDestroy", "wa", "va", "xa", "Ba", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityIntroViewModel;", "j", "Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityIntroViewModel;", "viewModel", "Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", "k", "Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", "handsetStateVM", "Lcom/coui/appcompat/progressbar/COUIInstallLoadProgress;", CmcdData.STREAM_TYPE_LIVE, "Lcom/coui/appcompat/progressbar/COUIInstallLoadProgress;", "progressBar", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "gotoNextPage", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class MobilityIntroActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "MobilityIntroActivity";

    /* renamed from: j, reason: from kotlin metadata */
    public MobilityIntroViewModel viewModel;

    /* renamed from: k, reason: from kotlin metadata */
    public HandsetStateViewModel handsetStateVM;

    /* renamed from: l, reason: from kotlin metadata */
    public COUIInstallLoadProgress progressBar;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean gotoNextPage;

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/heytap/health/cervical_vertebra/ui/MobilityIntroActivity$a", "Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityIntroViewModel$b;", "", "onComplete", "()V", "", "fileName", "", "throwable", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/Throwable;)V", "", "progress", "onProgress", "(F)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements MobilityIntroViewModel.b {
        public a() {
        }

        public static final void c(MobilityIntroActivity mobilityIntroActivity) {
            COUIInstallLoadProgress cOUIInstallLoadProgress = mobilityIntroActivity.progressBar;
            COUIInstallLoadProgress cOUIInstallLoadProgress2 = null;
            if (cOUIInstallLoadProgress == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                cOUIInstallLoadProgress = null;
            }
            cOUIInstallLoadProgress.setState(3);
            COUIInstallLoadProgress cOUIInstallLoadProgress3 = mobilityIntroActivity.progressBar;
            if (cOUIInstallLoadProgress3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            } else {
                cOUIInstallLoadProgress2 = cOUIInstallLoadProgress3;
            }
            cOUIInstallLoadProgress2.setText(mobilityIntroActivity.getString(R$string.health_cervical_vertebra_start));
            mobilityIntroActivity.wa();
        }

        @Override // com.heytap.health.cervical_vertebra.viewmodel.MobilityIntroViewModel.b
        public void a(String fileName, Throwable throwable) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.h(MobilityIntroActivity.this.TAG, "颈椎健康活动度资源下载失败。 throwable: ", throwable);
            pqc.c().a("moduleid", 1).a("position1", fileName).c("position2", throwable.toString());
            MobilityIntroActivity.this.gotoNextPage = false;
            final MobilityIntroActivity mobilityIntroActivity = MobilityIntroActivity.this;
            mobilityIntroActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ubc
                @Override // java.lang.Runnable
                public final void run() {
                    MobilityIntroActivity.a.c(mobilityIntroActivity);
                }
            });
        }

        @Override // com.heytap.health.cervical_vertebra.viewmodel.MobilityIntroViewModel.b
        public void onComplete() {
            if (MobilityIntroActivity.this.gotoNextPage) {
                COUIInstallLoadProgress cOUIInstallLoadProgress = MobilityIntroActivity.this.progressBar;
                COUIInstallLoadProgress cOUIInstallLoadProgress2 = null;
                if (cOUIInstallLoadProgress == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    cOUIInstallLoadProgress = null;
                }
                COUIInstallLoadProgress cOUIInstallLoadProgress3 = MobilityIntroActivity.this.progressBar;
                if (cOUIInstallLoadProgress3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    cOUIInstallLoadProgress3 = null;
                }
                cOUIInstallLoadProgress.setProgress(cOUIInstallLoadProgress3.getMax());
                COUIInstallLoadProgress cOUIInstallLoadProgress4 = MobilityIntroActivity.this.progressBar;
                if (cOUIInstallLoadProgress4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                } else {
                    cOUIInstallLoadProgress2 = cOUIInstallLoadProgress4;
                }
                cOUIInstallLoadProgress2.setText(MobilityIntroActivity.this.getString(R$string.health_cervical_vertebra_start));
                MobilityIntroActivity.this.Ba();
            }
        }

        @Override // com.heytap.health.cervical_vertebra.viewmodel.MobilityIntroViewModel.b
        public void onProgress(float progress) {
            if (MobilityIntroActivity.this.gotoNextPage) {
                int iRoundToInt = MathKt.roundToInt(progress);
                COUIInstallLoadProgress cOUIInstallLoadProgress = MobilityIntroActivity.this.progressBar;
                COUIInstallLoadProgress cOUIInstallLoadProgress2 = null;
                if (cOUIInstallLoadProgress == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    cOUIInstallLoadProgress = null;
                }
                cOUIInstallLoadProgress.setProgress(iRoundToInt);
                COUIInstallLoadProgress cOUIInstallLoadProgress3 = MobilityIntroActivity.this.progressBar;
                if (cOUIInstallLoadProgress3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                } else {
                    cOUIInstallLoadProgress2 = cOUIInstallLoadProgress3;
                }
                cOUIInstallLoadProgress2.setText(iRoundToInt + "%");
            }
        }
    }

    private final void Aa() {
        this.viewModel = (MobilityIntroViewModel) ViewModelProviders.of(this).get(MobilityIntroViewModel.class);
        HandsetStateViewModel handsetStateViewModel = (HandsetStateViewModel) ViewModelProviders.of(this).get(HandsetStateViewModel.class);
        this.handsetStateVM = handsetStateViewModel;
        if (handsetStateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handsetStateVM");
            handsetStateViewModel = null;
        }
        handsetStateViewModel.C();
    }

    private final void initToolbar() throws Resources.NotFoundException {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle("");
        ViewGroup.LayoutParams layoutParams = cOUIToolbar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = oth.g();
        cOUIToolbar.setNavigationIcon(R$drawable.lib_base_ic_back_white);
        initToolbar(this, cOUIToolbar, true);
    }

    private final void initView() {
        View viewFindViewById = findViewById(com.heytap.health.cervical_vertebra.R$id.progress_bar_cervical_mobility_intro_start);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.progressBar = (COUIInstallLoadProgress) viewFindViewById;
        findViewById(com.heytap.health.cervical_vertebra.R$id.view_cervical_mobility_intro_start_mask).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tbc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MobilityIntroActivity.za(this.i, view);
            }
        });
        LinearLayout linearLayout = (LinearLayout) findViewById(com.heytap.health.cervical_vertebra.R$id.ll_mobility_intro_container);
        vbc vbcVar = new vbc();
        vbcVar.k(this, getLayoutInflater().inflate(vbcVar.e(), linearLayout));
        MobilityIntroActionsCard mobilityIntroActionsCard = new MobilityIntroActionsCard();
        View viewInflate = getLayoutInflater().inflate(mobilityIntroActionsCard.e(), linearLayout);
        Intrinsics.checkNotNull(viewInflate);
        mobilityIntroActionsCard.k(this, viewInflate);
        rlo.d(this, findViewById(com.heytap.health.cervical_vertebra.R$id.ll_instruction));
        rlo.d(this, findViewById(com.heytap.health.cervical_vertebra.R$id.ll_intro_actions));
        Aa();
    }

    private final void ya() {
        MobilityIntroViewModel mobilityIntroViewModel = this.viewModel;
        MobilityIntroViewModel mobilityIntroViewModel2 = null;
        if (mobilityIntroViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityIntroViewModel = null;
        }
        mobilityIntroViewModel.s(new a());
        MobilityIntroViewModel mobilityIntroViewModel3 = this.viewModel;
        if (mobilityIntroViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            mobilityIntroViewModel2 = mobilityIntroViewModel3;
        }
        mobilityIntroViewModel2.x();
    }

    public static final void za(MobilityIntroActivity mobilityIntroActivity, View view) {
        pqc.a().a("moduleid", 2).b();
        HandsetStateViewModel handsetStateViewModel = mobilityIntroActivity.handsetStateVM;
        if (handsetStateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handsetStateVM");
            handsetStateViewModel = null;
        }
        if (handsetStateViewModel.s(true)) {
            mobilityIntroActivity.va();
        } else {
            pqc.c().a("moduleid", 2).c("position1", "STATE_NOT_SUPPORT");
        }
    }

    public final void Ba() {
        u1.c().a("/cervicalVertebra/CervicalVertebraMobilityEvaluateActivity").withString("pageFrom", "/cervicalVertebra/CervicalVertebraMobilityIntroActivity").navigation();
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_cervical_vertebra_activity_mobility_intro);
        fitStatusBarColor(this, false);
        initToolbar();
        initView();
        ya();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        MobilityIntroViewModel mobilityIntroViewModel = this.viewModel;
        MobilityIntroViewModel mobilityIntroViewModel2 = null;
        if (mobilityIntroViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityIntroViewModel = null;
        }
        if (mobilityIntroViewModel.getVideosCached()) {
            MobilityIntroViewModel mobilityIntroViewModel3 = this.viewModel;
            if (mobilityIntroViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                mobilityIntroViewModel2 = mobilityIntroViewModel3;
            }
            mobilityIntroViewModel2.v();
            return;
        }
        MobilityIntroViewModel mobilityIntroViewModel4 = this.viewModel;
        if (mobilityIntroViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            mobilityIntroViewModel2 = mobilityIntroViewModel4;
        }
        mobilityIntroViewModel2.t();
    }

    public final void va() {
        MobilityIntroViewModel mobilityIntroViewModel = this.viewModel;
        if (mobilityIntroViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityIntroViewModel = null;
        }
        if (mobilityIntroViewModel.getVideosCached()) {
            Ba();
        } else {
            xa();
        }
    }

    public final void wa() {
        Toast.makeText(getApplicationContext(), getString(com.heytap.health.base.R$string.lib_base_download_fail_retry), 0).show();
    }

    public final void xa() {
        if (this.gotoNextPage) {
            return;
        }
        MobilityIntroViewModel mobilityIntroViewModel = this.viewModel;
        COUIInstallLoadProgress cOUIInstallLoadProgress = null;
        if (mobilityIntroViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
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
}
