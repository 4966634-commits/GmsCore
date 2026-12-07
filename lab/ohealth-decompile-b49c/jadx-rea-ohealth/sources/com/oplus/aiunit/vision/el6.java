package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.vk6;

/* loaded from: classes9.dex */
public final class el6 extends wtn<el6, Drawable> {
    @NonNull
    public static el6 i(int i) {
        return new el6().e(i);
    }

    @NonNull
    public el6 e(int i) {
        return f(new vk6.a(i));
    }

    @Override // com.oplus.aiunit.vision.wtn
    public boolean equals(Object obj) {
        return (obj instanceof el6) && super.equals(obj);
    }

    @NonNull
    public el6 f(@NonNull vk6.a aVar) {
        return g(aVar.a());
    }

    @NonNull
    public el6 g(@NonNull vk6 vk6Var) {
        return d(vk6Var);
    }

    @Override // com.oplus.aiunit.vision.wtn
    public int hashCode() {
        return super.hashCode();
    }
}
