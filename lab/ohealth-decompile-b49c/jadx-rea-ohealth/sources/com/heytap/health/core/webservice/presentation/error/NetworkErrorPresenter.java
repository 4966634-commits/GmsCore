package com.heytap.health.core.webservice.presentation.error;

import android.graphics.drawable.Animatable;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.heytap.health.base.R$string;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.presentation.ErrorPresenter;
import com.heytap.health.core.webservice.presentation.error.NetworkErrorPresenter;
import com.heytap.health.webservice.R$id;
import com.heytap.health.webservice.R$layout;

/* loaded from: classes10.dex */
public class NetworkErrorPresenter implements ErrorPresenter {
    public static /* synthetic */ void a(Browser browser, View view) {
        if (browser != null) {
            browser.refresh();
        }
    }

    @Override // com.heytap.health.core.webservice.presentation.ErrorPresenter
    public View present(final Browser browser, int i, String str) {
        View viewInflate = View.inflate(browser.getWebView().getContext(), R$layout.lib_core_browser_generic_error, null);
        ((TextView) viewInflate.findViewById(R$id.tv_error)).setText(R$string.lib_base_webview_network_not_connected);
        Object drawable = ((ImageView) viewInflate.findViewById(R$id.iv_error)).getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
        Button button = (Button) viewInflate.findViewById(com.heytap.health.base.R$id.btn_refresh);
        button.setVisibility(0);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hrc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NetworkErrorPresenter.a(browser, view);
            }
        });
        return viewInflate;
    }
}
