package com.heytap.sporthealth.blib.helper;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u1;
import io.reactivex.rxjava3.subjects.PublishSubject;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public class TempActivity extends AppCompatActivity {
    public static int j = -1;
    public static PublishSubject<a> k;
    public boolean i;

    public static class a {
        public final int a;
        public final int b;
        public final Intent c;

        public a(int i, int i2, Intent intent) {
            this.a = i;
            this.b = i2;
            this.c = intent;
        }

        public String toString() {
            return "ActivityResultData{mRequestCode=" + this.a + ", mResultCode=" + this.b + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public final void ma() {
        PublishSubject<a> publishSubject = k;
        if (publishSubject != null && !publishSubject.i1()) {
            k.onComplete();
        }
        k = null;
    }

    public final void na() {
        try {
            Intent intent = (Intent) getIntent().getParcelableExtra("EXTRA_INTENT_TO_LAUNCH");
            if (intent == null) {
                u1.c().a(Consistents.UI_THIRD_PARTY_SERVICE_MAIN).withString("website", getIntent().getStringExtra("EXTRA_INTENT_WEB_URL")).withString("companyId", getIntent().getStringExtra("COMPANYID")).navigation(this, j);
            } else {
                startActivityForResult(intent, j);
            }
        } catch (Exception e) {
            f2b.f(e.getMessage());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        PublishSubject<a> publishSubject = k;
        if (publishSubject == null || i != j) {
            super.onActivityResult(i, i2, intent);
            return;
        }
        publishSubject.onNext(new a(i, i2, intent));
        k.onComplete();
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null || TextUtils.isEmpty(bundle.getString("recreate"))) {
            na();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.i) {
            return;
        }
        ma();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("recreate", "recreate");
        this.i = true;
    }
}
