package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import java.util.List;

/* loaded from: classes10.dex */
public final /* synthetic */ class b14 implements a04 {
    public final /* synthetic */ MutableLiveData i;

    @Override // com.oplus.aiunit.vision.a04
    public final void accept(Object obj) {
        this.i.postValue((List) obj);
    }
}
