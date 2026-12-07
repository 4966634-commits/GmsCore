package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class cee {
    public List<String> a;

    public cee(String str) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.a = copyOnWriteArrayList;
        copyOnWriteArrayList.clear();
        this.a.addAll(vim.c(str, Consistents.CONTACT_DOS));
    }

    public boolean a(String str) {
        if (this.a.size() != 0) {
            return this.a.contains(str);
        }
        return false;
    }
}
