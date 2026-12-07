package com.heytap.databaseengine.model.snore;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/heytap/databaseengine/model/snore/OsaExtensionBean;", "", "<init>", "()V", "osaLevel", "", "getOsaLevel", "()I", "setOsaLevel", "(I)V", "ahi", "", "getAhi", "()D", "setAhi", "(D)V", "toString", "", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class OsaExtensionBean {
    private double ahi;
    private int osaLevel = -2;

    public final double getAhi() {
        return this.ahi;
    }

    public final int getOsaLevel() {
        return this.osaLevel;
    }

    public final void setAhi(double d) {
        this.ahi = d;
    }

    public final void setOsaLevel(int i) {
        this.osaLevel = i;
    }

    @NotNull
    public String toString() {
        return "OsaExtensionBean(osaLevel=" + this.osaLevel + ", ahi=" + this.ahi + ")";
    }
}
