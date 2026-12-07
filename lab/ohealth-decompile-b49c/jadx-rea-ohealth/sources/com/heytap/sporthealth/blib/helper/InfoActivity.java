package com.heytap.sporthealth.blib.helper;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$anim;
import com.heytap.sporthealth.blib.basic.BasicViewModel;
import com.heytap.sporthealth.blib.basic.ui.BasicActivity;
import com.oplus.aiunit.vision.xt7;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00172\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u0005J\u0017\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0005¨\u0006\u0019"}, d2 = {"Lcom/heytap/sporthealth/blib/helper/InfoActivity;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicActivity;", "Lcom/heytap/sporthealth/blib/basic/BasicViewModel;", "", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "Qa", "()I", "initView", "", "kotlin.jvm.PlatformType", "cb", "()Ljava/lang/String;", "", "bb", "()Ljava/lang/Void;", "finish", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class InfoActivity extends BasicActivity<BasicViewModel<Object>, Object> {
    public static final int p = 8;

    @JvmField
    @NotNull
    public static final String q = "LAYOUT";

    @JvmField
    @NotNull
    public static final String r = DBHealthReviewPlan.TITLE;

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public /* bridge */ /* synthetic */ Class Oa() {
        return (Class) bb();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public int Qa() {
        return getIntent().getIntExtra(q, 0);
    }

    @Nullable
    public Void bb() {
        return null;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    /* renamed from: cb, reason: merged with bridge method [inline-methods] */
    public String Xa() {
        return xt7.f(getIntent().getIntExtra(r, 0));
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R$anim.lib_base_top_to_bottom_in, R$anim.lib_base_top_to_bottom_out);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public void initView() {
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        overridePendingTransition(R$anim.lib_base_bottom_to_top_in, R$anim.lib_base_bottom_to_top_out);
        super.onCreate(savedInstanceState);
        setTitle(getIntent().getIntExtra(r, 0));
    }
}
