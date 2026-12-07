package com.heytap.health.settings.me.settings2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes11.dex */
public class OpenSourceStatementDetailActivity extends BaseActivity {
    public TextView i;
    public String j;

    public static void oa(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) OpenSourceStatementDetailActivity.class);
        intent.putExtra("file_name", str);
        context.startActivity(intent);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws IOException {
        super.onCreate(bundle);
        setContentView(R$layout.settings_activity_open_source_statement_detail);
        this.j = getIntent().getStringExtra("file_name");
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(this.j.replace(".txt", ""));
        this.i = (TextView) findViewById(R$id.text);
        pa();
        initToolbar(this.mToolbar, true);
    }

    public final void pa() throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(getResources().getAssets().open("open_source_statement/" + this.j)));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    this.i.setText(sb.toString());
                    return;
                }
                sb.append(line);
            }
        } catch (Exception unused) {
        }
    }
}
