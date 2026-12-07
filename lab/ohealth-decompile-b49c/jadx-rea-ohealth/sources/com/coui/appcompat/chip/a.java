package com.coui.appcompat.chip;

import android.widget.Checkable;
import androidx.annotation.IdRes;
import androidx.annotation.Nullable;
import com.coui.appcompat.chip.a;

/* loaded from: classes9.dex */
public interface a<T extends a<T>> extends Checkable {

    /* renamed from: com.coui.appcompat.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0172a<C> {
        void onCheckedChanged(C c, boolean z);
    }

    @IdRes
    int getId();

    void setInternalOnCheckedChangeListener(@Nullable InterfaceC0172a<T> interfaceC0172a);
}
