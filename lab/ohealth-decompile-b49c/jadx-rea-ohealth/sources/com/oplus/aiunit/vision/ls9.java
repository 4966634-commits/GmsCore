package com.oplus.aiunit.vision;

import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes7.dex */
public interface ls9 {
    FragmentActivity getActivity();

    <T extends WebView> T getWebView(Class<T> cls);
}
