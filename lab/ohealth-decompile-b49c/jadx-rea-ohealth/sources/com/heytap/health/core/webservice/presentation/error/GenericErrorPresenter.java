package com.heytap.health.core.webservice.presentation.error;

import android.graphics.drawable.Animatable;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.heytap.health.base.R$string;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.presentation.ErrorPresenter;
import com.heytap.health.core.webservice.presentation.error.GenericErrorPresenter;
import com.heytap.health.webservice.R$id;
import com.heytap.health.webservice.R$layout;

/* loaded from: classes10.dex */
public class GenericErrorPresenter implements ErrorPresenter {
    public static /* synthetic */ void a(Browser browser, View view) {
        if (browser != null) {
            browser.refresh();
        }
    }

    @Override // com.heytap.health.core.webservice.presentation.ErrorPresenter
    public View present(final Browser browser, int i, String str) {
        View viewInflate = View.inflate(browser.getWebView().getContext(), R$layout.lib_core_browser_generic_error, null);
        Object drawable = ((ImageView) viewInflate.findViewById(R$id.iv_error)).getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
        Button button = (Button) viewInflate.findViewById(com.heytap.health.base.R$id.btn_refresh);
        button.setVisibility(0);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.wc8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GenericErrorPresenter.a(browser, view);
            }
        });
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_error);
        if (i == -2 || i == -6) {
            textView.setText(R$string.lib_base_webview_network_connect_failed);
            return viewInflate;
        }
        if (i == -3 || i == -4 || i == -5 || i == -7 || i == -9 || i == -10 || i == -11 || i == -13 || i == -14 || i == -15 || i == -16) {
            textView.setText(R$string.lib_base_webview_generic_error);
            return viewInflate;
        }
        if (i == -8) {
            textView.setText(R$string.lib_base_webview_time_out);
            return viewInflate;
        }
        if (i == -12) {
            textView.setText(R$string.lib_base_webview_bad_url);
            return viewInflate;
        }
        if (i == -100) {
            textView.setText(R$string.lib_base_webview_generic_error);
        }
        return viewInflate;
    }
}
