package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.heytap.webview.extension.fragment.WebExtFragment;

/* loaded from: classes7.dex */
public class nf5 implements zw9 {
    public View a;
    public View b;
    public ViewGroup c;
    public Runnable d = new a();
    public WebExtFragment e;
    public int f;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            nf5.this.f = 4;
            nf5.this.b.setVisibility(0);
            nf5.this.a.setVisibility(8);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            nf5.this.e.getWebView(WebView.class).reload();
        }
    }

    public nf5(WebExtFragment webExtFragment) {
        this.e = webExtFragment;
    }

    @Override // com.oplus.aiunit.vision.zw9
    public void a() {
        this.f = 1;
        ybn ybnVar = ybn.a;
        ybnVar.s(this.d);
        ybnVar.r(30000L, this.d);
        this.b.setVisibility(8);
        this.a.setVisibility(0);
    }

    @Override // com.oplus.aiunit.vision.zw9
    public void b(int i, CharSequence charSequence) {
        this.f = 3;
        ybn.a.s(this.d);
        this.b.setVisibility(0);
        this.a.setVisibility(8);
    }

    @Override // com.oplus.aiunit.vision.zw9
    public void c(ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(com.heytap.webview.extension.R$layout.default_status_layout, viewGroup);
        this.c = viewGroup;
        this.a = viewInflate.findViewById(com.heytap.webview.extension.R$id.default_status_loading);
        View viewFindViewById = viewInflate.findViewById(com.heytap.webview.extension.R$id.default_status_error);
        this.b = viewFindViewById;
        viewFindViewById.setOnClickListener(new b());
        ((TextView) viewInflate.findViewById(com.heytap.webview.extension.R$id.default_error_title)).setText(com.heytap.webview.extension.R$string.default_error_title);
    }

    @Override // com.oplus.aiunit.vision.zw9
    public void d() {
        if (this.f == 3) {
            return;
        }
        this.f = 2;
        ybn.a.s(this.d);
        this.b.setVisibility(8);
        this.a.setVisibility(8);
    }

    @Override // com.oplus.aiunit.vision.zw9
    public void e(int i) {
    }

    @Override // com.oplus.aiunit.vision.zw9
    public void onDestroy() {
        ybn.a.s(this.d);
        this.c.removeAllViews();
    }

    @Override // com.oplus.aiunit.vision.zw9
    public void onPause() {
    }

    @Override // com.oplus.aiunit.vision.zw9
    public void onResume() {
    }

    @Override // com.oplus.aiunit.vision.zw9
    public void onSaveInstanceState(@NonNull Bundle bundle) {
    }
}
