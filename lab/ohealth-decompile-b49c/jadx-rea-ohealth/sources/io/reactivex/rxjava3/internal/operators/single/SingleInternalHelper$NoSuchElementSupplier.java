package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.gxl;
import java.util.NoSuchElementException;

/* loaded from: classes12.dex */
enum SingleInternalHelper$NoSuchElementSupplier implements gxl<NoSuchElementException> {
    INSTANCE;

    @Override // com.oplus.aiunit.vision.gxl
    public NoSuchElementException get() {
        return new NoSuchElementException();
    }
}
