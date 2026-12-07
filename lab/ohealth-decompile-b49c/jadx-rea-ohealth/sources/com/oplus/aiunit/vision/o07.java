package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.io.Closeable;

@WorkerThread
/* loaded from: classes9.dex */
public interface o07 extends Closeable {
    @Nullable
    iee F(eun eunVar, i07 i07Var);

    void I(Iterable<iee> iterable);

    Iterable<eun> K();

    boolean L(eun eunVar);

    long O(eun eunVar);

    void Z(Iterable<iee> iterable);

    int cleanUp();

    void k0(eun eunVar, long j);

    Iterable<iee> w(eun eunVar);
}
