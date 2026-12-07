package com.heytap.health.settings.me.settings2;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.compose.material.TextFieldImplKt;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.oplus.aiunit.vision.c6l;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.iin;

/* loaded from: classes11.dex */
public class AboutActivity extends BaseActivity {
    private void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R$string.settings_about);
        initToolbar(this.mToolbar, true);
        TextView textView = (TextView) findViewById(R$id.tv_email);
        textView.setText("P_Health@oppo.com");
        textView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.a5
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.i.qa(view);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.agreement) {
            Intent intentA = c6l.a(this.mContext);
            dxg.f("50206");
            startActivity(intentA);
        } else if (id == R$id.privacy_statement) {
            dxg.f("50207");
            startActivity(c6l.b(this.mContext));
        } else if (id == R$id.open_source) {
            BlackDuckOpenSourceStatementActivity.pa(this);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.settings_layout_about);
        initView();
    }

    public final void pa(String str) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(TextFieldImplKt.LabelId, str));
        iin.d(getString(R$string.settings_copy_successed));
    }

    public final /* synthetic */ boolean qa(View view) {
        pa(((TextView) view).getText().toString());
        return false;
    }
}
