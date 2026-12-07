package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import androidx.annotation.ColorInt;
import com.heytap.health.wallet.entrance.ui.activities.CardDetailActivity;
import com.heytap.health.wallet.model.response.PayCardInfo;
import com.oppo.lib.common.R;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class gh6 implements du2 {
    public WeakReference<Context> a;
    public PayCardInfo b;

    public gh6(WeakReference<Context> weakReference, PayCardInfo payCardInfo) {
        this.a = weakReference;
        this.b = payCardInfo;
    }

    @Override // com.oplus.aiunit.vision.du2
    public String a() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.du2
    public String b() {
        return this.b.getCardName();
    }

    @Override // com.oplus.aiunit.vision.du2
    public void c() {
        i();
    }

    @Override // com.oplus.aiunit.vision.du2
    public String d() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.du2
    public String e() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.du2
    @ColorInt
    public int f() {
        return R.drawable.btn_blue_bg;
    }

    @Override // com.oplus.aiunit.vision.du2
    public int g() {
        return Color.parseColor("#ffffff");
    }

    @Override // com.oplus.aiunit.vision.du2
    public int h() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.du2
    public void i() {
        WeakReference<Context> weakReference = this.a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("aid", this.b.getUid());
        bundle.putString("CARD_TYPE", this.b.getCardStatus());
        bundle.putString("cardName", this.b.getCardName());
        bundle.putString("KEY_ACTION", "key_edit");
        Intent intent = new Intent(this.a.get(), (Class<?>) CardDetailActivity.class);
        intent.putExtras(bundle);
        this.a.get().startActivity(intent);
    }
}
