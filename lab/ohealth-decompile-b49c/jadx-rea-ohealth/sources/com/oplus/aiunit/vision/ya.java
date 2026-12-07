package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class ya {
    public final List<jo9> a;

    public static class b {
        public static final ya a = new ya();
    }

    public static ya b() {
        return b.a;
    }

    @Nullable
    public io9 a(int i) {
        Iterator<jo9> it = this.a.iterator();
        while (it.hasNext()) {
            io9 io9VarCreate = it.next().create(i);
            if (io9VarCreate != null) {
                return io9VarCreate;
            }
        }
        AcLogUtil.e("AcIpcExecuteManager", "createExecutor error, no factory for this type " + i);
        return null;
    }

    public void c(jo9 jo9Var) {
        this.a.add(jo9Var);
    }

    public ya() {
        this.a = new ArrayList();
    }
}
