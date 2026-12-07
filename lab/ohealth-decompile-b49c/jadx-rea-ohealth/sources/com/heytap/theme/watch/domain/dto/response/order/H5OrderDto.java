package com.heytap.theme.watch.domain.dto.response.order;

import com.oplus.aiunit.vision.tjm;
import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class H5OrderDto implements Serializable {
    private static final long serialVersionUID = 4194443871471221754L;

    @tjm(5)
    private Long expireTime;

    @tjm(2)
    private String orderId;

    @tjm(3)
    private String partnerCode;

    @tjm(8)
    private String payReqId;

    @tjm(1)
    private String payUrl;

    @tjm(4)
    private String prePayToken;

    @tjm(7)
    private String price;

    @tjm(6)
    private String productName;

    public Long getExpireTime() {
        return this.expireTime;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getPartnerCode() {
        return this.partnerCode;
    }

    public String getPayReqId() {
        return this.payReqId;
    }

    public String getPayUrl() {
        return this.payUrl;
    }

    public String getPrePayToken() {
        return this.prePayToken;
    }

    public String getPrice() {
        return this.price;
    }

    public String getProductName() {
        return this.productName;
    }

    public void setExpireTime(Long l) {
        this.expireTime = l;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public void setPartnerCode(String str) {
        this.partnerCode = str;
    }

    public void setPayReqId(String str) {
        this.payReqId = str;
    }

    public void setPayUrl(String str) {
        this.payUrl = str;
    }

    public void setPrePayToken(String str) {
        this.prePayToken = str;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public void setProductName(String str) {
        this.productName = str;
    }

    public String toString() {
        return "H5OrderDto{payUrl='" + this.payUrl + "', orderId='" + this.orderId + "', partnerCode='" + this.partnerCode + "', prePayToken='" + this.prePayToken + "', expireTime=" + this.expireTime + ", productName='" + this.productName + "', price='" + this.price + "', payReqId='" + this.payReqId + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
