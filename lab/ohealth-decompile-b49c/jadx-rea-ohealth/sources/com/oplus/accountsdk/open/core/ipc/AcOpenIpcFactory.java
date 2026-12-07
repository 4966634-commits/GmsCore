package com.oplus.accountsdk.open.core.ipc;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.accountsdk.open.core.ipc.executor.a;
import com.oplus.aiunit.vision.ff;
import com.oplus.aiunit.vision.hg;
import com.oplus.aiunit.vision.io9;
import com.oplus.aiunit.vision.jo9;
import com.oplus.aiunit.vision.mh;
import com.oplus.aiunit.vision.te;
import com.oplus.aiunit.vision.vc;
import com.platform.usercenter.account.ams.ipc.RequestConstant;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class AcOpenIpcFactory implements jo9 {
    public static final ConcurrentHashMap<Integer, io9> a = new ConcurrentHashMap<>();
    public static final Set<Integer> b = new HashSet<Integer>() { // from class: com.oplus.accountsdk.open.core.ipc.AcOpenIpcFactory.1
        {
            add(-1010);
            add(-1001);
            add(Integer.valueOf(RequestConstant.TYPE_REFRESH_V1));
            add(Integer.valueOf(RequestConstant.TYPE_PROFILE_REQUEST));
            add(-1011);
            add(-1003);
        }
    };

    public final io9 a(int i) {
        if (i == -1011) {
            return new te();
        }
        if (i == -1010) {
            return new ff();
        }
        if (i == -1008) {
            return new hg();
        }
        switch (i) {
            case -1003:
                return new a();
            case RequestConstant.TYPE_PROFILE_REQUEST /* -1002 */:
                return new mh();
            case -1001:
                return new vc();
            default:
                return null;
        }
    }

    @Override // com.oplus.aiunit.vision.jo9
    @Nullable
    public io9 create(@NonNull int i) {
        if (!b.contains(Integer.valueOf(i))) {
            return null;
        }
        ConcurrentHashMap<Integer, io9> concurrentHashMap = a;
        io9 io9Var = concurrentHashMap.get(Integer.valueOf(i));
        if (io9Var != null) {
            return io9Var;
        }
        io9 io9VarA = a(i);
        if (io9VarA == null) {
            return null;
        }
        io9 io9VarPutIfAbsent = concurrentHashMap.putIfAbsent(Integer.valueOf(i), io9VarA);
        return io9VarPutIfAbsent != null ? io9VarPutIfAbsent : io9VarA;
    }
}
