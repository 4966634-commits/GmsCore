package com.heytap.log.core;

import com.oplus.aiunit.vision.h2b;
import com.oplus.aiunit.vision.xfd;

/* loaded from: classes2.dex */
public class c implements h2b {
    public h2b a;
    public boolean b;
    public xfd c;

    @Override // com.oplus.aiunit.vision.h2b
    public void logan_clean() {
        h2b h2bVar = this.a;
        if (h2bVar != null) {
            h2bVar.logan_clean();
        }
    }

    @Override // com.oplus.aiunit.vision.h2b
    public void logan_debug(boolean z) {
        h2b h2bVar = this.a;
        if (h2bVar != null) {
            h2bVar.logan_debug(z);
        }
    }

    @Override // com.oplus.aiunit.vision.h2b
    public void logan_flush() {
        h2b h2bVar = this.a;
        if (h2bVar != null) {
            h2bVar.logan_flush();
        }
    }

    @Override // com.oplus.aiunit.vision.h2b
    public void logan_init(String str, String str2, int i, String str3, String str4, int i2) {
        if (this.b) {
            return;
        }
        if (!CLoganProtocol.isCloganSuccess()) {
            this.a = null;
            return;
        }
        CLoganProtocol cLoganProtocol = new CLoganProtocol();
        this.a = cLoganProtocol;
        cLoganProtocol.setOnLoganProtocolStatus(this.c);
        this.a.logan_init(str, str2, i, str3, str4, i2);
        this.b = true;
    }

    @Override // com.oplus.aiunit.vision.h2b
    public void logan_open(String str) {
        h2b h2bVar = this.a;
        if (h2bVar != null) {
            h2bVar.logan_open(str);
        }
    }

    @Override // com.oplus.aiunit.vision.h2b
    public void logan_write(int i, String str, long j, String str2, long j2) {
        h2b h2bVar = this.a;
        if (h2bVar != null) {
            h2bVar.logan_write(i, str, j, str2, j2);
        }
    }

    @Override // com.oplus.aiunit.vision.h2b
    public void setOnLoganProtocolStatus(xfd xfdVar) {
        this.c = xfdVar;
    }
}
