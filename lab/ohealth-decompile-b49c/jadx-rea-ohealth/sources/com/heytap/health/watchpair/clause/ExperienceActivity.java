package com.heytap.health.watchpair.clause;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.clause.ExperienceActivity;
import com.heytap.health.watchpair.setting.BaseOobeCompatActivity;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mb1;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xkd;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchpair/clause/ExperienceActivity;", "Lcom/heytap/health/watchpair/setting/BaseOobeCompatActivity;", "<init>", "()V", "", "ob", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "", "Ta", "(Landroid/os/Bundle;)V", "Lcom/oplus/aiunit/vision/mb1;", "Sa", "()Lcom/oplus/aiunit/vision/mb1;", "Wa", "join", "rb", "(Z)V", "sb", XmlReader.VALUE_ENABLE, "tb", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ExperienceActivity extends BaseOobeCompatActivity {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment qb() {
        return new ExperienceUiFragment();
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public mb1 Sa() {
        return Ya(new Function0() { // from class: com.oplus.aiunit.vision.y87
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExperienceActivity.qb();
            }
        }, "experience_content");
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) {
        Na().setText(R$string.oobe_clause_experience_title);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public boolean ob() {
        return false;
    }

    public final void rb(boolean join) {
        tb(join);
        xkd.a.z(this);
    }

    public final void sb() {
        if (!gjd.c(this.l).i1()) {
            u1.c().a("/app/UserExperiencePlanActivity").navigation();
            return;
        }
        Intent intent = new Intent(this, (Class<?>) PrivacyActivity.class);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        intent.putExtra("ContentType", 2);
        intent.putExtra("DeviceMac", this.k);
        startActivity(intent);
    }

    public final void tb(boolean enable) {
        jp4 jp4Var = lo4.devicePrimary.messageApi;
        String mDeviceMac = this.k;
        Intrinsics.checkNotNullExpressionValue(mDeviceMac, "mDeviceMac");
        MessageEvent messageEventA0 = d5c.a0(enable);
        Intrinsics.checkNotNullExpressionValue(messageEventA0, "getSetExperienceStateMessage(...)");
        jp4Var.a(mDeviceMac, messageEventA0);
    }
}
