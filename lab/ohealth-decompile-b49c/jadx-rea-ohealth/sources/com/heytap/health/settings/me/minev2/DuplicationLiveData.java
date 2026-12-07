package com.heytap.health.settings.me.minev2;

import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.f2b;
import java.util.Objects;

/* loaded from: classes11.dex */
public class DuplicationLiveData<T> extends MutableLiveData<T> {
    private boolean a(T t) {
        if (!Objects.equals(getValue(), t)) {
            return false;
        }
        f2b.c("DuplicationLiveData", "Objects.equals(getValue(), value)");
        return true;
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public void postValue(T t) {
        if (a(t)) {
            return;
        }
        super.postValue(t);
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public void setValue(T t) {
        if (a(t)) {
            return;
        }
        super.setValue(t);
    }
}
