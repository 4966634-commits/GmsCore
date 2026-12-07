package com.heytap.theme.watch.domain.dto.request.order;

import com.oplus.aiunit.vision.tjm;
import java.io.Serializable;

/* loaded from: classes7.dex */
public class QueryOrderParam implements Serializable {
    private static final long serialVersionUID = -2010483825709402115L;

    @tjm(1)
    private String orderId;

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }
}
