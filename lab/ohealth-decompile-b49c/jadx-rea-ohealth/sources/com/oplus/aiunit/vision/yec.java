package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

/* loaded from: classes7.dex */
public interface yec extends bd1 {
    void A();

    View b0(Context context, Bundle bundle);

    void m();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void onStop();

    @Override // com.oplus.aiunit.vision.bd1
    void start();

    void stop();
}
